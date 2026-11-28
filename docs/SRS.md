# SOFTWARE REQUIREMENTS SPECIFICATION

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
| **Document** | Software Requirements Specification (SRS) |
| **Version** | 1.2 |
| **Date** | 27 November 2026 |

**Project Team**

| # | Team Member | Registration Number |
|---|---|---|
| 1 | Laraib Safdar | BSCS-24F-0193 |
| 2 | Muhammad Usman Siddique | BSCS-24F-0204 |
| 3 | Haris Faisal | BSCS-24F-0190 |
| 4 | Dildar Ali | BSCS-24F-0213 |

---

## Document Control

| Item | Detail |
|---|---|
| Document title | Software Requirements Specification – AI Interior Design Mobile Application |
| File name | `SRS.md` |
| Version | 1.2 |
| Status | Revised release (Version 1.2) incorporating targeted improvements: resolved local storage wording, clarified customized version history vs baseline single-image model (OI-32), affirmed storage architecture consistency, and maintained unresolved TBD decisions |
| Documentation style | IEEE 830 / IEEE 29148-style Software Requirements Specification |
| Primary source documents | `MAD-proposal.docx`, `Project_Work_Division.docx` |
| Related documents not produced here | Software Design Specification (SDS), Product Requirements Document (PRD) |

**Revision History**

| Version | Date | Author(s) | Description |
|---|---|---|---|
| 1.0 | 27 November 2026 | Project team | First complete SRS covering all four project parts as one integrated application |
| 1.1 | 27 November 2026 | Project team | Targeted revision based on review against MAD-proposal.docx and Project_Work_Division.docx: corrected customization categories to six confirmed main categories with decorations sub-options; clarified single-image Design model baseline and identified multi-version history persistence as unresolved (OI-32); clarified API key security (local.properties for repository hygiene vs. client APK decompilation, with backend proxy as future consideration); documented LocalImageStore persistence limitations; refined C/D/P classifications and explicit derivation sources; aligned testable acceptance criteria without invented numerical guarantees; clarified unconfirmed AI privacy/retention policies; enforced consistent terminology across all seven core terms. |
| 1.2 | 27 November 2026 | Project team | Targeted revision: (1) Corrected local storage wording across the document, distinguishing between app cache (removable by OS under storage pressure or via Clear Cache), persistent internal app files (LocalImageStore), manual app data clearing, app uninstallation, and cross-device access limitations; (2) Clarified that storing file paths in Cloud Firestore does not transfer or sync actual image files to the cloud or other devices; (3) Kept the storage decision unresolved between Option A (LocalImageStore) and Option B (Firebase Storage); (4) Fully elaborated OI-32, reconciling the proposal's promise of opening customized versions with the Work Division's confirmed single-image Design model and session-only DesignVersionManager, without inventing new architecture; (5) Preserved API provider, pricing, and security architecture decisions as TBD (OI-01, OI-02, OI-05, OI-29, OI-30, OI-33); (6) Verified consistency across all functional modules, acceptance criteria, RTM, and open issues. |

**Approval**

| Role | Name | Signature | Date |
|---|---|---|---|
| Instructor | Sir Shaban | | |

---

## Table of Contents

- [1. Introduction](#1-introduction)
  - [1.1 Purpose](#11-purpose)
  - [1.2 Document Scope](#12-document-scope)
  - [1.3 Intended Audience](#13-intended-audience)
  - [1.4 Product Overview](#14-product-overview)
  - [1.5 Definitions, Acronyms and Abbreviations](#15-definitions-acronyms-and-abbreviations)
  - [1.6 References](#16-references)
  - [1.7 Document Conventions](#17-document-conventions)
- [2. Overall Description](#2-overall-description)
  - [2.1 Product Perspective](#21-product-perspective)
  - [2.2 Product Functions](#22-product-functions)
  - [2.3 User Classes and Characteristics](#23-user-classes-and-characteristics)
  - [2.4 Operating Environment](#24-operating-environment)
  - [2.5 Design and Implementation Constraints](#25-design-and-implementation-constraints)
  - [2.6 User Documentation](#26-user-documentation)
  - [2.7 Assumptions and Dependencies](#27-assumptions-and-dependencies)
- [3. System Features and Functional Requirements](#3-system-features-and-functional-requirements)
  - [3.1 Splash Screen and Application Initialization](#31-splash-screen-and-application-initialization)
  - [3.2 User Registration and Authentication](#32-user-registration-and-authentication)
  - [3.3 Home Screen and Navigation](#33-home-screen-and-navigation)
  - [3.4 User Profile](#34-user-profile)
  - [3.5 Room Image Upload](#35-room-image-upload)
  - [3.6 Room Type Selection](#36-room-type-selection)
  - [3.7 Interior Design Style Selection](#37-interior-design-style-selection)
  - [3.8 Color Selection](#38-color-selection)
  - [3.9 AI Image Generation](#39-ai-image-generation)
  - [3.10 AI Generation Error Handling](#310-ai-generation-error-handling)
  - [3.11 Result Screen](#311-result-screen)
  - [3.12 Before-and-After Comparison](#312-before-and-after-comparison)
  - [3.13 Interior Design Customization](#313-interior-design-customization)
  - [3.14 Regenerate Design](#314-regenerate-design)
  - [3.15 Undo and Redo](#315-undo-and-redo)
  - [3.16 Save Design](#316-save-design)
  - [3.17 Design History](#317-design-history)
  - [3.18 Favorites](#318-favorites)
  - [3.19 Design Details](#319-design-details)
  - [3.20 Download Design](#320-download-design)
  - [3.21 Share Design](#321-share-design)
- [4. External Interface Requirements](#4-external-interface-requirements)
  - [4.1 User Interface Requirements](#41-user-interface-requirements)
    - [4.1.1 General UI Requirements](#411-general-ui-requirements)
    - [4.1.2 Screen Inventory](#412-screen-inventory)
  - [4.2 Hardware Interface Requirements](#42-hardware-interface-requirements)
  - [4.3 Software Interface Requirements](#43-software-interface-requirements)
  - [4.4 Communication Interface Requirements](#44-communication-interface-requirements)
- [5. Non-Functional Requirements](#5-non-functional-requirements)
  - [5.1 Performance](#51-performance)
  - [5.2 Security](#52-security)
  - [5.3 Reliability](#53-reliability)
  - [5.4 Usability](#54-usability)
  - [5.5 Maintainability](#55-maintainability)
  - [5.6 Compatibility](#56-compatibility)
  - [5.7 Data Integrity](#57-data-integrity)
  - [5.8 Privacy](#58-privacy)
- [6. Data Requirements](#6-data-requirements)
  - [6.1 Main Data Entities](#61-main-data-entities)
  - [6.2 Data Dictionary – Design Model](#62-data-dictionary-design-model)
  - [6.3 Firestore Structure and Access](#63-firestore-structure-and-access)
  - [6.4 Image Storage Architecture and Limitations](#64-image-storage-architecture-and-limitations)
  - [6.5 Shared Technical Names](#65-shared-technical-names)
  - [6.6 Data Lifecycle](#66-data-lifecycle)
- [7. Use Case Specifications](#7-use-case-specifications)
    - [UC-01: Register Account](#uc-01-register-account)
    - [UC-02: Login](#uc-02-login)
    - [UC-03: Logout](#uc-03-logout)
    - [UC-04: Upload Room Photo](#uc-04-upload-room-photo)
    - [UC-05: Select Room Type and Design Preferences](#uc-05-select-room-type-and-design-preferences)
    - [UC-06: Generate AI Design](#uc-06-generate-ai-design)
    - [UC-07: Compare Original and Generated Images](#uc-07-compare-original-and-generated-images)
    - [UC-08: Customize Design](#uc-08-customize-design)
    - [UC-09: Regenerate Design](#uc-09-regenerate-design)
    - [UC-10: Undo Design Version](#uc-10-undo-design-version)
    - [UC-11: Redo Design Version](#uc-11-redo-design-version)
    - [UC-12: Save Design](#uc-12-save-design)
    - [UC-13: View Design History](#uc-13-view-design-history)
    - [UC-14: Manage Favorites](#uc-14-manage-favorites)
    - [UC-15: View Design Details](#uc-15-view-design-details)
    - [UC-16: Download Design](#uc-16-download-design)
    - [UC-17: Share Design](#uc-17-share-design)
- [8. System Workflow](#8-system-workflow)
  - [8.1 Workflow Description](#81-workflow-description)
  - [8.2 Workflow Diagram](#82-workflow-diagram)
  - [8.3 Generation and Customization Sequence](#83-generation-and-customization-sequence)
- [9. System Constraints and Limitations](#9-system-constraints-and-limitations)
  - [9.1 Limitations Stated in the Proposal](#91-limitations-stated-in-the-proposal)
  - [9.2 Technical Constraints from the Work Division](#92-technical-constraints-from-the-work-division)
- [10. Acceptance Criteria](#10-acceptance-criteria)
  - [10.1 Authentication and Application Start](#101-authentication-and-application-start)
  - [10.2 Navigation and Profile](#102-navigation-and-profile)
  - [10.3 Image Upload and Selection](#103-image-upload-and-selection)
  - [10.4 AI Generation and Error Handling](#104-ai-generation-and-error-handling)
  - [10.5 Result, Comparison, Customization, Regenerate](#105-result-comparison-customization-regenerate)
  - [10.6 Undo and Redo](#106-undo-and-redo)
  - [10.7 Save, History and Favorites](#107-save-history-and-favorites)
  - [10.8 Download and Share](#108-download-and-share)
  - [10.9 Data Security and Privacy](#109-data-security-and-privacy)
  - [10.10 Project Final Checklist](#1010-project-final-checklist)
- [11. Requirements Traceability Matrix (RTM)](#11-requirements-traceability-matrix-rtm)
- [12. Open Issues and Pending Decisions](#12-open-issues-and-pending-decisions)
- [13. Future Enhancements](#13-future-enhancements)

---

# 1. Introduction

## 1.1 Purpose

This Software Requirements Specification (SRS) defines the functional, non-functional, interface and data requirements of the **AI Interior Design** Android application. It is derived strictly from two project documents: the official project proposal (`MAD-proposal.docx`) and the project work division (`Project_Work_Division.docx`). The structure follows IEEE 830 / IEEE 29148-style conventions.

The document is used as follows:

| Reader | Use of this SRS |
|---|---|
| Developers | Single, integrated description of what the application must do, including the shared class names, method names and Intent extras that connect the four project parts. |
| Testers | Source of testable requirements, use cases and acceptance criteria (Sections 3, 7 and 10), and the traceability matrix (Section 11). |
| Project team members | Common reference so the four independently developed parts behave as one application. |
| Instructor | Evidence of requirements analysis, with each requirement traceable to the proposal or work division. |
| Future maintainers | Record of confirmed requirements, proposed implementation details and unresolved decisions. |

## 1.2 Document Scope

The software product is a single Android application named **AI Interior Design**. It lets a registered user upload a photograph of a room, choose a room type, interior design style and preferred colors, and obtain an AI-generated redesigned image through an external image-to-image AI service. The user can then compare the original and redesigned images, customize the design, regenerate it, move between versions with undo and redo, save the design, mark favorites, review the design history, download the generated image to the device Gallery and share it through other applications.

**In scope:**

- Splash screen, user registration, login, logout and persistent login sessions.
- Home screen with bottom navigation (New Design, History, Favorites, Profile) and a user profile screen.
- Room photo upload from Gallery or Camera, with permission handling and image resizing.
- Room type, design style and color selection.
- Prompt construction and AI image generation, including loading and error handling.
- Result screen, before-and-after comparison, customization, regeneration, undo and redo.
- Saving designs per user, design history, favorites and design details, including deletion.
- Download to the device Gallery and sharing through other applications.

**Out of scope:** the future enhancements listed in Section 13; any web application, iOS application or administrative panel; any additional user roles; any functionality not described in the two source documents.

The application is documented as one integrated system. The four project parts of the work division (Part 1 to Part 4) are an internal division of work and are referenced only for traceability.

## 1.3 Intended Audience

- **Project developers** – the four team members who implement the application in Java and XML using Android Studio.
- **Software testers** – the team members who write and execute test cases (Part 1 owns overall testing; every part owns tests for its own features).
- **Project team members** – for coordination of shared components and integration.
- **Project instructor** – Sir Shaban, for evaluation of the requirements.
- **Future maintainers** – anyone who later extends or repairs the application.

## 1.4 Product Overview

AI Interior Design addresses the difficulty of imagining how a room will look after changing colors, furniture or decoration, and the cost of trying changes physically or hiring an interior designer (MAD §2). The application gives a simple, low-cost way to preview design ideas using a photograph of the user's own room.

The product consists of:

1. An **Android client** (Java, XML, Android Studio) that provides all user interfaces and local processing.
2. **Firebase Authentication** for account registration, login and session identity.
3. **Cloud Firestore** for storing design details per user.
4. An **external image-to-image AI service** (provider **TBD**) that returns the redesigned room image.
5. **Device storage, Gallery and Camera** for image input, local image storage, download and sharing.

## 1.5 Definitions, Acronyms and Abbreviations

| Term | Definition |
|---|---|
| AI | Artificial Intelligence. In this document, the external image-to-image generation service. |
| API | Application Programming Interface. |
| SRS | Software Requirements Specification (this document). |
| SDS | Software Design Specification. A separate document, not produced here. |
| PRD | Product Requirements Document. A separate document, not produced here. |
| UI | User Interface. |
| UX | User Experience. |
| Android | The mobile operating system targeted by the application. |
| Firebase | Google's application development platform; here used for Authentication and Cloud Firestore (and Firebase Storage only if adopted). |
| Firestore | Cloud Firestore, the cloud document database used to store design metadata documents at `users/{uid}/designs/{designId}`. Note: Firestore stores document attributes and local file path strings, not actual binary image files. |
| CRUD | Create, Read, Update, Delete. |
| REST API | Representational State Transfer API; an HTTP-based web API style. Whether the selected AI service exposes a REST API is **TBD**. |
| HTTP | Hypertext Transfer Protocol. |
| JSON | JavaScript Object Notation, a text data-interchange format. |
| SDK | Software Development Kit. |
| URI | Uniform Resource Identifier, such as the identifier of an image selected from the Gallery. |
| XML | Extensible Markup Language, used for Android layouts, themes and styles. |
| MVP | Minimum Viable Product. The proposal's approach of building the main features first and the extras later (MAD §7, §11). |
| FR / NFR / IR | Functional Requirement / Non-Functional Requirement / Interface Requirement. |
| UC | Use Case. |
| RTM | Requirements Traceability Matrix (Section 11). |
| TBD | To Be Determined: a detail not defined by the source documents and not decided by this SRS. |
| Original Image | The unmodified room photograph provided by the user via gallery selection or camera capture (and resized by `ImagePickerHelper` to approximately 1024 px on its longest side for upload). Used as the constant visual baseline for every generation and customization request. |
| Generated Image | A full room redesign image produced by the external AI service based on the original image and selected prompts/options. |
| Design Version | An individual generated image variation produced during the current active design session, maintained in-memory in the session history stack (`DesignVersionManager`) for session undo/redo. |
| Saved Design | A persisted design record saved to Cloud Firestore (`users/{uid}/designs/{designId}`) and local storage, associated with the user's account (`Design` model). Stores a single `generatedImagePath`. |
| LocalImageStore | Application component responsible for saving original and generated images in persistent internal application storage (`context.getFilesDir()`), and exporting images to the device Gallery via MediaStore. Internal storage is retained during routine cache clearing, but files are removed if app data is cleared or the app is uninstalled; local paths cannot be resolved on a different device. |
| Customization | The modification of styling preferences across the six defined categories (wall color, furniture style, curtains, lighting, carpet/flooring, decorations) prompting the AI service to generate a new full-image design version from the original image. |
| Design History | The chronological list of a user's previously saved designs loaded from Cloud Firestore, displayed newest first. (The proposal promises opening earlier designs and their customized versions; whether customized versions are saved separately or can be reopened post-restart is an unresolved decision under OI-32). |
| Favorites | The filtered subset of saved designs marked by the user with `isFavorite == true`. |
| Intent extra | A named value passed between Android screens. The six shared names are listed in Section 6.5. |
| MediaStore | Android API used to save a file into the device Gallery. |
| FileProvider | Android component used to expose a file to other apps through a content URI. |
| ACTION_SEND | Android Intent action used to share content with other apps. |
| Retrofit / OkHttp | Android HTTP client libraries; one of them is planned for the AI API call. |
| Glide | Android image-loading library used to display images. |
| Bottom sheet | A panel that slides up from the bottom of the screen. |

## 1.6 References

**Primary references**

| Ref. | Document | Short name used in this SRS |
|---|---|---|
| [1] | `MAD-proposal.docx` – *AI Interior Design Mobile Application Project Proposal*, Shifa Tameer-e-Millat University, Department of Computing | **MAD** (with section number, e.g. MAD §4) |
| [2] | `Project_Work_Division.docx` – *Project Work Division*, Shifa Tameer-e-Millat University, Department of Computing | **PWD** (with part number, e.g. PWD P2) |

No other documents are cited. Section 3.x requirement tables cite these two documents in their *Source* column.

## 1.7 Document Conventions

- **"Shall"** marks a mandatory requirement. Requirement IDs use the pattern `FR-<MODULE>-nnn`, `NFR-<CATEGORY>-nnn` and `IR-<TYPE>-nnn`.
- **Status** column of each requirement table:

| Status | Meaning |
|---|---|
| **C – Confirmed** | Stated explicitly in MAD or PWD. |
| **D – Derived** | A necessary and direct consequence of something stated in MAD or PWD, written out so it can be tested. |
| **P – Proposed** | An implementation detail suggested by this SRS to make a requirement complete. It is **not** a team decision and may be changed by the team. |

- **Source** column: `MAD §n` refers to a section of the proposal; `PWD Pn` refers to Part *n* of the work division (P1 App Setup, Login and Comparison View; P2 Photo Upload, Selection and AI Generation; P3 Result Screen, Customization and Undo/Redo; P4 Database, History, Favorites, Download and Share). `PWD Rules` refers to "Team Rules and Shared Names".
- **TBD** items are collected in Section 12. This SRS does not decide them.
- **Verification methods:** *Test* (execute the application and observe), *Demonstration* (operate the feature manually), *Inspection* (review code, configuration or repository), *Analysis* (reasoning over design or documents).

---

# 2. Overall Description

## 2.1 Product Perspective

AI Interior Design is a stand-alone Android application that depends on three groups of external services: Firebase (Authentication and Cloud Firestore), an external image-to-image AI service (provider TBD) and the Android operating system facilities for camera, Gallery, storage, MediaStore and FileProvider. It has no web, iOS or administrative component.

```mermaid
flowchart LR
    U([Registered User])
    subgraph Device["Android Device"]
        APP["AI Interior Design App<br/>Java and XML"]
        LS[("App local storage<br/>LocalImageStore")]
        GAL["Gallery via MediaStore"]
        CAM["Camera and Gallery pickers"]
        SHR["Other apps via FileProvider<br/>and ACTION_SEND"]
    end
    subgraph Cloud["External Services"]
        FA["Firebase Authentication"]
        FS[("Cloud Firestore<br/>users/uid/designs/designId")]
        AI["Image-to-image AI API<br/>provider TBD"]
    end
    U --> APP
    APP --> LS
    APP --> CAM
    APP --> GAL
    APP --> SHR
    APP -- "sign up, login, logout" --> FA
    APP -- "design details" --> FS
    APP -- "original photo and prompt" --> AI
    AI -- "generated image or error" --> APP
```

*Figure 2-1: System context diagram.*

The application is organised around the shared components named in the work division: `AuthManager`, `Constants`, `BeforeAfterView`, `ImagePickerHelper`, `PromptBuilder`, `AiApiService`, `AiClient`, `ApiConfig`, `ResultActivity`, `CustomOptions`, `CustomizeBottomSheet`, `DesignVersionManager`, `Design`, `DesignRepository`, `LocalImageStore`, `ShareHelper` and `DesignAdapter`.

## 2.2 Product Functions

| # | Major function | SRS section |
|---|---|---|
| 1 | Launch the app, show the logo and route the user by login status | 3.1 |
| 2 | Register, log in, log out and keep the session across app restarts | 3.2 |
| 3 | Navigate between New Design, History, Favorites and Profile | 3.3 |
| 4 | Show the user's name and email and allow logout | 3.4 |
| 5 | Upload a room photo from Gallery or Camera, with permissions, preview and resizing | 3.5 |
| 6 | Select room type (Bedroom, Living Room, Kitchen, Office) | 3.6 |
| 7 | Select design style (Modern, Minimalist, Luxury, Traditional) | 3.7 |
| 8 | Select preferred colors | 3.8 |
| 9 | Build a prompt and generate a redesigned image with an AI image-to-image service | 3.9 |
| 10 | Handle AI generation errors and retry | 3.10 |
| 11 | Show the result with Compare, Customize, Regenerate, Undo, Redo, Save, Download and Share actions | 3.11 |
| 12 | Compare original and redesigned images with a slider | 3.12 |
| 13 | Customize wall color, furniture style, curtains, lighting, carpet/flooring, and decorations (with sub-options such as plants and paintings) | 3.13 |
| 14 | Regenerate a design from the same photo and choices | 3.14 |
| 15 | Undo and redo design versions within the current session | 3.15 |
| 16 | Save a design for the logged-in user | 3.16 |
| 17 | View design history, newest first | 3.17 |
| 18 | Mark, unmark and view favorites | 3.18 |
| 19 | View design details and delete a design | 3.19 |
| 20 | Download the final image to the Gallery | 3.20 |
| 21 | Share the final image through other apps | 3.21 |

*Architectural Baseline and Scope Clarifications:*
- **Undo and Redo (Function 15):** In the confirmed baseline, `DesignVersionManager` maintains generated versions in an in-memory `ArrayList` during the active result session only.
- **Save Design (Function 16):** Saving persists the single currently displayed generated image into a Firestore `Design` document under `users/{uid}/designs/{designId}` alongside local file paths (`LocalImageStore`). Storing local file paths in Firestore does not upload or store actual image files in the cloud.
- **Design History (Function 17):** History queries and displays the user's saved designs from Cloud Firestore. The original proposal promises opening earlier designs and their customized versions; whether each customized version is saved separately in Firestore or whether users can reopen intermediate versions post-restart is an unresolved decision (**OI-32**). If local image files are missing (e.g., after app data is cleared or when accessing from another device), placeholders are displayed (**OI-26**).

## 2.3 User Classes and Characteristics

The source documents describe **one** human user class: the **Registered User** (the person who signs up and logs in to see their own designs, MAD §4). No administrator, designer, guest or other role is defined, and none is introduced by this SRS.

| Characteristic | Description |
|---|---|
| Who | A person who wants to preview interior design ideas for their own room (MAD §2). |
| Technical expertise | General smartphone user. No design or technical expertise is assumed (MAD §3: "simple and easy-to-use"). |
| Typical activities | Sign up or log in; upload a room photo; choose room type, style and colors; generate, compare, customize and regenerate designs; undo and redo; save, favorite, download and share designs; browse history. |

**Access levels (states of the same user, not separate roles):**

| State | Accessible functions |
|---|---|
| Not authenticated | SplashActivity, SignupActivity, LoginActivity only. |
| Authenticated | All functions in Section 3.3 onward. Saved designs are visible and modifiable only by the user who owns them (FR-HIST-002, NFR-SEC-002, NFR-PRIV-001). |

**External actors (systems, not users):** Firebase Authentication, Cloud Firestore, the AI image-generation service (TBD) and the Android operating system.

## 2.4 Operating Environment

| Element | Description | Source |
|---|---|---|
| Platform | Android mobile devices | PWD overview; MAD §1 |
| Development environment | Android Studio | MAD §6; PWD overview |
| Programming language | Java | MAD §6; PWD overview |
| User interface | XML layouts, themes and styles (colors.xml, themes.xml, button and text styles) | MAD §6; PWD P1 |
| Network | Internet connectivity is required for AI generation and for Firebase-related online operations | MAD §6 |
| Device resources | Android device storage, Gallery and Camera | MAD §4; PWD P2, P4 |
| Testing device | A real phone is used for end-to-end testing | PWD P1 Phase 6 |
| Minimum Android SDK version | **TBD** (not defined in the source documents) | – |
| Hardware requirements (RAM, CPU, screen size) | **TBD** (not defined in the source documents) | – |

## 2.5 Design and Implementation Constraints

| ID | Constraint | Source |
|---|---|---|
| CON-01 | The application shall be developed in **Android Studio** using **Java** and **XML**. | MAD §6; PWD |
| CON-02 | User registration and login shall use **Firebase Authentication**. | MAD §6; PWD P1 |
| CON-03 | Design details shall be stored in **Cloud Firestore** at `users/{uid}/designs/{designId}`. Storing design documents in Firestore persists metadata and file paths; it does not store binary image files in the cloud. | MAD §6; PWD P4 |
| CON-04 | The AI call shall use **Retrofit or OkHttp**. The choice between them is TBD. | MAD §6; PWD P2 |
| CON-05 | Images shall be displayed using **Glide**. | MAD §6; PWD P3, P4 |
| CON-06 | Image generation shall use an **image-to-image AI API** that accepts an input image. The provider is **TBD** and shall be chosen after testing two or three services. | MAD §6; PWD P2 |
| CON-07 | Source code shall be shared with **Git and GitHub**. Each member works on a separate branch (for example `feature-auth`, `feature-ai`, `feature-result`, `feature-history`) and merges into `main` at the end of every week. | MAD §6; PWD Rules |
| CON-08 | The AI **API key** shall be kept in `local.properties` (read through `ApiConfig`) and shall not be uploaded to GitHub. Storing the key in `local.properties` ensures repository hygiene (preventing secret exposure in public version control). However, client-side inclusion in an Android APK means the key can be extracted through decompilation. A backend/proxy-based architecture is a future security consideration, not a mandatory feature of the current project scope (OI-33). | PWD P2, Rules |
| CON-09 | Every customization generation shall use the **original uploaded room photo**, not the previously generated image, to avoid progressive loss of image quality. | PWD P3 |
| CON-10 | The shared Intent extra names and shared class and method names listed in Section 6.5 and Section 2.1 shall be used exactly as specified. | PWD Rules |
| CON-11 | Image storage architecture shall be Option A (Local app storage via `LocalImageStore`) or Option B (Firebase Storage, only if available for the project). The final choice is **TBD** and remains an unresolved decision (Section 6.4, OI-03). | MAD §6; PWD P4 |
| CON-12 | The technology choices in MAD §6 are planned choices to be confirmed with the instructor. | MAD §6 |

## 2.6 User Documentation

Neither source document requires a separate user manual. The following in-app guidance is expected:

- Clear on-screen labels for all buttons and selections (NFR-USA-005).
- A "Please wait" message with a progress indicator during AI generation (FR-AI-008).
- Simple error messages with a **Try Again** button for generation failures (FR-ERR-006).
- Empty-state messages such as "No designs yet" in History and Favorites (FR-HIST-006, FR-FAV-005).
- Validation messages for registration and login (FR-AUTH-002 to FR-AUTH-005, FR-AUTH-010).

A written user guide is **not** a requirement. The final report and presentation compiled by the team (PWD P4) are academic deliverables and not end-user documentation.

## 2.7 Assumptions and Dependencies

**Assumptions**

| ID | Assumption |
|---|---|
| A-01 | The user has a working internet connection when registering, logging in, generating, customizing, regenerating and saving designs (MAD §6, §9). |
| A-02 | The user grants the Android permissions needed for the Camera and for reading a Gallery image. If a permission is denied, the corresponding method is unavailable (FR-UPL-005). The exact permissions depend on the Android version and are TBD. |
| A-03 | The "original image path" stored in a design refers to the original photo after it has been resized by `ImagePickerHelper` and placed in app storage. |
| A-04 | Regenerate re-uses the selections in effect for the current design (room type, style, colors and any customization options applied) together with the original photo (PWD P3: "the same photo and choices"). |
| A-05 | Undo and redo cover only the versions generated in the current result session (MAD §4: "designs created in the current session"). Session history does not persist across application restarts in the baseline architecture (OI-32). |
| A-06 | A saved design represents one generated image (the version displayed when Save is pressed), because the confirmed baseline `Design` model holds a single `generatedImagePath`. Reconciling this baseline with the proposal's promise of opening customized versions in history (e.g., whether each customized version is saved separately in Firestore, whether History displays only the saved final version, and whether customized versions can be reopened after application restart) is an unresolved decision (OI-32). |
| A-07 | Image storage persistence limitation: In the baseline architecture (Option A, `LocalImageStore`), image files are stored in the application's persistent internal storage (`context.getFilesDir()`) and referenced by local path strings in Cloud Firestore. These internal files remain intact during routine cache clearing, but will become unavailable if the user manually clears application data in system settings or uninstalls the application, or if the account is accessed from another physical device (because Firestore stores local path strings, not binary image bytes). Missing image files are handled gracefully by displaying placeholders in History and Details (FR-HIST-009, FR-DET-008). Firebase Storage (Option B) remains an unconfirmed alternative (OI-03, OI-26). |

**Dependencies**

| ID | Dependency | Risk if unavailable |
|---|---|---|
| D-01 | Internet availability | Generation, customization, regeneration and online Firebase operations fail; the app shall show an error (Section 3.10). |
| D-02 | Availability, quality and limits of the selected AI API. Some AI services have usage limits or need payment (MAD §9). | Generation fails or is limited; the app shall report the problem and offer Try Again. |
| D-03 | Firebase project configuration (`google-services.json`, Authentication enabled, Firestore enabled with security rules) | Login, registration, saving and history do not work. |
| D-04 | Android permissions for Camera and image access | The affected image input method is unavailable. |
| D-05 | Device storage space and Gallery access for local images, download and sharing | Saving, download and sharing fail with a message. |
| D-06 | Third-party libraries: Retrofit or OkHttp, Glide | Required for AI calls and image display. |

**Pending decisions** (not made in this SRS): AI provider and its pricing and limits; image storage approach (app storage or Firebase Storage); minimum Android SDK version; request and response formats; supported image formats and size limits; and the other items in Section 12.


---

# 3. System Features and Functional Requirements

This section specifies the functional requirements of the complete application, grouped into 21 modules. Each module states its purpose, expected behavior, preconditions, uniquely identified requirements, postconditions and alternative or exception flows. The *Source* and *Status* columns are explained in Section 1.7.

## 3.1 Splash Screen and Application Initialization

**Purpose.** Start the application, display the logo and decide whether the user goes to the Home screen or to the Login screen.

**Expected behavior.** `SplashActivity` appears on launch, shows the logo, checks through `AuthManager` whether a user is already logged in and navigates accordingly.

**Preconditions.** The application is installed and launched.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-SPL-001 | The application shall open `SplashActivity` as the first screen on launch. | PWD P1 | D |
| FR-SPL-002 | `SplashActivity` shall display the application logo. | PWD P1 | C |
| FR-SPL-003 | `SplashActivity` shall check whether a user is already logged in, using the authentication state provided through `AuthManager` (Firebase Authentication). | PWD P1 | C |
| FR-SPL-004 | If a user is logged in, the application shall navigate to `HomeActivity`. | PWD P1 | D |
| FR-SPL-005 | If no user is logged in, the application shall navigate to `LoginActivity`. | PWD P1 | D |
| FR-SPL-006 | `SplashActivity` shall be removed from the back stack after navigation so that the Back button does not return to it. | – | P |
| FR-SPL-007 | If the authentication state cannot be determined, the application shall navigate to `LoginActivity` and shall not crash. | – | P |

**Postconditions.** The user is on `HomeActivity` (existing session) or `LoginActivity` (no session).

**Alternative and exception flows.**
- *Alternative:* The user closed the app without logging out → the session persists and `HomeActivity` opens directly (FR-AUTH-015).
- *Exception:* Firebase cannot be reached or the state is unknown → FR-SPL-007. The duration of the splash display is TBD (OI-23).

## 3.2 User Registration and Authentication

**Purpose.** Allow users to create an account, log in, stay logged in and log out so that each user sees only their own designs.

**Expected behavior.** `SignupActivity` collects name, email, password and confirm password. `LoginActivity` collects email and password. Both validate input locally before calling `AuthManager` (`signUp`, `login`, `logout`, `getCurrentUserId`), which wraps `FirebaseAuth`.

**Preconditions.** The device has internet access for the Firebase call; for registration, the email is not already registered.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-AUTH-001 | `SignupActivity` shall provide input fields for name, email, password and confirm password. | PWD P1 | C |
| FR-AUTH-002 | The signup screen shall reject empty fields and show a message identifying the missing input. | PWD P1 | C |
| FR-AUTH-003 | The signup and login screens shall reject an email address with an invalid format and show a message. | PWD P1 | C |
| FR-AUTH-004 | The signup screen shall reject a password shorter than the minimum length and show a message. The minimum length is TBD (OI-07). | PWD P1 | C |
| FR-AUTH-005 | The signup screen shall reject a registration in which confirm password differs from password. | PWD P1 | D |
| FR-AUTH-006 | When validation succeeds, the application shall create the account through `AuthManager.signUp` using Firebase Authentication. | PWD P1; MAD §6 | C |
| FR-AUTH-007 | The name entered at signup shall be retrievable for display on `ProfileFragment`. The storage mechanism for the name is TBD (OI-18). | PWD P1 | D |
| FR-AUTH-008 | If the email already exists, the application shall not create a second account and shall show a message that the email is already registered. | PWD P1 | C |
| FR-AUTH-009 | `LoginActivity` shall provide input fields for email and password. | PWD P1 | C |
| FR-AUTH-010 | The login screen shall reject empty fields and show a message. | PWD P1 | C |
| FR-AUTH-011 | When validation succeeds, the application shall authenticate the user through `AuthManager.login`. | PWD P1 | C |
| FR-AUTH-012 | If the password is incorrect, the application shall show an error message and keep the user on `LoginActivity`. | PWD P1 | C |
| FR-AUTH-013 | If the email is not registered, the application shall show an error message and keep the user on `LoginActivity`. | – | D |
| FR-AUTH-014 | After successful login, and after successful registration, the application shall navigate to `HomeActivity`. | – | P |
| FR-AUTH-015 | The login session shall persist: after the app is closed and reopened, the user shall remain logged in without re-entering credentials. | PWD P1 | C |
| FR-AUTH-016 | `AuthManager.logout` shall end the session and the application shall navigate to `LoginActivity`. | PWD P1 | C |
| FR-AUTH-017 | After logout, pressing Back shall not return to any authenticated screen. | – | P |
| FR-AUTH-018 | `AuthManager.getCurrentUserId` shall return the identifier (uid) of the logged-in user for use by other components, in particular `DesignRepository` and the `Design.userId` attribute. | PWD P1, P4 | C |
| FR-AUTH-019 | While an authentication request is in progress, the screen shall show a progress indicator and shall prevent repeated submission. | PWD P1 | P |
| FR-AUTH-020 | If the authentication request fails because of a network problem, the application shall show a message and shall not crash. | – | D |

**Postconditions.** On success the user is authenticated, the session persists and `getCurrentUserId` returns the user's uid. On logout no user is authenticated.

**Alternative and exception flows.**
- *Alternative:* The user switches between `SignupActivity` and `LoginActivity` (navigation control placement is a UI detail).
- *Exception:* empty field, invalid email, short password, password mismatch, existing email, wrong password, unregistered email, network failure → corresponding message, no navigation, no crash.

## 3.3 Home Screen and Navigation

**Purpose.** Provide the container that connects the main areas of the application.

**Expected behavior.** `HomeActivity` hosts a bottom navigation bar with four tabs: **New Design**, **History**, **Favorites** and **Profile**. The New Design tab opens `NewDesignActivity`; the other tabs show `HistoryFragment`, `FavoritesFragment` and `ProfileFragment`.

**Preconditions.** The user is authenticated.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-NAV-001 | `HomeActivity` shall provide a bottom navigation bar with exactly four tabs: New Design, History, Favorites and Profile. | PWD P1 | C |
| FR-NAV-002 | Selecting the New Design tab shall open `NewDesignActivity`. | PWD P1, P2 | C |
| FR-NAV-003 | Selecting the History tab shall display `HistoryFragment`. | PWD P1, P4 | C |
| FR-NAV-004 | Selecting the Favorites tab shall display `FavoritesFragment`. | PWD P1, P4 | C |
| FR-NAV-005 | Selecting the Profile tab shall display `ProfileFragment`. | PWD P1 | C |
| FR-NAV-006 | Each tab shall be reachable from `HomeActivity` with a single tap. | – | D |
| FR-NAV-007 | Returning from `NewDesignActivity` (Back) shall return the user to `HomeActivity`. | – | P |
| FR-NAV-008 | `HomeActivity` shall visually indicate the selected tab. | – | P |
| FR-NAV-009 | Tab switching shall not require the user to authenticate again. | – | D |

**Postconditions.** The selected area is displayed.

**Alternative and exception flows.** *Alternative:* during development, empty placeholder fragments may stand in for History and Favorites until the final fragments exist (PWD P1 Phase 2). This is a development aid, not a runtime requirement. *Exception:* if the session has ended, the user is routed to `LoginActivity` (FR-AUTH-016).

## 3.4 User Profile

**Purpose.** Show who is logged in and let the user log out.

**Expected behavior.** `ProfileFragment` displays the user's name and email and a Logout button.

**Preconditions.** The user is authenticated and has opened the Profile tab.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-PROF-001 | `ProfileFragment` shall display the logged-in user's name. | PWD P1 | C |
| FR-PROF-002 | `ProfileFragment` shall display the logged-in user's email address. | PWD P1 | C |
| FR-PROF-003 | `ProfileFragment` shall provide a Logout button. | PWD P1 | C |
| FR-PROF-004 | Pressing Logout shall call `AuthManager.logout` and navigate to `LoginActivity` (see FR-AUTH-016). | PWD P1 | C |
| FR-PROF-005 | If the name or email cannot be retrieved, `ProfileFragment` shall remain usable (the Logout button shall still work) and shall not crash. | – | P |

**Postconditions.** After Logout the user is on `LoginActivity` and not authenticated.

**Alternative and exception flows.** *Exception:* name or email unavailable → FR-PROF-005.

## 3.5 Room Image Upload

**Purpose.** Let the user provide the photograph of the room to be redesigned.

**Expected behavior.** `NewDesignActivity` offers **Gallery** and **Camera** buttons. `ImagePickerHelper` opens the chosen source, requests the needed permission, returns the image and shrinks it to about 1024 pixels on its longest side so that it uploads faster. The selected photo is previewed on the screen.

**Preconditions.** The user is authenticated and has opened `NewDesignActivity`.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-UPL-001 | `NewDesignActivity` shall provide a Gallery button and a Camera button. | PWD P2; MAD §4 | C |
| FR-UPL-002 | `ImagePickerHelper` shall let the user select an existing image from the device Gallery. | PWD P2 | C |
| FR-UPL-003 | `ImagePickerHelper` shall let the user capture a new photo with the device Camera. | PWD P2 | C |
| FR-UPL-004 | `ImagePickerHelper` shall request any Android permission required for the chosen method before using it. The set of permissions per Android version is TBD (OI-15). | PWD P2 | C |
| FR-UPL-005 | If a required permission is denied, the application shall show a message, shall not crash and shall allow the user to choose the other method. | – | D |
| FR-UPL-006 | After a photo is selected or captured, `NewDesignActivity` shall display a preview of it. | PWD P2 | C |
| FR-UPL-007 | `ImagePickerHelper` shall resize the photo so that its longest side is approximately 1024 pixels, preserving the aspect ratio. | PWD P2 | C |
| FR-UPL-008 | `ImagePickerHelper` shall only shrink photos; a photo whose longest side is already at or below the target shall not be enlarged. | PWD P2 ("shrinks") | D |
| FR-UPL-009 | A very large photo shall still be accepted, resized and made available for generation without an error. | PWD P2 (test list) | C |
| FR-UPL-010 | If the image cannot be accessed or decoded (for example, the selection is cancelled, the file is unreadable or the URI is invalid), the application shall show a message and shall not crash. | – | D |
| FR-UPL-011 | The user shall be able to replace the selected photo with another before starting generation. | – | D |
| FR-UPL-012 | The Generate action shall be unavailable until a photo, a room type and a design style have been selected. | – | D |
| FR-UPL-013 | The resized photo shall be stored in the application's local storage so that its path can be passed as `originalImagePath` to `AiClient.generate` and as `EXTRA_ORIGINAL_PATH` to `ResultActivity`. | PWD P2, P4 | D |

**Postconditions.** A resized original photo is available in app storage and previewed.

**Alternative and exception flows.**
- *Alternative:* Gallery or Camera route; selecting a different photo replaces the previous one.
- *Exception:* permission denied (FR-UPL-005); cancelled picker or unreadable image (FR-UPL-010).
- Supported input image formats and size limits are TBD (OI-06).

## 3.6 Room Type Selection

**Purpose.** Capture the type of room shown in the photograph.

**Expected behavior.** The user selects one room type on `NewDesignActivity` using a control such as a spinner, chips or buttons (the control is a UI choice, PWD P2).

**Preconditions.** `NewDesignActivity` is open.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-ROOM-001 | `NewDesignActivity` shall offer exactly four room types: **Bedroom**, **Living Room**, **Kitchen** and **Office**. | MAD §4; PWD P2 | C |
| FR-ROOM-002 | The user shall be able to select exactly one room type at a time. | – | D |
| FR-ROOM-003 | The selected room type shall be used by `PromptBuilder` and passed to `ResultActivity` as `EXTRA_ROOM_TYPE`. | PWD P2 | C |
| FR-ROOM-004 | Each of the four room types shall be usable in a complete generation without error. | PWD P2 (test list) | C |

**Postconditions.** One room type is selected and available for prompt building.

**Alternative and exception flows.** *Exception:* Generate pressed with no room type → generation does not start and a message asks the user to select one (FR-UPL-012). The default selection, if any, is TBD.

## 3.7 Interior Design Style Selection

**Purpose.** Capture the interior design style the user wants.

**Expected behavior.** The user selects one style on `NewDesignActivity`.

**Preconditions.** `NewDesignActivity` is open.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-STY-001 | `NewDesignActivity` shall offer exactly four design styles: **Modern**, **Minimalist**, **Luxury** and **Traditional**. | MAD §4; PWD P2 | C |
| FR-STY-002 | The user shall be able to select exactly one style at a time. | – | D |
| FR-STY-003 | The selected style shall be used by `PromptBuilder` and passed to `ResultActivity` as `EXTRA_STYLE`. | PWD P2 | C |
| FR-STY-004 | Each of the four styles shall be usable in a complete generation without error. | PWD P2 (test list) | C |

**Postconditions.** One style is selected and available for prompt building.

**Alternative and exception flows.** *Exception:* Generate pressed with no style → generation does not start and a message asks the user to select one.

## 3.8 Color Selection

**Purpose.** Capture the user's preferred colors for the redesign.

**Expected behavior.** The user chooses preferred colors using color choices on `NewDesignActivity` (spinners, chips or color buttons, PWD P2). The choices are passed to the AI generation process through the prompt.

**Preconditions.** `NewDesignActivity` is open.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-COL-001 | `NewDesignActivity` shall let the user select preferred colors. | MAD §3, §4; PWD P2 | C |
| FR-COL-002 | The selected colors shall be provided to `PromptBuilder` so that they are expressed in the generation prompt. | PWD P2 | C |
| FR-COL-003 | The selected colors shall be passed to `ResultActivity` as `EXTRA_COLORS` and stored in `Design.colors` when the design is saved. | PWD P2, P4 | C |
| FR-COL-004 | The set of available colors, the maximum number of colors that can be selected, and whether color selection is mandatory are TBD (OI-08). No palette is defined by this SRS. | – | P |

**Postconditions.** The color selection is available for prompt building.

**Alternative and exception flows.** *Alternative:* if color selection is optional (TBD), generation proceeds with no color preference and the prompt omits colors.

## 3.9 AI Image Generation

**Purpose.** Produce a redesigned room image from the user's photo and preferences using an AI image-to-image service.

**Expected behavior.** When the user presses Generate on `NewDesignActivity`:

1. `PromptBuilder` turns the room type, style and colors into one clear text prompt that includes the layout-preservation sentence.
2. `AiClient.generate(originalImagePath, prompt, callback)` sends the original photo and the prompt to the AI API through the Retrofit interface `AiApiService`, in the background.
3. A Generating screen or dialog shows a progress bar and a "Please wait" message.
4. On success the returned image is saved in local storage and `ResultActivity` opens with the shared Intent extras. On failure Section 3.10 applies.

**Preconditions.** FR-UPL-012 is satisfied (photo, room type and style selected); the user is authenticated; the device is online; the AI provider has been selected and configured in `ApiConfig`.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-AI-001 | `NewDesignActivity` shall provide a Generate action that starts AI image generation only when FR-UPL-012 is satisfied. | PWD P2 | D |
| FR-AI-002 | `PromptBuilder.build` shall compose a single text prompt from the selected room type, style and colors. For customization it shall also accept the options held in `CustomOptions` (see FR-CUS-005). The exact method signature is TBD. | PWD P2, P3 | C |
| FR-AI-003 | Every prompt shall contain the sentence "Keep the room layout, walls, windows and doors the same." | PWD P2 | C |
| FR-AI-004 | The prompt shall preserve the original room layout, walls, windows and doors as described in FR-AI-003; the AI request shall be image-to-image and shall use the original room photo as its input image. | MAD §6; PWD P2 | C |
| FR-AI-005 | `AiClient.generate(originalImagePath, prompt, callback)` shall submit the original room image and the prompt to the AI API through `AiApiService`. | PWD P2 | C |
| FR-AI-006 | `AiApiService` shall be a Retrofit interface (or OkHttp-based equivalent if OkHttp is chosen). The choice is TBD (OI-30). | MAD §6; PWD P2 | C |
| FR-AI-007 | `AiClient` shall execute the request on a background thread and shall not block the UI thread. | PWD P2 | C |
| FR-AI-008 | While a request is in progress, a Generating screen or dialog shall show a progress bar and a "Please wait" message. | PWD P2 | C |
| FR-AI-009 | `AiClient` shall deliver the returned image or an error to the caller through the callback. | PWD P2 | C |
| FR-AI-010 | After a successful response, the generated image shall be saved in the application's local storage (through `LocalImageStore`). | PWD P2, P4 | C |
| FR-AI-011 | After the generated image is stored, the application shall open `ResultActivity` with the intent extras `EXTRA_ORIGINAL_PATH`, `EXTRA_GENERATED_PATH`, `EXTRA_ROOM_TYPE`, `EXTRA_STYLE`, `EXTRA_COLORS` and `EXTRA_PROMPT`. | PWD P2 | C |
| FR-AI-012 | The Generating screen or dialog shall be dismissed when the request succeeds or fails. | – | D |
| FR-AI-013 | The AI API key shall be read through `ApiConfig`, which obtains it from `local.properties`; the key shall not be hard-coded in committed source files or uploaded to GitHub (enforcing repository hygiene; APK reverse-engineering protection via a backend proxy is an unresolved future consideration, OI-33). | PWD P2, Rules | C |
| FR-AI-014 | The AI provider is **TBD**. It shall be selected after testing two or three image-to-image APIs with the same sample room photos, comparing result quality, whether an input image is accepted, price, usage limits and free access for students, and checking each service's official site for current pricing and limits. | MAD §6; PWD P2 | C |
| FR-AI-015 | `AiClient.generate` and `PromptBuilder.build` shall be reusable by customization (Section 3.13) and regenerate (Section 3.14) without separate implementations. | PWD P2, P3 | C |
| FR-AI-016 | While a request is in progress, the user shall not be able to start a second request for the same screen. | – | D |
| FR-AI-017 | Provider-specific request and response details (endpoint, format, authentication method, image formats and size limits) are TBD and shall be isolated in `AiApiService`, `AiClient` and `ApiConfig` (see NFR-MNT-008). | – | P |

**Postconditions.** On success: the generated image is in app storage and `ResultActivity` is displayed with the six extras. On failure: the user is still on `NewDesignActivity` with selections retained (FR-ERR-009).

**Alternative and exception flows.**
- *Alternative:* the user presses Generate after changing selections, producing a different prompt.
- *Exception:* all failure conditions are specified in Section 3.10.

## 3.10 AI Generation Error Handling

**Purpose.** Ensure that failures of the network or the AI service never crash the application and that the user can recover.

**Expected behavior.** `AiClient` reports an error category through its callback. The calling screen shows a simple message and a **Try Again** button. The same handling applies to initial generation, customization and regeneration.

**Preconditions.** A generation request has been started.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-ERR-001 | If there is no internet connection, the application shall show a message stating that there is no connection. | PWD P2 | C |
| FR-ERR-002 | If the request times out, the application shall show a message stating that the request timed out. The timeout duration is TBD (OI-14). | PWD P2 | C |
| FR-ERR-003 | If the AI API usage limit has been reached, the application shall show a message stating that the usage limit has been reached. | PWD P2; MAD §9 | C |
| FR-ERR-004 | If the AI API returns any other error, the application shall show a generic error message. | – | D |
| FR-ERR-005 | If a response is received but contains no usable image (failed image generation), the application shall treat it as a failure and show a message. | – | D |
| FR-ERR-006 | Each error message shall be accompanied by a **Try Again** button that re-sends the request with the same inputs. | PWD P2 | C |
| FR-ERR-007 | Error messages shall be simple, shall describe the category of failure in plain language and shall not expose the API key or technical stack traces. | PWD P2 | D |
| FR-ERR-008 | No error condition in this section shall cause the application to crash. | PWD P2, P3 | D |
| FR-ERR-009 | After an error, the user's photo, room type, style and colors shall be retained. | – | D |
| FR-ERR-010 | The same error handling shall apply to customization and regenerate on `ResultActivity`; when such a request fails, the existing versions and the currently displayed image shall remain unchanged. | PWD P3 (test list) | C |
| FR-ERR-011 | A failed request shall not add a version to `DesignVersionManager` and shall not leave an incomplete image as a design version. | – | D |
| FR-ERR-012 | The number of automatic retries, if any, is TBD; the minimum required behavior is user-initiated retry. | – | P |

**Postconditions.** The application is in a stable state; the user can retry, change selections or leave.

**Alternative and exception flows.**
- *Alternative:* the user does not retry and navigates back; no design is created.
- *Exception:* the Try Again request fails again → the corresponding message is shown again. Cancelling a request in progress is TBD (OI-22).


## 3.11 Result Screen

**Purpose.** Present the generated design and give access to every action that can be performed on it.

**Expected behavior.** `ResultActivity` receives the six Intent extras, shows the generated image (loaded with Glide) and offers the buttons **Compare**, **Customize**, **Regenerate**, **Undo**, **Redo**, **Save**, **Download** and **Share**. The currently displayed version is always the one returned by `DesignVersionManager.getCurrent()`.

**Preconditions.** A generated image has been stored and `ResultActivity` has been started with `EXTRA_ORIGINAL_PATH`, `EXTRA_GENERATED_PATH`, `EXTRA_ROOM_TYPE`, `EXTRA_STYLE`, `EXTRA_COLORS` and `EXTRA_PROMPT`.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-RES-001 | `ResultActivity` shall receive the six Intent extras defined in Section 6.5 using the names defined in `Constants`. | PWD P2, P3 | C |
| FR-RES-002 | `ResultActivity` shall display the generated image using Glide. | PWD P3 | C |
| FR-RES-003 | `ResultActivity` shall provide the buttons Compare, Customize, Regenerate, Undo, Redo, Save, Download and Share. | PWD P3 | C |
| FR-RES-004 | Pressing Compare shall show the original and generated images together in `BeforeAfterView` (Section 3.12). | PWD P3 | C |
| FR-RES-005 | `ResultActivity` shall be able to display the original photo (from `EXTRA_ORIGINAL_PATH`) where required for comparison. | MAD §4; PWD P3 | C |
| FR-RES-006 | Pressing Customize shall open `CustomizeBottomSheet` (Section 3.13). | PWD P3 | C |
| FR-RES-007 | Pressing Regenerate shall start the regenerate operation (Section 3.14). | PWD P3 | C |
| FR-RES-008 | Pressing Undo or Redo shall change the displayed version as specified in Section 3.15. | PWD P3 | C |
| FR-RES-009 | Pressing Save shall save the displayed version as a `Design` through the save method provided by `DesignRepository` (Section 3.16). | PWD P3, P4 | C |
| FR-RES-010 | Pressing Download shall save the displayed generated image to the device Gallery (Section 3.20). | PWD P3, P4 | C |
| FR-RES-011 | Pressing Share shall share the displayed generated image through other applications (Section 3.21). | PWD P3, P4 | C |
| FR-RES-012 | On first display, `ResultActivity` shall register the image from `EXTRA_GENERATED_PATH` as the first version in `DesignVersionManager`. | PWD P3 | D |
| FR-RES-013 | During customization or regeneration, `ResultActivity` shall show a loading indicator and shall prevent a second concurrent generation request. | PWD P2, P3 | D |
| FR-RES-014 | Rotating the device shall not lose the result: the displayed version, the version list and the current index shall be retained. | PWD P3 (test list) | C |
| FR-RES-015 | A design that the user has not saved shall not appear in History or Favorites. | – | D |
| FR-RES-016 | Whether the application asks the user to confirm leaving `ResultActivity` with an unsaved design is TBD (OI-12). | – | P |

**Postconditions.** The user sees the current version and may perform any of the actions.

**Alternative and exception flows.**
- *Alternative:* the user leaves without saving (discard, FR-RES-015) or saves before leaving (Section 3.16).
- *Exception:* generated image file missing or unreadable → a message is shown, no crash. Errors in customization or regeneration follow Section 3.10.

## 3.12 Before-and-After Comparison

**Purpose.** Let the user visually compare the original room with the redesigned room.

**Expected behavior.** `BeforeAfterView` is a reusable custom view that shows two images with a draggable slider. It exposes `setImages(original, generated)`. It is created in the Part 1 deliverables and reused on `ResultActivity` and `DesignDetailActivity`. The proposal mentions a slider or a side-by-side view; the work division specifies the slider component.

**Preconditions.** An original image and a generated image are available.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-CMP-001 | The application shall provide a reusable custom view named `BeforeAfterView`. | PWD P1 | C |
| FR-CMP-002 | `BeforeAfterView` shall show an original image and a generated image together with a slider that the user moves to reveal more or less of each image. | MAD §4; PWD P1 | C |
| FR-CMP-003 | `BeforeAfterView` shall provide the method `setImages(original, generated)` to set both images. The parameter types are TBD (OI-25). | PWD P1 | C |
| FR-CMP-004 | The slider shall be movable fully to the left and fully to the right without error. | PWD P1 (test list) | C |
| FR-CMP-005 | `BeforeAfterView` shall be used on `ResultActivity` for the Compare function. | PWD P1, P3 | C |
| FR-CMP-006 | `BeforeAfterView` shall be used on `DesignDetailActivity` to show a saved design's before-and-after. | PWD P4 | C |
| FR-CMP-007 | When the displayed version changes (generation, undo, redo), the comparison shall use the newly displayed generated image. | – | D |
| FR-CMP-008 | The two images shall be shown at the same size and position so that the slider reveals corresponding regions. | – | D |
| FR-CMP-009 | The slider shall respond to touch dragging. | – | D |

**Postconditions.** The user has compared the original and generated images; no data is changed.

**Alternative and exception flows.** *Exception:* if either image cannot be loaded, the view shall not crash and a message or placeholder is shown.

## 3.13 Interior Design Customization

**Purpose.** Let the user change specific design elements and obtain a new redesign that follows those choices.

**Expected behavior.** `CustomizeBottomSheet` (the work division allows "bottom sheet or screen"; this SRS uses the name `CustomizeBottomSheet`) presents choices across the six confirmed customization categories: **wall color**, **furniture style**, **curtains**, **lighting**, **carpet/flooring**, and **decorations** (with plants and paintings provided as sub-options under decorations, per the Work Division). The choices are held in `CustomOptions`. On **Generate**, `PromptBuilder` adds the options to the prompt and `AiClient.generate` is called with the **original image** (`EXTRA_ORIGINAL_PATH`). The result is a **new full redesigned image**, not an edit of a single object (MAD §9).

**Preconditions.** `ResultActivity` is displayed; the device is online.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-CUS-001 | `CustomizeBottomSheet` shall be available from the Customize button on `ResultActivity`. | PWD P3 | C |
| FR-CUS-002 | `CustomizeBottomSheet` shall offer choices across the six confirmed customization categories: **wall color**, **furniture style**, **curtains**, **lighting**, **carpet/flooring**, and **decorations** (with plants and paintings as sub-options under decorations). | MAD §4; PWD P3 | C |
| FR-CUS-003 | The user shall be able to select any combination of options across the six customization categories. | PWD P3 (test list) | D |
| FR-CUS-004 | The chosen options shall be held in a `CustomOptions` model object. | PWD P3 | C |
| FR-CUS-005 | On Generate, the application shall pass the original room type, style, colors and the `CustomOptions` to `PromptBuilder.build` to obtain the new prompt, which shall still contain the sentence required by FR-AI-003. | PWD P2, P3 | C |
| FR-CUS-006 | The application shall then call `AiClient.generate` with the path of the **original image** (`EXTRA_ORIGINAL_PATH`) and the new prompt. | PWD P3 | C |
| FR-CUS-007 | The application shall never use a previously generated image as the input image of a customization request. | PWD P3 | C |
| FR-CUS-008 | The result of a customization shall be a new full redesigned image generated from the selected options; the application shall not claim to edit only one object of the room. | MAD §4, §9; PWD P3 | C |
| FR-CUS-009 | A successful customization shall be stored in local storage, added to `DesignVersionManager` through `addVersion()` and displayed as the current version. | PWD P3 | C |
| FR-CUS-010 | Customization shall not modify or delete the original image or any earlier design version in the session. | PWD P3 (derived) | D |
| FR-CUS-011 | A loading indicator shall be shown during customization and errors shall be handled as specified in Section 3.10. | PWD P3 (test list) | C |
| FR-CUS-012 | Dismissing `CustomizeBottomSheet` without pressing Generate shall leave the current version and version list unchanged. | – | D |
| FR-CUS-013 | The prompt used for the new version shall be the prompt associated with that version and shall be stored in `Design.prompt` if that version is saved. | PWD P4 | D |
| FR-CUS-014 | The specific option values within each category, and whether previously selected options are retained when the sheet is reopened, are TBD (OI-09, OI-20). | – | P |

**Postconditions.** A new version exists and is displayed; the original photo and earlier versions are unchanged.

**Alternative and exception flows.**
- *Alternative:* the user customizes repeatedly; each request is built from the original photo and the selections in effect at that time.
- *Exception:* no internet, timeout, API limit or API error → FR-ERR-010.

## 3.14 Regenerate Design

**Purpose.** Obtain another design from the same photo and the same choices.

**Expected behavior.** Regenerate calls the AI service again with the original photo and the selections in effect (assumption A-04). Because AI results vary, a different image may appear.

**Preconditions.** `ResultActivity` is displayed; the device is online.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-REG-001 | Pressing Regenerate shall call `AiClient.generate` with the original photo path and the prompt (room type, style, colors and any applied customization options) currently in effect. | MAD §4; PWD P3 | C |
| FR-REG-002 | The input image of a regenerate request shall be the original photo and never a previously generated image. | PWD P3 | D |
| FR-REG-003 | A successful regenerate shall store the new image locally, add it through `addVersion()` and display it as the current version. | PWD P3 | D |
| FR-REG-004 | A loading indicator shall be shown during regeneration and errors shall be handled as specified in Section 3.10. | PWD P3 | C |
| FR-REG-005 | The application shall not guarantee that a regenerated image differs from the previous one, but a different image shall be able to appear. | PWD P3 (test list) | C |
| FR-REG-006 | Regenerate shall not alter the original photo, the selections or earlier versions. | – | D |

**Postconditions.** A new version is the current version; earlier versions remain available through Undo.

**Alternative and exception flows.** *Exception:* failure → FR-ERR-010. Whether the prompt is varied between regenerations is TBD (OI-21).

## 3.15 Undo and Redo

**Purpose.** Let the user move back and forth between the designs generated in the current result session.

**Expected behavior.** `DesignVersionManager` keeps an `ArrayList` of generated versions and a `currentIndex`. Every new generated image is added. Undo and Redo move the index and update the screen. The buttons are disabled when the action is not possible.

**Preconditions.** `ResultActivity` is displayed with at least one version.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-UR-001 | `DesignVersionManager` shall maintain an ordered list (`ArrayList`) of generated design versions and a current version index (`currentIndex`). | PWD P3 | C |
| FR-UR-002 | `addVersion()` shall append a new generated version to the list and make it the current version. It shall be called for the first generated image, every successful customization and every successful regeneration. | PWD P3 | C |
| FR-UR-003 | `undo()` shall move the current index to the previous version when `canUndo()` is true. | PWD P3 | C |
| FR-UR-004 | `redo()` shall move the current index to the next version when `canRedo()` is true. | PWD P3 | C |
| FR-UR-005 | `canUndo()` shall return false when the current version is the first version; otherwise true. | PWD P3 | C |
| FR-UR-006 | `canRedo()` shall return false when the current version is the last version; otherwise true. | PWD P3 | C |
| FR-UR-007 | `getCurrent()` shall return the version at the current index. | PWD P3 | C |
| FR-UR-008 | The Undo button shall be disabled when `canUndo()` is false and the Redo button shall be disabled when `canRedo()` is false. | PWD P3 | C |
| FR-UR-009 | After Undo, Redo or `addVersion()`, `ResultActivity` shall display the version returned by `getCurrent()` and update the button states. | PWD P3 | C |
| FR-UR-010 | Undo and Redo shall be usable repeatedly, including at the first and last version, without error. | PWD P3 (test list) | C |
| FR-UR-011 | Undo and Redo shall not send any request to the AI service. | – | D |
| FR-UR-012 | The version list is limited to the current session and is not persisted in Firestore. | MAD §4 | D |
| FR-UR-013 | Each version shall be associable with its generated image path and the prompt used to create it. The element type of the list is TBD. | PWD P3, P4 | P |
| FR-UR-014 | The behavior of `addVersion()` when the current index is not the last version (whether later versions are kept or discarded) is TBD (OI-10). | – | P |

**Postconditions.** The displayed version equals `getCurrent()`.

**Alternative and exception flows.** *Alternative:* Undo at the first version or Redo at the last version is not possible because the buttons are disabled. *Exception:* the version's image file is missing → message, no crash.

## 3.16 Save Design

**Purpose.** Persist a finished design for the logged-in user so it can be reopened later.

**Expected behavior.** On Save, the application builds a `Design` from the displayed version and the extras, and `DesignRepository.saveDesign` writes it to Firestore under the logged-in user at `users/{uid}/designs/{designId}`. The image files stay in the application's persistent internal storage (`LocalImageStore`) and only their local file paths are stored in Firestore (unless Firebase Storage is adopted, OI-03).
*Storage Clarification:* Storing local file paths in Firestore does not upload or store image files in the cloud. Persistent internal files are unaffected by routine cache clearing, but are permanently removed if the user clears application data or uninstalls the application, and cannot be resolved when accessing from another device (OI-26).
*Version Persistence Decision (OI-32):* The baseline architecture saves the single currently displayed generated image. The original proposal promises opening customized versions in history; whether each customized version is saved separately in Firestore, whether History displays only the saved final version, and whether customized versions can be reopened after application restart remain unresolved decisions (OI-32).

**Preconditions.** The user is authenticated; a version is displayed on `ResultActivity`.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-SAVE-001 | Pressing Save shall call `DesignRepository.saveDesign` with a `Design` representing the currently displayed version. | PWD P3, P4 | C |
| FR-SAVE-002 | The saved `Design` shall contain `id`, `userId`, `originalImagePath`, `generatedImagePath`, `roomType`, `style`, `colors`, `prompt`, `isFavorite` and `createdAt` as defined in Section 6.2. | PWD P4 | C |
| FR-SAVE-003 | `userId` shall be the value returned by `AuthManager.getCurrentUserId`. | PWD P1, P4 | C |
| FR-SAVE-004 | The design shall be written to the Firestore path `users/{uid}/designs/{designId}`, where `uid` is the logged-in user's identifier. | PWD P4 | C |
| FR-SAVE-005 | `generatedImagePath` shall be the local path of the displayed generated image and `originalImagePath` shall be the local path of the original image. | PWD P3, P4 (derived) | D |
| FR-SAVE-006 | Image files shall remain in app storage (via `LocalImageStore`) and only their local paths shall be stored in Firestore, unless Firebase Storage is adopted. Storing file paths in Firestore does not upload or store image files in the cloud; local image files will become unavailable if app data is cleared, the app is uninstalled, or the account is accessed on another device (OI-03, OI-26). | PWD P4; MAD §6 | C |
| FR-SAVE-007 | A newly saved design shall have `isFavorite` set to false. | – | P |
| FR-SAVE-008 | `createdAt` shall record the creation time of the design so that History can order designs newest first. | PWD P4 | D |
| FR-SAVE-009 | On success the application shall confirm that the design was saved; on failure it shall show a message and shall not crash. | – | D |
| FR-SAVE-010 | A design saved by a user shall remain available after the application is closed and reopened (see FR-HIST-001). | PWD P4 (test list) | C |
| FR-SAVE-011 | Pressing Save repeatedly shall not create unintended duplicate records. Whether each customized version is saved separately in Firestore or whether History displays only the saved final version is an unresolved decision (OI-32). | – | P |

**Postconditions.** A `Design` document exists under the user's path and appears in History.

**Alternative and exception flows.** *Exception:* Firestore write fails (no connection, permission error) → FR-SAVE-009. Offline Firestore behavior is TBD (OI-28).

## 3.17 Design History

**Purpose.** Let the user reopen designs saved earlier.

**Expected behavior.** `HistoryFragment` shows the user's saved designs in a list or grid (RecyclerView with `DesignAdapter`, images loaded by Glide), newest first. Selecting an item opens `DesignDetailActivity`.
*Baseline Architecture & Unresolved Decision (OI-32):* The baseline architecture presents saved designs corresponding to the single `generatedImagePath` in each `Design` document. Reconciling this with the proposal's promise of opening customized versions in history (whether each customized version is saved separately, whether History displays only the saved final version, and whether customized versions can be reopened after the application restarts) remains an unresolved decision (OI-32).
*Missing Image Handling:* If backing local image files cannot be found (e.g. after the user clears app data, reinstalls the app, or logs in from another device), `HistoryFragment` shall display a placeholder graphic and shall not crash (FR-HIST-009).

**Preconditions.** The user is authenticated and has opened the History tab.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-HIST-001 | `HistoryFragment` shall display all designs saved by the logged-in user as a list or grid. | MAD §4; PWD P4 | C |
| FR-HIST-002 | Designs shall be retrieved through `DesignRepository.getUserDesigns` for the logged-in user only. | PWD P4 | C |
| FR-HIST-003 | Designs shall be shown newest first, ordered by `createdAt`. | PWD P4 | C |
| FR-HIST-004 | `DesignAdapter` (a RecyclerView adapter) shall present each design using Glide to load its image. | PWD P4 | C |
| FR-HIST-005 | Selecting a design shall open `DesignDetailActivity` for that design. | PWD P4; MAD §4 | C |
| FR-HIST-006 | When the user has no saved designs, `HistoryFragment` shall show an empty-state message such as "No designs yet". | PWD P4 | C |
| FR-HIST-007 | If loading designs fails, `HistoryFragment` shall show a message and shall not crash. | – | D |
| FR-HIST-008 | After a design is saved, deleted or its favorite state changes, `HistoryFragment` shall reflect the change when the user returns to it. | PWD P4 (test list) | D |
| FR-HIST-009 | If a design's image file cannot be found in local storage (e.g. after application data is cleared, the app is reinstalled, or the design is viewed on a different device), `HistoryFragment` shall display a placeholder image and shall not crash. | PWD P4 (derived) | D |
| FR-HIST-010 | The information shown on each history item beyond its image is TBD. | – | P |

**Postconditions.** The user sees only their own designs.

**Alternative and exception flows.** *Alternative:* empty history → FR-HIST-006. *Exception:* load failure → FR-HIST-007.

## 3.18 Favorites

**Purpose.** Let the user mark preferred designs and view only those.

**Expected behavior.** On `DesignDetailActivity` the user marks or unmarks a design as favorite, which updates `Design.isFavorite` through `DesignRepository.setFavorite`. `FavoritesFragment` shows only the user's designs where `isFavorite` is true.

**Preconditions.** The user is authenticated and the design is saved.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-FAV-001 | `DesignDetailActivity` shall provide a control to mark a design as favorite, which shall call `DesignRepository.setFavorite` with true. | PWD P4 | C |
| FR-FAV-002 | `DesignDetailActivity` shall allow the user to remove a design from favorites, which shall call `DesignRepository.setFavorite` with false. | PWD P4 (test list) | C |
| FR-FAV-003 | `FavoritesFragment` shall display only the logged-in user's designs whose `isFavorite` is true. | MAD §4; PWD P4 | C |
| FR-FAV-004 | The favorite control shall show the design's current favorite state. | – | D |
| FR-FAV-005 | When the user has no favorites, `FavoritesFragment` shall show an empty-state message. | PWD P4 | C |
| FR-FAV-006 | A design marked or unmarked as favorite shall appear in or disappear from `FavoritesFragment` when the user returns to it, and the favorite state shall persist after the app is restarted. | PWD P4 (test list) | C |
| FR-FAV-007 | If updating the favorite state fails, the application shall show a message, shall not crash and shall keep the displayed state consistent with the stored state. | – | D |
| FR-FAV-008 | Selecting a design in `FavoritesFragment` shall open `DesignDetailActivity`. | – | D |

**Postconditions.** `isFavorite` in Firestore matches the user's last successful action.

**Alternative and exception flows.** *Exception:* update failure → FR-FAV-007.

## 3.19 Design Details

**Purpose.** Show one saved design and offer actions on it.

**Expected behavior.** `DesignDetailActivity` opens one saved design with before-and-after, favorite, delete, download and share.

**Preconditions.** The user selected a design from History or Favorites.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-DET-001 | `DesignDetailActivity` shall display the saved design's original image and generated image using `BeforeAfterView`. | PWD P4 | C |
| FR-DET-002 | `DesignDetailActivity` shall display the design metadata: room type, style, colors and creation date. Display of the prompt is TBD. | PWD P4 | D |
| FR-DET-003 | `DesignDetailActivity` shall provide a favorite control (FR-FAV-001, FR-FAV-002). | PWD P4 | C |
| FR-DET-004 | `DesignDetailActivity` shall provide a Delete button that calls `DesignRepository.deleteDesign` for the displayed design. | PWD P4 | C |
| FR-DET-005 | After a successful delete, the design shall disappear from History and Favorites and the application shall return to the previous list. | PWD P4 (test list) | C |
| FR-DET-006 | `DesignDetailActivity` shall provide a Download button (Section 3.20) and a Share button (Section 3.21). | PWD P4 | C |
| FR-DET-007 | If deleting fails, the application shall show a message, shall not crash and the design shall remain in the lists. | – | D |
| FR-DET-008 | If the image files cannot be loaded from local storage (e.g. after app data is cleared or on a different device), `DesignDetailActivity` shall show a placeholder graphic and shall not crash. | – | P |
| FR-DET-009 | Whether a delete confirmation is requested, and whether local image files are removed when a design is deleted, are TBD (OI-13). | – | P |
| FR-DET-010 | The way the selected design is passed to `DesignDetailActivity` (for example by design identifier) is TBD (OI-17). | – | P |

**Postconditions.** The design is displayed, or has been deleted.

**Alternative and exception flows.** *Exception:* FR-DET-007, FR-DET-008.

## 3.20 Download Design

**Purpose.** Let the user keep the final generated image in the phone Gallery.

**Expected behavior.** The Download button on `ResultActivity` and `DesignDetailActivity` calls `LocalImageStore`, which copies the final generated image into the device Gallery using Android **MediaStore**.

**Preconditions.** A generated image file exists in local storage.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-DL-001 | `ResultActivity` and `DesignDetailActivity` shall provide a Download button. | PWD P3, P4 | C |
| FR-DL-002 | Pressing Download shall copy the generated image into the phone Gallery using Android MediaStore, through `LocalImageStore`. | MAD §4; PWD P4 | C |
| FR-DL-003 | On `ResultActivity`, the downloaded image shall be the currently displayed version (`getCurrent()`). | – | D |
| FR-DL-004 | The downloaded image shall be visible in the phone Gallery. | PWD P4 (test list) | C |
| FR-DL-005 | The application shall confirm a successful download and show a message if it fails, without crashing. | – | D |
| FR-DL-006 | Download shall not alter the copy kept in app storage. | – | D |
| FR-DL-007 | Download shall be available whether or not the design has been saved. | PWD P3 | D |
| FR-DL-008 | The file name, Gallery folder, image format and any storage permission needed for different Android versions are TBD (OI-15, OI-16). | – | P |

**Postconditions.** A copy of the generated image exists in the Gallery.

**Alternative and exception flows.** *Exception:* permission denied, storage full or file missing → FR-DL-005.

## 3.21 Share Design

**Purpose.** Let the user send the final generated image to other applications.

**Expected behavior.** `ShareHelper` shares an image through other apps using a **FileProvider** content URI and an **ACTION_SEND** intent.

**Preconditions.** A generated image file exists in local storage.

| ID | Requirement | Source | Status |
|---|---|---|---|
| FR-SH-001 | `ResultActivity` and `DesignDetailActivity` shall provide a Share button. | PWD P3, P4 | C |
| FR-SH-002 | Pressing Share shall call `ShareHelper`, which shall share the image through a FileProvider and an `ACTION_SEND` intent. | MAD §4; PWD P4 | C |
| FR-SH-003 | The shared image on `ResultActivity` shall be the currently displayed version (`getCurrent()`). | – | D |
| FR-SH-004 | The system shall present the compatible applications installed on the device (for example, WhatsApp or email) for the user to choose from. | PWD P4 (test list) | C |
| FR-SH-005 | The target application shall be given read access to the image for the sharing action. | – | P |
| FR-SH-006 | If the image is missing or no compatible application is available, the application shall show a message and shall not crash. | – | D |
| FR-SH-007 | Share shall be available whether or not the design has been saved. | PWD P3 | D |
| FR-SH-008 | The FileProvider shall be configured in the application so that only application-controlled image files are exposed. | – | P |

**Postconditions.** The selected application has received the image, or the user cancelled the share.

**Alternative and exception flows.** *Alternative:* the user cancels the chooser. *Exception:* FR-SH-006.


---

# 4. External Interface Requirements

## 4.1 User Interface Requirements

The user interface is built with XML layouts, with application-wide colors, themes and button and text styles defined in `colors.xml`, `themes.xml` and style files (PWD P1).

### 4.1.1 General UI Requirements

| ID | Requirement | Source | Status |
|---|---|---|---|
| IR-UI-001 | All screens shall use the shared application theme (colors, spacing, button styles, text styles and icons) so that the application looks consistent. | PWD P1 | C |
| IR-UI-002 | A reusable loading spinner style shall be defined and used wherever a loading indicator is needed. | PWD P1 | C |
| IR-UI-003 | The screens listed in Section 4.1.2 shall be provided. | PWD P1–P4 | C |
| IR-UI-004 | Screens that can be empty (History, Favorites) shall show an empty-state message. | PWD P4 | C |
| IR-UI-005 | Operations that wait for the network (login, registration, generation, customization, regeneration, saving) shall show a loading indication. | PWD P1, P2 | D |
| IR-UI-006 | Buttons that cannot currently be used (Undo, Redo, Generate before selections are complete) shall appear disabled. | PWD P3 | D |

### 4.1.2 Screen Inventory

| Screen ID | Screen Name | Purpose | Main UI Components | Related Functional Requirements |
|---|---|---|---|---|
| SCR-01 | `SplashActivity` | Show the logo and route the user by login status | App logo | FR-SPL-001 to FR-SPL-007 |
| SCR-02 | `SignupActivity` | Register a new account | Name, email, password and confirm password fields; Sign Up button; link to Login; progress indicator; error messages | FR-AUTH-001 to FR-AUTH-008, FR-AUTH-014, FR-AUTH-019, FR-AUTH-020 |
| SCR-03 | `LoginActivity` | Authenticate an existing user | Email and password fields; Login button; link to Sign Up; progress indicator; error messages | FR-AUTH-009 to FR-AUTH-013, FR-AUTH-019, FR-AUTH-020 |
| SCR-04 | `HomeActivity` | Container for the main areas | Bottom navigation bar (New Design, History, Favorites, Profile); fragment container | FR-NAV-001 to FR-NAV-009 |
| SCR-05 | `ProfileFragment` | Show account information and log out | Name text, email text, Logout button | FR-PROF-001 to FR-PROF-005, FR-AUTH-016 |
| SCR-06 | `NewDesignActivity` | Choose a photo and design preferences and start generation | Gallery and Camera buttons; photo preview; room type selector; style selector; color selector; Generate button | FR-UPL-001 to FR-UPL-013, FR-ROOM-001 to FR-ROOM-004, FR-STY-001 to FR-STY-004, FR-COL-001 to FR-COL-004, FR-AI-001 |
| SCR-07 | Generating screen/dialog | Show that the AI is working | Progress bar; "Please wait" message | FR-AI-008, FR-AI-012, FR-RES-013 |
| SCR-08 | Error message with Try Again (on SCR-06 or SCR-09) | Report generation failure and allow retry | Error message; Try Again button | FR-ERR-001 to FR-ERR-012 |
| SCR-09 | `ResultActivity` | Show the generated design and all design actions | Generated image; `BeforeAfterView` (Compare); buttons Compare, Customize, Regenerate, Undo, Redo, Save, Download, Share; loading indicator | FR-RES-001 to FR-RES-016, FR-REG-001 to FR-REG-006, FR-UR-001 to FR-UR-014, FR-SAVE-001 to FR-SAVE-011 |
| SCR-10 | `CustomizeBottomSheet` | Choose customization options | Controls for the six customization categories: wall color, furniture style, curtains, lighting, carpet/flooring, and decorations (plants, paintings sub-options); Generate button | FR-CUS-001 to FR-CUS-014 |
| SCR-11 | `HistoryFragment` | List saved designs, newest first | RecyclerView (list or grid) with `DesignAdapter`; empty-state message | FR-HIST-001 to FR-HIST-010 |
| SCR-12 | `FavoritesFragment` | List favorite designs | RecyclerView with `DesignAdapter`; empty-state message | FR-FAV-003, FR-FAV-005, FR-FAV-006, FR-FAV-008 |
| SCR-13 | `DesignDetailActivity` | Show one saved design and its actions | `BeforeAfterView`; design metadata; favorite control; Delete, Download and Share buttons | FR-DET-001 to FR-DET-010, FR-FAV-001, FR-FAV-002, FR-CMP-006, FR-DL-001 to FR-DL-008, FR-SH-001 to FR-SH-008 |

Screens are drawn on paper or in Figma before implementation (PWD P3 Phase 2; MAD §6). Wireframes are not part of this SRS.

## 4.2 Hardware Interface Requirements

| ID | Requirement | Source | Status |
|---|---|---|---|
| IR-HW-001 | **Camera:** the application shall use the device Camera to capture a room photo when the user chooses Camera. | MAD §4; PWD P2 | C |
| IR-HW-002 | **Device storage:** the application shall store the original photo and generated images in the application's local storage, and shall write a downloaded copy into the Gallery storage area. | PWD P2, P4 | C |
| IR-HW-003 | **Display:** the application shall display photographs, generated images and the comparison slider on the device screen. Supported screen sizes and densities are TBD. | – | D |
| IR-HW-004 | **Touchscreen:** all interaction (taps, scrolling lists, dragging the comparison slider, bottom sheet interaction) shall be possible by touch. | PWD P1 | D |
| IR-HW-005 | On a device without a usable Camera, the Gallery method shall remain available. | – | P |

## 4.3 Software Interface Requirements

| ID | Interface | Requirement | Source | Status |
|---|---|---|---|---|
| IR-SW-001 | Firebase Authentication | The application shall use Firebase Authentication through `AuthManager` for sign up, login, logout and current user identification. | MAD §6; PWD P1 | C |
| IR-SW-002 | Cloud Firestore | The application shall use Cloud Firestore through `DesignRepository` (`saveDesign`, `getUserDesigns`, `setFavorite`, `deleteDesign`) to store design details under `users/{uid}/designs/{designId}`, protected by security rules that limit each user to their own designs. | MAD §6; PWD P4 | C |
| IR-SW-003 | AI image-generation API | The application shall send the original photo and prompt to the selected image-to-image AI API through `AiApiService` and `AiClient` and receive a generated image or an error. The provider is TBD. | MAD §6; PWD P2 | C |
| IR-SW-004 | Android MediaStore | `LocalImageStore` shall use MediaStore to copy the final image to the phone Gallery. | PWD P4 | C |
| IR-SW-005 | Android FileProvider | `ShareHelper` shall use FileProvider with `ACTION_SEND` to share an image with other applications. | PWD P4 | C |
| IR-SW-006 | Android Gallery and Camera | `ImagePickerHelper` shall use the Android Gallery and Camera interfaces to obtain a photo, including the necessary permission requests. | PWD P2 | C |
| IR-SW-007 | Glide | The application shall use Glide to display images, including in `DesignAdapter`. | MAD §6; PWD P3, P4 | C |
| IR-SW-008 | Retrofit or OkHttp | The AI call shall be implemented with Retrofit (`AiApiService`) or OkHttp. The choice is TBD. | MAD §6; PWD P2 | C |
| IR-SW-009 | Firebase Storage (conditional) | Firebase Storage shall be used for images only if the team decides it is available and adopts it for the project (OI-03). It is not a confirmed interface. | MAD §6; PWD P4 | C |

## 4.4 Communication Interface Requirements

| ID | Requirement | Source | Status |
|---|---|---|---|
| IR-COM-001 | The application shall use internet communication for Firebase Authentication, Cloud Firestore and the AI API. The application is not required to generate designs offline. | MAD §6 | C |
| IR-COM-002 | Communication with the selected AI service and with Firebase shall use HTTPS wherever the service supports or requires it. | – | P |
| IR-COM-003 | Each AI request shall carry the original room image and the prompt; each AI response shall deliver either the generated image or an error. The endpoint, authentication method, request format, response format and JSON schema are provider-specific and TBD (OI-05). | PWD P2 | D |
| IR-COM-004 | AI requests shall be made asynchronously (see FR-AI-007). | PWD P2 | C |
| IR-COM-005 | Network, timeout, usage-limit and API errors shall be handled as specified in Section 3.10. | PWD P2 | C |
| IR-COM-006 | A request timeout shall be configured on the HTTP client. Its duration is TBD (OI-14). | PWD P2 | D |

---

# 5. Non-Functional Requirements

Each requirement has a unique ID, a verification method and its source. No numerical performance guarantee is invented, because the source documents state that generation time depends on internet speed and the AI service (MAD §9).

## 5.1 Performance

| ID | Requirement | Verification Method | Source | Status |
|---|---|---|---|---|
| NFR-PERF-001 | Photos shall be resized (longest side about 1024 pixels) before being sent to the AI service so that uploading is faster. | Test: upload a very large photo and inspect the resized file dimensions; Inspection of `ImagePickerHelper`. | PWD P2 | C |
| NFR-PERF-002 | AI requests shall run on a background thread. | Inspection of `AiClient`; Test: the UI stays responsive during generation. | PWD P2 | C |
| NFR-PERF-003 | A loading indicator shall be displayed for every AI operation (generation, customization, regeneration). | Demonstration. | PWD P2, P3 | C |
| NFR-PERF-004 | Images shall be displayed with Glide, including in History and Favorites lists, to load and show images efficiently. | Inspection of `DesignAdapter` and screens. | MAD §6; PWD P4 | C |
| NFR-PERF-005 | Network access, image decoding and resizing, and file copying shall not block the UI thread. | Inspection; Test on a real phone. | PWD P2 | D |

## 5.2 Security

| ID | Requirement | Verification Method | Source | Status |
|---|---|---|---|---|
| NFR-SEC-001 | User authentication shall be performed by Firebase Authentication; the application shall not implement its own password storage. | Inspection of `AuthManager`. | MAD §6; PWD P1 | D |
| NFR-SEC-002 | Designs shall be stored under the owner's path `users/{uid}/designs/{designId}` and Firestore security rules shall allow each user to read and write only their own designs. | Inspection of rules; Test with two accounts. | PWD P4 | C |
| NFR-SEC-003 | Firestore security rules shall deny access to unauthenticated requests. | Test: attempt access without login. | PWD P4 | D |
| NFR-SEC-004 | The AI API key shall be stored in `local.properties` and read through `ApiConfig`, and shall not be present in the GitHub repository (ensuring repository hygiene). Reverse-engineering protection via a backend proxy is an architectural consideration for future release (OI-33). | Inspection of repository and history. | PWD P2, Rules | C |
| NFR-SEC-005 | No other secret shall be uploaded to a public repository. Whether `google-services.json` is committed is TBD (OI-24). | Inspection of repository. | PWD Rules | C |
| NFR-SEC-006 | Password fields shall mask the typed characters. | Demonstration. | – | P |
| NFR-SEC-007 | User images shall be kept in the application's local storage and shall leave it only through the user-initiated actions Generate (to the AI service), Download (to the Gallery) and Share (to another application). | Inspection; Analysis. | PWD P4 | D |
| NFR-SEC-008 | Communication with external services shall use HTTPS where supported (IR-COM-002). | Inspection. | – | P |

## 5.3 Reliability

| ID | Requirement | Verification Method | Source | Status |
|---|---|---|---|---|
| NFR-REL-001 | The application shall handle no internet, timeout, API usage limit, API errors and failed image generation without crashing, for generation, customization and regeneration. | Test: disable internet during each operation; simulate error responses. | PWD P2, P3 | C |
| NFR-REL-002 | A failed request shall leave the version list, the displayed image and the user's selections unchanged. | Test. | PWD P3 | D |
| NFR-REL-003 | Rotating the device on `ResultActivity` shall not lose the result. | Test: rotate during result display and after several undo/redo steps. | PWD P3 | C |
| NFR-REL-004 | If Firebase (Authentication or Firestore) is unavailable, the application shall display a message and shall not crash. | Test: block network during login and save. | – | D |
| NFR-REL-005 | A denied permission, a cancelled picker or a missing or unreadable image file shall not crash the application. | Test. | PWD P2 | D |
| NFR-REL-006 | Try Again shall allow recovery from a failed request without restarting the application. | Test. | PWD P2 | C |

## 5.4 Usability

| ID | Requirement | Verification Method | Source | Status |
|---|---|---|---|---|
| NFR-USA-001 | Each of the four main areas (New Design, History, Favorites, Profile) shall be reachable with one tap from `HomeActivity`. | Demonstration. | PWD P1 | D |
| NFR-USA-002 | After a photo, room type and style are selected, generation shall start with a single tap on Generate. | Demonstration. | PWD P2 | D |
| NFR-USA-003 | Every error condition in Section 3.10 shall show a message in plain language and, for generation failures, a Try Again button. | Test; Demonstration. | PWD P2 | C |
| NFR-USA-004 | AI operations shall show a progress indicator and a "Please wait" message. | Demonstration. | PWD P2 | C |
| NFR-USA-005 | The four navigation tabs and the eight Result screen buttons shall be identifiable by text labels. | Inspection of layouts. | PWD P1, P3 | D |
| NFR-USA-006 | Gallery and Camera selection shall each be available with one tap on `NewDesignActivity`. | Demonstration. | PWD P2 | D |
| NFR-USA-007 | Undo and Redo shall be visibly disabled when unavailable. | Demonstration. | PWD P3 | C |
| NFR-USA-008 | The comparison slider shall be operable by dragging. | Demonstration. | PWD P1 | D |
| NFR-USA-009 | Customization options shall be selectable from simple choices (MAD §4: "simple options"). | Demonstration. | MAD §4 | C |

## 5.5 Maintainability

| ID | Requirement | Verification Method | Source | Status |
|---|---|---|---|---|
| NFR-MNT-001 | The code shall be organised into package folders so that each project part has its own screens and classes. | Inspection. | PWD overview, P1 | C |
| NFR-MNT-002 | The six shared Intent extra names shall be defined once in `Constants` and used from there by all screens. | Inspection. | PWD P1, Rules | C |
| NFR-MNT-003 | `BeforeAfterView`, `PromptBuilder` and `AiClient` shall be implemented once and reused by other screens. | Inspection. | PWD P1–P3 | C |
| NFR-MNT-004 | Responsibilities shall be separated: authentication in `AuthManager`; AI access in `AiApiService`, `AiClient`, `ApiConfig`; prompt text in `PromptBuilder`; Firestore access in `DesignRepository`; local images and Gallery copy in `LocalImageStore`; sharing in `ShareHelper`; list display in `DesignAdapter`. | Inspection. | PWD P1–P4 | C |
| NFR-MNT-005 | The class, method and constant names specified in Sections 2.1 and 6.5 shall be used without renaming. | Inspection. | PWD Rules | C |
| NFR-MNT-006 | Colors, themes and styles shall be centralised in `colors.xml`, `themes.xml` and style files. | Inspection. | PWD P1 | C |
| NFR-MNT-007 | Each member shall work on a separate Git branch and merge into `main` weekly; members shall not change another member's files without notice. | Inspection of repository history. | PWD Rules | C |
| NFR-MNT-008 | AI-provider-specific code and configuration shall be confined to `AiApiService`, `AiClient` and `ApiConfig`, so that changing the provider (TBD) does not require changes elsewhere. | Inspection. | PWD P2 | D |
| NFR-MNT-009 | Naming of other classes, variables and resources shall follow one consistent convention across the project. | Inspection. | – | P |

## 5.6 Compatibility

| ID | Requirement | Verification Method | Source | Status |
|---|---|---|---|---|
| NFR-COMP-001 | The application shall run on Android devices. The minimum supported Android SDK version is TBD (OI-04) and no version is claimed here. | Analysis; Test on the chosen target devices once defined. | MAD §1 | D |
| NFR-COMP-002 | The application shall be implemented in Java with XML layouts. | Inspection. | MAD §6 | C |
| NFR-COMP-003 | The complete application shall be tested end to end on a real phone. | Test. | PWD P1 | C |
| NFR-COMP-004 | The permission and storage handling for Camera, Gallery, download and share shall work on the Android versions the team decides to support (OI-04, OI-15). | Test. | – | P |
| NFR-COMP-005 | Layouts shall remain usable in portrait and when the device is rotated (see NFR-REL-003). | Test. | PWD P3 | D |

## 5.7 Data Integrity

| ID | Requirement | Verification Method | Source | Status |
|---|---|---|---|---|
| NFR-DATA-001 | The original photo shall not be overwritten, replaced or degraded by generation, customization, regeneration or download. | Test; Inspection. | PWD P3 | D |
| NFR-DATA-002 | Every generation, customization and regeneration request shall use the original photo as input (CON-09). | Inspection of `AiClient` calls. | PWD P3 | C |
| NFR-DATA-003 | Design versions shall be kept in the order in which they were generated, and the current index shall always refer to an existing version. | Test with several generations, undo and redo. | PWD P3 | D |
| NFR-DATA-004 | A saved `Design` shall contain all ten attributes defined in Section 6.2. | Inspection of Firestore document. | PWD P4 | C |
| NFR-DATA-005 | A saved design shall be stored only under the identifier of the user who saved it, and `Design.userId` shall equal the `uid` in its path. | Test with two accounts. | PWD P4 | D |
| NFR-DATA-006 | The favorite state shown in the application shall match the stored `isFavorite` value after each successful update and after restart. | Test. | PWD P4 | D |
| NFR-DATA-007 | A generated image shall be completely stored before it is added as a version or displayed as a result. | Inspection; Test. | – | D |
| NFR-DATA-008 | After a successful delete, the design shall no longer be returned by `getUserDesigns`. | Test. | PWD P4 | D |

## 5.8 Privacy

*Privacy and Provider Policies Note:* Because the external AI image-generation service has not yet been selected (OI-01), third-party data retention, training usage policies, and user privacy-notice disclosures remain unresolved decisions (OI-29). The project makes no unsupported claims regarding third-party image handling; policies will be established in accordance with the selected vendor's published terms of service once confirmed.

| ID | Requirement | Verification Method | Source | Status |
|---|---|---|---|---|
| NFR-PRIV-001 | Each user shall see only their own designs. Two accounts on the same device or in the same Firebase project shall not see each other's designs. | Test with two accounts. | PWD P4 | C |
| NFR-PRIV-002 | After logout, the previous user's designs shall not be displayed until a user logs in again, and a different user logging in shall see only their own designs. | Test. | – | D |
| NFR-PRIV-003 | Saved designs shall not be shared with other users within the application; no public gallery exists in the current scope. | Analysis of scope. | MAD §10 | D |
| NFR-PRIV-004 | The application shall inform the user that their room photo is sent to an external AI service for generation. The exact notice wording, placement, and provider data retention / training disclosure are TBD pending provider selection (OI-29). | Demonstration. | – | P |


---

# 6. Data Requirements

## 6.1 Main Data Entities

| Entity | Description | Persistence | Source |
|---|---|---|---|
| User account | Identity managed by Firebase Authentication: uid, email and credentials. The user's name is entered at signup; where it is stored is TBD (OI-18). | Firebase Authentication | PWD P1 |
| `Design` | One saved redesign of a room, with metadata and image paths (Section 6.2). | Cloud Firestore at `users/{uid}/designs/{designId}` | PWD P4 |
| Image files | Original photo (resized), generated images and the Gallery copy. Under Option A, stored in app persistent internal storage (`LocalImageStore`); under Option B, stored in Firebase Storage. Note: Firestore stores local file path strings, not image files. | App local persistent internal storage (and Gallery for downloads); Firebase Storage only if adopted | MAD §6; PWD P4 |
| `CustomOptions` | The customization choices across the six categories: wall color, furniture style, curtains, lighting, carpet/flooring, and decorations (with sub-options such as plants and paintings). | Session only (in memory); reflected in the prompt | PWD P3 |
| Design version list | The ordered list of generated versions and `currentIndex` held by `DesignVersionManager`. | Session only (in memory) | PWD P3; MAD §4 |
| Prompt | The text built by `PromptBuilder`. Stored as `Design.prompt` when a design is saved. | Session; Firestore when saved | PWD P2, P4 |

No other entities are defined by the source documents and none are introduced here.

## 6.2 Data Dictionary – `Design` Model

The `Design` model class is written first by the team member responsible for Part 4 and shared with all members in the first week (PWD P4, Rules). Attribute names are exactly those of the work division. Data types are **proposed** and TBD, because the source documents do not specify them.

| Attribute | Description | Proposed type (TBD) | Set by | Source |
|---|---|---|---|---|
| `id` | Unique design identifier (the `{designId}` of the Firestore path) | String | Application at save time | PWD P4 |
| `userId` | Owner's user identifier (the `{uid}` of the Firestore path) | String | `AuthManager.getCurrentUserId` | PWD P4 |
| `originalImagePath` | Original room image path | String (local path) | Taken from `EXTRA_ORIGINAL_PATH` | PWD P4 |
| `generatedImagePath` | Generated image path | String (local path) | Path of the displayed version | PWD P4 |
| `roomType` | Selected room type (Bedroom, Living Room, Kitchen, Office) | String | Taken from `EXTRA_ROOM_TYPE` | PWD P4 |
| `style` | Selected interior style (Modern, Minimalist, Luxury, Traditional) | String | Taken from `EXTRA_STYLE` | PWD P4 |
| `colors` | Selected colors | TBD (for example a list of strings or one string) | Taken from `EXTRA_COLORS` | PWD P4 |
| `prompt` | AI generation prompt | String | Prompt of the displayed version (`EXTRA_PROMPT` or later prompt) | PWD P4 |
| `isFavorite` | Favorite status | boolean | Default false; `DesignRepository.setFavorite` | PWD P4 |
| `createdAt` | Design creation timestamp | TBD (for example timestamp or long) | Application at save time | PWD P4 |

Customization options are not stored as a separate field; they are reflected in `prompt`. No fields other than the ten above are defined.
*Storage Note on Image Paths:* Under Option A (`LocalImageStore`), `originalImagePath` and `generatedImagePath` contain local filesystem path strings (e.g., `/data/user/0/...`) pointing to persistent internal storage on the originating device. Storing these path strings in Cloud Firestore saves text attributes in the cloud; it does **not** upload or store binary image files in Firestore or sync them across devices. Under Option B (Firebase Storage, unconfirmed), these fields would store cloud storage URIs/URLs.
*Customized Design History Baseline & Unresolved Decisions (OI-32):*
- **Proposal Promise:** The original proposal (`MAD-proposal.docx` §4) explicitly promises that Design History allows users to "Open earlier designs and their customized versions."
- **Confirmed Work Division Implementation Structure:** The Work Division (`Project_Work_Division.docx` Part 4) defines a single `generatedImagePath` in `Design`, while `DesignVersionManager` (Part 3) maintains an in-memory `ArrayList` of generated versions during the current active session for Undo/Redo. The Firestore schema `users/{uid}/designs/{designId}` stores individual `Design` documents and defines no version array or sub-collection.
- **Unresolved Decisions (OI-32):**
  1. *Whether each customized version is saved separately:* Should each customized version produced during a session be written to Firestore as an independent `Design` document with its own `generatedImagePath`?
  2. *Whether History displays only explicitly saved designs:* Should History display only designs explicitly saved by the user via the Save button, or should all intermediate session versions appear?
  3. *Whether customized versions can be reopened after application restarts:* Should users be able to reopen an earlier design and restore its multi-version Undo/Redo stack after closing and reopening the app (requiring persistent version history), or does History strictly display the static saved version in `DesignDetailActivity`?
- **Baseline Rule:** The confirmed single-image `Design` model remains the baseline architecture until the team formally resolves OI-32. No new database schema, version collection, or class is invented.

## 6.3 Firestore Structure and Access

**Path:** `users/{uid}/designs/{designId}`

| `DesignRepository` method | Firestore operation | Related requirement |
|---|---|---|
| `saveDesign` | Create the document under the logged-in user's path | FR-SAVE-001 to FR-SAVE-004 |
| `getUserDesigns` | Read the logged-in user's designs, ordered newest first by `createdAt` | FR-HIST-002, FR-HIST-003, FR-FAV-003 |
| `setFavorite` | Update `isFavorite` of one design | FR-FAV-001, FR-FAV-002 |
| `deleteDesign` | Delete one design document | FR-DET-004 |

**Access rule (confirmed):** each user can read and write only their own designs (PWD P4 Phase 2). Firestore security rules shall enforce this. The following rule text is an illustrative **proposal** and not a final implementation:

```text
match /users/{uid}/designs/{designId} {
  allow read, write: if request.auth != null && request.auth.uid == uid;
}
```

## 6.4 Image Storage Architecture and Limitations

The proposal allows "phone storage, or Firebase Storage if it is available for our project" (MAD §6). The work division plans local app storage with paths saved in Firestore, and states that Firebase Storage is to be used instead only if available (PWD P4 Phase 3). The storage decision remains unresolved and marked TBD (OI-03); neither option is selected on behalf of the team.

| Option | Description | Status |
|---|---|---|
| Option A: Local app storage (`LocalImageStore`) | Image files remain in persistent internal app storage (`LocalImageStore`); their local file path strings are saved in Firestore documents. This is the planned baseline described in the work division. | Planned baseline; subject to documented local storage limitations |
| Option B: Firebase Storage | Images stored in Firebase Storage in the cloud; cloud download URLs or storage references are saved in Firestore documents. | Unconfirmed alternative; only if available for the project (OI-03) |

**Clarification of Android Storage Types and Limitations (Option A):**
1. *App Cache Files (`context.getCacheDir()`):* Android cache files are temporary files that the Android operating system may automatically purge under storage pressure or when the user invokes "Clear Cache" in system settings. Persistent user images in `LocalImageStore` are **not** stored in cache directories; therefore, clearing the app cache does **not** delete saved design images.
2. *Persistent Internal App Files (`context.getFilesDir()`):* `LocalImageStore` saves original and generated images in private, persistent internal app storage. These files survive standard application restarts and routine cache cleanups.
3. *Clearing Application Data ("Clear Storage" / "Clear Data"):* When a user manually clears application data in Android system settings, Android wipes all private files, local databases, and shared preferences. Under Option A, this permanently deletes the local image files from the device.
4. *Uninstalling the Application:* Uninstalling the application completely deletes all application directories, private files, and stored images.
5. *Cross-Device Availability:* Cloud Firestore documents store text attributes and local file path strings (e.g., `/data/user/0/...`); Cloud Firestore does **not** store or synchronize actual binary image files across devices. Consequently, if a user logs into their account from a different physical device, Cloud Firestore retrieves the design document metadata, but the backing image files do not exist on that new device.
6. *Missing Image Handling:* When local image files are missing (e.g., after application data is cleared, after uninstallation/reinstallation, or when viewing designs on a different device), the application displays a placeholder graphic in History (`FR-HIST-009`) and Design Details (`FR-DET-008`) without crashing.

## 6.5 Shared Technical Names

**Shared Intent extras** (defined in `Constants`; produced by `NewDesignActivity`, consumed by `ResultActivity`):

| Name | Content | Related requirement |
|---|---|---|
| `EXTRA_ORIGINAL_PATH` | Path of the original (resized) room image | FR-AI-011, FR-RES-001 |
| `EXTRA_GENERATED_PATH` | Path of the generated image | FR-AI-011, FR-RES-001 |
| `EXTRA_ROOM_TYPE` | Selected room type | FR-ROOM-003 |
| `EXTRA_STYLE` | Selected design style | FR-STY-003 |
| `EXTRA_COLORS` | Selected colors | FR-COL-003 |
| `EXTRA_PROMPT` | The generation prompt | FR-AI-011 |

The value types and constant string values are TBD.

**Shared classes and components:**

| Name | Responsibility | Defined in |
|---|---|---|
| `AuthManager` | Wrapper around FirebaseAuth: `signUp`, `login`, `logout`, `getCurrentUserId` | PWD P1 |
| `Constants` | Shared keys between screens, including the six Intent extras | PWD P1 |
| `BeforeAfterView` | Reusable slider comparison view; `setImages(original, generated)` | PWD P1 |
| `ImagePickerHelper` | Gallery and Camera access, permissions, resizing to about 1024 px | PWD P2 |
| `PromptBuilder` | Builds the prompt; `build(...)` | PWD P2 |
| `AiApiService` | Retrofit interface for the AI API | PWD P2 |
| `AiClient` | `generate(originalImagePath, prompt, callback)`; background request | PWD P2 |
| `ApiConfig` | Holds the API key, read from `local.properties` | PWD P2 |
| `ResultActivity` | Result screen with Compare, Customize, Regenerate, Undo, Redo, Save, Download, Share | PWD P3 |
| `CustomOptions` | Model holding the chosen customization options | PWD P3 |
| `CustomizeBottomSheet` | Customization choices screen | PWD P3 |
| `DesignVersionManager` | `addVersion()`, `undo()`, `redo()`, `canUndo()`, `canRedo()`, `getCurrent()` | PWD P3 |
| `Design` | Data model (Section 6.2) | PWD P4 |
| `DesignRepository` | `saveDesign`, `getUserDesigns`, `setFavorite`, `deleteDesign` | PWD P4 |
| `LocalImageStore` | Saves images in app storage and copies a final image to the Gallery | PWD P4 |
| `ShareHelper` | Shares an image through FileProvider and `ACTION_SEND` | PWD P4 |
| `DesignAdapter` | RecyclerView adapter that shows designs with Glide | PWD P4 |

## 6.6 Data Lifecycle

| Data | Created | Persisted | Removed |
|---|---|---|---|
| Resized original photo | When the user selects or captures a photo | App storage | See OI-13, OI-27 |
| Generated image | After each successful AI response | App storage | See OI-13, OI-27 |
| Version list and `CustomOptions` | During a result session | Not persisted | When the result session ends |
| `Design` document | When the user presses Save | Cloud Firestore | When the user deletes the design |
| Gallery copy | When the user presses Download | Device Gallery | By the user outside the application |

---

# 7. Use Case Specifications

The only human actor is the **Registered User**. External systems involved are Firebase Authentication, Cloud Firestore, the AI service (TBD) and the Android operating system.

```mermaid
flowchart LR
    U(["Registered User"])
    subgraph SYS["AI Interior Design Application"]
        UC01(["UC-01 Register Account"])
        UC02(["UC-02 Login"])
        UC03(["UC-03 Logout"])
        UC04(["UC-04 Upload Room Photo"])
        UC05(["UC-05 Select Room Type and Design Preferences"])
        UC06(["UC-06 Generate AI Design"])
        UC07(["UC-07 Compare Original and Generated Images"])
        UC08(["UC-08 Customize Design"])
        UC09(["UC-09 Regenerate Design"])
        UC10(["UC-10 Undo Design Version"])
        UC11(["UC-11 Redo Design Version"])
        UC12(["UC-12 Save Design"])
        UC13(["UC-13 View Design History"])
        UC14(["UC-14 Manage Favorites"])
        UC15(["UC-15 View Design Details"])
        UC16(["UC-16 Download Design"])
        UC17(["UC-17 Share Design"])
    end
    FA["Firebase Authentication"]
    FS["Cloud Firestore"]
    AI["AI Service - TBD"]
    OS["Android OS: Camera, Gallery, MediaStore, FileProvider"]
    U --- UC01 & UC02 & UC03 & UC04 & UC05 & UC06 & UC07 & UC08 & UC09 & UC10 & UC11 & UC12 & UC13 & UC14 & UC15 & UC16 & UC17
    UC01 --> FA
    UC02 --> FA
    UC03 --> FA
    UC04 --> OS
    UC06 --> AI
    UC08 --> AI
    UC09 --> AI
    UC12 --> FS
    UC13 --> FS
    UC14 --> FS
    UC15 --> FS
    UC16 --> OS
    UC17 --> OS
```

*Figure 7-1: Use case diagram (Mermaid has no native use case notation; actors, use cases and external systems are drawn as a flowchart).*

### UC-01: Register Account

| Field | Description |
|---|---|
| Use Case ID | UC-01 |
| Use Case Name | Register Account |
| Primary Actor | Registered User (new, not yet logged in) |
| Preconditions | The app is open on `SignupActivity`; the device is online; the email is not yet registered. |
| Trigger | The user chooses to create an account. |
| Related requirements | FR-AUTH-001 to FR-AUTH-008, FR-AUTH-014, FR-AUTH-018 to FR-AUTH-020 |

**Main Success Scenario**
1. The user enters name, email, password and confirm password.
2. The user presses the sign-up button.
3. The application validates the input (non-empty, valid email, password length, passwords match).
4. The application calls `AuthManager.signUp`; Firebase Authentication creates the account.
5. The application navigates to `HomeActivity`.

**Alternative Flows**
- A1. The user already has an account and goes to `LoginActivity` (UC-02).

**Exception Flows**
- E1. A field is empty → message; no account created.
- E2. Email format invalid → message.
- E3. Password too short → message.
- E4. Confirm password differs → message.
- E5. Email already exists → message that the email is registered; no new account.
- E6. Network failure → message; no crash.

**Postconditions.** A Firebase account exists and the user is authenticated (success), or no account is created (failure).

### UC-02: Login

| Field | Description |
|---|---|
| Use Case ID | UC-02 |
| Use Case Name | Login |
| Primary Actor | Registered User |
| Preconditions | The user has an account; the app is on `LoginActivity`; the device is online. |
| Trigger | The user wants to access their designs. |
| Related requirements | FR-AUTH-009 to FR-AUTH-013, FR-AUTH-015, FR-AUTH-019, FR-AUTH-020, FR-SPL-003 to FR-SPL-005 |

**Main Success Scenario**
1. The user enters email and password.
2. The user presses the login button.
3. The application validates that the fields are not empty and the email format is valid.
4. The application calls `AuthManager.login`.
5. The application navigates to `HomeActivity`.
6. The session persists for later launches.

**Alternative Flows**
- A1. A session already exists at launch: `SplashActivity` routes directly to `HomeActivity` without this use case.
- A2. The user has no account and goes to UC-01.

**Exception Flows**
- E1. Empty field or invalid email → message.
- E2. Wrong password → error message; the user stays on `LoginActivity`.
- E3. Email not registered → error message.
- E4. Network failure → message.

**Postconditions.** The user is authenticated and `getCurrentUserId` returns their uid.

### UC-03: Logout

| Field | Description |
|---|---|
| Use Case ID | UC-03 |
| Use Case Name | Logout |
| Primary Actor | Registered User |
| Preconditions | The user is logged in and has opened the Profile tab. |
| Trigger | The user presses Logout. |
| Related requirements | FR-PROF-001 to FR-PROF-005, FR-AUTH-016, FR-AUTH-017, NFR-PRIV-002 |

**Main Success Scenario**
1. The user opens the Profile tab and sees their name and email.
2. The user presses Logout.
3. The application calls `AuthManager.logout`.
4. The application navigates to `LoginActivity`.

**Alternative Flows**
- A1. The user does not press Logout; the session continues (FR-AUTH-015).

**Exception Flows**
- E1. Name or email unavailable → the screen still works and Logout remains available.

**Postconditions.** No user is authenticated; Back does not return to authenticated screens.

### UC-04: Upload Room Photo

| Field | Description |
|---|---|
| Use Case ID | UC-04 |
| Use Case Name | Upload Room Photo |
| Primary Actor | Registered User |
| Preconditions | The user is logged in and has opened `NewDesignActivity` through the New Design tab. |
| Trigger | The user presses Gallery or Camera. |
| Related requirements | FR-NAV-002, FR-UPL-001 to FR-UPL-013, NFR-PERF-001 |

**Main Success Scenario**
1. The user presses Gallery or Camera.
2. `ImagePickerHelper` requests any needed permission and the user grants it.
3. The user selects an existing image or captures a new photo.
4. `ImagePickerHelper` shrinks the photo to about 1024 pixels on its longest side.
5. The application stores the resized photo in app storage and shows a preview.

**Alternative Flows**
- A1. The user selects another photo; it replaces the previous one.
- A2. The photo is already at or below the target size; it is not enlarged.

**Exception Flows**
- E1. Permission denied → message; the user may use the other method.
- E2. The picker is cancelled or the image cannot be read → message; no crash.

**Postconditions.** A resized original photo is available and previewed.

### UC-05: Select Room Type and Design Preferences

| Field | Description |
|---|---|
| Use Case ID | UC-05 |
| Use Case Name | Select Room Type and Design Preferences |
| Primary Actor | Registered User |
| Preconditions | `NewDesignActivity` is open (a photo is normally selected, UC-04). |
| Trigger | The user chooses the room type, style and colors. |
| Related requirements | FR-ROOM-001 to FR-ROOM-004, FR-STY-001 to FR-STY-004, FR-COL-001 to FR-COL-004, FR-UPL-012 |

**Main Success Scenario**
1. The user selects one of Bedroom, Living Room, Kitchen or Office.
2. The user selects one of Modern, Minimalist, Luxury or Traditional.
3. The user selects preferred colors.
4. The application holds the selections for prompt building.

**Alternative Flows**
- A1. The user changes any selection before generating.

**Exception Flows**
- E1. The user presses Generate without a photo, room type or style → generation does not start; a message asks for the missing item.

**Postconditions.** Room type, style and colors are selected.

### UC-06: Generate AI Design

| Field | Description |
|---|---|
| Use Case ID | UC-06 |
| Use Case Name | Generate AI Design |
| Primary Actor | Registered User |
| Preconditions | A photo, room type and style are selected; the device is online; the AI provider is configured in `ApiConfig`. |
| Trigger | The user presses Generate. |
| Related requirements | FR-AI-001 to FR-AI-017, FR-ERR-001 to FR-ERR-012, FR-RES-001, FR-RES-012 |

**Main Success Scenario**
1. The user presses Generate.
2. `PromptBuilder.build` creates the prompt, including "Keep the room layout, walls, windows and doors the same."
3. The Generating screen or dialog shows a progress bar and "Please wait".
4. `AiClient.generate(originalImagePath, prompt, callback)` sends the original photo and prompt to the AI API in the background.
5. The AI service returns the generated image.
6. The application stores the generated image in local storage.
7. The application opens `ResultActivity` with the six Intent extras.

**Alternative Flows**
- A1. The user changes selections and generates again.

**Exception Flows**
- E1. No internet connection → message and Try Again.
- E2. Timeout → message and Try Again.
- E3. API usage limit reached → message and Try Again.
- E4. Other API error or response without a usable image → message and Try Again.
- E5. The user presses Try Again → the same request is re-sent (return to step 3).

**Postconditions.** Success: `ResultActivity` shows the generated image. Failure: the user remains on `NewDesignActivity` with selections retained.

### UC-07: Compare Original and Generated Images

| Field | Description |
|---|---|
| Use Case ID | UC-07 |
| Use Case Name | Compare Original and Generated Images |
| Primary Actor | Registered User |
| Preconditions | `ResultActivity` (or `DesignDetailActivity`) is displayed with an original and a generated image. |
| Trigger | The user presses Compare (or opens a saved design). |
| Related requirements | FR-RES-004, FR-CMP-001 to FR-CMP-009, FR-DET-001 |

**Main Success Scenario**
1. The user presses Compare.
2. The application calls `BeforeAfterView.setImages(original, generated)` with the original photo and the displayed version.
3. The user drags the slider to reveal more or less of each image, including fully left and fully right.

**Alternative Flows**
- A1. On `DesignDetailActivity` the comparison is shown for a saved design.

**Exception Flows**
- E1. An image cannot be loaded → message or placeholder; no crash.

**Postconditions.** No data is changed.

### UC-08: Customize Design

| Field | Description |
|---|---|
| Use Case ID | UC-08 |
| Use Case Name | Customize Design |
| Primary Actor | Registered User |
| Preconditions | `ResultActivity` is displayed; the device is online. |
| Trigger | The user presses Customize. |
| Related requirements | FR-CUS-001 to FR-CUS-014, FR-UR-002, FR-ERR-010 |

**Main Success Scenario**
1. The user presses Customize; `CustomizeBottomSheet` opens.
2. The user selects options across any of the six customization categories: wall color, furniture style, curtains, lighting, carpet/flooring, and decorations (with plants and paintings as sub-options under decorations).
3. The options are held in `CustomOptions`.
4. The user presses Generate.
5. `PromptBuilder.build` adds the options to the prompt.
6. `AiClient.generate` is called with the **original** photo path and the new prompt.
7. The new full redesigned image is stored and added through `addVersion()`.
8. `ResultActivity` displays the new version.

**Alternative Flows**
- A1. The user dismisses the sheet without generating; nothing changes.
- A2. The user customizes again; each request again uses the original photo.

**Exception Flows**
- E1. No internet, timeout, usage limit or API error → message and Try Again; versions and displayed image unchanged.

**Postconditions.** A new version is current; the original photo and earlier versions are unchanged.

### UC-09: Regenerate Design

| Field | Description |
|---|---|
| Use Case ID | UC-09 |
| Use Case Name | Regenerate Design |
| Primary Actor | Registered User |
| Preconditions | `ResultActivity` is displayed; the device is online. |
| Trigger | The user presses Regenerate. |
| Related requirements | FR-REG-001 to FR-REG-006, FR-UR-002, FR-ERR-010 |

**Main Success Scenario**
1. The user presses Regenerate.
2. The application calls `AiClient.generate` with the original photo path and the selections currently in effect.
3. A loading indicator is shown.
4. The new image is stored and added through `addVersion()`.
5. `ResultActivity` displays the new version, which may differ from the previous one.

**Alternative Flows**
- A1. The user presses Undo to return to the earlier version (UC-10).

**Exception Flows**
- E1. Request failure → message and Try Again; versions and displayed image unchanged.

**Postconditions.** A new version is current.

### UC-10: Undo Design Version

| Field | Description |
|---|---|
| Use Case ID | UC-10 |
| Use Case Name | Undo Design Version |
| Primary Actor | Registered User |
| Preconditions | `ResultActivity` is displayed and `canUndo()` is true (at least two versions and the current one is not the first). |
| Trigger | The user presses Undo. |
| Related requirements | FR-UR-001, FR-UR-003, FR-UR-005, FR-UR-007 to FR-UR-011 |

**Main Success Scenario**
1. The user presses Undo.
2. `DesignVersionManager.undo()` moves the current index to the previous version.
3. `ResultActivity` displays `getCurrent()` and updates the Undo and Redo button states.

**Alternative Flows**
- A1. The first version is reached → Undo becomes disabled.

**Exception Flows**
- E1. The version's image file is missing → message; no crash.

**Postconditions.** The previous version is displayed; Redo is enabled.

### UC-11: Redo Design Version

| Field | Description |
|---|---|
| Use Case ID | UC-11 |
| Use Case Name | Redo Design Version |
| Primary Actor | Registered User |
| Preconditions | `ResultActivity` is displayed and `canRedo()` is true (an Undo has been performed and the current version is not the last). |
| Trigger | The user presses Redo. |
| Related requirements | FR-UR-001, FR-UR-004, FR-UR-006 to FR-UR-011 |

**Main Success Scenario**
1. The user presses Redo.
2. `DesignVersionManager.redo()` moves the current index to the next version.
3. `ResultActivity` displays `getCurrent()` and updates the button states.

**Alternative Flows**
- A1. The last version is reached → Redo becomes disabled.

**Exception Flows**
- E1. The version's image file is missing → message; no crash.

**Postconditions.** The next version is displayed; Undo is enabled.

### UC-12: Save Design

| Field | Description |
|---|---|
| Use Case ID | UC-12 |
| Use Case Name | Save Design |
| Primary Actor | Registered User |
| Preconditions | The user is logged in; a version is displayed on `ResultActivity`. |
| Trigger | The user presses Save. |
| Related requirements | FR-SAVE-001 to FR-SAVE-011, FR-RES-009, FR-RES-015 |

**Main Success Scenario**
1. The user presses Save.
2. The application builds a `Design` (`id`, `userId` from `getCurrentUserId`, image paths, `roomType`, `style`, `colors`, `prompt`, `isFavorite`, `createdAt`) from the displayed version.
3. `DesignRepository.saveDesign` writes it to `users/{uid}/designs/{designId}`.
4. The application confirms that the design was saved.

**Alternative Flows**
- A1. The user leaves without saving (discard); no design record is created.

**Exception Flows**
- E1. The Firestore write fails → message; no crash.
- E2. The user presses Save repeatedly → no unintended duplicate (OI-11).

**Postconditions.** The design appears in History and remains after restart.

### UC-13: View Design History

| Field | Description |
|---|---|
| Use Case ID | UC-13 |
| Use Case Name | View Design History |
| Primary Actor | Registered User |
| Preconditions | The user is logged in. |
| Trigger | The user selects the History tab. |
| Related requirements | FR-HIST-001 to FR-HIST-010, FR-NAV-003 |

**Main Success Scenario**
1. The user selects the History tab.
2. `HistoryFragment` calls `DesignRepository.getUserDesigns` for the logged-in user.
3. `DesignAdapter` shows the designs newest first, with images loaded by Glide.
4. The user selects a design.
5. `DesignDetailActivity` opens (UC-15).

**Alternative Flows**
- A1. The user has no saved designs → an empty-state message such as "No designs yet" is shown.

**Exception Flows**
- E1. Loading fails → message; no crash.
- E2. An image file is missing → placeholder.

**Postconditions.** Only the user's own designs are displayed.

### UC-14: Manage Favorites

| Field | Description |
|---|---|
| Use Case ID | UC-14 |
| Use Case Name | Manage Favorites |
| Primary Actor | Registered User |
| Preconditions | The user is logged in; at least one design is saved; `DesignDetailActivity` is open for a design. |
| Trigger | The user presses the favorite control, or opens the Favorites tab. |
| Related requirements | FR-FAV-001 to FR-FAV-008, FR-NAV-004 |

**Main Success Scenario**
1. The user presses the favorite control on `DesignDetailActivity`.
2. The application calls `DesignRepository.setFavorite(true)`; the control shows the favorite state.
3. The user selects the Favorites tab.
4. `FavoritesFragment` shows only designs where `isFavorite` is true.

**Alternative Flows**
- A1. The user presses the control again to remove the favorite (`setFavorite(false)`); the design leaves the Favorites list.
- A2. No favorites exist → an empty-state message is shown.

**Exception Flows**
- E1. The update fails → message; the displayed state remains consistent with the stored state.

**Postconditions.** `isFavorite` reflects the user's last successful action.

### UC-15: View Design Details

| Field | Description |
|---|---|
| Use Case ID | UC-15 |
| Use Case Name | View Design Details |
| Primary Actor | Registered User |
| Preconditions | The user has selected a design from History or Favorites. |
| Trigger | The user selects a design item. |
| Related requirements | FR-DET-001 to FR-DET-010, FR-CMP-006 |

**Main Success Scenario**
1. `DesignDetailActivity` opens for the selected design.
2. The application shows the original and generated images in `BeforeAfterView` and the design metadata (room type, style, colors, creation date).
3. The user may mark or unmark the favorite (UC-14), download (UC-16), share (UC-17) or delete the design.
4. To delete, the user presses Delete; `DesignRepository.deleteDesign` removes the design and the application returns to the previous list, where it no longer appears.

**Alternative Flows**
- A1. The user returns without any action.

**Exception Flows**
- E1. Delete fails → message; the design remains.
- E2. Images cannot be loaded → message or placeholder.

**Postconditions.** The design is unchanged, updated (favorite) or deleted.

### UC-16: Download Design

| Field | Description |
|---|---|
| Use Case ID | UC-16 |
| Use Case Name | Download Design |
| Primary Actor | Registered User |
| Preconditions | A generated image is displayed on `ResultActivity` or `DesignDetailActivity`. |
| Trigger | The user presses Download. |
| Related requirements | FR-DL-001 to FR-DL-008, FR-RES-010 |

**Main Success Scenario**
1. The user presses Download.
2. `LocalImageStore` copies the generated image (the current version on `ResultActivity`) into the phone Gallery using MediaStore.
3. The application confirms the download.
4. The image appears in the phone Gallery.

**Alternative Flows**
- A1. The design has not been saved; download is still possible.

**Exception Flows**
- E1. Permission denied, storage full or file missing → message; no crash.

**Postconditions.** A copy of the image exists in the Gallery.

### UC-17: Share Design

| Field | Description |
|---|---|
| Use Case ID | UC-17 |
| Use Case Name | Share Design |
| Primary Actor | Registered User |
| Preconditions | A generated image is displayed on `ResultActivity` or `DesignDetailActivity`. |
| Trigger | The user presses Share. |
| Related requirements | FR-SH-001 to FR-SH-008, FR-RES-011 |

**Main Success Scenario**
1. The user presses Share.
2. `ShareHelper` exposes the image through a FileProvider URI and starts an `ACTION_SEND` intent.
3. The system shows the compatible applications (for example WhatsApp or email).
4. The user selects an application and the image is handed to it.

**Alternative Flows**
- A1. The user cancels the chooser.
- A2. The design has not been saved; sharing is still possible.

**Exception Flows**
- E1. The image is missing or no compatible application exists → message; no crash.

**Postconditions.** The selected application has received the image, or nothing was shared.

---

# 8. System Workflow

## 8.1 Workflow Description

1. **Launch.** The user opens the app; `SplashActivity` shows the logo and checks the login state.
2. **Authentication.** With an existing session the user goes directly to `HomeActivity`. Otherwise `LoginActivity` is shown; a new user registers on `SignupActivity` and an existing user logs in.
3. **Home.** `HomeActivity` shows the bottom navigation. The New Design tab opens `NewDesignActivity`.
4. **Upload and select.** The user picks a photo from Gallery or Camera (resized to about 1024 px), then selects room type, style and colors.
5. **Prompt and generation.** `PromptBuilder` creates the prompt; `AiClient.generate` sends the original photo and prompt to the AI API in the background while the Generating screen is shown.
6. **Outcome.** On success the image is stored locally and `ResultActivity` opens with the six extras. On failure an error message and Try Again are shown.
7. **Result actions.** The user may Compare (`BeforeAfterView`), Customize (always from the original photo), Regenerate, Undo or Redo (`DesignVersionManager`), Save, Download or Share.
8. **Persistence.** Save writes the design to Firestore under the user's path. Unsaved designs are discarded.
9. **Reopen.** In History or Favorites the user selects a saved design to open `DesignDetailActivity`, where they can compare, favorite, delete, download or share it.

## 8.2 Workflow Diagram

```mermaid
flowchart TD
    A(["Application Launch"]) --> B["SplashActivity: show logo and check login state"]
    B --> C{"Existing login session?"}
    C -- Yes --> H["HomeActivity with bottom navigation"]
    C -- No --> D["LoginActivity"]
    D --> E{"New or existing user?"}
    E -- New --> F["SignupActivity: enter name, email, password, confirm password"]
    E -- Existing --> G["Enter email and password"]
    F --> F2{"Input valid and email not already registered?"}
    F2 -- No --> F3["Show validation or existing-email message"] --> F
    F2 -- Yes --> H
    G --> G2{"Input valid and credentials correct?"}
    G2 -- No --> G3["Show validation or wrong-password message"] --> G
    G2 -- Yes --> H
    H --> I["New Design tab opens NewDesignActivity"]
    I --> J["Select photo from Gallery or Camera; resize to about 1024 px"]
    J --> K["Select room type, style and colors"]
    K --> L["PromptBuilder builds prompt incl. Keep the room layout, walls, windows and doors the same."]
    L --> M["AiClient.generate in background; Generating screen with progress"]
    M --> N{"Generation successful?"}
    N -- No --> O["Show error message and Try Again"]
    O --> P{"Retry?"}
    P -- Yes --> M
    P -- No --> I
    N -- Yes --> Q["Store generated image locally; open ResultActivity with six extras"]
    Q --> R{"User action on ResultActivity"}
    R -- Compare --> S["BeforeAfterView slider"] --> R
    R -- Customize --> T["CustomizeBottomSheet: choose options; PromptBuilder adds CustomOptions"]
    R -- Regenerate --> U["Same original photo and choices"]
    T --> V["AiClient.generate with ORIGINAL photo"]
    U --> V
    V --> W{"Generation successful?"}
    W -- Yes --> X["addVersion; show new version"] --> R
    W -- No --> Y["Show error message and Try Again; versions unchanged"] --> R
    R -- "Undo or Redo" --> Z["DesignVersionManager moves index; show getCurrent"] --> R
    R -- Download --> DL["Copy image to Gallery via MediaStore"] --> R
    R -- Share --> SH["ShareHelper: FileProvider and ACTION_SEND"] --> R
    R -- Save --> SV["DesignRepository.saveDesign to users/uid/designs/designId"]
    R -- "Leave screen" --> SD{"Save or discard design?"}
    SD -- Save --> SV
    SD -- Discard --> H
    SV --> SV2{"Saved successfully?"}
    SV2 -- No --> SV3["Show message"] --> R
    SV2 -- Yes --> HF["History and Favorites tabs"]
    H --> HF
    HF --> DD["Select design: DesignDetailActivity"]
    DD --> DD2["Compare, favorite, delete, download or share"] --> HF
```

*Figure 8-1: End-to-end application workflow. Whether the app prompts the user to save or discard when leaving the result screen is TBD (OI-12); the decision is shown to represent the two outcomes.*

## 8.3 Generation and Customization Sequence

```mermaid
sequenceDiagram
    actor U as Registered User
    participant N as NewDesignActivity
    participant PB as PromptBuilder
    participant AC as AiClient
    participant API as AI API (TBD)
    participant LS as LocalImageStore
    participant R as ResultActivity
    participant VM as DesignVersionManager
    U->>N: Select photo, room type, style, colors, then press Generate
    N->>PB: build(selections)
    PB-->>N: prompt
    N->>AC: generate(originalImagePath, prompt, callback)
    AC->>API: original photo and prompt (background)
    API-->>AC: generated image or error
    AC-->>N: callback result
    N->>LS: store generated image
    N->>R: start with six Intent extras
    R->>VM: addVersion (first version)
    U->>R: Customize and Generate
    R->>PB: build(selections, CustomOptions)
    R->>AC: generate(ORIGINAL photo path, new prompt, callback)
    AC->>API: original photo and new prompt
    API-->>AC: new generated image or error
    AC-->>R: callback result
    R->>LS: store new image
    R->>VM: addVersion
    R-->>U: display getCurrent()
```

*Figure 8-2: Sequence for generation, followed by customization using the original photo.*


---

# 9. System Constraints and Limitations

## 9.1 Limitations Stated in the Proposal

| ID | Limitation | Source |
|---|---|---|
| LIM-01 | Results depend on the quality of the room photo and on the AI service used. | MAD §9 |
| LIM-02 | Furniture placement and room size in the generated image may not be exact. | MAD §9 |
| LIM-03 | Generation time depends on internet speed and on the AI service. | MAD §9 |
| LIM-04 | Some AI services have usage limits or need payment. | MAD §9 |
| LIM-05 | Customization creates a new full image from the selected options; it does not edit only one object in the room. | MAD §9; PWD P3 |

## 9.2 Technical Constraints from the Work Division

| ID | Constraint | Source |
|---|---|---|
| LIM-06 | An internet connection is required to generate designs. | MAD §6 |
| LIM-07 | The AI provider is not yet selected; its capabilities and limits determine what is possible. | MAD §6; PWD P2 |
| LIM-08 | Every customization and regeneration uses the original photo; a customization is therefore not applied on top of the previous generated image. | PWD P3 |
| LIM-09 | Undo and redo are limited to the versions generated in the current session. | MAD §4 |
| LIM-10 | A saved `Design` stores one `generatedImagePath`; one design therefore references one generated image. | PWD P4 |
| LIM-11 | If app storage is used (Option A), image files remain in persistent internal device storage and only their local file paths are saved in Firestore; storing paths does not upload or sync image files to the cloud or across devices. | PWD P4 |
| LIM-12 | The input photo is resized to about 1024 pixels on its longest side before upload. | PWD P2 |
| LIM-13 | The API key must stay in `local.properties` and out of the repository (repository hygiene). Note that client-side compilation does not prevent APK decompilation; backend proxy protection is an unresolved future architectural consideration (OI-33). | PWD P2, Rules |
| LIM-15 | Local image files stored via `LocalImageStore` reside in persistent internal storage (unaffected by routine cache clearing), but become unavailable if the user clears application data, uninstalls the app, or logs in from another device (since Firestore stores only local file paths, not image bytes). Firebase Storage is an unconfirmed alternative (OI-03, OI-26). | PWD P4; MAD §6 |
| LIM-16 | The confirmed baseline `Design` model stores a single `generatedImagePath` and session-only undo/redo. Reconciling this with the proposal's promise of opening customized versions in history (e.g., whether to save each customized version as a separate Firestore document or support multi-version reopen after restart) is an unresolved decision (OI-32). | PWD P4; MAD §4 |
| LIM-14 | The application is Android-only, built with Java and XML; there is no web application, iOS application or administrative panel. | MAD §6; PWD |

Future enhancements (Section 13) are not part of the current scope and are not requirements.

---

# 10. Acceptance Criteria

Acceptance criteria are derived from the testing lists and final checklists in the work division. A feature is accepted when every listed criterion is met.

## 10.1 Authentication and Application Start

| Requirement ID | Acceptance Criteria | Verification Method |
|---|---|---|
| FR-SPL-002 to FR-SPL-005 | Launching the app shows the logo; with a logged-in user it opens `HomeActivity`, otherwise `LoginActivity`. | Test |
| FR-AUTH-001, FR-AUTH-006 | Signing up with a new valid name, email and matching passwords creates an account and reaches `HomeActivity`. | Test |
| FR-AUTH-008 | Signing up with an email that already exists shows a message and creates no second account. | Test |
| FR-AUTH-002 to FR-AUTH-005, FR-AUTH-010 | Empty fields, an invalid email, a short password and mismatched passwords are each rejected with a message. | Test |
| FR-AUTH-012 | Logging in with a wrong password shows an error and stays on `LoginActivity`. | Test |
| FR-AUTH-015 | After closing and reopening the app, the user is still logged in. | Test |
| FR-AUTH-016, FR-PROF-004 | Pressing Logout opens `LoginActivity`; Back does not reach an authenticated screen. | Test |
| FR-AUTH-018 | `getCurrentUserId` returns the uid of the logged-in user and the same uid is used in saved designs. | Test; Inspection |

## 10.2 Navigation and Profile

| Requirement ID | Acceptance Criteria | Verification Method |
|---|---|---|
| FR-NAV-001 to FR-NAV-005 | `HomeActivity` shows four tabs; New Design opens `NewDesignActivity`; History, Favorites and Profile show their fragments. | Test |
| FR-PROF-001 to FR-PROF-003 | `ProfileFragment` shows the user's name and email and a Logout button. | Demonstration |

## 10.3 Image Upload and Selection

| Requirement ID | Acceptance Criteria | Verification Method |
|---|---|---|
| FR-UPL-002, FR-UPL-006 | A photo chosen from the Gallery is previewed. | Test |
| FR-UPL-003, FR-UPL-006 | A photo captured with the Camera is previewed. | Test |
| FR-UPL-004, FR-UPL-005 | Permissions are requested; when denied, a message is shown and the app does not crash. | Test |
| FR-UPL-007 to FR-UPL-009 | A very large photo is accepted and resized to about 1024 px on its longest side, and can be used for generation. | Test |
| FR-ROOM-001, FR-ROOM-004 | All four room types are offered and each completes a generation. | Test |
| FR-STY-001, FR-STY-004 | All four styles are offered and each completes a generation. | Test |
| FR-COL-001 to FR-COL-003 | Selected colors are reflected in the prompt and passed as `EXTRA_COLORS`. | Test; Inspection |
| FR-UPL-012, FR-AI-001 | Generate does not start without a photo, room type and style. | Test |

## 10.4 AI Generation and Error Handling

| Requirement ID | Acceptance Criteria | Verification Method |
|---|---|---|
| FR-AI-002 to FR-AI-004 | The built prompt contains the selections and the sentence "Keep the room layout, walls, windows and doors the same." | Test; Inspection |
| FR-AI-005 to FR-AI-009 | A generation request runs in the background; the progress bar and "Please wait" message are shown; the result or error is returned to the screen. | Test |
| FR-AI-010, FR-AI-011 | After success, the generated image is stored locally and `ResultActivity` opens with `EXTRA_ORIGINAL_PATH`, `EXTRA_GENERATED_PATH`, `EXTRA_ROOM_TYPE`, `EXTRA_STYLE`, `EXTRA_COLORS` and `EXTRA_PROMPT`. | Test; Inspection |
| FR-AI-013, NFR-SEC-004 | The API key is stored in `local.properties` and not present in the GitHub repository (repository hygiene). | Inspection |
| FR-AI-014 | Two or three AI APIs were tested with the same sample photos and one was chosen with recorded comparison notes. | Inspection of report notes |
| FR-ERR-001, FR-ERR-006 | With internet switched off, a no-connection message and Try Again are shown. | Test |
| FR-ERR-002 to FR-ERR-005 | Timeout, usage limit, API error and failed generation each show a message without a crash. | Test |
| FR-ERR-006, FR-ERR-009 | Try Again repeats the request with the same selections. | Test |
| FR-ERR-010, FR-ERR-011 | Internet switched off during customization or regeneration shows an error and leaves the versions unchanged. | Test |

## 10.5 Result, Comparison, Customization, Regenerate

| Requirement ID | Acceptance Criteria | Verification Method |
|---|---|---|
| FR-RES-001 to FR-RES-003 | `ResultActivity` shows the generated image and all eight buttons. | Test |
| FR-RES-014, NFR-REL-003 | Rotating the phone does not lose the result. | Test |
| FR-CMP-002, FR-CMP-004, FR-RES-004 | Compare shows the original and generated images; the slider moves fully left and fully right. | Test |
| FR-CUS-002, FR-CUS-003 | All six customization categories (wall color, furniture style, curtains, lighting, carpet/flooring, decorations with plants/paintings sub-options) are available and can be combined. | Test |
| FR-CUS-005 to FR-CUS-009 | Customizing with several options sends the original photo (not the previous result) with an updated prompt and displays a new image as the current version. | Test; Inspection |
| FR-CUS-008 | The application presents customization as producing a new full image. | Inspection |
| FR-REG-001 to FR-REG-005 | Regenerate re-sends the original photo and current choices and a different image can appear. | Test |

## 10.6 Undo and Redo

| Requirement ID | Acceptance Criteria | Verification Method |
|---|---|---|
| FR-UR-001, FR-UR-002 | Each generated image (first, customized, regenerated) is added to the version list in order. | Test; Inspection |
| FR-UR-003 to FR-UR-007 | Undo and Redo move the index and display `getCurrent()`; `canUndo()` and `canRedo()` return correct values at the first and last versions. | Test |
| FR-UR-008, FR-UR-010 | Undo is disabled at the first version and Redo at the last; repeated presses cause no error. | Test |
| FR-UR-011 | Undo and Redo send no AI request. | Test |

## 10.7 Save, History and Favorites

| Requirement ID | Acceptance Criteria | Verification Method |
|---|---|---|
| FR-SAVE-001 to FR-SAVE-006 | Saving creates a Firestore document under `users/{uid}/designs/{designId}` with all ten `Design` attributes; image paths refer to local files in `LocalImageStore`. Storing paths in Firestore does not upload image bytes to the cloud. Missing files display placeholders in History and Details without crashing. | Test; Inspection |
| FR-SAVE-010, FR-HIST-001 | A saved design is available in History after the app is closed and reopened. Whether intermediate customized versions are listed as separate designs or can be reopened post-restart is an unresolved decision (OI-32). | Test |
| FR-HIST-002, FR-HIST-003 | History lists the user's designs newest first. | Test |
| FR-HIST-005, FR-HIST-006 | Selecting a design opens `DesignDetailActivity`; a user with no designs sees an empty-state message. | Test |
| FR-FAV-001 to FR-FAV-003 | Marking a design favorite adds it to Favorites; unmarking removes it; Favorites shows only favorites. | Test |
| FR-FAV-006 | The favorite state persists after restart. | Test |
| FR-DET-001 to FR-DET-006 | Details show before-and-after, metadata, favorite, delete, download and share; a deleted design disappears from History and Favorites. | Test |
| FR-HIST-009, FR-DET-008 | If a design's local image file is missing (e.g., after app data is cleared, app is reinstalled, or on a different device), History and Design Details display a placeholder graphic and do not crash. | Test |

## 10.8 Download and Share

| Requirement ID | Acceptance Criteria | Verification Method |
|---|---|---|
| FR-DL-002, FR-DL-004 | Pressing Download adds the generated image to the phone Gallery and it can be found there. | Test |
| FR-DL-003, FR-SH-003 | On `ResultActivity` the downloaded or shared image is the currently displayed version. | Test |
| FR-SH-002, FR-SH-004 | Pressing Share shows compatible apps and the image can be shared, for example through WhatsApp or email. | Test |
| FR-DL-005, FR-SH-006 | Download and share failures show a message without a crash. | Test |

## 10.9 Data Security and Privacy

| Requirement ID | Acceptance Criteria | Verification Method |
|---|---|---|
| NFR-SEC-002, NFR-PRIV-001 | With two accounts, each account sees only its own designs. | Test |
| NFR-SEC-002, NFR-SEC-003 | Firestore rules allow a user to read and write only their own designs and deny unauthenticated access. | Inspection; Test |
| NFR-SEC-004, NFR-SEC-005 | The repository contains no API key or other secrets (repository hygiene). | Inspection |
| NFR-DATA-001, NFR-DATA-002 | After generation and customization, the original photo is unchanged and every request used it as input. | Test; Inspection |
| NFR-DATA-004, NFR-DATA-005 | Saved designs contain all attributes and `userId` equals the path `uid`. | Inspection |
| NFR-PRIV-002 | After logout and login as another user, the previous user's designs are not shown. | Test |
| NFR-PRIV-004 | Privacy notice informs the user that photos are transmitted to an external AI service, with provider retention/training policies marked TBD (OI-29). | Inspection; Demonstration |

## 10.10 Project Final Checklist

The final checklists of the work division correspond to these accepted outcomes: project and GitHub repository created and shared; Signup, Login, Splash and Profile working; Home screen with bottom navigation working; `BeforeAfterView` working and shared; theme and final UI polish done; test cases table and screenshots ready; AI API tested and chosen; upload and selection screen working; `PromptBuilder` working; `AiClient` working with error handling; result opening correctly in `ResultActivity`; result screen with all buttons; before-and-after connected; customization, Undo/Redo and Regenerate working; `Design` model shared in week 1; Firestore and rules working; Save, History and Favorites working; Download and Share working (PWD P1–P4).

---

# 11. Requirements Traceability Matrix (RTM)

Source document names: **MAD-proposal.docx** (proposal) and **Project_Work_Division.docx** (work division, Parts 1 to 4). Requirements with no source (`–` in the requirement tables) are listed as *SRS-proposed*. The verification methods in this table are the default methods for each module, as detailed in Section 10.

| Requirement ID | Requirement Description | Source Document | Module | Verification Method |
|---|---|---|---|---|
| FR-SPL-001 | The application shall open `SplashActivity` as the first screen on launch. | Project_Work_Division.docx (Part 1) | 3.1 Splash Screen and Application Initialization | Test |
| FR-SPL-002 | `SplashActivity` shall display the application logo. | Project_Work_Division.docx (Part 1) | 3.1 Splash Screen and Application Initialization | Test |
| FR-SPL-003 | `SplashActivity` shall check whether a user is already logged in, using the authentication state provided through `AuthManager` (Firebase Authentication). | Project_Work_Division.docx (Part 1) | 3.1 Splash Screen and Application Initialization | Test |
| FR-SPL-004 | If a user is logged in, the application shall navigate to `HomeActivity`. | Project_Work_Division.docx (Part 1) | 3.1 Splash Screen and Application Initialization | Test |
| FR-SPL-005 | If no user is logged in, the application shall navigate to `LoginActivity`. | Project_Work_Division.docx (Part 1) | 3.1 Splash Screen and Application Initialization | Test |
| FR-SPL-006 | `SplashActivity` shall be removed from the back stack after navigation so that the Back button does not return to it. | SRS-proposed (no direct source statement) | 3.1 Splash Screen and Application Initialization | Test |
| FR-SPL-007 | If the authentication state cannot be determined, the application shall navigate to `LoginActivity` and shall not crash. | SRS-proposed (no direct source statement) | 3.1 Splash Screen and Application Initialization | Test |
| FR-AUTH-001 | `SignupActivity` shall provide input fields for name, email, password and confirm password. | Project_Work_Division.docx (Part 1) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-002 | The signup screen shall reject empty fields and show a message identifying the missing input. | Project_Work_Division.docx (Part 1) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-003 | The signup and login screens shall reject an email address with an invalid format and show a message. | Project_Work_Division.docx (Part 1) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-004 | The signup screen shall reject a password shorter than the minimum length and show a message. The minimum length is TBD (OI-07). | Project_Work_Division.docx (Part 1) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-005 | The signup screen shall reject a registration in which confirm password differs from password. | Project_Work_Division.docx (Part 1) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-006 | When validation succeeds, the application shall create the account through `AuthManager.signUp` using Firebase Authentication. | Project_Work_Division.docx (Part 1); MAD-proposal.docx §6 | 3.2 User Registration and Authentication | Test |
| FR-AUTH-007 | The name entered at signup shall be retrievable for display on `ProfileFragment`. The storage mechanism for the name is TBD (OI-18). | Project_Work_Division.docx (Part 1) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-008 | If the email already exists, the application shall not create a second account and shall show a message that the email is already registered. | Project_Work_Division.docx (Part 1) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-009 | `LoginActivity` shall provide input fields for email and password. | Project_Work_Division.docx (Part 1) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-010 | The login screen shall reject empty fields and show a message. | Project_Work_Division.docx (Part 1) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-011 | When validation succeeds, the application shall authenticate the user through `AuthManager.login`. | Project_Work_Division.docx (Part 1) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-012 | If the password is incorrect, the application shall show an error message and keep the user on `LoginActivity`. | Project_Work_Division.docx (Part 1) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-013 | If the email is not registered, the application shall show an error message and keep the user on `LoginActivity`. | SRS-proposed (no direct source statement) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-014 | After successful login, and after successful registration, the application shall navigate to `HomeActivity`. | SRS-proposed (no direct source statement) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-015 | The login session shall persist: after the app is closed and reopened, the user shall remain logged in without re-entering credentials. | Project_Work_Division.docx (Part 1) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-016 | `AuthManager.logout` shall end the session and the application shall navigate to `LoginActivity`. | Project_Work_Division.docx (Part 1) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-017 | After logout, pressing Back shall not return to any authenticated screen. | SRS-proposed (no direct source statement) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-018 | `AuthManager.getCurrentUserId` shall return the identifier (uid) of the logged-in user for use by other components, in particular `DesignRepository` and the `Design.userId` attribute. | Project_Work_Division.docx (Part 1, 4) | 3.2 User Registration and Authentication | Test; Inspection |
| FR-AUTH-019 | While an authentication request is in progress, the screen shall show a progress indicator and shall prevent repeated submission. | Project_Work_Division.docx (Part 1) | 3.2 User Registration and Authentication | Test |
| FR-AUTH-020 | If the authentication request fails because of a network problem, the application shall show a message and shall not crash. | SRS-proposed (no direct source statement) | 3.2 User Registration and Authentication | Test |
| FR-NAV-001 | `HomeActivity` shall provide a bottom navigation bar with exactly four tabs: New Design, History, Favorites and Profile. | Project_Work_Division.docx (Part 1) | 3.3 Home Screen and Navigation | Test |
| FR-NAV-002 | Selecting the New Design tab shall open `NewDesignActivity`. | Project_Work_Division.docx (Part 1, 2) | 3.3 Home Screen and Navigation | Test |
| FR-NAV-003 | Selecting the History tab shall display `HistoryFragment`. | Project_Work_Division.docx (Part 1, 4) | 3.3 Home Screen and Navigation | Test |
| FR-NAV-004 | Selecting the Favorites tab shall display `FavoritesFragment`. | Project_Work_Division.docx (Part 1, 4) | 3.3 Home Screen and Navigation | Test |
| FR-NAV-005 | Selecting the Profile tab shall display `ProfileFragment`. | Project_Work_Division.docx (Part 1) | 3.3 Home Screen and Navigation | Test |
| FR-NAV-006 | Each tab shall be reachable from `HomeActivity` with a single tap. | SRS-proposed (no direct source statement) | 3.3 Home Screen and Navigation | Test |
| FR-NAV-007 | Returning from `NewDesignActivity` (Back) shall return the user to `HomeActivity`. | SRS-proposed (no direct source statement) | 3.3 Home Screen and Navigation | Test |
| FR-NAV-008 | `HomeActivity` shall visually indicate the selected tab. | SRS-proposed (no direct source statement) | 3.3 Home Screen and Navigation | Test |
| FR-NAV-009 | Tab switching shall not require the user to authenticate again. | SRS-proposed (no direct source statement) | 3.3 Home Screen and Navigation | Test |
| FR-PROF-001 | `ProfileFragment` shall display the logged-in user's name. | Project_Work_Division.docx (Part 1) | 3.4 User Profile | Demonstration |
| FR-PROF-002 | `ProfileFragment` shall display the logged-in user's email address. | Project_Work_Division.docx (Part 1) | 3.4 User Profile | Demonstration |
| FR-PROF-003 | `ProfileFragment` shall provide a Logout button. | Project_Work_Division.docx (Part 1) | 3.4 User Profile | Demonstration |
| FR-PROF-004 | Pressing Logout shall call `AuthManager.logout` and navigate to `LoginActivity` (see FR-AUTH-016). | Project_Work_Division.docx (Part 1) | 3.4 User Profile | Demonstration |
| FR-PROF-005 | If the name or email cannot be retrieved, `ProfileFragment` shall remain usable (the Logout button shall still work) and shall not crash. | SRS-proposed (no direct source statement) | 3.4 User Profile | Demonstration |
| FR-UPL-001 | `NewDesignActivity` shall provide a Gallery button and a Camera button. | Project_Work_Division.docx (Part 2); MAD-proposal.docx §4 | 3.5 Room Image Upload | Test |
| FR-UPL-002 | `ImagePickerHelper` shall let the user select an existing image from the device Gallery. | Project_Work_Division.docx (Part 2) | 3.5 Room Image Upload | Test |
| FR-UPL-003 | `ImagePickerHelper` shall let the user capture a new photo with the device Camera. | Project_Work_Division.docx (Part 2) | 3.5 Room Image Upload | Test |
| FR-UPL-004 | `ImagePickerHelper` shall request any Android permission required for the chosen method before using it. The set of permissions per Android version is TBD (OI-15). | Project_Work_Division.docx (Part 2) | 3.5 Room Image Upload | Test |
| FR-UPL-005 | If a required permission is denied, the application shall show a message, shall not crash and shall allow the user to choose the other method. | SRS-proposed (no direct source statement) | 3.5 Room Image Upload | Test |
| FR-UPL-006 | After a photo is selected or captured, `NewDesignActivity` shall display a preview of it. | Project_Work_Division.docx (Part 2) | 3.5 Room Image Upload | Test |
| FR-UPL-007 | `ImagePickerHelper` shall resize the photo so that its longest side is approximately 1024 pixels, preserving the aspect ratio. | Project_Work_Division.docx (Part 2) | 3.5 Room Image Upload | Test |
| FR-UPL-008 | `ImagePickerHelper` shall only shrink photos; a photo whose longest side is already at or below the target shall not be enlarged. | Project_Work_Division.docx (Part 2) – "shrinks" | 3.5 Room Image Upload | Test |
| FR-UPL-009 | A very large photo shall still be accepted, resized and made available for generation without an error. | Project_Work_Division.docx (Part 2) – test list | 3.5 Room Image Upload | Test |
| FR-UPL-010 | If the image cannot be accessed or decoded (for example, the selection is cancelled, the file is unreadable or the URI is invalid), the application shall show a message and shall not crash. | SRS-proposed (no direct source statement) | 3.5 Room Image Upload | Test |
| FR-UPL-011 | The user shall be able to replace the selected photo with another before starting generation. | SRS-proposed (no direct source statement) | 3.5 Room Image Upload | Test |
| FR-UPL-012 | The Generate action shall be unavailable until a photo, a room type and a design style have been selected. | SRS-proposed (no direct source statement) | 3.5 Room Image Upload | Test |
| FR-UPL-013 | The resized photo shall be stored in the application's local storage so that its path can be passed as `originalImagePath` to `AiClient.generate` and as `EXTRA_ORIGINAL_PATH` to `ResultActivity`. | Project_Work_Division.docx (Part 2, 4) | 3.5 Room Image Upload | Test |
| FR-ROOM-001 | `NewDesignActivity` shall offer exactly four room types: **Bedroom**, **Living Room**, **Kitchen** and **Office**. | MAD-proposal.docx §4; Project_Work_Division.docx (Part 2) | 3.6 Room Type Selection | Test |
| FR-ROOM-002 | The user shall be able to select exactly one room type at a time. | SRS-proposed (no direct source statement) | 3.6 Room Type Selection | Test |
| FR-ROOM-003 | The selected room type shall be used by `PromptBuilder` and passed to `ResultActivity` as `EXTRA_ROOM_TYPE`. | Project_Work_Division.docx (Part 2) | 3.6 Room Type Selection | Test |
| FR-ROOM-004 | Each of the four room types shall be usable in a complete generation without error. | Project_Work_Division.docx (Part 2) – test list | 3.6 Room Type Selection | Test |
| FR-STY-001 | `NewDesignActivity` shall offer exactly four design styles: **Modern**, **Minimalist**, **Luxury** and **Traditional**. | MAD-proposal.docx §4; Project_Work_Division.docx (Part 2) | 3.7 Interior Design Style Selection | Test |
| FR-STY-002 | The user shall be able to select exactly one style at a time. | SRS-proposed (no direct source statement) | 3.7 Interior Design Style Selection | Test |
| FR-STY-003 | The selected style shall be used by `PromptBuilder` and passed to `ResultActivity` as `EXTRA_STYLE`. | Project_Work_Division.docx (Part 2) | 3.7 Interior Design Style Selection | Test |
| FR-STY-004 | Each of the four styles shall be usable in a complete generation without error. | Project_Work_Division.docx (Part 2) – test list | 3.7 Interior Design Style Selection | Test |
| FR-COL-001 | `NewDesignActivity` shall let the user select preferred colors. | MAD-proposal.docx §3, §4; Project_Work_Division.docx (Part 2) | 3.8 Color Selection | Test |
| FR-COL-002 | The selected colors shall be provided to `PromptBuilder` so that they are expressed in the generation prompt. | Project_Work_Division.docx (Part 2) | 3.8 Color Selection | Test |
| FR-COL-003 | The selected colors shall be passed to `ResultActivity` as `EXTRA_COLORS` and stored in `Design.colors` when the design is saved. | Project_Work_Division.docx (Part 2, 4) | 3.8 Color Selection | Test |
| FR-COL-004 | The set of available colors, the maximum number of colors that can be selected, and whether color selection is mandatory are TBD (OI-08). No palette is defined by this SRS. | SRS-proposed (no direct source statement) | 3.8 Color Selection | Test |
| FR-AI-001 | `NewDesignActivity` shall provide a Generate action that starts AI image generation only when FR-UPL-012 is satisfied. | Project_Work_Division.docx (Part 2) | 3.9 AI Image Generation | Test; Inspection |
| FR-AI-002 | `PromptBuilder.build` shall compose a single text prompt from the selected room type, style and colors. For customization it shall also accept the options held in `CustomOptions` (see FR-CUS-005). The exact method signature is TBD. | Project_Work_Division.docx (Part 2, 3) | 3.9 AI Image Generation | Test; Inspection |
| FR-AI-003 | Every prompt shall contain the sentence "Keep the room layout, walls, windows and doors the same." | Project_Work_Division.docx (Part 2) | 3.9 AI Image Generation | Test; Inspection |
| FR-AI-004 | The prompt shall preserve the original room layout, walls, windows and doors as described in FR-AI-003; the AI request shall be image-to-image and shall use the original room photo as its input image. | MAD-proposal.docx §6; Project_Work_Division.docx (Part 2) | 3.9 AI Image Generation | Test; Inspection |
| FR-AI-005 | `AiClient.generate(originalImagePath, prompt, callback)` shall submit the original room image and the prompt to the AI API through `AiApiService`. | Project_Work_Division.docx (Part 2) | 3.9 AI Image Generation | Test; Inspection |
| FR-AI-006 | `AiApiService` shall be a Retrofit interface (or OkHttp-based equivalent if OkHttp is chosen). The choice is TBD (OI-30). | MAD-proposal.docx §6; Project_Work_Division.docx (Part 2) | 3.9 AI Image Generation | Inspection |
| FR-AI-007 | `AiClient` shall execute the request on a background thread and shall not block the UI thread. | Project_Work_Division.docx (Part 2) | 3.9 AI Image Generation | Test; Inspection |
| FR-AI-008 | While a request is in progress, a Generating screen or dialog shall show a progress bar and a "Please wait" message. | Project_Work_Division.docx (Part 2) | 3.9 AI Image Generation | Test; Inspection |
| FR-AI-009 | `AiClient` shall deliver the returned image or an error to the caller through the callback. | Project_Work_Division.docx (Part 2) | 3.9 AI Image Generation | Test; Inspection |
| FR-AI-010 | After a successful response, the generated image shall be saved in the application's local storage (through `LocalImageStore`). | Project_Work_Division.docx (Part 2, 4) | 3.9 AI Image Generation | Test; Inspection |
| FR-AI-011 | After the generated image is stored, the application shall open `ResultActivity` with the intent extras `EXTRA_ORIGINAL_PATH`, `EXTRA_GENERATED_PATH`, `EXTRA_ROOM_TYPE`, `EXTRA_STYLE`, `EXTRA_COLORS` and `EXTRA_PROMPT`. | Project_Work_Division.docx (Part 2) | 3.9 AI Image Generation | Test; Inspection |
| FR-AI-012 | The Generating screen or dialog shall be dismissed when the request succeeds or fails. | SRS-proposed (no direct source statement) | 3.9 AI Image Generation | Test; Inspection |
| FR-AI-013 | The AI API key shall be read through `ApiConfig`, which obtains it from `local.properties`; the key shall not be hard-coded in committed source files or uploaded to GitHub (enforcing repository hygiene; APK reverse-engineering protection via a backend proxy is an unresolved future consideration, OI-33). | Project_Work_Division.docx (Part 2, Rules) | 3.9 AI Image Generation | Inspection |
| FR-AI-014 | The AI provider is **TBD**. It shall be selected after testing two or three image-to-image APIs with the same sample room photos, comparing result quality, whether an input image is accepted, price, usage limits and free access for students, and checking each service's official site for current pricing and limits. | MAD-proposal.docx §6; Project_Work_Division.docx (Part 2) | 3.9 AI Image Generation | Inspection |
| FR-AI-015 | `AiClient.generate` and `PromptBuilder.build` shall be reusable by customization (Section 3.13) and regenerate (Section 3.14) without separate implementations. | Project_Work_Division.docx (Part 2, 3) | 3.9 AI Image Generation | Inspection |
| FR-AI-016 | While a request is in progress, the user shall not be able to start a second request for the same screen. | SRS-proposed (no direct source statement) | 3.9 AI Image Generation | Test; Inspection |
| FR-AI-017 | Provider-specific request and response details (endpoint, format, authentication method, image formats and size limits) are TBD and shall be isolated in `AiApiService`, `AiClient` and `ApiConfig` (see NFR-MNT-008). | SRS-proposed (no direct source statement) | 3.9 AI Image Generation | Inspection |
| FR-ERR-001 | If there is no internet connection, the application shall show a message stating that there is no connection. | Project_Work_Division.docx (Part 2) | 3.10 AI Generation Error Handling | Test |
| FR-ERR-002 | If the request times out, the application shall show a message stating that the request timed out. The timeout duration is TBD (OI-14). | Project_Work_Division.docx (Part 2) | 3.10 AI Generation Error Handling | Test |
| FR-ERR-003 | If the AI API usage limit has been reached, the application shall show a message stating that the usage limit has been reached. | Project_Work_Division.docx (Part 2); MAD-proposal.docx §9 | 3.10 AI Generation Error Handling | Test |
| FR-ERR-004 | If the AI API returns any other error, the application shall show a generic error message. | SRS-proposed (no direct source statement) | 3.10 AI Generation Error Handling | Test |
| FR-ERR-005 | If a response is received but contains no usable image (failed image generation), the application shall treat it as a failure and show a message. | SRS-proposed (no direct source statement) | 3.10 AI Generation Error Handling | Test |
| FR-ERR-006 | Each error message shall be accompanied by a **Try Again** button that re-sends the request with the same inputs. | Project_Work_Division.docx (Part 2) | 3.10 AI Generation Error Handling | Test |
| FR-ERR-007 | Error messages shall be simple, shall describe the category of failure in plain language and shall not expose the API key or technical stack traces. | Project_Work_Division.docx (Part 2) | 3.10 AI Generation Error Handling | Test |
| FR-ERR-008 | No error condition in this section shall cause the application to crash. | Project_Work_Division.docx (Part 2, 3) | 3.10 AI Generation Error Handling | Test |
| FR-ERR-009 | After an error, the user's photo, room type, style and colors shall be retained. | SRS-proposed (no direct source statement) | 3.10 AI Generation Error Handling | Test |
| FR-ERR-010 | The same error handling shall apply to customization and regenerate on `ResultActivity`; when such a request fails, the existing versions and the currently displayed image shall remain unchanged. | Project_Work_Division.docx (Part 3) – test list | 3.10 AI Generation Error Handling | Test |
| FR-ERR-011 | A failed request shall not add a version to `DesignVersionManager` and shall not leave an incomplete image as a design version. | SRS-proposed (no direct source statement) | 3.10 AI Generation Error Handling | Test |
| FR-ERR-012 | The number of automatic retries, if any, is TBD; the minimum required behavior is user-initiated retry. | SRS-proposed (no direct source statement) | 3.10 AI Generation Error Handling | Test |
| FR-RES-001 | `ResultActivity` shall receive the six Intent extras defined in Section 6.5 using the names defined in `Constants`. | Project_Work_Division.docx (Part 2, 3) | 3.11 Result Screen | Test |
| FR-RES-002 | `ResultActivity` shall display the generated image using Glide. | Project_Work_Division.docx (Part 3) | 3.11 Result Screen | Test |
| FR-RES-003 | `ResultActivity` shall provide the buttons Compare, Customize, Regenerate, Undo, Redo, Save, Download and Share. | Project_Work_Division.docx (Part 3) | 3.11 Result Screen | Test |
| FR-RES-004 | Pressing Compare shall show the original and generated images together in `BeforeAfterView` (Section 3.12). | Project_Work_Division.docx (Part 3) | 3.11 Result Screen | Test |
| FR-RES-005 | `ResultActivity` shall be able to display the original photo (from `EXTRA_ORIGINAL_PATH`) where required for comparison. | MAD-proposal.docx §4; Project_Work_Division.docx (Part 3) | 3.11 Result Screen | Test |
| FR-RES-006 | Pressing Customize shall open `CustomizeBottomSheet` (Section 3.13). | Project_Work_Division.docx (Part 3) | 3.11 Result Screen | Test |
| FR-RES-007 | Pressing Regenerate shall start the regenerate operation (Section 3.14). | Project_Work_Division.docx (Part 3) | 3.11 Result Screen | Test |
| FR-RES-008 | Pressing Undo or Redo shall change the displayed version as specified in Section 3.15. | Project_Work_Division.docx (Part 3) | 3.11 Result Screen | Test |
| FR-RES-009 | Pressing Save shall save the displayed version as a `Design` through the save method provided by `DesignRepository` (Section 3.16). | Project_Work_Division.docx (Part 3, 4) | 3.11 Result Screen | Test |
| FR-RES-010 | Pressing Download shall save the displayed generated image to the device Gallery (Section 3.20). | Project_Work_Division.docx (Part 3, 4) | 3.11 Result Screen | Test |
| FR-RES-011 | Pressing Share shall share the displayed generated image through other applications (Section 3.21). | Project_Work_Division.docx (Part 3, 4) | 3.11 Result Screen | Test |
| FR-RES-012 | On first display, `ResultActivity` shall register the image from `EXTRA_GENERATED_PATH` as the first version in `DesignVersionManager`. | Project_Work_Division.docx (Part 3) | 3.11 Result Screen | Test |
| FR-RES-013 | During customization or regeneration, `ResultActivity` shall show a loading indicator and shall prevent a second concurrent generation request. | Project_Work_Division.docx (Part 2, 3) | 3.11 Result Screen | Test |
| FR-RES-014 | Rotating the device shall not lose the result: the displayed version, the version list and the current index shall be retained. | Project_Work_Division.docx (Part 3) – test list | 3.11 Result Screen | Test |
| FR-RES-015 | A design that the user has not saved shall not appear in History or Favorites. | SRS-proposed (no direct source statement) | 3.11 Result Screen | Test |
| FR-RES-016 | Whether the application asks the user to confirm leaving `ResultActivity` with an unsaved design is TBD (OI-12). | SRS-proposed (no direct source statement) | 3.11 Result Screen | Test |
| FR-CMP-001 | The application shall provide a reusable custom view named `BeforeAfterView`. | Project_Work_Division.docx (Part 1) | 3.12 Before-and-After Comparison | Test |
| FR-CMP-002 | `BeforeAfterView` shall show an original image and a generated image together with a slider that the user moves to reveal more or less of each image. | MAD-proposal.docx §4; Project_Work_Division.docx (Part 1) | 3.12 Before-and-After Comparison | Test |
| FR-CMP-003 | `BeforeAfterView` shall provide the method `setImages(original, generated)` to set both images. The parameter types are TBD (OI-25). | Project_Work_Division.docx (Part 1) | 3.12 Before-and-After Comparison | Test |
| FR-CMP-004 | The slider shall be movable fully to the left and fully to the right without error. | Project_Work_Division.docx (Part 1) – test list | 3.12 Before-and-After Comparison | Test |
| FR-CMP-005 | `BeforeAfterView` shall be used on `ResultActivity` for the Compare function. | Project_Work_Division.docx (Part 1, 3) | 3.12 Before-and-After Comparison | Test |
| FR-CMP-006 | `BeforeAfterView` shall be used on `DesignDetailActivity` to show a saved design's before-and-after. | Project_Work_Division.docx (Part 4) | 3.12 Before-and-After Comparison | Test |
| FR-CMP-007 | When the displayed version changes (generation, undo, redo), the comparison shall use the newly displayed generated image. | SRS-proposed (no direct source statement) | 3.12 Before-and-After Comparison | Test |
| FR-CMP-008 | The two images shall be shown at the same size and position so that the slider reveals corresponding regions. | SRS-proposed (no direct source statement) | 3.12 Before-and-After Comparison | Test |
| FR-CMP-009 | The slider shall respond to touch dragging. | SRS-proposed (no direct source statement) | 3.12 Before-and-After Comparison | Test |
| FR-CUS-001 | `CustomizeBottomSheet` shall be available from the Customize button on `ResultActivity`. | Project_Work_Division.docx (Part 3) | 3.13 Interior Design Customization | Test; Inspection |
| FR-CUS-002 | `CustomizeBottomSheet` shall offer choices across the six confirmed customization categories: **wall color**, **furniture style**, **curtains**, **lighting**, **carpet/flooring**, and **decorations** (with plants and paintings as sub-options under decorations). | MAD-proposal.docx §4; Project_Work_Division.docx (Part 3) | 3.13 Interior Design Customization | Test; Inspection |
| FR-CUS-003 | The user shall be able to select any combination of options across the six customization categories. | Project_Work_Division.docx (Part 3) – test list | 3.13 Interior Design Customization | Test; Inspection |
| FR-CUS-004 | The chosen options shall be held in a `CustomOptions` model object. | Project_Work_Division.docx (Part 3) | 3.13 Interior Design Customization | Test; Inspection |
| FR-CUS-005 | On Generate, the application shall pass the original room type, style, colors and the `CustomOptions` to `PromptBuilder.build` to obtain the new prompt, which shall still contain the sentence required by FR-AI-003. | Project_Work_Division.docx (Part 2, 3) | 3.13 Interior Design Customization | Test; Inspection |
| FR-CUS-006 | The application shall then call `AiClient.generate` with the path of the **original image** (`EXTRA_ORIGINAL_PATH`) and the new prompt. | Project_Work_Division.docx (Part 3) | 3.13 Interior Design Customization | Test; Inspection |
| FR-CUS-007 | The application shall never use a previously generated image as the input image of a customization request. | Project_Work_Division.docx (Part 3) | 3.13 Interior Design Customization | Inspection; Test |
| FR-CUS-008 | The result of a customization shall be a new full redesigned image generated from the selected options; the application shall not claim to edit only one object of the room. | MAD-proposal.docx §4, §9; Project_Work_Division.docx (Part 3) | 3.13 Interior Design Customization | Test; Inspection |
| FR-CUS-009 | A successful customization shall be stored in local storage, added to `DesignVersionManager` through `addVersion()` and displayed as the current version. | Project_Work_Division.docx (Part 3) | 3.13 Interior Design Customization | Test; Inspection |
| FR-CUS-010 | Customization shall not modify or delete the original image or any earlier design version in the session. | Project_Work_Division.docx (Part 3, derived) | 3.13 Interior Design Customization | Test; Inspection |
| FR-CUS-011 | A loading indicator shall be shown during customization and errors shall be handled as specified in Section 3.10. | Project_Work_Division.docx (Part 3) – test list | 3.13 Interior Design Customization | Test; Inspection |
| FR-CUS-012 | Dismissing `CustomizeBottomSheet` without pressing Generate shall leave the current version and version list unchanged. | SRS-proposed (no direct source statement) | 3.13 Interior Design Customization | Test; Inspection |
| FR-CUS-013 | The prompt used for the new version shall be the prompt associated with that version and shall be stored in `Design.prompt` if that version is saved. | Project_Work_Division.docx (Part 4) | 3.13 Interior Design Customization | Test; Inspection |
| FR-CUS-014 | The specific option values within each category, and whether previously selected options are retained when the sheet is reopened, are TBD (OI-09, OI-20). | SRS-proposed (no direct source statement) | 3.13 Interior Design Customization | Test; Inspection |
| FR-REG-001 | Pressing Regenerate shall call `AiClient.generate` with the original photo path and the prompt (room type, style, colors and any applied customization options) currently in effect. | MAD-proposal.docx §4; Project_Work_Division.docx (Part 3) | 3.14 Regenerate Design | Test |
| FR-REG-002 | The input image of a regenerate request shall be the original photo and never a previously generated image. | Project_Work_Division.docx (Part 3) | 3.14 Regenerate Design | Test |
| FR-REG-003 | A successful regenerate shall store the new image locally, add it through `addVersion()` and display it as the current version. | Project_Work_Division.docx (Part 3) | 3.14 Regenerate Design | Test |
| FR-REG-004 | A loading indicator shall be shown during regeneration and errors shall be handled as specified in Section 3.10. | Project_Work_Division.docx (Part 3) | 3.14 Regenerate Design | Test |
| FR-REG-005 | The application shall not guarantee that a regenerated image differs from the previous one, but a different image shall be able to appear. | Project_Work_Division.docx (Part 3) – test list | 3.14 Regenerate Design | Test |
| FR-REG-006 | Regenerate shall not alter the original photo, the selections or earlier versions. | SRS-proposed (no direct source statement) | 3.14 Regenerate Design | Test |
| FR-UR-001 | `DesignVersionManager` shall maintain an ordered list (`ArrayList`) of generated design versions and a current version index (`currentIndex`). | Project_Work_Division.docx (Part 3) | 3.15 Undo and Redo | Test |
| FR-UR-002 | `addVersion()` shall append a new generated version to the list and make it the current version. It shall be called for the first generated image, every successful customization and every successful regeneration. | Project_Work_Division.docx (Part 3) | 3.15 Undo and Redo | Test |
| FR-UR-003 | `undo()` shall move the current index to the previous version when `canUndo()` is true. | Project_Work_Division.docx (Part 3) | 3.15 Undo and Redo | Test |
| FR-UR-004 | `redo()` shall move the current index to the next version when `canRedo()` is true. | Project_Work_Division.docx (Part 3) | 3.15 Undo and Redo | Test |
| FR-UR-005 | `canUndo()` shall return false when the current version is the first version; otherwise true. | Project_Work_Division.docx (Part 3) | 3.15 Undo and Redo | Test |
| FR-UR-006 | `canRedo()` shall return false when the current version is the last version; otherwise true. | Project_Work_Division.docx (Part 3) | 3.15 Undo and Redo | Test |
| FR-UR-007 | `getCurrent()` shall return the version at the current index. | Project_Work_Division.docx (Part 3) | 3.15 Undo and Redo | Test |
| FR-UR-008 | The Undo button shall be disabled when `canUndo()` is false and the Redo button shall be disabled when `canRedo()` is false. | Project_Work_Division.docx (Part 3) | 3.15 Undo and Redo | Test |
| FR-UR-009 | After Undo, Redo or `addVersion()`, `ResultActivity` shall display the version returned by `getCurrent()` and update the button states. | Project_Work_Division.docx (Part 3) | 3.15 Undo and Redo | Test |
| FR-UR-010 | Undo and Redo shall be usable repeatedly, including at the first and last version, without error. | Project_Work_Division.docx (Part 3) – test list | 3.15 Undo and Redo | Test |
| FR-UR-011 | Undo and Redo shall not send any request to the AI service. | SRS-proposed (no direct source statement) | 3.15 Undo and Redo | Test |
| FR-UR-012 | The version list is limited to the current session and is not persisted in Firestore. | MAD-proposal.docx §4 | 3.15 Undo and Redo | Inspection |
| FR-UR-013 | Each version shall be associable with its generated image path and the prompt used to create it. The element type of the list is TBD. | Project_Work_Division.docx (Part 3, 4) | 3.15 Undo and Redo | Test |
| FR-UR-014 | The behavior of `addVersion()` when the current index is not the last version (whether later versions are kept or discarded) is TBD (OI-10). | SRS-proposed (no direct source statement) | 3.15 Undo and Redo | Test |
| FR-SAVE-001 | Pressing Save shall call `DesignRepository.saveDesign` with a `Design` representing the currently displayed version. | Project_Work_Division.docx (Part 3, 4) | 3.16 Save Design | Test; Inspection |
| FR-SAVE-002 | The saved `Design` shall contain `id`, `userId`, `originalImagePath`, `generatedImagePath`, `roomType`, `style`, `colors`, `prompt`, `isFavorite` and `createdAt` as defined in Section 6.2. | Project_Work_Division.docx (Part 4) | 3.16 Save Design | Test; Inspection |
| FR-SAVE-003 | `userId` shall be the value returned by `AuthManager.getCurrentUserId`. | Project_Work_Division.docx (Part 1, 4) | 3.16 Save Design | Test; Inspection |
| FR-SAVE-004 | The design shall be written to the Firestore path `users/{uid}/designs/{designId}`, where `uid` is the logged-in user's identifier. | Project_Work_Division.docx (Part 4) | 3.16 Save Design | Test; Inspection |
| FR-SAVE-005 | `generatedImagePath` shall be the local path of the displayed generated image and `originalImagePath` shall be the local path of the original image. | Project_Work_Division.docx (Part 3, 4, derived) | 3.16 Save Design | Test; Inspection |
| FR-SAVE-006 | Image files shall remain in app storage (via `LocalImageStore`) and only their local paths shall be stored in Firestore, unless Firebase Storage is adopted. Storing file paths in Firestore does not upload or store image files in the cloud; local image files will become unavailable if app data is cleared, the app is uninstalled, or the account is accessed on another device (OI-03, OI-26). | Project_Work_Division.docx (Part 4); MAD-proposal.docx §6 | 3.16 Save Design | Inspection |
| FR-SAVE-007 | A newly saved design shall have `isFavorite` set to false. | SRS-proposed (no direct source statement) | 3.16 Save Design | Test; Inspection |
| FR-SAVE-008 | `createdAt` shall record the creation time of the design so that History can order designs newest first. | Project_Work_Division.docx (Part 4) | 3.16 Save Design | Test; Inspection |
| FR-SAVE-009 | On success the application shall confirm that the design was saved; on failure it shall show a message and shall not crash. | SRS-proposed (no direct source statement) | 3.16 Save Design | Test; Inspection |
| FR-SAVE-010 | A design saved by a user shall remain available after the application is closed and reopened (see FR-HIST-001). | Project_Work_Division.docx (Part 4) – test list | 3.16 Save Design | Test; Inspection |
| FR-SAVE-011 | Pressing Save repeatedly shall not create unintended duplicate records. Whether each customized version is saved separately in Firestore or whether History displays only the saved final version is an unresolved decision (OI-32). | SRS-proposed (no direct source statement) | 3.16 Save Design | Test; Inspection |
| FR-HIST-001 | `HistoryFragment` shall display all designs saved by the logged-in user as a list or grid. | MAD-proposal.docx §4; Project_Work_Division.docx (Part 4) | 3.17 Design History | Test |
| FR-HIST-002 | Designs shall be retrieved through `DesignRepository.getUserDesigns` for the logged-in user only. | Project_Work_Division.docx (Part 4) | 3.17 Design History | Test |
| FR-HIST-003 | Designs shall be shown newest first, ordered by `createdAt`. | Project_Work_Division.docx (Part 4) | 3.17 Design History | Test |
| FR-HIST-004 | `DesignAdapter` (a RecyclerView adapter) shall present each design using Glide to load its image. | Project_Work_Division.docx (Part 4) | 3.17 Design History | Test |
| FR-HIST-005 | Selecting a design shall open `DesignDetailActivity` for that design. | Project_Work_Division.docx (Part 4); MAD-proposal.docx §4 | 3.17 Design History | Test |
| FR-HIST-006 | When the user has no saved designs, `HistoryFragment` shall show an empty-state message such as "No designs yet". | Project_Work_Division.docx (Part 4) | 3.17 Design History | Test |
| FR-HIST-007 | If loading designs fails, `HistoryFragment` shall show a message and shall not crash. | SRS-proposed (no direct source statement) | 3.17 Design History | Test |
| FR-HIST-008 | After a design is saved, deleted or its favorite state changes, `HistoryFragment` shall reflect the change when the user returns to it. | Project_Work_Division.docx (Part 4) – test list | 3.17 Design History | Test |
| FR-HIST-009 | If a design's image file cannot be found in local storage (e.g. after application data is cleared, the app is reinstalled, or the design is viewed on a different device), `HistoryFragment` shall display a placeholder image and shall not crash. | Project_Work_Division.docx (Part 4, derived) | 3.17 Design History | Test |
| FR-HIST-010 | The information shown on each history item beyond its image is TBD. | SRS-proposed (no direct source statement) | 3.17 Design History | Test |
| FR-FAV-001 | `DesignDetailActivity` shall provide a control to mark a design as favorite, which shall call `DesignRepository.setFavorite` with true. | Project_Work_Division.docx (Part 4) | 3.18 Favorites | Test |
| FR-FAV-002 | `DesignDetailActivity` shall allow the user to remove a design from favorites, which shall call `DesignRepository.setFavorite` with false. | Project_Work_Division.docx (Part 4) – test list | 3.18 Favorites | Test |
| FR-FAV-003 | `FavoritesFragment` shall display only the logged-in user's designs whose `isFavorite` is true. | MAD-proposal.docx §4; Project_Work_Division.docx (Part 4) | 3.18 Favorites | Test |
| FR-FAV-004 | The favorite control shall show the design's current favorite state. | SRS-proposed (no direct source statement) | 3.18 Favorites | Test |
| FR-FAV-005 | When the user has no favorites, `FavoritesFragment` shall show an empty-state message. | Project_Work_Division.docx (Part 4) | 3.18 Favorites | Test |
| FR-FAV-006 | A design marked or unmarked as favorite shall appear in or disappear from `FavoritesFragment` when the user returns to it, and the favorite state shall persist after the app is restarted. | Project_Work_Division.docx (Part 4) – test list | 3.18 Favorites | Test |
| FR-FAV-007 | If updating the favorite state fails, the application shall show a message, shall not crash and shall keep the displayed state consistent with the stored state. | SRS-proposed (no direct source statement) | 3.18 Favorites | Test |
| FR-FAV-008 | Selecting a design in `FavoritesFragment` shall open `DesignDetailActivity`. | SRS-proposed (no direct source statement) | 3.18 Favorites | Test |
| FR-DET-001 | `DesignDetailActivity` shall display the saved design's original image and generated image using `BeforeAfterView`. | Project_Work_Division.docx (Part 4) | 3.19 Design Details | Test |
| FR-DET-002 | `DesignDetailActivity` shall display the design metadata: room type, style, colors and creation date. Display of the prompt is TBD. | Project_Work_Division.docx (Part 4) | 3.19 Design Details | Test |
| FR-DET-003 | `DesignDetailActivity` shall provide a favorite control (FR-FAV-001, FR-FAV-002). | Project_Work_Division.docx (Part 4) | 3.19 Design Details | Test |
| FR-DET-004 | `DesignDetailActivity` shall provide a Delete button that calls `DesignRepository.deleteDesign` for the displayed design. | Project_Work_Division.docx (Part 4) | 3.19 Design Details | Test |
| FR-DET-005 | After a successful delete, the design shall disappear from History and Favorites and the application shall return to the previous list. | Project_Work_Division.docx (Part 4) – test list | 3.19 Design Details | Test |
| FR-DET-006 | `DesignDetailActivity` shall provide a Download button (Section 3.20) and a Share button (Section 3.21). | Project_Work_Division.docx (Part 4) | 3.19 Design Details | Test |
| FR-DET-007 | If deleting fails, the application shall show a message, shall not crash and the design shall remain in the lists. | SRS-proposed (no direct source statement) | 3.19 Design Details | Test |
| FR-DET-008 | If the image files cannot be loaded from local storage (e.g. after app data is cleared or on a different device), `DesignDetailActivity` shall show a placeholder graphic and shall not crash. | SRS-proposed (no direct source statement) | 3.19 Design Details | Test |
| FR-DET-009 | Whether a delete confirmation is requested, and whether local image files are removed when a design is deleted, are TBD (OI-13). | SRS-proposed (no direct source statement) | 3.19 Design Details | Test |
| FR-DET-010 | The way the selected design is passed to `DesignDetailActivity` (for example by design identifier) is TBD (OI-17). | SRS-proposed (no direct source statement) | 3.19 Design Details | Test |
| FR-DL-001 | `ResultActivity` and `DesignDetailActivity` shall provide a Download button. | Project_Work_Division.docx (Part 3, 4) | 3.20 Download Design | Test |
| FR-DL-002 | Pressing Download shall copy the generated image into the phone Gallery using Android MediaStore, through `LocalImageStore`. | MAD-proposal.docx §4; Project_Work_Division.docx (Part 4) | 3.20 Download Design | Test |
| FR-DL-003 | On `ResultActivity`, the downloaded image shall be the currently displayed version (`getCurrent()`). | SRS-proposed (no direct source statement) | 3.20 Download Design | Test |
| FR-DL-004 | The downloaded image shall be visible in the phone Gallery. | Project_Work_Division.docx (Part 4) – test list | 3.20 Download Design | Test |
| FR-DL-005 | The application shall confirm a successful download and show a message if it fails, without crashing. | SRS-proposed (no direct source statement) | 3.20 Download Design | Test |
| FR-DL-006 | Download shall not alter the copy kept in app storage. | SRS-proposed (no direct source statement) | 3.20 Download Design | Test |
| FR-DL-007 | Download shall be available whether or not the design has been saved. | Project_Work_Division.docx (Part 3) | 3.20 Download Design | Test |
| FR-DL-008 | The file name, Gallery folder, image format and any storage permission needed for different Android versions are TBD (OI-15, OI-16). | SRS-proposed (no direct source statement) | 3.20 Download Design | Test |
| FR-SH-001 | `ResultActivity` and `DesignDetailActivity` shall provide a Share button. | Project_Work_Division.docx (Part 3, 4) | 3.21 Share Design | Test |
| FR-SH-002 | Pressing Share shall call `ShareHelper`, which shall share the image through a FileProvider and an `ACTION_SEND` intent. | MAD-proposal.docx §4; Project_Work_Division.docx (Part 4) | 3.21 Share Design | Test |
| FR-SH-003 | The shared image on `ResultActivity` shall be the currently displayed version (`getCurrent()`). | SRS-proposed (no direct source statement) | 3.21 Share Design | Test |
| FR-SH-004 | The system shall present the compatible applications installed on the device (for example, WhatsApp or email) for the user to choose from. | Project_Work_Division.docx (Part 4) – test list | 3.21 Share Design | Test |
| FR-SH-005 | The target application shall be given read access to the image for the sharing action. | SRS-proposed (no direct source statement) | 3.21 Share Design | Test |
| FR-SH-006 | If the image is missing or no compatible application is available, the application shall show a message and shall not crash. | SRS-proposed (no direct source statement) | 3.21 Share Design | Test |
| FR-SH-007 | Share shall be available whether or not the design has been saved. | Project_Work_Division.docx (Part 3) | 3.21 Share Design | Test |
| FR-SH-008 | The FileProvider shall be configured in the application so that only application-controlled image files are exposed. | SRS-proposed (no direct source statement) | 3.21 Share Design | Test |
| IR-UI-001 | All screens shall use the shared application theme (colors, spacing, button styles, text styles and icons) so that the application looks consistent. | Project_Work_Division.docx (Part 1) | 4.1.1 General UI Requirements | Inspection; Demonstration |
| IR-UI-002 | A reusable loading spinner style shall be defined and used wherever a loading indicator is needed. | Project_Work_Division.docx (Part 1) | 4.1.1 General UI Requirements | Inspection; Demonstration |
| IR-UI-003 | The screens listed in Section 4.1.2 shall be provided. | Project_Work_Division.docx (Part 1, 2, 3, 4) | 4.1.1 General UI Requirements | Inspection; Demonstration |
| IR-UI-004 | Screens that can be empty (History, Favorites) shall show an empty-state message. | Project_Work_Division.docx (Part 4) | 4.1.1 General UI Requirements | Inspection; Demonstration |
| IR-UI-005 | Operations that wait for the network (login, registration, generation, customization, regeneration, saving) shall show a loading indication. | Project_Work_Division.docx (Part 1, 2) | 4.1.1 General UI Requirements | Inspection; Demonstration |
| IR-UI-006 | Buttons that cannot currently be used (Undo, Redo, Generate before selections are complete) shall appear disabled. | Project_Work_Division.docx (Part 3) | 4.1.1 General UI Requirements | Inspection; Demonstration |
| IR-HW-001 | **Camera:** the application shall use the device Camera to capture a room photo when the user chooses Camera. | MAD-proposal.docx §4; Project_Work_Division.docx (Part 2) | 4.2 Hardware Interface Requirements | Test; Demonstration |
| IR-HW-002 | **Device storage:** the application shall store the original photo and generated images in the application's local storage, and shall write a downloaded copy into the Gallery storage area. | Project_Work_Division.docx (Part 2, 4) | 4.2 Hardware Interface Requirements | Test; Demonstration |
| IR-HW-003 | **Display:** the application shall display photographs, generated images and the comparison slider on the device screen. Supported screen sizes and densities are TBD. | SRS-proposed (no direct source statement) | 4.2 Hardware Interface Requirements | Test; Demonstration |
| IR-HW-004 | **Touchscreen:** all interaction (taps, scrolling lists, dragging the comparison slider, bottom sheet interaction) shall be possible by touch. | Project_Work_Division.docx (Part 1) | 4.2 Hardware Interface Requirements | Test; Demonstration |
| IR-HW-005 | On a device without a usable Camera, the Gallery method shall remain available. | SRS-proposed (no direct source statement) | 4.2 Hardware Interface Requirements | Test; Demonstration |
| IR-SW-001 | Firebase Authentication: The application shall use Firebase Authentication through `AuthManager` for sign up, login, logout and current user identification. | MAD-proposal.docx §6; Project_Work_Division.docx (Part 1) | 4.3 Software Interface Requirements | Inspection |
| IR-SW-002 | Cloud Firestore: The application shall use Cloud Firestore through `DesignRepository` (`saveDesign`, `getUserDesigns`, `setFavorite`, `deleteDesign`) to store design details under `users/{uid}/designs/{designId}`, protected by security rules that limit each user to their own designs. | MAD-proposal.docx §6; Project_Work_Division.docx (Part 4) | 4.3 Software Interface Requirements | Inspection |
| IR-SW-003 | AI image-generation API: The application shall send the original photo and prompt to the selected image-to-image AI API through `AiApiService` and `AiClient` and receive a generated image or an error. The provider is TBD. | MAD-proposal.docx §6; Project_Work_Division.docx (Part 2) | 4.3 Software Interface Requirements | Inspection |
| IR-SW-004 | Android MediaStore: `LocalImageStore` shall use MediaStore to copy the final image to the phone Gallery. | Project_Work_Division.docx (Part 4) | 4.3 Software Interface Requirements | Inspection |
| IR-SW-005 | Android FileProvider: `ShareHelper` shall use FileProvider with `ACTION_SEND` to share an image with other applications. | Project_Work_Division.docx (Part 4) | 4.3 Software Interface Requirements | Inspection |
| IR-SW-006 | Android Gallery and Camera: `ImagePickerHelper` shall use the Android Gallery and Camera interfaces to obtain a photo, including the necessary permission requests. | Project_Work_Division.docx (Part 2) | 4.3 Software Interface Requirements | Inspection |
| IR-SW-007 | Glide: The application shall use Glide to display images, including in `DesignAdapter`. | MAD-proposal.docx §6; Project_Work_Division.docx (Part 3, 4) | 4.3 Software Interface Requirements | Inspection |
| IR-SW-008 | Retrofit or OkHttp: The AI call shall be implemented with Retrofit (`AiApiService`) or OkHttp. The choice is TBD. | MAD-proposal.docx §6; Project_Work_Division.docx (Part 2) | 4.3 Software Interface Requirements | Inspection |
| IR-SW-009 | Firebase Storage (conditional): Firebase Storage shall be used for images only if the team decides it is available and adopts it for the project (OI-03). It is not a confirmed interface. | MAD-proposal.docx §6; Project_Work_Division.docx (Part 4) | 4.3 Software Interface Requirements | Inspection |
| IR-COM-001 | The application shall use internet communication for Firebase Authentication, Cloud Firestore and the AI API. The application is not required to generate designs offline. | MAD-proposal.docx §6 | 4.4 Communication Interface Requirements | Inspection; Test |
| IR-COM-002 | Communication with the selected AI service and with Firebase shall use HTTPS wherever the service supports or requires it. | SRS-proposed (no direct source statement) | 4.4 Communication Interface Requirements | Inspection; Test |
| IR-COM-003 | Each AI request shall carry the original room image and the prompt; each AI response shall deliver either the generated image or an error. The endpoint, authentication method, request format, response format and JSON schema are provider-specific and TBD (OI-05). | Project_Work_Division.docx (Part 2) | 4.4 Communication Interface Requirements | Inspection; Test |
| IR-COM-004 | AI requests shall be made asynchronously (see FR-AI-007). | Project_Work_Division.docx (Part 2) | 4.4 Communication Interface Requirements | Inspection; Test |
| IR-COM-005 | Network, timeout, usage-limit and API errors shall be handled as specified in Section 3.10. | Project_Work_Division.docx (Part 2) | 4.4 Communication Interface Requirements | Inspection; Test |
| IR-COM-006 | A request timeout shall be configured on the HTTP client. Its duration is TBD (OI-14). | Project_Work_Division.docx (Part 2) | 4.4 Communication Interface Requirements | Inspection; Test |
| NFR-PERF-001 | Photos shall be resized (longest side about 1024 pixels) before being sent to the AI service so that uploading is faster. | Project_Work_Division.docx (Part 2) | 5.1 Performance | Test: upload a very large photo and inspect the resized file dimensions; Inspection of `ImagePickerHelper` |
| NFR-PERF-002 | AI requests shall run on a background thread. | Project_Work_Division.docx (Part 2) | 5.1 Performance | Inspection of `AiClient`; Test: the UI stays responsive during generation |
| NFR-PERF-003 | A loading indicator shall be displayed for every AI operation (generation, customization, regeneration). | Project_Work_Division.docx (Part 2, 3) | 5.1 Performance | Demonstration |
| NFR-PERF-004 | Images shall be displayed with Glide, including in History and Favorites lists, to load and show images efficiently. | MAD-proposal.docx §6; Project_Work_Division.docx (Part 4) | 5.1 Performance | Inspection of `DesignAdapter` and screens |
| NFR-PERF-005 | Network access, image decoding and resizing, and file copying shall not block the UI thread. | Project_Work_Division.docx (Part 2) | 5.1 Performance | Inspection; Test on a real phone |
| NFR-SEC-001 | User authentication shall be performed by Firebase Authentication; the application shall not implement its own password storage. | MAD-proposal.docx §6; Project_Work_Division.docx (Part 1) | 5.2 Security | Inspection of `AuthManager` |
| NFR-SEC-002 | Designs shall be stored under the owner's path `users/{uid}/designs/{designId}` and Firestore security rules shall allow each user to read and write only their own designs. | Project_Work_Division.docx (Part 4) | 5.2 Security | Inspection of rules; Test with two accounts |
| NFR-SEC-003 | Firestore security rules shall deny access to unauthenticated requests. | Project_Work_Division.docx (Part 4) | 5.2 Security | Test: attempt access without login |
| NFR-SEC-004 | The AI API key shall be stored in `local.properties` and read through `ApiConfig`, and shall not be present in the GitHub repository (ensuring repository hygiene). Reverse-engineering protection via a backend proxy is an architectural consideration for future release (OI-33). | Project_Work_Division.docx (Part 2, Rules) | 5.2 Security | Inspection of repository and history |
| NFR-SEC-005 | No other secret shall be uploaded to a public repository. Whether `google-services.json` is committed is TBD (OI-24). | Project_Work_Division.docx (Team Rules and Shared Names) | 5.2 Security | Inspection of repository |
| NFR-SEC-006 | Password fields shall mask the typed characters. | SRS-proposed (no direct source statement) | 5.2 Security | Demonstration |
| NFR-SEC-007 | User images shall be kept in the application's local storage and shall leave it only through the user-initiated actions Generate (to the AI service), Download (to the Gallery) and Share (to another application). | Project_Work_Division.docx (Part 4) | 5.2 Security | Inspection; Analysis |
| NFR-SEC-008 | Communication with external services shall use HTTPS where supported (IR-COM-002). | SRS-proposed (no direct source statement) | 5.2 Security | Inspection |
| NFR-REL-001 | The application shall handle no internet, timeout, API usage limit, API errors and failed image generation without crashing, for generation, customization and regeneration. | Project_Work_Division.docx (Part 2, 3) | 5.3 Reliability | Test: disable internet during each operation; simulate error responses |
| NFR-REL-002 | A failed request shall leave the version list, the displayed image and the user's selections unchanged. | Project_Work_Division.docx (Part 3) | 5.3 Reliability | Test |
| NFR-REL-003 | Rotating the device on `ResultActivity` shall not lose the result. | Project_Work_Division.docx (Part 3) | 5.3 Reliability | Test: rotate during result display and after several undo/redo steps |
| NFR-REL-004 | If Firebase (Authentication or Firestore) is unavailable, the application shall display a message and shall not crash. | SRS-proposed (no direct source statement) | 5.3 Reliability | Test: block network during login and save |
| NFR-REL-005 | A denied permission, a cancelled picker or a missing or unreadable image file shall not crash the application. | Project_Work_Division.docx (Part 2) | 5.3 Reliability | Test |
| NFR-REL-006 | Try Again shall allow recovery from a failed request without restarting the application. | Project_Work_Division.docx (Part 2) | 5.3 Reliability | Test |
| NFR-USA-001 | Each of the four main areas (New Design, History, Favorites, Profile) shall be reachable with one tap from `HomeActivity`. | Project_Work_Division.docx (Part 1) | 5.4 Usability | Demonstration |
| NFR-USA-002 | After a photo, room type and style are selected, generation shall start with a single tap on Generate. | Project_Work_Division.docx (Part 2) | 5.4 Usability | Demonstration |
| NFR-USA-003 | Every error condition in Section 3.10 shall show a message in plain language and, for generation failures, a Try Again button. | Project_Work_Division.docx (Part 2) | 5.4 Usability | Test; Demonstration |
| NFR-USA-004 | AI operations shall show a progress indicator and a "Please wait" message. | Project_Work_Division.docx (Part 2) | 5.4 Usability | Demonstration |
| NFR-USA-005 | The four navigation tabs and the eight Result screen buttons shall be identifiable by text labels. | Project_Work_Division.docx (Part 1, 3) | 5.4 Usability | Inspection of layouts |
| NFR-USA-006 | Gallery and Camera selection shall each be available with one tap on `NewDesignActivity`. | Project_Work_Division.docx (Part 2) | 5.4 Usability | Demonstration |
| NFR-USA-007 | Undo and Redo shall be visibly disabled when unavailable. | Project_Work_Division.docx (Part 3) | 5.4 Usability | Demonstration |
| NFR-USA-008 | The comparison slider shall be operable by dragging. | Project_Work_Division.docx (Part 1) | 5.4 Usability | Demonstration |
| NFR-USA-009 | Customization options shall be selectable from simple choices (MAD §4: "simple options"). | MAD-proposal.docx §4 | 5.4 Usability | Demonstration |
| NFR-MNT-001 | The code shall be organised into package folders so that each project part has its own screens and classes. | Project_Work_Division.docx (Overview); Project_Work_Division.docx (Part 1) | 5.5 Maintainability | Inspection |
| NFR-MNT-002 | The six shared Intent extra names shall be defined once in `Constants` and used from there by all screens. | Project_Work_Division.docx (Part 1)Rules | 5.5 Maintainability | Inspection |
| NFR-MNT-003 | `BeforeAfterView`, `PromptBuilder` and `AiClient` shall be implemented once and reused by other screens. | Project_Work_Division.docx (Part 1, 2, 3) | 5.5 Maintainability | Inspection |
| NFR-MNT-004 | Responsibilities shall be separated: authentication in `AuthManager`; AI access in `AiApiService`, `AiClient`, `ApiConfig`; prompt text in `PromptBuilder`; Firestore access in `DesignRepository`; local images and Gallery copy in `LocalImageStore`; sharing in `ShareHelper`; list display in `DesignAdapter`. | Project_Work_Division.docx (Part 1, 2, 3, 4) | 5.5 Maintainability | Inspection |
| NFR-MNT-005 | The class, method and constant names specified in Sections 2.1 and 6.5 shall be used without renaming. | Project_Work_Division.docx (Team Rules and Shared Names) | 5.5 Maintainability | Inspection |
| NFR-MNT-006 | Colors, themes and styles shall be centralised in `colors.xml`, `themes.xml` and style files. | Project_Work_Division.docx (Part 1) | 5.5 Maintainability | Inspection |
| NFR-MNT-007 | Each member shall work on a separate Git branch and merge into `main` weekly; members shall not change another member's files without notice. | Project_Work_Division.docx (Team Rules and Shared Names) | 5.5 Maintainability | Inspection of repository history |
| NFR-MNT-008 | AI-provider-specific code and configuration shall be confined to `AiApiService`, `AiClient` and `ApiConfig`, so that changing the provider (TBD) does not require changes elsewhere. | Project_Work_Division.docx (Part 2) | 5.5 Maintainability | Inspection |
| NFR-MNT-009 | Naming of other classes, variables and resources shall follow one consistent convention across the project. | SRS-proposed (no direct source statement) | 5.5 Maintainability | Inspection |
| NFR-COMP-001 | The application shall run on Android devices. The minimum supported Android SDK version is TBD (OI-04) and no version is claimed here. | MAD-proposal.docx §1 | 5.6 Compatibility | Analysis; Test on the chosen target devices once defined |
| NFR-COMP-002 | The application shall be implemented in Java with XML layouts. | MAD-proposal.docx §6 | 5.6 Compatibility | Inspection |
| NFR-COMP-003 | The complete application shall be tested end to end on a real phone. | Project_Work_Division.docx (Part 1) | 5.6 Compatibility | Test |
| NFR-COMP-004 | The permission and storage handling for Camera, Gallery, download and share shall work on the Android versions the team decides to support (OI-04, OI-15). | SRS-proposed (no direct source statement) | 5.6 Compatibility | Test |
| NFR-COMP-005 | Layouts shall remain usable in portrait and when the device is rotated (see NFR-REL-003). | Project_Work_Division.docx (Part 3) | 5.6 Compatibility | Test |
| NFR-DATA-001 | The original photo shall not be overwritten, replaced or degraded by generation, customization, regeneration or download. | Project_Work_Division.docx (Part 3) | 5.7 Data Integrity | Test; Inspection |
| NFR-DATA-002 | Every generation, customization and regeneration request shall use the original photo as input (CON-09). | Project_Work_Division.docx (Part 3) | 5.7 Data Integrity | Inspection of `AiClient` calls |
| NFR-DATA-003 | Design versions shall be kept in the order in which they were generated, and the current index shall always refer to an existing version. | Project_Work_Division.docx (Part 3) | 5.7 Data Integrity | Test with several generations, undo and redo |
| NFR-DATA-004 | A saved `Design` shall contain all ten attributes defined in Section 6.2. | Project_Work_Division.docx (Part 4) | 5.7 Data Integrity | Inspection of Firestore document |
| NFR-DATA-005 | A saved design shall be stored only under the identifier of the user who saved it, and `Design.userId` shall equal the `uid` in its path. | Project_Work_Division.docx (Part 4) | 5.7 Data Integrity | Test with two accounts |
| NFR-DATA-006 | The favorite state shown in the application shall match the stored `isFavorite` value after each successful update and after restart. | Project_Work_Division.docx (Part 4) | 5.7 Data Integrity | Test |
| NFR-DATA-007 | A generated image shall be completely stored before it is added as a version or displayed as a result. | SRS-proposed (no direct source statement) | 5.7 Data Integrity | Inspection; Test |
| NFR-DATA-008 | After a successful delete, the design shall no longer be returned by `getUserDesigns`. | Project_Work_Division.docx (Part 4) | 5.7 Data Integrity | Test |
| NFR-PRIV-001 | Each user shall see only their own designs. Two accounts on the same device or in the same Firebase project shall not see each other's designs. | Project_Work_Division.docx (Part 4) | 5.8 Privacy | Test with two accounts |
| NFR-PRIV-002 | After logout, the previous user's designs shall not be displayed until a user logs in again, and a different user logging in shall see only their own designs. | SRS-proposed (no direct source statement) | 5.8 Privacy | Test |
| NFR-PRIV-003 | Saved designs shall not be shared with other users within the application; no public gallery exists in the current scope. | MAD-proposal.docx §10 | 5.8 Privacy | Analysis of scope |
| NFR-PRIV-004 | The application shall inform the user that their room photo is sent to an external AI service for generation. The exact notice wording, placement, and provider data retention / training disclosure are TBD pending provider selection (OI-29). | SRS-proposed (no direct source statement) | 5.8 Privacy | Demonstration |

---

# 12. Open Issues and Pending Decisions

The following decisions are **not** made by this SRS. They are marked TBD and must be resolved by the project team, in agreement with the instructor where the proposal says choices will be confirmed (MAD §6).

| ID | Open issue | Related requirements | Status |
|---|---|---|---|
| OI-01 | Which AI image-to-image API will be selected? To be decided after testing two or three services with the same sample room photos (quality, input image support, price, limits, free student access). | FR-AI-014, CON-06 | TBD |
| OI-02 | What are the selected API's final pricing and usage limits? (Check the provider's official site for current figures.) | FR-ERR-003, LIM-04 | TBD |
| OI-03 | Which image storage architecture will be adopted: Option A (Local app storage via `LocalImageStore`) or Option B (Firebase Storage)? Under Option A, image files are stored in persistent internal application storage (which is unaffected by routine cache clearing, but lost if app data is cleared or the app is uninstalled). Storing local file paths in Cloud Firestore does not upload or store image files in the cloud, so images cannot be viewed on another device. Firebase Storage remains an unconfirmed alternative pending team and instructor agreement. The choice remains unresolved (TBD). | CON-11, FR-SAVE-006, IR-SW-009, LIM-11, LIM-15 | TBD |
| OI-04 | What minimum Android SDK version will be supported? | NFR-COMP-001, NFR-COMP-004 | TBD |
| OI-05 | What exact API request and response formats (endpoint, authentication, parameters, JSON schema) will be used? | IR-COM-003, FR-AI-017 | TBD |
| OI-06 | Which image formats and size limits will be supported for input photos and generated images? | FR-UPL-010, FR-AI-017 | TBD |
| OI-07 | What is the minimum password length? | FR-AUTH-004 | TBD |
| OI-08 | Which colors are offered, how many can be chosen, and is color selection mandatory? | FR-COL-004 | TBD |
| OI-09 | What are the specific option values in each customization category? | FR-CUS-014 | TBD |
| OI-10 | When `addVersion()` is called after Undo, are later versions kept or discarded? | FR-UR-014 | TBD |
| OI-11 | May one result session produce several saved designs, and how are accidental duplicates prevented? | FR-SAVE-011 | TBD |
| OI-12 | Does the app ask the user to save or discard when leaving `ResultActivity` with an unsaved design? | FR-RES-016 | TBD |
| OI-13 | Is a delete confirmation shown, and are local image files removed when a design is deleted? | FR-DET-009 | TBD |
| OI-14 | What are the request timeout durations and the retry policy? | FR-ERR-002, FR-ERR-012, IR-COM-006 | TBD |
| OI-15 | Which Android permissions are needed on each supported Android version for Camera, Gallery and Download? | FR-UPL-004, FR-DL-008 | TBD |
| OI-16 | What are the file name, Gallery folder and image format for downloads? | FR-DL-008 | TBD |
| OI-17 | How is the selected design passed to `DesignDetailActivity`? | FR-DET-010 | TBD |
| OI-18 | Where is the user's name stored (Firebase Authentication profile or Firestore)? | FR-AUTH-007, FR-PROF-001 | TBD |
| OI-19 | What are the data types of `Design.colors`, `Design.createdAt` and the Intent extra values, and the values of the constants? | Section 6.2, Section 6.5 | TBD |
| OI-20 | Are previously selected customization options retained when `CustomizeBottomSheet` is reopened? | FR-CUS-014 | TBD |
| OI-21 | Does Regenerate vary the prompt, or only repeat the same request? | FR-REG-005 | TBD |
| OI-22 | Can the user cancel a generation request in progress? | FR-ERR-012 | TBD |
| OI-23 | How long is the splash displayed, and what happens at launch when the app is offline with an existing session? | FR-SPL-007 | TBD |
| OI-24 | Is `google-services.json` committed to the repository? | NFR-SEC-005 | TBD |
| OI-25 | What are the parameter types of `BeforeAfterView.setImages(original, generated)`? | FR-CMP-003 | TBD |
| OI-26 | Under Option A (local storage via `LocalImageStore`), how should the application handle missing local image files when persistent internal files are unavailable (e.g., after the user clears app data in system settings, uninstalls and reinstalls the app, or logs into their account on a different device)? The confirmed baseline displays a placeholder in the UI (`FR-HIST-009`, `FR-DET-008`) without crashing; the exact placeholder graphic, caching policy, and recovery messaging are TBD. | Section 6.4, FR-HIST-009, FR-DET-008, LIM-15 | TBD |
| OI-27 | Are generated images of unsaved designs cleaned up from app storage, and when? | Section 6.6 | TBD |
| OI-28 | What is the behavior of saving, favoriting and deleting when Firestore is offline? | FR-SAVE-009, FR-FAV-007 | TBD |
| OI-29 | What are the selected AI provider's data retention and model training policies regarding uploaded room photos, and what specific privacy notice wording and consent flow will be displayed to the user? (Unresolved pending provider selection). | NFR-PRIV-004 | TBD |
| OI-30 | Retrofit or OkHttp; final confirmation of all MAD §6 technology choices with the instructor. | FR-AI-006, CON-04, CON-12 | TBD |
| OI-31 | Supported screen sizes and whether landscape orientation is supported (rotation must not lose the result). | IR-HW-003, NFR-COMP-005 | TBD |
| OI-32 | Reconciling Proposal Promise of Customized Version History with Work Division Baseline: The original proposal (MAD §4) explicitly promises that Design History allows users to "Open earlier designs and their customized versions." However, the confirmed Work Division baseline (PWD P4) defines the `Design` entity with a single `generatedImagePath` attribute and in-memory session version management (`DesignVersionManager` in PWD P3). The SRS maintains this single-image model as the confirmed baseline architecture without inventing unapproved collections, schemas, or classes. The following architectural decisions remain unresolved (TBD) pending formal team and instructor agreement: (1) Whether each customized design version produced during a session should be saved as an independent `Design` document in Firestore (enabling history to show all customized versions as individual entries); (2) Whether Design History displays only explicitly saved final designs; (3) Whether the application should support reloading and reopening the interactive multi-version undo/redo stack after the application is closed and reopened (which would require persisting the session version list across restarts). Until resolved, saving persists the single currently displayed generated image, and undo/redo remains session-scoped. | FR-SAVE-001, FR-SAVE-011, FR-HIST-001, FR-UR-012, Section 6.2, MAD §4, PWD P3, P4 | TBD |
| OI-33 | API Key Protection in Distributed Builds: Storing the API key in `local.properties` protects repository hygiene against Git exposure, but does not secure client-side API keys in distributed APKs. Should a backend proxy (e.g., Firebase Cloud Function) be evaluated as a future security enhancement for production releases? | CON-08, FR-AI-013, NFR-SEC-004 | TBD |

---

# 13. Future Enhancements

The following enhancements are listed in the proposal (MAD §10). They are **outside the current project scope** and are not requirements of this SRS. The proposal states that extra features are added only if time allows (MAD §11).

| # | Future enhancement |
|---|---|
| FE-01 | 3D room visualization (3D view of the room) |
| FE-02 | Room measurements |
| FE-03 | Furniture size tools |
| FE-04 | Estimated redesign costs |
| FE-05 | Links to similar real furniture and decor products |
| FE-06 | Additional room types |
| FE-07 | Additional design styles |
| FE-08 | Additional languages |
| FE-09 | Community gallery |
| FE-10 | Advice from professional designers |

---

*End of Software Requirements Specification – AI Interior Design Mobile Application, Version 1.2.*
