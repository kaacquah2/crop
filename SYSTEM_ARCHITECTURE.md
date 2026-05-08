# CropGuard AI: Technical Architecture & Development Documentation

This document provides a technical overview of the CropGuard AI Android application, reflecting its current implementation state.

---

## 🏗️ Architecture Overview

The application follows a **Clean Architecture** structure combined with **MVVM**, aimed at maintaining a clear separation of concerns.

### 1. Layers & Dependency Flow
- **Domain Layer**: Contains the core business logic, including data models (`DetectionResult`) and repository interfaces. While interfaces exist for several components (Auth, Scan, User), some feature areas are currently transitioning to this model.
- **Data Layer**: Implements repository interfaces and handles data persistence using **Room** (SQLite), on-device AI inference with **TensorFlow Lite**, and cloud synchronization via **Firebase**.
- **Presentation Layer**: Built with **Jetpack Compose**. ViewModels currently interact with Repository implementations (e.g., `DetectionRepositoryImpl`) to manage UI state via `StateFlow`. A planned refactor involves migrating all ViewModels to interact solely with Domain Use Cases.
- **Dependency Injection**: Powered by **Hilt**. Dependencies are managed centrally in the `di` package, allowing for modular implementation of data sources.

### 2. Implementation Strategies
- **Data Integrity**: Database operations utilize Room's transactional capabilities to ensure consistency.
- **Error Handling**: Critical operations (AI inference, API calls) are protected with standard `try-catch` blocks and `runCatching` where appropriate to prevent crashes.
- **Image Handling**: Captured images are stored in the app's internal cache/files directory. UI components are designed to handle missing files gracefully using placeholder states.
- **Offline Capability**: Core functionality, including AI inference and history logging, is 100% functional without an internet connection.

---

## 🧠 AI Model & Inference

CropGuard AI utilizes a Convolutional Neural Network (CNN) based on the **MobileNetV2** architecture, optimized for mobile deployment.

### 1. Model Specifications
- **Architecture**: MobileNetV2 with Transfer Learning.
- **Dataset**: Trained on the **PlantVillage dataset**, supporting a wide range of crop types including Maize, Tomato, Potato, Apple, Grape, and more.
- **Input Dimensions**: 224x224x3 (RGB).
- **Inference Engine**: TensorFlow Lite.
- **Optimization**: The system is designed to support FP16 quantized models to minimize memory footprint (~12MB).

### 2. Real-Time Analysis
- **Throttling**: To conserve battery and prevent overheating, live camera inference is throttled to approximately **650ms** intervals using Kotlin Flow `debounce`.
- **Confidence Threshold**: Results below **0.60** (60%) trigger a "Low Confidence" warning, prompting the user to take a clearer photo.

---

## 📱 Functional Logic

### 1. Farm Health Score
The "Farm Health Ring" on the dashboard provides a high-level overview of crop health. It is currently calculated as:
`Score = (Healthy Scans / Total Scans) * 100`
This gives users an aggregate view of their total successful detections vs. diseased findings.

### 2. User Experience
- **Haptic Feedback**: Integrated into the shutter action to provide tactile confirmation during capture.
- **Navigation**: Uses a persistent Bottom Navigation Bar for quick access to Home, Scan, History, and Settings.

---

## ⚙️ Security & Privacy

- **On-Device Processing**: AI inference happens entirely on-device. Images are not uploaded to the cloud for analysis, ensuring farmer privacy.
- **Authentication**: Managed via Firebase Auth, supporting Email/Password, Google Sign-In, and Anonymous (Guest) access.
- **Storage**: Scanned images are stored locally in `/files/CropGuard` or the app's cache.

---

## 🧪 Testing & Validation

The codebase follows a multi-tiered testing approach:

1.  **Unit Tests**: Focused on core logic, including `ViewModels` (e.g., Login, Scanner) and utility classes.
2.  **Navigation Testing**: Basic UI tests verify the integrity of the Compose navigation graph.
3.  **Data Validation**: Room DAOs and ML preprocessors are tested to ensure data integrity and correct image-to-tensor normalization.

---
*Document Version: 1.2 (Current Implementation)*
.1 (Production Ready)*
