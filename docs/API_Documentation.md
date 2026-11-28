# API DOCUMENTATION & DEVELOPER INTEGRATION GUIDE
## AI Interior Design — Android Mobile Application
*"Smart Designs for Better Spaces"*

---

## 1. Document Control and Version History

### 1.1 Document Metadata

| Attribute | Details |
| :--- | :--- |
| **Project Title** | AI Interior Design — Android Mobile Application |
| **Document Title** | API Documentation and Developer Integration Guide |
| **Document Version** | Version 1.0 |
| **Document Status** | Final Draft — Pending Team and Instructor Review |
| **Date of Publication** | 28 November 2026 |
| **Institution** | Shifa Tameer-e-Millat University (STMU), Islamabad |
| **Department** | Department of Computing |
| **Course** | Mobile Application Development (MAD) — 5th Semester |
| **Course Instructor** | Sir Shaban |
| **Target Platform** | Android 8.0 (API Level 26, `minSdkVersion`) to Android 14+ (API Level 34, `targetSdkVersion`) |
| **Primary Language / Architecture** | Java 8+, XML, Clean Architecture / MVVM Pattern |
| **Authoritative Sources** | SRS v1.2, SDS v1.0, PRD v1.0, System Design Diagrams v1.1 |

### 1.2 Project Team & Technical Ownership

| Team Member | Reg. Number | Subsystem / API Responsibility | Key Modules Owned |
| :--- | :--- | :--- | :--- |
| **Laraib Safdar** | BSCS-24F-0193 | Database Persistence, Storage & Sharing APIs (Part 4) | Cloud Firestore SDK, `DesignRepository`, `LocalImageStore`, `HistoryFragment`, `FavoritesFragment`, `DesignDetailActivity`, `ShareHelper` |
| **Muhammad Usman Siddique** | BSCS-24F-0204 | Result Customization & Versioning APIs (Part 3) | `ResultActivity`, `CustomOptions`, `CustomizeBottomSheet`, `DesignVersionManager` (Undo/Redo Session APIs) |
| **Haris Faisal** | BSCS-24F-0190 | Photo Upload & AI Generation Client APIs (Part 2) | `AiClient`, `AiApiService`, `PromptBuilder`, `ImagePickerHelper`, `NewDesignActivity` |
| **Dildar Ali** | BSCS-24F-0213 | App Setup, Authentication & Visual Comparison APIs (Part 1) | Firebase Auth SDK, `AuthManager`, `LoginActivity`, `SignupActivity`, `HomeActivity`, `BeforeAfterView` |

### 1.3 Document Revision History

| Version | Release Date | Author / Contributor | Description of Changes |
| :--- | :--- | :--- | :--- |
| `1.0` | 28 Nov 2026 | Full Project Team & Senior API Architect | Initial formal release of API Documentation v1.0 aligned with SRS v1.2, SDS v1.0, and PRD v1.0. |

---

## Table of Contents

- [1. Document Control and Version History](#1-document-control-and-version-history)
  - [1.1 Document Metadata](#11-document-metadata)
  - [1.2 Project Team & Technical Ownership](#12-project-team-technical-ownership)
  - [1.3 Document Revision History](#13-document-revision-history)
- [2. Introduction and Purpose](#2-introduction-and-purpose)
  - [2.1 Purpose of this Document](#21-purpose-of-this-document)
  - [2.2 System Overview](#22-system-overview)
  - [2.3 Target Audience](#23-target-audience)
  - [2.4 Scope and Boundaries](#24-scope-and-boundaries)
  - [2.5 Document Conventions and Terminology](#25-document-conventions-and-terminology)
- [3. API Architecture Overview](#3-api-architecture-overview)
  - [3.1 Hybrid Protocol Architecture](#31-hybrid-protocol-architecture)
  - [3.2 Architectural Baselines vs. Proposed Topologies](#32-architectural-baselines-vs-proposed-topologies)
  - [3.3 End-to-End Network Topology](#33-end-to-end-network-topology)
- [4. API Communication Flow](#4-api-communication-flow)
  - [4.1 Authentication Communication Flow](#41-authentication-communication-flow)
  - [4.2 Initial AI Image Generation Sequence](#42-initial-ai-image-generation-sequence)
  - [4.3 Iterative Customization & Re-Prompting Sequence](#43-iterative-customization-re-prompting-sequence)
  - [4.4 Design Persistence and Retrieval Flow](#44-design-persistence-and-retrieval-flow)
- [5. Authentication API / Firebase Authentication Integration](#5-authentication-api-firebase-authentication-integration)
  - [5.1 SDK vs REST Differentiation](#51-sdk-vs-rest-differentiation)
  - [5.2 User Registration (`createUserWithEmailAndPassword`)](#52-user-registration-createuserwithemailandpassword)
  - [5.3 User Sign-In (`signInWithEmailAndPassword`)](#53-user-sign-in-signinwithemailandpassword)
  - [5.4 Session State, Token Lifecycle & Auto-Login](#54-session-state-token-lifecycle-auto-login)
  - [5.5 User Sign-Out (`signOut`)](#55-user-sign-out-signout)
- [6. Cloud Firestore Integration](#6-cloud-firestore-integration)
  - [6.1 Database Protocol & Client Architecture](#61-database-protocol-client-architecture)
  - [6.2 Document Hierarchy & Path Specifications](#62-document-hierarchy-path-specifications)
  - [6.3 CRUD Operations Specification](#63-crud-operations-specification)
  - [6.4 Query Specifications (History & Favorites)](#64-query-specifications-history-favorites)
  - [6.5 Offline Persistence and Local Cache Architecture](#65-offline-persistence-and-local-cache-architecture)
  - [6.6 Granular Security Rules Specification](#66-granular-security-rules-specification)
- [7. AI Image Generation API](#7-ai-image-generation-api)
  - [7.1 Endpoint Specification (Illustrative / Pending Provider Selection)](#71-endpoint-specification-illustrative-pending-provider-selection)
  - [7.2 Input Payload Requirements (`multipart/form-data`)](#72-input-payload-requirements-multipartform-data)
  - [7.3 Prompt Engineering Integration](#73-prompt-engineering-integration)
  - [7.4 Response Handling and Decoding](#74-response-handling-and-decoding)
- [8. Image Customization API](#8-image-customization-api)
  - [8.1 Core Architectural Invariant: Original Room Photo Preservation](#81-core-architectural-invariant-original-room-photo-preservation)
  - [8.2 Customization Categories and Modification Modifiers](#82-customization-categories-and-modification-modifiers)
  - [8.3 Customization Prompt Construction via `PromptBuilder.build(...)`](#83-customization-prompt-construction-via-promptbuilderbuild)
  - [8.4 Re-Generation Execution Flow](#84-re-generation-execution-flow)
  - [8.5 Session-Scoped Undo/Redo Navigation vs Persistent History](#85-session-scoped-undoredo-navigation-vs-persistent-history)
- [9. Request and Response Specifications](#9-request-and-response-specifications)
  - [9.1 HTTP Headers](#91-http-headers)
  - [9.2 Multipart Request Envelope](#92-multipart-request-envelope)
  - [9.3 AI Generation Request Specification](#93-ai-generation-request-specification)
  - [9.4 AI Generation Response Specification](#94-ai-generation-response-specification)
  - [9.5 Error Response Specification](#95-error-response-specification)
- [10. HTTP Methods and Status Codes](#10-http-methods-and-status-codes)
  - [10.1 Standard HTTP Status Codes](#101-standard-http-status-codes)
  - [10.2 Firebase Authentication Error Code Mappings](#102-firebase-authentication-error-code-mappings)
  - [10.3 Cloud Firestore Error Code Mappings](#103-cloud-firestore-error-code-mappings)
- [11. Authentication and Authorization](#11-authentication-and-authorization)
  - [11.1 Client-to-Firebase Authentication](#111-client-to-firebase-authentication)
  - [11.2 Client-to-AI Provider Authentication](#112-client-to-ai-provider-authentication)
  - [11.3 Secret Management & APK Security Assessment](#113-secret-management-apk-security-assessment)
  - [11.4 Backend Proxy Gateway Architectural Proposal (OI-33)](#114-backend-proxy-gateway-architectural-proposal-oi-33)
- [12. Error Handling](#12-error-handling)
  - [12.1 Client Callback Architecture (`AiCallback`)](#121-client-callback-architecture-aicallback)
  - [12.2 User-Facing Error Message Mapping](#122-user-facing-error-message-mapping)
  - [12.3 Network Connectivity and Exception Interception](#123-network-connectivity-and-exception-interception)
  - [12.4 Validation and Pre-Flight Checks](#124-validation-and-pre-flight-checks)
- [13. Timeout, Retry and Loading Behavior](#13-timeout-retry-and-loading-behavior)
  - [13.1 Network Timeout Configurations (OkHttp)](#131-network-timeout-configurations-okhttp)
  - [13.2 Retry Strategy and Exponential Backoff](#132-retry-strategy-and-exponential-backoff)
  - [13.3 UI Loading Indicator States and Lifecycle Safety](#133-ui-loading-indicator-states-and-lifecycle-safety)
- [14. Image Upload and Storage Flow](#14-image-upload-and-storage-flow)
  - [14.1 Client-Side Pre-Processing and Downscaling](#141-client-side-pre-processing-and-downscaling)
  - [14.2 Option A: Local File Storage Baseline (`LocalImageStore`)](#142-option-a-local-file-storage-baseline-localimagestore)
  - [14.3 Option B: Cloud Storage Alternative (`Firebase Storage`)](#143-option-b-cloud-storage-alternative-firebase-storage)
  - [14.4 Architectural Storage Comparison & Cross-Device Sync Assessment](#144-architectural-storage-comparison-cross-device-sync-assessment)
  - [14.5 Public Gallery Export Flow](#145-public-gallery-export-flow)
- [15. Data Models and JSON Schemas](#15-data-models-and-json-schemas)
  - [15.1 Java Data Models](#151-java-data-models)
  - [15.2 JSON Schema: AI Generation Request](#152-json-schema-ai-generation-request)
  - [15.3 JSON Schema: AI Generation Response](#153-json-schema-ai-generation-response)
  - [15.4 JSON Schema: Firestore Design Document](#154-json-schema-firestore-design-document)
- [16. Android Integration Details (Java)](#16-android-integration-details-java)
  - [16.1 Retrofit Service Interface (`AiApiService`)](#161-retrofit-service-interface-aiapiservice)
  - [16.2 OkHttpClient Configuration](#162-okhttpclient-configuration)
  - [16.3 AI Client Wrapper Implementation (`AiClient`)](#163-ai-client-wrapper-implementation-aiclient)
  - [16.4 Prompt Builder Implementation (`PromptBuilder`)](#164-prompt-builder-implementation-promptbuilder)
  - [16.5 Firestore Repository Implementation (`DesignRepository`)](#165-firestore-repository-implementation-designrepository)
  - [16.6 Image Loading and Display (`Glide`)](#166-image-loading-and-display-glide)
  - [16.7 Cross-Activity Intent Extras Contract](#167-cross-activity-intent-extras-contract)
- [17. API Security and Privacy](#17-api-security-and-privacy)
  - [17.1 Transport Layer Security (TLS)](#171-transport-layer-security-tls)
  - [17.2 API Key Protection Assessment](#172-api-key-protection-assessment)
  - [17.3 User Privacy and Image Ephemerality](#173-user-privacy-and-image-ephemerality)
  - [17.4 Android Security Best Practices](#174-android-security-best-practices)
- [18. Rate Limits and Usage Considerations](#18-rate-limits-and-usage-considerations)
  - [18.1 AI Vendor Quotas and Concurrency](#181-ai-vendor-quotas-and-concurrency)
  - [18.2 Firebase Free-Tier (Spark) Limits](#182-firebase-free-tier-spark-limits)
  - [18.3 Client-Side Throttling and Debouncing](#183-client-side-throttling-and-debouncing)
- [19. API Testing Examples](#19-api-testing-examples)
  - [19.1 cURL Testing Examples](#191-curl-testing-examples)
  - [19.2 MockWebServer Unit Testing for Android](#192-mockwebserver-unit-testing-for-android)
  - [19.3 Postman Collection Specification](#193-postman-collection-specification)
- [20. Open Issues, Assumptions and Dependencies](#20-open-issues-assumptions-and-dependencies)
  - [20.1 Open Issues Affecting API Implementation](#201-open-issues-affecting-api-implementation)
  - [20.2 Architectural Assumptions](#202-architectural-assumptions)
  - [20.3 External Dependencies](#203-external-dependencies)
- [21. Requirements Traceability Matrix](#21-requirements-traceability-matrix)
  - [21.1 Functional Requirements Mapping](#211-functional-requirements-mapping)
  - [21.2 Non-Functional Requirements Mapping](#212-non-functional-requirements-mapping)
- [22. References](#22-references)

---

## 2. Introduction and Purpose

### 2.1 Purpose of this Document

This **API Documentation and Developer Integration Guide** provides a definitive, technically rigorous reference for all external network interactions, backend cloud services, and internal cross-activity communication contracts for the **AI Interior Design Mobile Application**.

Its primary purpose is to establish clear, unambiguous interface contracts between the Android client components developed across the four student team modules and the supporting external cloud services, specifically:

1. **Google Firebase Services**: Firebase Authentication and Cloud Firestore managed via native Android SDKs.

2. **Third-Party AI Image Generation / Customization APIs**: Cloud-hosted vision-generative endpoints consumed over HTTP/HTTPS using Retrofit and OkHttp.

3. **Local Android Subsystem Interfaces**: Inter-activity data contracts (Android Intent Extras), internal filesystem persistence (`LocalImageStore`), and session version navigation (`DesignVersionManager`).


### 2.2 System Overview

The AI Interior Design Mobile Application enables users to photograph or select an existing interior space, configure aesthetic parameters (Room Type, Design Style, Color Palette), and generate high-fidelity photorealistic transformed interior concepts using generative artificial intelligence.

Following initial generation, users can interactively inspect the design using a split-screen slider (`BeforeAfterView`), apply fine-grained customization modifications (modifying wall colors, furniture styles, curtains, lighting, flooring, or decorative elements), undo/redo exploratory changes within the session, persist designs to personal history, mark favorites, and export high-resolution renders to the device gallery or social channels.


### 2.3 Target Audience

This document is specifically authored for:

- **The Student Engineering Team**: Laraib Safdar, Muhammad Usman Siddique, Haris Faisal, and Dildar Ali, serving as the definitive contract for implementation, unit testing, and integration.

- **Course Faculty / Academic Evaluator**: Sir Shaban, demonstrating software engineering rigor, adherence to clean architecture principles, and robust protocol design.

- **Future Maintainers & Auditors**: Technical evaluators reviewing compliance against requirements, security posture, and data integrity guarantees.


### 2.4 Scope and Boundaries

#### Included in Scope

- Direct integration contracts with Firebase Authentication (Email/Password authentication flows).

- Direct database protocol integration with Google Cloud Firestore (`users/{userId}/designs/{designId}`).

- RESTful HTTP/HTTPS multipart communication contracts for AI generation and iterative customization.

- Concrete Java interface specifications (`AiApiService`, `AiClient`, `PromptBuilder`, `LocalImageStore`, `DesignRepository`).

- Network security, token lifecycles, timeout/retry strategies, and error propagation mappings.

- Complete Requirements Traceability Matrix connecting API endpoints to SRS v1.2 and SDS v1.0 specifications.

#### Excluded from Scope

- Proprietary internal neural network weights, diffusion model architectures, or training methodologies of external AI model providers.

- Commercial billing agreements, enterprise credit card handling, or custom enterprise IAM federation.


### 2.5 Document Conventions and Terminology

To maintain absolute architectural integrity and prevent confusion between confirmed engineering facts and unresolved project decisions, the following conventions are strictly enforced throughout this document:

- **[CONFIRMED]**: Architectural decisions, models, and interfaces approved in SRS v1.2, SDS v1.0, and Project Work Division.

- **[PLANNED BASELINE — PENDING APPROVAL]**: The agreed implementation baseline (specifically Option A for local image storage) pending formal faculty sign-off.

- **[PROPOSED ALTERNATIVE]**: Architecturally viable alternatives under evaluation (e.g., Option B Cloud Storage, or Backend Proxy Gateway OI-33).

- **[ILLUSTRATIVE / TBD]**: Specific AI vendor endpoints, parameters, or schemas provided as realistic structural templates pending final vendor selection under Open Issue OI-01.

- **Requirement Tags**: Functional requirements (`FR-XXX-NNN`), Non-Functional requirements (`NFR-XXX-NNN`), and Open Issues (`OI-NN`) directly match SRS v1.2.


---

## 3. API Architecture Overview

### 3.1 Hybrid Protocol Architecture

The AI Interior Design Mobile Application adopts a **hybrid network protocol architecture** combining direct Google Cloud SDK binary protocols with standard RESTful HTTP/HTTPS application programming interfaces:

1. **Direct Cloud SDK Layer (Firebase)**: Authentication and database persistence do not communicate through a custom intermediary REST web server. Instead, they utilize the official Google Firebase Android Client SDKs (`com.google.firebase:firebase-auth` and `com.google.firebase:firebase-firestore`), which establish direct, multiplexed, persistent gRPC/TLS connections with Google Cloud infrastructure.

2. **RESTful Vision AI Generation Layer**: Generative AI processing utilizes standard HTTP/1.1 and HTTP/2 over TLS 1.3, orchestrated via Square's Retrofit 2 and OkHttp 3 client libraries. Payloads consist of multipart form-data for binary image ingestion and JSON structures for metadata.


### 3.2 Architectural Baselines vs. Proposed Topologies

In accordance with SRS v1.2 (§2.3, §7.1) and SDS v1.0 (§3.2, §6.2), two distinct network communication topologies exist:


#### Topology 1: Direct Client-to-API Baseline (Planned Implementation Baseline)

- **Description**: The Android mobile client communicates directly with the external third-party AI Model Provider API.

- **Authentication**: The third-party API key is injected at compile time via Android Studio's `local.properties` and Gradle `BuildConfig`, and transmitted in the HTTP request header (`Authorization: Bearer <API_KEY>`).

- **Status**: Agreed baseline for semester academic delivery per Project Work Division.

- **Documented Security Risk (OI-33)**: Build-time injection protects Git repositories but leaves the key vulnerable to extraction from compiled APK binaries via reverse engineering (decompilation with `jadx` or `apktool`).


#### Topology 2: Backend Proxy Gateway (Proposed Architecture per OI-33)

- **Description**: An intermediate lightweight backend service (e.g., Firebase Cloud Functions or Node.js server) acts as a secure reverse proxy.

- **Authentication**: The Android client authenticates against the proxy using its Firebase ID Token (`request.auth.uid`). The proxy verifies the user identity, securely injects the master AI provider secret stored in a server-side secret vault (e.g., Google Cloud Secret Manager), and relays the request to the AI model provider.

- **Status**: Recommended production enhancement, currently documented as an architectural proposal under Open Issue **OI-33**.


### 3.3 End-to-End Network Topology

```

+-------------------------------------------------------------------------------------------------+

|                                     ANDROID CLIENT DEVICE                                       |

|                                                                                                 |

|  +----------------------------+   +----------------------------+   +-------------------------+  |

|  | Dildar Ali (Part 1)        |   | Haris Faisal (Part 2)      |   | Usman Siddique (Part 3) |  |

|  | - LoginActivity            |   | - UploadActivity           |   | - ResultActivity        |  |

|  | - RegisterActivity         |   | - SelectOptionsActivity    |   | - Customization Dialogs |  |

|  | - BeforeAfterView          |   | - AiClient & Retrofit      |   | - DesignVersionManager  |  |

|  +--------------+-------------+   +--------------+-------------+   +------------+------------+  |

|                 |                                |                              |               |

|                 |                                | (Shared Image & Prompts)     |               |

|                 |                                +--------------+---------------+               |

|                 |                                               |                               |

|                 |                 +-----------------------------+----------------------------+  |

|                 |                 | Dildar Ali (Part 4)                                      |  |

|                 |                 | - DesignRepository (Firestore SDK)                       |  |

|                 |                 | - LocalImageStore (Internal App Storage)                 |  |

|                 |                 | - HistoryActivity & FavoritesActivity                    |  |

|                 |                 +--------------+------------------------------+------------+  |

+-----------------|--------------------------------|------------------------------|---------------+   

                  |                                |                              |                   

                  | Firebase Auth SDK              | Cloud Firestore SDK          | Retrofit/OkHttp   

                  | (gRPC / TLS 1.3)               | (gRPC / TLS 1.3)             | (HTTPS / TLS 1.3) 

                  v                                v                              v                   

+------------------------------------+  +------------------------------------+  +-----------------+

|      FIREBASE AUTHENTICATION       |  |          CLOUD FIRESTORE           |  | THIRD-PARTY AI  |

|  - User Identity Management        |  |  - Path: users/{uid}/designs/{id}  |  | GENERATION API  |

|  - JWT ID Tokens / Session Cache   |  |  - Document Metadata & Paths       |  | (Image-to-Image |

|  - Email/Password Provider         |  |  - Granular Security Rules         |  | Generative Hub) |

+------------------------------------+  +------------------------------------+  +-----------------+

```


---

## 4. API Communication Flow

### 4.1 Authentication Communication Flow

User identity management is governed entirely through the native Google Firebase Authentication Android SDK:

1. **Credential Submission**: User enters email address and password into `LoginActivity` or `RegisterActivity`.

2. **Client Validation**: The UI executes pre-flight regex validation (`Patterns.EMAIL_ADDRESS`) and password strength checking (minimum 6 characters per FR-AUT-002).

3. **Direct SDK Dispatch**: `FirebaseAuth.getInstance().signInWithEmailAndPassword(email, password)` is called asynchronously.

4. **Handshake & Token Issuance**: The Firebase backend authenticates credentials over TLS and returns a `FirebaseUser` instance containing an immutable `UID`, display metadata, and short-lived JWT ID tokens with automatic refresh handling.

5. **State Transition**: Upon `onSuccess()`, the client caches user state and redirects to `UploadActivity` (or `MainActivity`).


### 4.2 Initial AI Image Generation Sequence

The initial design generation sequence spans user photo selection, parameter configuration, image optimization, and network dispatch:

1. **Image Selection & Optimization (`UploadActivity`)**: User picks or captures an image. `ImagePicker` retrieves the URI, and `ImageUtils.downscaleImage(...)` resizes the bitmap to a maximum bounding box of 1920x1080 pixels (JPEG 85% compression) to prevent out-of-memory errors and excessive upload payloads.

2. **Parameter Selection (`SelectOptionsActivity`)**: User selects Room Type (e.g., Living Room), Style (e.g., Modern), and Color Palette (e.g., Warm Neutrals).

3. **Prompt Compilation**: `PromptBuilder.build(roomType, style, colors, null)` generates a standardized positive text prompt adhering to generative diffusion benchmarks.

4. **Network Dispatch (`AiClient`)**: `AiClient.generateDesign(originalImagePath, prompt, callback)` creates a multipart request (`image` binary part + `prompt` text part) and executes an asynchronous OkHttp call via `AiApiService`.

5. **Response Reception & Temp Caching**: The API responds with the generated image binary (or public URL). `LocalImageStore.saveTempGeneratedImage(bitmap)` writes the image to `context.getCacheDir() / temp_generated.jpg`.

6. **Navigation**: `SelectOptionsActivity` starts `ResultActivity` passing the 6 confirmed Intent Extras: `EXTRA_ORIGINAL_PATH`, `EXTRA_GENERATED_PATH`, `EXTRA_ROOM_TYPE`, `EXTRA_STYLE`, `EXTRA_COLORS`, and `EXTRA_PROMPT`.


### 4.3 Iterative Customization & Re-Prompting Sequence

```

User in ResultActivity           ResultActivity / Dialogs            PromptBuilder                     AiClient                       Third-Party AI API

       |                                   |                              |                                |                                   |

       |--- Click Customization Category ->|                              |                                |                                   |

       |    (e.g., Wall Color: 'Sage Green')|                              |                                |                                   |

       |                                   |--- Update CustomOptions ---->|                                |                                   |

       |--- Click 'Apply Changes' -------->|                              |                                |                                   |

       |                                   |--- build(room, style, col, opt) ->                            |                                   |

       |                                   |<-- Returns New Prompt String -|                                |                                   |

       |                                   |                                                               |                                   |

       |                                   |=== ARCHITECTURAL INVARIANT: USE ORIGINAL PHOTO ===============|                                   |

       |                                   |--- generateDesign(EXTRA_ORIGINAL_PATH, newPrompt, cb) -------->|                                   |

       |                                   |    (NEVER pass previously generated image)                    |--- POST /v1/images/generate ----->|

       |                                   |                                                               |    (multipart: original photo     |

       |                                   |                                                               |     + customized text prompt)     |

       |                                   |                                                               |<-- 200 OK (New Image Data) -------|

       |                                   |<-- onSuccess(newImagePath) -----------------------------------|                                   |

       |                                   |                                                                                                   |

       |                                   |--- Push to DesignVersionManager (Session Stack)                                                   |

       |                                   |--- Update BeforeAfterView with new generated image                                                |

       |<-- Display Transformed Result ----|                                                                                                   |

```


### 4.4 Design Persistence and Retrieval Flow

1. **Save Action**: User clicks the Save icon in `ResultActivity`.

2. **Image Promotion**: `LocalImageStore.persistGeneratedImage(tempPath)` copies the active bitmap from the temporary cache directory to the permanent internal directory (`context.getFilesDir() / "designs" / {designId}.jpg`).

3. **Firestore Document Construction**: `Design` model is instantiated with current user ID (`FirebaseAuth.getInstance().getCurrentUser().getUid()`), title, room type, style, colors, prompt text, original image path, permanent generated image path, timestamp, and favorite status (`false`).

4. **Firestore Commit**: `DesignRepository.saveDesign(design, callback)` writes to `users/{userId}/designs/{designId}`.

5. **History & Favorites Display**: In `HistoryActivity` or `FavoritesActivity`, `DesignRepository.getDesigns(userId, callback)` executes an indexed query, returning a list of `Design` entities populated directly into RecyclerView cards.


---

## 5. Authentication API / Firebase Authentication Integration

### 5.1 SDK vs REST Differentiation

All authentication services are provided by the official Google Firebase Authentication Android SDK. The application does **not** make manual HTTP calls to the Firebase Auth REST endpoints (`identitytoolkit.googleapis.com`). The native SDK handles connection pooling, token exchange, cryptographic signature verification, secure local credential storage in Android SharedPreferences, and proactive background token refreshing.


### 5.2 User Registration (`createUserWithEmailAndPassword`)

- **Class Owner**: Laraib Safdar (`RegisterActivity`)

- **Method Signature**: `mAuth.createUserWithEmailAndPassword(String email, String password)`

- **Return Type**: `Task<AuthResult>`

- **Input Validation Rules**:

  - `email`: Must be non-empty, well-formed according to `android.util.Patterns.EMAIL_ADDRESS`.

  - `password`: Must be non-empty, minimum length of 6 characters (FR-AUT-002).

- **Execution Pattern**:

```java

mAuth.createUserWithEmailAndPassword(email, password)

    .addOnCompleteListener(this, task -> {

        if (task.isSuccessful()) {

            FirebaseUser user = mAuth.getCurrentUser();

            navigateToMainScreen(user);

        } else {

            handleAuthError(task.getException());

        }

    });

```


### 5.3 User Sign-In (`signInWithEmailAndPassword`)

- **Class Owner**: Laraib Safdar (`LoginActivity`)

- **Method Signature**: `mAuth.signInWithEmailAndPassword(String email, String password)`

- **Return Type**: `Task<AuthResult>`

- **Execution Pattern**:

```java

mAuth.signInWithEmailAndPassword(email, password)

    .addOnCompleteListener(this, task -> {

        if (task.isSuccessful()) {

            FirebaseUser user = mAuth.getCurrentUser();

            navigateToMainScreen(user);

        } else {

            handleAuthError(task.getException());

        }

    });

```


### 5.4 Session State, Token Lifecycle & Auto-Login

- **Auto-Login Check**: During app launch in `SplashActivity` or `LoginActivity.onStart()`:

```java

FirebaseUser currentUser = mAuth.getCurrentUser();

if (currentUser != null) {

    // User is already authenticated; bypass login screen

    startActivity(new Intent(this, UploadActivity.class));

    finish();

}

```

- **Token Lifetime**: Firebase ID tokens are valid for 1 hour (3600 seconds). The native SDK automatically refreshes the token in the background using the persistent Refresh Token.


### 5.5 User Sign-Out (`signOut`)

- **Method Call**: `mAuth.signOut()`

- **Effects**: Clears in-memory session tokens, invalidates local cached authentication state, and redirects user to `LoginActivity` with `FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK` flags.


---

## 6. Cloud Firestore Integration

### 6.1 Database Protocol & Client Architecture

Persistence of user metadata, generated design records, and favorite flags is managed through Google Cloud Firestore using the Android SDK (`com.google.firebase:firebase-firestore`). All database operations execute over persistent HTTP/2 gRPC channels with TLS encryption.


### 6.2 Document Hierarchy & Path Specifications

Firestore documents are organized in a strict user-isolated sub-collection structure:

```

/databases/{database}/documents

  └── users (collection)

       └── {userId} (document, key = Firebase Auth UID)

            └── designs (sub-collection)

                 └── {designId} (document, key = auto-generated UUID or Firestore ID)

```

- **Canonical Collection Path**: `users/{userId}/designs`

- **Canonical Document Path**: `users/{userId}/designs/{designId}`


### 6.3 CRUD Operations Specification

- **Class Owner**: Dildar Ali (`DesignRepository`)


| Operation | Firestore SDK Method | Target Path | Description |
| :--- | :--- | :--- | :--- |
| **Create** | `collection.document(id).set(design)` | `users/{userId}/designs/{designId}` | Persists a newly saved interior design record. |
| **Read (All)** | `collection.orderBy("timestamp", DESC).get()` | `users/{userId}/designs` | Retrieves full design history sorted newest first. |
| **Read (Favorites)** | `collection.whereEqualTo("isFavorite", true).get()` | `users/{userId}/designs` | Retrieves all designs bookmarked as favorite. |
| **Update (Favorite)** | `document(id).update("isFavorite", boolean)` | `users/{userId}/designs/{designId}` | Toggles favorite status in-place. |
| **Delete** | `document(id).delete()` | `users/{userId}/designs/{designId}` | Permanently removes design document from database. |

### 6.4 Query Specifications (History & Favorites)

```java

// Fetch all user designs sorted by creation timestamp descending

db.collection("users").document(userId).collection("designs")

    .orderBy("timestamp", Query.Direction.DESCENDING)

    .get();



// Fetch only favorites sorted by creation timestamp descending

db.collection("users").document(userId).collection("designs")

    .whereEqualTo("isFavorite", true)

    .orderBy("timestamp", Query.Direction.DESCENDING)

    .get();

```

> [!NOTE] Composite Index Requirement

> The query filtering by `isFavorite == true` and ordering by `timestamp DESC` requires a composite index in Cloud Firestore. This index must be deployed via `firestore.indexes.json` or generated from the Firebase Console link generated upon first query execution.


### 6.5 Offline Persistence and Local Cache Architecture

Firestore's built-in offline caching is enabled in `DesignRepository`:

```java

FirebaseFirestoreSettings settings = new FirebaseFirestoreSettings.Builder()

    .setPersistenceEnabled(true)

    .setCacheSizeBytes(FirebaseFirestoreSettings.CACHE_SIZE_UNLIMITED)

    .build();

db.setFirestoreSettings(settings);

```

This allows users to inspect previously cached design history metadata and favorites even when device connectivity is offline.


### 6.6 Granular Security Rules Specification

In accordance with the security audit findings in SDS v1.0 and System Design Diagrams v1.1, the Firestore security rules enforce strict per-operation (`read`, `create`, `update`, `delete`) validation and immutable user ownership:

```javascript

rules_version = '2';

service cloud.firestore {

  match /databases/{database}/documents {

    match /users/{userId}/designs/{designId} {

      // 1. Read: User can only read documents under their own UID

      allow read: if request.auth != null && request.auth.uid == userId;

      

      // 2. Create: User can only write to their own path and must set userId field matching UID

      allow create: if request.auth != null 

                    && request.auth.uid == userId 

                    && request.resource.data.userId == userId

                    && request.resource.data.keys().hasAll([

                         'id', 'userId', 'title', 'roomType', 'style', 

                         'colors', 'prompt', 'originalImagePath', 

                         'generatedImagePath', 'timestamp', 'isFavorite'

                       ]);

      

      // 3. Update: User can only update their own records and CANNOT alter userId ownership

      allow update: if request.auth != null 

                    && request.auth.uid == userId 

                    && request.resource.data.userId == resource.data.userId;

      

      // 4. Delete: User can only delete their own design records

      allow delete: if request.auth != null && request.auth.uid == userId;

    }

  }

}

```


---

## 7. AI Image Generation API

### 7.1 Endpoint Specification (Illustrative / Pending Provider Selection)

> [!IMPORTANT] Status: Pending AI Model Provider Selection (Open Issue OI-01)

> The specific cloud host, production URL, and vendor-specific authentication keys are pending final instructor/team evaluation under Open Issue OI-01. Candidate providers include Replicate (SDXL / ControlNet), Stability AI (Stable Diffusion v3 / Image-to-Image), and Hugging Face Inference Endpoints. The interface below represents the standardized baseline contract implemented in `AiApiService`.

- **HTTP Method**: `POST`

- **Baseline Endpoint URI**: `https://api.ai-interiordesign.com/v1/images/generate` *(Illustrative Baseline)*

- **Content-Type**: `multipart/form-data; boundary=----WebKitFormBoundary...`

- **Accept**: `application/json`


### 7.2 Input Payload Requirements (`multipart/form-data`)

| Field Name | Part Type | Data Type | Required | Description / Constraints |
| :--- | :--- | :--- | :--- | :--- |
| `image` | Binary File | `image/jpeg` | **Yes** | Pre-processed original room photograph. Max 1920x1080 resolution, max 5 MB file size. |
| `prompt` | Form Text | `text/plain` | **Yes** | Engineered positive text prompt compiled by `PromptBuilder.build(...)`. Max 1000 chars. |
| `negative_prompt` | Form Text | `text/plain` | Optional | Negative constraints (e.g., "blurry, distorted, low quality, unnatural lighting"). |
| `strength` | Form Text | `float` (0.0 - 1.0) | Optional | Image-to-image transformation strength (Default: `0.75` for structural fidelity). |
| `guidance_scale`| Form Text | `float` (1.0 - 20.0) | Optional | Classifier-free guidance scale (Default: `7.5`). |

### 7.3 Prompt Engineering Integration

Prompts are constructed by `PromptBuilder.java` owned by Muhammad Usman Siddique (`SelectOptionsActivity`):

```java

public class PromptBuilder {

    public static String build(String roomType, String style, String colors, CustomOptions customOptions) {

        StringBuilder sb = new StringBuilder();

        sb.append("A photorealistic, professionally designed ").append(style)

          .append(" style ").append(roomType)

          .append(", featuring ").append(colors).append(" color scheme");

        

        if (customOptions != null) {

            if (customOptions.getWallColor() != null) {

                sb.append(", with ").append(customOptions.getWallColor()).append(" painted walls");

            }

            if (customOptions.getFurnitureStyle() != null) {

                sb.append(", styled with ").append(customOptions.getFurnitureStyle()).append(" furniture");

            }

            if (customOptions.getCurtains() != null) {

                sb.append(", elegant ").append(customOptions.getCurtains()).append(" curtains");

            }

            if (customOptions.getLighting() != null) {

                sb.append(", enhanced by ").append(customOptions.getLighting()).append(" lighting");

            }

            if (customOptions.getCarpet() != null) {

                sb.append(", complemented by ").append(customOptions.getCarpet()).append(" flooring and carpet");

            }

            if (customOptions.getDecorations() != null) {

                sb.append(", tastefully decorated with ").append(customOptions.getDecorations());

            }

        }

        sb.append(", natural ambient lighting, 8k resolution, architectural photography, hyper-detailed.");

        return sb.toString();

    }

}

```


### 7.4 Response Handling and Decoding

The API response is handled asynchronously in `AiClient`:

- If the API returns a Base64-encoded string, `Base64.decode(base64String, Base64.DEFAULT)` decodes the binary byte array, which is then parsed via `BitmapFactory.decodeByteArray(...)`.

- If the API returns a hosted image URL, OkHttp executes a secondary stream download, or Glide loads the URL directly into memory.

- The resulting `Bitmap` is immediately written to disk via `LocalImageStore.saveTempGeneratedImage(bitmap)` to prevent memory exhaustion and establish an absolute file path for Intent extras.


---

## 8. Image Customization API

### 8.1 Core Architectural Invariant: Original Room Photo Preservation

> [!IMPORTANT] Architectural Invariant (FR-CUS-006 & FR-CUS-007)

> During iterative customization in `ResultActivity`, the API client **MUST ALWAYS** transmit the downscaled original room photo (`EXTRA_ORIGINAL_PATH`) as the image input part. Under NO circumstances should a previously generated synthetic image be used as the input to a subsequent customization request. Using a generated image causes compounding visual artifacts, structural drift, perspective distortion, and loss of the user's authentic architectural room layout.


### 8.2 Customization Categories and Modification Modifiers

Per SRS v1.2 and PRD v1.0, customization supports exactly **six top-level categories**:

1. **Wall Color**: (e.g., White, Warm Beige, Charcoal Grey, Navy Blue, Sage Green, Terracotta).

2. **Furniture Style**: (e.g., Minimalist Wood, Modern Leather, Vintage Classic, Industrial Metal, Scandinavian Oak).

3. **Curtains**: (e.g., Sheer White Linen, Velvet Blackout, Roman Blinds, Geometric Drapes).

4. **Lighting**: (e.g., Warm Ambient Recessed, Modern Chandelier, Industrial Pendant, Natural Daylight).

5. **Carpet / Flooring**: (e.g., Hardwood Parquet, Plush Wool Rug, Polished Marble, Textured Jute Runner).

6. **Decorations**: (Sub-options include Indoor Plants (Fiddle Leaf Fig, Monstera) and Wall Paintings / Artwork (Abstract Canvas, Framed Photography)).


### 8.3 Customization Prompt Construction via `PromptBuilder.build(...)`

When a user modifies options in `ResultActivity`, the active `CustomOptions` data structure is updated. `PromptBuilder.build(roomType, style, colors, customOptions)` is re-invoked, merging base selections with specific additive modifier clauses.


### 8.4 Re-Generation Execution Flow

1. User confirms modifications in the Customization Bottom Sheet Dialog.

2. `ResultActivity` displays an indeterminate loading spinner and disables user interaction controls.

3. `AiClient.generateDesign(originalImagePath, customizedPrompt, callback)` is invoked.

4. On success, the newly generated bitmap is written to disk, and the new file path is passed to `DesignVersionManager`.


### 8.5 Session-Scoped Undo/Redo Navigation vs Persistent History

- **Session Scope (`DesignVersionManager`)**: Operates strictly in-memory during an active `ResultActivity` lifecycle. It maintains two stacks of generated image paths (`undoStack` and `redoStack`). Navigating Undo/Redo swaps the displayed image in `BeforeAfterView` without making network calls or database writes.

- **Persistent History (`DesignRepository`)**: Persists only when the user explicitly clicks the Save icon. Unsaved intermediate versions are purged from the cache when the activity finishes.


---

## 9. Request and Response Specifications

### 9.1 HTTP Headers

```http

POST /v1/images/generate HTTP/1.1

Host: api.ai-interiordesign.com

Authorization: Bearer sec_live_ai_9874598234759823475

Accept: application/json

User-Agent: AI-Interior-Design-Android/1.0 (Linux; Android 14; Pixel 8)

Content-Type: multipart/form-data; boundary=----WebKitFormBoundary7MA4YWxkTrZu0gW

Content-Length: 1489241

```


### 9.2 Multipart Request Envelope

```http

------WebKitFormBoundary7MA4YWxkTrZu0gW


Content-Disposition: form-data; name="prompt"


Content-Type: text/plain; charset=UTF-8





A photorealistic, professionally designed Modern style Living Room, featuring Warm Neutrals color scheme, with Sage Green painted walls, natural ambient lighting, 8k resolution, architectural photography.


------WebKitFormBoundary7MA4YWxkTrZu0gW


Content-Disposition: form-data; name="image"; filename="room_upload.jpg"


Content-Type: image/jpeg





[... Binary JPEG Image Stream (max 1920x1080, ~1.4 MB) ...]


------WebKitFormBoundary7MA4YWxkTrZu0gW--


```


### 9.3 AI Generation Request Specification

| Parameter | In | Type | Required | Description |
| :--- | :--- | :--- | :--- | :--- |
| `image` | formData | File (Binary) | Yes | Original source photo downscaled to <= 1920x1080 JPEG. |
| `prompt` | formData | String | Yes | Comprehensive text prompt built by `PromptBuilder`. |
| `room_type` | formData | String | No | Extracted room type metadata for analytics/conditioning. |
| `style` | formData | String | No | Target aesthetic style metadata. |
| `output_format` | formData | String | No | Desired format (`jpg` or `png`, default: `jpg`). |

### 9.4 AI Generation Response Specification

#### Successful Generation Response (`200 OK`)

```json

{

  "status": "success",

  "generation_id": "gen_9a8b7c6d5e4f3a2b1c",

  "created_at": 1732752000,

  "processing_time_ms": 4120,

  "data": {

    "image_url": "https://cdn.ai-interiordesign.com/outputs/gen_9a8b7c6d5e4f3a2b1c.jpg",

    "b64_json": null,

    "seed": 42891024,

    "width": 1920,

    "height": 1080,

    "content_type": "image/jpeg"

  }

}

```


### 9.5 Error Response Specification

#### API Error Response (`400 Bad Request` / `422 Unprocessable Entity`)

```json

{

  "status": "error",

  "error": {

    "code": "INVALID_IMAGE_PAYLOAD",

    "message": "Uploaded image exceeds maximum permissible dimension of 1920x1080 pixels.",

    "field": "image",

    "details": {

      "received_width": 4032,

      "received_height": 3024,

      "max_allowed": "1920x1080"

    }

  }

}

```


---

## 10. HTTP Methods and Status Codes

### 10.1 Standard HTTP Status Codes

| Code | Status | Meaning in AI Interior Design Context | Client Reaction / Recovery Strategy |
| :--- | :--- | :--- | :--- |
| `200` | OK | Image generated or customized successfully. | Parse image payload, save locally, update UI. |
| `400` | Bad Request | Malformed multipart payload or missing prompt/image part. | Abort call, log debug details, notify user. |
| `401` | Unauthorized | Missing, invalid, or expired AI provider API key. | Display developer configuration error alert. |
| `403` | Forbidden | Account quota depleted or API key lacks required scope. | Notify user: "Service access restricted or quota reached." |
| `413` | Payload Too Large | Image exceeds API binary limit (> 5 MB). | Trigger downscaling optimization and re-attempt. |
| `422` | Unprocessable Entity | Image contains corrupt EXIF metadata or no room detected. | Notify user: "Unable to process photo. Please select another." |
| `429` | Too Many Requests | Rate limit exceeded (concurrency or requests/minute). | Apply exponential backoff delay and notify user. |
| `500` | Internal Server Error | Vendor generative model crash or server fault. | Present error snackbar with "Retry Generation" button. |
| `502` | Bad Gateway | AI inference worker unreachable. | Retry after 3 seconds or fail gracefully. |
| `503` | Service Unavailable | Model overloaded or undergoing maintenance. | Display service maintenance dialog. |
| `504` | Gateway Timeout | Generation exceeded server-side timeout window (> 60s). | Trigger `AiCallback.onError("Generation timed out.")`. |

### 10.2 Firebase Authentication Error Code Mappings

| Firebase Exception Code | User-Facing Error Message | Remediation Action |
| :--- | :--- | :--- |
| `ERROR_INVALID_EMAIL` | "The email address format is invalid." | Highlight email input field with helper text. |
| `ERROR_WRONG_PASSWORD` | "Incorrect password. Please try again." | Clear password field and request re-entry. |
| `ERROR_USER_NOT_FOUND` | "No account exists with this email address." | Offer link to `RegisterActivity`. |
| `ERROR_USER_DISABLED` | "This account has been suspended." | Inform user to contact system administrator. |
| `ERROR_EMAIL_ALREADY_IN_USE` | "An account already exists with this email." | Offer link to `LoginActivity`. |
| `ERROR_WEAK_PASSWORD` | "Password must be at least 6 characters long." | Enforce password minimum requirement. |
| `ERROR_NETWORK_REQUEST_FAILED`| "Network error. Please check your internet connection." | Prompt user to verify WiFi/cellular connection. |

### 10.3 Cloud Firestore Error Code Mappings

| Firestore Exception Code | Cause / Architectural Context | Client Handling |
| :--- | :--- | :--- |
| `PERMISSION_DENIED` | Attempted read/write outside user's authenticated UID sub-collection. | Verify `FirebaseAuth` session validity. |
| `UNAVAILABLE` | Firestore service temporarily unreachable. | Rely on local persistence cache. |
| `DEADLINE_EXCEEDED` | Query timed out due to unstable network. | Prompt user to retry design retrieval. |
| `FAILED_PRECONDITION` | Missing required composite index for filtered queries. | Deploy required composite index. |

---

## 11. Authentication and Authorization

### 11.1 Client-to-Firebase Authentication

Communication between the mobile app and Firebase is secured via JSON Web Tokens (JWT). Upon successful login, the Firebase SDK acquires an ID Token signed by Google's authentication servers. The SDK injects this token into internal gRPC metadata headers on every database request. Cloud Firestore validates the token signature and extracts `request.auth.uid` before evaluating security rules.


### 11.2 Client-to-AI Provider Authentication

In the planned baseline implementation, the client authorizes requests against the external AI service using an API key transmitted via the HTTP `Authorization` header as a Bearer token:

```http

Authorization: Bearer <AI_API_KEY>

```


### 11.3 Secret Management & APK Security Assessment

To protect secret keys during source control management, the project employs Android's standard Gradle secret injection pattern:

1. The developer adds `AI_API_KEY=your_secret_key_here` into `local.properties`.

2. `local.properties` is included in `.gitignore` to prevent secret leakage to public or team Git repositories.

3. `app/build.gradle` extracts the property and injects it into `BuildConfig`:

```groovy

Properties properties = new Properties()

properties.load(project.rootProject.file('local.properties').newDataInputStream())

android {

    defaultConfig {

        buildConfigField "String", "AI_API_KEY", "\"" + properties.getProperty("AI_API_KEY") + "\""

    }

}

```


> [!WARNING] Critical Security Vulnerability Notice (OI-33)

> Storing API keys in `local.properties` and compiling them into `BuildConfig` protects Git repositories, but **DOES NOT protect the key against decompilation**. Anyone possessing the compiled `.apk` file can decompile it using standard tools (`jadx-gui`, `apktool`) and recover the plain-text key from `BuildConfig.class` or `classes.dex`.


### 11.4 Backend Proxy Gateway Architectural Proposal (OI-33)

To address the security limitation above, Open Issue **OI-33** proposes introducing a lightweight serverless Backend Proxy Gateway:

```

[Android Client] 

       | 

       | (1) POST /generate (Includes Firebase ID Token: Bearer <Firebase_JWT>)

       v

[Backend Proxy Gateway (Firebase Cloud Functions / Node.js)]

       | 

       | (2) Verify Firebase JWT (Extract and authenticate UID)

       | (3) Check user rate-limits and authorization

       | (4) Inject Master AI Key from Secret Manager

       v

[External AI Model Provider]

```

Under this proposed architecture, zero AI vendor credentials exist on client devices, completely mitigating reverse-engineering risks.


---

## 12. Error Handling

### 12.1 Client Callback Architecture (`AiCallback`)

Network operations in `AiClient` execute asynchronously and report results back to calling activities via the `AiCallback` Java interface:

```java

public interface AiCallback {

    void onSuccess(String generatedImagePath);

    void onError(String errorMessage);

}

```


### 12.2 User-Facing Error Message Mapping

Raw technical exceptions (e.g., `SocketTimeoutException`, `ConnectException`, HTTP 500) must **never** be shown directly to end users. The `AiClient` and UI controllers map technical errors to user-friendly messages:


| Technical Failure / Exception | User-Facing Display Message | UI Presentation |
| :--- | :--- | :--- |
| `java.net.SocketTimeoutException` | "Generation took longer than expected. Please check your connection and retry." | Snackbar with "Retry" action |
| `java.net.UnknownHostException` | "Unable to reach AI services. Please verify your internet connection." | Informational alert dialog |
| HTTP 429 Too Many Requests | "The server is currently busy. Please wait a moment before trying again." | Temporary toast / snackbar |
| HTTP 413 Payload Too Large | "Photo file size is too large. Image is being optimized." | Automatic retry with compression |
| HTTP 500 / 502 / 503 | "AI generation service encountered a temporary error. Please try again." | Snackbar with "Retry" action |
| `OutOfMemoryError` (Bitmap) | "Device ran out of memory processing this image. Please select a smaller photo." | Dialog with return to gallery |

### 12.3 Network Connectivity and Exception Interception

Before initiating any outbound network call, `NetworkUtils.isNetworkAvailable(Context)` checks device connectivity via Android's `ConnectivityManager`:

```java

public static boolean isNetworkAvailable(Context context) {

    ConnectivityManager cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);

    if (cm == null) return false;

    NetworkCapabilities caps = cm.getNetworkCapabilities(cm.getActiveNetwork());

    return caps != null && (caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||

                           caps.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||

                           caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET));

}

```


### 12.4 Validation and Pre-Flight Checks

Prior to initiating AI generation:

1. **Image Existence**: Verify that the file at `originalImagePath` exists on disk and has non-zero byte size.

2. **Prompt Non-Empty**: Verify that compiled prompt string is non-null and contains at least 10 characters.

3. **Dimension Check**: Verify image dimensions do not exceed 1920x1080 (trigger downscaling if necessary).


---

## 13. Timeout, Retry and Loading Behavior

### 13.1 Network Timeout Configurations (OkHttp)

AI image synthesis models require substantial inference computation time compared to standard REST data endpoints. The OkHttpClient timeout parameters are configured specifically for generative workloads:

```java

OkHttpClient client = new OkHttpClient.Builder()

    .connectTimeout(30, TimeUnit.SECONDS)  // TCP connection & TLS handshake

    .readTimeout(60, TimeUnit.SECONDS)     // Server inference processing window

    .writeTimeout(60, TimeUnit.SECONDS)    // Multipart binary image upload

    .retryOnConnectionFailure(true)        // Recover from broken TCP sockets

    .build();

```


### 13.2 Retry Strategy and Exponential Backoff

- **Transient Network Failures**: Automated retry with exponential backoff is applied for transient 502/503/504 errors:

  - Attempt 1: Immediate.

  - Attempt 2: Delay of 2 seconds.

  - Attempt 3: Delay of 4 seconds.

  - Max Retries: 2 automated retries before terminating and presenting the manual "Retry" button.

- **Non-Retryable Errors**: HTTP 400, 401, 403, and 422 fail immediately without retry.


### 13.3 UI Loading Indicator States and Lifecycle Safety

Generative operations display an indeterminate progress dialog or full-screen overlay:

- Visual feedback includes an animated spinner and cycling descriptive status messages ("Analyzing room geometry...", "Applying Modern styling...", "Synthesizing textures...").

- User interaction controls are disabled to prevent double-submission.

- **Lifecycle Safety**: Callbacks verify `!activity.isFinishing() && !activity.isDestroyed()` before updating UI elements to prevent `WindowManager$BadTokenException` or memory leaks.


---

## 14. Image Upload and Storage Flow

### 14.1 Client-Side Pre-Processing and Downscaling

High-resolution camera captures (e.g., 12 MP or 48 MP) produce massive file sizes (5 MB - 25 MB) that cause memory crashes and transmission timeouts. `ImageUtils.downscaleImage(...)` executes proportional downscaling:

```java

public static Bitmap downscaleBitmap(Bitmap original, int maxDimension) {

    int width = original.getWidth();

    int height = original.getHeight();

    if (width <= maxDimension && height <= maxDimension) return original;

    

    float ratio = (float) width / (float) height;

    int newWidth = (width > height) ? maxDimension : Math.round(maxDimension * ratio);

    int newHeight = (width > height) ? Math.round(maxDimension / ratio) : maxDimension;

    

    return Bitmap.createScaledBitmap(original, newWidth, newHeight, true);

}

```


### 14.2 Option A: Local File Storage Baseline (`LocalImageStore`)

- **Status**: Planned Implementation Baseline (Pending Approval) per Open Issue **OI-03**.

- **Class Owner**: Dildar Ali (`LocalImageStore`)

- **Storage Path**: `context.getFilesDir() / "designs" / {designId}.jpg`

- **Characteristics**: Stored on internal device storage; completely private to the application; wiped when app is uninstalled; zero cloud storage subscription costs.


### 14.3 Option B: Cloud Storage Alternative (`Firebase Storage`)

- **Status**: Proposed Alternative per Open Issue **OI-03**.

- **Storage Path**: `gs://ai-interior-design.appspot.com/users/{userId}/designs/{designId}.jpg`

- **Characteristics**: Uploads image binary to Google Cloud Storage bucket; returns secure HTTPS download URL; enables multi-device sync.


### 14.4 Architectural Storage Comparison & Cross-Device Sync Assessment

| Evaluation Dimension | Option A: Local Storage Baseline | Option B: Cloud Storage Alternative |
| :--- | :--- | :--- |
| **Approval Status** | Planned Implementation Baseline (Pending Approval) | Proposed Alternative (OI-03) |
| **Storage Location** | Internal Filesystem (`context.getFilesDir()`) | Firebase Cloud Storage Bucket |
| **Path in Firestore** | Local path string (e.g., `/data/user/0/.../designs/123.jpg`) | Public HTTPS URL (e.g., `https://firebasestorage...`) |
| **Cross-Device Sync (OI-26)**| **NO**. Path points to local storage; invalid on other devices. | **YES**. Accessible from any device logged into account. |
| **Offline Availability** | **Full**. Image exists on device disk permanently. | Requires network download or local caching. |
| **Cloud Hosting Costs** | **Zero**. No cloud bandwidth or storage consumption. | Consumes Firebase Storage free tier (5 GB cap). |

### 14.5 Public Gallery Export Flow

When the user downloads a design:

- On Android 10+ (API 29+), `LocalImageStore.exportToGallery(...)` uses `MediaStore.Images.Media` and `ContentResolver` to insert the image into the public `Pictures/AIInteriorDesign` directory without requiring broad runtime storage permissions.

- On Android 8.0 - 9.0 (API 26-28), `WRITE_EXTERNAL_STORAGE` permission is requested at runtime.


---

## 15. Data Models and JSON Schemas

### 15.1 Java Data Models

#### Design.java (Confirmed Data Model)

```java

public class Design {

    private String id;

    private String userId;

    private String title;

    private String roomType;

    private String style;

    private String colors;

    private String prompt;

    private String originalImagePath;

    private String generatedImagePath;

    private long timestamp;

    private boolean isFavorite;



    public Design() {} // Required for Firestore automatic deserialization



    // Getters, Setters, and Parameterized Constructor

}

```


#### CustomOptions.java (Confirmed Data Model)

```java

public class CustomOptions {

    private String wallColor;

    private String furnitureStyle;

    private String curtains;

    private String lighting;

    private String carpet;

    private String decorations;



    public CustomOptions() {}



    // Getters, Setters, and clear() method

}

```


### 15.2 JSON Schema: AI Generation Request

```json

{

  "$schema": "http://json-schema.org/draft-07/schema#",

  "title": "AiGenerationRequestMultipartMetadata",

  "type": "object",

  "required": ["prompt"],

  "properties": {

    "prompt": {

      "type": "string",

      "minLength": 10,

      "maxLength": 1000

    },

    "negative_prompt": {

      "type": "string",

      "maxLength": 500

    },

    "strength": {

      "type": "number",

      "minimum": 0.0,

      "maximum": 1.0

    }

  }

}

```


### 15.3 JSON Schema: AI Generation Response

```json

{

  "$schema": "http://json-schema.org/draft-07/schema#",

  "title": "AiGenerationResponse",

  "type": "object",

  "required": ["status", "data"],

  "properties": {

    "status": {

      "type": "string",

      "enum": ["success", "error"]

    },

    "generation_id": { "type": "string" },

    "created_at": { "type": "integer" },

    "processing_time_ms": { "type": "integer" },

    "data": {

      "type": "object",

      "properties": {

        "image_url": { "type": ["string", "null"], "format": "uri" },

        "b64_json": { "type": ["string", "null"] },

        "width": { "type": "integer" },

        "height": { "type": "integer" }

      }

    }

  }

}

```


### 15.4 JSON Schema: Firestore Design Document

```json

{

  "$schema": "http://json-schema.org/draft-07/schema#",

  "title": "FirestoreDesignDocument",

  "type": "object",

  "required": [

    "id", "userId", "title", "roomType", "style", 

    "colors", "prompt", "originalImagePath", 

    "generatedImagePath", "timestamp", "isFavorite"

  ],

  "properties": {

    "id": { "type": "string" },

    "userId": { "type": "string" },

    "title": { "type": "string" },

    "roomType": { "type": "string" },

    "style": { "type": "string" },

    "colors": { "type": "string" },

    "prompt": { "type": "string" },

    "originalImagePath": { "type": "string" },

    "generatedImagePath": { "type": "string" },

    "timestamp": { "type": "integer" },

    "isFavorite": { "type": "boolean" }

  }

}

```


---

## 16. Android Integration Details (Java)

### 16.1 Retrofit Service Interface (`AiApiService`)

```java

package com.example.aiinteriordesign.network;



import okhttp3.MultipartBody;

import okhttp3.RequestBody;

import okhttp3.ResponseBody;

import retrofit2.Call;

import retrofit2.http.Header;

import retrofit2.http.Multipart;

import retrofit2.http.POST;

import retrofit2.http.Part;



public interface AiApiService {

    @Multipart

    @POST("v1/images/generate")

    Call<ResponseBody> generateDesign(

        @Header("Authorization") String authHeader,

        @Part MultipartBody.Part image,

        @Part("prompt") RequestBody prompt

    );

}

```


### 16.2 OkHttpClient Configuration

```java

package com.example.aiinteriordesign.network;



import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;

import okhttp3.logging.HttpLoggingInterceptor;

import retrofit2.Retrofit;

import retrofit2.converter.gson.GsonConverterFactory;



public class ApiClient {

    private static final String BASE_URL = "https://api.ai-interiordesign.com/";

    private static Retrofit retrofit = null;



    public static Retrofit getClient() {

        if (retrofit == null) {

            HttpLoggingInterceptor logging = new HttpLoggingInterceptor();

            logging.setLevel(HttpLoggingInterceptor.Level.BODY);



            OkHttpClient okHttpClient = new OkHttpClient.Builder()

                .connectTimeout(30, TimeUnit.SECONDS)

                .readTimeout(60, TimeUnit.SECONDS)

                .writeTimeout(60, TimeUnit.SECONDS)

                .addInterceptor(logging)

                .build();



            retrofit = new Retrofit.Builder()

                .baseUrl(BASE_URL)

                .client(okHttpClient)

                .addConverterFactory(GsonConverterFactory.create())

                .build();

        }

        return retrofit;

    }

}

```


### 16.3 AI Client Wrapper Implementation (`AiClient`)

```java

package com.example.aiinteriordesign.network;



import android.content.Context;

import android.graphics.Bitmap;

import android.graphics.BitmapFactory;

import com.example.aiinteriordesign.BuildConfig;

import com.example.aiinteriordesign.storage.LocalImageStore;

import java.io.File;

import okhttp3.MediaType;

import okhttp3.MultipartBody;

import okhttp3.RequestBody;

import okhttp3.ResponseBody;

import retrofit2.Call;

import retrofit2.Callback;

import retrofit2.Response;



public class AiClient {

    private final Context context;

    private final AiApiService apiService;



    public interface AiCallback {

        void onSuccess(String generatedImagePath);

        void onError(String errorMessage);

    }



    public AiClient(Context context) {

        this.context = context.getApplicationContext();

        this.apiService = ApiClient.getClient().create(AiApiService.class);

    }



    public void generateDesign(String originalImagePath, String prompt, AiCallback callback) {

        File imageFile = new File(originalImagePath);

        if (!imageFile.exists()) {

            callback.onError("Source image file does not exist on disk.");

            return;

        }



        RequestBody reqFile = RequestBody.create(MediaType.parse("image/jpeg"), imageFile);

        MultipartBody.Part imagePart = MultipartBody.Part.createFormData("image", imageFile.getName(), reqFile);

        RequestBody promptPart = RequestBody.create(MediaType.parse("text/plain"), prompt);

        String authHeader = "Bearer " + BuildConfig.AI_API_KEY;



        apiService.generateDesign(authHeader, imagePart, promptPart).enqueue(new Callback<ResponseBody>() {

            @Override

            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {

                if (response.isSuccessful() && response.body() != null) {

                    try {

                        byte[] bytes = response.body().bytes();

                        Bitmap bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);

                        String tempPath = LocalImageStore.saveTempGeneratedImage(context, bitmap);

                        callback.onSuccess(tempPath);

                    } catch (Exception e) {

                        callback.onError("Failed to decode generated image: " + e.getMessage());

                    }

                } else {

                    callback.onError("Server returned HTTP error: " + response.code());

                }

            }



            @Override

            public void onFailure(Call<ResponseBody> call, Throwable t) {

                callback.onError("Network connection failed: " + t.getMessage());

            }

        });

    }

}

```


### 16.4 Prompt Builder Implementation (`PromptBuilder`)

Refer to Section 7.3 for complete implementation code.


### 16.5 Firestore Repository Implementation (`DesignRepository`)

```java

package com.example.aiinteriordesign.repository;



import com.example.aiinteriordesign.model.Design;

import com.google.firebase.firestore.FirebaseFirestore;

import com.google.firebase.firestore.Query;

import java.util.List;



public class DesignRepository {

    private final FirebaseFirestore db = FirebaseFirestore.getInstance();



    public interface RepositoryCallback<T> {

        void onSuccess(T result);

        void onError(Exception e);

    }



    public void saveDesign(Design design, RepositoryCallback<Void> callback) {

        db.collection("users").document(design.getUserId())

          .collection("designs").document(design.getId())

          .set(design)

          .addOnSuccessListener(aVoid -> callback.onSuccess(null))

          .addOnFailureListener(callback::onError);

    }



    public void getDesigns(String userId, RepositoryCallback<List<Design>> callback) {

        db.collection("users").document(userId)

          .collection("designs")

          .orderBy("timestamp", Query.Direction.DESCENDING)

          .get()

          .addOnSuccessListener(snapshot -> {

              List<Design> list = snapshot.toObjects(Design.class);

              callback.onSuccess(list);

          })

          .addOnFailureListener(callback::onError);

    }



    public void toggleFavorite(String userId, String designId, boolean isFavorite, RepositoryCallback<Void> callback) {

        db.collection("users").document(userId)

          .collection("designs").document(designId)

          .update("isFavorite", isFavorite)

          .addOnSuccessListener(aVoid -> callback.onSuccess(null))

          .addOnFailureListener(callback::onError);

    }

}

```


### 16.6 Image Loading and Display (`Glide`)

```java

Glide.with(context)

    .load(new File(design.getGeneratedImagePath()))

    .placeholder(R.drawable.placeholder_image)

    .error(R.drawable.error_image)

    .into(holder.imageViewDesign);

```


### 16.7 Cross-Activity Intent Extras Contract

Data transfer between activities utilizes 6 confirmed Intent Extras keys:

```java

public static final String EXTRA_ORIGINAL_PATH = "extra_original_path";   // String: absolute local path to original photo

public static final String EXTRA_GENERATED_PATH = "extra_generated_path"; // String: absolute local path to generated image

public static final String EXTRA_ROOM_TYPE = "extra_room_type";           // String: e.g. "Living Room"

public static final String EXTRA_STYLE = "extra_style";                   // String: e.g. "Modern"

public static final String EXTRA_COLORS = "extra_colors";                 // String: e.g. "Warm Neutrals"

public static final String EXTRA_PROMPT = "extra_prompt";                 // String: compiled prompt string

```


---

## 17. API Security and Privacy

### 17.1 Transport Layer Security (TLS)

All network communication is strictly encrypted using TLS 1.3 (with fallback to TLS 1.2 on legacy devices). Cleartext HTTP traffic is explicitly prohibited at the operating system level in `AndroidManifest.xml`:

```xml

<application

    android:usesCleartextTraffic="false"

    android:networkSecurityConfig="@xml/network_security_config">

</application>

```


### 17.2 API Key Protection Assessment

As documented in Section 11.3 and Open Issue **OI-33**, client-side API key injection represents an unavoidable attack surface in native mobile applications. While `local.properties` eliminates Git exposure, decompilation protection requires the Backend Proxy Gateway (OI-33).


### 17.3 User Privacy and Image Ephemerality

- In accordance with Option A baseline, user interior photographs remain strictly within private internal app storage.

- Uploaded photographs are transmitted only to the AI endpoint for inference and are not retained by external providers beyond transient processing.

- No personally identifiable information (PII) is included in generation payloads.


### 17.4 Android Security Best Practices

- File paths exposed to system intents (e.g., photo capture or social sharing) strictly utilize Android's secure `FileProvider` mechanism (`androidx.core.content.FileProvider`) to prevent `FileUriExposedException`.


---

## 18. Rate Limits and Usage Considerations

### 18.1 AI Vendor Quotas and Concurrency

- Standard commercial AI vision tiers typically impose rate limits (e.g., 5 to 20 requests per minute) and concurrency ceilings (e.g., 1-2 concurrent inferences per account).

- The client enforces single-flight execution: clicking "Generate" disables the button until the active request completes or times out.


### 18.2 Firebase Free-Tier (Spark) Limits

- Cloud Firestore Spark Tier allows 50,000 document reads, 20,000 document writes, and 20,000 document deletes per day at zero monetary cost.

- Storing lightweight metadata documents (~500 bytes per design) comfortably accommodates academic demonstration and testing without incurring costs.


### 18.3 Client-Side Throttling and Debouncing

- Rapid successive button clicks in customization dialogs are debounced using a 500 ms threshold window to prevent duplicate network calls.


---

## 19. API Testing Examples

### 19.1 cURL Testing Examples

#### Initial AI Generation Test

```bash

curl -X POST https://api.ai-interiordesign.com/v1/images/generate \

  -H "Authorization: Bearer YOUR_AI_API_KEY" \

  -H "Accept: application/json" \

  -F "image=@/path/to/sample_living_room.jpg;type=image/jpeg" \

  -F "prompt=A photorealistic, professionally designed Modern style Living Room, featuring Warm Neutrals color scheme, natural ambient lighting, 8k resolution."

```


#### Customization Re-Prompting Test

```bash

curl -X POST https://api.ai-interiordesign.com/v1/images/generate \

  -H "Authorization: Bearer YOUR_AI_API_KEY" \

  -H "Accept: application/json" \

  -F "image=@/path/to/ORIGINAL_living_room.jpg;type=image/jpeg" \

  -F "prompt=A photorealistic, professionally designed Modern style Living Room, featuring Warm Neutrals color scheme, with Sage Green painted walls, elegant Sheer White Linen curtains, natural ambient lighting, 8k resolution."

```


### 19.2 MockWebServer Unit Testing for Android

```java

@Test

public void testGenerateDesignSuccess() throws Exception {

    MockWebServer server = new MockWebServer();

    server.enqueue(new MockResponse()

        .setResponseCode(200)

        .setBody("dummy_image_binary_data")

        .addHeader("Content-Type", "image/jpeg"));

    server.start();



    // Configure Retrofit to point to server.url("/")

    // Execute AiClient.generateDesign and assert callback.onSuccess() is called

    server.shutdown();

}

```


### 19.3 Postman Collection Specification

A pre-configured Postman collection is defined containing:

1. `POST /v1/images/generate (Initial)` with file upload form.

2. `POST /v1/images/generate (Customization)` with modified prompt.

3. Environment variables: `baseUrl` and `apiKey`.


---

## 20. Open Issues, Assumptions and Dependencies

### 20.1 Open Issues Affecting API Implementation

| Issue ID | Title | Architectural Scope | Current Documented Status | API Documentation Impact |
| :--- | :--- | :--- | :--- | :--- |
| **OI-01** | AI Model Provider Selection | Generative AI Endpoint | Open / Pending Faculty & Team Sign-off | API schemas, URLs, and headers are documented as illustrative baselines. |
| **OI-03** | Image Storage Strategy | Design Image Persistence | Open (Option A is Planned Baseline) | Option A stores local paths in Firestore; Option B stores Cloud Storage URLs. |
| **OI-05** | API Rate Limiting & Cost | Inference Quota & Cost | Open / Under Review | Single-flight call throttling and debouncing implemented on client. |
| **OI-25** | BeforeAfterView Parameter Types | Visual Comparison View | Resolved (accepts File paths or Bitmaps) | `BeforeAfterView.setImages(...)` accepts local paths or pre-loaded Bitmaps. |
| **OI-26** | Cross-Device Sync under Option A| Multi-device data sharing | Open / Known Constraint | Local filesystem paths in Firestore cannot sync images across physical devices. |
| **OI-33** | API Key Security & Proxy Gateway| Reverse Engineering Mitigation| Architectural Proposal | Build-time `local.properties` used for baseline; Proxy proposed for production. |

### 20.2 Architectural Assumptions

1. The target Android device maintains reliable WiFi or cellular network connectivity during AI generation.

2. Google Firebase free-tier quotas are sufficient for university evaluation and demo purposes.

3. Selected third-party AI image provider supports standard multipart image-to-image inference.


### 20.3 External Dependencies

- `com.google.firebase:firebase-auth:22.3.1`

- `com.google.firebase:firebase-firestore:24.10.3`

- `com.squareup.retrofit2:retrofit:2.9.0`

- `com.squareup.retrofit2:converter-gson:2.9.0`

- `com.squareup.okhttp3:okhttp:4.12.0`

- `com.squareup.okhttp3:logging-interceptor:4.12.0`

- `com.github.bumptech.glide:glide:4.16.0`


---

## 21. Requirements Traceability Matrix

### 21.1 Functional Requirements Mapping

| SRS Requirement ID | Requirement Description | API Component / Java Method | Protocol / Target |
| :--- | :--- | :--- | :--- |
| `FR-AUT-001` | User Account Registration | `mAuth.createUserWithEmailAndPassword(...)` | Firebase Auth SDK (gRPC) |
| `FR-AUT-002` | Registration Validation | Client-side email/password length check | Local Android Client |
| `FR-AUT-003` | User Authentication / Sign-In | `mAuth.signInWithEmailAndPassword(...)` | Firebase Auth SDK (gRPC) |
| `FR-AUT-005` | User Logout | `mAuth.signOut()` | Firebase Auth SDK (Local/Cloud) |
| `FR-GEN-001` | Photo Upload & Ingestion | `UploadActivity` & `ImageUtils.downscaleBitmap` | Local Android Client |
| `FR-GEN-002` | Room & Style Selection | `SelectOptionsActivity` spinner selections | Local Android Client |
| `FR-GEN-003` | Text Prompt Generation | `PromptBuilder.build(...)` | Local Android Client |
| `FR-GEN-004` | AI Image Transformation Dispatch | `AiClient.generateDesign(...)` / `AiApiService` | HTTPS REST (`/v1/images/generate`) |
| `FR-CUS-001` | Customization Menu Presentation | `ResultActivity` Bottom Sheet Dialogs | Local Android Client |
| `FR-CUS-002` | Wall Color Customization | `CustomOptions.setWallColor(...)` | Local Android Client |
| `FR-CUS-003` | Furniture Style Customization | `CustomOptions.setFurnitureStyle(...)` | Local Android Client |
| `FR-CUS-004` | Decor Customization | `CustomOptions.setDecorations(...)` | Local Android Client |
| `FR-CUS-005` | Custom Prompt Construction | `PromptBuilder.build(room, style, col, opt)` | Local Android Client |
| `FR-CUS-006` | Preservation of Original Room Photo| `AiClient.generateDesign(EXTRA_ORIGINAL_PATH, ...)`| HTTPS REST (`/v1/images/generate`) |
| `FR-CUS-007` | Re-Generation Execution | `AiApiService.generateDesign(...)` | HTTPS REST (`/v1/images/generate`) |
| `FR-CUS-008` | Undo / Redo Session Navigation | `DesignVersionManager.undo()` / `redo()` | Local In-Memory Session Stacks |
| `FR-HIS-001` | Design Metadata Persistence | `DesignRepository.saveDesign(...)` | Cloud Firestore (`users/{uid}/designs`) |
| `FR-HIS-002` | History List Retrieval | `DesignRepository.getDesigns(...)` | Cloud Firestore Query |
| `FR-FAV-001` | Bookmark Design as Favorite | `DesignRepository.toggleFavorite(...)` | Cloud Firestore Document Update |
| `FR-FAV-002` | Filter Favorites List | `DesignRepository.getFavorites(...)` | Cloud Firestore Filtered Query |
| `FR-DLS-001` | Export Design to Device Gallery | `LocalImageStore.exportToGallery(...)` | Android `MediaStore` ContentResolver |

### 21.2 Non-Functional Requirements Mapping

| SRS NFR ID | Quality Attribute | Architectural Implementation in API Layer | Verification Criteria |
| :--- | :--- | :--- | :--- |
| `NFR-PER-001` | AI Generation Latency | 60s read timeout in OkHttpClient; progress indicator | Verified via OkHttp network timers |
| `NFR-PER-002` | Client Image Optimization | Pre-processing downscaling to <= 1920x1080 JPEG 85% | Verified via Bitmap byte size <= 5 MB |
| `NFR-SEC-001` | Secure Communication | Strict TLS 1.3 encryption, cleartext traffic disabled | Verified in `network_security_config.xml` |
| `NFR-SEC-002` | Database Authorization | Granular Firestore security rules checking `request.auth.uid` | Verified via Firestore Rules Unit Tests |
| `NFR-REL-001` | Error Resilience | User-friendly error mapping, single-flight debouncing | Verified via simulated offline conditions |

---

## 22. References

1. **Software Requirements Specification (SRS)**, Version 1.2, AI Interior Design Project Team, November 2026.

2. **Software Design Specification (SDS)**, Version 1.0, AI Interior Design Project Team, November 2026.

3. **Product Requirements Document (PRD)**, Version 1.0, AI Interior Design Project Team, November 2026.

4. **System Design Diagrams Package & Addendum**, Version 1.1, AI Interior Design Project Team, November 2026.

5. **Project Work Division Document**, Mobile Application Development, STMU, Fall 2026.

6. **Google Firebase Documentation**: [Firebase Authentication for Android](https://firebase.google.com/docs/auth/android/start) and [Cloud Firestore Android Documentation](https://firebase.google.com/docs/firestore/quickstart).

7. **Square Retrofit & OkHttp Documentation**: [Retrofit 2](https://square.github.io/retrofit/) and [OkHttp 3](https://square.github.io/okhttp/).

8. **Android Developers API Reference**: [Android Architecture Guides](https://developer.android.com/topic/architecture) and [MediaStore API](https://developer.android.com/training/data-storage/shared/media).
