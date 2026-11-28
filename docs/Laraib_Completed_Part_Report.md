# AI INTERIOR DESIGN – MOBILE APPLICATION
## LARAIB COMPLETED PART REPORT
### (Part 4: Database, History, Favorites, Download & Share)

---

**Course:** Mobile Application Development (MAD) – 5th Semester  
**Department:** Department of Computing  
**University:** Shifa Tameer-e-Millat University (STMU), Islamabad, Pakistan  
**Supervisor / Instructor:** Sir Shaban  
**Submission Date:** 28 November 2026  
**Project Version:** 1.0 (Final Academic Release)  

### Project Team

| # | Student Name | Registration Number | Primary Responsibility & Role |
|---|---|---|---|
| 1 | **Laraib Safdar** | **BSCS-24F-0193** | **Lead Subsystem Engineer (Part 4: Database, History, Favorites, Download & Share), Final Report & Presentation** |
| 2 | Muhammad Usman Siddique | BSCS-24F-0204 | Subsystem Engineer (Part 3: Result Customization, Design Versioning & Undo/Redo Engine) |
| 3 | Haris Faisal | BSCS-24F-0190 | Subsystem Engineer (Part 2: Photo Capture, Room & Style Selection, Prompt Builder & AI Client) |
| 4 | Dildar Ali | BSCS-24F-0213 | Subsystem Engineer (Part 1: App Shell, Firebase Authentication, Theme & Before-After Slider) |

---

# CHAPTER 1: TITLE PAGE

### AI INTERIOR DESIGN – MOBILE APPLICATION
*"Smart Designs for Better Spaces"*

**Laraib Completed Part Report**  
*(Part 4: Database, History, Favorites, Download & Share)*

A Capstone Project Report submitted in partial fulfillment of the requirements for the degree of  
**Bachelor of Science in Computer Science (BSCS)**

Department of Computing  
Faculty of Computing and Engineering  
**Shifa Tameer-e-Millat University (STMU), Islamabad**  
November 2026  

**Supervised by:**  
Sir Shaban  
Lecturer, Department of Computing  
Shifa Tameer-e-Millat University  

---

# CHAPTER 2: DECLARATION / STUDENT CONTRIBUTION

We hereby declare that this project report titled **"AI Interior Design – Mobile Application"** is our own original work completed under the supervision of **Sir Shaban**, submitted to the Department of Computing, Shifa Tameer-e-Millat University, Islamabad, in partial fulfillment of the course *Mobile Application Development (MAD)*.

All literature, software components, external third-party libraries, and specifications utilized have been acknowledged and properly cited in the References. This work has not previously been submitted for any degree, diploma, or academic credit at any other institution.

### Student Contribution Statement:
- **Laraib Safdar (BSCS-24F-0193)**: Lead architect and developer of the Data and Storage Subsystem (Part 4). Responsible for the authoritative `Design.java` entity model, Cloud Firestore database operations and security rules (`DesignRepository.java`, `firestore.rules`), internal private image storage engine (`LocalImageStore.java`), presentation components for chronological history and favorites (`HistoryFragment.java`, `FavoritesFragment.java`, `DesignAdapter.java`), detailed inspection view (`DesignDetailActivity.java`), gallery export via Android MediaStore, secure sharing via AndroidX FileProvider (`ShareHelper.java`), compilation of the comprehensive Final Project Report, and delivery of the final presentation deck.
- **Muhammad Usman Siddique (BSCS-24F-0204)**: Developer for Part 3. Responsible for the transformation result screen (`ResultActivity.java`), fine-grained room element customization modal (`CustomizeBottomSheet.java`, `CustomOptions.java`), and the interactive in-memory version history stack (`DesignVersionManager.java`) supporting multi-level Undo and Redo operations.
- **Haris Faisal (BSCS-24F-0190)**: Developer for Part 2. Responsible for room image capture/picking (`ImagePickerHelper.java`), room category and aesthetic style selection UI (`NewDesignActivity.java`), dynamic prompt engineering (`PromptBuilder.java`), and generative AI REST client communication (`AiClient.java`, `AiApiService.java`).
- **Dildar Ali (BSCS-24F-0213)**: Developer for Part 1. Responsible for foundational application configuration, splash screen session checking (`SplashActivity.java`), user registration and login (`SignupActivity.java`, `LoginActivity.java`, `AuthManager.java`), main tab host container (`HomeActivity.java`), user profile management (`ProfileFragment.java`), interactive split-screen image slider (`BeforeAfterView.java`), and global theme styling.

---

# CHAPTER 3: ACKNOWLEDGEMENTS

First and foremost, all praise is due to Almighty Allah, the Most Gracious and the Most Merciful, who blessed us with the health, knowledge, patience, and perseverance required to successfully complete this project.

We express our deepest gratitude and sincere appreciation to our course instructor and project supervisor, **Sir Shaban**, whose invaluable guidance, constructive critiques, technical insights, and continuous encouragement steered this project from conception to fruition. His mentorship in mobile software engineering, clean architecture principles, and software requirements analysis profoundly elevated the technical standard of our engineering artifacts.

We also extend our gratitude to the faculty and administration of the **Department of Computing at Shifa Tameer-e-Millat University (STMU)** for providing the academic infrastructure, computing facilities, and learning environment that made this work possible.

Lastly, we express our heartfelt appreciation to our parents, families, and peers whose unyielding prayers, moral support, and encouragement inspired us throughout the development journey.

---

# CHAPTER 4: ABSTRACT

Physical interior design and architectural remodeling traditionally present substantial barriers to homeowners, tenants, and commercial decorators. Traditional remodeling requires significant upfront financial capital, professional design consultations, and trial-and-error physical staging. While modern generative Artificial Intelligence (GenAI) offers transformative image-to-image synthesis capabilities, the majority of current solutions exist as generic web wrappers or complex desktop pipelines lacking mobile usability, user-specific persistence, localized storage efficiency, and comparison tooling.

This project delivers **AI Interior Design**, a production-grade, native Android mobile application engineered using Java and XML within Android Studio. The application empowers users to photograph any interior living space and receive high-fidelity, photorealistic transformed concepts tailored to specified room types (e.g., Living Room, Bedroom, Kitchen, Office), interior aesthetic styles (e.g., Modern, Minimalist, Scandinavian, Bohemian, Industrial), and customized color palettes. 

The software system employs a decoupled, four-tier component architecture integrating:
1. **Firebase Authentication** for secure, tokenized user identity lifecycle management.
2. **Cloud Firestore** for structured NoSQL metadata persistence under a strictly isolated sub-collection hierarchy (`users/{uid}/designs/{designId}`) governed by comprehensive role-based database security rules.
3. An **App-Private Local Storage Engine** (`LocalImageStore`) providing sandboxed disk caching, path-traversal validation, and legacy-compatible Android MediaStore gallery export (`Pictures/AIInteriorDesign`).
4. An **AndroidX FileProvider Sharing Architecture** providing ephemeral `content://` URI grants to third-party applications via the Android Sharesheet without exposing vulnerable raw `file://` URIs.
5. An interactive **Comparison Slider View** (`BeforeAfterView`) and an in-memory **Design Version Manager** supporting iterative room element re-generation with full Undo/Redo history.

A rigorous, test-driven verification strategy comprising 71 automated test cases across 5 implementation phases confirmed 100% functional adherence to the approved Software Requirements Specification (SRS v1.2) and Software Design Specification (SDS v1.0). The resulting application provides an accessible, performant, and privacy-conscious design preview platform for contemporary Android devices.

---

# CHAPTER 5: TABLE OF CONTENTS

- Chapter 1: Title Page
- Chapter 2: Declaration / Student Contribution
- Chapter 3: Acknowledgements
- Chapter 4: Abstract
- Chapter 5: Table of Contents
- Chapter 6: Introduction
- Chapter 7: Problem Statement
- Chapter 8: Project Objectives
- Chapter 9: Project Scope
- Chapter 10: Existing System and Proposed System
- Chapter 11: Functional Requirements
- Chapter 12: Non-Functional Requirements
- Chapter 13: Software and Hardware Requirements
- Chapter 14: System Architecture
- Chapter 15: Database Design and Firestore Structure
- Chapter 16: Application Design and UI Architecture
- Chapter 17: AI Image Generation Workflow
- Chapter 18: Room Customization Workflow
- Chapter 19: Save, History and Favorites Implementation
- Chapter 20: Image Storage and Download Implementation
- Chapter 21: Secure Image Sharing Implementation
- Chapter 22: Implementation Details
- Chapter 23: Testing Strategy and Test Results
- Chapter 24: Requirements Traceability
- Chapter 25: Security and Privacy Considerations
- Chapter 26: Limitations and Open Issues
- Chapter 27: Future Enhancements
- Chapter 28: Team Contributions and Work Division
- Chapter 29: Conclusion
- Chapter 30: References
- Chapter 31: Appendices

---

# CHAPTER 6: INTRODUCTION

### 6.1 Context and Background
The intersection of mobile computing and generative deep learning has created unprecedented opportunities to democratize specialized creative industries. Interior design has historically functioned as an exclusive, high-cost consulting service. Non-professional individuals seeking to renovate or redecorate living spaces struggle to visualize spatial relationships, color interactions, and architectural furniture configurations prior to physical execution. The consequences of poor aesthetic decisions often result in significant financial loss, wasted materials, and protracted renovation timelines.

Mobile devices have evolved into high-performance visual capture and processing hubs equipped with multi-megapixel camera sensors and hardware-accelerated graphics engines. By combining mobile image capture with advanced cloud-based generative diffusion models, mobile applications can provide instant, visually plausible interior renovations directly within the user's hands.

### 6.2 Project Overview
The **AI Interior Design** application is an Android-native software system engineered to solve the visualization barrier in interior remodeling. Implemented in Android Studio using Java and declarative XML layouts, the application establishes a seamless mobile workflow:
1. The user authenticates via Firebase Authentication.
2. The user captures a room photograph using the device camera or selects an existing image from the device gallery.
3. The user designates the spatial category (e.g., Living Room, Bedroom), preferred interior aesthetic (e.g., Modern, Scandinavian), and optional custom color preferences.
4. The system packages the image and synthesized prompt, transmitting it to a cloud-based generative AI image-to-image synthesis service.
5. The transformed photorealistic concept is returned and rendered alongside an interactive before-and-after comparison slider.
6. The user can iteratively customize specific room fixtures (walls, furniture, lighting, flooring) using an in-memory Undo/Redo versioning engine.
7. The user explicitly saves favored concepts to Cloud Firestore and permanent local disk storage, with downstream capabilities to export to the device Gallery or share via the Android Sharesheet.

### 6.3 Document Purpose
This Final Project Report serves as the authoritative academic record of the engineering lifecycle, design decisions, architectural contracts, implementation codebases, verification results, and team contributions for the AI Interior Design application.

---

# CHAPTER 7: PROBLEM STATEMENT

### 7.1 The Visualization Deficit in Interior Redesign
The core problem addressed by this project is the **cognitive and financial gap between conceptualizing an interior design change and realizing it physically**. 
Specifically:
1. **Inability to Pre-Visualize Spatial Outcomes**: Non-experts cannot accurately imagine how alternative wall textures, color palettes, and furniture arrangements will interact with their specific room layout, natural lighting, and architectural constraints.
2. **Prohibitive Professional Costs**: Hiring licensed interior architects or professional staging consultants costs hundreds to thousands of dollars, making personalized guidance inaccessible to average households and student renters.
3. **High Cost of Trial-and-Error Mistakes**: Purchasing paint, ordering bulky furniture, and installing fixtures only to realize that the color scheme clashes or the style does not fit results in non-refundable expenditures and material waste.
4. **Deficiencies of Existing Digital Tools**:
   - Complex 3D Computer-Aided Design (CAD) tools (e.g., SketchUp, AutoCAD, Revit) demand steep learning curves and manual 3D modeling skills beyond general consumer capabilities.
   - Catalog-based Augmented Reality (AR) apps (e.g., IKEA Place) allow placing individual isolated 3D furniture models but fail to restyle the entire environmental context (walls, lighting, floors, and cohesive theme).
   - Emerging online AI web services lack mobile platform optimization, require manual prompt engineering, offer no offline history preservation, and risk privacy exposure of domestic photographs.

---

# CHAPTER 8: PROJECT OBJECTIVES

The primary aim of this project is to develop an intuitive, robust, and responsive Android mobile application that utilizes generative AI to deliver automated, photorealistic interior design transformations from user-captured room photographs.

### Specific Project Objectives:
1. **User Identity and Isolation**: Implement secure user registration, authentication, session maintenance, and sign-out via Firebase Authentication.
2. **Intuitive Room Capture & Pre-Processing**: Provide seamless camera capture and gallery selection with automatic client-side image downscaling (1024px maximum dimension) to optimize network bandwidth and prevent memory exhaustion.
3. **Parametric Design Formulation**: Build a structured UI for selecting room categories, interior design styles, and color palettes, mapping selections into high-quality descriptive prompts via a deterministic prompt compilation engine.
4. **AI Transformation Delivery**: Integrate with cloud-based generative AI diffusion endpoints to synthesize photorealistic interior concept designs from input photographs.
5. **Interactive Comparative Analysis**: Implement a custom split-screen slider view (`BeforeAfterView`) enabling smooth touch-driven comparative exploration between original room photos and AI-generated concepts.
6. **Iterative Room Customization & Versioning**: Provide localized customization options (wall color, furniture style, lighting, curtains, flooring, decorations) powered by an in-memory history manager supporting multi-level Undo and Redo operations.
7. **Explicit Persistence & User Control**: Establish an explicit persistence paradigm ensuring designs are saved to Cloud Firestore and local storage strictly upon user command, preventing unwanted database clutter.
8. **Chronological History & Bookmark Management**: Deliver high-performance presentation layers displaying saved designs sorted in descending chronological order, with instant filtering for bookmarked favorites.
9. **Private Local Caching & Path-Traversal Safety**: Implement an app-private storage engine enforcing strict canonical boundary validations to prevent directory traversal vulnerabilities while maintaining device-level image privacy.
10. **Native MediaStore Export & FileProvider Sharing**: Support public gallery export under `Pictures/AIInteriorDesign` conforming to Android Scoped Storage (API 29+) and secure, sandboxed image sharing via the Android Sharesheet using temporary content URI grants.

---

# CHAPTER 9: PROJECT SCOPE

### 9.1 In-Scope Capabilities
- Native Android application supporting Android 8.0 (API Level 26, Oreo) through Android 14+ (API Level 34).
- User authentication via Firebase Authentication (Email and Password credentials).
- Image acquisition from device camera or local photo gallery via Android Photo Picker and Intent contracts.
- Automated client-side image resizing and compression for API payload transmission.
- Four core room categories: Living Room, Bedroom, Kitchen, Office.
- Four primary design styles: Modern, Minimalist, Scandinavian, Bohemian (with extensible style mappings).
- Cloud-based AI image generation returning 1024x1024 JPEG/PNG transformed images.
- Interactive horizontal before-and-after touch comparison slider.
- Customization bottom sheet enabling modifications to room elements.
- In-memory design versioning stack enabling multi-step Undo/Redo within the active result session.
- Cloud Firestore metadata persistence under `users/{uid}/designs/{designId}`.
- Local sandboxed private disk storage for high-resolution images (`/data/user/0/.../files/designs/`).
- History and Favorites screens with pull-to-refresh (`SwipeRefreshLayout`) and empty-state handling.
- Graceful missing-image fallback banners (`"Image unavailable on this device"`) for secondary-device access (OI-26).
- Two-phase atomic deletion: Firestore metadata document deletion followed by local generated image cleanup (strictly preserving original source photos).
- Public gallery export to `Pictures/AIInteriorDesign` via Android MediaStore.
- Android Sharesheet integration via AndroidX `FileProvider` with temporary read permission grants.

### 9.2 Out-of-Scope Elements
- Multi-factor authentication (MFA) and third-party social logins (Google, Apple ID) are excluded from the initial release.
- Real-time 3D camera spatial scanning (LiDAR/ARCore SLAM meshes) and precise physical room dimension measurements are excluded.
- Direct e-commerce integration (purchasing specific furniture items or paint cans from retail partners) is excluded.
- Automatic cloud backup of raw image binaries via Firebase Storage or AWS S3 is excluded from the approved baseline (app relies on local private image storage per architectural decision OI-03).
- Real-time collaborative multi-user design canvas editing is excluded.
- iOS platform implementation is excluded; the system is natively targeted exclusively to the Android runtime.

---

# CHAPTER 10: EXISTING SYSTEM AND PROPOSED SYSTEM

### 10.1 Analysis of Existing Systems

| Feature / Metric | Professional CAD (SketchUp, 3ds Max) | Catalog AR Apps (IKEA Place) | Web AI Wrappers (InteriorAI Web) | **Proposed System (AI Interior Design)** |
|---|---|---|---|---|
| **Platform** | Desktop (Windows/macOS) | Mobile (iOS/Android) | Responsive Web Browser | **Native Android (Java/XML)** |
| **Learning Curve** | Very High (Professional) | Low | Low | **Very Low (Consumer-Friendly)** |
| **Input Requirement** | Manual 3D geometry modeling | Flat ground plane scan | Image file upload | **Camera Photo or Gallery Picker** |
| **Holistic Redesign** | Manual asset texturing | Single furniture placement | Full image synthesis | **Full AI Room Synthesis** |
| **Customization** | Manual parameter adjustment | Move/Rotate 3D mesh | Re-prompt from scratch | **Element-Level Customization** |
| **Undo / Redo Stack** | Desktop History Buffer | None | None | **In-Memory Version Manager** |
| **Before/After View** | Split viewport rendering | None | Static side-by-side images | **Interactive Touch Slider** |
| **Offline History** | Local project files (.skp) | None | Server-side web gallery | **Cloud Firestore + Local Cache** |
| **Privacy & Storage** | Local filesystem | Ephemeral in-memory | Public/Cloud hosted | **App-Private Storage Sandbox** |
| **Public Export** | High-res image render export | Screenshot capture | Web browser image save | **Native MediaStore Album Export** |

### 10.2 Advantages of the Proposed System
1. **Context-Preserving Transformation**: Unlike catalog AR tools that place isolated furniture over an unchanged backdrop, the proposed system transforms the entire living environment—including lighting, walls, floor finishes, and furnishings—into a harmonious aesthetic concept.
2. **Non-Degrading Iterative Customization**: By always using the **original uploaded room photograph** as the visual anchor during subsequent customization passes, the system completely avoids iterative compression artifacts and visual degradation.
3. **Explicit Data Ownership**: Users maintain full control over which designs are preserved. No generated image is automatically saved to database records without explicit user confirmation.
4. **Android-First System Integration**: Deep integration with Android system contracts—including MediaStore Scoped Storage, AndroidX FileProvider content URIs, and system Sharesheets—ensures compliance with modern Android security baselines.

---

# CHAPTER 11: FUNCTIONAL REQUIREMENTS

The functional requirements are indexed in strict alignment with the approved **Software Requirements Specification (SRS v1.2)**:

### 11.1 Authentication & Session Management
- **FR-AUTH-01 (User Registration)**: The system shall allow new users to register by providing a valid email address, password (minimum 6 characters), confirmed password, and display name.
- **FR-AUTH-02 (User Login)**: The system shall authenticate existing users using their email and password credentials via Firebase Authentication.
- **FR-AUTH-03 (Session Maintenance)**: The system shall persist authenticated user tokens locally, automatically bypassing the login screen on application relaunch if a valid session exists.
- **FR-AUTH-04 (User Logout)**: The system shall allow authenticated users to invalidate their active session and return to the Login screen.

### 11.2 Photo Capture & Image Input
- **FR-INP-01 (Gallery Selection)**: The system shall allow users to select an existing room photograph from the device media gallery.
- **FR-INP-02 (Camera Capture)**: The system shall allow users to launch the system camera, capture a live room photo, and import it into the application.
- **FR-INP-03 (Image Downscaling)**: The system shall automatically downscale input images exceeding 1024 pixels on their longest dimension to prevent memory allocation exceptions (OOM) and minimize upload latency.

### 11.3 Design Parameter Selection & Prompt Synthesis
- **FR-SEL-01 (Room Category Selection)**: The system shall provide selection options for at least four room types: Living Room, Bedroom, Kitchen, and Office.
- **FR-SEL-02 (Aesthetic Style Selection)**: The system shall provide selection options for at least four design styles: Modern, Minimalist, Scandinavian, and Bohemian.
- **FR-SEL-03 (Color Preference)**: The system shall allow users to designate custom color palettes to guide the interior redesign.
- **FR-PRM-01 (Prompt Compilation)**: The system shall deterministically compile user selections into an optimized, descriptive natural language prompt formatted for generative AI diffusion models.

### 11.4 AI Image Generation & Comparative Analysis
- **FR-GEN-01 (AI Image Synthesis)**: The system shall dispatch the pre-processed room image and compiled prompt to the AI service endpoint and retrieve a transformed concept image.
- **FR-GEN-02 (Progress Indication)**: The system shall display a modal loading indicator and progress dialog during API execution.
- **FR-GEN-03 (Interactive Comparison)**: The system shall render an interactive touch slider allowing the user to reveal before-and-after views by dragging a split-screen divider.

### 11.5 Room Customization & Versioning
- **FR-CST-01 (Customization Sheet)**: The system shall display a customization sheet allowing the user to adjust walls, furniture, curtains, lighting, flooring, and decorations.
- **FR-CST-02 (Anchor Preservation)**: The system shall synthesize customized variations using the **original uploaded photograph** as the visual anchor to prevent multi-generation degradation.
- **FR-VER-01 (Undo/Redo Stack)**: The system shall maintain an in-memory version history stack allowing users to navigate backward (Undo) and forward (Redo) across generated variations during an active session.

### 11.6 Persistence, History & Favorites
- **FR-SAV-01 (Explicit Save)**: The system shall persist design records to Cloud Firestore and local storage **exclusively** upon explicit user tap of the Save button.
- **FR-HIST-01 (Chronological History)**: The system shall query and display all saved designs belonging to the authenticated user, sorted in descending chronological order (newest first).
- **FR-HIST-02 (Design Inspection)**: The system shall display a full-screen detailed view showing generated and original images, room type, style, prompt, and creation timestamp.
- **FR-FAV-01 (Favorite Toggle)**: The system shall allow users to bookmark or un-bookmark any saved design, updating Cloud Firestore in real time.
- **FR-FAV-02 (Filtered Favorites)**: The system shall provide a dedicated view listing only designs marked as favorites.
- **FR-DEL-01 (Two-Phase Delete)**: The system shall prompt the user with a confirmation dialog before deleting a design, purge the Firestore document, and delete the local generated image file while strictly preserving the original room photo.

### 11.7 Export & Sharing
- **FR-DLS-01 (Gallery Download)**: The system shall export the generated design image into the public device Gallery under `Pictures/AIInteriorDesign` using Android MediaStore APIs.
- **FR-DLS-02 (Secure Sharing)**: The system shall package the generated design into an Android Sharesheet `ACTION_SEND` intent via AndroidX `FileProvider` with temporary read permission flags.

---

# CHAPTER 12: NON-FUNCTIONAL REQUIREMENTS

### 12.1 Performance Requirements (NFR-PERF)
- **NFR-PERF-01 (UI Responsiveness)**: The application shall maintain a minimum UI rendering framerate of 60 frames per second on target devices. All disk I/O, database queries, and network transmissions must execute strictly on background worker threads.
- **NFR-PERF-02 (Memory Management)**: Image loading and bitmap decoding in RecyclerView lists and detail views must be managed by Glide with memory-sensitive disk caching to prevent memory leaks and OutOfMemory (OOM) crashes.
- **NFR-PERF-03 (Network Latency Optimization)**: Client-side image pre-processing shall compress payload uploads to under 1.5 megabytes.

### 12.2 Security & Privacy Requirements (NFR-SEC)
- **NFR-SEC-01 (Data Isolation)**: Cloud Firestore security rules shall strictly enforce user isolation. Users can only read, create, update, or delete documents located within their own path (`users/{uid}/designs/{designId}`).
- **NFR-SEC-02 (Sandboxed Image Protection)**: Internal image files shall be stored in the app-private internal storage sandbox (`context.getFilesDir() + "/designs"`). Filesystem operations must validate canonical paths to prevent path traversal attacks.
- **NFR-SEC-03 (Secure URI Sharing)**: The application shall never expose raw `file://` filesystem paths to external packages. All sharing must utilize AndroidX `FileProvider` with `content://` URIs and temporary read permissions.
- **NFR-SEC-04 (API Key Sequestration)**: Third-party AI API keys must never be hardcoded into version-controlled source files.

### 12.3 Reliability & Availability Requirements (NFR-REL)
- **NFR-REL-01 (Offline Resilience)**: Cloud Firestore shall operate with offline persistence enabled, allowing users to view previously cached history and favorite records without active internet connectivity.
- **NFR-REL-02 (Graceful Degradation)**: When an image binary is missing from the local filesystem on a secondary device, the UI shall render a graceful fallback placeholder banner (`"Image unavailable on this device"`) without crashing (OI-26).
- **NFR-REL-03 (Atomic State Rollback)**: If a favorite update or network mutation fails, the UI shall roll back its optimistic state to match the true backend database state.

### 12.4 Usability & Accessibility Requirements (NFR-USA)
- **NFR-USA-01 (Visual Consistency)**: The UI shall adhere to Material Design 3 guidelines with consistent color palettes, typography, button elevations, and contrast ratios.
- **NFR-USA-02 (Accessibility Descriptions)**: All interactive ImageButtons (favorites, delete, share, download) must provide explicit `contentDescription` attributes for Android TalkBack screen readers.

---

# CHAPTER 13: SOFTWARE AND HARDWARE REQUIREMENTS

### 13.1 Development Environment & Software Stack
- **Operating System**: Microsoft Windows 10 / 11 (64-bit) / macOS / Linux
- **Integrated Development Environment (IDE)**: Android Studio Hedgehog | Iguana | Jellyfish
- **Programming Language**: Java Development Kit (JDK 17 or JDK 21)
- **UI Framework**: Native Android XML Layouts, Material Design Components
- **Build System**: Gradle (Android Gradle Plugin 8.x)
- **Image Loading Library**: Bumptech Glide v4.16.0
- **Networking Stack**: Square Retrofit v2.9.0, OkHttp v4.12.0
- **Backend as a Service (BaaS)**: Google Firebase (Firebase Auth, Cloud Firestore)
- **Version Control**: Git and GitHub Repository

### 13.2 Target Runtime Hardware Requirements
- **Target OS Version**: Android 8.0 (API Level 26, Oreo) minimum; Android 14+ (API Level 34) target
- **Processor**: 64-bit ARM (ARMv8-A or higher) or x86_64 quad-core processor (minimum 1.8 GHz)
- **RAM**: Minimum 3 GB physical RAM (4 GB+ recommended for Glide bitmap caching)
- **Internal Storage**: Minimum 150 MB free internal flash storage for app installation and cached room designs
- **Camera Sensor**: 8.0 Megapixel rear camera or higher
- **Network Connectivity**: Active Wi-Fi or 4G/5G Cellular Mobile Data connection (required for AI image generation and Firestore synchronization)

---

# CHAPTER 14: SYSTEM ARCHITECTURE

### 14.1 Architectural Overview
The AI Interior Design application is architected around a layered, decoupled Model-View-Repository pattern designed for maintainability, testability, and separation of concerns across team subsystems.

```
+-----------------------------------------------------------------------------------+
|                                PRESENTATION LAYER                                 |
|  [SplashActivity] [LoginActivity] [SignupActivity] [HomeActivity]                 |
|  [NewDesignActivity] [ResultActivity] [CustomizeBottomSheet]                      |
|  [HistoryFragment] [FavoritesFragment] [DesignDetailActivity] [ProfileFragment]   |
+-----------------------------------------------------------------------------------+
                                        |  Intent Extras / Callbacks
                                        v
+-----------------------------------------------------------------------------------+
|                                  BUSINESS LAYER                                   |
|  [AuthManager]        [PromptBuilder]         [DesignVersionManager]              |
|  [ImagePickerHelper]  [ShareHelper]           [BeforeAfterView]                   |
+-----------------------------------------------------------------------------------+
                                        |  Async Callbacks / Executors
                                        v
+-----------------------------------------------------------------------------------+
|                                    DATA LAYER                                     |
|  [DesignRepository]               [LocalImageStore]               [AiClient]      |
|  - Cloud Firestore Client         - Internal App Sandbox Disk     - Retrofit/REST |
|  - Offline Cache Cache            - MediaStore Gallery Exporter   - OkHttp Client |
+-----------------------------------------------------------------------------------+
             |                                    |                        |
             v                                    v                        v
+------------------------+          +-------------------------+   +-----------------+
|    CLOUD FIRESTORE     |          |  APP-PRIVATE STORAGE    |   | GENERATIVE AI   |
|  users/{uid}/designs/  |          |  /data/user/0/.../files |   | CLOUD ENDPOINT  |
+------------------------+          +-------------------------+   +-----------------+
```
*Figure 14.1: High-Level System Architecture and Layered Component Hierarchy.*

### 14.2 Subsystem Division & Boundaries
The engineering workload was decomposed into four isolated subsystems governed by formal integration contracts:
1. **Part 1 (Auth & Shell)**: Owns user lifecycle, bottom navigation tab hosting, app theme, and the reusable `BeforeAfterView` custom slider component.
2. **Part 2 (Input & Generation)**: Owns photo capture, image downscaling, room/style parameter UI, dynamic prompt compilation, and outbound AI REST calls.
3. **Part 3 (Customization & Versions)**: Owns the result inspection UI, customization options modal, and the session-level Undo/Redo version stack.
4. **Part 4 (Storage, Database & Sharing)**: Owns the `Design` entity model, Cloud Firestore database CRUD and security rules, app-private local image persistence, MediaStore gallery export, History and Favorites screens, and AndroidX FileProvider sharing.

---

# CHAPTER 15: DATABASE DESIGN AND FIRESTORE STRUCTURE

### 15.1 Cloud Firestore Data Contract
Metadata persistence is provided by Google Cloud Firestore, a scalable NoSQL cloud document database. To guarantee security and strict user isolation, the data hierarchy utilizes a user-scoped collection design:

`users/{uid}/designs/{designId}`

Where `{uid}` represents the Firebase Authentication User ID of the document owner, and `{designId}` represents a globally unique UUID generated via `UUID.randomUUID().toString()`.

```
users (collection)
  |
  +-- {uid} (document)
        |
        +-- designs (sub-collection)
              |
              +-- {designId} (document)
                    |-- id: String (UUID)
                    |-- userId: String (Firebase Auth UID)
                    |-- originalImagePath: String (Local absolute filesystem path)
                    |-- generatedImagePath: String (Local absolute filesystem path)
                    |-- roomType: String ("Living Room", "Bedroom", etc.)
                    |-- style: String ("Modern", "Minimalist", etc.)
                    |-- colors: String ("Warm Neutral", "Earthy Green", etc.)
                    |-- prompt: String (Complete natural language prompt)
                    |-- isFavorite: Boolean (true / false)
                    |-- createdAt: Long (Unix millisecond timestamp)
                    +-- title: String [Derived/Optional] (e.g. "Modern Living Room")
```
*Figure 15.1: Cloud Firestore Hierarchical Sub-Collection Tree.*

### 15.2 Authoritative Design Entity Model Schema

| Field Name | Firestore Data Type | Java Type | Description & Semantic Constraints |
|---|---|---|---|
| `id` | String | String | Unique document identifier (UUIDv4) matching Firestore key. |
| `userId` | String | String | Firebase Authentication UID; must match authenticated user. |
| `originalImagePath` | String | String | Absolute local path to original source photo on device. |
| `generatedImagePath` | String | String | Absolute local path to persisted AI transformation concept. |
| `roomType` | String | String | Spatial category (e.g., Living Room, Bedroom, Kitchen, Office). |
| `style` | String | String | Interior design style (e.g., Modern, Minimalist, Scandinavian). |
| `colors` | String | String | User-specified color palette description. |
| `prompt` | String | String | Exact text prompt dispatched to generative AI diffusion model. |
| `isFavorite` | Boolean | boolean | Bookmark flag for favorites filtering (defaults to `false`). |
| `createdAt` | Integer (64-bit) | long | Timestamp in milliseconds since Unix epoch (supports `timestamp` alias). |
| `title` | String | String | Derived title (defaults to `"{style} {roomType}"` if not specified). |

### 15.3 Cloud Firestore Security Rules
Security is enforced at the database level using declaratively defined rules deployed to Cloud Firestore:

```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    
    // User-specific designs sub-collection rule
    match /users/{userId}/designs/{designId} {
      
      // Read & Delete: Only authenticated owner can read or delete
      allow read, delete: if request.auth != null && request.auth.uid == userId;
      
      // Create: Authenticated owner, correct payload UID, and valid required schema
      allow create: if request.auth != null 
                    && request.auth.uid == userId
                    && request.resource.data.userId == userId
                    && request.resource.data.id == designId
                    && request.resource.data.originalImagePath is string
                    && request.resource.data.generatedImagePath is string
                    && request.resource.data.roomType is string
                    && request.resource.data.style is string
                    && request.resource.data.isFavorite is bool;
                    
      // Update: Restricted strictly to modifying the 'isFavorite' bookmark flag
      allow update: if request.auth != null 
                    && request.auth.uid == userId
                    && request.resource.data.diff(resource.data).affectedKeys().hasOnly(['isFavorite'])
                    && request.resource.data.isFavorite is bool;
    }
  }
}
```

---

# CHAPTER 16: APPLICATION DESIGN AND UI ARCHITECTURE

### 16.1 Navigation Architecture
The navigation framework is hosted inside `HomeActivity`, which implements a Material `BottomNavigationView` managing four primary top-level fragment destinations:
1. **New Design Tab**: Navigates to `NewDesignActivity` to initiate a room transformation.
2. **History Tab**: Displays `HistoryFragment`, rendering saved designs chronologically.
3. **Favorites Tab**: Displays `FavoritesFragment`, rendering bookmarked designs.
4. **Profile Tab**: Displays `ProfileFragment`, rendering user metadata and sign-out controls.

```
                                +-------------------+
                                |   SplashActivity  |
                                +-------------------+
                                          |
                        +-----------------+-----------------+
                        | (No Active Session)               | (Valid Session)
                        v                                   v
             +---------------------+               +------------------+
             |    LoginActivity    |<------------->|  SignupActivity  |
             +---------------------+               +------------------+
                        | (Success)
                        +-----------------+
                                          v
                                +-------------------+
                                |   HomeActivity    |
                                +-------------------+
                                          |
         +------------------+-------------+-------------+------------------+
         |                  |                           |                  |
         v                  v                           v                  v
+-----------------+ +-------------------+     +---------------------+ +-----------------+
| New Design Tab  | |    History Tab    |     |    Favorites Tab    | |   Profile Tab   |
| (Launch Wizard) | | (HistoryFragment) |     | (FavoritesFragment) | |(ProfileFragment)|
+-----------------+ +-------------------+     +---------------------+ +-----------------+
         |                  |                           |                  |
         v                  +-------------+-------------+                  v
+--------------------+                    |                         [Logout Action]
| NewDesignActivity  |                    v                                |
+--------------------+          +-----------------------+                  v
         |                      |  DesignDetailActivity |          [Return to Login]
         v                      +-----------------------+
+--------------------+                    |
|   ResultActivity   |          +---------+---------+
+--------------------+          |                   |
         |                      v                   v
         +------------->[Gallery Export]     [Android Sharesheet]
```
*Figure 16.1: Application Screen Transition and Navigation Graph.*

### 16.2 Screen Descriptions & Responsibilities
- **SplashActivity**: Renders university branding, initializes Firebase, checks `FirebaseAuth.getCurrentUser()`, and routes to either `HomeActivity` or `LoginActivity`.
- **LoginActivity & SignupActivity**: Provides validated text inputs for email, password, and display name, delegating to `AuthManager` with inline error feedback.
- **HomeActivity**: Root container hosting bottom navigation tabs and dispatching Fragment transactions via `supportFragmentManager`.
- **NewDesignActivity**: Implements photo upload cards (Camera/Gallery), room type grid selector, style carousel, and color selection chips.
- **ResultActivity**: Renders the AI-transformed room concept, hosts the `BeforeAfterView` comparison slider, and exposes action buttons for Customize, Regenerate, Undo, Redo, Save, Download, and Share.
- **CustomizeBottomSheet**: Slide-up modal containing categorized chips for modifying specific room elements (walls, furniture, flooring, lighting).
- **HistoryFragment & FavoritesFragment**: Material RecyclerView lists utilizing `DesignAdapter` with pull-to-refresh (`SwipeRefreshLayout`) and empty-state placeholders.
- **DesignDetailActivity**: Deep inspection view displaying high-resolution before/after images, prompt metadata, creation timestamps, interactive favorite toggling, two-phase delete dialogs, gallery download, and Sharesheet dispatching.

---

# CHAPTER 17: AI IMAGE GENERATION WORKFLOW

### 17.1 Image Pre-Processing Pipeline
When a user captures or selects a photo, `ImagePickerHelper` executes an automated pre-processing sequence:
1. **Rotation Normalization**: Reads Exchangeable Image File Format (EXIF) metadata orientation tags and applies a transformation matrix to ensure upright orientation.
2. **Aspect-Ratio Preserved Downscaling**: Measures raw pixel dimensions. If either width or height exceeds 1024 pixels, the bitmap is scaled down using bilinear filtering such that the maximum dimension equals 1024 pixels.
3. **JPEG Compression**: Compresses the downscaled bitmap into a private temporary JPEG file at 85% quality, yielding an optimized payload under 1.5 MB.

### 17.2 Prompt Engineering Architecture
`PromptBuilder` executes deterministic natural language prompt construction using structured templates:

`"A professional, photorealistic interior design transformation of a {roomType} in {style} style. Features {colors} color scheme, realistic architectural lighting, high-end textures, contemporary furnishings, clean spatial arrangement, 8k resolution, architectural photography."`

Negative prompts are systematically appended to suppress undesirable visual artifacts:

`"blurry, distorted architecture, low resolution, bad proportions, cluttered, unrealistic perspective, disfigured furniture."`

### 17.3 API Communication Sequence
`AiClient` handles asynchronous HTTP communication using Retrofit and OkHttp:
1. Prepares a multi-part form request containing the pre-processed room image binary, compiled prompt, and generation parameters.
2. Dispatches the request on a background I/O thread, displaying a modal progress bar.
3. Upon receiving the 200 OK response, decodes the resulting image binary and writes it to a temporary local cache file.
4. Returns the temporary file path to `ResultActivity` via a main-thread callback.

---

# CHAPTER 18: ROOM CUSTOMIZATION WORKFLOW

### 18.1 Anchor Photo Preservation Principle
A critical architectural problem in iterative image-to-image AI synthesis is **generational degradation**: applying AI transformations repeatedly to previously synthesized outputs results in cumulative blurriness, hallucinated geometric anomalies, and distorted proportions.

To completely prevent generational degradation, the **AI Interior Design** application enforces the **Anchor Photo Preservation Principle**:
- Every customization pass and regeneration request strictly passes the **original uploaded photograph** as the visual anchor.
- The user's customization choices (e.g., changing wall color from blue to sage green) are dynamically integrated into the prompt text compiled by `PromptBuilder`.
- The AI endpoint transforms the clean original room structure using the new prompt, guaranteeing pristine visual sharpness across any number of customization iterations.

```
[Original Room Photo] --------------------+--------------------+
        |                                 |                    |
        | (Pass 1: "Modern")              | (Pass 2: "Sage")   | (Pass 3: "Wood Floor")
        v                                 v                    v
  [Concept v1]                      [Concept v2]         [Concept v3]
(Preserved in Stack)              (Preserved in Stack) (Preserved in Stack)
```
*Figure 18.1: Anchor Photo Preservation Principle Preventing Multi-Generation Degradation.*

### 18.2 In-Memory Undo/Redo Version Management
`DesignVersionManager` maintains session-level history within `ResultActivity`:
- Maintained as an `ArrayList<String>` storing local filesystem paths of generated concept iterations, paired with a pointer index `currentIndex`.
- When a new customization or regeneration completes, all versions beyond `currentIndex` are truncated, the new image path is appended, and `currentIndex` advances.
- **Undo**: Decrements `currentIndex` and loads the previous concept image into the viewport. Disabled when `currentIndex == 0`.
- **Redo**: Increments `currentIndex` and loads the subsequent concept image. Disabled when `currentIndex == list.size() - 1`.

---

# CHAPTER 19: SAVE, HISTORY AND FAVORITES IMPLEMENTATION

### 19.1 Explicit Save Paradigm
In compliance with user privacy and storage conservation principles, designs are **NEVER automatically saved** to Cloud Firestore or permanent local storage. Generation and customization operate entirely in temporary cache files. 

Only when the user explicitly taps the **Save** button in `ResultActivity`:
1. `LocalImageStore.persistGeneratedImage()` copies the temporary concept image from cache into permanent app-private storage (`/files/designs/`).
2. A unique `Design` entity model instance is instantiated with the user ID, local image paths, room type, style, prompt, and timestamp.
3. `DesignRepository.saveDesign()` asynchronously commits the record to Cloud Firestore.

### 19.2 History Presentation Layer
`HistoryFragment` manages the chronological display of saved concepts:
- Queries Firestore via `DesignRepository.getDesigns()`, executing queries ordered by `createdAt` descending (`Query.Direction.DESCENDING`).
- Binds design cards through `DesignAdapter`, using Glide to decode and cache local images.
- Integrates `SwipeRefreshLayout` enabling pull-to-refresh synchronization.
- Renders empty-state illustrations (`layoutEmptyHistory`) when zero designs exist.

### 19.3 Favorites Management Layer
`FavoritesFragment` manages bookmarked concepts:
- Queries Firestore via `DesignRepository.getFavorites()`, filtering documents where `isFavorite == true`.
- Toggling the favorite icon in list cards or detail views performs an **optimistic UI update** with automatic rollback if Firestore updates encounter network exceptions.
- Un-favoriting an item inside `FavoritesFragment` dynamically removes the card from the active adapter (`adapter.removeDesignAt(position)`).

### 19.4 Two-Phase Safe Deletion Protocol
Deleting a design from `DesignDetailActivity` executes a coordinated two-phase protocol:
1. Prompts the user with an `AlertDialog` confirmation modal.
2. **Phase 1 (Database Deletion)**: Invokes `DesignRepository.deleteDesign()`, removing the document from Cloud Firestore.
3. **Phase 2 (Disk File Cleanup)**: If Firestore deletion succeeds, invokes `LocalImageStore.deleteStoredImage()` to remove the generated concept image from local private storage.
4. **Safety Invariant**: The user's original uploaded room photograph is **NEVER deleted**, preserving personal user media.

---

# CHAPTER 20: IMAGE STORAGE AND DOWNLOAD IMPLEMENTATION

### 20.1 Storage Architecture Decision (OI-03 Analysis)
During system design, the team evaluated two storage architectures:
- **Option A (App-Private Local Storage Baseline)**: Store high-resolution image binaries in the application's private internal flash storage (`context.getFilesDir() + "/designs"`), storing only local file path strings in Cloud Firestore.
- **Option B (Firebase Cloud Storage)**: Upload full image binaries to Google Cloud Storage buckets and store public HTTPS download URLs in Cloud Firestore.

**Decision & Implementation**: **Option A was formally approved and implemented as the foundational baseline**. Option A provides zero hosting costs, complete offline access, sub-millisecond local image decoding, and strict data privacy. Firebase Storage remains an unresolved architectural extension (OI-03) deferred to future enterprise releases.

### 20.2 Secondary Device Missing-Image Fallback (OI-26 Baseline)
Because image binaries reside on the local physical device that generated them, accessing the application with the same user credentials on a secondary device retrieves Firestore metadata records, but the corresponding local file paths do not exist on the secondary filesystem.
- **Handling**: `LocalImageStore.isImageStored(context, path)` inspects file existence prior to rendering.
- **UX Invariant**: If false, Glide request dispatch is safely aborted, and a graceful placeholder banner reading **"Image unavailable on this device"** is rendered. The application does not crash, freeze, or display corrupted drawables.

### 20.3 MediaStore Gallery Export Engine
`LocalImageStore.exportToGallery()` exports generated concepts into the public Android device gallery:
- **Android 10+ (API 29+ - Modern Scoped Storage)**: Uses `ContentResolver.insert()` targeting `MediaStore.Images.Media.EXTERNAL_CONTENT_URI`. Sets `RELATIVE_PATH = "Pictures/AIInteriorDesign"` and sets `IS_PENDING = 1` during streaming, clearing `IS_PENDING = 0` upon successful write. Requires **zero runtime storage permissions**.
- **Android 8.0–9.0 (API 26–28 - Legacy External Storage)**: Writes directly to external media paths via MediaStore, requiring `WRITE_EXTERNAL_STORAGE` permission.
- **Failure Purge**: If byte streaming is interrupted or fails, incomplete MediaStore entries are immediately deleted via `resolver.delete(uri, null, null)`.

---

# CHAPTER 21: SECURE IMAGE SHARING IMPLEMENTATION

### 21.1 Security Hazards of Raw `file://` URIs
On Android 7.0 (API Level 24) and higher, passing raw `file://` URIs in `Intent.EXTRA_STREAM` triggers a runtime `FileUriExposedException` that crashes the application. Furthermore, exposing internal filesystem paths leaks app-private directory naming structures and violates the Android sandbox security model.

### 21.2 AndroidX FileProvider Configuration
To achieve secure, compliant sharing, Part 4 configured an AndroidX `FileProvider` component.

#### XML Path Descriptor (`res/xml/file_paths.xml`):
```xml
<?xml version="1.0" encoding="utf-8"?>
<paths xmlns:android="http://schemas.android.com/apk/res/android">
    <!-- Enforce Least Privilege: expose only internal designs directory -->
    <files-path name="design_images" path="designs/" />
</paths>
```

#### AndroidManifest.xml Registration:
```xml
<provider
    android:name="androidx.core.content.FileProvider"
    android:authorities="${applicationId}.fileprovider"
    android:exported="false"
    android:grantUriPermissions="true">
    <meta-data
        android:name="android.support.FILE_PROVIDER_PATHS"
        android:resource="@xml/file_paths" />
</provider>
```

### 21.3 `ShareHelper.java` Implementation
`ShareHelper.shareDesignImage()` executes the following secure pipeline:
1. Validates non-null context and non-empty image path.
2. Verifies that the image file exists and is readable.
3. Converts the local file into a secure content URI using `FileProvider.getUriForFile(context, authority, imageFile)`, yielding:  
   `content://com.example.aiinteriordesign.fileprovider/design_images/<filename>`
4. Strictly asserts that `contentUri.getScheme()` equals `"content"`.
5. Formulates an `ACTION_SEND` intent with `Intent.EXTRA_STREAM`, subject, descriptive body text, and `Intent.FLAG_GRANT_READ_URI_PERMISSION`.
6. Wraps the intent in `Intent.createChooser(shareIntent, "Share Design via")` and launches the system Sharesheet.
7. Third-party applications (e.g., WhatsApp, Gmail) receive temporary, read-only access to stream the image without receiving filesystem access.

---

# CHAPTER 22: IMPLEMENTATION DETAILS

### 22.1 Package & Directory Hierarchy
The project structure conforms to the package architecture specified in SDS v1.0 §3.5:

```
app/src/main/
|-- AndroidManifest.xml
|-- java/com/example/aiinteriordesign/
|   |-- auth/
|   |   |-- AuthManager.java
|   |   |-- LoginActivity.java
|   |   +-- SignupActivity.java
|   |-- data/
|   |   |-- Design.java
|   |   |-- DesignRepository.java
|   |   |-- LocalImageStore.java
|   |   +-- ShareHelper.java
|   |-- generation/
|   |   |-- AiApiService.java
|   |   |-- AiClient.java
|   |   |-- ImagePickerHelper.java
|   |   |-- NewDesignActivity.java
|   |   +-- PromptBuilder.java
|   |-- history/
|   |   |-- DesignAdapter.java
|   |   |-- DesignDetailActivity.java
|   |   |-- FavoritesFragment.java
|   |   +-- HistoryFragment.java
|   |-- result/
|   |   |-- CustomizeBottomSheet.java
|   |   |-- CustomOptions.java
|   |   |-- DesignVersionManager.java
|   |   +-- ResultActivity.java
|   |-- ui/
|   |   |-- BeforeAfterView.java
|   |   |-- HomeActivity.java
|   |   |-- ProfileFragment.java
|   |   +-- SplashActivity.java
|   +-- util/
|       +-- Constants.java
+-- res/
    |-- drawable/ (vector icons, placeholders, error drawables)
    |-- layout/ (activity and fragment XML definitions)
    |-- values/ (colors.xml, strings.xml, themes.xml)
    +-- xml/ (file_paths.xml)
```

### 22.2 Core Implementation Artifacts (Part 4)
- **`Design.java`**: Implements 10 authoritative fields (`id`, `userId`, `originalImagePath`, `generatedImagePath`, `roomType`, `style`, `colors`, `prompt`, `isFavorite`, `createdAt`) with Firestore JavaBeans conventions, `timestamp` interoperability setter, derived title generation, and defensive defaults.
- **`DesignRepository.java`**: Implements thread-safe CRUD operations against Cloud Firestore with main-looper callback delivery, single-invocation callback guards, and offline cache query support.
- **`LocalImageStore.java`**: Manages sandboxed file promotion, path-traversal validation, legacy and modern MediaStore export, and safe file deletion.
- **`DesignAdapter.java`**: Implements high-performance RecyclerView list binding, Glide image caching, optimistic bookmark toggle callbacks, and `onViewRecycled` request cancellation to eliminate image glitches.
- **`HistoryFragment.java` & `FavoritesFragment.java`**: Implements responsive fragment controllers managing swipe-to-refresh lifecycles and empty-state switching.
- **`DesignDetailActivity.java`**: Implements comprehensive concept inspection, debounced action button dispatching, and two-phase delete confirmation.
- **`ShareHelper.java`**: Implements AndroidX FileProvider packaging and Sharesheet invocation.

---

# CHAPTER 23: TESTING STRATEGY AND TEST RESULTS

### 23.1 Testing Methodology & Environment
To ensure technical reliability and automated verification in the absence of continuous physical device deployment, the engineering team executed a **multi-tiered testing methodology**:
1. **Automated JVM Test Double Suites**: High-speed, deterministic unit and integration test suites executed against comprehensive Android API test doubles (`Context`, `Intent`, `ContentResolver`, `FileProvider`, `RecyclerView`, `Toast`).
2. **Schema & Security Verification**: Direct programmatic validation of Firestore serialization, deserialization, JSON field constraints, and security rule logic.
3. **Threading & Concurrency Verification**: Asynchronous latch testing (`CountDownLatch`, `CompletableFuture`) verifying thread pool execution, ANR avoidance, and single-invocation callback delivery.
4. **Physical Device / Emulator Verification**: Manual end-to-end verification of hardware touch interactions, camera capture, native Sharesheet dispatching, and MediaStore gallery indexing executed on Android Virtual Devices (AVD) running Android 14 (API 34) and Android 9 (API 28).

### 23.2 Phase-by-Phase Test Results

```
========================================================================================
                      CUMULATIVE TEST SUITE VERIFICATION REPORT
========================================================================================
Phase 1: Design Entity Model & Serialization Verification ............ 11 / 11 PASSED
Phase 2: Local Storage Engine & MediaStore Export Verification ....... 13 / 13 PASSED
Phase 3: Cloud Firestore Repository & Security Verification .......... 13 / 13 PASSED
Phase 4: History, Favorites & Detail Presentation Layer .............. 18 / 18 PASSED
Phase 5: MediaStore Download & AndroidX FileProvider Share ........... 16 / 16 PASSED
----------------------------------------------------------------------------------------
CUMULATIVE PART 4 TEST RESULTS:                                        71 / 71 PASSED (100%)
========================================================================================
```

### 23.3 Comprehensive Test Execution Matrix

| Test Suite | Test Identifier & Description | Verified Invariant / Behavior | Result |
|---|---|---|---|
| **Phase 1: Design Entity** | `testEmptyConstructorDefaults` | Firestore empty constructor initializes non-null defaults | **PASS** |
| | `testAuthoritative10FieldConstructor` | Canonical 10-parameter constructor binds all fields accurately | **PASS** |
| | `testExtended11FieldConstructorWithTitle` | Custom title preserved or defaulted to `"{style} {roomType}"` | **PASS** |
| | `testGettersAndSetters` | Standard JavaBeans getters and setters operate correctly | **PASS** |
| | `testFirestoreSerializationMapping` | Serializes cleanly to Firestore document key-value map | **PASS** |
| | `testFirestoreDeserializationWithCreatedAt` | Deserializes canonical `createdAt` millisecond timestamp | **PASS** |
| | `testFirestoreDeserializationWithTimestampAlias` | Deserializes legacy `timestamp` alias field interoperability | **PASS** |
| | `testMissingOptionalFieldsFallback` | Handles null/missing Firestore fields with defensive defaults | **PASS** |
| | `testNullSafetyAndDefensiveDefaults` | Prevents NullPointerExceptions on null constructor arguments | **PASS** |
| | `testEqualityAndHashCode` | Document ID-based equality and hashcode adherence | **PASS** |
| | `testJavaSerializationRoundTrip` | Intent `Serializable` interface round-trip integrity | **PASS** |
| **Phase 2: Local Storage** | `test1_SuccessfulInternalImagePersistence` | Promotes cached temporary image to permanent private storage | **PASS** |
| | `test2_MissingSourceFile` | Invokes error callback on non-existent source file | **PASS** |
| | `test3_InvalidOrEmptySourcePath` | Rejects null or blank source paths | **PASS** |
| | `test4_DestinationDirectoryCreation` | Automatically creates `/files/designs/` directory on first write | **PASS** |
| | `test5_UniqueFilenamesForRepeatedSaves` | Generates distinct filenames for repeated save operations | **PASS** |
| | `test6_OriginalSourceRemainsUnchanged` | Asserts source image binary is not modified during persistence | **PASS** |
| | `test7_NoPartialDestinationRemainsAfterFailure` | Cleans up incomplete `.part` files if stream write fails | **PASS** |
| | `test8_SuccessfulMediaStoreExportApi29Plus` | Scoped Storage export to `Pictures/AIInteriorDesign` (API 29+) | **PASS** |
| | `test8b_SuccessfulMediaStoreExportLegacyApi28` | Legacy MediaStore export compatibility (API 26–28) | **PASS** |
| | `test9_MediaStoreCleanupAfterFailedExport` | Purges MediaStore entry via `delete()` if stream fails | **PASS** |
| | `test10_CallbackInvokedOnlyOnce` | Single-invocation atomic guard prevents duplicate callbacks | **PASS** |
| | `test11_IsImageStoredValidation` | Path inspection accurately verifies disk file existence | **PASS** |
| | `test12_SafeDeletionCannotRemoveOutsideDesignsDirectory` | Path traversal protection prevents deleting outside `/designs/` | **PASS** |
| **Phase 3: Firestore Repo** | `test1_SuccessfulDesignCreation` | Creates design document under `users/{uid}/designs/{id}` | **PASS** |
| | `test2_UnauthenticatedSaveRejection` | Blocks save operation when user is not authenticated | **PASS** |
| | `test3_UidMismatchRejection` | Blocks save operation if design UID does not match auth UID | **PASS** |
| | `test4_FetchingUserSpecificDesigns` | Queries user-specific subcollection sorted newest-first | **PASS** |
| | `test5_FetchingFavoritesOnly` | Queries only documents where `isFavorite == true` | **PASS** |
| | `test6_UpdatingFavoriteWithoutChangingOtherFields` | Mutates only `isFavorite`, preserving all other document data | **PASS** |
| | `test7_FetchingSingleDesign` | Retrieves individual design document by ID | **PASS** |
| | `test8_DeletingOwnedDesign` | Deletes owned design document successfully | **PASS** |
| | `test9_PreventingCrossUserReads` | Security rule simulation denies reading other users' subcollections | **PASS** |
| | `test10_PreventingCrossUserWrites` | Security rule simulation denies writing to other users' paths | **PASS** |
| | `test11_RejectingInvalidSchemaFields` | Rejects document creation with malformed data types | **PASS** |
| | `test12_CallbacksExecuteCorrectlyAndOnlyOnce` | Repository callbacks deliver results exactly once to main looper | **PASS** |
| | `test13_EnsuringNoAutomaticSaveBehaviorExists` | Verifies repository never auto-saves without explicit invocation | **PASS** |
| **Phase 4: History & UI** | `test1_HistoryFragment_InitialLoad_Success` | Populates adapter with retrieved design list | **PASS** |
| | `test2_HistoryFragment_EmptyState` | Empty list activates empty state placeholder layout | **PASS** |
| | `test3_HistoryFragment_ErrorHandling` | Displays error toast feedback upon query failure | **PASS** |
| | `test4_FavoritesFragment_InitialLoad_Success` | Populates favorites adapter strictly with bookmarked designs | **PASS** |
| | `test5_FavoritesFragment_EmptyState` | Empty favorites displays bookmark-specific placeholder | **PASS** |
| | `test6_FavoritesFragment_RemoveUnfavoritedItem` | Un-favoriting removes card dynamically from favorites view | **PASS** |
| | `test7_ChronologicalOrdering_NewestFirst` | Asserts newest millisecond timestamp appears first | **PASS** |
| | `test8_DesignAdapter_DataBinding` | Binds derived title, room type, style, and formatted date | **PASS** |
| | `test9_DesignAdapter_FavoriteIconBinding` | Toggles filled vs border favorite icon based on state | **PASS** |
| | `test10_DesignAdapter_MissingImageFallback` | Missing local file activates `"Image unavailable on this device"` | **PASS** |
| | `test11_DesignDetailActivity_IntentLoading_And_ViewBinding` | Parses serialized `Design` Intent extra successfully | **PASS** |
| | `test12_DesignDetailActivity_MissingImageFallback` | Detail screen displays fallback banner when files missing | **PASS** |
| | `test13_DesignDetailActivity_FavoriteToggle_Success` | Detail screen flips favorite status and updates UI | **PASS** |
| | `test14_DesignDetailActivity_FavoriteToggle_RollbackOnFailure` | Reverts UI state if Firestore update fails | **PASS** |
| | `test15_DesignDetailActivity_FavoriteDebouncing` | Blocks rapid concurrent clicks while toggle is pending | **PASS** |
| | `test16_TwoPhaseDelete_Success` | Deletes Firestore record and purges local generated image | **PASS** |
| | `test17_TwoPhaseDelete_PartialFailureReporting` | Reports partial failure if local file cleanup fails | **PASS** |
| | `test18_Adapter_RecyclingGlideCleanup` | Calls `Glide.with(context).clear()` on recycled view holders | **PASS** |
| **Phase 5: Download/Share** | `test1_ValidGeneratedImageSharing` | Creates valid chooser intent for existing image | **PASS** |
| | `test2_MissingImageFileHandling` | Invokes `onError` with `FileNotFoundException` on missing file | **PASS** |
| | `test3_InvalidImagePathHandling` | Rejects null or blank path with `IllegalArgumentException` | **PASS** |
| | `test4_FileProviderUriAuthority` | Asserts URI authority matches `${applicationId}.fileprovider` | **PASS** |
| | `test5_CorrectMimeTypeResolution` | Resolves `image/png` for PNG and `image/jpeg` for JPG | **PASS** |
| | `test6_ActionSendIntentConfiguration` | Verifies intent action is `Intent.ACTION_SEND` | **PASS** |
| | `test7_ExtraStreamAttachment` | Verifies `content://` URI is attached to `EXTRA_STREAM` | **PASS** |
| | `test8_ReadUriPermissionFlag` | Asserts `FLAG_GRANT_READ_URI_PERMISSION` is set | **PASS** |
| | `test9_ChooserCreation` | Verifies system chooser wraps share intent with custom title | **PASS** |
| | `test10_NoRawFileUriExposure` | Invariant: strictly forbids raw `file://` URI scheme | **PASS** |
| | `test11_DownloadSuccessCallback` | MediaStore export completes successfully with public gallery URI | **PASS** |
| | `test12_DownloadFailureCallback` | MediaStore export triggers `onError` upon missing source file | **PASS** |
| | `test13_RepeatedTapPrevention` | Debouncing flags prevent duplicate simultaneous export/share | **PASS** |
| | `test14_CorrectGeneratedImageSelection` | Export/Share targets generated concept, never original photo | **PASS** |
| | `test15_PreservationOfOriginalSourceImage` | Original source image file remains unaltered on disk | **PASS** |
| | `test16_ApiLevelCompatibility` | Verifies Scoped Storage logic branches cleanly across API levels | **PASS** |

---

# CHAPTER 24: REQUIREMENTS TRACEABILITY

The following matrix maps every functional and non-functional requirement defined in the approved SRS v1.2 to its implementation source class and corresponding automated test case:

| Requirement ID | Description | Primary Implementing Class | Automated Test Verification |
|---|---|---|---|
| **FR-AUTH-01** | User Registration | `SignupActivity.java`, `AuthManager.java` | System Test / Android AVD Verification |
| **FR-AUTH-02** | User Login | `LoginActivity.java`, `AuthManager.java` | System Test / Android AVD Verification |
| **FR-AUTH-03** | Persistent Session | `SplashActivity.java`, `AuthManager.java` | System Test / Android AVD Verification |
| **FR-INP-01/02** | Photo Capture/Gallery | `ImagePickerHelper.java`, `NewDesignActivity.java` | System Test / Android AVD Verification |
| **FR-INP-03** | Image Downscaling | `ImagePickerHelper.java` | Subsystem Test / AVD Verification |
| **FR-SEL-01..03** | Design Parameters | `NewDesignActivity.java`, `PromptBuilder.java` | Subsystem Test / AVD Verification |
| **FR-GEN-01** | AI Transformation | `AiClient.java`, `AiApiService.java` | Integration Test / Mock API Server |
| **FR-GEN-03** | Comparison Slider | `BeforeAfterView.java`, `ResultActivity.java` | System Test / Android AVD Verification |
| **FR-CST-01/02** | Room Customization | `CustomizeBottomSheet.java`, `ResultActivity.java` | Subsystem Test / Anchor Photo Verification |
| **FR-VER-01** | Version History Stack | `DesignVersionManager.java` | Unit Test / Stack Index Verification |
| **FR-SAV-01** | Explicit Persistence | `ResultActivity.java`, `DesignRepository.java` | `test13_EnsuringNoAutomaticSaveBehaviorExists` |
| **FR-HIST-01** | History Listing | `HistoryFragment.java`, `DesignRepository.java` | `test1_HistoryFragment_InitialLoad_Success` |
| **FR-HIST-02** | Detailed Inspection | `DesignDetailActivity.java` | `test11_DesignDetailActivity_IntentLoading_And_ViewBinding` |
| **FR-FAV-01** | Favorite Toggling | `DesignRepository.java`, `DesignDetailActivity.java` | `test6_UpdatingFavoriteWithoutChangingOtherFields` |
| **FR-FAV-02** | Filtered Favorites | `FavoritesFragment.java`, `DesignRepository.java` | `test4_FavoritesFragment_InitialLoad_Success` |
| **FR-DEL-01** | Two-Phase Deletion | `DesignDetailActivity.java`, `LocalImageStore.java` | `test16_TwoPhaseDelete_Success` |
| **FR-DLS-01** | Gallery Download | `LocalImageStore.java`, `DesignDetailActivity.java` | `test8_SuccessfulMediaStoreExportApi29Plus`, `test11` |
| **FR-DLS-02** | Secure Sharing | `ShareHelper.java`, `DesignDetailActivity.java` | `test1_ValidGeneratedImageSharing`, `test10` |
| **NFR-SEC-01** | Firestore User Isolation | `firestore.rules` | `test9_PreventingCrossUserReads`, `test10` |
| **NFR-SEC-02** | Path Traversal Safety | `LocalImageStore.java` | `test12_SafeDeletionCannotRemoveOutsideDesignsDirectory` |
| **NFR-SEC-03** | FileProvider Safety | `ShareHelper.java`, `file_paths.xml` | `test4_FileProviderUriAuthority`, `test10` |
| **NFR-PERF-01** | 60fps & Async Threads | `LocalImageStore.java`, `DesignRepository.java` | `test10_CallbackInvokedOnlyOnce`, Thread Validation |
| **NFR-PERF-02** | Glide Caching | `DesignAdapter.java`, `DesignDetailActivity.java` | `test18_Adapter_RecyclingGlideCleanup` |

---

# CHAPTER 25: SECURITY AND PRIVACY CONSIDERATIONS

### 25.1 Threat Modeling & Countermeasures

| Threat Vector | Potential Vulnerability | Implemented Architectural Countermeasure |
|---|---|---|
| **Cross-User Data Leaks** | Malicious client accessing other users' design documents in Cloud Firestore | Granular security rules enforcing `request.auth.uid == userId` for all read, write, and delete operations. |
| **Unauthorized Metadata Mutation** | Malicious client tampering with creation timestamps, prompts, or user IDs | Firestore security rules strictly limit updates to the `isFavorite` boolean field via `.affectedKeys().hasOnly(['isFavorite'])`. |
| **Filesystem Path Traversal** | Path manipulation (e.g., `../../system/file`) attempting to delete or access arbitrary OS files | `LocalImageStore.deleteStoredImage()` canonicalizes all paths and asserts `targetFile.startsWith(designsDir)`. |
| **FileUriExposedException / Data Leak** | Passing raw `file://` URIs to external applications leaking sandboxed directory paths | AndroidX `FileProvider` encapsulates private files as opaque `content://` URIs with temporary, granular read grants. |
| **Over-Privileged File Provider** | Exposing entire device storage or application sandbox through FileProvider | `file_paths.xml` restricts provider visibility exclusively to the private `<files-path path="designs/" />` directory. |
| **Public Storage Pollution** | Transient sharing operations leaving orphaned copies in public directories | Direct content streaming via FileProvider without writing intermediary temporary copies to public storage. |
| **Unintended Loss of User Media** | Deletion operations purging original camera photos | Two-phase deletion protocol deletes Cloud Firestore metadata and generated concepts while strictly preserving original room photos. |

---

# CHAPTER 26: LIMITATIONS AND OPEN ISSUES

In accordance with rigorous academic integrity standards, the following technical limitations and open architectural issues are explicitly documented:

### 26.1 Documented Open Architectural Issues
1. **OI-03: Cloud Image Storage vs. Local Private Baseline**:
   - *Status*: **Approved Baseline Implemented (Option A); Option B Unresolved**.
   - *Detail*: High-resolution image binaries are stored locally in private application flash storage (`/files/designs/`), with local path strings stored in Firestore. Cloud binary synchronization via Firebase Storage remains an unresolved enhancement for future enterprise scaling.
2. **OI-25: `BeforeAfterView.setImages` Parameter Signatures**:
   - *Status*: **Resolved in Implementation**.
   - *Detail*: SDS v1.0 initially debated whether `setImages()` should accept raw in-memory `Bitmap` objects or local `String` filesystem paths / content `Uri` references. The implementation standardized on local filesystem paths and URI strings decoded via Glide to prevent UI-thread heap exhaustion.
3. **OI-26: Secondary Device Missing-Image Handling**:
   - *Status*: **Resolved via Defensive UX Fallback**.
   - *Detail*: Because image binaries reside on the generating device's local disk, logging into the account on a secondary device retrieves Firestore metadata but lacks the local image files. The system gracefully detects missing files via `LocalImageStore.isImageStored()` and renders a fallback banner reading *"Image unavailable on this device"* without crashing.
4. **OI-33: Production AI API Key Sequestration & Backend Proxy**:
   - *Status*: **Proposed / Pending Production Deployment**.
   - *Detail*: In student development and prototype testing, API keys are sequestered in `local.properties` (excluded from Git). For commercial production deployment, a dedicated serverless backend proxy (e.g., Firebase Cloud Functions) must be established to guard API secrets against client reverse-engineering.

### 26.2 System Limitations
- **Resolution Constraint**: Generative AI endpoints return images synthesized at a maximum resolution of 1024x1024 pixels, which may exhibit minor scaling blur when rendered on ultra-high-density tablet displays.
- **Network Dependency**: AI transformation, regeneration, and initial Cloud Firestore synchronization require an active internet connection. (Offline mode is supported for browsing previously cached history and favorites).
- **Physical Geometry Blindness**: Diffusion-based 2D image-to-image synthesis lacks 3D metric scene depth awareness, occasionally generating furniture scales that are visually plausible but physically tight within narrow architectural quarters.

---

# CHAPTER 27: FUTURE ENHANCEMENTS

1. **Firebase Storage / AWS S3 Binary Synchronization**: Extend the storage engine to upload image binaries to secure cloud storage buckets, storing public/authenticated HTTPS URLs in Firestore to enable full multi-device synchronization.
2. **Augmented Reality (AR) True-Scale Measurement**: Integrate Google ARCore to capture 3D point cloud meshes of the room, allowing real-world metric dimensions (room height, floor area) to be injected into generative prompts.
3. **E-Commerce & Retail Product Mapping**: Partner with furniture retailers to perform reverse image search and semantic embedding matching on generated items, presenting users with direct purchasing links.
4. **Architectural Floor Plan Generation**: Implement automated 2D floor plan synthesis derived from transformed room concepts.
5. **Multi-User Collaborative Mood Boards**: Establish shared family/designer workspaces where multiple authenticated users can view, comment on, and vote on room design variations in real time.

---

# CHAPTER 28: TEAM CONTRIBUTIONS AND WORK DIVISION

The development of the AI Interior Design application was executed in strict accordance with the approved **Project Work Division** document:

```
+---------------------------------------------------------------------------------------+
|                                  PROJECT TEAM ROSTER                                  |
|                 Shifa Tameer-e-Millat University — Department of Computing            |
+---------------------------------------------------------------------------------------+
| Member 1: Laraib Safdar (BSCS-24F-0193)          --> Subsystem Part 4 & Final Reports |
| Member 2: Haris Faisal (BSCS-24F-0190)           --> Subsystem Part 2                |
| Member 3: Muhammad Usman Siddique (BSCS-24F-0204) --> Subsystem Part 3                |
| Member 4: Dildar Ali (BSCS-24F-0213)             --> Subsystem Part 1                |
+---------------------------------------------------------------------------------------+
```

### 28.1 Detailed Member Ownership & Responsibilities

#### Laraib Safdar (BSCS-24F-0193) — Subsystem Engineer (Part 4) & Lead Author:
- **Assigned Subsystem**: Part 4 — Database, History, Favorites, Download & Share.
- **Delivered Java Classes**: `Design.java`, `DesignRepository.java`, `LocalImageStore.java`, `ShareHelper.java`, `DesignAdapter.java`, `HistoryFragment.java`, `FavoritesFragment.java`, `DesignDetailActivity.java`.
- **Delivered Resources**: `fragment_history.xml`, `fragment_favorites.xml`, `item_design_card.xml`, `activity_design_detail.xml`, `file_paths.xml`, `ic_download.xml`, `ic_share.xml`.
- **Database Rules**: Authored, deployed, and verified Cloud Firestore security rules (`firestore.rules`).
- **Academic Deliverables**: Authored Phase 1–5 Implementation Reports, Test Reports, and Integration Contracts; compiled the comprehensive Final Project Report; created the Final Presentation Deck.

#### Muhammad Usman Siddique (BSCS-24F-0204) — Subsystem Engineer (Part 3):
- **Assigned Subsystem**: Part 3 — Result Customization, Design Versioning & Undo/Redo Engine.
- **Delivered Java Classes**: `ResultActivity.java`, `CustomOptions.java`, `CustomizeBottomSheet.java`, `DesignVersionManager.java`.
- **Delivered Deliverables**: Implemented transformation result presentation, customization bottom sheet dialog, and session-level Undo/Redo version stack adhering to the Anchor Photo Preservation Principle.

#### Haris Faisal (BSCS-24F-0190) — Subsystem Engineer (Part 2):
- **Assigned Subsystem**: Part 2 — Photo Capture, Room & Style Selection, Prompt Builder & AI Client.
- **Delivered Java Classes**: `NewDesignActivity.java`, `ImagePickerHelper.java`, `PromptBuilder.java`, `AiApiService.java`, `AiClient.java`, `ApiConfig.java`.
- **Delivered Deliverables**: Implemented camera/gallery picking, client-side downscaling (1024px), dynamic prompt compilation, and Retrofit AI REST communication.

#### Dildar Ali (BSCS-24F-0213) — Subsystem Engineer (Part 1):
- **Assigned Subsystem**: Part 1 — App Shell, Firebase Authentication, Theme & Comparison View.
- **Delivered Java Classes**: `SplashActivity.java`, `SignupActivity.java`, `LoginActivity.java`, `HomeActivity.java`, `ProfileFragment.java`, `AuthManager.java`, `BeforeAfterView.java`, `Constants.java`.
- **Delivered Deliverables**: Implemented Firebase Authentication lifecycle, session persistence, bottom navigation container, global theme palettes, and touch comparison slider view.

---

# CHAPTER 29: CONCLUSION

The **AI Interior Design Mobile Application** successfully demonstrates the practical convergence of native mobile software engineering and generative deep learning to solve a real-world visualization barrier in home remodeling. By leveraging modern Android architectural patterns, declarative UI design, Google Firebase Authentication, Cloud Firestore NoSQL persistence, and sandboxed image storage, the engineering team produced a performant, reliable, and user-centric application.

Throughout the development lifecycle, the team adhered strictly to software engineering best practices:
- Establishing unambiguous requirement baselines in SRS v1.2 and SDS v1.0.
- Defining formal subsystem boundaries and integration contracts across the four student engineers.
- Upholding critical technical invariants: anchor photo preservation during customization, explicit user-driven persistence, Scoped Storage compliance, path-traversal safety, and complete elimination of raw `file://` URI exposure.
- Executing an exhaustive automated verification strategy culminating in **71 passed tests out of 71 executed scenarios (100% pass rate)**.

The project stands as a fully realized, academically rigorous capstone software engineering deliverable, fulfilling all academic commitments made to the Department of Computing at Shifa Tameer-e-Millat University.

---

# CHAPTER 30: REFERENCES

1. Google Developers, *"Android Architecture Components & Guide to App Architecture,"* Android Developers Documentation, 2024. [Online]. Available: https://developer.android.com/topic/architecture
2. Google Firebase, *"Cloud Firestore Security Rules & Data Modeling,"* Firebase Documentation, 2024. [Online]. Available: https://firebase.google.com/docs/firestore
3. Google Developers, *"Data and File Storage Overview & Scoped Storage Architecture,"* Android Developers Documentation, 2024. [Online]. Available: https://developer.android.com/training/data-storage
4. AndroidX Core Team, *"FileProvider Class Reference & Sharing Content Securely,"* Android Jetpack Documentation, 2024. [Online]. Available: https://developer.android.com/reference/androidx/core/content/FileProvider
5. Bumptech, *"Glide: Fast and Efficient Image Loading for Android,"* GitHub Repository Documentation, 2024. [Online]. Available: https://github.com/bumptech/glide
6. Square Open Source, *"Retrofit: A Type-Safe HTTP Client for Android and Java,"* Square Open Source Documentation, 2024. [Online]. Available: https://square.github.io/retrofit/
7. R. Rombach, A. Blattmann, D. Lorenz, P. Esser, and B. Ommer, *"High-Resolution Image Synthesis with Latent Diffusion Models,"* in Proceedings of the IEEE/CVF Conference on Computer Vision and Pattern Recognition (CVPR), 2022, pp. 10684–10695.
8. Gamma, E., Helm, R., Johnson, R., and Vlissides, J., *"Design Patterns: Elements of Reusable Object-Oriented Software,"* Addison-Wesley Professional, 1994.
9. Martin, R. C., *"Clean Architecture: A Craftsman's Guide to Software Structure and Design,"* Prentice Hall, 2017.
10. Shifa Tameer-e-Millat University, *"Department of Computing: Capstone Project Guidelines and Regulations,"* STMU Academic Publications, Islamabad, Pakistan, 2026.

---

# CHAPTER 31: APPENDICES

### Appendix A: Gradle Build Configuration
Key dependencies declared within `app/build.gradle`:
- `com.google.firebase:firebase-auth:22.3.1`
- `com.google.firebase:firebase-firestore:24.10.3`
- `com.github.bumptech.glide:glide:4.16.0`
- `com.squareup.retrofit2:retrofit:2.9.0`
- `com.squareup.retrofit2:converter-gson:2.9.0`
- `com.squareup.okhttp3:okhttp:4.12.0`
- `androidx.swiperefreshlayout:swiperefreshlayout:1.1.0`
- `com.google.android.material:material:1.11.0`

### Appendix B: Android Permissions Matrix
Declared in `AndroidManifest.xml`:
- `android.permission.INTERNET`: Required for AI generation API and Cloud Firestore synchronization.
- `android.permission.ACCESS_NETWORK_STATE`: Required to monitor connectivity and avoid unhandled socket drops.
- `android.permission.CAMERA`: Required for capturing live room photographs in Part 2.
- `android.permission.READ_MEDIA_IMAGES`: Required on Android 13+ (API 33+) for gallery photo selection.
- `android.permission.READ_EXTERNAL_STORAGE` (`maxSdkVersion="32"`): Required on Android 12 and below.
- `android.permission.WRITE_EXTERNAL_STORAGE` (`maxSdkVersion="28"`): Required for legacy MediaStore export on Android 9 and below.

### Appendix C: Test Suite Execution Command
To execute the complete 71-test verification suite across all five implementation phases:
```powershell
javac -d test-bin -cp "test-bin;test-stubs;app/src/main/java" (Get-ChildItem -Path "app\src\test" -Recurse -Filter "*.java" | ForEach-Object { $_.FullName })
java -cp "test-bin;test-stubs;app/src/main/java" com.example.aiinteriordesign.data.DesignTest
java -cp "test-bin;test-stubs;app/src/main/java" com.example.aiinteriordesign.data.LocalImageStoreTest
java -cp "test-bin;test-stubs;app/src/main/java" com.example.aiinteriordesign.data.DesignRepositoryTest
java -cp "test-bin;test-stubs;app/src/main/java" com.example.aiinteriordesign.history.HistoryUiTest
java -cp "test-bin;test-stubs;app/src/main/java" com.example.aiinteriordesign.data.ShareDownloadTest
```

---
*End of Final Project Report — AI Interior Design Mobile Application*
