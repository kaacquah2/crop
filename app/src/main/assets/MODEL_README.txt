==========================================================
  CropGuard AI — Model Setup Instructions
==========================================================

The TFLite model file is NOT included in this repository.
Binary model files are too large for Git and must be
obtained separately using one of the two options below.

REQUIRED FILENAME: cropguard_model.tflite
REQUIRED LOCATION: app/src/main/assets/cropguard_model.tflite

==========================================================
OPTION 1 — TRAIN THE MODEL (Recommended, ~2 hours)
==========================================================

Best for production. Gives 90–96% accuracy on 38 classes.

Step 1: Open this notebook in Google Colab:
  https://colab.research.google.com/github/obeshor/Plant-Diseases-Detector/blob/master/Plant_Diseases_Detection_with_TF2_V4.ipynb

Step 2: In Colab, click Runtime > Run all
  - The notebook downloads the PlantVillage dataset automatically
  - Trains MobileNetV2 with transfer learning on all 38 classes
  - Exports the model as plant_disease_model.tflite to your Google Drive
  - Estimated time: 60–120 minutes on Colab GPU

Step 3: Download plant_disease_model.tflite from your Google Drive

Step 4: Rename it to cropguard_model.tflite

Step 5: Place it at:
  app/src/main/assets/cropguard_model.tflite

Step 6: IMPORTANT — verify normalization.
  This notebook normalizes pixels to [-1, 1].
  CropDiseaseClassifier.kt must use:
    pixelValue = (pixelValue / 127.5f) - 1.0f
  Do NOT use /255f normalization with this model.

==========================================================
OPTION 2 — CONVERT FROM KAGGLE SAVEDMODEL (~15 minutes)
==========================================================

Best for quick testing. Covers all 38 PlantVillage classes.

Step 1: Download the SavedModel from Kaggle:
  https://www.kaggle.com/models/rishitdagli/plant-disease/tensorFlow2/plant-disease/1

Step 2: Open a new Google Colab notebook and run:

  import tensorflow as tf

  # Upload the downloaded SavedModel folder to Colab first
  converter = tf.lite.TFLiteConverter.from_saved_model("plant-disease_1")
  converter.optimizations = [tf.lite.Optimize.DEFAULT]
  tflite_model = converter.convert()

  with open("cropguard_model.tflite", "wb") as f:
      f.write(tflite_model)

  print("Done. Download cropguard_model.tflite from the Colab files panel.")

Step 3: Download cropguard_model.tflite from the Colab files panel

Step 4: Place it at:
  app/src/main/assets/cropguard_model.tflite

Step 5: IMPORTANT — verify normalization.
  Check how the Kaggle model was trained.
  If it used [0, 1] normalization, update CropDiseaseClassifier.kt:
    pixelValue = pixelValue / 255.0f
  If it used [-1, 1], use:
    pixelValue = (pixelValue / 127.5f) - 1.0f
  Wrong normalization = completely wrong predictions.

==========================================================
MODEL SPECIFICATIONS
==========================================================

Architecture  : MobileNetV2 (transfer learning from ImageNet)
Input shape   : [1, 224, 224, 3]
Input dtype   : float32
Output shape  : [1, 38]
Output dtype  : float32 (softmax probabilities)
Classes       : 38 (see labels.txt)
File size     : ~10–20MB after quantization

==========================================================
38 CLASS LABELS (must match labels.txt order exactly)
==========================================================

 0  Apple___Apple_scab
 1  Apple___Black_rot
 2  Apple___Cedar_apple_rust
 3  Apple___healthy
 4  Blueberry___healthy
 5  Cherry_(including_sour)___Powdery_mildew
 6  Cherry_(including_sour)___healthy
 7  Corn_(maize)___Cercospora_leaf_spot Gray_leaf_spot
 8  Corn_(maize)___Common_rust_
 9  Corn_(maize)___Northern_Leaf_Blight
10  Corn_(maize)___healthy
11  Grape___Black_rot
12  Grape___Esca_(Black_Measles)
13  Grape___Leaf_blight_(Isariopsis_Leaf_Spot)
14  Grape___healthy
15  Orange___Haunglongbing_(Citrus_greening)
16  Peach___Bacterial_spot
17  Peach___healthy
18  Pepper,_bell___Bacterial_spot
19  Pepper,_bell___healthy
20  Potato___Early_blight
21  Potato___Late_blight
22  Potato___healthy
23  Raspberry___healthy
24  Soybean___healthy
25  Squash___Powdery_mildew
26  Strawberry___Leaf_scorch
27  Strawberry___healthy
28  Tomato___Bacterial_spot
29  Tomato___Early_blight
30  Tomato___Late_blight
31  Tomato___Leaf_Mold
32  Tomato___Septoria_leaf_spot
33  Tomato___Spider_mites Two-spotted_spider_mite
34  Tomato___Target_Spot
35  Tomato___Tomato_Yellow_Leaf_Curl_Virus
36  Tomato___Tomato_mosaic_virus
37  Tomato___healthy

==========================================================
AFTER PLACING THE MODEL
==========================================================

1. Run: ./gradlew :app:assembleDebug
2. If build fails with "file not found", confirm the file is
   exactly at app/src/main/assets/cropguard_model.tflite
3. The mock classifier (USE_MOCK_CLASSIFIER=true in debug)
   can be used while waiting for the real model.
4. Never commit cropguard_model.tflite to Git.
   Add this line to .gitignore:
   app/src/main/assets/cropguard_model.tflite

==========================================================
