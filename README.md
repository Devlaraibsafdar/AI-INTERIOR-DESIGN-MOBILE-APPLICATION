# AI Interior Design — Android Mobile Application
*"Smart Designs for Better Spaces"*

[![Platform](https://img.shields.io/badge/Platform-Android%20(API%2026--34)-green.svg)](https://developer.android.com)
[![Language](https://img.shields.io/badge/Language-Java-orange.svg)](https://www.oracle.com/java/)
[![Backend](https://img.shields.io/badge/Backend-Google%20Firebase-yellow.svg)](https://firebase.google.com/)

A production-grade native Android mobile application engineered using Java and XML in Android Studio. The application utilizes generative artificial intelligence to transform user-captured room photographs into photorealistic interior design concepts based on room category, aesthetic style, and custom color preferences.

---

## Academic Context & Document Control

- **Institution:** Shifa Tameer-e-Millat University (STMU), Islamabad, Pakistan
- **Department:** Department of Computing
- **Course:** Mobile Application Development (MAD) — 5th Semester
- **Course Supervisor / Instructor:** Sir Shaban
- **Project Release:** Version 1.0 (Final Academic Submission)
- **Submission Date:** 28 November 2026

### Project Team & Work Division

| # | Team Member | Registration No. | Project Responsibility |
|---|---|---|---|
| 1 | **Laraib Safdar** | **BSCS-24F-0193** | **Part 4: Database, History, Favorites, Download & Share; Final Report & Presentation** |
| 2 | Muhammad Usman Siddique | BSCS-24F-0204 | Part 3: Result Screen, Room Customization & Version Manager (Undo/Redo) |
| 3 | Haris Faisal | BSCS-24F-0190 | Part 2: Photo Capture, Room & Style Selection, Prompt Builder & AI Client |
| 4 | Dildar Ali | BSCS-24F-0213 | Part 1: App Setup, Authentication, App Navigation, Theme & Before-After Slider |

---

## Key Features

1. **User Authentication & Session Management**: Secure user signup, login, session persistence, and logout backed by Firebase Authentication.
2. **Camera & Gallery Photo Capture**: Integrated photo capture with automatic client-side downscaling (1024px) for optimized network payloads.
3. **Structured Design Configuration**: Room categories (Living Room, Bedroom, Kitchen, Office) and interior styles (Modern, Minimalist, Scandinavian, Bohemian).
4. **AI Transformation Delivery**: Dynamic prompt compilation and asynchronous image synthesis via REST API diffusion endpoints.
5. **Interactive Before/After Slider**: Custom split-screen touch slider (`BeforeAfterView`) for visual concept comparison.
6. **Room Customization & Undo/Redo**: Fine-grained room element adjustments powered by the **Anchor Photo Preservation Principle** and in-memory version management.
7. **Cloud Firestore Persistence**: Explicit user-controlled saving to user-isolated Firestore collections (`users/{uid}/designs/{designId}`) protected by declarative security rules.
8. **History & Favorites**: Chronologically sorted design feed with pull-to-refresh (`SwipeRefreshLayout`), instant favorites filtering, and two-phase safe deletion.
9. **Private Local Caching & Path Safety**: Sandboxed internal disk persistence with canonical path traversal validation.
10. **Native MediaStore Export & FileProvider Sharing**: Public gallery export under `Pictures/AIInteriorDesign` (API 29+ Scoped Storage) and sandboxed Sharesheet dispatching using temporary `content://` URI grants.

---

## System Architecture & Technical Specifications

- **Language:** Java (JDK 17 / JDK 21)
- **UI Framework:** Android XML Layouts, Material Design 3 Components
- **Target OS:** Android 8.0 (API Level 26, Oreo) to Android 14+ (API Level 34)
- **Database:** Google Cloud Firestore (NoSQL, Offline Cache Enabled)
- **Authentication:** Google Firebase Authentication (Email/Password)
- **Image Pipeline:** Bumptech Glide v4.16.0 (Memory & Disk Caching)
- **Networking:** Square Retrofit v2.9.0 & OkHttp v4.12.0
- **Storage Model:** App-private local storage baseline (`context.getFilesDir() + "/designs/"`)
- **Sharing Engine:** AndroidX `FileProvider` (`com.example.aiinteriordesign.fileprovider`)

---

## Directory Structure

```text
AI-Interior-Design/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/aiinteriordesign/
│   │       │   ├── data/             # Design model, Firestore repo, Local storage, ShareHelper
│   │       │   └── history/          # DesignAdapter, HistoryFragment, FavoritesFragment, DetailActivity
│   │       ├── res/                  # Layouts, Drawables, Values (colors, strings, themes), XML
│   │       └── AndroidManifest.xml   # Manifest declaration, activities, permissions, FileProvider
│   └── build.gradle                  # App-level build script and dependencies
├── docs/                             # Official Academic Deliverables & Source Documentation
│   ├── Laraib_Completed_Part_Report.md       # Comprehensive 31-chapter final project report
│   ├── Laraib_Completed_Part_Report.docx     # Academic report in Word format
│   ├── Laraib_Completed_Part_Report.pdf      # Typeset PDF project report
│   ├── SRS.md                        # Software Requirements Specification (v1.2)
│   ├── SDS.md                        # Software Design Specification (v1.0)
│   ├── PRD.md                        # Product Requirements Document (v1.0)
│   ├── API_Documentation.md          # REST and Firebase API Documentation (v1.0)
│   ├── Project_Work_Division.docx    # Official team work division document
│   └── diagrams/                     # 12 Draw.io source diagrams, PNGs, SVGs, and Addendum
├── gradle/
│   └── wrapper/                      # Official Gradle wrapper bootstrap files
├── build.gradle                      # Project-level build script
├── firestore.rules                   # Production Cloud Firestore security rules
├── gradle.properties                 # Gradle JVM and AndroidX configuration
├── gradlew                           # Gradle wrapper shell script
├── gradlew.bat                       # Gradle wrapper Windows batch script
├── settings.gradle                   # Project repository and module settings
├── .gitignore                        # Android Studio git ignore rules
└── README.md                         # Repository documentation
```

---

## Setup & Build Instructions

### Prerequisites
1. **Android Studio**: Android Studio Hedgehog (2023.1.1) or newer.
2. **Java Development Kit**: JDK 17 or JDK 21 configured as the Gradle JDK.
3. **Android SDK**: Android SDK Platform 34 and Build-Tools 34.0.0.

### Getting Started
1. Clone the repository:
   ```bash
   git clone https://github.com/your-username/AI-Interior-Design.git
   cd AI-Interior-Design
   ```
2. Open the project in Android Studio (`File > Open...` and select the repository root).
3. Connect Firebase:
   - Add your `google-services.json` file inside the `app/` directory.
   - Ensure Firebase Authentication (Email/Password) and Cloud Firestore are enabled in the Firebase Console.
   - Deploy `firestore.rules` to your Cloud Firestore instance.
4. Sync Gradle project files and build:
   - In Android Studio: `Build > Make Project` (Ctrl+F9 / Cmd+F9).

---

## Verification & Automated Testing

The project includes 71 automated test cases verifying data integrity, thread safety, local caching, MediaStore export, and security rules:

| Phase | Test Suite | Verified Invariant | Tests | Status |
|---|---|---|---|---|
| **Phase 1** | `DesignTest.java` | 10-Field Firestore entity model, JSON serialization, and defaults | 11 / 11 | **PASSED** |
| **Phase 2** | `LocalImageStoreTest.java` | Sandboxed disk storage, path traversal safety, MediaStore export | 13 / 13 | **PASSED** |
| **Phase 3** | `DesignRepositoryTest.java` | Cloud Firestore CRUD, user isolation security rules, offline cache | 13 / 13 | **PASSED** |
| **Phase 4** | `HistoryUiTest.java` | History, Favorites, DesignAdapter binding, detail view, fallback | 18 / 18 | **PASSED** |
| **Phase 5** | `ShareDownloadTest.java` | AndroidX FileProvider, system Sharesheet, MediaStore download | 16 / 16 | **PASSED** |
| **TOTAL** | **All 5 Test Suites** | **Complete Subsystem Invariant Verification** | **71 / 71** | **100% PASSED** |

---

## Security & Architecture Invariants

- **User Data Isolation:** Enforced at the database layer via `firestore.rules`. Cross-user reads and writes are blocked by the Firebase rule engine.
- **Path Traversal Protection:** `LocalImageStore` verifies canonical filesystem paths, strictly rejecting deletion or inspection outside `context.getFilesDir() + "/designs/"`.
- **Zero Raw File URIs:** Image sharing exclusively emits `content://` URIs via `FileProvider` with temporary read permission grants (`FLAG_GRANT_READ_URI_PERMISSION`).
- **Anchor Photo Customization:** Every re-generation or room customization pass uses the original uploaded room photograph as the visual anchor to prevent multi-generation degradation.
- **Explicit Persistence:** Generated concepts are never saved automatically. Saving to Firestore and local disk occurs only when the user explicitly taps Save.
- **Graceful Fallback on Missing Media (OI-26):** If local image files are absent (e.g. secondary device access), the UI renders an informative placeholder without crashing.

---

## License & Academic Attribution

This software was developed for academic evaluation in the Mobile Application Development (MAD) course at **Shifa Tameer-e-Millat University (STMU)**. All rights are reserved by the project team.
