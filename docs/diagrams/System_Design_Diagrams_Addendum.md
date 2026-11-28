# SYSTEM DESIGN DIAGRAMS ADDENDUM

## AI INTERIOR DESIGN – MOBILE APPLICATION
*“Smart Designs for Better Spaces”*

---

## Document Control

| Item | Details |
|---|---|
| **University** | Shifa Tameer-e-Millat University |
| **Department** | Department of Computing |
| **Course** | Mobile Application Development |
| **Semester** | 5th Semester |
| **Instructor** | Sir Shaban |
| **Product** | AI Interior Design Mobile Application |
| **Platform** | Android (API 24+ / 26+ TBD - OI-04) |
| **Development Technology** | Android Studio, Java and XML |
| **Document** | System Design Diagrams Addendum |
| **Version** | 1.1 |
| **Date** | 27 November 2026 |
| **Status** | Revised — Pending Review |
| **Diagram Delivery Directory** | `05_System_Design_Diagrams/` |
| **Primary Reference Documents** | Software Design Specification (SDS v1.0), Software Requirements Specification (SRS v1.2), Product Requirements Document (PRD v1.0), Project Work Division |

### Project Team

| # | Team Member | Registration Number | Project Responsibility & Assigned Modules |
|---|---|---|---|
| 1 | **Laraib Safdar** | BSCS-24F-0193 | **Part 1:** App Setup, Firebase Auth, `SplashActivity`, `LoginActivity`, `SignupActivity`, `AuthManager`, `HomeActivity` (BottomNav), `ProfileFragment`, `BeforeAfterView` widget, centralized styling (`colors.xml`), end-to-end integration testing. |
| 2 | **Muhammad Usman Siddique** | BSCS-24F-0204 | **Part 2:** `NewDesignActivity`, `ImagePickerHelper` (Gallery/Camera, EXIF, downscale to ~1024px), Room Type, Style, Color selectors, `PromptBuilder`, `ApiConfig` (`local.properties`), `AiClient` & `AiApiService` (HTTP multipart, timeout, retry), 6 Intent Extras. |
| 3 | **Haris Faisal** | BSCS-24F-0190 | **Part 3:** `ResultActivity`, `BeforeAfterView` integration, `CustomizeBottomSheet` (6 categories), `CustomOptions`, original-photo re-prompting enforcement, `DesignVersionManager` (in-memory stack, Undo/Redo), Save/Download/Share wiring. |
| 4 | **Dildar Ali** | BSCS-24F-0213 | **Part 4:** `Design` entity model, Cloud Firestore rules & repository (`users/{uid}/designs/{id}`), `LocalImageStore` (internal disk I/O, MediaStore export), `HistoryFragment`, `FavoritesFragment`, `DesignAdapter`, `DesignDetailActivity`, `ShareHelper`. |

---

## Table of Contents

- [1. Document Purpose & Audit Scope](#1-document-purpose--audit-scope)
- [2. Scope and Boundary Definition](#2-scope-and-boundary-definition)
- [3. Authoritative Source Documents & Version Baseline](#3-authoritative-source-documents--version-baseline)
- [4. Diagram Inventory & File Register](#4-diagram-inventory--file-register)
- [5. Technical Purpose and Detailed Breakdown of Each Diagram](#5-technical-purpose-and-detailed-breakdown-of-each-diagram)
  - [5.1 Diagram 1: System Architecture Diagram](#51-diagram-1-system-architecture-diagram)
  - [5.2 Diagram 2: Component Diagram](#52-diagram-2-component-diagram)
  - [5.3 Diagram 3: Use Case Diagram](#53-diagram-3-use-case-diagram)
  - [5.4 Diagram 4: AI Image Generation Sequence Diagram](#54-diagram-4-ai-image-generation-sequence-diagram)
  - [5.5 Diagram 5: Customization Sequence Diagram](#55-diagram-5-customization-sequence-diagram)
  - [5.6 Diagram 6: Activity Workflow Diagram](#56-diagram-6-activity-workflow-diagram)
  - [5.7 Diagram 7: Database ERD & Storage Model](#57-diagram-7-database-erd--storage-model)
  - [5.8 Diagram 8: Deployment Diagram](#58-diagram-8-deployment-diagram)
  - [5.9 Diagram 9: Detailed UML Class Diagram](#59-diagram-9-detailed-uml-class-diagram)
  - [5.10 Diagram 10: Application Navigation Flow Diagram](#510-diagram-10-application-navigation-flow-diagram)
  - [5.11 Diagram 11: Data Flow Diagram (DFD Level 0 & Level 1)](#511-diagram-11-data-flow-diagram-dfd-level-0--level-1)
  - [5.12 Diagram 12: Design Saving and History Workflow](#512-diagram-12-design-saving-and-history-workflow)
- [6. Diagramming and Notation Standards](#6-diagramming-and-notation-standards)
- [7. Architectural Assumptions and Operating Environment](#7-architectural-assumptions-and-operating-environment)
- [8. Confirmed vs. Proposed Architectural Decisions](#8-confirmed-vs-proposed-architectural-decisions)
- [9. Detailed Open Issues & TBD Design Decisions Register](#9-detailed-open-issues--tbd-design-decisions-register)
- [10. Requirements Traceability Matrix](#10-requirements-traceability-matrix)
- [11. Diagram Validation & Quality Assurance Checklist](#11-diagram-validation--quality-assurance-checklist)
- [12. Revision History and Formal Sign-Off](#12-revision-history-and-formal-sign-off)

---

# 1. Document Purpose & Audit Scope

This document serves as the formal architectural addendum for **Version 1.1** of the System Design Diagrams package for the **AI Interior Design Mobile Application**. It provides structural context, technical definitions, boundary specifications, and design rationale for all twelve (12) system design diagrams delivered in the `05_System_Design_Diagrams/` directory.

### Key Version 1.1 Technical Corrections:
1. **Open Issue Realignment:** Corrected mislabeled references. API key protection and the proposed backend proxy are formally aligned to **OI-33** (preserving **OI-25** for `BeforeAfterView.setImages()` parameter types).
2. **Storage Decision Clarification:** Accurately classified **Option A** (`LocalImageStore`) as the *Planned Implementation Baseline (Pending Approval)* and **Option B** (`Firebase Storage`) as the *Proposed Alternative* under unresolved decision **OI-03**. Accurately documented that local filesystem paths stored in Cloud Firestore cannot retrieve image files from another physical device.
3. **Granular Firestore Security Rules:** Overhauled the Firestore security design. Eliminated the flawed, broad `allow read, write` rule from SDS §6.3, replacing it with separate, defense-in-depth `read`, `create`, `update`, and `delete` authorization policies that enforce document path matching, immutable ownership, and cross-user data isolation.
4. **Authentic NoSQL Terminology:** Removed relational SQL concepts (such as "foreign key") from the Firestore data model. Modeled the document path `users/{uid}/designs/{designId}` using native NoSQL document and subcollection semantics.
5. **Generative Invariant Precision:** Realigned the customization sequence and activity workflow to explicitly cite **FR-CUS-006** and **FR-CUS-007** (which govern the original-image input invariant), while citing **FR-CUS-005** for prompt construction using the confirmed method `PromptBuilder.build(...)`.
6. **Draw.io Clean HTML Encoding:** Fixed HTML attribute encoding in all `.drawio` XML source files, eliminating double-escaped entities (`&amp;lt;b&amp;gt;`) so that labels, titles, and notes render crisply and natively in diagrams.net without displaying literal HTML tags.

---

# 2. Scope and Boundary Definition

The diagrams within this package cover the complete end-to-end software architecture across four tiers:
- **Presentation Tier:** 7 Activities, 3 Fragments, custom split-slider widget `BeforeAfterView`, and modal `CustomizeBottomSheet`.
- **Business Logic Tier:** `AuthManager`, `ImagePickerHelper`, `PromptBuilder`, `DesignVersionManager`, and `CustomOptions`.
- **Data & Network Tier:** `DesignRepository`, `LocalImageStore`, `AiClient`, `AiApiService`, `ApiConfig`, and `ShareHelper`.
- **External Services Tier:** Google Firebase Authentication, Cloud Firestore NoSQL Database, third-party Image-to-Image AI Generative Provider, and Android OS Services (`MediaStore`, `FileProvider`, Camera, and Photo Picker).

---

# 3. Authoritative Source Documents & Version Baseline

All architectural diagrams and technical specifications in this package are derived strictly from:
1. **Approved Project Proposal (`MAD-proposal.docx`)**, November 2026.
2. **Approved Project Work Division (`Project_Work_Division.docx`)**, November 2026.
3. **Software Requirements Specification (`SRS.md` Version 1.2)**, Approved 27 November 2026.
4. **Software Design Specification (`SDS.md` Version 1.0)**, Approved 27 November 2026.
5. **Product Requirements Document (`PRD.md` Version 1.0)**, Approved 27 November 2026.

---

# 4. Diagram Inventory & File Register

All twelve diagrams are maintained in three synchronized formats inside `05_System_Design_Diagrams/`:

| # | Technical Diagram Title | Draw.io XML Source | Scalable Vector SVG | High-Res Raster PNG | UML / Notation Type | Primary Focus |
|:---:|---|---|---|---|:---:|---|
| **01** | System Architecture Diagram | `01_system_architecture.drawio` | `01_system_architecture.svg` | `01_system_architecture.png` | Layered Architecture | Multi-layer client model, security boundaries & cloud integrations |
| **02** | Component Diagram | `02_component_diagram.drawio` | `02_component_diagram.svg` | `02_component_diagram.png` | UML 2.5 Component | 17 system components across 4 team work divisions & dependencies |
| **03** | Use Case Diagram | `03_use_case_diagram.drawio` | `03_use_case_diagram.svg` | `03_use_case_diagram.png` | UML 2.5 Use Case | 5 actors, 15 use cases, `<<include>>` & `<<extend>>` associations |
| **04** | AI Generation Sequence | `04_ai_generation_sequence_diagram.drawio` | `04_ai_generation_sequence_diagram.svg` | `04_ai_generation_sequence_diagram.png` | UML 2.5 Sequence | Ingestion, downscaling, prompt synthesis, AI call, 6 Intent Extras |
| **05** | Customization Sequence | `05_customization_sequence_diagram.drawio` | `05_customization_sequence_diagram.svg` | `05_customization_sequence_diagram.png` | UML 2.5 Sequence | 6 styling categories, ORIGINAL photo re-prompting, version stack |
| **06** | Activity Workflow Diagram | `06_activity_workflow_diagram.drawio` | `06_activity_workflow_diagram.svg` | `06_activity_workflow_diagram.png` | UML 2.5 Activity | 4 swimlanes, decision diamonds, generation branches, loopbacks |
| **07** | Database ERD & Storage Model | `07_database_erd.drawio` | `07_database_erd.svg` | `07_database_erd.png` | NoSQL ERD & Storage | Firestore `users/{uid}/designs/{id}`, Option A vs B, Security Rules |
| **08** | Deployment Diagram | `08_deployment_diagram.drawio` | `08_deployment_diagram.svg` | `08_deployment_diagram.png` | UML 2.5 Deployment | Android OS node, APK artifact, Firebase Cloud, AI Cloud, Proxy |
| **09** | Detailed UML Class Diagram | `09_class_diagram.drawio` | `09_class_diagram.svg` | `09_class_diagram.png` | UML 2.5 Class | 17 classes, packages, attributes, methods, OOP relationships |
| **10** | Navigation Flow Diagram | `10_navigation_flow_diagram.drawio` | `10_navigation_flow_diagram.svg` | `10_navigation_flow_diagram.png` | State / Screen Flow | Screens SCR-01 to SCR-13, modals, dialogs, back-stack rules |
| **11** | Data Flow Diagram (DFD 0 & 1) | `11_data_flow_diagram.drawio` | `11_data_flow_diagram.svg` | `11_data_flow_diagram.png` | Gane-Sarson / DFD | Context Diagram (Level 0) + 5 Functional Processes & Stores (Level 1) |
| **12** | Saving & History Workflow | `12_saving_and_history_workflow.drawio` | `12_saving_and_history_workflow.svg` | `12_saving_and_history_workflow.png` | UML 2.5 Sequence | Active save, Firestore query, RecyclerView binding, deletion cleanup |

---

# 5. Technical Purpose and Detailed Breakdown of Each Diagram

### 5.1 Diagram 1: System Architecture Diagram
- **Focus:** Complete layered structure of the Android application and remote services.
- **Key Technical Details:**
  - Client Runtime Environment: Android Smartphone running Android API 24+ / 26+ TBD (**OI-04**).
  - Storage Option A (`LocalImageStore`) labeled as: `PLANNED BASELINE — PENDING TEAM/INSTRUCTOR APPROVAL (OI-03)`. Explicitly notes that local paths in Firestore do not sync bitmaps across physical devices (**OI-26**).
  - Storage Option B (`Firebase Storage`) labeled as: `PROPOSED ALTERNATIVE (OI-03)`.
  - API Key Security: Clarifies that `local.properties` protects repository hygiene on GitHub but does not make a client-side key secret after compilation into an APK. Depicts the **Backend API Proxy Gateway** as a proposed production architecture under **OI-33**.
  - Highlights the original-photo invariant under **FR-CUS-006** and **FR-CUS-007**.

### 5.2 Diagram 2: Component Diagram
- **Focus:** Object-oriented component decomposition across the four equal team divisions.
- **Key Technical Details:**
  - **Part 1 (Laraib Safdar):** `AuthManager`, `BeforeAfterView` (parameters TBD under **OI-25**), and `HomeNavigationComponent`.
  - **Part 2 (Muhammad Usman Siddique):** `ImagePickerHelper` (downscaling to ~1024px), `PromptBuilder` (method `build(...)`), `AiClient`, `AiApiService`, and `ApiConfig` (secret hygiene under **OI-33**).
  - **Part 3 (Haris Faisal):** `ResultActivity`, `CustomizeBottomSheet`, `CustomOptions` (6 styling categories), and `DesignVersionManager` (in-memory session stack).
  - **Part 4 (Dildar Ali):** `Design` (Entity POJO), `DesignRepository`, `LocalImageStore` (Option A baseline), `ShareHelper`, and `DesignAdapter`.
  - Preserves the 6-key Intent Extras contract between Part 2 and Part 3.

### 5.3 Diagram 3: Use Case Diagram
- **Focus:** System boundary, actors, and functional use cases.
- **Key Technical Details:**
  - Actors: Primary human user and four external system actors (Firebase Auth, Cloud Firestore, External AI Service, and Android OS Services).
  - Models core use cases (UC-01 to UC-15) with strict UML `<<include>>` and `<<extend>>` semantics.
  - Highlights that `UC-07` (Customize Design) and `UC-08` (Regenerate Design) mandate re-submitting the original room photo per **FR-CUS-006** and **FR-CUS-007**.

### 5.4 Diagram 4: AI Image Generation Sequence Diagram
- **Focus:** Execution flow for initial generation.
- **Key Technical Details:**
  - Client-side aspect-ratio downscaling to approximately 1024 px on the longest side via `ImagePickerHelper`.
  - Prompt compilation via `PromptBuilder.build(roomType, style, colors, null)`.
  - Asynchronous network dispatch via `AiClient` and `AiApiService` using multipart/form-data. The endpoint is marked illustrative/TBD per **OI-01** and **OI-05**.
  - Caches generated bitmap in `LocalImageStore` under Option A baseline and transitions to `ResultActivity` with 6 Intent extras.
  - Includes Alt Fragment for error handling and retry dialogs.

### 5.5 Diagram 5: Customization Sequence Diagram
- **Focus:** Iterative styling cycle, prompt re-synthesis, and in-memory version tracking.
- **Key Technical Details:**
  - **MANDATORY INVARIANT:** Step 12 explicitly transmits `EXTRA_ORIGINAL_PATH` (the downscaled original room photo) to `AiClient` per **FR-CUS-006** and **FR-CUS-007**. Passing a previously generated image is strictly forbidden.
  - Calls `PromptBuilder.build(roomType, style, colors, customOptions)` per **FR-CUS-005**.
  - Pushes newly generated bitmap to `DesignVersionManager.addVersion()`, advances pointer, and clears forward redo branch per **OI-10**.
  - Documents that persistent multi-version history across app restarts remains an unresolved decision (**OI-32**).

### 5.6 Diagram 6: Activity Workflow Diagram
- **Focus:** Complete operational flowchart across four vertical swimlanes.
- **Key Technical Details:**
  - Swimlanes: `User Interactions`, `Android Presentation Layer`, `Business Logic & Storage`, and `External Cloud & AI Services`.
  - Captures authentication checks, input validation, generation branches, and error recovery.
  - Features circular loopbacks for Customization, Regeneration, and Undo/Redo version navigation without redundant network requests.

### 5.7 Diagram 7: Database ERD & Storage Model
- **Focus:** Cloud Firestore NoSQL document hierarchy, entity schema, and security rules.
- **Key Technical Details:**
  - Document path: `users/{uid}/designs/{designId}`.
  - Removes relational "foreign key" phrasing; identifies `userId` as Document Owner UID matching the document path.
  - All 10 confirmed fields of the `Design` POJO detailed, including `createdAt : Long` (Unix epoch milliseconds).
  - Exactly two composite indexes justified by actual repository queries (`userId ASC, createdAt DESC` and `userId ASC, isFavorite ASC, createdAt DESC`).
  - Storage Model: Details Option A as the planned baseline (no cross-device sync) vs. Option B as the proposed alternative.
  - Security Rules: Replaces the broad `allow read, write` rule with granular `read`, `create`, `update`, and `delete` authorization policies.

### 5.8 Diagram 8: Deployment Diagram
- **Focus:** Physical runtime nodes, execution environments, software artifacts, and security boundaries.
- **Key Technical Details:**
  - Nodes: Android Smartphone (`<<device>>`), Android OS Platform (`<<execution environment>>`), Firebase Cloud (`<<cloud environment>>`), and External AI Provider Cloud.
  - Identifies Trust Boundary 1 (Android Linux UID application sandbox) and Trust Boundary 2 (Cloud Firestore security rules).
  - Accurately references **OI-33** for the proposed Backend API Proxy Gateway to protect API secrets from APK extraction.

### 5.9 Diagram 9: Detailed UML Class Diagram
- **Focus:** Object-oriented structural specification of all 17 system classes.
- **Key Technical Details:**
  - Clean separation across three packages: `ui & view`, `logic & service`, and `data & storage`.
  - Captures exact method signatures, including `PromptBuilder.build(...)` and `BeforeAfterView.setImages(...)` (parameter types TBD under **OI-25**).
  - Explicitly documents OOP relationships: Aggregations, Compositions, Associations, and Dependencies.

### 5.10 Diagram 10: Application Navigation Flow Diagram
- **Focus:** State transitions, lifecycle flows, and back-stack handling across all 13 application screens (`SCR-01` to `SCR-13`).
- **Key Technical Details:**
  - Screen transitions for onboarding, authentication, main navigation tabs, generation overlay, customization bottom sheet, and design detail view.
  - Documents Intent flags (`FLAG_ACTIVITY_NEW_TASK`, `CLEAR_TOP`) and back-stack destruction rules.

### 5.11 Diagram 11: Data Flow Diagram (DFD Level 0 & Level 1)
- **Focus:** Functional data transformations and information flows.
- **Key Technical Details:**
  - **Level 0 Context Diagram:** Central system process boundary interacting with User, Firebase Auth, AI Engine, and Cloud Firestore.
  - **Level 1 Detailed DFD:** Five functional processes (1.0 Auth, 2.0 Ingest, 3.0 Generate, 4.0 Manage Session, 5.0 Persist & Export) and three data stores (D1 Local Files, D2 Cloud Firestore, D3 MediaStore).
  - Enforces that Process 4.0 feeds the stored original photo from D1 back into Process 3.0 per **FR-CUS-006** and **FR-CUS-007**.

### 5.12 Diagram 12: Design Saving and History Workflow
- **Focus:** Sequence flow for design persistence, history retrieval, favorite toggling, and deletion cleanup.
- **Key Technical Details:**
  - Details transition from temporary bitmap cache to permanent internal storage (`generated_<id>.jpg`) via `LocalImageStore.persistGeneratedImage()`.
  - Documents Firestore query execution (`orderBy("createdAt", DESCENDING)`) and asynchronous binding to `RecyclerView` via `DesignAdapter`.
  - Shows two-phase deletion cleanup: deleting the Firestore metadata document and purging physical files from internal app storage.

---

# 6. Diagramming and Notation Standards

To guarantee professional visual contrast and strict UML 2.5 compliance:
- **Clean HTML Attribute Encoding:** All `.drawio` files utilize native HTML attributes with zero double-escaped entities (`&amp;lt;`), ensuring that bold headers, subtitles, and bullet points render natively in diagrams.net.
- **Semantic Color Palette:**
  - *Presentation Tier:* `#E8F0FE` fill, `#1A73E8` stroke, `#174EA6` text.
  - *Business Logic Tier:* `#E6F4EA` fill, `#1E8E3E` stroke, `#0D652D` text.
  - *Data & Storage Tier:* `#F3E8FD` fill, `#9334E6` stroke, `#681DA8` text.
  - *Firebase Cloud Tier:* `#FEF7E0` fill, `#F9AB00` stroke, `#B06000` text.
  - *External AI Generative Tier:* `#FCE8E6` fill, `#D93025` stroke, `#A50E0E` text.
  - *Proposed / Unresolved Alternatives:* `#FFF9C4` fill, `#F57F17` dashed stroke, `#E65100` text.
- **Connectors & Routing:** Orthogonal lines with zero cross-line collisions. Dashed lines indicate asynchronous returns, includes/extends, or proposed components.
- **Typography:** Standard cross-platform sans-serif stack (`-apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif`).

---

# 7. Architectural Assumptions and Operating Environment

1. **Client Platform:** Android 7.0+ (API Level 24) or Android 8.0+ (API Level 26 TBD under **OI-04**), running on physical Android smartphones in portrait orientation.
2. **Network Security:** All external network communications with Firebase services and AI endpoints mandate HTTPS over TLS 1.3.
3. **Storage Model:** Sandboxed internal storage (`context.getFilesDir() / "designs"`) is the planned baseline (**Option A**). Files remain available until app data is cleared or the application is uninstalled. Local paths do not sync across devices (**OI-26**).
4. **Image Ingestion Invariant:** Input images from Camera or Gallery are normalized and downscaled to approximately 1024 px on the longest side while preserving aspect ratio.
5. **Session Versioning Scope:** `DesignVersionManager` operates entirely in memory during an active result session. Reopening previous version branches after application restart is an unresolved decision (**OI-32**).

---

# 8. Confirmed vs. Proposed Architectural Decisions

| Architectural Component | Confirmed Baseline Requirement | Proposed / Unresolved Alternative | Diagrammatic Representation |
|---|---|---|---|
| **Image Storage** | **Option A:** Local Internal App Storage via `LocalImageStore` (*Planned Baseline — Pending Approval*) | **Option B:** Firebase Storage Bucket (**OI-03**) (*Proposed Alternative*) | Option A is solid purple; Option B is dashed amber. |
| **API Key Security** | Build-time injection via `local.properties` (Git hygiene) | Remote Backend API Proxy Gateway (**OI-33**) (*Proposed Alternative*) | Client direct call is solid red; Proxy is dashed amber. |
| **Customized Version History** | Single `generatedImagePath` per saved Firestore document | Persistent subcollection of all versions (**OI-32**) | Single document is solid; multi-version collection is flagged TBD. |
| **Undo / Redo Scope** | In-memory stack active during current result session | Persistent version stack restored across app restarts | Session stack in `ResultActivity` is solid green. |
| **AI Provider Contract** | Generic multipart/form-data payload structure | Specific vendor endpoint & JSON response schema (**OI-01/05**) | Generic endpoint labeled `AI Provider (TBD)` in red. |
| **Batch Deletion** | Single-item deletion from `DesignDetailActivity` | Multi-select batch deletion in `HistoryFragment` (**OI-15**) | Single deletion workflow confirmed in Diagrams 06 & 12. |

---

# 9. Detailed Open Issues & TBD Design Decisions Register

| Open Issue ID | Decision Title | Architectural Impact & Design Isolation Strategy | Addressed in Diagrams |
|:---:|---|---|:---:|
| **OI-01** | AI API Provider Selection | Abstracted behind `AiClient` and `AiApiService` using standard multipart/form-data. | 01, 02, 04, 05, 08, 11 |
| **OI-02** | Provider Pricing & Quotas | Isolated in HTTP 429 response handling and `ErrorDialog` presentation. | 01, 04, 06, 08 |
| **OI-03** | Image Storage Architecture | Planned Baseline Option A (internal storage); Option B (Firebase Storage) isolated as proposed alternative. | 01, 07, 08, 11 |
| **OI-04** | Minimum Supported Android SDK | Labeled as API 24+ / 26+ TBD in device containers. | 01, 08 |
| **OI-05** | API Request & Response Schema | Encapsulated inside `AiApiService` interface without vendor-specific payload lock-in. | 02, 04, 05, 08 |
| **OI-06** | Input Image Size Limits | Guaranteed by client-side downscaling to ~1024 px longest side in `ImagePickerHelper`. | 01, 04, 06, 11 |
| **OI-07** | Password Length Policy | Enforced client-side in `SignupActivity` (6-character baseline). | 01, 09, 10 |
| **OI-08** | Color Palette Options | Enclosed in `PromptBuilder` string synthesis. | 01, 02, 04, 09 |
| **OI-09** | Customization Category Options | Documented as 6 categories in `CustomizeBottomSheet` with plants/paintings sub-options. | 01, 02, 05, 06, 10 |
| **OI-10** | Redo Branch Eviction Policy | Clears forward branch upon new generation after Undo, documented in Diagram 05. | 05, 09 |
| **OI-11** | Camera Capture Implementation | Uses `ActivityResultContracts.TakePicture()` saving to temporary `FileProvider` URI. | 01, 04, 06, 10 |
| **OI-12** | Undo / Redo Stack Bounds | Encapsulated within `DesignVersionManager` using an ArrayList pointer. | 01, 02, 05, 06, 09 |
| **OI-14** | Network Timeout & Retry Policy | 60-second timeout with single retry handler documented in `AiClient`. | 01, 02, 04, 08 |
| **OI-15** | Batch Deletion Capability | Single-design deletion confirmed in `DesignDetailActivity`; batch selection deferred. | 03, 06, 10, 12 |
| **OI-17** | Cache Eviction Policy | Separates temporary cache (`getCacheDir()`) from persistent files (`getFilesDir() / "designs"`). | 01, 07, 08 |
| **OI-18** | Gallery Export Format | JPEG format with standard Android `MediaStore` metadata tags. | 01, 03, 08, 11 |
| **OI-25** | BeforeAfterView Parameter Types | `setImages(original, generated)` parameter types TBD (file paths vs. Bitmaps). | 02, 09 |
| **OI-26** | Local Storage Cross-Device Limit | Clarifies that local file paths in Firestore do not sync bitmaps across physical devices. | 01, 07, 08 |
| **OI-32** | Multi-Version History Persistence | Baseline persists single `generatedImagePath`; multi-version collections flagged as unresolved. | 01, 07, 09, 12 |
| **OI-33** | API Key Client Security | `local.properties` protects Git hygiene; Backend Proxy Gateway depicted as proposed alternative. | 01, 08 |

---

# 10. Requirements Traceability Matrix

| Diagram # | Diagram Title | SRS Requirement Traceability | SDS Section Traceability | PRD Feature Traceability |
|:---:|---|---|---|---|
| **01** | System Architecture | CON-01 to CON-12, LIM-01 to LIM-16, NFR-SEC-001 to 005, IR-SW-001 to 008, OI-33 | §3.1, §3.2, §3.3, §3.5, §10.1–10.6 | PRD §6.1, §12, §13, §16 |
| **02** | Component Diagram | FR-SPL, FR-AUTH, FR-NAV, FR-UPL, FR-AI, FR-RES, FR-CUS, FR-UR, FR-SAVE, FR-HIST, OI-25, OI-33 | §3.3, §3.4, §4.1–4.11, §7.1, §7.2 | PRD §7.1–7.17, §16 |
| **03** | Use Case Diagram | UC-01 to UC-15, FR-AUTH-001 to FR-SH-005, FR-CUS-006, FR-CUS-007, NFR-USA-001 to 005 | §4.1–4.11, §5.1, §8.1–8.12 | PRD §4.1, §4.2, §8.1, §9 (US-01 to 16) |
| **04** | AI Generation Sequence | FR-UPL-001 to 006, FR-ROOM, FR-STY, FR-COL, FR-AI-001 to 007, FR-ERR-001 to 004, OI-01, OI-05 | §4.3, §4.4, §4.5, §7.2, §8.4, §9.3 | PRD §7.3, §7.4, §7.5, §7.6, §7.7, §8.1 |
| **05** | Customization Sequence | FR-CUS-005, FR-CUS-006, FR-CUS-007, FR-REG-001 to 004, FR-UR-001 to 005, OI-10, OI-32 | §4.6, §4.7, §4.8, §7.2, §8.5, §8.6 | PRD §7.8, §7.9, §7.10, §7.11, §8.2 |
| **06** | Activity Workflow | All 231 Functional Requirements (FR-SPL to FR-SH), CON-01 to 12, FR-CUS-006, FR-CUS-007 | §4.1–4.11, §5.1, §8.1–8.12 | PRD §8.1, §8.2, §10, §11 (SC-01 to 12) |
| **07** | Database ERD & Storage | FR-SAVE-001 to 007, FR-HIST-001 to 005, NFR-SEC-002, LIM-03, LIM-16, OI-03, OI-26, OI-32 | §6.1, §6.2, §6.3, §6.4, §7.2, §10.2 | PRD §7.12, §7.13, §7.14, §13.3, §13.4 |
| **08** | Deployment Diagram | CON-01, CON-02, CON-06, CON-07, IR-HW, IR-SW, IR-COM, NFR-SEC-004, OI-03, OI-33 | §2.5, §2.6, §3.2, §9.1–9.6, §10.3 | PRD §12, §13.1, §14 (OI-33) |
| **09** | Detailed UML Class Diagram | All 17 assigned classes across Parts 1–4, NFR-MNT-001 to 004, OI-25, OI-32, OI-33 | §7.1, §7.2.1 to §7.2.17, Appendix D | PRD §16, §19 |
| **10** | Navigation Flow Diagram | IR-UI-001 to 012, FR-NAV-001 to 005, FR-CUS-006, FR-CUS-007, NFR-USA-001 to 005 | §5.1, §5.2, §5.3.1 to §5.3.13, §7.3 | PRD §7.2, §8.1, §10 |
| **11** | Data Flow Diagram | FR-AUTH, FR-UPL, FR-AI, FR-CUS, FR-CUS-006, FR-CUS-007, FR-SAVE, FR-DL, FR-SH, OI-03 | §3.2, §3.3, §4.1–4.11, §6.1, §6.4 | PRD §7.1–7.17, §12 |
| **12** | Saving & History Workflow | FR-SAVE-001 to 007, FR-HIST-001 to 006, FR-FAV-001 to 005, FR-DET-001 to 005, OI-03, OI-32 | §4.9, §4.10, §4.11, §8.7, §8.8, §8.10 | PRD §7.12, §7.13, §7.14, §7.15 |

---

# 11. Diagram Validation & Quality Assurance Checklist

| Check # | Quality Assurance Criterion | Verification Method | Status |
|:---:|---|---|:---:|
| **QA-01** | **Clean Draw.io XML Encoding:** Zero double-escaped entities (`&amp;lt;b&amp;gt;`) in `.drawio` files. | Automated regex audit on all 12 `.drawio` source files (0 double-escaped entities found). | **PASSED** |
| **QA-02** | **Source File XML Parse Validity:** Every `.drawio` file parses cleanly via standard XML parsers. | `xml.etree.ElementTree` parse verification on all 12 `.drawio` files. | **PASSED** |
| **QA-03** | **Scalable Vector Export Integrity:** Every diagram exists as an independent, scalable `.svg` vector file. | Vector markup verification with standard viewBox, defs, filters, and markers. | **PASSED** |
| **QA-04** | **Crisp Raster Rendering:** Every diagram exists as a high-resolution `.png` file (>135 KB). | Headless Google Chrome screenshot rendering at 1.2x scale factor. | **PASSED** |
| **QA-05** | **Original-Photo Invariant:** Customization diagrams strictly mandate re-submitting original photo. | Explicitly verified in Diagrams 01, 03, 05, 06, and 11 citing FR-CUS-006 and FR-CUS-007. | **PASSED** |
| **QA-06** | **Customization Categories:** Accurately reflects 6 categories with plants/paintings as sub-options. | Verified in Diagrams 01, 02, 05, 06, 07, 09, and 10. | **PASSED** |
| **QA-07** | **Firestore NoSQL Semantics:** Does not invent relational SQL tables; uses document/subcollection path. | Verified in Diagram 07 (`users/{uid}/designs/{designId}`) with non-relational terminology. | **PASSED** |
| **QA-08** | **Granular Security Rules:** Eliminates broad `allow read, write` in favor of separate CRUD policies. | Verified in Diagram 07 with separate read, create, update, and delete rules. | **PASSED** |
| **QA-09** | **Storage Baseline Clarity:** Classifies Option A as planned baseline pending approval (no cross-device sync). | Verified in Diagrams 01, 07, 08, 11, and 12. | **PASSED** |
| **QA-10** | **Open Issue Realignment:** API key proxy mapped to OI-33; BeforeAfterView parameters mapped to OI-25. | Verified across all diagrams, notes, and registers. | **PASSED** |
| **QA-11** | **Session Versioning Boundary:** Undo/Redo restricted to active session; multi-version history TBD (OI-32). | Verified in Diagrams 01, 02, 05, 06, 07, 09, and 12. | **PASSED** |
| **QA-12** | **Equal Work Division Attribution:** All 4 team members and their assigned modules recognized. | Formally detailed in Document Control, Section 4, and Diagram 02. | **PASSED** |

---

# 12. Revision History and Formal Sign-Off

### 12.1 Revision History

| Version | Release Date | Author / Contributor | Description of Changes |
|:---:|:---:|---|---|
| **1.0** | 27 November 2026 | Full Project Team (Parts 1–4) | Initial release of 12 `.drawio` source files, 12 `.svg` vector files, and 12 `.png` renders. |
| **1.1** | 27 November 2026 | Full Project Team (Audited) | Comprehensive architectural revision: (1) Replaced incorrect OI-25 references with OI-33 for API key protection; (2) Reclassified Option A as planned baseline pending approval and Option B as proposed alternative (OI-03); (3) Corrected Firestore security rules to granular CRUD policies; (4) Removed relational SQL terminology from ERD; (5) Realigned customization invariant citations to FR-CUS-006 and FR-CUS-007; (6) Realigned PromptBuilder method to `build(...)`; (7) Fixed Draw.io double-escaping across all 12 source files; (8) Updated status to Revised — Pending Review. |

### 12.2 Formal Sign-Off

This document and the revised diagram package are submitted for formal review and baseline confirmation:

| Role | Name | Registration # / Title | Signature | Date |
|---|---|---|:---:|:---:|
| **Team Member (Part 1)** | Laraib Safdar | BSCS-24F-0193 | ____________________ | 27 Nov 2026 |
| **Team Member (Part 2)** | Muhammad Usman Siddique | BSCS-24F-0204 | ____________________ | 27 Nov 2026 |
| **Team Member (Part 3)** | Haris Faisal | BSCS-24F-0190 | ____________________ | 27 Nov 2026 |
| **Team Member (Part 4)** | Dildar Ali | BSCS-24F-0213 | ____________________ | 27 Nov 2026 |
| **Course Instructor** | Sir Shaban | Department of Computing | ____________________ | 27 Nov 2026 |

---

**End of System Design Diagrams Addendum (Version 1.1)**

**Package Location:** `05_System_Design_Diagrams/`  
**Status:** Revised — Pending Review  
**Institution:** Shifa Tameer-e-Millat University
