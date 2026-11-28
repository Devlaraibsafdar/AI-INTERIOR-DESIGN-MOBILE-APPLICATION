# SOFTWARE DESIGN SPECIFICATION

## AI INTERIOR DESIGN – MOBILE APPLICATION

*"Smart Designs for Better Spaces"*

---

| | |
|---|---|
| **University** | Shifa Tameer-e-Millat University |
| **Department** | Department of Computing |
| **Course** | Mobile Application Development |
| **Semester** | 5th Semester |
| **Instructor** | Sir Shaban |
| **Platform** | Android |
| **Programming Language / UI** | Java / XML |
| **IDE** | Android Studio |
| **Document** | Software Design Specification (SDS) |
| **Version** | 1.0 |
| **Date** | 27 November 2026 |
| **Reference Document** | Approved Software Requirements Specification (`SRS.md` Version 1.2) |

**Project Team**

| # | Team Member | Registration Number | Assigned Project Role / Module Area |
|---|---|---|---|
| 1 | Laraib Safdar | BSCS-24F-0193 | Part 4: Firestore, Save, History, Favorites, Download and Share |
| 2 | Muhammad Usman Siddique | BSCS-24F-0204 | Part 3: Result Screen, Customization and Undo/Redo |
| 3 | Haris Faisal | BSCS-24F-0190 | Part 2: Photo Upload, Selection and AI Generation |
| 4 | Dildar Ali | BSCS-24F-0213 | Part 1: App Setup, Authentication and Comparison View |

---

## Document Control

| Item | Detail |
|---|---|
| Document title | Software Design Specification – AI Interior Design Mobile Application |
| File name | `SDS.md` |
| Version | 1.0 |
| Status | Initial Release for Instructor Review and Implementation Baseline |
| Documentation standard | IEEE 1016-2009 Standard for Information Technology — Systems Design — Software Design Descriptions |
| Primary source of truth | Approved Software Requirements Specification (`SRS.md` Version 1.2) |
| Foundational sources | `MAD-proposal.docx`, `Project_Work_Division.docx` |

**Revision History**

| Version | Date | Author(s) | Description |
|---|---|---|---|
| 1.0 | 27 November 2026 | Laraib Safdar, Muhammad Usman Siddique, Haris Faisal, Dildar Ali | Initial complete Software Design Specification (SDS) detailing architecture, components, modules, screen designs, data schemas, classes, workflows, and external interfaces based on approved SRS Version 1.2. |

**Approval**

| Role | Name | Signature | Date |
|---|---|---|---|
| Instructor | Sir Shaban | _____________________ | ____________ |

---

## Table of Contents

- [1. Introduction](#1-introduction)
  - [1.1 Purpose of the SDS](#11-purpose-of-the-sds)
  - [1.2 Project Scope](#12-project-scope)
  - [1.3 Intended Audience](#13-intended-audience)
  - [1.4 Relationship Between SRS and SDS](#14-relationship-between-srs-and-sds)
  - [1.5 Definitions, Acronyms and Abbreviations](#15-definitions-acronyms-and-abbreviations)
  - [1.6 References](#16-references)
- [2. System Overview](#2-system-overview)
  - [2.1 Project Overview](#21-project-overview)
  - [2.2 Product Perspective](#22-product-perspective)
  - [2.3 Main Application Features](#23-main-application-features)
  - [2.4 User Roles and Personas](#24-user-roles-and-personas)
  - [2.5 Operating Environment](#25-operating-environment)
  - [2.6 Technology Stack](#26-technology-stack)
  - [2.7 Design Constraints and Assumptions](#27-design-constraints-and-assumptions)
- [3. Architectural Design](#3-architectural-design)
  - [3.1 High-Level Architecture](#31-high-level-architecture)
  - [3.2 Layered Architectural Model](#32-layered-architectural-model)
  - [3.3 Component Architecture Subsystems](#33-component-architecture-subsystems)
  - [3.4 Component Dependency and Interaction Model](#34-component-dependency-and-interaction-model)
  - [3.5 Android Package Organization](#35-android-package-organization)
- [4. Detailed Module Design](#4-detailed-module-design)
  - [4.1 Module A: Authentication Module (Part 1 - Laraib Safdar)](#41-module-a-authentication-module-part-1-laraib-safdar)
  - [4.2 Module B: Home and Navigation Module (Part 1 - Laraib Safdar)](#42-module-b-home-and-navigation-module-part-1-laraib-safdar)
  - [4.3 Module C: Image Upload Module (Part 2 - Haris Faisal)](#43-module-c-image-upload-module-part-2-muhammad-usman-siddique)
  - [4.4 Module D: Design Selection Module (Part 2 - Haris Faisal)](#44-module-d-design-selection-module-part-2-muhammad-usman-siddique)
  - [4.5 Module E: AI Image Generation Module (Part 2 - Haris Faisal)](#45-module-e-ai-image-generation-module-part-2-muhammad-usman-siddique)
  - [4.6 Module F: Before/After Comparison Module (Part 1 - Laraib Safdar / Part 3 - Muhammad Usman Siddique)](#46-module-f-beforeafter-comparison-module-part-1-laraib-safdar-part-3-haris-faisal)
  - [4.7 Module G: Customization Module (Part 3 - Muhammad Usman Siddique)](#47-module-g-customization-module-part-3-haris-faisal)
  - [4.8 Module H: Undo/Redo and Version Management Module (Part 3 - Muhammad Usman Siddique)](#48-module-h-undoredo-and-version-management-module-part-3-haris-faisal)
  - [4.9 Module I: Save Design Module (Part 4 - Dildar Ali)](#49-module-i-save-design-module-part-4-dildar-ali)
  - [4.10 Module J: History and Favorites Module (Part 4 - Dildar Ali)](#410-module-j-history-and-favorites-module-part-4-dildar-ali)
  - [4.11 Module K: Download and Share Module (Part 4 - Dildar Ali)](#411-module-k-download-and-share-module-part-4-dildar-ali)
- [5. UI and Screen Design](#5-ui-and-screen-design)
  - [5.1 Screen Flow and Navigation Architecture](#51-screen-flow-and-navigation-architecture)
  - [5.2 Screen Inventory (SCR-01 to SCR-13)](#52-screen-inventory-scr-01-to-scr-13)
  - [5.3 Detailed Screen Layouts and Wireframe Specifications](#53-detailed-screen-layouts-and-wireframe-specifications)
- [6. Database and Data Design](#6-database-and-data-design)
  - [6.1 Cloud Firestore Data Architecture](#61-cloud-firestore-data-architecture)
  - [6.2 Design Data Model Specification](#62-design-data-model-specification)
  - [6.3 Cloud Firestore Security Rules](#63-cloud-firestore-security-rules)
  - [6.4 Image Storage Architecture, Boundaries and Limitations](#64-image-storage-architecture-boundaries-and-limitations)
  - [6.5 Session and In-Memory Data Lifecycle](#65-session-and-in-memory-data-lifecycle)
- [7. Class and Interface Design](#7-class-and-interface-design)
  - [7.1 UML Class Diagram](#71-uml-class-diagram)
  - [7.2 Shared Java Class Specifications](#72-shared-java-class-specifications)
  - [7.3 Intent Extras Inter-Component Contract](#73-intent-extras-inter-component-contract)
  - [7.4 Activity Lifecycle and State Retention Strategies](#74-activity-lifecycle-and-state-retention-strategies)
- [8. Sequence and Activity Diagrams](#8-sequence-and-activity-diagrams)
  - [8.1 Workflow 1: User Account Registration](#81-workflow-1-user-account-registration)
  - [8.2 Workflow 2: User Login and Session Initialization](#82-workflow-2-user-login-and-session-initialization)
  - [8.3 Workflow 3: Room Image Capture / Selection and Pre-processing](#83-workflow-3-room-image-capture-selection-and-pre-processing)
  - [8.4 Workflow 4: Initial AI Design Generation](#84-workflow-4-initial-ai-design-generation)
  - [8.5 Workflow 5: Design Customization Cycle](#85-workflow-5-design-customization-cycle)
  - [8.6 Workflow 6: Session Undo and Redo](#86-workflow-6-session-undo-and-redo)
  - [8.7 Workflow 7: Save Design to Firestore and Local Storage](#87-workflow-7-save-design-to-firestore-and-local-storage)
  - [8.8 Workflow 8: View Design History](#88-workflow-8-view-design-history)
  - [8.9 Workflow 9: Manage Favorites (Toggle State)](#89-workflow-9-manage-favorites-toggle-state)
  - [8.10 Workflow 10: Delete Saved Design](#810-workflow-10-delete-saved-design)
  - [8.11 Workflow 11: Download Generated Image to Gallery](#811-workflow-11-download-generated-image-to-gallery)
  - [8.12 Workflow 12: Share Generated Image via Android ShareSheet](#812-workflow-12-share-generated-image-via-android-sharesheet)
- [9. API and External Interface Design](#9-api-and-external-interface-design)
  - [9.1 Firebase Authentication Client Interface](#91-firebase-authentication-client-interface)
  - [9.2 Cloud Firestore Database Interface](#92-cloud-firestore-database-interface)
  - [9.3 External AI Image-to-Image Web API Interface (Generic REST Contract)](#93-external-ai-image-to-image-web-api-interface-generic-rest-contract)
  - [9.4 HTTP Client Network Stack (Retrofit / OkHttp)](#94-http-client-network-stack-retrofit-okhttp)
  - [9.5 Glide Image Loading Subsystem](#95-glide-image-loading-subsystem)
  - [9.6 Android MediaStore and FileProvider System Integrations](#96-android-mediastore-and-fileprovider-system-integrations)
- [10. Security and Privacy Design](#10-security-and-privacy-design)
  - [10.1 Authentication and Credential Security](#101-authentication-and-credential-security)
  - [10.2 Firestore Document Authorization and Isolation](#102-firestore-document-authorization-and-isolation)
  - [10.3 API Key Management and Repository Hygiene](#103-api-key-management-and-repository-hygiene)
  - [10.4 Local File System Sandboxing and Permissions](#104-local-file-system-sandboxing-and-permissions)
  - [10.5 Content Sharing Security via FileProvider](#105-content-sharing-security-via-fileprovider)
  - [10.6 Privacy Boundaries and Unresolved Provider Policies](#106-privacy-boundaries-and-unresolved-provider-policies)
- [11. Error Handling and Validation Design](#11-error-handling-and-validation-design)
  - [11.1 Client-Side Input Validation Matrix](#111-client-side-input-validation-matrix)
  - [11.2 Network and AI API Exception Handling](#112-network-and-ai-api-exception-handling)
  - [11.3 Storage and Image Processing Error Recovery](#113-storage-and-image-processing-error-recovery)
  - [11.4 User Feedback and UI Degradation Architecture](#114-user-feedback-and-ui-degradation-architecture)
- [12. Requirements Traceability Matrix (SDS to SRS)](#12-requirements-traceability-matrix-sds-to-srs)
- [13. Open Design Issues and TBD Decisions](#13-open-design-issues-and-tbd-decisions)
- [14. Appendices](#14-appendices)
  - [Appendix A: Technical Glossary](#appendix-a-technical-glossary)
  - [Appendix B: Index of Design Diagrams](#appendix-b-index-of-design-diagrams)
  - [Appendix C: Class and Component Index](#appendix-c-class-and-component-index)
  - [Appendix D: Complete Data Dictionary](#appendix-d-complete-data-dictionary)
  - [Appendix E: Work Division and Team Implementation Ownership](#appendix-e-work-division-and-team-implementation-ownership)
  - [Appendix F: Document References](#appendix-f-document-references)

---

# 1. Introduction

## 1.1 Purpose of the SDS
This Software Design Specification (SDS) provides the definitive technical architecture, component breakdown, module designs, class structures, database schemas, and interface definitions for the **AI Interior Design Mobile Application**. Following the successful approval of the Software Requirements Specification (`SRS.md` Version 1.2), this document serves as the bridge between functional requirements and physical code implementation in Android Studio using Java and XML.

The SDS provides the technical blueprints necessary for the four development team members to build their assigned components concurrently while maintaining seamless integration through shared class interfaces, standardized Intent extras, and uniform error handling protocols.

## 1.2 Project Scope
The AI Interior Design Mobile Application is a standalone Android client application that empowers homeowners, tenants, and interior design enthusiasts to visualize interior transformations of their physical living and working spaces using an external generative Artificial Intelligence image-to-image service.

The scope of this design document covers:
1. Native Android client architecture built on Java and XML layouts.
2. User authentication and credential session management via Firebase Authentication.
3. Media capture and Gallery ingestion with localized image pre-processing (downscaling to ~1024 px longest-side).
4. Room type, style, and color parameter selection and structured prompt synthesis.
5. Background network communication with an external AI image-to-image API.
6. Real-time visual comparison of original and redesign images using a custom split-slider view widget (`BeforeAfterView`).
7. Iterative room customization across six confirmed styling categories (Wall color, Furniture style, Curtains, Lighting, Carpet/flooring, and Decorations), strictly enforcing original-photo re-prompting.
8. In-memory session undo and redo version navigation (`DesignVersionManager`).
9. Cloud Firestore persistence of design metadata under user-isolated documents (`users/{uid}/designs/{designId}`).
10. Local image caching and persistence (`LocalImageStore`), gallery export via Android MediaStore, and secure image sharing via Android FileProvider.

Explicitly **excluded** from the current implementation scope are future enhancements promised in proposal §10 (e.g., 3D mesh rendering, AR measurement tools, product purchasing links, community design feeds, and web/iOS client platforms).

## 1.3 Intended Audience
This document is prepared for:
- **Academic Instructor (Sir Shaban):** To evaluate the structural rigor, architectural soundness, separation of concerns, and technical viability of the team's engineering design for the 5th-semester Mobile Application Development course.
- **Student Development Team:**
  - **Laraib Safdar (Part 4 Owner):** To implement Firestore repositories, data security rules, local disk image persistence (`LocalImageStore`), gallery export, and social sharing.
  - **Muhammad Usman Siddique (Part 3 Owner):** To implement result visualization, customization bottom sheet, original-photo re-prompting, and in-memory version stack navigation (`DesignVersionManager`).
  - **Haris Faisal (Part 2 Owner):** To implement camera/gallery ingestion, prompt synthesis, network infrastructure, and external AI client communication.
  - **Dildar Ali (Part 1 Owner):** To implement authentication, navigation skeleton, themes, and the custom `BeforeAfterView` widget.

## 1.4 Relationship Between SRS and SDS
The approved `SRS.md` (Version 1.2) establishes **WHAT** the system shall do from a behavioral, functional, and contractual standpoint. This SDS establishes **HOW** those requirements are realized through concrete object-oriented designs, Android system services, threading models, data schemas, and UI components.

Every component, class, and method defined herein is directly traceable to the functional requirements (`FR-*`), non-functional requirements (`NFR-*`), interface requirements (`IR-*`), constraints (`CON-*`), and limitations (`LIM-*`) of the SRS, as mapped in the Traceability Matrix (Section 12).

## 1.5 Definitions, Acronyms and Abbreviations

| Term / Abbreviation | Definition |
|---|---|
| **AI** | Artificial Intelligence; specifically the external image-to-image generative diffusion service used to render room redesigns. |
| **API** | Application Programming Interface. |
| **Baseline Architecture** | The confirmed software structure defined in `Project_Work_Division.docx`, comprising single-image `Design` entities and session-only version stacks. |
| **Customization** | Modifying styling preferences across the six confirmed categories to trigger a new full-room redesign generated from the **original image**. |
| **Design Version** | An individual generated image variation produced during an active session and maintained in-memory by `DesignVersionManager`. |
| **FileProvider** | Android Jetpack component used to securely expose private internal app files to external apps via `content://` URIs. |
| **Firestore** | Cloud Firestore; Google's NoSQL document cloud database used to store design metadata at `users/{uid}/designs/{designId}`. |
| **Generated Image** | A full redesigned room photograph generated by the external AI service. |
| **Glide** | Fast and efficient open-source media management and image loading framework for Android. |
| **Intent Extra** | Key-value data passed between Android activities via the `android.content.Intent` mechanism. |
| **LocalImageStore** | Component managing persistent internal disk storage (`context.getFilesDir()`) and gallery export. |
| **MediaStore** | Android system content provider indexing device media files (Photos/Gallery). |
| **Original Image** | The unmodified room photograph provided by the user via Camera or Gallery, downscaled to ~1024 px on its longest side. |
| **RTM** | Requirements Traceability Matrix. |
| **Saved Design** | A persisted design document stored in Cloud Firestore and linked to local backing files via filesystem paths. |
| **TBD** | To Be Determined; an open technical decision requiring formal instructor/team resolution. |
| **UI / UX** | User Interface / User Experience. |

## 1.6 References
1. `SRS.md` – *Software Requirements Specification for AI Interior Design Mobile Application*, Version 1.2, Approved November 27, 2026.
2. `MAD-proposal.docx` – *AI Interior Design Mobile Application Project Proposal*, Shifa Tameer-e-Millat University, Department of Computing.
3. `Project_Work_Division.docx` – *Project Work Division*, Shifa Tameer-e-Millat University, Department of Computing.
4. IEEE Std 1016-2009: *IEEE Standard for Information Technology — Systems Design — Software Design Descriptions*.
5. Android Developer Documentation: *Activity Lifecycle, Intents, FileProvider, MediaStore, and Cloud Firestore for Android* (Google Developers).

---

# 2. System Overview

## 2.1 Project Overview
The AI Interior Design Mobile Application (*"Smart Designs for Better Spaces"*) enables users to capture or select a photo of an existing room (bedroom, living room, kitchen, or home office), choose an architectural design style and preferred color scheme, and generate an AI-rendered visualization of the redesigned space. The application provides immediate side-by-side comparison with the original space, allows iterative customization across six styling categories, provides current-session undo/redo capabilities, and allows users to save, catalog, download, and share their favorite designs.

## 2.2 Product Perspective
The system operates as a native mobile client running on the Android platform. It interacts with cloud infrastructure and local device subsystems across clean architectural boundaries:
- **Cloud Backend Services:** Google Firebase Authentication for identity and session management; Google Cloud Firestore for persistent metadata document storage.
- **External AI Generative Gateway:** Third-party cloud service (provider TBD) accepting downscaled original room images and textual style prompts over HTTPS.
- **Android Operating System APIs:** Camera hardware driver via camera capture intent; Android MediaStore for gallery ingestion and final image export; Android FileProvider for inter-app content URI sharing; internal sandboxed filesystem storage for private bitmap caching.

```mermaid
graph TD
    subgraph Android_Client_Device["Android Client Device (Application Sandbox)"]
        UI["Android UI Layer<br/>(Activities, Fragments, XML)"]
        BL["Business Logic & State Managers<br/>(AuthManager, PromptBuilder, DesignVersionManager)"]
        DAL["Data & Integration Layer<br/>(DesignRepository, LocalImageStore, AiClient)"]
        CACHE[("Private App Storage<br/>context.getFilesDir()")]
    end

    subgraph External_Services["External Cloud & System Services"]
        FAUTH["Firebase Authentication<br/>(OAuth & Token Authority)"]
        FIRESTORE[("Cloud Firestore<br/>users/{uid}/designs/")]
        AIAPI["External AI Image API<br/>(Generative Diffusion Engine - TBD)"]
        MEDIASTORE["Android MediaStore<br/>(System Photo Gallery)"]
        SHAREAPP["External Android Apps<br/>(WhatsApp, Email, Drive via ShareSheet)"]
    end

    UI --> BL
    BL --> DAL
    DAL --> CACHE
    DAL --> FAUTH
    DAL --> FIRESTORE
    DAL --> AIAPI
    DAL --> MEDIASTORE
    DAL --> SHAREAPP
```

## 2.3 Main Application Features
The system features are partitioned across four core modules assigned to the four development team members:

1. **Authentication and Navigation (Part 1 - Laraib Safdar):**
   - User account registration with local format validation.
   - User authentication and persistent login session retention via Firebase Authentication.
   - Centralized navigation shell (`HomeActivity`) housing a 4-tab `BottomNavigationView` (New Design, History, Favorites, Profile).
   - Profile management and authenticated session termination (logout).
   - Custom before-and-after interactive slider comparison widget (`BeforeAfterView`).

2. **Photo Ingestion and AI Generation (Part 2 - Haris Faisal):**
   - Media intake from Android Gallery or Camera hardware with runtime permission handling.
   - In-memory bitmap pre-processing and aspect-ratio-preserving downscaling to ~1024 px on the longest side (`ImagePickerHelper`).
   - Interior space classification (Bedroom, Living Room, Kitchen, Office).
   - Design style selection (Modern, Minimalist, Luxury, Traditional) and accent color selection.
   - Algorithmic prompt synthesis enforcing layout preservation rules (`PromptBuilder`).
   - Asynchronous background execution of AI image-to-image API generation with error handling and retry (`AiClient`).

3. **Result Management, Customization, and Undo/Redo (Part 3 - Muhammad Usman Siddique):**
   - High-fidelity result rendering with image loading management via Glide.
   - Integration of interactive slider comparison (`BeforeAfterView`) on the result screen.
   - Iterative customization modal (`CustomizeBottomSheet`) covering six styling categories: Wall color, Furniture style, Curtains, Lighting, Carpet/flooring, and Decorations (with plants and paintings as sub-options).
   - Strict architectural enforcement: Customization and regeneration requests **always** re-send the downscaled **original room image**, never a previously generated result.
   - In-memory session version stack tracking, supporting non-destructive Undo and Redo navigation (`DesignVersionManager`).

4. **Persistence, History, Favorites, and Export (Part 4 - Dildar Ali):**
   - Cloud Firestore document creation under `users/{uid}/designs/{designId}` representing saved designs.
   - Local sandboxed file persistence via `LocalImageStore`, storing local paths in Firestore.
   - Chronological browsing of saved designs in `HistoryFragment`, ordered newest first.
   - Filtered viewing and toggling of favorite designs in `FavoritesFragment`.
   - Inspection of detailed design metadata and deletion in `DesignDetailActivity`.
   - Exporting generated images to the Android system gallery via MediaStore.
   - Social media and messaging sharing via `FileProvider` and `ACTION_SEND`.

## 2.4 User Roles and Personas
The system defines two primary operational states:
- **Unauthenticated User (Guest):** A user without an active Firebase Authentication session. Restricted strictly to the Splash screen, Sign Up screen, and Login screen. Access to interior design generation, history, and storage is prevented by Android navigation gates.
- **Authenticated User (Owner):** A verified account owner. Holds complete read, write, and delete permissions over their own designs stored in Cloud Firestore under `users/{auth.uid}/designs/`. Cannot inspect, modify, or delete designs owned by other Firebase user IDs.

## 2.5 Operating Environment
- **Target OS:** Android Mobile Operating System.
- **Minimum Supported SDK:** Marked TBD (OI-04); architectural baseline targets Android 7.0 (API Level 24) or Android 8.0 (API Level 26) to ensure broad device compatibility while leveraging modern Android Jetpack libraries.
- **Target SDK:** Android 14 (API Level 34).
- **Physical Device Constraints:** Minimum 2 GB RAM (3 GB+ recommended for bitmap decoding); active Camera sensor or Gallery storage; continuous Wi-Fi or cellular internet connectivity.

## 2.6 Technology Stack
The application is strictly designed around the approved project technology stack:
- **Programming Language:** Java 8+ / Java 11.
- **UI Framework:** Android Native Views defined via XML layouts and themes.
- **Development Tool:** Android Studio (Ladybug / Hedgehog feature releases).
- **Authentication Service:** Firebase Authentication (Email/Password provider).
- **Database Service:** Google Cloud Firestore (Document NoSQL).
- **Image Loading:** Glide v4.16+ library.
- **Networking Stack:** Retrofit 2 or OkHttp 3/4 (Selection TBD under OI-30).
- **JSON Serialization:** Google Gson library.
- **Version Control:** Git with feature-branch workflows hosted on GitHub.

## 2.7 Design Constraints and Assumptions
- **Constraint CON-08 / OI-33:** The AI API secret key is stored in `local.properties` and injected via `BuildConfig` to enforce repository hygiene. It is recognized that client-side inclusion in distributed APKs does not secure the key against reverse engineering; a server-side proxy (e.g., Firebase Cloud Function) represents a future security consideration.
- **Constraint CON-09:** Every customization or regeneration request must use the original downscaled room photo as its input image. Under no circumstances may a previously generated bitmap be fed back into the AI API, preventing recursive compression artifacting.
- **Assumption A-06 / OI-32:** The confirmed baseline `Design` model holds a single `generatedImagePath`. The proposal promises opening customized versions in history; resolving whether each customized version is saved separately in Firestore or whether history displays only final saved designs remains an open team decision (OI-32).
- **Assumption A-07 / OI-03 / OI-26:** Option A (`LocalImageStore`) stores images in `context.getFilesDir()`. These files survive cache clearing, but are removed upon "Clear Data" or uninstallation, and do not sync across devices. Missing local files must gracefully display placeholders (`FR-HIST-009`, `FR-DET-008`). Option B (`Firebase Storage`) remains an unconfirmed architectural alternative.

---

# 3. Architectural Design

## 3.1 High-Level Architecture
The AI Interior Design Mobile Application adopts a classic, robust **Layered Client Architecture** tailored specifically for modern native Android development using Java and XML. This architectural pattern enforces strict separation of concerns, decoupling presentation views from business workflows, and isolating external cloud integrations (Firebase and third-party AI APIs) behind clean service abstractions.

The application operates without a dedicated custom application server in the current academic baseline. Instead, the Android client acts as a direct orchestrator, communicating with Firebase Authentication for identity, Cloud Firestore for document persistence, and the third-party AI service over HTTPS for generative image synthesis.

```mermaid
graph TB
    subgraph Presentation_Layer["1. Presentation Layer (UI & Navigation)"]
        Activities["Android Activities<br/>(Splash, Login, Signup, Home, NewDesign, Result, DesignDetail)"]
        Fragments["Android Fragments<br/>(HistoryFragment, FavoritesFragment, ProfileFragment)"]
        CustomViews["Custom Views & Modals<br/>(BeforeAfterView, CustomizeBottomSheet)"]
    end

    subgraph Controller_Logic_Layer["2. Business Logic & Controller Layer"]
        AuthCtrl["AuthManager<br/>(Session & Token Controller)"]
        PickerCtrl["ImagePickerHelper<br/>(Media Ingestion & Resizing)"]
        PromptCtrl["PromptBuilder<br/>(Style & Constraint Synthesis)"]
        VersionCtrl["DesignVersionManager<br/>(In-Memory Version History Stack)"]
        ShareCtrl["ShareHelper<br/>(FileProvider & Action_Send)"]
    end

    subgraph Data_Integration_Layer["3. Data Access & Network Integration Layer"]
        Repo["DesignRepository<br/>(Firestore CRUD Engine)"]
        LocalStorage["LocalImageStore<br/>(Internal Storage & MediaStore)"]
        AiClientEngine["AiClient & AiApiService<br/>(HTTP Background Engine)"]
        Config["ApiConfig<br/>(Secret & Endpoint Manager)"]
    end

    subgraph External_Infrastructure["4. External Infrastructure & Cloud Services"]
        FB_Auth["Firebase Auth Service"]
        FB_Store["Google Cloud Firestore"]
        AI_Cloud["External AI Generative Engine (TBD)"]
        OS_Services["Android OS MediaStore & FileProvider"]
    end

    Activities --> AuthCtrl
    Activities --> PickerCtrl
    Activities --> PromptCtrl
    Activities --> VersionCtrl
    Activities --> ShareCtrl
    Fragments --> Repo
    CustomViews --> LocalStorage

    AuthCtrl --> FB_Auth
    PromptCtrl --> AiClientEngine
    VersionCtrl --> LocalStorage
    Repo --> FB_Store
    LocalStorage --> OS_Services
    ShareCtrl --> OS_Services
    AiClientEngine --> Config
    AiClientEngine --> AI_Cloud
```

## 3.2 Layered Architectural Model
The architecture is structured into four distinct, vertically ordered tiers:

1. **Presentation Layer (View Tier):**
   - Implemented using Android `Activity` and `Fragment` classes paired with declarative XML layout resources.
   - Encapsulates UI lifecycle management, screen transitions, visual state transitions (loading overlays, progress indicators, error dialogues), and touch input dispatching.
   - Views remain passive: they delegate business operations, network requests, and database transactions to the underlying controller and data layers, observing results through asynchronous callback interfaces.

2. **Controller and Business Logic Layer:**
   - Comprises stateless domain controllers (`PromptBuilder`, `ImagePickerHelper`, `ShareHelper`) and stateful session coordinators (`AuthManager`, `DesignVersionManager`).
   - Translates raw user selections (room types, design styles, color preferences, and customization chips) into structured generative prompts.
   - Manages the active result session's version stack (`DesignVersionManager`), ensuring undo and redo operations remain isolated in volatile memory without polluting persistent cloud storage.

3. **Data Access and Integration Layer:**
   - Provides concrete data access objects and network clients.
   - `DesignRepository` abstracts Firestore SDK calls, mapping remote NoSQL documents directly to the domain `Design` model while enforcing path isolation (`users/{uid}/designs/{designId}`).
   - `LocalImageStore` encapsulates local file I/O within the sandboxed internal storage directory (`context.getFilesDir()`), preventing memory leakage and handling Android MediaStore gallery insertions.
   - `AiClient` encapsulates the asynchronous HTTP client (Retrofit or OkHttp), managing background worker threads, request construction, payload serialization, and response parsing.

4. **External Services Tier:**
   - Out-of-process cloud backends and Android system services invoked through secure APIs. Communication is strictly encrypted over TLS 1.3/HTTPS.

## 3.3 Component Architecture Subsystems
The system is divided into ten cohesive, modular subsystems matching the Project Work Division:

```mermaid
classDiagram
    direction TB
    class Subsystem_Presentation {
        +SplashActivity
        +LoginActivity
        +SignupActivity
        +HomeActivity
        +NewDesignActivity
        +ResultActivity
        +DesignDetailActivity
        +HistoryFragment
        +FavoritesFragment
        +ProfileFragment
    }
    class Subsystem_Auth {
        +AuthManager
        +FirebaseUser
    }
    class Subsystem_Image_Ingestion {
        +ImagePickerHelper
        +BitmapUtils
    }
    class Subsystem_Prompt_Engineering {
        +PromptBuilder
        +CustomOptions
    }
    class Subsystem_AI_Client {
        +AiClient
        +AiApiService
        +ApiConfig
    }
    class Subsystem_Comparison_View {
        +BeforeAfterView
    }
    class Subsystem_Version_Control {
        +DesignVersionManager
        +DesignVersion
    }
    class Subsystem_Data_Repository {
        +DesignRepository
        +Design
    }
    class Subsystem_Local_Storage {
        +LocalImageStore
    }
    class Subsystem_Export_Share {
        +ShareHelper
    }

    Subsystem_Presentation ..> Subsystem_Auth : Authenticates
    Subsystem_Presentation ..> Subsystem_Image_Ingestion : Captures & Scales
    Subsystem_Presentation ..> Subsystem_Prompt_Engineering : Selects Preferences
    Subsystem_Presentation ..> Subsystem_AI_Client : Executes Generation
    Subsystem_Presentation ..> Subsystem_Comparison_View : Visualizes Comparison
    Subsystem_Presentation ..> Subsystem_Version_Control : Manages Undo/Redo
    Subsystem_Presentation ..> Subsystem_Data_Repository : Saves/Queries Designs
    Subsystem_Presentation ..> Subsystem_Local_Storage : Reads/Writes Bitmaps
    Subsystem_Presentation ..> Subsystem_Export_Share : Exports to Gallery/Apps
```

### Detailed Subsystem Descriptions:
1. **Authentication Subsystem (Part 1 - Laraib Safdar):** Encapsulated by `AuthManager`. Wraps `com.google.firebase.auth.FirebaseAuth`. Exposes asynchronous callback methods for email/password signup, user login, session state retrieval, and sign-out. Caches the active `uid` in memory to support Firestore path resolution.
2. **Navigation Subsystem (Part 1 - Laraib Safdar):** Centered in `HomeActivity`. Integrates Google Material `BottomNavigationView` with an Android `FragmentManager` to switch between `NewDesignActivity` (via tab click event) and fragments (`HistoryFragment`, `FavoritesFragment`, `ProfileFragment`).
3. **Comparison View Subsystem (Part 1 - Laraib Safdar / Part 3 - Muhammad Usman Siddique):** Custom visual component `BeforeAfterView`. Subclasses Android `FrameLayout` or custom `View`. Renders original and generated bitmaps at identical dimensions and provides an interactive vertical divider line that clips the top generated image on touch drag, exposing the underlying original photo.
4. **Image Ingestion and Pre-Processing Subsystem (Part 2 - Haris Faisal):** Managed by `ImagePickerHelper`. Dispatches standard Android `ACTION_GET_CONTENT` (Gallery) and `ACTION_IMAGE_CAPTURE` (Camera) intents. Inspects runtime permissions (`CAMERA`, `READ_MEDIA_IMAGES` / `READ_EXTERNAL_STORAGE`). Reads input streams, inspects EXIF orientation, and applies in-memory sampling to resize the input photo so its longest edge approximates 1024 pixels, saving the result to a temporary private file.
5. **Prompt Engineering Subsystem (Part 2 - Haris Faisal / Part 3 - Muhammad Usman Siddique):** Handled by `PromptBuilder`. Algorithmic text builder that concatenates room classification, interior architectural style, accent color schemes, and optional `CustomOptions` styling preferences into a structured English text prompt. Strictly injects the confirmed architectural preservation constraint: *"Keep the room layout, walls, windows and doors the same."*
6. **AI Network Subsystem (Part 2 - Haris Faisal):** Encapsulated by `AiClient` and `AiApiService`. Configured via `ApiConfig` (which reads the secret API token from `BuildConfig`). Dispatches background network requests using Retrofit/OkHttp, converting the local downscaled original image and prompt into the provider's HTTP payload. Manages response timeouts, connection failures, and error parsing.
7. **Customization Subsystem (Part 3 - Muhammad Usman Siddique):** Encapsulated by `CustomizeBottomSheet` and `CustomOptions`. Presents a modal panel featuring six styling categories (Wall color, Furniture style, Curtains, Lighting, Carpet/flooring, and Decorations with plants/paintings sub-options). Formulates customization deltas and passes them to `PromptBuilder`. Strictly passes the original photo path (`EXTRA_ORIGINAL_PATH`) to `AiClient`.
8. **Session Version Management Subsystem (Part 3 - Muhammad Usman Siddique):** Encapsulated by `DesignVersionManager`. Implements a volatile, in-memory double-ended version stack using an `ArrayList` and pointer index. Allows seamless moving between iterative generation results via Undo and Redo without issuing redundant AI network requests.
9. **Firestore Repository Subsystem (Part 4 - Dildar Ali):** Encapsulated by `DesignRepository`. Wraps `com.google.firebase.firestore.FirebaseFirestore`. Executes CRUD queries against the user-partitioned path `users/{uid}/designs/{designId}`. Handles Firestore document deserialization into domain `Design` model objects.
10. **Storage and Social Export Subsystem (Part 4 - Dildar Ali):** Encapsulated by `LocalImageStore` and `ShareHelper`. `LocalImageStore` writes compressed JPEG bitmaps into `context.getFilesDir() + "/designs/"` and handles MediaStore insert operations via `ContentResolver`. `ShareHelper` creates content URIs using `androidx.core.content.FileProvider` and launches the system `ACTION_SEND` chooser sheet.

## 3.4 Component Dependency and Interaction Model
The inter-component communication model adheres strictly to unidirectional control flow and dependency injection principles:
- Activities and Fragments depend on Managers, Helpers, and Repositories.
- Repositories and Clients never hold direct references to Activity UI views or contexts (avoiding Android memory leaks); they communicate completion and failure states through Java interface callbacks (`OnSuccessListener`, `OnFailureListener`, or custom functional interfaces).
- Cross-activity state sharing is achieved strictly through Android Intent extras using the six confirmed constant keys defined in `Constants.java`.

## 3.5 Android Package Organization
To support parallel development by all four team members while preventing namespace collisions in Git, the codebase is structured into cohesive packages:

```
com.example.aiinteriordesign/
│
├── auth/                       // [Part 1 - Laraib Safdar]
│   ├── AuthManager.java        // Firebase Authentication wrapper
│   ├── LoginActivity.java      // User login screen controller
│   ├── SignupActivity.java     // User registration controller
│   ├── SplashActivity.java     // Application bootstrap and routing
│   └── ProfileFragment.java    // User profile and logout view
│
├── ui/                         // [Part 1 & Part 3 - Shared UI]
│   ├── HomeActivity.java       // Bottom navigation host activity
│   ├── BeforeAfterView.java    // Custom split-slider comparison widget
│   └── BaseActivity.java       // Shared theme, toast, and window helpers
│
├── ingestion/                  // [Part 2 - Haris Faisal]
│   ├── ImagePickerHelper.java  // Gallery & Camera dispatcher, downscaler
│   └── NewDesignActivity.java  // Photo preview, room type, style, color selection
│
├── ai/                         // [Part 2 - Haris Faisal]
│   ├── PromptBuilder.java      // Generative prompt synthesis engine
│   ├── AiClient.java           // Network client and worker thread executor
│   ├── AiApiService.java       // Retrofit interface or OkHttp dispatcher
│   └── ApiConfig.java          // API secret key and base URL supplier
│
├── result/                     // [Part 3 - Muhammad Usman Siddique]
│   ├── ResultActivity.java         // Redesign display, action buttons
│   ├── CustomizeBottomSheet.java   // 6-category customization panel
│   ├── CustomOptions.java          // Domain model for customization options
│   └── DesignVersionManager.java   // In-memory undo/redo version stack
│
├── data/                       // [Part 4 - Dildar Ali]
│   ├── Design.java             // Domain model for saved designs
│   ├── DesignRepository.java   // Cloud Firestore CRUD engine
│   └── LocalImageStore.java    // Sandboxed internal disk I/O & MediaStore
│
├── history/                    // [Part 4 - Dildar Ali]
│   ├── HistoryFragment.java    // Saved designs chronological list
│   ├── FavoritesFragment.java  // Filtered favorite designs list
│   ├── DesignAdapter.java      // RecyclerView adapter using Glide
│   └── DesignDetailActivity.java// Single design inspection, delete, export
│
├── share/                      // [Part 4 - Dildar Ali]
│   └── ShareHelper.java        // FileProvider URI generator & ACTION_SEND
│
└── constants/                  // [Common - Team Shared]
    └── Constants.java          // Shared Intent extra keys, preferences
```

---

# 4. Detailed Module Design

## 4.1 Module A: Authentication Module (Part 1 - Laraib Safdar)
- **Primary Owner:** Laraib Safdar (BSCS-24F-0193) — Work Division Part 1.
- **Traceable SRS Requirements:** `FR-SPL-001` to `FR-SPL-007`, `FR-AUTH-001` to `FR-AUTH-020`, `NFR-SEC-001`.
- **Primary Classes:** `SplashActivity`, `SignupActivity`, `LoginActivity`, `AuthManager`.

### 4.1.1 Purpose and Responsibilities
The Authentication Module is responsible for managing user identity, registration, credential authentication, session persistence, and session termination. It establishes the security boundary of the application, ensuring that Cloud Firestore queries and writes are partitioned strictly by Firebase User ID (`uid`).

### 4.1.2 Component Processing Logic
1. **Application Launch and Session Routing (`SplashActivity`):**
   - On execution of `onCreate()`, `SplashActivity` initializes the Firebase SDK and invokes `AuthManager.isUserLoggedIn()`.
   - If an active, non-null `FirebaseUser` instance is returned, the activity creates an explicit Intent targeting `HomeActivity`, appends `Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK` to flush the backstack, and starts the activity.
   - If no active user session exists, an Intent targeting `LoginActivity` is dispatched with identical backstack-clearing flags (`FR-SPL-006`).
   - If network or initialization errors occur, the module defaults gracefully to `LoginActivity` (`FR-SPL-007`).
2. **Account Registration (`SignupActivity`):**
   - Collects user `name`, `email`, `password`, and `confirmPassword` from `EditText` inputs.
   - Executes local syntactic validation prior to network dispatch:
     - Rejects empty strings with localized field error warnings (`setError()`).
     - Validates email syntax against Android's `android.util.Patterns.EMAIL_ADDRESS`.
     - Validates password length against the configured minimum threshold (TBD under OI-07; proposed minimum 6 characters matching Firebase standard).
     - Confirms `password.equals(confirmPassword)`.
   - On valid input, disables submission buttons, displays a indeterminate `ProgressBar`, and calls `AuthManager.signUp(name, email, password, callback)`.
   - Upon successful account creation, updates the Firebase user profile with the display name, transitions the user to `HomeActivity`, and clears the authentication backstack.
3. **User Authentication (`LoginActivity`):**
   - Collects `email` and `password`, performs null/empty validation, and invokes `AuthManager.login(email, password, callback)`.
   - On `FirebaseAuthInvalidCredentialsException` (wrong password), displays *"Invalid email or password"*.
   - On `FirebaseAuthInvalidUserException` (account does not exist), displays *"No account found with this email"*.
   - On success, routes immediately to `HomeActivity`.
4. **Session Termination (`ProfileFragment`):**
   - Invokes `AuthManager.logout()`, invalidating the local Firebase token, and transitions the client to `LoginActivity`.

---

## 4.2 Module B: Home and Navigation Module (Part 1 - Laraib Safdar)
- **Primary Owner:** Laraib Safdar (BSCS-24F-0193) — Work Division Part 1.
- **Traceable SRS Requirements:** `FR-NAV-001` to `FR-NAV-009`, `FR-PROF-001` to `FR-PROF-005`.
- **Primary Classes:** `HomeActivity`, `ProfileFragment`.

### 4.2.1 Purpose and Responsibilities
Serves as the primary operational container of the application, hosting a persistent `BottomNavigationView` with four tabs:
1. **New Design:** Launches the design generation wizard (`NewDesignActivity`).
2. **History:** Embeds `HistoryFragment` to view chronological saved designs.
3. **Favorites:** Embeds `FavoritesFragment` to view user-favorited designs.
4. **Profile:** Embeds `ProfileFragment` to display account metadata and logout controls.

### 4.2.2 Navigation Mechanics
- `HomeActivity` manages a `FrameLayout` fragment container (`R.id.fragment_container`).
- Tab selection events are intercepted via `BottomNavigationView.OnNavigationItemSelectedListener`.
- When the user selects the **New Design** tab, `HomeActivity` dispatches an explicit Intent to launch `NewDesignActivity` as an independent task while maintaining the active fragment state underneath.
- When switching between History, Favorites, and Profile, `HomeActivity` executes a `FragmentTransaction` with `.replace()` and commits the transaction immediately.
- `ProfileFragment` queries `AuthManager.getCurrentUser()` to bind `user.getDisplayName()` and `user.getEmail()` to UI TextViews.

---

## 4.3 Module C: Image Upload Module (Part 2 - Haris Faisal)
- **Primary Owner:** Haris Faisal (BSCS-24F-0190) — Work Division Part 2.
- **Traceable SRS Requirements:** `FR-UPL-001` to `FR-UPL-013`, `NFR-PERF-001`, `IR-HW-001`, `IR-SW-006`.
- **Primary Classes:** `NewDesignActivity`, `ImagePickerHelper`.

### 4.3.1 Purpose and Responsibilities
Facilitates the selection or capture of an interior room photograph, requests and validates Android operating system runtime permissions, decodes and validates image files, and downscales large bitmaps to ~1024 px on the longest side to optimize network transmission speeds.

### 4.3.2 Image Acquisition and Pre-Processing Pipeline
```mermaid
flowchart TD
    Start([User taps Gallery or Camera]) --> CheckPerm{Runtime Permission<br/>Granted?}
    CheckPerm -- No --> ReqPerm[Request Permission via<br/>ActivityCompat.requestPermissions]
    ReqPerm --> PermResult{User Grants<br/>Permission?}
    PermResult -- No --> ShowMsg[Show explanatory warning;<br/>remain on screen]
    PermResult -- Yes --> LaunchPicker[Launch Intent: ACTION_GET_CONTENT<br/>or ACTION_IMAGE_CAPTURE]
    CheckPerm -- Yes --> LaunchPicker

    LaunchPicker --> RecvURI[Receive content URI in<br/>onActivityResult / ActivityResultCallback]
    RecvURI --> ValidateMime{Verify MIME Type<br/>JPEG / PNG?}
    ValidateMime -- Invalid --> ErrFormat[Display 'Unsupported file format'<br/>error message]
    ValidateMime -- Valid --> ReadBounds[Decode stream with<br/>inJustDecodeBounds = true]

    ReadBounds --> CalcScale[Calculate inSampleSize target:<br/>Max longest edge ≈ 1024 px]
    CalcScale --> DecodeScaled[Decode scaled Bitmap<br/>into private memory]
    DecodeScaled --> CheckEXIF[Read EXIF orientation tag;<br/>apply Matrix rotation if rotated]
    CheckEXIF --> SaveTemp[Save compressed JPEG to<br/>context.getFilesDir/temp_orig.jpg]
    SaveTemp --> PreviewUI[Load temp file into<br/>ImageView preview via Glide]
    PreviewUI --> Ready([Image ready; enable<br/>Generate button if selections set])
```

1. **Downscaling Algorithm (`ImagePickerHelper.resizeBitmap`):**
   - The original photograph could measure 12 to 108 Megapixels on modern smartphone cameras, which would cause Out-Of-Memory (OOM) crashes and sluggish uploads if sent raw.
   - `ImagePickerHelper` opens an `InputStream` via `ContentResolver.openInputStream(uri)`.
   - Decodes image dimensions using `BitmapFactory.Options` with `inJustDecodeBounds = true`.
   - Computes `inSampleSize`:
     $$	ext{inSampleSize} = \max\left(1, \left\lfloor rac{\max(	ext{width}, 	ext{height})}{1024} 
ight
floor 
ight)$$
   - Re-opens stream and decodes the sampled bitmap with `inJustDecodeBounds = false` and `inPreferredConfig = Bitmap.Config.ARGB_8888`.
   - Writes the resulting bitmap to a private cache file (`context.getFilesDir() + "/temp_original.jpg"`) using `Bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fos)`.
   - Returns the absolute local filesystem path string to `NewDesignActivity`.

---

## 4.4 Module D: Design Selection Module (Part 2 - Haris Faisal)
- **Primary Owner:** Haris Faisal (BSCS-24F-0190) — Work Division Part 2.
- **Traceable SRS Requirements:** `FR-ROOM-001` to `FR-ROOM-004`, `FR-STY-001` to `FR-STY-004`, `FR-COL-001` to `FR-COL-004`.
- **Primary Classes:** `NewDesignActivity`, `PromptBuilder`.

### 4.4.1 Selection Options and UI Controls
1. **Room Type Selection:** Rendered as a horizontal scrolling set of Material `ChipGroup` or radio cards:
   - `Bedroom`
   - `Living Room`
   - `Kitchen`
   - `Office`
2. **Interior Design Style Selection:** Rendered as visual image-backed selectable cards:
   - `Modern`
   - `Minimalist`
   - `Luxury`
   - `Traditional`
3. **Color Scheme Selection:** Rendered as selectable palette chips:
   - Palette includes Neutral, Warm, Cool, Earthy, Monochrome (specific options TBD under OI-08). Multiple selections allowed or stored as comma-separated descriptors.

### 4.4.2 Generation Validation Gate
The **Generate** button on `NewDesignActivity` remains disabled until:
$$	ext{isReady} = (	ext{originalImagePath} 
eq 	ext{null}) \land (	ext{selectedRoomType} 
eq 	ext{null}) \land (	ext{selectedStyle} 
eq 	ext{null})$$
Tapping Generate triggers prompt compilation and network execution.

---

## 4.5 Module E: AI Image Generation Module (Part 2 - Haris Faisal)
- **Primary Owner:** Haris Faisal (BSCS-24F-0190) — Work Division Part 2.
- **Traceable SRS Requirements:** `FR-AI-001` to `FR-AI-017`, `FR-ERR-001` to `FR-ERR-012`, `NFR-PERF-002`, `NFR-PERF-003`, `NFR-REL-001`.
- **Primary Classes:** `PromptBuilder`, `AiClient`, `AiApiService`, `ApiConfig`.

### 4.5.1 Algorithmic Prompt Synthesis (`PromptBuilder.build`)
The prompt generator combines user choices into an authoritative English instruction string for the diffusion model:
```java
public static String build(String roomType, String style, String colors, CustomOptions custom) {
    StringBuilder sb = new StringBuilder();
    sb.append("A professionally designed ").append(style).append(" ")
      .append(roomType).append(". ");
    if (colors != null && !colors.trim().isEmpty()) {
        sb.append("Color palette featuring ").append(colors).append(". ");
    }
    // Inject Customization Elements if present
    if (custom != null) {
        if (custom.getWallColor() != null) sb.append("Walls painted in ").append(custom.getWallColor()).append(". ");
        if (custom.getFurnitureStyle() != null) sb.append("Furniture styled in ").append(custom.getFurnitureStyle()).append(". ");
        if (custom.getCurtains() != null) sb.append("Curtains featuring ").append(custom.getCurtains()).append(". ");
        if (custom.getLighting() != null) sb.append("Lighting equipped with ").append(custom.getLighting()).append(". ");
        if (custom.getCarpetFlooring() != null) sb.append("Flooring finished with ").append(custom.getCarpetFlooring()).append(". ");
        if (custom.getDecorations() != null) sb.append("Decorations including ").append(custom.getDecorations()).append(". ");
    }
    // Mandatory Spatial Preservation Constraint (FR-AI-003)
    sb.append("Keep the room layout, walls, windows and doors the same. High quality, realistic interior photography, 8k resolution.");
    return sb.toString();
}
```

### 4.5.2 Network Dispatch and Execution Architecture (`AiClient`)
- Executes network operations strictly on a worker thread pool (`Executors.newSingleThreadExecutor()` or Retrofit background queue).
- Constructs an HTTP `multipart/form-data` request containing:
  - Form field `prompt`: The synthesized prompt string.
  - Form file `image`: The downscaled original JPEG file read from local storage.
- Appends authorization header: `Authorization: Bearer " + ApiConfig.getApiKey()`.
- Displays modal loading overlay (`SCR-07`) with *"Please wait, redesigning your room..."*.
- On successful 200 OK response with binary image payload or image URL:
  - Writes the generated image bitmap to persistent internal storage via `LocalImageStore`: `context.getFilesDir() + "/designs/gen_" + System.currentTimeMillis() + ".jpg"`.
  - Dispatches an explicit Intent to `ResultActivity` carrying the **six shared Intent extras** (`Constants.java`):
    1. `EXTRA_ORIGINAL_PATH`
    2. `EXTRA_GENERATED_PATH`
    3. `EXTRA_ROOM_TYPE`
    4. `EXTRA_STYLE`
    5. `EXTRA_COLORS`
    6. `EXTRA_PROMPT`
- On network failure (timeout, 429 quota reached, 500 error):
  - Dismisses loading overlay.
  - Displays `SCR-08` error dialog presenting specific message and a **Try Again** button that re-executes the call with identical inputs (`FR-ERR-006`).

---

## 4.6 Module F: Before/After Comparison Module (Part 1 - Laraib Safdar / Part 3 - Muhammad Usman Siddique)
- **Primary Owners:** Laraib Safdar (Widget implementation) / Haris Faisal (Screen integration).
- **Traceable SRS Requirements:** `FR-CMP-001` to `FR-CMP-009`, `NFR-USA-008`.
- **Primary Classes:** `BeforeAfterView`, `ResultActivity`, `DesignDetailActivity`.

### 4.6.1 Custom Widget Mechanics (`BeforeAfterView`)
`BeforeAfterView` is a specialized Android `ViewGroup` / `FrameLayout` containing two superimposed `ImageView` widgets and a draggable divider line:
1. `ImageView bottomImageView`: Displays the downscaled original room photo.
2. `ImageView topImageView`: Displays the generated redesign room photo.
3. `View splitHandle`: A vertical divider line containing a circular thumb icon centered on the screen.

```mermaid
graph LR
    subgraph BeforeAfterView_Layout["BeforeAfterView Stack"]
        BottomLayer["Bottom Layer: Original Image<br/>(Full Width & Height)"]
        TopLayer["Top Layer: Generated Image<br/>(Clipped Canvas: 0 to SplitPosition)"]
        Divider["Vertical Split Handle<br/>(Touch Listener: updates SplitPosition)"]
    end
```

### 4.6.2 Clipping Implementation
- `topImageView` overrides `onDraw(Canvas canvas)`:
```java
@Override
protected void dispatchDraw(Canvas canvas) {
    canvas.save();
    // Clip the canvas to display the top image only up to the split position
    canvas.clipRect(0, 0, splitXPosition, getHeight());
    super.dispatchDraw(canvas);
    canvas.restore();
}
```
- `onTouchEvent(MotionEvent event)` intercepts `ACTION_DOWN` and `ACTION_MOVE`, updating `splitXPosition = Math.max(0, Math.min(event.getX(), getWidth()))` and calling `invalidate()` to redraw the clipped region smoothly.

---

## 4.7 Module G: Customization Module (Part 3 - Muhammad Usman Siddique)
- **Primary Owner:** Muhammad Usman Siddique (BSCS-24F-0204) — Work Division Part 3.
- **Traceable SRS Requirements:** `FR-CUS-001` to `FR-CUS-014`, `NFR-DATA-001`, `NFR-DATA-002`, `CON-09`, `LIM-05`, `LIM-08`.
- **Primary Classes:** `CustomizeBottomSheet`, `CustomOptions`, `ResultActivity`.

### 4.7.1 The Six Confirmed Customization Categories
In strict compliance with the approved SRS and Work Division, `CustomizeBottomSheet` exposes exactly six styling categories:
1. **Wall color:** (e.g., White, Warm Beige, Charcoal Grey, Navy, Sage Green).
2. **Furniture style:** (e.g., Scandinavian, Industrial, Mid-Century Modern, Classic Wood).
3. **Curtains:** (e.g., Sheer Linen, Velvet Drapes, Blackout Blinds, Roman Shades).
4. **Lighting:** (e.g., Warm Ambient, Recessed Spotlights, Modern Chandelier, Industrial Pendants).
5. **Carpet/flooring:** (e.g., Hardwood Oak, Marble Tile, Plush Wool Rug, Polished Concrete).
6. **Decorations:** General styling accents, with **plants** (e.g., Fiddle Leaf Fig, Indoor Palms, Succulents) and **paintings** (e.g., Abstract Canvas, Minimalist Framed Prints) provided as explicit sub-options under Decorations.

### 4.7.2 The Architectural Original-Image Input Mandate (CRITICAL)
Every customization request represents a new full-image generation. Under **Constraint CON-09** and **Requirement FR-CUS-006**, the client application **MUST** pass the original room photo path (`EXTRA_ORIGINAL_PATH`) to `AiClient`.
$$	ext{InputImage}_{	ext{customization}} = 	ext{EXTRA\_ORIGINAL\_PATH} \quad (	ext{NEVER } 	ext{EXTRA\_GENERATED\_PATH})$$
Passing previously generated images is architecturally prohibited because sequential generation introduces compounding neural artifacts, distortion of physical wall boundaries, and degradation of image quality.

---

## 4.8 Module H: Undo/Redo and Version Management Module (Part 3 - Muhammad Usman Siddique)
- **Primary Owner:** Muhammad Usman Siddique (BSCS-24F-0204) — Work Division Part 3.
- **Traceable SRS Requirements:** `FR-UR-001` to `FR-UR-014`, `NFR-DATA-003`, `A-05`, `LIM-09`.
- **Primary Classes:** `DesignVersionManager`, `ResultActivity`.

### 4.8.1 In-Memory Version Stack Architecture
`DesignVersionManager` encapsulates a volatile session version list. It does not write to Cloud Firestore or create database records:
```java
public class DesignVersionManager {
    public static class DesignVersion {
        private final String imagePath;
        private final String prompt;
        // Constructor, getters
    }
    
    private final List<DesignVersion> versions = new ArrayList<>();
    private int currentIndex = -1;

    public void addVersion(String imagePath, String prompt) {
        // Truncate redo history if adding after undo (OI-10 proposed baseline)
        while (versions.size() > currentIndex + 1) {
            versions.remove(versions.size() - 1);
        }
        versions.add(new DesignVersion(imagePath, prompt));
        currentIndex = versions.size() - 1;
    }

    public boolean canUndo() { return currentIndex > 0; }
    public boolean canRedo() { return currentIndex < versions.size() - 1; }
    
    public DesignVersion undo() {
        if (!canUndo()) return null;
        currentIndex--;
        return versions.get(currentIndex);
    }
    
    public DesignVersion redo() {
        if (!canRedo()) return null;
        currentIndex++;
        return versions.get(currentIndex);
    }
    
    public DesignVersion getCurrent() {
        if (currentIndex >= 0 && currentIndex < versions.size()) {
            return versions.get(currentIndex);
        }
        return null;
    }
}
```

### 4.8.2 Undo/Redo Operational Invariants
- Undo and Redo operations **never** dispatch AI network calls (`FR-UR-011`). They merely shift `currentIndex` and load the cached local image via Glide into `ResultActivity`.
- Button states update synchronously:
  - `btnUndo.setEnabled(versionManager.canUndo())`
  - `btnRedo.setEnabled(versionManager.canRedo())`
- When `ResultActivity` is destroyed or the user navigates back to Home, the session stack is garbage-collected. Persisting session stacks across app restarts is an unresolved decision (**OI-32**).

---

## 4.9 Module I: Save Design Module (Part 4 - Dildar Ali)
- **Primary Owner:** Dildar Ali (BSCS-24F-0213) — Work Division Part 4.
- **Traceable SRS Requirements:** `FR-SAVE-001` to `FR-SAVE-011`, `NFR-DATA-004`, `NFR-DATA-005`, `A-06`.
- **Primary Classes:** `ResultActivity`, `DesignRepository`, `Design`, `LocalImageStore`.

### 4.9.1 Saving Mechanics and Data Flow
When the user taps **Save** on `ResultActivity`:
1. `ResultActivity` extracts the current active version from `DesignVersionManager.getCurrent()`.
2. Generates a unique document ID: `String designId = UUID.randomUUID().toString()`.
3. Queries `AuthManager.getCurrentUserId()` to obtain the logged-in user's `uid`.
4. Instantiates domain entity `Design`:
   - `id = designId`
   - `userId = uid`
   - `originalImagePath = EXTRA_ORIGINAL_PATH` (local path)
   - `generatedImagePath = currentVersion.getImagePath()` (local path)
   - `roomType = EXTRA_ROOM_TYPE`
   - `style = EXTRA_STYLE`
   - `colors = EXTRA_COLORS`
   - `prompt = currentVersion.getPrompt()`
   - `isFavorite = false`
   - `createdAt = System.currentTimeMillis()`
5. Calls `DesignRepository.saveDesign(design, callback)`.
6. Writes to Cloud Firestore at `users/{uid}/designs/{designId}`.
7. Upon Firestore write confirmation, displays a Toast: *"Design saved to History"*. Disables the Save button or marks it saved to prevent unintended duplicates (`FR-SAVE-011`).

---

## 4.10 Module J: History and Favorites Module (Part 4 - Dildar Ali)
- **Primary Owner:** Dildar Ali (BSCS-24F-0213) — Work Division Part 4.
- **Traceable SRS Requirements:** `FR-HIST-001` to `FR-HIST-010`, `FR-FAV-001` to `FR-FAV-008`, `FR-DET-001` to `FR-DET-010`.
- **Primary Classes:** `HistoryFragment`, `FavoritesFragment`, `DesignAdapter`, `DesignDetailActivity`, `DesignRepository`.

### 4.10.1 Query and Display Architecture
1. **History Retrieval (`HistoryFragment`):**
   - On `onResume()`, invokes `DesignRepository.getUserDesigns(uid, callback)`.
   - Executes Firestore query: `db.collection("users").document(uid).collection("designs").orderBy("createdAt", Query.Direction.DESCENDING)`.
   - Deserializes results into `List<Design>`.
   - If empty, hides RecyclerView and shows empty-state container: *"No designs yet"*.
   - If populated, binds list to `DesignAdapter`. Glide loads images from `design.getGeneratedImagePath()`. If the file does not exist locally (e.g. data cleared), Glide falls back to `R.drawable.placeholder_missing_image` (`FR-HIST-009`).
2. **Favorites Filtering (`FavoritesFragment`):**
   - Executes identical query or filters list in memory where `design.isFavorite() == true`.
3. **Design Details and Deletion (`DesignDetailActivity`):**
   - Launched by tapping an item in History or Favorites. Receives design ID via Intent.
   - Binds `BeforeAfterView` with `originalImagePath` and `generatedImagePath`.
   - Tapping the heart icon calls `DesignRepository.setFavorite(designId, !isFav, callback)`.
   - Tapping **Delete** prompts confirmation, then calls `DesignRepository.deleteDesign(designId, callback)`. On Firestore deletion success, finishes activity and returns to the refreshed list.

---

## 4.11 Module K: Download and Share Module (Part 4 - Dildar Ali)
- **Primary Owner:** Dildar Ali (BSCS-24F-0213) — Work Division Part 4.
- **Traceable SRS Requirements:** `FR-DL-001` to `FR-DL-008`, `FR-SH-001` to `FR-SH-008`, `IR-SW-004`, `IR-SW-005`.
- **Primary Classes:** `LocalImageStore`, `ShareHelper`, `ResultActivity`, `DesignDetailActivity`.

### 4.11.1 Gallery Export (`LocalImageStore.downloadToGallery`)
- Operates via Android's `MediaStore` content resolver API:
```java
ContentValues values = new ContentValues();
values.put(MediaStore.Images.Media.DISPLAY_NAME, "InteriorAI_" + System.currentTimeMillis() + ".jpg");
values.put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg");
values.put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/AI_Interior_Design");

Uri uri = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values);
try (OutputStream os = context.getContentResolver().openOutputStream(uri);
     InputStream is = new FileInputStream(new File(generatedImagePath))) {
    byte[] buffer = new byte[4096];
    int bytesRead;
    while ((bytesRead = is.read(buffer)) != -1) {
        os.write(buffer, 0, bytesRead);
    }
}
```
- Displays confirmation Toast: *"Image saved to Gallery"*.

### 4.11.2 Secure Social Sharing (`ShareHelper.shareImage`)
- Resolves file content URI using `androidx.core.content.FileProvider`:
```java
File imageFile = new File(imagePath);
Uri contentUri = FileProvider.getUriForFile(context, "com.example.aiinteriordesign.fileprovider", imageFile);

Intent shareIntent = new Intent(Intent.ACTION_SEND);
shareIntent.setType("image/jpeg");
shareIntent.putExtra(Intent.EXTRA_STREAM, contentUri);
shareIntent.putExtra(Intent.EXTRA_TEXT, "Check out my redesigned room created with AI Interior Design!");
shareIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

context.startActivity(Intent.createChooser(shareIntent, "Share Design via"));
```

---

# 5. UI and Screen Design

## 5.1 Screen Flow and Navigation Architecture
The user navigation architecture is organized hierarchically around authentication gates and the central `HomeActivity` container.

```mermaid
stateDiagram-v2
    [*] --> SplashActivity : App Launch

    SplashActivity --> HomeActivity : User Already Logged In
    SplashActivity --> LoginActivity : No Active Session

    LoginActivity --> SignupActivity : Tap "Sign Up"
    SignupActivity --> LoginActivity : Tap "Login"
    SignupActivity --> HomeActivity : Successful Account Creation
    LoginActivity --> HomeActivity : Successful Authentication

    state HomeActivity {
        [*] --> HistoryFragment : Default Tab (or New Design)
        HistoryFragment --> FavoritesFragment : Tap Favorites Tab
        FavoritesFragment --> ProfileFragment : Tap Profile Tab
        ProfileFragment --> HistoryFragment : Tap History Tab
    }

    HomeActivity --> NewDesignActivity : Tap "New Design" Tab / FAB
    NewDesignActivity --> HomeActivity : Tap Cancel / Back
    NewDesignActivity --> GeneratingDialog : Tap "Generate" (Selections Valid)

    GeneratingDialog --> ResultActivity : AI Generation Success (200 OK)
    GeneratingDialog --> ErrorDialog : Network / API Error
    ErrorDialog --> GeneratingDialog : Tap "Try Again"
    ErrorDialog --> NewDesignActivity : Tap "Dismiss"

    ResultActivity --> HomeActivity : Tap Home / Back
    ResultActivity --> CustomizeBottomSheet : Tap "Customize"
    CustomizeBottomSheet --> GeneratingDialog : Tap "Generate" (Original Photo Re-sent)
    CustomizeBottomSheet --> ResultActivity : Dismiss Bottom Sheet

    HistoryFragment --> DesignDetailActivity : Tap Design Item
    FavoritesFragment --> DesignDetailActivity : Tap Design Item
    DesignDetailActivity --> HistoryFragment : Tap Back / After Delete

    ProfileFragment --> LoginActivity : Tap "Logout" (Session Cleared)
```

## 5.2 Screen Inventory (SCR-01 to SCR-13)

| Screen ID | Activity / Component | Purpose | Primary UI Controls | Next Destinations |
|---|---|---|---|---|
| **SCR-01** | `SplashActivity` | App startup, brand logo display, auth state routing | App Logo, app name text, loading indicator | SCR-04 (if logged in) or SCR-03 (if no session) |
| **SCR-02** | `SignupActivity` | New user account registration | Name, Email, Password, Confirm Password, Register button, Login link | SCR-04 (on success), SCR-03 (on link click) |
| **SCR-03** | `LoginActivity` | Existing user credential authentication | Email, Password, Login button, Sign Up link, error text | SCR-04 (on success), SCR-02 (on link click) |
| **SCR-04** | `HomeActivity` | Main navigation shell holding the bottom navigation bar | 4-tab `BottomNavigationView` (New Design, History, Favorites, Profile) | SCR-06, SCR-05, SCR-11, SCR-12 |
| **SCR-05** | `ProfileFragment` | View account details and log out | User name text, email text, Logout button | SCR-03 (after logout) |
| **SCR-06** | `NewDesignActivity` | Image selection, room classification, style & color selection | Camera/Gallery buttons, photo preview, Room Type chips, Style cards, Color chips, Generate button | SCR-07 (on Generate), SCR-04 (on Cancel) |
| **SCR-07** | Generating Modal | Asynchronous generation wait state | Indeterminate progress indicator, animated status text | SCR-09 (on success), SCR-08 (on error) |
| **SCR-08** | Error Modal | AI / Network failure reporting and retry | Error description text, Try Again button, Dismiss button | SCR-07 (on Try Again), SCR-06 / SCR-09 (on Dismiss) |
| **SCR-09** | `ResultActivity` | Redesign display, comparison, action dispatching | Image view / `BeforeAfterView`, Compare, Customize, Regenerate, Undo, Redo, Save, Download, Share buttons | SCR-10, SCR-07, SCR-04 |
| **SCR-10** | `CustomizeBottomSheet`| Iterative styling option selection | 6-category selectors (Wall, Furniture, Curtains, Lighting, Floor, Decor), Generate button | SCR-07 (on Generate), SCR-09 (on Dismiss) |
| **SCR-11** | `HistoryFragment` | Chronological list of user's saved designs | RecyclerView with `DesignAdapter`, empty-state illustration/text | SCR-13 (on card tap) |
| **SCR-12** | `FavoritesFragment` | Filtered list of user-favorited designs | RecyclerView with `DesignAdapter`, empty-state illustration/text | SCR-13 (on card tap) |
| **SCR-13** | `DesignDetailActivity` | Single design inspection, metadata review, deletion, export | `BeforeAfterView`, room type/style/date text, Favorite toggle, Delete button, Download button, Share button | SCR-11 / SCR-12 (on Back or Delete) |

---

## 5.3 Detailed Screen Layouts and Wireframe Specifications

### 5.3.1 SCR-01: Splash Screen (`SplashActivity`)
- **XML Layout File:** `res/layout/activity_splash.xml`
- **Layout Wireframe:**
```
+------------------------------------------+
|                                          |
|                                          |
|                [APP LOGO]                |
|             (Interior AI Icon)           |
|                                          |
|            AI Interior Design            |
|       "Smart Designs for Better Spaces"  |
|                                          |
|                   [ ]                    |
|          (Indeterminate Spinner)         |
|                                          |
|                                          |
+------------------------------------------+
```
- **UI Element Inventory:**
  - `ImageView ivLogo`: Centers brand vector drawable (`@drawable/ic_logo_large`).
  - `TextView tvTitle`: Displays *"AI Interior Design"*, bold 24sp.
  - `TextView tvTagline`: Displays *"Smart Designs for Better Spaces"*, italic 14sp.
  - `ProgressBar pbLoading`: Subtle circular spinner testing Firebase session state.
- **Event Handling:** In `onStart()`, dispatches `AuthManager.isUserLoggedIn()`. Smoothly transitions to `HomeActivity` or `LoginActivity` within ~1500 ms (OI-23).

### 5.3.2 SCR-02: Sign Up Screen (`SignupActivity`)
- **XML Layout File:** `res/layout/activity_signup.xml`
- **Layout Wireframe:**
```
+------------------------------------------+
| <-- Back (to Login)                      |
|                                          |
| Create Account                           |
| Sign up to start designing your spaces   |
|                                          |
| [ Full Name                             ] |
| [ Email Address                         ] |
| [ Password (min 6 chars)              * ] |
| [ Confirm Password                    * ] |
|                                          |
| [================ SIGN UP ===============] |
|                                          |
| Already have an account? Log In          |
+------------------------------------------+
```
- **UI Element Inventory:**
  - `TextInputEditText etName, etEmail, etPassword, etConfirmPassword`: Outlined Material text fields.
  - `Button btnSignUp`: Material primary button.
  - `TextView tvLoginLink`: Clickable span navigating to `LoginActivity`.
- **Validation Rules:** All fields non-empty; valid email pattern; password matching; password length $\ge 6$.

### 5.3.3 SCR-03: Login Screen (`LoginActivity`)
- **XML Layout File:** `res/layout/activity_login.xml`
- **Layout Wireframe:**
```
+------------------------------------------+
|                [APP LOGO]                |
|                                          |
| Welcome Back                             |
| Log in to access your saved room designs |
|                                          |
| [ Email Address                         ] |
| [ Password                            * ] |
|                                          |
| [================ LOG IN ================] |
|                                          |
| Don't have an account? Sign Up           |
+------------------------------------------+
```
- **UI Element Inventory:**
  - `TextInputEditText etEmail, etPassword`: Collects user credentials.
  - `Button btnLogin`: Primary action button.
  - `TextView tvSignUpLink`: Navigates to `SignupActivity`.
- **Validation Rules:** Non-empty fields; handles `FirebaseAuthException` error toasts.

### 5.3.4 SCR-04 & SCR-05: Home Screen & Profile (`HomeActivity` / `ProfileFragment`)
- **XML Layout Files:** `res/layout/activity_home.xml`, `res/layout/fragment_profile.xml`
- **Layout Wireframe:**
```
+------------------------------------------+
| AI Interior Design             (Profile) |
+------------------------------------------+
|                                          |
|           [ FRAGMENT CONTAINER ]         |
|         (Hosts History / Favorites)      |
|                                          |
|                                          |
+------------------------------------------+
|  [+] New   |  [=] History | [*] Favs | U |
+------------------------------------------+
```
- **Profile Layout (when Profile tab is selected):**
```
+------------------------------------------+
| My Profile                               |
|                                          |
|                 (Avatar)                 |
|             Laraib Safdar                |
|         laraib.safdar@example.com        |
|                                          |
| Account Created: 27 Nov 2026             |
| Total Saved Designs: 12                  |
|                                          |
| [================ LOG OUT ===============] |
+------------------------------------------+
```
- **UI Element Inventory:**
  - `BottomNavigationView bottom_navigation`: Contains `menu_home_navigation.xml` with items `nav_new`, `nav_history`, `nav_favs`, `nav_profile`.
  - `Button btnLogout`: Dispatches `AuthManager.logout()` and routes to `LoginActivity`.

### 5.3.5 SCR-06: New Design Creation Screen (`NewDesignActivity`)
- **XML Layout File:** `res/layout/activity_new_design.xml`
- **Layout Wireframe:**
```
+------------------------------------------+
| <-- Cancel                    New Design |
+------------------------------------------+
| +--------------------------------------+ |
| |        [ Photo Preview Area ]        | |
| |    "Upload or Take a Room Photo"     | |
| +--------------------------------------+ |
|  [ Choose Gallery ]   [ Take Photo ]     |
|                                          |
| 1. Select Room Type                      |
|  ( Bedroom ) ( Living Room ) ( Kitchen ) |
|                                          |
| 2. Select Interior Style                 |
|  [ Modern ] [ Minimalist ] [ Luxury ] ...|
|                                          |
| 3. Preferred Color Palette               |
|  [ Neutral ] [ Warm ] [ Cool ] [ Earthy ]|
|                                          |
| [=============== GENERATE ==============]|
+------------------------------------------+
```
- **UI Element Inventory:**
  - `ImageView ivPreview`: Displays resized original photo.
  - `Button btnGallery, btnCamera`: Trigger permission checks and system intent dispatchers.
  - `ChipGroup cgRoomType`: Single-selection chips (Bedroom, Living Room, Kitchen, Office).
  - `RecyclerView rvStyles`: Horizontal card list showing visual style cards (Modern, Minimalist, Luxury, Traditional).
  - `ChipGroup cgColors`: Multiple-selection color chips.
  - `Button btnGenerate`: Disabled until photo, room type, and style are selected.

### 5.3.6 SCR-07 & SCR-08: Generating and Error States
- **Generating Dialog (`SCR-07`):** Modal non-cancelable dialog containing an animated Lottie or Material indeterminate circular spinner with rotating status text: *"Analyzing room structure..."* $
ightarrow$ *"Generating interior design..."*.
- **Error Dialog (`SCR-08`):** Material Alert Dialog with warning icon, failure explanation (e.g., *"Network timeout. Please check your internet connection."*), **Try Again** button, and **Dismiss** button.

### 5.3.7 SCR-09: Result Screen (`ResultActivity`)
- **XML Layout File:** `res/layout/activity_result.xml`
- **Layout Wireframe:**
```
+------------------------------------------+
| <-- Home                      Modern Bed |
+------------------------------------------+
| +--------------------------------------+ |
| |                                      | |
| |         [ BeforeAfterView ]          | |
| |      (Shows Generated Redesign;      | |
| |       Slider reveals Original)       | |
| |                                      | |
| +--------------------------------------+ |
|  [<] Undo (2/4)    [>] Redo              |
|                                          |
|  [ COMPARE ]  [ CUSTOMIZE ]  [REGENERATE]|
|                                          |
|  [ SAVE ]       [ DOWNLOAD ]     [ SHARE]|
+------------------------------------------+
```
- **UI Element Inventory:**
  - `BeforeAfterView beforeAfterView`: Interactive dual-image slider widget.
  - `ImageButton btnUndo, btnRedo`: Managed by `DesignVersionManager`. Automatically disabled at boundary versions.
  - `Button btnCompare`: Toggles full-screen comparison or slider mode.
  - `Button btnCustomize`: Opens `CustomizeBottomSheet` modal (`SCR-10`).
  - `Button btnRegenerate`: Re-sends original photo and choices to obtain a new variation.
  - `Button btnSave`: Invokes `DesignRepository.saveDesign()` to persist to Firestore.
  - `Button btnDownload`: Calls `LocalImageStore.downloadToGallery()`.
  - `Button btnShare`: Calls `ShareHelper.shareImage()`.

### 5.3.8 SCR-10: Customization Panel (`CustomizeBottomSheet`)
- **XML Layout File:** `res/layout/bottom_sheet_customize.xml`
- **Layout Wireframe:**
```
+------------------------------------------+
| === Customize Your Design ===        [X] |
+------------------------------------------+
| Wall Color                               |
|  ( White ) ( Beige ) ( Navy ) ( Sage )   |
|                                          |
| Furniture Style                          |
|  ( Wood ) ( Modern ) ( Scandinavian )    |
|                                          |
| Curtains                                 |
|  ( Sheer ) ( Velvet ) ( Blinds )         |
|                                          |
| Lighting                                 |
|  ( Warm Ambient ) ( Spotlights ) ( Chandelier )
|                                          |
| Carpet / Flooring                        |
|  ( Hardwood ) ( Marble ) ( Wool Rug )    |
|                                          |
| Decorations                              |
|  ( Wall Art ) ( Minimal Accents )        |
|  - Plants:   [ Fiddle Leaf ] [ Palms ]   |
|  - Paintings:[ Abstract ] [ Minimalist ] |
|                                          |
| [========== GENERATE CUSTOMIZED =========]|
+------------------------------------------+
```
- **UI Element Inventory:**
  - Exactly six category selectors representing the confirmed Work Division specification.
  - Plants and Paintings clearly isolated as specialized sub-options under the Decorations selector.
  - `Button btnApplyCustomization`: Collects options into `CustomOptions`, closes sheet, and triggers `AiClient` with the **original photo** (`EXTRA_ORIGINAL_PATH`).

### 5.3.9 SCR-11 & SCR-12: History & Favorites Screens
- **XML Layout File:** `res/layout/fragment_history.xml`, `res/layout/item_design_card.xml`
- **Layout Wireframe:**
```
+------------------------------------------+
| Design History                           |
+------------------------------------------+
| +--------------------------------------+ |
| | [Generated Image Thumbnail]          | |
| | Modern Bedroom                       | |
| | Created: 27 Nov 2026, 04:30 PM   [*] | |
| +--------------------------------------+ |
| +--------------------------------------+ |
| | [Generated Image Thumbnail]          | |
| | Minimalist Living Room               | |
| | Created: 26 Nov 2026, 11:15 AM   [ ] | |
| +--------------------------------------+ |
|                                          |
+------------------------------------------+
```
- **UI Element Inventory:**
  - `RecyclerView rvHistory`: Arranged in a vertical linear or 2-column stagger grid layout.
  - `TextView tvEmpty`: Visible when dataset size is 0: *"No designs yet"*.
  - `ImageView ivThumbnail`: Loaded asynchronously via Glide from local image path. Falls back to placeholder drawable if file missing.
  - `ImageButton ibFavorite`: Toggles favorite state directly in Firestore.

### 5.3.10 SCR-13: Design Detail Screen (`DesignDetailActivity`)
- **XML Layout File:** `res/layout/activity_design_detail.xml`
- **Layout Wireframe:**
```
+------------------------------------------+
| <-- History                [*] Favorite  |
+------------------------------------------+
| +--------------------------------------+ |
| |         [ BeforeAfterView ]          | |
| |      (Compares Original & Saved)     | |
| +--------------------------------------+ |
|                                          |
| Room Type:  Bedroom                      |
| Style:      Modern                       |
| Colors:     Neutral Beige, Gold Accents  |
| Saved Date: 27 Nov 2026, 04:30 PM        |
|                                          |
| Prompt:                                  |
| "A professionally designed Modern..."    |
|                                          |
| [ DOWNLOAD ]    [ SHARE ]    [ DELETE ]  |
+------------------------------------------+
```
- **UI Element Inventory:**
  - `BeforeAfterView beforeAfterView`: Renders original and generated images loaded from local paths.
  - Metadata `TextView`s: Displays room type, style, colors, creation date, and prompt.
  - `Button btnDelete`: Displays alert confirmation dialog before invoking `DesignRepository.deleteDesign()`.

---

# 6. Database and Data Design

## 6.1 Cloud Firestore Data Architecture
Cloud Firestore serves as the primary persistent cloud document database for storing interior design metadata, user relationships, and visual style configurations. Firestore operates as a NoSQL document database, organizing data into top-level collections, documents, and sub-collections.

### 6.1.1 Collection Hierarchy and Path Structure
To enforce strict data privacy, ownership isolation, and efficient querying, the application organizes design documents under a user-partitioned path structure:

$$\text{Firestore Path:} \quad \mathbf{users/\{uid\}/designs/\{designId\}}$$

```mermaid
erDiagram
    USERS ||--o{ DESIGNS : owns
    USERS {
        string uid PK "Firebase Authentication UID"
        string email "User email address"
        string displayName "User full name"
    }
    DESIGNS {
        string id PK "Unique UUID v4"
        string userId FK "Owner UID matching path"
        string originalImagePath "Local filesystem path or cloud URI"
        string generatedImagePath "Local filesystem path or cloud URI"
        string roomType "Bedroom, Living Room, Kitchen, Office"
        string style "Modern, Minimalist, Luxury, Traditional"
        string colors "Selected color palette string"
        string prompt "Full English diffusion prompt"
        boolean isFavorite "Favorite flag"
        int64 createdAt "Unix epoch timestamp milliseconds"
    }
```

- **Top-Level Collection:** `users`
- **User Document ID:** `{uid}` (The unique identifier issued by Firebase Authentication upon registration).
- **Sub-Collection:** `designs`
- **Design Document ID:** `{designId}` (A client-generated UUID v4 string created at save time).

This path hierarchy guarantees that a user's designs are grouped under their personal node, preventing index pollution across users and simplifying security rule enforcement.

---

## 6.2 Design Data Model Specification
The domain entity `Design` is the central persistent data model in the application. It is defined in `com.example.aiinteriordesign.data.Design` (authored by Part 4 owner Dildar Ali during Week 1):

| Field Name | Firestore Data Type | Java Data Type | Nullable | Source | Description & Technical Constraints |
|---|---|---|---|---|---|
| `id` | String | `String` | No | PWD P4 | Unique design identifier matching the `{designId}` document key in Firestore. Generated via `UUID.randomUUID().toString()`. |
| `userId` | String | `String` | No | PWD P4 | Owner's Firebase Authentication UID (`auth.getCurrentUserId()`). Must match the parent `{uid}` in the document path. |
| `originalImagePath` | String | `String` | No | PWD P4 | Path pointing to the downscaled original room photo. Under Option A, stored as a local filesystem string (`/data/user/0/...`); under Option B, stored as a cloud storage URI. |
| `generatedImagePath` | String | `String` | No | PWD P4 | Path pointing to the generated redesign image. Under Option A, stored as a local filesystem string; under Option B, stored as a cloud storage URI. |
| `roomType` | String | `String` | No | PWD P4 | Interior room classification. Permitted values: `"Bedroom"`, `"Living Room"`, `"Kitchen"`, `"Office"`. |
| `style` | String | `String` | No | PWD P4 | Interior architectural design style. Permitted values: `"Modern"`, `"Minimalist"`, `"Luxury"`, `"Traditional"`. |
| `colors` | String | `String` | Yes | PWD P4 | User-selected color palette accents (e.g., `"Warm Beige, Gold Accents"` or `"Charcoal, White"`). Type TBD (OI-19). |
| `prompt` | String | `String` | No | PWD P4 | The complete generative prompt synthesized by `PromptBuilder` and used to generate the redesign. |
| `isFavorite` | Boolean | `boolean` | No | PWD P4 | Favorite status flag. Defaults to `false` when a design is initially saved (`FR-SAVE-007`). |
| `createdAt` | Integer (timestamp) | `long` / `Timestamp` | No | PWD P4 | Creation timestamp in Unix epoch milliseconds (`System.currentTimeMillis()`) used for `orderBy("createdAt", Query.Direction.DESCENDING)`. |

*Design Model Invariant:* Exactly ten fields are defined. Customization choices are reflected within `prompt` and are not stored as separate schema attributes. No additional unapproved attributes exist in the baseline schema.

---

## 6.3 Cloud Firestore Security Rules
Security rules are deployed directly to Firebase to enforce server-side access control, preventing unauthorized data modification or cross-user data leakage:

```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {

    // Match any document within a user's personal designs sub-collection
    match /users/{userId}/designs/{designId} {
      
      // 1. Enforce authentication: Request must originate from an authenticated session
      // 2. Enforce user partition isolation: The authenticated token's UID must match the path userId
      allow read, write: if request.auth != null && request.auth.uid == userId;

      // Ensure that on create/update, the internal userId field equals the path userId
      allow create: if request.auth != null 
                    && request.auth.uid == userId
                    && request.resource.data.userId == userId;

      // Allow deletion only by the verified document owner
      allow delete: if request.auth != null && request.auth.uid == userId;
    }

    // Default deny rule for all other unmapped paths
    match /{document=**} {
      allow read, write: if false;
    }
  }
}
```

---

## 6.4 Image Storage Architecture, Boundaries and Limitations

### 6.4.1 Architectural Decision Status: Option A vs. Option B (OI-03)
The SRS and project documents specify that image storage architecture remains an open team decision requiring instructor confirmation:
- **Option A (Planned Baseline): Local App Storage (`LocalImageStore`)**
  Image files are saved directly in Android persistent internal app storage. Cloud Firestore stores only text metadata and local filesystem path strings.
- **Option B (Unconfirmed Alternative): Firebase Storage**
  Binary image files are uploaded to Google Firebase Cloud Storage, and public HTTPS download URLs or cloud storage URIs are stored in Cloud Firestore.

The SDS designs for **Option A** as the concrete baseline implementation while maintaining clear separation so Option B can be adopted if approved.

### 6.4.2 Detailed Clarification of Local Storage Types (Option A)
To resolve prior ambiguities regarding data loss, the SDS formally specifies Android storage boundaries:

```mermaid
graph TD
    subgraph Android_OS_Storage["Android Device Storage Hierarchy"]
        subgraph App_Sandbox["Application Private Sandbox (/data/user/0/com.example.aiinteriordesign/)"]
            CacheDir["context.getCacheDir()<br/>(Temporary files, downscale buffers)<br/>*Purged by OS under storage pressure<br/>*Purged when user taps 'Clear Cache'"]
            FilesDir["context.getFilesDir() / LocalImageStore<br/>(Persistent design images: orig_*.jpg, gen_*.jpg)<br/>*Preserved across restarts and cache clears<br/>*Purged ONLY when user taps 'Clear Data'<br/>*Purged when application is uninstalled"]
        end
        subgraph Shared_Storage["External / Shared Storage"]
            MediaStorePictures["MediaStore: Pictures/AI_Interior_Design/<br/>(Exported final designs, public gallery)<br/>*Permanent; survives app uninstallation"]
        end
    end

    App_Sandbox -.->|Download Action| MediaStorePictures
```

1. **App Cache Files (`context.getCacheDir()`):**
   - Temporary scratch space. Android may delete files here automatically when the device is low on storage, or when the user invokes **Clear Cache** in settings.
   - `LocalImageStore` **does not** store saved designs in `getCacheDir()`. It uses cache directories only for transient bitmap decoding buffers. Therefore, clearing cache **does not** delete a user's saved designs.
2. **Persistent Internal Files (`context.getFilesDir() + "/designs/"`):**
   - Private sandboxed application storage.
   - Files stored here are accessible only by the application's Linux UID.
   - These files **survive routine cache clears and application restarts**.
3. **Clearing Application Data ("Clear Storage" / "Clear Data"):**
   - A manual, destructive user action in Android system settings.
   - Android wipes the entire `/data/user/0/com.example.aiinteriordesign/` folder, including all files in `context.getFilesDir()`.
   - *Impact under Option A:* All local original and generated images are permanently deleted from disk.
4. **Application Uninstallation:**
   - Android completely deletes the application sandbox. All local image files are permanently lost.
5. **Cross-Device Availability Boundary:**
   - Because Cloud Firestore stores only local path strings (e.g., `/data/user/0/com.example.aiinteriordesign/files/designs/gen_1732700000.jpg`), storing paths in Firestore **does not** transfer, upload, or sync image files to the cloud.
   - If a user logs into their account from a second physical device, Cloud Firestore retrieves the design metadata documents, but the local filesystem paths point to files that exist only on the first device.
6. **Graceful UI Fallback (`FR-HIST-009`, `FR-DET-008`):**
   - When Glide attempts to load an image path that does not exist on disk, the UI catches the resource failure and displays a clean placeholder graphic (`R.drawable.placeholder_missing_image`) with the caption *"Image file unavailable on this device"*, preventing crashes.

---

## 6.5 Session and In-Memory Data Lifecycle

| Data Entity | Storage Location | Creation Trigger | Lifecycle & Scope | Persistence / Destruction |
|---|---|---|---|---|
| **Temporary Downscaled Photo** | `context.getFilesDir() + "/temp_original.jpg"` | User picks image in `NewDesignActivity` | Single design creation flow | Overwritten on next pick; cleaned up when `NewDesignActivity` completes |
| **`CustomOptions`** | In-Memory Object Instance | User modifies chips in `CustomizeBottomSheet` | Active result screen session | Discarded when bottom sheet is dismissed or `ResultActivity` finishes |
| **`DesignVersionManager` Version Stack** | Volatile `ArrayList<DesignVersion>` in heap | First generation, customization, or regenerate | Active `ResultActivity` session | Destroyed when `ResultActivity.finish()` is called |
| **Active `uid`** | In-Memory string via `FirebaseAuth` | Successful Login or Registration | Active authenticated session | Cleared upon `AuthManager.logout()` |
| **Saved `Design` Document** | Cloud Firestore NoSQL document | User taps **Save** in `ResultActivity` | Permanent until deleted | Persists in cloud indefinitely across device restarts and app reinstalls |
| **Persistent Image File** | `context.getFilesDir() + "/designs/*.jpg"` | AI generation success | Associated with local saved design | Survives cache clears; removed on app data wipe or app uninstall |
| **Gallery Exported Image** | Device Storage via `MediaStore` | User taps **Download** | Permanent user media | Survives app uninstallation |

---

# 7. Class and Interface Design

## 7.1 UML Class Diagram
The following class diagram specifies the object-oriented structure of the primary Java classes, their attributes, method signatures, access modifiers, and structural relationships across the four project parts.

```mermaid
classDiagram
    direction TB

    %% Common Constants
    class Constants {
        +String EXTRA_ORIGINAL_PATH$
        +String EXTRA_GENERATED_PATH$
        +String EXTRA_ROOM_TYPE$
        +String EXTRA_STYLE$
        +String EXTRA_COLORS$
        +String EXTRA_PROMPT$
    }

    %% Part 1 - Auth & Comparison
    class AuthManager {
        -FirebaseAuth mAuth
        +isUserLoggedIn() boolean
        +getCurrentUserId() String
        +signUp(String name, String email, String password, AuthCallback cb) void
        +login(String email, String password, AuthCallback cb) void
        +logout() void
    }

    class BeforeAfterView {
        -ImageView bottomImageView
        -ImageView topImageView
        -View splitHandle
        -float splitXPosition
        +setImages(String originalPath, String generatedPath) void
        #dispatchDraw(Canvas canvas) void
        +onTouchEvent(MotionEvent event) boolean
    }

    %% Part 2 - Ingestion & AI
    class ImagePickerHelper {
        +int TARGET_LONGEST_SIDE$
        +openGallery(Activity activity, int requestCode) void
        +openCamera(Activity activity, int requestCode) Uri
        +resizeAndSaveBitmap(Context ctx, Uri sourceUri) String
        -calculateInSampleSize(BitmapFactory.Options opt, int reqWidth, int reqHeight)$ int
    }

    class PromptBuilder {
        +build(String roomType, String style, String colors, CustomOptions custom)$ String
    }

    class ApiConfig {
        +getApiKey()$ String
        +getBaseUrl()$ String
    }

    class AiClient {
        -ExecutorService executor
        +generate(String imagePath, String prompt, AiCallback cb) void
    }

    class AiApiService {
        <<interface>>
        +generateImage(MultipartBody.Part image, RequestBody prompt) Call~ResponseBody~
    }

    %% Part 3 - Result & Customization
    class CustomOptions {
        -String wallColor
        -String furnitureStyle
        -String curtains
        -String lighting
        -String carpetFlooring
        -String decorations
        +getWallColor() String
        +setWallColor(String) void
        +getFurnitureStyle() String
        +setFurnitureStyle(String) void
        +getCurtains() String
        +setCurtains(String) void
        +getLighting() String
        +setLighting(String) void
        +getCarpetFlooring() String
        +setCarpetFlooring(String) void
        +getDecorations() String
        +setDecorations(String) void
        +hasOptions() boolean
    }

    class DesignVersionManager {
        -List~DesignVersion~ versions
        -int currentIndex
        +addVersion(String imagePath, String prompt) void
        +undo() DesignVersion
        +redo() DesignVersion
        +canUndo() boolean
        +canRedo() boolean
        +getCurrent() DesignVersion
    }

    class ResultActivity {
        -BeforeAfterView beforeAfterView
        -DesignVersionManager versionManager
        -String originalPath
        -String currentPrompt
        +onCreate(Bundle savedInstanceState) void
        -handleCustomize() void
        -handleRegenerate() void
        -handleSave() void
        -handleDownload() void
        -handleShare() void
    }

    class CustomizeBottomSheet {
        -CustomOptions selectedOptions
        +show(FragmentManager fm, String tag) void
        -collectSelections() CustomOptions
    }

    %% Part 4 - Repository, Storage & Sharing
    class Design {
        -String id
        -String userId
        -String originalImagePath
        -String generatedImagePath
        -String roomType
        -String style
        -String colors
        -String prompt
        -boolean isFavorite
        -long createdAt
        +getId() String
        +getUserId() String
        +getOriginalImagePath() String
        +getGeneratedImagePath() String
        +getRoomType() String
        +getStyle() String
        +getColors() String
        +getPrompt() String
        +isFavorite() boolean
        +setFavorite(boolean) void
        +getCreatedAt() long
    }

    class DesignRepository {
        -FirebaseFirestore db
        +saveDesign(Design design, RepoCallback cb) void
        +getUserDesigns(String uid, DesignsCallback cb) void
        +setFavorite(String uid, String designId, boolean isFav, RepoCallback cb) void
        +deleteDesign(String uid, String designId, RepoCallback cb) void
    }

    class LocalImageStore {
        +saveImageLocally(Context ctx, Bitmap bitmap, String prefix)$ String
        +downloadToGallery(Context ctx, String imagePath)$ boolean
    }

    class ShareHelper {
        +shareImage(Context ctx, String imagePath)$ void
    }

    class DesignAdapter {
        -List~Design~ designList
        -OnDesignClickListener listener
        +onCreateViewHolder(ViewGroup parent, int viewType) ViewHolder
        +onBindViewHolder(ViewHolder holder, int position) void
        +getItemCount() int
    }

    %% Relationships
    ResultActivity ..> Constants : Reads Extras
    ResultActivity --> BeforeAfterView : Hosts
    ResultActivity --> DesignVersionManager : Manages
    ResultActivity ..> CustomizeBottomSheet : Launches
    ResultActivity ..> PromptBuilder : Synthesizes
    ResultActivity ..> AiClient : Generates
    ResultActivity ..> DesignRepository : Persists
    ResultActivity ..> LocalImageStore : Downloads
    ResultActivity ..> ShareHelper : Shares

    CustomizeBottomSheet --> CustomOptions : Builds
    AiClient ..> ApiConfig : Reads Secret
    AiClient ..> AiApiService : Invokes

    DesignRepository --> Design : Persists/Deserializes
    DesignAdapter --> Design : Displays
```

---

## 7.2 Shared Java Class Specifications

### 7.2.1 `Constants` (Shared Common Class)
- **Package:** `com.example.aiinteriordesign.constants`
- **Responsibility:** Centralized repository of confirmed public constant keys for Intent extra passing and shared preferences (`PWD Rules`).
- **Field Definitions:**
```java
package com.example.aiinteriordesign.constants;

public final class Constants {
    private Constants() {} // Enforce non-instantiability

    public static final String EXTRA_ORIGINAL_PATH  = "extra_original_path";
    public static final String EXTRA_GENERATED_PATH = "extra_generated_path";
    public static final String EXTRA_ROOM_TYPE      = "extra_room_type";
    public static final String EXTRA_STYLE          = "extra_style";
    public static final String EXTRA_COLORS         = "extra_colors";
    public static final String EXTRA_PROMPT         = "extra_prompt";
}
```

### 7.2.2 `AuthManager` (Part 1 - Laraib Safdar)
- **Package:** `com.example.aiinteriordesign.auth`
- **Responsibility:** Wraps `FirebaseAuth` to isolate external authentication SDK calls from activity code.
- **Methods:**
  - `public boolean isUserLoggedIn()`: Returns `mAuth.getCurrentUser() != null`.
  - `public String getCurrentUserId()`: Returns current `mAuth.getUid()`, or `null` if unauthenticated.
  - `public void signUp(String name, String email, String password, AuthCallback callback)`: Calls `mAuth.createUserWithEmailAndPassword()`. On task success, updates user profile with `name` and invokes `callback.onSuccess(uid)`.
  - `public void login(String email, String password, AuthCallback callback)`: Calls `mAuth.signInWithEmailAndPassword()`. On task success, invokes `callback.onSuccess(uid)`.
  - `public void logout()`: Calls `mAuth.signOut()`.

### 7.2.3 `BeforeAfterView` (Part 1 - Laraib Safdar)
- **Package:** `com.example.aiinteriordesign.ui`
- **Responsibility:** Custom UI split-slider widget for visual comparison of original and redesign photos.
- **Methods:**
  - `public void setImages(String originalPath, String generatedPath)`: Loads images asynchronously via Glide into `bottomImageView` and `topImageView`.
  - `protected void dispatchDraw(Canvas canvas)`: Clips canvas at `splitXPosition` when rendering `topImageView`.
  - `public boolean onTouchEvent(MotionEvent event)`: Tracks touch drag movements and requests redraws via `invalidate()`.

### 7.2.4 `ImagePickerHelper` (Part 2 - Haris Faisal)
- **Package:** `com.example.aiinteriordesign.ingestion`
- **Responsibility:** Launches system gallery and camera intents and resizes selected images to ~1024 px longest-side.
- **Methods:**
  - `public void openGallery(Activity activity, int requestCode)`: Dispatches `ACTION_GET_CONTENT` intent.
  - `public Uri openCamera(Activity activity, int requestCode)`: Creates private file URI via FileProvider and dispatches `ACTION_IMAGE_CAPTURE`.
  - `public String resizeAndSaveBitmap(Context ctx, Uri uri)`: Decodes, downscales using sample sizing, applies EXIF rotation, writes JPEG to internal storage, and returns absolute path string.

### 7.2.5 `PromptBuilder` (Part 2 - Haris Faisal)
- **Package:** `com.example.aiinteriordesign.ai`
- **Responsibility:** Synthesizes generative prompt strings containing room selections, styling parameters, customization options, and layout preservation constraints.
- **Methods:**
  - `public static String build(String roomType, String style, String colors, CustomOptions custom)`: Formulates complete English prompt string.

### 7.2.6 `ApiConfig` (Part 2 - Haris Faisal)
- **Package:** `com.example.aiinteriordesign.ai`
- **Responsibility:** Provides the secret AI API key and base endpoint URL. Key is stored in `local.properties` and injected via `BuildConfig.AI_API_KEY` (`PWD P2, Rules`).
- **Methods:**
  - `public static String getApiKey()`: Returns `BuildConfig.AI_API_KEY`.
  - `public static String getBaseUrl()`: Returns base endpoint URL (TBD under OI-05).

### 7.2.7 `AiClient` & `AiApiService` (Part 2 - Haris Faisal)
- **Package:** `com.example.aiinteriordesign.ai`
- **Responsibility:** Asynchronous HTTP communication with external AI service.
- **Methods:**
  - `public void generate(String imagePath, String prompt, AiCallback callback)`: Submits multipart HTTP request in background; reads response; writes generated bitmap to local storage; executes callback on main UI thread.

### 7.2.8 `CustomOptions` (Part 3 - Muhammad Usman Siddique)
- **Package:** `com.example.aiinteriordesign.result`
- **Responsibility:** In-memory value object capturing the user's styling choices across the six confirmed customization categories.
- **Attributes:** `wallColor`, `furnitureStyle`, `curtains`, `lighting`, `carpetFlooring`, `decorations`. Includes standard getters, setters, and `hasOptions()`.

### 7.2.9 `CustomizeBottomSheet` (Part 3 - Muhammad Usman Siddique)
- **Package:** `com.example.aiinteriordesign.result`
- **Responsibility:** Modal bottom sheet dialog rendering selectors for the six categories and capturing user selections into `CustomOptions`.
- **Methods:**
  - `public void setOnOptionsSelectedListener(OnOptionsSelectedListener listener)`: Registers callback fired when **Generate Customized** is pressed.

### 7.2.10 `DesignVersionManager` (Part 3 - Muhammad Usman Siddique)
- **Package:** `com.example.aiinteriordesign.result`
- **Responsibility:** Volatile session version history stack managing iterative redesigns for Undo/Redo navigation.
- **Methods:**
  - `public void addVersion(String imagePath, String prompt)`: Appends version, truncates redo history, updates index.
  - `public DesignVersion undo()`: Decrements index and returns previous version.
  - `public DesignVersion redo()`: Increments index and returns next version.
  - `public boolean canUndo()`, `public boolean canRedo()`: Boundary state checks.
  - `public DesignVersion getCurrent()`: Returns currently active version.

### 7.2.11 `ResultActivity` (Part 3 - Muhammad Usman Siddique)
- **Package:** `com.example.aiinteriordesign.result`
- **Responsibility:** Orchestrates redesign visualization, version management, customization dialogs, and delegates save/download/share operations.

### 7.2.12 `Design` (Part 4 - Dildar Ali)
- **Package:** `com.example.aiinteriordesign.data`
- **Responsibility:** Persistent domain entity mapped to Firestore documents at `users/{uid}/designs/{designId}`.
- **Attributes:** 10 confirmed fields (`id`, `userId`, `originalImagePath`, `generatedImagePath`, `roomType`, `style`, `colors`, `prompt`, `isFavorite`, `createdAt`) with full getters, setters, and no-arg constructor required for Firestore deserialization.

### 7.2.13 `DesignRepository` (Part 4 - Dildar Ali)
- **Package:** `com.example.aiinteriordesign.data`
- **Responsibility:** Encapsulates Cloud Firestore CRUD operations.
- **Methods:**
  - `public void saveDesign(Design design, RepoCallback cb)`: Writes document to `users/{uid}/designs/{design.id}`.
  - `public void getUserDesigns(String uid, DesignsCallback cb)`: Queries documents ordered newest first.
  - `public void setFavorite(String uid, String designId, boolean isFav, RepoCallback cb)`: Updates `isFavorite` attribute.
  - `public void deleteDesign(String uid, String designId, RepoCallback cb)`: Deletes document from Firestore.

### 7.2.14 `LocalImageStore` (Part 4 - Dildar Ali)
- **Package:** `com.example.aiinteriordesign.data`
- **Responsibility:** Sandboxed disk storage in `context.getFilesDir()` and MediaStore gallery export.
- **Methods:**
  - `public static String saveImageLocally(Context ctx, Bitmap bitmap, String prefix)`: Writes compressed JPEG to private storage.
  - `public static boolean downloadToGallery(Context ctx, String imagePath)`: Copies image into device Gallery via MediaStore.

### 7.2.15 `ShareHelper` (Part 4 - Dildar Ali)
- **Package:** `com.example.aiinteriordesign.share`
- **Responsibility:** Creates secure `content://` URIs via FileProvider and launches Android system `ACTION_SEND` chooser.
- **Methods:**
  - `public static void shareImage(Context ctx, String imagePath)`: Launches share sheet.

### 7.2.16 `DesignAdapter` (Part 4 - Dildar Ali)
- **Package:** `com.example.aiinteriordesign.history`
- **Responsibility:** Android `RecyclerView.Adapter` binding `Design` objects to card view holders with Glide image loading.

---

## 7.3 Intent Extras Inter-Component Contract
Data transfer between Android Activities is strictly mediated by the six confirmed keys defined in `Constants.java`. No implicit or unapproved keys are permitted:

```java
Intent intent = new Intent(NewDesignActivity.this, ResultActivity.class);
intent.putExtra(Constants.EXTRA_ORIGINAL_PATH, originalImagePath);
intent.putExtra(Constants.EXTRA_GENERATED_PATH, generatedImagePath);
intent.putExtra(Constants.EXTRA_ROOM_TYPE, selectedRoomType);
intent.putExtra(Constants.EXTRA_STYLE, selectedStyle);
intent.putExtra(Constants.EXTRA_COLORS, selectedColors);
intent.putExtra(Constants.EXTRA_PROMPT, fullPrompt);
startActivity(intent);
```

| Extra Key Constant | Data Type | Producer Activity | Consumer Activity | Description |
|---|---|---|---|---|
| `EXTRA_ORIGINAL_PATH` | `String` | `NewDesignActivity` | `ResultActivity` | Absolute path of downscaled original room photo on local disk. |
| `EXTRA_GENERATED_PATH`| `String` | `NewDesignActivity` | `ResultActivity` | Absolute path of initial generated redesign image on local disk. |
| `EXTRA_ROOM_TYPE` | `String` | `NewDesignActivity` | `ResultActivity` | Selected room classification (Bedroom, Living Room, etc.). |
| `EXTRA_STYLE` | `String` | `NewDesignActivity` | `ResultActivity` | Selected architectural style (Modern, Minimalist, etc.). |
| `EXTRA_COLORS` | `String` | `NewDesignActivity` | `ResultActivity` | Selected color palette string. |
| `EXTRA_PROMPT` | `String` | `NewDesignActivity` | `ResultActivity` | Synthesized prompt string used for initial generation. |

---

## 7.4 Activity Lifecycle and State Retention Strategies
Under Android operating system dynamics, runtime configuration changes (such as device screen orientation rotation) trigger destruction and recreation of the active `Activity`. To satisfy **Requirement NFR-REL-003** (*"Rotating the device on ResultActivity shall not lose the result"*):
1. **ResultActivity State Retention:**
   - Overrides `onSaveInstanceState(Bundle outState)` to persist the active version index and list of local image paths.
   - Alternatively, caches the active `DesignVersionManager` in an Android Jetpack `ViewModel` (`ResultViewModel`) scoped to the Activity lifecycle. Because `ViewModel` survives configuration changes, rotating the screen preserves the entire session version stack and slider state without re-invoking network calls.
2. **Backstack Sanitation:**
   - `SplashActivity` calls `finish()` immediately upon dispatching `HomeActivity` or `LoginActivity`.
   - `LoginActivity` and `SignupActivity` use `FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK` when entering `HomeActivity`, preventing users from pressing Back into authentication screens.

---

# 8. Sequence and Activity Diagrams

## 8.1 Workflow 1: User Account Registration
Demonstrates account creation, input validation, Firebase Authentication integration, profile initialization, and transition to `HomeActivity`.

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant View as SignupActivity
    participant Auth as AuthManager
    participant FB as FirebaseAuth
    participant Home as HomeActivity

    User->>View: Enters name, email, password, confirmPassword
    User->>View: Taps "Sign Up"
    View->>View: Validates input (non-empty, email pattern, matching passwords)
    alt Validation Fails
        View-->>User: Displays inline error (setError)
    else Validation Succeeds
        View->>View: Shows ProgressBar, disables buttons
        View->>Auth: signUp(name, email, password, callback)
        Auth->>FB: createUserWithEmailAndPassword(email, password)
        alt Account Creation Fails
            FB-->>Auth: Exception (e.g. Email Already In Use)
            Auth-->>View: onFailure(errorMessage)
            View->>View: Hides ProgressBar, enables buttons
            View-->>User: Displays error Toast / Snackbar
        else Account Creation Succeeds
            FB-->>Auth: AuthResult (FirebaseUser)
            Auth->>FB: updateProfile(UserProfileChangeRequest with Name)
            FB-->>Auth: Profile Updated
            Auth-->>View: onSuccess(uid)
            View->>Home: Intent (FLAG_CLEAR_TASK | FLAG_NEW_TASK)
            View->>View: finish()
            Home-->>User: Displays Home screen (authenticated)
        end
    end
```

---

## 8.2 Workflow 2: User Login and Session Initialization
Demonstrates credential verification via Firebase Authentication, session token caching, and routing to `HomeActivity`.

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant View as LoginActivity
    participant Auth as AuthManager
    participant FB as FirebaseAuth
    participant Home as HomeActivity

    User->>View: Enters email and password
    User->>View: Taps "Log In"
    View->>View: Validates fields non-empty
    View->>View: Shows ProgressBar, disables inputs
    View->>Auth: login(email, password, callback)
    Auth->>FB: signInWithEmailAndPassword(email, password)
    alt Authentication Fails
        FB-->>Auth: Exception (Wrong password / User not found)
        Auth-->>View: onFailure(errorMessage)
        View->>View: Hides ProgressBar, re-enables inputs
        View-->>User: Displays error: "Invalid email or password"
    else Authentication Succeeds
        FB-->>Auth: AuthResult (FirebaseUser)
        Auth-->>View: onSuccess(uid)
        View->>Home: Intent (FLAG_CLEAR_TASK | FLAG_NEW_TASK)
        View->>View: finish()
        Home-->>User: Displays Home screen (authenticated)
    end
```

---

## 8.3 Workflow 3: Room Image Capture / Selection and Pre-processing
Illustrates media intake from Android Gallery or Camera, runtime permission verification, aspect-ratio downscaling to ~1024 px on the longest side, and preview rendering.

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant View as NewDesignActivity
    participant Helper as ImagePickerHelper
    participant OS as Android System (Gallery/Camera)
    participant Disk as Internal App Storage

    User->>View: Taps "Choose from Gallery" or "Take Photo"
    View->>Helper: Check & Request Permissions
    alt Permissions Denied
        Helper-->>View: Permission denied callback
        View-->>User: Displays explanation dialog / Toast
    else Permissions Granted
        View->>OS: Dispatches ACTION_GET_CONTENT or ACTION_IMAGE_CAPTURE
        User->>OS: Selects photo or captures image
        OS-->>View: onActivityResult(Uri photoUri)
        View->>Helper: resizeAndSaveBitmap(context, photoUri)
        Helper->>Helper: Decodes stream bounds (inJustDecodeBounds=true)
        Helper->>Helper: Computes inSampleSize (target ~1024 px longest edge)
        Helper->>Helper: Decodes sampled Bitmap & inspects EXIF rotation
        Helper->>Disk: Writes compressed JPEG to context.getFilesDir()/temp_original.jpg
        Disk-->>Helper: File saved (originalImagePath)
        Helper-->>View: Returns originalImagePath
        View->>View: Binds originalImagePath to ivPreview via Glide
        View->>View: Validates form; enables "Generate" if selections complete
        View-->>User: Renders downscaled image preview
    end
```

---

## 8.4 Workflow 4: Initial AI Design Generation
Details generative prompt synthesis by `PromptBuilder`, background worker thread execution by `AiClient`, local image caching, and opening `ResultActivity` with the six shared Intent extras.

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant View as NewDesignActivity
    participant PB as PromptBuilder
    participant Client as AiClient
    participant API as External AI API (TBD)
    participant Store as LocalImageStore
    participant Result as ResultActivity

    User->>View: Selects Room Type, Style, Colors
    User->>View: Taps "Generate"
    View->>PB: build(roomType, style, colors, null)
    PB-->>View: Returns compiled prompt string
    View->>View: Displays Generating Dialog (SCR-07, non-cancelable)
    View->>Client: generate(originalImagePath, prompt, callback)
    Client->>API: HTTP POST multipart/form-data (originalImage, prompt, Auth Header)
    alt Generation Fails (Timeout / 429 Limit / 500 Error)
        API-->>Client: Error response / Exception
        Client-->>View: onFailure(errorType, message)
        View->>View: Dismisses Generating Dialog
        View->>View: Displays Error Dialog (SCR-08) with "Try Again"
        View-->>User: Error feedback; user can tap Try Again
    else Generation Succeeds (200 OK)
        API-->>Client: Image binary payload (or URL)
        Client->>Store: saveImageLocally(context, generatedBitmap, "gen_")
        Store-->>Client: Returns generatedImagePath
        Client-->>View: onSuccess(generatedImagePath)
        View->>View: Dismisses Generating Dialog
        View->>Result: Explicit Intent with 6 Extras (EXTRA_ORIGINAL_PATH, EXTRA_GENERATED_PATH, etc.)
        Result-->>User: Displays redesign in ResultActivity
    end
```

---

## 8.5 Workflow 5: Design Customization Cycle
Demonstrates the iterative customization workflow, strictly enforcing that every customization request re-submits the **original room photo** (`EXTRA_ORIGINAL_PATH`) to `AiClient`.

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant View as ResultActivity
    participant Sheet as CustomizeBottomSheet
    participant Options as CustomOptions
    participant PB as PromptBuilder
    participant Client as AiClient
    participant API as External AI API (TBD)
    participant Store as LocalImageStore
    participant VM as DesignVersionManager

    User->>View: Taps "Customize" button
    View->>Sheet: show(getSupportFragmentManager(), "CustomizeSheet")
    Sheet-->>User: Displays 6 styling categories (Wall, Furniture, Curtains, Lighting, Floor, Decor)
    User->>Sheet: Selects styling chips (e.g. Sage Green walls, Wood furniture)
    User->>Sheet: Taps "Generate Customized"
    Sheet->>Options: Builds CustomOptions object
    Sheet-->>View: onOptionsSelected(customOptions)
    View->>Sheet: dismiss()
    View->>View: Displays Generating Dialog (SCR-07)
    View->>PB: build(roomType, style, colors, customOptions)
    PB-->>View: Returns updated customization prompt
    Note over View,Client: CRITICAL: Pass EXTRA_ORIGINAL_PATH (NEVER previous generated image)
    View->>Client: generate(EXTRA_ORIGINAL_PATH, updatedPrompt, callback)
    Client->>API: HTTP POST multipart/form-data (ORIGINAL image, updatedPrompt)
    alt API Error
        API-->>Client: Network/Quota Error
        Client-->>View: onFailure(error)
        View->>View: Dismisses Loading; shows Error Dialog (SCR-08)
        View-->>User: Error message; versions in VM remain unchanged
    else API Success
        API-->>Client: New redesign image payload
        Client->>Store: saveImageLocally(context, bitmap, "gen_")
        Store-->>Client: Returns newGeneratedPath
        Client-->>View: onSuccess(newGeneratedPath)
        View->>VM: addVersion(newGeneratedPath, updatedPrompt)
        View->>View: Dismisses Generating Dialog
        View->>View: Updates BeforeAfterView with newGeneratedPath
        View->>View: Updates Undo/Redo button states (canUndo = true)
        View-->>User: Displays new customized redesign
    end
```

---

## 8.6 Workflow 6: Session Undo and Redo
Shows in-memory session version navigation using `DesignVersionManager`. Highlights that Undo/Redo operations never issue network calls or modify Cloud Firestore.

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant View as ResultActivity
    participant VM as DesignVersionManager
    participant BAV as BeforeAfterView
    participant Glide as Glide Library

    Note over View,VM: Active session has versions: [V0 (Initial), V1 (Customized), V2 (Regenerated)]
    User->>View: Taps "Undo"
    View->>VM: canUndo()
    VM-->>View: true (currentIndex = 2)
    View->>VM: undo()
    VM->>VM: Decrements currentIndex (2 -> 1)
    VM-->>View: Returns DesignVersion V1 (imagePath_1, prompt_1)
    View->>Glide: Loads imagePath_1 into BAV topImageView
    View->>View: Updates Undo/Redo button states (canUndo=true, canRedo=true)
    View-->>User: Displays V1 design on screen

    User->>View: Taps "Undo" again
    View->>VM: undo()
    VM->>VM: Decrements currentIndex (1 -> 0)
    VM-->>View: Returns DesignVersion V0 (imagePath_0, prompt_0)
    View->>Glide: Loads imagePath_0 into BAV topImageView
    View->>View: Updates Undo/Redo button states (canUndo=false, canRedo=true)
    View-->>User: Displays V0 initial design (Undo button disabled)

    User->>View: Taps "Redo"
    View->>VM: redo()
    VM->>VM: Increments currentIndex (0 -> 1)
    VM-->>View: Returns DesignVersion V1
    View->>Glide: Loads imagePath_1 into BAV topImageView
    View->>View: Updates Undo/Redo button states (canUndo=true, canRedo=true)
    View-->>User: Displays V1 design on screen
```

---

## 8.7 Workflow 7: Save Design to Firestore and Local Storage
Demonstrates persisting the single currently active design version into Cloud Firestore and local storage, partitioned by user ID.

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant View as ResultActivity
    participant VM as DesignVersionManager
    participant Auth as AuthManager
    participant Repo as DesignRepository
    participant FS as Cloud Firestore

    User->>View: Taps "Save" button
    View->>VM: getCurrent()
    VM-->>View: Returns active DesignVersion (imagePath, prompt)
    View->>Auth: getCurrentUserId()
    Auth-->>View: Returns uid
    View->>View: Instantiates Design(id=UUID, userId=uid, originalPath, imagePath, ..., isFavorite=false, createdAt)
    View->>View: Disables Save button (prevents duplicate submissions)
    View->>Repo: saveDesign(design, callback)
    Repo->>FS: collection("users").document(uid).collection("designs").document(designId).set(designMap)
    alt Firestore Write Error
        FS-->>Repo: Exception (Permission / Network error)
        Repo-->>View: onFailure(error)
        View->>View: Re-enables Save button
        View-->>User: Displays error Toast: "Failed to save design"
    else Firestore Write Success
        FS-->>Repo: Document successfully written
        Repo-->>View: onSuccess()
        View->>View: Marks design as saved in UI
        View-->>User: Displays Toast: "Design saved to History"
    end
```

---

## 8.8 Workflow 8: View Design History
Illustrates querying user-specific design documents from Cloud Firestore, ordering newest first, and handling missing local image files via placeholders.

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant Home as HomeActivity
    participant View as HistoryFragment
    participant Auth as AuthManager
    participant Repo as DesignRepository
    participant FS as Cloud Firestore
    participant Adapter as DesignAdapter
    participant Glide as Glide Library

    User->>Home: Taps "History" navigation tab
    Home->>View: onResume() lifecycle event
    View->>View: Displays loading indicator
    View->>Auth: getCurrentUserId()
    Auth-->>View: Returns uid
    View->>Repo: getUserDesigns(uid, callback)
    Repo->>FS: users/{uid}/designs.orderBy("createdAt", DESCENDING).get()
    alt Query Error
        FS-->>Repo: Exception
        Repo-->>View: onFailure(error)
        View->>View: Hides loading indicator; shows error banner
        View-->>User: Displays "Unable to load history"
    else Query Success
        FS-->>Repo: QuerySnapshot (List of DocumentSnapshots)
        Repo->>Repo: Deserializes snapshots into List<Design>
        Repo-->>View: onSuccess(designList)
        View->>View: Hides loading indicator
        alt designList is Empty
            View->>View: Shows empty-state view ("No designs yet")
            View-->>User: Displays empty state
        else designList has Items
            View->>Adapter: updateData(designList)
            Adapter->>Glide: Loads generatedImagePath for each item
            alt Local file missing (cleared data / different device)
                Glide-->>Adapter: Resource load failure
                Adapter->>Adapter: Binds placeholder_missing_image
            else Local file exists
                Glide-->>Adapter: Bitmap decoded successfully
                Adapter->>Adapter: Renders redesign thumbnail
            end
            View-->>User: Renders chronological design cards list
        end
    end
```

---

## 8.9 Workflow 9: Manage Favorites (Toggle State)
Details toggling the `isFavorite` boolean flag in Cloud Firestore from `HistoryFragment` or `DesignDetailActivity`.

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant View as DesignDetailActivity (or DesignAdapter)
    participant Auth as AuthManager
    participant Repo as DesignRepository
    participant FS as Cloud Firestore

    User->>View: Taps Heart (Favorite) icon
    View->>View: Inverts local favorite state: newFav = !isFavorite
    View->>View: Updates UI heart icon immediately (optimistic UI update)
    View->>Auth: getCurrentUserId()
    Auth-->>View: Returns uid
    View->>Repo: setFavorite(uid, designId, newFav, callback)
    Repo->>FS: users/{uid}/designs/{designId}.update("isFavorite", newFav)
    alt Update Fails
        FS-->>Repo: Network / Permission Error
        Repo-->>View: onFailure(error)
        View->>View: Reverts heart icon to previous state
        View-->>User: Displays Toast: "Failed to update favorite"
    else Update Succeeds
        FS-->>Repo: Update acknowledged
        Repo-->>View: onSuccess()
        View-->>User: UI confirms state (Heart filled/unfilled)
    end
```

---

## 8.10 Workflow 10: Delete Saved Design
Demonstrates user confirmation, document deletion in Cloud Firestore, and list synchronization.

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant View as DesignDetailActivity
    participant Auth as AuthManager
    participant Repo as DesignRepository
    participant FS as Cloud Firestore

    User->>View: Taps "Delete" button
    View->>View: Displays confirmation AlertDialog ("Delete this design?")
    User->>View: Taps "Confirm Delete"
    View->>View: Displays progress dialog
    View->>Auth: getCurrentUserId()
    Auth-->>View: Returns uid
    View->>Repo: deleteDesign(uid, designId, callback)
    Repo->>FS: users/{uid}/designs/{designId}.delete()
    alt Deletion Fails
        FS-->>Repo: Exception
        Repo-->>View: onFailure(error)
        View->>View: Dismisses progress dialog
        View-->>User: Displays Toast: "Failed to delete design"
    else Deletion Succeeds
        FS-->>Repo: Deletion confirmed
        Repo-->>View: onSuccess()
        Note over View: Local image cleanup is an unresolved implementation detail (OI-13)
        View->>View: Dismisses progress dialog
        View->>View: finish()
        View-->>User: Returns to History / Favorites list (item removed)
    end
```

---

## 8.11 Workflow 11: Download Generated Image to Gallery
Shows reading the generated image from persistent internal storage and writing it into the device's public photo gallery using the Android MediaStore content resolver.

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant View as ResultActivity (or DesignDetailActivity)
    participant Store as LocalImageStore
    participant Resolver as Android ContentResolver
    participant MediaStore as Android MediaStore Service

    User->>View: Taps "Download" button
    View->>Store: downloadToGallery(context, generatedImagePath)
    Store->>Store: Verifies local file exists on disk
    Store->>Resolver: insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)
    Resolver->>MediaStore: Registers image entry in Pictures/AI_Interior_Design/
    MediaStore-->>Resolver: Returns gallery content Uri
    Store->>Resolver: openOutputStream(galleryUri)
    Store->>Store: Streams bytes from generatedImagePath to MediaStore output stream
    Store->>Store: Closes streams; catches IOExceptions
    alt Storage IO Error
        Store-->>View: returns false
        View-->>User: Displays Toast: "Failed to download image"
    else Download Success
        Store-->>View: returns true
        View-->>User: Displays Toast: "Image saved to Gallery"
    end
```

---

## 8.12 Workflow 12: Share Generated Image via Android ShareSheet
Details secure content URI creation via `FileProvider` and launching the Android system chooser to share redesigns with external apps.

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant View as ResultActivity (or DesignDetailActivity)
    participant Helper as ShareHelper
    participant FP as Android FileProvider
    participant OS as Android Intent Chooser
    participant App as External App (WhatsApp, Drive, Email)

    User->>View: Taps "Share" button
    View->>Helper: shareImage(context, generatedImagePath)
    Helper->>Helper: Instantiates java.io.File(generatedImagePath)
    Helper->>FP: getUriForFile(context, "com.example.aiinteriordesign.fileprovider", file)
    FP-->>Helper: Returns secure content:// URI
    Helper->>Helper: Creates Intent(ACTION_SEND)
    Helper->>Helper: putExtra(EXTRA_STREAM, contentUri)
    Helper->>Helper: addFlags(FLAG_GRANT_READ_URI_PERMISSION)
    Helper->>OS: startActivity(createChooser(intent, "Share Design via"))
    OS-->>User: Displays system ShareSheet with compatible applications
    User->>OS: Selects target app (e.g. WhatsApp)
    OS->>App: Delivers content:// URI with temporary read permission
    App->>FP: Reads image stream via ContentResolver
    App-->>User: Previews shared redesign photo ready for sending
```

---

# 9. API and External Interface Design

## 9.1 Firebase Authentication Client Interface
- **Protocol:** Proprietary Google Play Services RPC / HTTPS.
- **SDK Class:** `com.google.firebase.auth.FirebaseAuth`.
- **Interface Contract:**
  - `createUserWithEmailAndPassword(String email, String password)` $
ightarrow$ `Task<AuthResult>`
  - `signInWithEmailAndPassword(String email, String password)` $
ightarrow$ `Task<AuthResult>`
  - `signOut()` $
ightarrow$ Synchronous token invalidation and cache clear.
  - `getCurrentUser()` $
ightarrow$ `FirebaseUser` (provides `getUid()`, `getEmail()`, `getDisplayName()`).
- **Session Lifecycle:** Managed automatically by the Firebase SDK using secure Android Keychain/SharedPreferences caching. The session token automatically refreshes in the background upon expiration.

---

## 9.2 Cloud Firestore Database Interface
- **Protocol:** gRPC over TLS / HTTPS.
- **SDK Class:** `com.google.firebase.firestore.FirebaseFirestore`.
- **Document Path:** `users/{uid}/designs/{designId}`
- **Interface Contract:**
  - `saveDesign(Design design)`:
    `db.collection("users").document(uid).collection("designs").document(design.getId()).set(design)` $
ightarrow$ `Task<Void>`
  - `getUserDesigns(String uid)`:
    `db.collection("users").document(uid).collection("designs").orderBy("createdAt", Query.Direction.DESCENDING).get()` $
ightarrow$ `Task<QuerySnapshot>`
  - `setFavorite(String uid, String designId, boolean isFav)`:
    `db.collection("users").document(uid).collection("designs").document(designId).update("isFavorite", isFav)` $
ightarrow$ `Task<Void>`
  - `deleteDesign(String uid, String designId)`:
    `db.collection("users").document(uid).collection("designs").document(designId).delete()` $
ightarrow$ `Task<Void>`

---

## 9.3 External AI Image-to-Image Web API Interface (Generic REST Contract)
Because the exact AI provider selection is an open decision (**OI-01**, **OI-05**), the application architecture defines a generic, provider-agnostic HTTP REST interface contract that accommodates major commercial image-to-image generative diffusion APIs (e.g., Stability AI, Replicate, RunwayML, or custom proxies).

### 9.3.1 Proposed Generic Request Specification
- **HTTP Method:** `POST`
- **Base Endpoint URL:** Configured in `ApiConfig.getBaseUrl()` (TBD under OI-05).
- **Endpoint Path:** `/v1/interior/generate` (TBD under OI-05).
- **Headers:**
  - `Authorization: Bearer <AI_API_KEY>`
  - `Content-Type: multipart/form-data; boundary=----WebKitFormBoundary...`
  - `Accept: application/json` or `image/jpeg`
- **Multipart Form Payload Fields:**
  - `image`: Binary stream of the downscaled original room photo (JPEG, ~1024 px longest edge).
  - `prompt`: String containing the synthesized English instruction built by `PromptBuilder`.
  - `strength` / `image_fidelity`: Floating point value between 0.60 and 0.80 (proposed to balance structure preservation with stylistic remodeling; TBD under OI-05).
  - `output_format`: `"jpeg"`.

### 9.3.2 Proposed Generic Response Specification
- **Success (HTTP 200 OK):**
  - *Option 1 (JSON with Base64/URL):*
    ```json
    {
      "status": "success",
      "generation_id": "gen_8847192",
      "image_url": "https://api.provider.com/outputs/room_8847192.jpg",
      "created_at": 1732700000
    }
    ```
  - *Option 2 (Direct Image Binary Stream):*
    `Content-Type: image/jpeg` with binary bitmap body.
- **Error Responses:**
  - `400 Bad Request`: Invalid image dimensions or malformed prompt payload.
  - `401 Unauthorized`: Invalid, expired, or missing API key in `local.properties`.
  - `429 Too Many Requests`: Usage quota or rate limit exceeded (**OI-02**).
  - `500 / 503 Server Error`: Generative engine failure, worker timeout, or model unavailability.

---

## 9.4 HTTP Client Network Stack (Retrofit / OkHttp)
- **Selection Decision Status (OI-30):** The team has not finalized between Retrofit and OkHttp; both options use OkHttp as the underlying transport engine:
  - **Retrofit Option:** Defines Java interface `AiApiService` with `@Multipart` and `@POST` annotations. Retrofit automatically converts responses and manages background call threads via Java Callbacks.
  - **OkHttp Option:** Uses `OkHttpClient` directly with `MultipartBody.Builder`, executing calls via `client.newCall(request).enqueue(new Callback() { ... })`.
- **Connection Configuration:**
  - Connect Timeout: 15 seconds (TBD under OI-14).
  - Read Timeout: 60 seconds (generative image diffusion models typically require 10–30 seconds for inference).
  - Write Timeout: 30 seconds.

---

## 9.5 Glide Image Loading Subsystem
- **Library:** `com.github.bumptech.glide:glide:4.16.0`.
- **Usage Contexts:**
  - Loading local original preview in `NewDesignActivity`.
  - Loading dual images in `BeforeAfterView`.
  - Loading thumbnail lists in `HistoryFragment` and `FavoritesFragment` (`DesignAdapter`).
- **Configuration & Caching Policy:**
  - Automatic memory disk caching with `DiskCacheStrategy.RESOURCE`.
  - Placeholder binding: `.placeholder(R.drawable.ic_image_loading)`.
  - Fallback and Error binding: `.error(R.drawable.placeholder_missing_image)`. Gracefully handles deleted local files without throwing unhandled exceptions.

---

## 9.6 Android MediaStore and FileProvider System Integrations
- **MediaStore (Export Subsystem):** Interacts with `android.provider.MediaStore.Images.Media` via `context.getContentResolver()`. Inserts into the public `Pictures/AI_Interior_Design/` directory, making images immediately indexable by Google Photos and Gallery apps without requiring dangerous broad storage permissions on Android 10+ (API 29+).
- **FileProvider (Sharing Subsystem):** Configured in `AndroidManifest.xml` via `<provider>` tag matching authority `com.example.aiinteriordesign.fileprovider`. Reads mapping configuration from `res/xml/file_paths.xml` exposing private app directory `<files-path name="designs" path="designs/"/>`.

---

# 10. Security and Privacy Design

## 10.1 Authentication and Credential Security
- **Delegated Identity Management:** The application delegates all user credential storage, password hashing (scrypt/bcrypt), and token exchange to Firebase Authentication (`NFR-SEC-001`). The client codebase never intercepts, serializes, or stores plaintext passwords in SharedPreferences, SQLite, or log files.
- **Input Masking:** All password entry fields in `SignupActivity` and `LoginActivity` employ `android:inputType="textPassword"`, masking typed characters on screen (`NFR-SEC-006`).
- **Session State Cleansing:** When a user taps **Logout**, `AuthManager.logout()` flushes active cached tokens and credentials. The application explicitly purges in-memory session singletons and launches `LoginActivity` with `FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK`, guaranteeing that the Android OS backstack contains no authenticated activity instances (`FR-AUTH-017`).

---

## 10.2 Firestore Document Authorization and Isolation
- **Server-Side Security Rules:** Cloud Firestore security rules strictly mandate that every incoming read, write, or delete request carries a valid cryptographic authentication token where `request.auth.uid == userId` (`NFR-SEC-002`, `NFR-PRIV-001`).
- **Deny-by-Default:** Unauthenticated requests and requests attempting to traverse other user IDs in the path `users/{foreignUid}/designs/` are unconditionally rejected by the Firestore engine at the database level (`NFR-SEC-003`).

---

## 10.3 API Key Management and Repository Hygiene
To satisfy **Constraint CON-08**, **Requirement FR-AI-013**, and **Non-Functional Requirement NFR-SEC-004**:
1. **Repository Hygiene (`local.properties`):**
   - The secret AI API key is defined in the local development environment file `local.properties`:
     `ai.api.key=sk_live_sample_token_secret_12345`
   - `local.properties` is explicitly included in `.gitignore`, preventing accidental commits of secret tokens to public GitHub repositories.
   - The project's root `build.gradle` injects the key into Java code at compile time:
     `buildConfigField "String", "AI_API_KEY", ""${getApiKey()}""`
   - Java classes access the secret exclusively through `ApiConfig.getApiKey()`.
2. **Client-Side Compilation Security Reality:**
   - The SDS formally documents that compiling an API key into an Android APK, even via `BuildConfig`, does **not** protect the key from extraction by sophisticated actors through APK reverse-engineering (decompilation via JADX or strings inspection).
3. **Future Architectural Consideration (OI-33):**
   - For a production deployment, a backend proxy service (such as a Google Cloud Function or Firebase Cloud Function) that holds the API key and validates user tokens is the recommended architecture. Because this is a 5th-semester academic project, client-side inclusion via `local.properties` is accepted as the confirmed baseline, while the proxy architecture is preserved as an open architectural consideration (**OI-33**).

---

## 10.4 Local File System Sandboxing and Permissions
- **App Sandbox Storage:** Local image files managed by `LocalImageStore` are written strictly to internal application storage (`context.getFilesDir() + "/designs/"`).
- **Linux UID Isolation:** Android assigns a unique Linux User ID to the application package. Other third-party apps installed on the device cannot access or read files stored in `context.getFilesDir()`, preventing malicious scraping of user room photographs.
- **Scoped Storage Compliance:** On modern Android versions (API 29+), the app does not require `WRITE_EXTERNAL_STORAGE` to export images; it utilizes scoped MediaStore APIs.

---

## 10.5 Content Sharing Security via FileProvider
- **Zero `file://` URI Leakage:** The application strictly prohibits sharing raw `file://` filesystem paths with external apps, preventing `FileUriExposedException` crashes.
- **Granular Temporary Grants:** `ShareHelper` creates content URIs (`content://com.example.aiinteriordesign.fileprovider/designs/gen_*.jpg`) and grants temporary, read-only access flags (`Intent.FLAG_GRANT_READ_URI_PERMISSION`). The external app is granted access only to the single shared bitmap, expiring when the recipient activity finishes.

---

## 10.6 Privacy Boundaries and Unresolved Provider Policies
- **User Data Isolation:** Saved designs belong exclusively to the creating user. The application contains no public gallery, social feed, or global directory in the current scope (`NFR-PRIV-003`).
- **Transparency Notice (`NFR-PRIV-004`):** The application shall display a clear notice informing the user that their room photograph is transmitted to an external AI cloud service for generative processing.
- **Unresolved Provider Retention Policy (OI-29):** Because the final AI provider has not been selected, third-party data retention policies, image storage duration, and potential training dataset usage remain unresolved decisions. The client makes no unsupported claims regarding third-party data treatment.

---

# 11. Error Handling and Validation Design

## 11.1 Client-Side Input Validation Matrix

| Screen / Input Field | Validation Criteria | Error Condition | System Action & UI Feedback |
|---|---|---|---|
| `SignupActivity.etName` | Non-empty string | Empty or whitespace only | Sets inline error: *"Please enter your name"* |
| `SignupActivity.etEmail` | Valid email pattern | Invalid RFC 5322 format | Sets inline error: *"Please enter a valid email address"* |
| `SignupActivity.etPassword` | String length $\ge 6$ (OI-07) | Shorter than 6 characters | Sets inline error: *"Password must be at least 6 characters"* |
| `SignupActivity.etConfirmPassword`| Exact string match | `!password.equals(confirm)` | Sets inline error: *"Passwords do not match"* |
| `LoginActivity.etEmail, etPassword` | Non-empty strings | Either field empty | Sets inline error on empty field |
| `NewDesignActivity.ivPreview` | Valid bitmap on disk | No image selected | Disables "Generate" button |
| `NewDesignActivity.cgRoomType` | Exactly 1 selected | No chip checked | Disables "Generate" button |
| `NewDesignActivity.rvStyles` | Exactly 1 selected | No style card checked | Disables "Generate" button |
| Image Picker File | Supported MIME type | Not `image/jpeg` or `image/png` | Rejects file; displays Toast: *"Unsupported file format"* |

---

## 11.2 Network and AI API Exception Handling

```mermaid
flowchart TD
    API_Call[AiClient dispatches API request] --> ResponseCheck{HTTP Status Code}
    
    ResponseCheck -- 200 OK --> ParseResponse[Decode image payload / URL]
    ParseResponse --> SaveLocal[Save bitmap to internal storage via LocalImageStore]
    SaveLocal --> SuccessUI[Dismiss loading; open ResultActivity with 6 extras]
    
    ResponseCheck -- Timeout / No Internet --> NetErr[Capture IOException / SocketTimeoutException]
    NetErr --> ShowErrDialog1[Display SCR-08 Error Dialog:<br/>'Connection timed out. Check internet.']
    
    ResponseCheck -- 401 Unauthorized --> AuthErr[Capture 401 response]
    AuthErr --> ShowErrDialog2[Display SCR-08 Error Dialog:<br/>'API Key invalid or missing.']
    
    ResponseCheck -- 429 Rate Limit --> QuotaErr[Capture 429 response]
    QuotaErr --> ShowErrDialog3[Display SCR-08 Error Dialog:<br/>'AI generation limit reached. Try later.']
    
    ResponseCheck -- 500 / 503 Server Err --> SrvErr[Capture 5xx response]
    SrvErr --> ShowErrDialog4[Display SCR-08 Error Dialog:<br/>'AI service temporarily unavailable.']

    ShowErrDialog1 --> UserAction{User Action}
    ShowErrDialog2 --> UserAction
    ShowErrDialog3 --> UserAction
    ShowErrDialog4 --> UserAction

    UserAction -- Tap Try Again --> Retry[Re-dispatch identical request]
    Retry --> API_Call
    UserAction -- Tap Dismiss --> Cancel[Dismiss dialog; remain on active screen]
```

---

## 11.3 Storage and Image Processing Error Recovery
1. **Out-of-Memory (OOM) Mitigation:**
   - Ingested photographs are never loaded directly into memory at full resolution. `ImagePickerHelper` decodes dimensions first and samples the bitmap to ~1024 px longest-side before memory allocation (`NFR-PERF-001`).
2. **Missing Local Files Fallback (`FR-HIST-009`, `FR-DET-008`):**
   - If a local image file path stored in Firestore cannot be resolved on disk (due to app data clearing or cross-device login), Glide catches the exception and binds `R.drawable.placeholder_missing_image`. The activity displays a non-blocking informational message and does not crash.
3. **Gallery Download Failures (`FR-DL-005`):**
   - If external disk space is exhausted or `ContentResolver.insert()` fails, `LocalImageStore` catches `IOException`, logs the error, returns `false`, and triggers an informative Toast: *"Failed to save image to Gallery. Please check storage space."*

---

## 11.4 User Feedback and UI Degradation Architecture
- **Non-Blocking Operation:** All disk I/O, bitmap downscaling, database queries, and network calls are executed on background threads (`Dispatchers.IO` / `ExecutorService`), preventing UI thread jank or Application Not Responding (ANR) warnings (`NFR-PERF-005`).
- **Progress Feedback:** Any operation exceeding 200 ms displays an indeterminate progress bar or dedicated dialog (`SCR-07`), assuring the user that the operation is active (`NFR-PERF-003`).

---

# 12. Requirements Traceability Matrix (SDS to SRS)

The following Requirements Traceability Matrix demonstrates 100% design coverage of all 317 functional, non-functional, interface, constraint, and limitation requirements established in the approved `SRS.md` (Version 1.2).

| SRS Requirement ID | Requirement Summary | SDS Section | Designed Module / Primary Class | Design Coverage Status |
|---|---|---|---|---|
| `CON-01` | The application shall be developed in **Android Studio** using **Java** and *... | Section 2.5, 2.6, 3.2, 10.3 | `System Architecture & Constraints` | Designed |
| `CON-02` | User registration and login shall use **Firebase Authentication**. | Section 2.5, 2.6, 3.2, 10.3 | `System Architecture & Constraints` | Designed |
| `CON-03` | Design details shall be stored in **Cloud Firestore** at `users/{uid}/designs... | Section 2.5, 2.6, 3.2, 10.3 | `System Architecture & Constraints` | Designed |
| `CON-04` | The AI call shall use **Retrofit or OkHttp**. The choice between them is TBD. | Section 2.5, 2.6, 3.2, 10.3 | `System Architecture & Constraints` | Designed |
| `CON-05` | Images shall be displayed using **Glide**. | Section 2.5, 2.6, 3.2, 10.3 | `System Architecture & Constraints` | Designed |
| `CON-06` | Image generation shall use an **image-to-image AI API** that accepts an input... | Section 2.5, 2.6, 3.2, 10.3 | `System Architecture & Constraints` | Designed |
| `CON-07` | Source code shall be shared with **Git and GitHub**. Each member works on a s... | Section 2.5, 2.6, 3.2, 10.3 | `System Architecture & Constraints` | Designed |
| `CON-08` | The AI **API key** shall be kept in `local.properties` (read through `ApiConf... | Section 2.5, 2.6, 3.2, 10.3 | `System Architecture & Constraints` | Designed |
| `CON-09` | Every customization generation shall use the **original uploaded room photo**... | Section 2.5, 2.6, 3.2, 10.3 | `System Architecture & Constraints` | Designed |
| `CON-10` | The shared Intent extra names and shared class and method names listed in Sec... | Section 2.5, 2.6, 3.2, 10.3 | `System Architecture & Constraints` | Designed |
| `CON-11` | Image storage architecture shall be Option A (Local app storage via `LocalIma... | Section 2.5, 2.6, 3.2, 10.3 | `System Architecture & Constraints` | Designed |
| `CON-12` | The technology choices in MAD §6 are planned choices to be confirmed with the... | Section 2.5, 2.6, 3.2, 10.3 | `System Architecture & Constraints` | Designed |
| `FR-AI-001` | `NewDesignActivity` shall provide a Generate action that starts AI image gene... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-002` | `PromptBuilder.build` shall compose a single text prompt from the selected ro... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-003` | Every prompt shall contain the sentence "Keep the room layout, walls, windows... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-004` | The prompt shall preserve the original room layout, walls, windows and doors ... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-005` | `AiClient.generate(originalImagePath, prompt, callback)` shall submit the ori... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-006` | `AiApiService` shall be a Retrofit interface (or OkHttp-based equivalent if O... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-007` | `AiClient` shall execute the request on a background thread and shall not blo... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-008` | While a request is in progress, a Generating screen or dialog shall show a pr... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-009` | `AiClient` shall deliver the returned image or an error to the caller through... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-010` | After a successful response, the generated image shall be saved in the applic... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-011` | After the generated image is stored, the application shall open `ResultActivi... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-012` | The Generating screen or dialog shall be dismissed when the request succeeds ... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-013` | The AI API key shall be read through `ApiConfig`, which obtains it from `loca... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-014` | The AI provider is **TBD**. It shall be selected after testing two or three i... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-015` | `AiClient.generate` and `PromptBuilder.build` shall be reusable by customizat... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-016` | While a request is in progress, the user shall not be able to start a second ... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AI-017` | Provider-specific request and response details (endpoint, format, authenticat... | Section 4.5, 7.2, 9.3 | `AiClient, PromptBuilder, ApiConfig` | Designed |
| `FR-AUTH-001` | `SignupActivity` shall provide input fields for name, email, password and con... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-002` | The signup screen shall reject empty fields and show a message identifying th... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-003` | The signup and login screens shall reject an email address with an invalid fo... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-004` | The signup screen shall reject a password shorter than the minimum length and... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-005` | The signup screen shall reject a registration in which confirm password diffe... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-006` | When validation succeeds, the application shall create the account through `A... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-007` | The name entered at signup shall be retrievable for display on `ProfileFragme... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-008` | If the email already exists, the application shall not create a second accoun... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-009` | `LoginActivity` shall provide input fields for email and password. | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-010` | The login screen shall reject empty fields and show a message. | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-011` | When validation succeeds, the application shall authenticate the user through... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-012` | If the password is incorrect, the application shall show an error message and... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-013` | If the email is not registered, the application shall show an error message a... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-014` | After successful login, and after successful registration, the application sh... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-015` | The login session shall persist: after the app is closed and reopened, the us... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-016` | `AuthManager.logout` shall end the session and the application shall navigate... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-017` | After logout, pressing Back shall not return to any authenticated screen. | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-018` | `AuthManager.getCurrentUserId` shall return the identifier (uid) of the logge... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-019` | While an authentication request is in progress, the screen shall show a progr... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-AUTH-020` | If the authentication request fails because of a network problem, the applica... | Section 4.1, 5.3.2, 5.3.3, 7.2, 9.1 | `SignupActivity, LoginActivity, AuthManager` | Designed |
| `FR-CMP-001` | The application shall provide a reusable custom view named `BeforeAfterView`. | Section 4.6, 5.3.7, 7.2 | `BeforeAfterView` | Designed |
| `FR-CMP-002` | `BeforeAfterView` shall show an original image and a generated image together... | Section 4.6, 5.3.7, 7.2 | `BeforeAfterView` | Designed |
| `FR-CMP-003` | `BeforeAfterView` shall provide the method `setImages(original, generated)` t... | Section 4.6, 5.3.7, 7.2 | `BeforeAfterView` | Designed |
| `FR-CMP-004` | The slider shall be movable fully to the left and fully to the right without ... | Section 4.6, 5.3.7, 7.2 | `BeforeAfterView` | Designed |
| `FR-CMP-005` | `BeforeAfterView` shall be used on `ResultActivity` for the Compare function. | Section 4.6, 5.3.7, 7.2 | `BeforeAfterView` | Designed |
| `FR-CMP-006` | `BeforeAfterView` shall be used on `DesignDetailActivity` to show a saved des... | Section 4.6, 5.3.7, 7.2 | `BeforeAfterView` | Designed |
| `FR-CMP-007` | When the displayed version changes (generation, undo, redo), the comparison s... | Section 4.6, 5.3.7, 7.2 | `BeforeAfterView` | Designed |
| `FR-CMP-008` | The two images shall be shown at the same size and position so that the slide... | Section 4.6, 5.3.7, 7.2 | `BeforeAfterView` | Designed |
| `FR-CMP-009` | The slider shall respond to touch dragging. | Section 4.6, 5.3.7, 7.2 | `BeforeAfterView` | Designed |
| `FR-COL-001` | `NewDesignActivity` shall let the user select preferred colors. | Section 4.4, 5.3.5, 7.2 | `NewDesignActivity, PromptBuilder` | Designed |
| `FR-COL-002` | The selected colors shall be provided to `PromptBuilder` so that they are exp... | Section 4.4, 5.3.5, 7.2 | `NewDesignActivity, PromptBuilder` | Designed |
| `FR-COL-003` | The selected colors shall be passed to `ResultActivity` as `EXTRA_COLORS` and... | Section 4.4, 5.3.5, 7.2 | `NewDesignActivity, PromptBuilder` | Designed |
| `FR-COL-004` | The set of available colors, the maximum number of colors that can be selecte... | Section 4.4, 5.3.5, 7.2 | `NewDesignActivity, PromptBuilder` | Designed |
| `FR-CUS-001` | `CustomizeBottomSheet` shall be available from the Customize button on `Resul... | Section 4.7, 5.3.8, 7.2 | `CustomizeBottomSheet, CustomOptions, PromptBuilder` | Designed |
| `FR-CUS-002` | `CustomizeBottomSheet` shall offer choices across the six confirmed customiza... | Section 4.7, 5.3.8, 7.2 | `CustomizeBottomSheet, CustomOptions, PromptBuilder` | Designed |
| `FR-CUS-003` | The user shall be able to select any combination of options across the six cu... | Section 4.7, 5.3.8, 7.2 | `CustomizeBottomSheet, CustomOptions, PromptBuilder` | Designed |
| `FR-CUS-004` | The chosen options shall be held in a `CustomOptions` model object. | Section 4.7, 5.3.8, 7.2 | `CustomizeBottomSheet, CustomOptions, PromptBuilder` | Designed |
| `FR-CUS-005` | On Generate, the application shall pass the original room type, style, colors... | Section 4.7, 5.3.8, 7.2 | `CustomizeBottomSheet, CustomOptions, PromptBuilder` | Designed |
| `FR-CUS-006` | The application shall then call `AiClient.generate` with the path of the **or... | Section 4.7, 5.3.8, 7.2 | `CustomizeBottomSheet, CustomOptions, PromptBuilder` | Designed |
| `FR-CUS-007` | The application shall never use a previously generated image as the input ima... | Section 4.7, 5.3.8, 7.2 | `CustomizeBottomSheet, CustomOptions, PromptBuilder` | Designed |
| `FR-CUS-008` | The result of a customization shall be a new full redesigned image generated ... | Section 4.7, 5.3.8, 7.2 | `CustomizeBottomSheet, CustomOptions, PromptBuilder` | Designed |
| `FR-CUS-009` | A successful customization shall be stored in local storage, added to `Design... | Section 4.7, 5.3.8, 7.2 | `CustomizeBottomSheet, CustomOptions, PromptBuilder` | Designed |
| `FR-CUS-010` | Customization shall not modify or delete the original image or any earlier de... | Section 4.7, 5.3.8, 7.2 | `CustomizeBottomSheet, CustomOptions, PromptBuilder` | Designed |
| `FR-CUS-011` | A loading indicator shall be shown during customization and errors shall be h... | Section 4.7, 5.3.8, 7.2 | `CustomizeBottomSheet, CustomOptions, PromptBuilder` | Designed |
| `FR-CUS-012` | Dismissing `CustomizeBottomSheet` without pressing Generate shall leave the c... | Section 4.7, 5.3.8, 7.2 | `CustomizeBottomSheet, CustomOptions, PromptBuilder` | Designed |
| `FR-CUS-013` | The prompt used for the new version shall be the prompt associated with that ... | Section 4.7, 5.3.8, 7.2 | `CustomizeBottomSheet, CustomOptions, PromptBuilder` | Designed |
| `FR-CUS-014` | The specific option values within each category, and whether previously selec... | Section 4.7, 5.3.8, 7.2 | `CustomizeBottomSheet, CustomOptions, PromptBuilder` | Designed |
| `FR-DET-001` | `DesignDetailActivity` shall display the saved design's original image and ge... | Section 4.10, 5.3.10, 7.2 | `DesignDetailActivity, DesignRepository` | Designed |
| `FR-DET-002` | `DesignDetailActivity` shall display the design metadata: room type, style, c... | Section 4.10, 5.3.10, 7.2 | `DesignDetailActivity, DesignRepository` | Designed |
| `FR-DET-003` | `DesignDetailActivity` shall provide a favorite control (FR-FAV-001, FR-FAV-0... | Section 4.10, 5.3.10, 7.2 | `DesignDetailActivity, DesignRepository` | Designed |
| `FR-DET-004` | `DesignDetailActivity` shall provide a Delete button that calls `DesignReposi... | Section 4.10, 5.3.10, 7.2 | `DesignDetailActivity, DesignRepository` | Designed |
| `FR-DET-005` | After a successful delete, the design shall disappear from History and Favori... | Section 4.10, 5.3.10, 7.2 | `DesignDetailActivity, DesignRepository` | Designed |
| `FR-DET-006` | `DesignDetailActivity` shall provide a Download button (Section 3.20) and a S... | Section 4.10, 5.3.10, 7.2 | `DesignDetailActivity, DesignRepository` | Designed |
| `FR-DET-007` | If deleting fails, the application shall show a message, shall not crash and ... | Section 4.10, 5.3.10, 7.2 | `DesignDetailActivity, DesignRepository` | Designed |
| `FR-DET-008` | If the image files cannot be loaded from local storage (e.g. after app data i... | Section 4.10, 5.3.10, 7.2 | `DesignDetailActivity, DesignRepository` | Designed |
| `FR-DET-009` | Whether a delete confirmation is requested, and whether local image files are... | Section 4.10, 5.3.10, 7.2 | `DesignDetailActivity, DesignRepository` | Designed |
| `FR-DET-010` | The way the selected design is passed to `DesignDetailActivity` (for example ... | Section 4.10, 5.3.10, 7.2 | `DesignDetailActivity, DesignRepository` | Designed |
| `FR-DL-001` | `ResultActivity` and `DesignDetailActivity` shall provide a Download button. | Section 4.11, 7.2, 9.6 | `LocalImageStore, MediaStore` | Designed |
| `FR-DL-002` | Pressing Download shall copy the generated image into the phone Gallery using... | Section 4.11, 7.2, 9.6 | `LocalImageStore, MediaStore` | Designed |
| `FR-DL-003` | On `ResultActivity`, the downloaded image shall be the currently displayed ve... | Section 4.11, 7.2, 9.6 | `LocalImageStore, MediaStore` | Designed |
| `FR-DL-004` | The downloaded image shall be visible in the phone Gallery. | Section 4.11, 7.2, 9.6 | `LocalImageStore, MediaStore` | Designed |
| `FR-DL-005` | The application shall confirm a successful download and show a message if it ... | Section 4.11, 7.2, 9.6 | `LocalImageStore, MediaStore` | Designed |
| `FR-DL-006` | Download shall not alter the copy kept in app storage. | Section 4.11, 7.2, 9.6 | `LocalImageStore, MediaStore` | Designed |
| `FR-DL-007` | Download shall be available whether or not the design has been saved. | Section 4.11, 7.2, 9.6 | `LocalImageStore, MediaStore` | Designed |
| `FR-DL-008` | The file name, Gallery folder, image format and any storage permission needed... | Section 4.11, 7.2, 9.6 | `LocalImageStore, MediaStore` | Designed |
| `FR-ERR-001` | If there is no internet connection, the application shall show a message stat... | Section 4.5, 5.3.6, 11.2 | `AiClient, ErrorDialog, ResultActivity` | Designed |
| `FR-ERR-002` | If the request times out, the application shall show a message stating that t... | Section 4.5, 5.3.6, 11.2 | `AiClient, ErrorDialog, ResultActivity` | Designed |
| `FR-ERR-003` | If the AI API usage limit has been reached, the application shall show a mess... | Section 4.5, 5.3.6, 11.2 | `AiClient, ErrorDialog, ResultActivity` | Designed |
| `FR-ERR-004` | If the AI API returns any other error, the application shall show a generic e... | Section 4.5, 5.3.6, 11.2 | `AiClient, ErrorDialog, ResultActivity` | Designed |
| `FR-ERR-005` | If a response is received but contains no usable image (failed image generati... | Section 4.5, 5.3.6, 11.2 | `AiClient, ErrorDialog, ResultActivity` | Designed |
| `FR-ERR-006` | Each error message shall be accompanied by a **Try Again** button that re-sen... | Section 4.5, 5.3.6, 11.2 | `AiClient, ErrorDialog, ResultActivity` | Designed |
| `FR-ERR-007` | Error messages shall be simple, shall describe the category of failure in pla... | Section 4.5, 5.3.6, 11.2 | `AiClient, ErrorDialog, ResultActivity` | Designed |
| `FR-ERR-008` | No error condition in this section shall cause the application to crash. | Section 4.5, 5.3.6, 11.2 | `AiClient, ErrorDialog, ResultActivity` | Designed |
| `FR-ERR-009` | After an error, the user's photo, room type, style and colors shall be retained. | Section 4.5, 5.3.6, 11.2 | `AiClient, ErrorDialog, ResultActivity` | Designed |
| `FR-ERR-010` | The same error handling shall apply to customization and regenerate on `Resul... | Section 4.5, 5.3.6, 11.2 | `AiClient, ErrorDialog, ResultActivity` | Designed |
| `FR-ERR-011` | A failed request shall not add a version to `DesignVersionManager` and shall ... | Section 4.5, 5.3.6, 11.2 | `AiClient, ErrorDialog, ResultActivity` | Designed |
| `FR-ERR-012` | The number of automatic retries, if any, is TBD; the minimum required behavio... | Section 4.5, 5.3.6, 11.2 | `AiClient, ErrorDialog, ResultActivity` | Designed |
| `FR-FAV-001` | `DesignDetailActivity` shall provide a control to mark a design as favorite, ... | Section 4.10, 5.3.9, 6.1, 7.2 | `FavoritesFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-FAV-002` | `DesignDetailActivity` shall allow the user to remove a design from favorites... | Section 4.10, 5.3.9, 6.1, 7.2 | `FavoritesFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-FAV-003` | `FavoritesFragment` shall display only the logged-in user's designs whose `is... | Section 4.10, 5.3.9, 6.1, 7.2 | `FavoritesFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-FAV-004` | The favorite control shall show the design's current favorite state. | Section 4.10, 5.3.9, 6.1, 7.2 | `FavoritesFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-FAV-005` | When the user has no favorites, `FavoritesFragment` shall show an empty-state... | Section 4.10, 5.3.9, 6.1, 7.2 | `FavoritesFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-FAV-006` | A design marked or unmarked as favorite shall appear in or disappear from `Fa... | Section 4.10, 5.3.9, 6.1, 7.2 | `FavoritesFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-FAV-007` | If updating the favorite state fails, the application shall show a message, s... | Section 4.10, 5.3.9, 6.1, 7.2 | `FavoritesFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-FAV-008` | Selecting a design in `FavoritesFragment` shall open `DesignDetailActivity`. | Section 4.10, 5.3.9, 6.1, 7.2 | `FavoritesFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-HIST-001` | `HistoryFragment` shall display all designs saved by the logged-in user as a ... | Section 4.10, 5.3.9, 6.1, 7.2 | `HistoryFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-HIST-002` | Designs shall be retrieved through `DesignRepository.getUserDesigns` for the ... | Section 4.10, 5.3.9, 6.1, 7.2 | `HistoryFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-HIST-003` | Designs shall be shown newest first, ordered by `createdAt`. | Section 4.10, 5.3.9, 6.1, 7.2 | `HistoryFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-HIST-004` | `DesignAdapter` (a RecyclerView adapter) shall present each design using Glid... | Section 4.10, 5.3.9, 6.1, 7.2 | `HistoryFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-HIST-005` | Selecting a design shall open `DesignDetailActivity` for that design. | Section 4.10, 5.3.9, 6.1, 7.2 | `HistoryFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-HIST-006` | When the user has no saved designs, `HistoryFragment` shall show an empty-sta... | Section 4.10, 5.3.9, 6.1, 7.2 | `HistoryFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-HIST-007` | If loading designs fails, `HistoryFragment` shall show a message and shall no... | Section 4.10, 5.3.9, 6.1, 7.2 | `HistoryFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-HIST-008` | After a design is saved, deleted or its favorite state changes, `HistoryFragm... | Section 4.10, 5.3.9, 6.1, 7.2 | `HistoryFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-HIST-009` | If a design's image file cannot be found in local storage (e.g. after applica... | Section 4.10, 5.3.9, 6.1, 7.2 | `HistoryFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-HIST-010` | The information shown on each history item beyond its image is TBD. | Section 4.10, 5.3.9, 6.1, 7.2 | `HistoryFragment, DesignAdapter, DesignRepository` | Designed |
| `FR-NAV-001` | `HomeActivity` shall provide a bottom navigation bar with exactly four tabs: ... | Section 4.2, 5.1, 5.3.4, 7.2 | `HomeActivity, BottomNavigationView` | Designed |
| `FR-NAV-002` | Selecting the New Design tab shall open `NewDesignActivity`. | Section 4.2, 5.1, 5.3.4, 7.2 | `HomeActivity, BottomNavigationView` | Designed |
| `FR-NAV-003` | Selecting the History tab shall display `HistoryFragment`. | Section 4.2, 5.1, 5.3.4, 7.2 | `HomeActivity, BottomNavigationView` | Designed |
| `FR-NAV-004` | Selecting the Favorites tab shall display `FavoritesFragment`. | Section 4.2, 5.1, 5.3.4, 7.2 | `HomeActivity, BottomNavigationView` | Designed |
| `FR-NAV-005` | Selecting the Profile tab shall display `ProfileFragment`. | Section 4.2, 5.1, 5.3.4, 7.2 | `HomeActivity, BottomNavigationView` | Designed |
| `FR-NAV-006` | Each tab shall be reachable from `HomeActivity` with a single tap. | Section 4.2, 5.1, 5.3.4, 7.2 | `HomeActivity, BottomNavigationView` | Designed |
| `FR-NAV-007` | Returning from `NewDesignActivity` (Back) shall return the user to `HomeActiv... | Section 4.2, 5.1, 5.3.4, 7.2 | `HomeActivity, BottomNavigationView` | Designed |
| `FR-NAV-008` | `HomeActivity` shall visually indicate the selected tab. | Section 4.2, 5.1, 5.3.4, 7.2 | `HomeActivity, BottomNavigationView` | Designed |
| `FR-NAV-009` | Tab switching shall not require the user to authenticate again. | Section 4.2, 5.1, 5.3.4, 7.2 | `HomeActivity, BottomNavigationView` | Designed |
| `FR-PROF-001` | `ProfileFragment` shall display the logged-in user's name. | Section 4.2, 5.3.4, 7.2 | `ProfileFragment, AuthManager` | Designed |
| `FR-PROF-002` | `ProfileFragment` shall display the logged-in user's email address. | Section 4.2, 5.3.4, 7.2 | `ProfileFragment, AuthManager` | Designed |
| `FR-PROF-003` | `ProfileFragment` shall provide a Logout button. | Section 4.2, 5.3.4, 7.2 | `ProfileFragment, AuthManager` | Designed |
| `FR-PROF-004` | Pressing Logout shall call `AuthManager.logout` and navigate to `LoginActivit... | Section 4.2, 5.3.4, 7.2 | `ProfileFragment, AuthManager` | Designed |
| `FR-PROF-005` | If the name or email cannot be retrieved, `ProfileFragment` shall remain usab... | Section 4.2, 5.3.4, 7.2 | `ProfileFragment, AuthManager` | Designed |
| `FR-REG-001` | Pressing Regenerate shall call `AiClient.generate` with the original photo pa... | Section 4.5, 4.7, 7.2 | `ResultActivity, AiClient, PromptBuilder` | Designed |
| `FR-REG-002` | The input image of a regenerate request shall be the original photo and never... | Section 4.5, 4.7, 7.2 | `ResultActivity, AiClient, PromptBuilder` | Designed |
| `FR-REG-003` | A successful regenerate shall store the new image locally, add it through `ad... | Section 4.5, 4.7, 7.2 | `ResultActivity, AiClient, PromptBuilder` | Designed |
| `FR-REG-004` | A loading indicator shall be shown during regeneration and errors shall be ha... | Section 4.5, 4.7, 7.2 | `ResultActivity, AiClient, PromptBuilder` | Designed |
| `FR-REG-005` | The application shall not guarantee that a regenerated image differs from the... | Section 4.5, 4.7, 7.2 | `ResultActivity, AiClient, PromptBuilder` | Designed |
| `FR-REG-006` | Regenerate shall not alter the original photo, the selections or earlier vers... | Section 4.5, 4.7, 7.2 | `ResultActivity, AiClient, PromptBuilder` | Designed |
| `FR-RES-001` | `ResultActivity` shall receive the six Intent extras defined in Section 6.5 u... | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-RES-002` | `ResultActivity` shall display the generated image using Glide. | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-RES-003` | `ResultActivity` shall provide the buttons Compare, Customize, Regenerate, Un... | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-RES-004` | Pressing Compare shall show the original and generated images together in `Be... | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-RES-005` | `ResultActivity` shall be able to display the original photo (from `EXTRA_ORI... | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-RES-006` | Pressing Customize shall open `CustomizeBottomSheet` (Section 3.13). | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-RES-007` | Pressing Regenerate shall start the regenerate operation (Section 3.14). | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-RES-008` | Pressing Undo or Redo shall change the displayed version as specified in Sect... | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-RES-009` | Pressing Save shall save the displayed version as a `Design` through the save... | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-RES-010` | Pressing Download shall save the displayed generated image to the device Gall... | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-RES-011` | Pressing Share shall share the displayed generated image through other applic... | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-RES-012` | On first display, `ResultActivity` shall register the image from `EXTRA_GENER... | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-RES-013` | During customization or regeneration, `ResultActivity` shall show a loading i... | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-RES-014` | Rotating the device shall not lose the result: the displayed version, the ver... | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-RES-015` | A design that the user has not saved shall not appear in History or Favorites. | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-RES-016` | Whether the application asks the user to confirm leaving `ResultActivity` wit... | Section 4.6, 5.3.7, 7.2 | `ResultActivity, BeforeAfterView` | Designed |
| `FR-ROOM-001` | `NewDesignActivity` shall offer exactly four room types: **Bedroom**, **Livin... | Section 4.4, 5.3.5, 7.2 | `NewDesignActivity, PromptBuilder` | Designed |
| `FR-ROOM-002` | The user shall be able to select exactly one room type at a time. | Section 4.4, 5.3.5, 7.2 | `NewDesignActivity, PromptBuilder` | Designed |
| `FR-ROOM-003` | The selected room type shall be used by `PromptBuilder` and passed to `Result... | Section 4.4, 5.3.5, 7.2 | `NewDesignActivity, PromptBuilder` | Designed |
| `FR-ROOM-004` | Each of the four room types shall be usable in a complete generation without ... | Section 4.4, 5.3.5, 7.2 | `NewDesignActivity, PromptBuilder` | Designed |
| `FR-SAVE-001` | Pressing Save shall call `DesignRepository.saveDesign` with a `Design` repres... | Section 4.9, 6.1, 6.2, 7.2 | `ResultActivity, DesignRepository, Design, LocalImageStore` | Designed |
| `FR-SAVE-002` | The saved `Design` shall contain `id`, `userId`, `originalImagePath`, `genera... | Section 4.9, 6.1, 6.2, 7.2 | `ResultActivity, DesignRepository, Design, LocalImageStore` | Designed |
| `FR-SAVE-003` | `userId` shall be the value returned by `AuthManager.getCurrentUserId`. | Section 4.9, 6.1, 6.2, 7.2 | `ResultActivity, DesignRepository, Design, LocalImageStore` | Designed |
| `FR-SAVE-004` | The design shall be written to the Firestore path `users/{uid}/designs/{desig... | Section 4.9, 6.1, 6.2, 7.2 | `ResultActivity, DesignRepository, Design, LocalImageStore` | Designed |
| `FR-SAVE-005` | `generatedImagePath` shall be the local path of the displayed generated image... | Section 4.9, 6.1, 6.2, 7.2 | `ResultActivity, DesignRepository, Design, LocalImageStore` | Designed |
| `FR-SAVE-006` | Image files shall remain in app storage (via `LocalImageStore`) and only thei... | Section 4.9, 6.1, 6.2, 7.2 | `ResultActivity, DesignRepository, Design, LocalImageStore` | Designed |
| `FR-SAVE-007` | A newly saved design shall have `isFavorite` set to false. | Section 4.9, 6.1, 6.2, 7.2 | `ResultActivity, DesignRepository, Design, LocalImageStore` | Designed |
| `FR-SAVE-008` | `createdAt` shall record the creation time of the design so that History can ... | Section 4.9, 6.1, 6.2, 7.2 | `ResultActivity, DesignRepository, Design, LocalImageStore` | Designed |
| `FR-SAVE-009` | On success the application shall confirm that the design was saved; on failur... | Section 4.9, 6.1, 6.2, 7.2 | `ResultActivity, DesignRepository, Design, LocalImageStore` | Designed |
| `FR-SAVE-010` | A design saved by a user shall remain available after the application is clos... | Section 4.9, 6.1, 6.2, 7.2 | `ResultActivity, DesignRepository, Design, LocalImageStore` | Designed |
| `FR-SAVE-011` | Pressing Save repeatedly shall not create unintended duplicate records. Wheth... | Section 4.9, 6.1, 6.2, 7.2 | `ResultActivity, DesignRepository, Design, LocalImageStore` | Designed |
| `FR-SH-001` | `ResultActivity` and `DesignDetailActivity` shall provide a Share button. | Section 4.11, 7.2, 9.6, 10.5 | `ShareHelper, FileProvider` | Designed |
| `FR-SH-002` | Pressing Share shall call `ShareHelper`, which shall share the image through ... | Section 4.11, 7.2, 9.6, 10.5 | `ShareHelper, FileProvider` | Designed |
| `FR-SH-003` | The shared image on `ResultActivity` shall be the currently displayed version... | Section 4.11, 7.2, 9.6, 10.5 | `ShareHelper, FileProvider` | Designed |
| `FR-SH-004` | The system shall present the compatible applications installed on the device ... | Section 4.11, 7.2, 9.6, 10.5 | `ShareHelper, FileProvider` | Designed |
| `FR-SH-005` | The target application shall be given read access to the image for the sharin... | Section 4.11, 7.2, 9.6, 10.5 | `ShareHelper, FileProvider` | Designed |
| `FR-SH-006` | If the image is missing or no compatible application is available, the applic... | Section 4.11, 7.2, 9.6, 10.5 | `ShareHelper, FileProvider` | Designed |
| `FR-SH-007` | Share shall be available whether or not the design has been saved. | Section 4.11, 7.2, 9.6, 10.5 | `ShareHelper, FileProvider` | Designed |
| `FR-SH-008` | The FileProvider shall be configured in the application so that only applicat... | Section 4.11, 7.2, 9.6, 10.5 | `ShareHelper, FileProvider` | Designed |
| `FR-SPL-001` | The application shall open `SplashActivity` as the first screen on launch. | Section 4.1, 5.3.1, 7.2 | `SplashActivity, AuthManager` | Designed |
| `FR-SPL-002` | `SplashActivity` shall display the application logo. | Section 4.1, 5.3.1, 7.2 | `SplashActivity, AuthManager` | Designed |
| `FR-SPL-003` | `SplashActivity` shall check whether a user is already logged in, using the a... | Section 4.1, 5.3.1, 7.2 | `SplashActivity, AuthManager` | Designed |
| `FR-SPL-004` | If a user is logged in, the application shall navigate to `HomeActivity`. | Section 4.1, 5.3.1, 7.2 | `SplashActivity, AuthManager` | Designed |
| `FR-SPL-005` | If no user is logged in, the application shall navigate to `LoginActivity`. | Section 4.1, 5.3.1, 7.2 | `SplashActivity, AuthManager` | Designed |
| `FR-SPL-006` | `SplashActivity` shall be removed from the back stack after navigation so tha... | Section 4.1, 5.3.1, 7.2 | `SplashActivity, AuthManager` | Designed |
| `FR-SPL-007` | If the authentication state cannot be determined, the application shall navig... | Section 4.1, 5.3.1, 7.2 | `SplashActivity, AuthManager` | Designed |
| `FR-STY-001` | `NewDesignActivity` shall offer exactly four design styles: **Modern**, **Min... | Section 4.4, 5.3.5, 7.2 | `NewDesignActivity, PromptBuilder` | Designed |
| `FR-STY-002` | The user shall be able to select exactly one style at a time. | Section 4.4, 5.3.5, 7.2 | `NewDesignActivity, PromptBuilder` | Designed |
| `FR-STY-003` | The selected style shall be used by `PromptBuilder` and passed to `ResultActi... | Section 4.4, 5.3.5, 7.2 | `NewDesignActivity, PromptBuilder` | Designed |
| `FR-STY-004` | Each of the four styles shall be usable in a complete generation without error. | Section 4.4, 5.3.5, 7.2 | `NewDesignActivity, PromptBuilder` | Designed |
| `FR-UPL-001` | `NewDesignActivity` shall provide a Gallery button and a Camera button. | Section 4.3, 5.3.5, 7.2 | `NewDesignActivity, ImagePickerHelper` | Designed |
| `FR-UPL-002` | `ImagePickerHelper` shall let the user select an existing image from the devi... | Section 4.3, 5.3.5, 7.2 | `NewDesignActivity, ImagePickerHelper` | Designed |
| `FR-UPL-003` | `ImagePickerHelper` shall let the user capture a new photo with the device Ca... | Section 4.3, 5.3.5, 7.2 | `NewDesignActivity, ImagePickerHelper` | Designed |
| `FR-UPL-004` | `ImagePickerHelper` shall request any Android permission required for the cho... | Section 4.3, 5.3.5, 7.2 | `NewDesignActivity, ImagePickerHelper` | Designed |
| `FR-UPL-005` | If a required permission is denied, the application shall show a message, sha... | Section 4.3, 5.3.5, 7.2 | `NewDesignActivity, ImagePickerHelper` | Designed |
| `FR-UPL-006` | After a photo is selected or captured, `NewDesignActivity` shall display a pr... | Section 4.3, 5.3.5, 7.2 | `NewDesignActivity, ImagePickerHelper` | Designed |
| `FR-UPL-007` | `ImagePickerHelper` shall resize the photo so that its longest side is approx... | Section 4.3, 5.3.5, 7.2 | `NewDesignActivity, ImagePickerHelper` | Designed |
| `FR-UPL-008` | `ImagePickerHelper` shall only shrink photos; a photo whose longest side is a... | Section 4.3, 5.3.5, 7.2 | `NewDesignActivity, ImagePickerHelper` | Designed |
| `FR-UPL-009` | A very large photo shall still be accepted, resized and made available for ge... | Section 4.3, 5.3.5, 7.2 | `NewDesignActivity, ImagePickerHelper` | Designed |
| `FR-UPL-010` | If the image cannot be accessed or decoded (for example, the selection is can... | Section 4.3, 5.3.5, 7.2 | `NewDesignActivity, ImagePickerHelper` | Designed |
| `FR-UPL-011` | The user shall be able to replace the selected photo with another before star... | Section 4.3, 5.3.5, 7.2 | `NewDesignActivity, ImagePickerHelper` | Designed |
| `FR-UPL-012` | The Generate action shall be unavailable until a photo, a room type and a des... | Section 4.3, 5.3.5, 7.2 | `NewDesignActivity, ImagePickerHelper` | Designed |
| `FR-UPL-013` | The resized photo shall be stored in the application's local storage so that ... | Section 4.3, 5.3.5, 7.2 | `NewDesignActivity, ImagePickerHelper` | Designed |
| `FR-UR-001` | `DesignVersionManager` shall maintain an ordered list (`ArrayList`) of genera... | Section 4.8, 7.2 | `DesignVersionManager, ResultActivity` | Designed |
| `FR-UR-002` | `addVersion()` shall append a new generated version to the list and make it t... | Section 4.8, 7.2 | `DesignVersionManager, ResultActivity` | Designed |
| `FR-UR-003` | `undo()` shall move the current index to the previous version when `canUndo()... | Section 4.8, 7.2 | `DesignVersionManager, ResultActivity` | Designed |
| `FR-UR-004` | `redo()` shall move the current index to the next version when `canRedo()` is... | Section 4.8, 7.2 | `DesignVersionManager, ResultActivity` | Designed |
| `FR-UR-005` | `canUndo()` shall return false when the current version is the first version;... | Section 4.8, 7.2 | `DesignVersionManager, ResultActivity` | Designed |
| `FR-UR-006` | `canRedo()` shall return false when the current version is the last version; ... | Section 4.8, 7.2 | `DesignVersionManager, ResultActivity` | Designed |
| `FR-UR-007` | `getCurrent()` shall return the version at the current index. | Section 4.8, 7.2 | `DesignVersionManager, ResultActivity` | Designed |
| `FR-UR-008` | The Undo button shall be disabled when `canUndo()` is false and the Redo butt... | Section 4.8, 7.2 | `DesignVersionManager, ResultActivity` | Designed |
| `FR-UR-009` | After Undo, Redo or `addVersion()`, `ResultActivity` shall display the versio... | Section 4.8, 7.2 | `DesignVersionManager, ResultActivity` | Designed |
| `FR-UR-010` | Undo and Redo shall be usable repeatedly, including at the first and last ver... | Section 4.8, 7.2 | `DesignVersionManager, ResultActivity` | Designed |
| `FR-UR-011` | Undo and Redo shall not send any request to the AI service. | Section 4.8, 7.2 | `DesignVersionManager, ResultActivity` | Designed |
| `FR-UR-012` | The version list is limited to the current session and is not persisted in Fi... | Section 4.8, 7.2 | `DesignVersionManager, ResultActivity` | Designed |
| `FR-UR-013` | Each version shall be associable with its generated image path and the prompt... | Section 4.8, 7.2 | `DesignVersionManager, ResultActivity` | Designed |
| `FR-UR-014` | The behavior of `addVersion()` when the current index is not the last version... | Section 4.8, 7.2 | `DesignVersionManager, ResultActivity` | Designed |
| `IR-COM-001` | The application shall use internet communication for Firebase Authentication,... | Section 9.3, 9.4 | `Retrofit / OkHttp, TLS 1.3 / HTTPS` | Designed |
| `IR-COM-002` | Communication with the selected AI service and with Firebase shall use HTTPS ... | Section 9.3, 9.4 | `Retrofit / OkHttp, TLS 1.3 / HTTPS` | Designed |
| `IR-COM-003` | Each AI request shall carry the original room image and the prompt; each AI r... | Section 9.3, 9.4 | `Retrofit / OkHttp, TLS 1.3 / HTTPS` | Designed |
| `IR-COM-004` | AI requests shall be made asynchronously (see FR-AI-007). | Section 9.3, 9.4 | `Retrofit / OkHttp, TLS 1.3 / HTTPS` | Designed |
| `IR-COM-005` | Network, timeout, usage-limit and API errors shall be handled as specified in... | Section 9.3, 9.4 | `Retrofit / OkHttp, TLS 1.3 / HTTPS` | Designed |
| `IR-COM-006` | A request timeout shall be configured on the HTTP client. Its duration is TBD... | Section 9.3, 9.4 | `Retrofit / OkHttp, TLS 1.3 / HTTPS` | Designed |
| `IR-HW-001` | **Camera:** the application shall use the device Camera to capture a room pho... | Section 2.5, 4.3, 9.6 | `Android Camera / Display Drivers` | Designed |
| `IR-HW-002` | **Device storage:** the application shall store the original photo and genera... | Section 2.5, 4.3, 9.6 | `Android Camera / Display Drivers` | Designed |
| `IR-HW-003` | **Display:** the application shall display photographs, generated images and ... | Section 2.5, 4.3, 9.6 | `Android Camera / Display Drivers` | Designed |
| `IR-HW-004` | **Touchscreen:** all interaction (taps, scrolling lists, dragging the compari... | Section 2.5, 4.3, 9.6 | `Android Camera / Display Drivers` | Designed |
| `IR-HW-005` | On a device without a usable Camera, the Gallery method shall remain available. | Section 2.5, 4.3, 9.6 | `Android Camera / Display Drivers` | Designed |
| `IR-SW-001` | Firebase Authentication | Section 2.6, 9.1-9.6 | `Android SDK, Firebase SDK, MediaStore, FileProvider` | Designed |
| `IR-SW-002` | Cloud Firestore | Section 2.6, 9.1-9.6 | `Android SDK, Firebase SDK, MediaStore, FileProvider` | Designed |
| `IR-SW-003` | AI image-generation API | Section 2.6, 9.1-9.6 | `Android SDK, Firebase SDK, MediaStore, FileProvider` | Designed |
| `IR-SW-004` | Android MediaStore | Section 2.6, 9.1-9.6 | `Android SDK, Firebase SDK, MediaStore, FileProvider` | Designed |
| `IR-SW-005` | Android FileProvider | Section 2.6, 9.1-9.6 | `Android SDK, Firebase SDK, MediaStore, FileProvider` | Designed |
| `IR-SW-006` | Android Gallery and Camera | Section 2.6, 9.1-9.6 | `Android SDK, Firebase SDK, MediaStore, FileProvider` | Designed |
| `IR-SW-007` | Glide | Section 2.6, 9.1-9.6 | `Android SDK, Firebase SDK, MediaStore, FileProvider` | Designed |
| `IR-SW-008` | Retrofit or OkHttp | Section 2.6, 9.1-9.6 | `Android SDK, Firebase SDK, MediaStore, FileProvider` | Designed |
| `IR-SW-009` | Firebase Storage (conditional) | Section 2.6, 9.1-9.6 | `Android SDK, Firebase SDK, MediaStore, FileProvider` | Designed |
| `IR-UI-001` | All screens shall use the shared application theme (colors, spacing, button s... | Section 5.1, 5.2, 5.3 | `Android UI Layer, XML Themes` | Designed |
| `IR-UI-002` | A reusable loading spinner style shall be defined and used wherever a loading... | Section 5.1, 5.2, 5.3 | `Android UI Layer, XML Themes` | Designed |
| `IR-UI-003` | The screens listed in Section 4.1.2 shall be provided. | Section 5.1, 5.2, 5.3 | `Android UI Layer, XML Themes` | Designed |
| `IR-UI-004` | Screens that can be empty (History, Favorites) shall show an empty-state mess... | Section 5.1, 5.2, 5.3 | `Android UI Layer, XML Themes` | Designed |
| `IR-UI-005` | Operations that wait for the network (login, registration, generation, custom... | Section 5.1, 5.2, 5.3 | `Android UI Layer, XML Themes` | Designed |
| `IR-UI-006` | Buttons that cannot currently be used (Undo, Redo, Generate before selections... | Section 5.1, 5.2, 5.3 | `Android UI Layer, XML Themes` | Designed |
| `LIM-01` | Results depend on the quality of the room photo and on the AI service used. | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `LIM-02` | Furniture placement and room size in the generated image may not be exact. | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `LIM-03` | Generation time depends on internet speed and on the AI service. | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `LIM-04` | Some AI services have usage limits or need payment. | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `LIM-05` | Customization creates a new full image from the selected options; it does not... | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `LIM-06` | An internet connection is required to generate designs. | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `LIM-07` | The AI provider is not yet selected; its capabilities and limits determine wh... | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `LIM-08` | Every customization and regeneration uses the original photo; a customization... | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `LIM-09` | Undo and redo are limited to the versions generated in the current session. | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `LIM-10` | A saved `Design` stores one `generatedImagePath`; one design therefore refere... | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `LIM-11` | If app storage is used (Option A), image files remain in persistent internal ... | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `LIM-12` | The input photo is resized to about 1024 pixels on its longest side before up... | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `LIM-13` | The API key must stay in `local.properties` and out of the repository (reposi... | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `LIM-14` | The application is Android-only, built with Java and XML; there is no web app... | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `LIM-15` | Local image files stored via `LocalImageStore` reside in persistent internal ... | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `LIM-16` | The confirmed baseline `Design` model stores a single `generatedImagePath` an... | Section 2.7, 4.7, 6.4, 13.0 | `System Limitations & TBD Decisions` | Designed |
| `NFR-COMP-001` | The application shall run on Android devices. The minimum supported Android S... | Section 2.5, 4.3, 7.4 | `Android SDK, Scoped Storage, Orientations` | Designed |
| `NFR-COMP-002` | The application shall be implemented in Java with XML layouts. | Section 2.5, 4.3, 7.4 | `Android SDK, Scoped Storage, Orientations` | Designed |
| `NFR-COMP-003` | The complete application shall be tested end to end on a real phone. | Section 2.5, 4.3, 7.4 | `Android SDK, Scoped Storage, Orientations` | Designed |
| `NFR-COMP-004` | The permission and storage handling for Camera, Gallery, download and share s... | Section 2.5, 4.3, 7.4 | `Android SDK, Scoped Storage, Orientations` | Designed |
| `NFR-COMP-005` | Layouts shall remain usable in portrait and when the device is rotated (see N... | Section 2.5, 4.3, 7.4 | `Android SDK, Scoped Storage, Orientations` | Designed |
| `NFR-DATA-001` | The original photo shall not be overwritten, replaced or degraded by generati... | Section 4.7, 6.1, 6.2, 7.2 | `Design Model, PromptBuilder, Original Photo Invariant` | Designed |
| `NFR-DATA-002` | Every generation, customization and regeneration request shall use the origin... | Section 4.7, 6.1, 6.2, 7.2 | `Design Model, PromptBuilder, Original Photo Invariant` | Designed |
| `NFR-DATA-003` | Design versions shall be kept in the order in which they were generated, and ... | Section 4.7, 6.1, 6.2, 7.2 | `Design Model, PromptBuilder, Original Photo Invariant` | Designed |
| `NFR-DATA-004` | A saved `Design` shall contain all ten attributes defined in Section 6.2. | Section 4.7, 6.1, 6.2, 7.2 | `Design Model, PromptBuilder, Original Photo Invariant` | Designed |
| `NFR-DATA-005` | A saved design shall be stored only under the identifier of the user who save... | Section 4.7, 6.1, 6.2, 7.2 | `Design Model, PromptBuilder, Original Photo Invariant` | Designed |
| `NFR-DATA-006` | The favorite state shown in the application shall match the stored `isFavorit... | Section 4.7, 6.1, 6.2, 7.2 | `Design Model, PromptBuilder, Original Photo Invariant` | Designed |
| `NFR-DATA-007` | A generated image shall be completely stored before it is added as a version ... | Section 4.7, 6.1, 6.2, 7.2 | `Design Model, PromptBuilder, Original Photo Invariant` | Designed |
| `NFR-DATA-008` | After a successful delete, the design shall no longer be returned by `getUser... | Section 4.7, 6.1, 6.2, 7.2 | `Design Model, PromptBuilder, Original Photo Invariant` | Designed |
| `NFR-MNT-001` | The code shall be organised into package folders so that each project part ha... | Section 3.5, 7.1, 7.2 | `Package Organization, Shared Classes, Constants` | Designed |
| `NFR-MNT-002` | The six shared Intent extra names shall be defined once in `Constants` and us... | Section 3.5, 7.1, 7.2 | `Package Organization, Shared Classes, Constants` | Designed |
| `NFR-MNT-003` | `BeforeAfterView`, `PromptBuilder` and `AiClient` shall be implemented once a... | Section 3.5, 7.1, 7.2 | `Package Organization, Shared Classes, Constants` | Designed |
| `NFR-MNT-004` | Responsibilities shall be separated: authentication in `AuthManager`; AI acce... | Section 3.5, 7.1, 7.2 | `Package Organization, Shared Classes, Constants` | Designed |
| `NFR-MNT-005` | The class, method and constant names specified in Sections 2.1 and 6.5 shall ... | Section 3.5, 7.1, 7.2 | `Package Organization, Shared Classes, Constants` | Designed |
| `NFR-MNT-006` | Colors, themes and styles shall be centralised in `colors.xml`, `themes.xml` ... | Section 3.5, 7.1, 7.2 | `Package Organization, Shared Classes, Constants` | Designed |
| `NFR-MNT-007` | Each member shall work on a separate Git branch and merge into `main` weekly;... | Section 3.5, 7.1, 7.2 | `Package Organization, Shared Classes, Constants` | Designed |
| `NFR-MNT-008` | AI-provider-specific code and configuration shall be confined to `AiApiServic... | Section 3.5, 7.1, 7.2 | `Package Organization, Shared Classes, Constants` | Designed |
| `NFR-MNT-009` | Naming of other classes, variables and resources shall follow one consistent ... | Section 3.5, 7.1, 7.2 | `Package Organization, Shared Classes, Constants` | Designed |
| `NFR-PERF-001` | Photos shall be resized (longest side about 1024 pixels) before being sent to... | Section 4.3, 4.5, 11.4 | `ImagePickerHelper, AiClient, Background Threading` | Designed |
| `NFR-PERF-002` | AI requests shall run on a background thread. | Section 4.3, 4.5, 11.4 | `ImagePickerHelper, AiClient, Background Threading` | Designed |
| `NFR-PERF-003` | A loading indicator shall be displayed for every AI operation (generation, cu... | Section 4.3, 4.5, 11.4 | `ImagePickerHelper, AiClient, Background Threading` | Designed |
| `NFR-PERF-004` | Images shall be displayed with Glide, including in History and Favorites list... | Section 4.3, 4.5, 11.4 | `ImagePickerHelper, AiClient, Background Threading` | Designed |
| `NFR-PERF-005` | Network access, image decoding and resizing, and file copying shall not block... | Section 4.3, 4.5, 11.4 | `ImagePickerHelper, AiClient, Background Threading` | Designed |
| `NFR-PRIV-001` | Each user shall see only their own designs. Two accounts on the same device o... | Section 6.3, 10.2, 10.6 | `Firestore Security Rules, Privacy Notice, Data Isolation` | Designed |
| `NFR-PRIV-002` | After logout, the previous user's designs shall not be displayed until a user... | Section 6.3, 10.2, 10.6 | `Firestore Security Rules, Privacy Notice, Data Isolation` | Designed |
| `NFR-PRIV-003` | Saved designs shall not be shared with other users within the application; no... | Section 6.3, 10.2, 10.6 | `Firestore Security Rules, Privacy Notice, Data Isolation` | Designed |
| `NFR-PRIV-004` | The application shall inform the user that their room photo is sent to an ext... | Section 6.3, 10.2, 10.6 | `Firestore Security Rules, Privacy Notice, Data Isolation` | Designed |
| `NFR-REL-001` | The application shall handle no internet, timeout, API usage limit, API error... | Section 4.5, 7.4, 11.2 | `ResultActivity, AiClient, Exception Handlers` | Designed |
| `NFR-REL-002` | A failed request shall leave the version list, the displayed image and the us... | Section 4.5, 7.4, 11.2 | `ResultActivity, AiClient, Exception Handlers` | Designed |
| `NFR-REL-003` | Rotating the device on `ResultActivity` shall not lose the result. | Section 4.5, 7.4, 11.2 | `ResultActivity, AiClient, Exception Handlers` | Designed |
| `NFR-REL-004` | If Firebase (Authentication or Firestore) is unavailable, the application sha... | Section 4.5, 7.4, 11.2 | `ResultActivity, AiClient, Exception Handlers` | Designed |
| `NFR-REL-005` | A denied permission, a cancelled picker or a missing or unreadable image file... | Section 4.5, 7.4, 11.2 | `ResultActivity, AiClient, Exception Handlers` | Designed |
| `NFR-REL-006` | Try Again shall allow recovery from a failed request without restarting the a... | Section 4.5, 7.4, 11.2 | `ResultActivity, AiClient, Exception Handlers` | Designed |
| `NFR-SEC-001` | User authentication shall be performed by Firebase Authentication; the applic... | Section 10.1-10.5 | `AuthManager, Security Rules, local.properties` | Designed |
| `NFR-SEC-002` | Designs shall be stored under the owner's path `users/{uid}/designs/{designId... | Section 10.1-10.5 | `AuthManager, Security Rules, local.properties` | Designed |
| `NFR-SEC-003` | Firestore security rules shall deny access to unauthenticated requests. | Section 10.1-10.5 | `AuthManager, Security Rules, local.properties` | Designed |
| `NFR-SEC-004` | The AI API key shall be stored in `local.properties` and read through `ApiCon... | Section 10.1-10.5 | `AuthManager, Security Rules, local.properties` | Designed |
| `NFR-SEC-005` | No other secret shall be uploaded to a public repository. Whether `google-ser... | Section 10.1-10.5 | `AuthManager, Security Rules, local.properties` | Designed |
| `NFR-SEC-006` | Password fields shall mask the typed characters. | Section 10.1-10.5 | `AuthManager, Security Rules, local.properties` | Designed |
| `NFR-SEC-007` | User images shall be kept in the application's local storage and shall leave ... | Section 10.1-10.5 | `AuthManager, Security Rules, local.properties` | Designed |
| `NFR-SEC-008` | Communication with external services shall use HTTPS where supported (IR-COM-... | Section 10.1-10.5 | `AuthManager, Security Rules, local.properties` | Designed |
| `NFR-USA-001` | Each of the four main areas (New Design, History, Favorites, Profile) shall b... | Section 5.1, 5.2, 5.3 | `Android XML Layouts, Material Design Components` | Designed |
| `NFR-USA-002` | After a photo, room type and style are selected, generation shall start with ... | Section 5.1, 5.2, 5.3 | `Android XML Layouts, Material Design Components` | Designed |
| `NFR-USA-003` | Every error condition in Section 3.10 shall show a message in plain language ... | Section 5.1, 5.2, 5.3 | `Android XML Layouts, Material Design Components` | Designed |
| `NFR-USA-004` | AI operations shall show a progress indicator and a "Please wait" message. | Section 5.1, 5.2, 5.3 | `Android XML Layouts, Material Design Components` | Designed |
| `NFR-USA-005` | The four navigation tabs and the eight Result screen buttons shall be identif... | Section 5.1, 5.2, 5.3 | `Android XML Layouts, Material Design Components` | Designed |
| `NFR-USA-006` | Gallery and Camera selection shall each be available with one tap on `NewDesi... | Section 5.1, 5.2, 5.3 | `Android XML Layouts, Material Design Components` | Designed |
| `NFR-USA-007` | Undo and Redo shall be visibly disabled when unavailable. | Section 5.1, 5.2, 5.3 | `Android XML Layouts, Material Design Components` | Designed |
| `NFR-USA-008` | The comparison slider shall be operable by dragging. | Section 5.1, 5.2, 5.3 | `Android XML Layouts, Material Design Components` | Designed |
| `NFR-USA-009` | Customization options shall be selectable from simple choices (MAD §4: "simpl... | Section 5.1, 5.2, 5.3 | `Android XML Layouts, Material Design Components` | Designed |

---

# 13. Open Design Issues and TBD Decisions

The following architectural and implementation decisions are carried forward directly from Section 12 of `SRS.md` (Version 1.2). They represent open decisions that require empirical testing, team consensus, or instructor confirmation during the development phases. The SDS provides design isolation for each item without prematurely constraining the project:

| Open Issue ID | Decision Title | Architectural Impact & Design Isolation Strategy | Affected Components | Status |
|---|---|---|---|---|
| **OI-01** | AI API Provider Selection | Affects payload formatting and response parsing. Isolated behind `AiClient` and `AiApiService` using generic multipart/form-data. | `AiClient`, `AiApiService`, `ApiConfig` | **TBD** |
| **OI-02** | Provider Pricing and Quotas | Quotas determine rate-limiting thresholds and student budget feasibility. Isolated in `SCR-08` error handling for HTTP 429. | `AiClient`, `ErrorDialog` | **TBD** |
| **OI-03** | Image Storage Architecture (Option A vs. Option B) | Option A stores persistent internal files via `LocalImageStore`; Option B stores binary files in Firebase Storage. Separated in Section 6.4. | `LocalImageStore`, `DesignRepository`, `Design` | **TBD** |
| **OI-04** | Minimum Supported Android SDK | Determines whether to support API 24 (Android 7.0) or API 26 (Android 8.0). Handled via AndroidX backward compatibility libraries. | `build.gradle`, `AndroidManifest.xml` | **TBD** |
| **OI-05** | Exact API Request & Response JSON Schema | Specific endpoint path, parameter naming, and token keys. Abstracted inside `AiApiService` interface. | `AiApiService`, `AiClient` | **TBD** |
| **OI-06** | Input Image Formats and Byte Size Limits | Input downscaling in `ImagePickerHelper` normalizes all images to JPEG ~1024 px longest-side, guaranteeing payload compliance. | `ImagePickerHelper` | **TBD** |
| **OI-07** | Minimum Password Length Policy | Client-side check in `SignupActivity`. Proposed baseline threshold is 6 characters matching Firebase Authentication standards. | `SignupActivity` | **TBD** |
| **OI-08** | Color Palette Options & Multi-Select Rules | Palette values and selection rules for `NewDesignActivity`. Modeled as string descriptors in `PromptBuilder`. | `NewDesignActivity`, `PromptBuilder` | **TBD** |
| **OI-09** | Specific Customization Category Option Values | Detailed chip values in `CustomizeBottomSheet` (e.g. specific curtain types, lighting warmth). Enclosed in `CustomOptions`. | `CustomizeBottomSheet`, `CustomOptions` | **TBD** |
| **OI-10** | Version Stack Truncation after Undo | When generating a new version after undo, subsequent redo versions are truncated. Confirmed in `DesignVersionManager.addVersion()`. | `DesignVersionManager` | **TBD** |
| **OI-11** | Multiple Saves During a Single Session | Tapping Save multiple times saves the active version. UI disables button after initial save to prevent accidental duplicates. | `ResultActivity`, `DesignRepository` | **TBD** |
| **OI-12** | Unsaved Changes Back Navigation Guard | Showing an alert dialog if user taps Back or Home with an unsaved redesign. Modeled as a recommended UX guard. | `ResultActivity` | **TBD** |
| **OI-13** | Delete Confirmation & File Cleanup | Alert confirmation dialog is confirmed. Whether local image file is unlinked upon Firestore delete is an open detail. | `DesignDetailActivity`, `LocalImageStore` | **TBD** |
| **OI-14** | Network Timeout Durations & Auto-Retry | Connect/read timeouts set to 15s/60s in OkHttp. Auto-retry policy delegated to manual user "Try Again" button (`FR-ERR-006`). | `AiClient` | **TBD** |
| **OI-15** | Runtime Permissions per Android Version | `READ_MEDIA_IMAGES` on API 33+ vs. `READ_EXTERNAL_STORAGE` on API 24–32. Abstracted in `ImagePickerHelper`. | `ImagePickerHelper`, `AndroidManifest.xml` | **TBD** |
| **OI-16** | Gallery Download Album & File Naming | Pictures/AI_Interior_Design album folder name and timestamp naming convention specified in `LocalImageStore`. | `LocalImageStore` | **TBD** |
| **OI-17** | Intent Passing to DesignDetailActivity | Passing document `designId` String extra vs. Parcelable `Design` object. Baseline passes `designId` and queries Firestore. | `HistoryFragment`, `DesignDetailActivity` | **TBD** |
| **OI-18** | User Display Name Storage Location | Stored in `FirebaseUser.updateProfile()` upon registration; optionally written to Firestore user document. | `AuthManager`, `SignupActivity` | **TBD** |
| **OI-19** | Model Attribute Types (`colors`, `createdAt`) | `colors` defined as String; `createdAt` defined as long (epoch ms). Confirmed in Section 6.2 Data Dictionary. | `Design.java` | **TBD** |
| **OI-20** | Customization State Retention | Whether `CustomizeBottomSheet` chips remain checked when re-opened. State preserved in `ResultActivity.activeCustomOptions`.| `CustomizeBottomSheet`, `ResultActivity` | **TBD** |
| **OI-21** | Regenerate Prompt Variation Logic | Whether Regenerate repeats identical prompt or injects slight stochastic text variants. Diffusion seed randomness ensures variation. | `PromptBuilder`, `ResultActivity` | **TBD** |
| **OI-22** | Generation Request Cancellation | Allowing user to abort in-flight AI call. Supported via `Call.cancel()` in OkHttp/Retrofit if UI button added. | `AiClient`, `GeneratingDialog` | **TBD** |
| **OI-23** | Splash Screen Display Duration | Splash displays for ~1500 ms while inspecting `AuthManager.isUserLoggedIn()`. | `SplashActivity` | **TBD** |
| **OI-24** | `google-services.json` Git Tracking | Private config file. Recommendation is to exclude from public Git repositories and distribute securely within team. | Git / Repository Root | **TBD** |
| **OI-25** | `BeforeAfterView.setImages` Parameter Types | Confirmed as `(String originalPath, String generatedPath)`. Glide handles asynchronous bitmap decoding internally. | `BeforeAfterView` | **TBD** |
| **OI-26** | Missing Local Image Handling & Recovery | Baseline displays `R.drawable.placeholder_missing_image` with warning text when local file missing (`FR-HIST-009`). | `HistoryFragment`, `DesignDetailActivity` | **TBD** |
| **OI-27** | Unsaved Temporary Image Cleanup | Temporary downscaled photos cleaned up upon activity destruction or app restart. | `ImagePickerHelper`, `LocalImageStore` | **TBD** |
| **OI-28** | Offline Firestore Sync Behavior | Cloud Firestore offline disk persistence is enabled by default by the Android SDK, caching user documents locally. | `DesignRepository` | **TBD** |
| **OI-29** | Provider Privacy, Retention & Model Training | Third-party provider terms regarding room photo retention and training usage remain unresolved until provider is selected. | Privacy Policy, Legal Notice | **TBD** |
| **OI-30** | HTTP Client Selection (Retrofit vs. OkHttp) | Both libraries share OkHttp transport. Retrofit is recommended for structured declarative API mapping. | `build.gradle`, `AiClient` | **TBD** |
| **OI-31** | Screen Orientation Support & Configuration | Device rotation supported via `onSaveInstanceState()` and `ViewModel` state retention (`NFR-REL-003`). | `ResultActivity` | **TBD** |
| **OI-32** | Customized Version History Resolution | Reconciling proposal promise of opening customized versions with Work Division baseline model (single `generatedImagePath`). | `Design`, `DesignRepository`, `ResultActivity` | **TBD** |
| **OI-33** | API Key Protection in Distributed Builds | `local.properties` protects Git repository hygiene. A backend proxy (e.g., Cloud Function) represents a future security design. | `ApiConfig`, Build Architecture | **TBD** |

---

# 14. Appendices

## Appendix A: Technical Glossary
- **Bitmap:** In-memory Android representation of a two-dimensional raster image with color coordinates.
- **Canvas:** Android 2D drawing framework class hosting draw calls (drawBitmap, clipRect).
- **ChipGroup:** Material Design container housing selectable filter/choice chips.
- **ContentResolver:** Android system class mediating access to inter-process ContentProviders.
- **Content URI:** Uniform Resource Identifier with scheme `content://` pointing to data hosted by a ContentProvider.
- **EXIF:** Exchangeable Image File Format; metadata tags embedded in JPEGs recording camera rotation and exposure.
- **In-Memory Version Stack:** Volatile LIFO/List structure tracking generational image outputs during an active activity lifecycle.
- **Multipart/Form-Data:** Standard HTTP request encoding for uploading binary files alongside text key-value pairs.
- **RecyclerView:** High-performance Android view container that recycles child views as user scrolls through datasets.
- **Scoped Storage:** Android security framework restricting broad filesystem access and enforcing sandboxed app directories.
- **Traceability:** The verifiable mapping linking requirements in the SRS to design elements in the SDS and source code.

## Appendix B: Index of Design Diagrams
1. **Figure 3.1:** System Context Architecture Diagram (Mermaid graph TB) — Section 3.1
2. **Figure 3.2:** Subsystem Component Architecture (Mermaid classDiagram) — Section 3.3
3. **Figure 4.1:** Image Acquisition and Downscaling Pipeline (Mermaid flowchart TD) — Section 4.3.2
4. **Figure 4.2:** Custom BeforeAfterView Split Widget Stack (Mermaid graph LR) — Section 4.6.1
5. **Figure 5.1:** Application Navigation State Transition Diagram (Mermaid stateDiagram-v2) — Section 5.1
6. **Figure 6.1:** Cloud Firestore Entity-Relationship Diagram (Mermaid erDiagram) — Section 6.1.1
7. **Figure 6.2:** Android Internal vs. Shared Storage Architecture (Mermaid graph TD) — Section 6.4.2
8. **Figure 7.1:** Full System UML Class Diagram (Mermaid classDiagram) — Section 7.1
9. **Figure 8.1:** Workflow 1: User Account Registration (Mermaid sequenceDiagram) — Section 8.1
10. **Figure 8.2:** Workflow 2: User Login and Session Initialization (Mermaid sequenceDiagram) — Section 8.2
11. **Figure 8.3:** Workflow 3: Room Image Capture / Selection (Mermaid sequenceDiagram) — Section 8.3
12. **Figure 8.4:** Workflow 4: Initial AI Design Generation (Mermaid sequenceDiagram) — Section 8.4
13. **Figure 8.5:** Workflow 5: Design Customization Cycle (Mermaid sequenceDiagram) — Section 8.5
14. **Figure 8.6:** Workflow 6: Session Undo and Redo (Mermaid sequenceDiagram) — Section 8.6
15. **Figure 8.7:** Workflow 7: Save Design to Firestore and Local Storage (Mermaid sequenceDiagram) — Section 8.7
16. **Figure 8.8:** Workflow 8: View Design History (Mermaid sequenceDiagram) — Section 8.8
17. **Figure 8.9:** Workflow 9: Manage Favorites (Mermaid sequenceDiagram) — Section 8.9
18. **Figure 8.10:** Workflow 10: Delete Saved Design (Mermaid sequenceDiagram) — Section 8.10
19. **Figure 8.11:** Workflow 11: Download Generated Image to Gallery (Mermaid sequenceDiagram) — Section 8.11
20. **Figure 8.12:** Workflow 12: Share Generated Image via Android ShareSheet (Mermaid sequenceDiagram) — Section 8.12
21. **Figure 11.1:** AI Client Network Exception and Retry Flowchart (Mermaid flowchart TD) — Section 11.2

## Appendix C: Class and Component Index
1. `AuthManager` — Section 7.2.2 (Part 1 - Laraib Safdar)
2. `Constants` — Section 7.2.1 (Shared - Common)
3. `BeforeAfterView` — Section 7.2.3 (Part 1 - Laraib Safdar / Part 3 - Muhammad Usman Siddique)
4. `ImagePickerHelper` — Section 7.2.4 (Part 2 - Haris Faisal)
5. `PromptBuilder` — Section 7.2.5 (Part 2 - Haris Faisal)
6. `ApiConfig` — Section 7.2.6 (Part 2 - Haris Faisal)
7. `AiClient` — Section 7.2.7 (Part 2 - Haris Faisal)
8. `AiApiService` — Section 7.2.7 (Part 2 - Haris Faisal)
9. `CustomOptions` — Section 7.2.8 (Part 3 - Muhammad Usman Siddique)
10. `CustomizeBottomSheet` — Section 7.2.9 (Part 3 - Muhammad Usman Siddique)
11. `DesignVersionManager` — Section 7.2.10 (Part 3 - Muhammad Usman Siddique)
12. `ResultActivity` — Section 7.2.11 (Part 3 - Muhammad Usman Siddique)
13. `Design` — Section 7.2.12 (Part 4 - Dildar Ali)
14. `DesignRepository` — Section 7.2.13 (Part 4 - Dildar Ali)
15. `LocalImageStore` — Section 7.2.14 (Part 4 - Dildar Ali)
16. `ShareHelper` — Section 7.2.15 (Part 4 - Dildar Ali)
17. `DesignAdapter` — Section 7.2.16 (Part 4 - Dildar Ali)

## Appendix D: Complete Data Dictionary

### D.1 Persistent Entity: `Design`
- **Location:** Cloud Firestore (`users/{uid}/designs/{designId}`) & Domain Class `com.example.aiinteriordesign.data.Design`
- **Fields:**
  - `id` (String): Primary UUID v4 identifier.
  - `userId` (String): Owner Firebase Authentication UID.
  - `originalImagePath` (String): Local absolute filesystem path to downscaled original room photo.
  - `generatedImagePath` (String): Local absolute filesystem path to active generated redesign image.
  - `roomType` (String): Room category ("Bedroom", "Living Room", "Kitchen", "Office").
  - `style` (String): Architectural style ("Modern", "Minimalist", "Luxury", "Traditional").
  - `colors` (String): User-selected color scheme string.
  - `prompt` (String): Complete English prompt string passed to AI generative engine.
  - `isFavorite` (boolean): Flag indicating favorite status (defaults to false).
  - `createdAt` (long): Timestamp in milliseconds since Unix epoch.

### D.2 In-Memory Value Object: `CustomOptions`
- **Location:** `com.example.aiinteriordesign.result.CustomOptions`
- **Fields:**
  - `wallColor` (String): Selected wall paint/finish.
  - `furnitureStyle` (String): Selected furniture aesthetic.
  - `curtains` (String): Selected window treatment.
  - `lighting` (String): Selected lighting fixture warmth/type.
  - `carpetFlooring` (String): Selected floor surface/rug.
  - `decorations` (String): Selected accent decorations, including plants and paintings.

### D.3 Session Entity: `DesignVersion`
- **Location:** `com.example.aiinteriordesign.result.DesignVersionManager.DesignVersion`
- **Fields:**
  - `imagePath` (String): Local filesystem path to generated redesign bitmap.
  - `prompt` (String): Specific prompt text associated with this generated version.

## Appendix E: Work Division and Team Implementation Ownership
The implementation responsibilities are divided equally into four parts, one for each team member:

| Part # | Team Member | Registration # | Assigned Modules & Class Deliverables |
|---|---|---|---|
| **Part 1** | **Laraib Safdar** | BSCS-24F-0193 | Project setup, Firebase Authentication configuration, `SplashActivity`, `LoginActivity`, `SignupActivity`, `AuthManager`, `HomeActivity` (bottom navigation shell), `ProfileFragment`, custom `BeforeAfterView` widget, centralized themes and color palette (`colors.xml`), overall end-to-end integration testing. |
| **Part 2** | **Muhammad Usman Siddique** | BSCS-24F-0204 | `NewDesignActivity` layout and controllers, `ImagePickerHelper` (Gallery/Camera dispatchers, permissions, aspect-ratio downscaling to ~1024 px), Room Type selection, Style selection, Color selection, `PromptBuilder` engine, `ApiConfig` (`local.properties`), `AiClient` and `AiApiService` (background network requests, timeout, error handling, retry), Intent packaging with 6 shared extras. |
| **Part 3** | **Haris Faisal** | BSCS-24F-0190 | `ResultActivity` screen layout and controller, integration of `BeforeAfterView` slider on result screen, `CustomizeBottomSheet` modal controller, `CustomOptions` domain model (6 categories with plants/paintings sub-options), original-photo re-prompting enforcement, `DesignVersionManager` in-memory version stack and Undo/Redo navigation, wiring Save/Download/Share buttons. |
| **Part 4** | **Dildar Ali** | BSCS-24F-0213 | `Design` model entity class (created Week 1 and distributed to team), Cloud Firestore setup and security rules (`users/{uid}/designs/{designId}`), `DesignRepository` (CRUD operations), `LocalImageStore` (sandboxed internal disk I/O, MediaStore Gallery download), `HistoryFragment` & `FavoritesFragment` (RecyclerView integration with `DesignAdapter`), `DesignDetailActivity`, `ShareHelper` (FileProvider & `ACTION_SEND`), compilation of final report and presentation. |

## Appendix F: Document References
1. Shifa Tameer-e-Millat University, Department of Computing: *Mobile Application Development Course Specification* (5th Semester, 2026).
2. Approved Project Proposal: *AI Interior Design Mobile Application — "Smart Designs for Better Spaces"*, November 2026.
3. Approved Project Work Division: *AI Interior Design — Work Division (4 Equal Parts)*, November 2026.
4. Approved Software Requirements Specification: *Software Requirements Specification for AI Interior Design Mobile Application*, Version 1.2, November 27, 2026.
5. Google Developers: *Android Architecture Guidelines, Android Activity Lifecycle, Scoped Storage Guide, Cloud Firestore Documentation*.
