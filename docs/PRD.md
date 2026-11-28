# PRODUCT REQUIREMENTS DOCUMENT (PRD)
## AI INTERIOR DESIGN – MOBILE APPLICATION
*“Smart Designs for Better Spaces”*

---

## Document Control

| Item | Details |
|---|---|
| University | Shifa Tameer-e-Millat University |
| Department | Department of Computing |
| Course | Mobile Application Development |
| Semester | 5th Semester |
| Instructor | Sir Shaban |
| Product | AI Interior Design Mobile Application |
| Platform | Android |
| Development Technology | Android Studio, Java and XML |
| Document | Product Requirements Document (PRD) |
| Version | 1.0 |
| Date | 27 November 2026 |
| Status | Draft for Team and Instructor Review |
| Primary Design Reference | Software Design Specification (SDS), Version 1.0 |
| Requirements Reference | Software Requirements Specification (SRS), Version 1.2 |

### Project Team

| # | Team Member | Registration Number | Project Responsibility |
|---|---|---|---|
| 1 | Laraib Safdar | BSCS-24F-0193 | Database, History, Favorites, Download and Share (Part 4) |
| 2 | Muhammad Usman Siddique | BSCS-24F-0204 | Result Screen, Customization and Undo/Redo (Part 3) |
| 3 | Haris Faisal | BSCS-24F-0190 | Photo Upload, Selection and AI Generation (Part 2) |
| 4 | Dildar Ali | BSCS-24F-0213 | App Setup, Authentication and Comparison View (Part 1) |

---

## Table of Contents

- [1. Executive Summary](#1-executive-summary)
- [2. Product Vision](#2-product-vision)
  - [2.1 Product Value](#21-product-value)
  - [2.2 Product Positioning](#22-product-positioning)
- [3. Problem Statement](#3-problem-statement)
- [4. Product Goals and Objectives](#4-product-goals-and-objectives)
  - [4.1 Primary Goals](#41-primary-goals)
  - [4.2 Product Objectives](#42-product-objectives)
- [5. Target Users](#5-target-users)
  - [5.1 Primary User](#51-primary-user)
- [6. Product Scope](#6-product-scope)
  - [6.1 In-Scope Features](#61-in-scope-features)
  - [6.2 Out-of-Scope Features](#62-out-of-scope-features)
- [7. Core Product Features and Requirements](#7-core-product-features-and-requirements)
  - [7.1 Authentication and Account Management](#71-authentication-and-account-management)
  - [7.2 Home Screen and Navigation](#72-home-screen-and-navigation)
  - [7.3 Room Image Upload](#73-room-image-upload)
  - [7.4 Room Type Selection](#74-room-type-selection)
  - [7.5 Interior Design Style Selection](#75-interior-design-style-selection)
  - [7.6 Color Selection](#76-color-selection)
  - [7.7 AI Image Generation](#77-ai-image-generation)
  - [7.8 Result Screen and Before-and-After Comparison](#78-result-screen-and-before-and-after-comparison)
  - [7.9 Interior Design Customization](#79-interior-design-customization)
  - [7.10 Regenerate Design](#710-regenerate-design)
  - [7.11 Undo and Redo](#711-undo-and-redo)
  - [7.12 Save Design](#712-save-design)
  - [7.13 Design History](#713-design-history)
  - [7.14 Favorites](#714-favorites)
  - [7.15 Design Details and Deletion](#715-design-details-and-deletion)
  - [7.16 Download Design](#716-download-design)
  - [7.17 Share Design](#717-share-design)
- [8. Primary User Journey](#8-primary-user-journey)
  - [8.1 End-to-End Design Journey](#81-end-to-end-design-journey)
  - [8.2 Customization Journey](#82-customization-journey)
- [9. User Stories and Acceptance Criteria](#9-user-stories-and-acceptance-criteria)
- [10. User Experience Requirements](#10-user-experience-requirements)
- [11. Product Success Criteria](#11-product-success-criteria)
- [12. Product Dependencies](#12-product-dependencies)
- [13. Constraints and Product Limitations](#13-constraints-and-product-limitations)
  - [13.1 Technical Constraints](#131-technical-constraints)
  - [13.2 AI Limitations](#132-ai-limitations)
  - [13.3 Storage Limitations](#133-storage-limitations)
  - [13.4 Design Version Limitation](#134-design-version-limitation)
- [14. Open Questions and Pending Decisions](#14-open-questions-and-pending-decisions)
- [15. Release Scope and Development Phases](#15-release-scope-and-development-phases)
- [16. Team Ownership and Responsibilities](#16-team-ownership-and-responsibilities)
- [17. Product Risks](#17-product-risks)
- [18. Product Analytics and Evaluation](#18-product-analytics-and-evaluation)
- [19. Requirements and Design Traceability](#19-requirements-and-design-traceability)
- [20. Approval and Sign-Off](#20-approval-and-sign-off)

---

# 1. Executive Summary

AI Interior Design is an Android mobile application that helps users visualize possible interior transformations of their existing rooms through artificial intelligence.

The user selects or captures a photograph of a room, chooses its room type, preferred interior design style and colors, and submits the selections for AI-based image generation. The application displays the redesigned room and allows the user to compare it with the original photograph.

Users can further customize the design through simple styling options, regenerate alternative designs, navigate between generated versions during the current session, save designs, manage favorites, view saved design history, download images and share them with other applications.

The product aims to make interior design visualization more accessible and convenient without requiring users to physically change their rooms before exploring design ideas.

# 2. Product Vision

**Vision Statement:**

To provide a simple and accessible AI-powered mobile experience that enables users to explore, visualize and preserve interior design ideas using photographs of their own rooms.

### 2.1 Product Value

The application provides value by:

- Helping users visualize room transformations before making physical changes.
- Reducing the difficulty of imagining different interior design styles.
- Providing AI-generated design alternatives from a user's own room photograph.
- Allowing users to explore different styling preferences.
- Providing original-versus-generated image comparison.
- Allowing users to save, revisit, download and share design results.

### 2.2 Product Positioning

AI Interior Design is positioned as an AI-assisted interior visualization application, not a professional architectural design, construction planning or exact room-measurement tool.

Generated images are visual previews. They do not guarantee exact furniture dimensions, room measurements, object placement or construction feasibility.

# 3. Problem Statement

Users often find it difficult to imagine how their rooms might look after changing furniture, colors, curtains, lighting or decorations.

Traditional interior design experimentation may require physical changes, purchasing sample materials or consulting a professional designer. These activities can involve additional effort and expense.

Users need a convenient way to explore possible room appearances before deciding whether to make real changes.

AI Interior Design addresses this problem by allowing users to submit an existing room photograph and receive an AI-generated redesign based on their selected preferences.

# 4. Product Goals and Objectives

## 4.1 Primary Goals

| ID | Goal | Expected Outcome |
|---|---|---|
| PG-01 | Simplify interior visualization | Users can generate a redesigned room image from their own photograph. |
| PG-02 | Provide design choice | Users can select room type, style and preferred colors. |
| PG-03 | Support visual comparison | Users can compare the original and generated room images. |
| PG-04 | Enable iterative exploration | Users can customize and regenerate design alternatives. |
| PG-05 | Preserve useful designs | Users can save and revisit their designs. |
| PG-06 | Support image portability | Users can download and share generated images. |
| PG-07 | Provide an integrated experience | All four development parts work as one Android application. |

## 4.2 Product Objectives

The completed application should enable a registered user to:

1. Create an account and log in.
2. Select a room photograph from Gallery or Camera.
3. Choose a room type, design style and colors.
4. Generate an AI-based room redesign.
5. Compare the original and redesigned images.
6. Customize the design using available options.
7. Regenerate alternative designs.
8. Use Undo and Redo during the active design session.
9. Save a design and access saved designs later.
10. Mark designs as favorites.
11. Download and share generated images.

# 5. Target Users

The following are representative user groups for the product. They are product-planning profiles, not additional system roles.

| User Group | Needs | Product Value |
|---|---|---|
| Homeowners | Explore room improvements before making changes | Visualize possible room transformations |
| Tenants | Explore decoration and styling ideas | Preview alternatives for existing spaces |
| Interior Design Enthusiasts | Experiment with different design styles | Generate and compare design alternatives |
| General Mobile Users | Use a straightforward design application | Simple photo-based workflow |

## 5.1 Primary User

The primary user is an individual who wants to visualize a different appearance for an existing bedroom, living room, kitchen or office.

The user is expected to have:

- An Android device.
- A room photograph or access to the device camera.
- An internet connection for AI generation.
- A registered account for authenticated application features.

# 6. Product Scope

## 6.1 In-Scope Features

The initial product release includes:

- Splash screen and application initialization.
- User registration, login and logout.
- Persistent authentication session.
- Home screen and bottom navigation.
- User profile screen.
- Room image selection through Gallery or Camera.
- Image permission handling and preprocessing.
- Room type selection.
- Interior design style selection.
- Color selection.
- Prompt construction.
- External AI image generation.
- AI generation loading and error handling.
- Result screen.
- Before-and-after comparison slider.
- Interior design customization.
- Regeneration.
- Current-session Undo and Redo.
- Saving design metadata.
- Design history.
- Favorites.
- Design details and deletion.
- Download to device Gallery.
- Image sharing through other applications.

## 6.2 Out-of-Scope Features

The following are not part of the current implementation baseline:

- 3D room visualization.
- Augmented Reality room measurement.
- Exact room dimensions and furniture measurement.
- Furniture size recommendations.
- Estimated renovation or furniture costs.
- Direct furniture purchasing links.
- Community design gallery.
- Professional designer consultation.
- Web application.
- iOS application.
- Administrative dashboard.
- Additional user roles.
- Object-level editing of only one furniture item or decoration.

These may be considered future enhancements if approved separately.

# 7. Core Product Features and Requirements

Priority definitions:

- **Must Have:** Required for the planned core application.
- **Should Have:** Important supporting functionality included in the documented scope.
- **Could Have:** Optional improvement that may be considered after core functionality.

The priorities below are product-planning priorities. They do not change the source requirements or automatically authorize additional functionality.

## 7.1 Authentication and Account Management

**Priority: Must Have**

Description:

Users should be able to register and log in before accessing authenticated application functionality.

Key capabilities:

- User registration.
- User login.
- Logout.
- Persistent login session.
- Authentication state checking.
- User-specific data access.

Expected outcome:

A registered user can access the application and their own saved designs.

## 7.2 Home Screen and Navigation

**Priority: Must Have**

The home screen provides access to the main application areas.

Bottom navigation sections:

1. New Design
2. History
3. Favorites
4. Profile

Expected outcome:

Users can move between the main application sections through clear navigation.

## 7.3 Room Image Upload

**Priority: Must Have**

Users should be able to provide a room photograph through:

- Device Gallery.
- Device Camera.

The application should:

- Handle the required permissions or system photo-selection access.
- Display the selected photograph.
- Allow the user to replace the selected photograph.
- Prepare the image for AI generation.
- Preserve the original image separately from generated images.

Expected outcome:

The selected room photograph becomes the original input for the design session.

## 7.4 Room Type Selection

**Priority: Must Have**

The user should select one of the supported room types:

- Bedroom
- Living Room
- Kitchen
- Office

Expected outcome:

The selected room type is used when constructing the AI generation prompt.

## 7.5 Interior Design Style Selection

**Priority: Must Have**

The user should be able to choose an available design style:

- Modern
- Minimalist
- Luxury
- Traditional

Expected outcome:

The selected style influences the generated room appearance.

## 7.6 Color Selection

**Priority: Must Have**

The application should provide color selection as part of the initial design configuration.

Expected outcome:

Selected color preferences are included in the generation prompt.

The exact color palette and number of selectable colors remain subject to the approved UI design and implementation decisions.

## 7.7 AI Image Generation

**Priority: Must Have**

Description:

The application sends the original room photograph and the constructed design prompt to an external image-to-image AI service.

Key capabilities:

- Construct a prompt using room type, style and colors.
- Submit the original room image.
- Display a loading indicator while processing.
- Receive the generated image.
- Store the generated image locally.
- Handle network, API and generation failures.
- Display the result after successful generation.

Expected outcome:

The user receives a full-room redesigned image based on the selected preferences.

**Important product limitation:** Generation depends on the selected AI provider, internet connection, image quality, provider limits and service availability.

## 7.8 Result Screen and Before-and-After Comparison

**Priority: Must Have**

The result screen displays the generated design and provides access to the documented result actions.

The before-and-after comparison allows the user to compare:

- Original room photograph.
- AI-generated room image.

The comparison slider should be operable through dragging.

Expected outcome:

The user can visually understand the difference between the original room and the generated design.

## 7.9 Interior Design Customization

**Priority: Must Have**

Users should be able to customize their design using six main categories:

| ID | Customization Category |
|---|---|
| CUS-01 | Wall Color |
| CUS-02 | Furniture Style |
| CUS-03 | Curtains |
| CUS-04 | Lighting |
| CUS-05 | Carpet/Flooring |
| CUS-06 | Decorations |

Plants and paintings are sub-options under Decorations, not separate main categories.

Customization behavior:

1. The user opens the customization interface.
2. The user selects available styling options.
3. The application builds an updated prompt.
4. The application sends the original room photograph and updated prompt to the AI service.
5. A new full-room image is generated.
6. The generated version becomes the current version in the active session.

**Critical requirement:** Every customization request must use the original uploaded room photograph as its input, not the previously generated image.

The feature provides full-image regeneration. It does not promise isolated editing of only one object.

## 7.10 Regenerate Design

**Priority: Should Have**

The user should be able to request another design using the original photograph and the selections currently in effect.

Expected outcome:

A new generated version is added to the active session.

The application must not guarantee that every regeneration produces a visibly different image.

## 7.11 Undo and Redo

**Priority: Should Have**

The application should provide current-session version navigation.

Expected behavior:

- Undo moves to the previous generated version.
- Redo moves to the next available version.
- Buttons are disabled when their respective actions are unavailable.
- Navigation between existing versions does not require a new AI request.
- New generated versions are added to the session version manager.

**Scope boundary:** The baseline version manager is session-based. Permanent storage of every customized version and reopening all such versions after an application restart are not confirmed product commitments.

## 7.12 Save Design

**Priority: Must Have**

Users should be able to save the currently displayed design.

The saved design metadata includes:

- Design ID.
- User ID.
- Original image path.
- Generated image path.
- Room type.
- Design style.
- Selected colors.
- Prompt.
- Favorite status.
- Creation timestamp.

Expected outcome:

The saved design is associated with the authenticated user and can be accessed through the documented saved-design functionality.

**Important unresolved decision:** The baseline Design model stores one generated image path. Whether multiple customized versions should be saved as separate records or as a persistent version collection remains TBD.

## 7.13 Design History

**Priority: Must Have**

The History section should display designs saved by the logged-in user.

Expected behavior:

- Retrieve the user's saved designs.
- Display designs newest first.
- Show an empty state when no designs exist.
- Open a selected design's detail screen.
- Reflect successful save and deletion operations.

History should not imply that every unsaved session version is permanently available.

## 7.14 Favorites

**Priority: Should Have**

Users should be able to:

- Mark a saved design as a favorite.
- Remove a design from favorites.
- View only favorite designs.
- Open a favorite design's detail screen.

Favorite state should persist with the saved design record.

## 7.15 Design Details and Deletion

**Priority: Should Have**

The detail screen should display:

- Original image.
- Generated image.
- Room type.
- Design style.
- Selected colors.
- Creation date.

Available actions include:

- Favorite or unfavorite.
- Delete.
- Download.
- Share.

The exact delete-confirmation behavior and local-file cleanup policy remain subject to the documented pending decisions.

## 7.16 Download Design

**Priority: Should Have**

Users should be able to download the generated image to the device Gallery.

Expected behavior:

- Copy the currently displayed generated image.
- Use Android MediaStore.
- Confirm successful download.
- Show an error message if the operation fails.

Downloading should not modify the application's stored original or generated image.

## 7.17 Share Design

**Priority: Should Have**

Users should be able to share the generated image through compatible applications.

Expected behavior:

- Use Android FileProvider.
- Use an ACTION_SEND intent.
- Provide temporary read access to the shared image.
- Display the Android sharing interface.
- Handle missing files or unavailable sharing targets.

# 8. Primary User Journey

## 8.1 End-to-End Design Journey

1. User opens the application.
2. User registers or logs in.
3. User reaches the Home screen.
4. User opens New Design.
5. User selects a room photograph from Gallery or Camera.
6. User selects the room type.
7. User selects the design style.
8. User selects preferred colors.
9. User presses Generate.
10. The application constructs the prompt.
11. The application sends the original image and prompt to the AI service.
12. The application displays the generated result.
13. User compares the original and generated images.
14. User may customize or regenerate the design.
15. User may use Undo and Redo between available session versions.
16. User saves the currently displayed design.
17. User may download or share the generated image.
18. User can later access the saved design through History or Favorites.

## 8.2 Customization Journey

1. User opens Customize.
2. User selects one or more available customization options.
3. User presses Generate.
4. The application builds an updated prompt.
5. The original room photograph is submitted again.
6. A new full-room design is generated.
7. The new version becomes the current session version.
8. User may compare, undo or redo.

# 9. User Stories and Acceptance Criteria

| ID | User Story | Acceptance Criteria |
|---|---|---|
| US-01 | As a user, I want to register so that I can access the application. | A valid registration creates an authenticated account; errors are communicated. |
| US-02 | As a user, I want to log in so that I can access my account. | Valid credentials allow access; invalid credentials do not. |
| US-03 | As a user, I want to upload a room photograph so that I can redesign it. | Gallery and Camera selection are available and the selected image is displayed. |
| US-04 | As a user, I want to select a room type so that the AI understands the room. | Supported room types can be selected. |
| US-05 | As a user, I want to choose a design style and colors so that the result reflects my preferences. | Selected preferences are included in the generation prompt. |
| US-06 | As a user, I want to generate a room redesign so that I can visualize a new appearance. | A successful AI response produces and displays a generated image. |
| US-07 | As a user, I want to compare original and generated images. | The comparison view displays both images and supports slider interaction. |
| US-08 | As a user, I want to customize the design so that I can explore other styling choices. | Customization generates a new full image from the original photograph. |
| US-09 | As a user, I want to regenerate a design so that I can explore another result. | A successful request adds a new session version. |
| US-10 | As a user, I want to undo or redo so that I can revisit session designs. | Available versions can be navigated without a new generation request. |
| US-11 | As a user, I want to save a design so that I can access it later. | The current design is saved under the authenticated user's record. |
| US-12 | As a user, I want to view my history so that I can reopen saved designs. | Only the logged-in user's saved designs are displayed. |
| US-13 | As a user, I want to mark favorites so that I can find preferred designs. | Favorite state is saved and reflected in Favorites. |
| US-14 | As a user, I want to delete a saved design so that I can remove it. | A successful deletion removes the record from the relevant lists. |
| US-15 | As a user, I want to download a design so that I can keep it in my Gallery. | The generated image is copied to Gallery and success or failure is communicated. |
| US-16 | As a user, I want to share a design so that I can send it to other applications. | The Android share interface opens with the selected image. |

# 10. User Experience Requirements

The application should provide a straightforward and consistent experience.

Key UX expectations:

- Clear labels for navigation and actions.
- Simple selection controls.
- Clear indication of the selected room type, style and colors.
- Visible loading feedback during AI operations.
- Clear error messages when an operation fails.
- Empty states for History and Favorites.
- Visible disabled states for unavailable Undo and Redo actions.
- Usable before-and-after comparison controls.
- Consistent application theme and visual styling.
- Appropriate handling of device rotation and screen layouts as defined in the software requirements.

The detailed screen layouts, component hierarchy and interaction implementation are defined in the SDS.

# 11. Product Success Criteria

The product will be considered functionally successful when the following outcomes can be demonstrated:

| ID | Success Criterion | Verification |
|---|---|---|
| SC-01 | A user can register and log in. | Authentication demonstration and testing |
| SC-02 | A user can select a room photograph. | Gallery and Camera testing |
| SC-03 | A user can configure room type, style and colors. | UI demonstration |
| SC-04 | A valid generation request can return and display an AI-generated image. | End-to-end AI integration test |
| SC-05 | Original and generated images can be compared. | Slider interaction test |
| SC-06 | Customization uses the original photograph. | Request-input verification |
| SC-07 | Undo and Redo work for available session versions. | Version-navigation testing |
| SC-08 | A saved design can be reopened from History. | Save and retrieval test |
| SC-09 | Favorites can be added and removed. | Persistence test |
| SC-10 | A generated image can be downloaded and shared. | Device integration test |
| SC-11 | A user cannot access another user's saved design records. | Firestore authorization testing |
| SC-12 | The integrated application works end to end on a real Android phone. | Final integration testing |

No unsupported numerical performance, accuracy or AI quality guarantees are introduced in this PRD.

# 12. Product Dependencies

The product depends on the following external and internal components:

| Dependency | Purpose | Status |
|---|---|---|
| Android Studio | Android development environment | Planned |
| Java | Application programming language | Confirmed |
| XML | UI layout implementation | Confirmed |
| Firebase Authentication | User identity and authentication | Planned |
| Cloud Firestore | Saved design metadata | Planned |
| External image-to-image AI API | Room image generation | Provider TBD |
| Retrofit or OkHttp | AI service communication | One to be selected |
| Glide | Image loading and display | Planned |
| Android Camera | Capturing room photographs | Required integration |
| Android Gallery / Photo Picker | Selecting room photographs | Required integration |
| MediaStore | Saving images to Gallery | Planned |
| FileProvider | Secure image sharing | Planned |
| Git/GitHub | Team source-code collaboration | Planned |
| Figma or hand-drawn wireframes | UI planning | As per proposal |

# 13. Constraints and Product Limitations

## 13.1 Technical Constraints

- The application is an Android application.
- Java and XML are the specified development technologies.
- AI generation requires an internet connection.
- The selected AI service must support image-to-image generation.
- AI provider selection depends on image quality, image input support, pricing, usage limits and student access.
- Minimum supported Android SDK remains TBD.
- The AI provider's API contract remains TBD until selection and testing.

## 13.2 AI Limitations

- Results depend on the quality of the original photograph.
- Furniture placement and room dimensions may not be exact.
- Generation time depends on internet speed and AI service availability.
- AI providers may impose usage limits or charges.
- Customization generates a new full-room image rather than editing only one selected object.

## 13.3 Storage Limitations

The baseline design uses local application storage for image files and Firestore for design metadata.

Local image paths stored in Firestore do not automatically make image files available on another device. Local files may become unavailable if application data is cleared or the application is uninstalled.

Firebase Storage adoption remains a pending decision.

## 13.4 Design Version Limitation

The baseline version manager maintains generated versions during the active result session.

Persistent customized-version history and reopening every customized version after application restart remain unresolved. The product must not advertise this as a confirmed feature until the data model and behavior are approved.

# 14. Open Questions and Pending Decisions

The following matters must be resolved by the project team and, where necessary, the instructor before the corresponding implementation is finalized.

| ID | Pending Decision | Why It Matters |
|---|---|---|
| OI-01 | Which AI image-to-image provider will be selected? | Determines API integration, cost and generation behavior. |
| OI-02 | What are the selected provider's pricing and usage limits? | Determines practical access for student users. |
| OI-03 | Will image files remain in local app storage or use Firebase Storage? | Affects persistence and cross-device availability. |
| OI-04 | What minimum Android SDK will be supported? | Affects compatibility and implementation. |
| OI-05 | What exact image size and preprocessing settings will be adopted? | Affects upload size and AI compatibility. |
| OI-06 | What is the final color palette and set of selectable values? | Needed for consistent UI and prompt construction. |
| OI-07 | What exact options will be available under each customization category? | Needed for the customization interface. |
| OI-08 | Will customization selections be retained when the customization panel is reopened? | Defines selection behavior. |
| OI-09 | What is the approved behavior when new versions are added after Undo? | Defines session version branching. |
| OI-10 | Will customized versions be saved separately or only the currently displayed design? | Affects persistent history and data structure. |
| OI-11 | What is the approved behavior for local image cleanup after deleting a saved design? | Prevents orphaned files or accidental deletion. |
| OI-12 | What will be the final download filename, format and Gallery folder? | Defines export behavior. |
| OI-13 | What are the AI provider's image retention and model-training policies? | Affects user privacy disclosures. |
| OI-14 | What is the final approach for protecting AI API credentials in a distributed application? | A client-side key can be extracted from an APK; repository hygiene alone does not secure it. |

Until these decisions are approved, the relevant product behavior must remain marked TBD.

# 15. Release Scope and Development Phases

The project proposal defines a phased development approach. The following roadmap organizes that approach into product milestones.

| Phase | Product Milestone | Main Deliverables |
|---|---|---|
| Phase 1 | Planning and AI evaluation | Select and test AI provider; plan application screens |
| Phase 2 | Application foundation | Authentication, photo upload, room type and style selection |
| Phase 3 | Core AI functionality | AI API integration, prompt building and generated result display |
| Phase 4 | Visual result and saved designs | Before/after comparison, save, History and Favorites |
| Phase 5 | Advanced user actions | Customization, regeneration, Undo/Redo, download and sharing |
| Phase 6 | Finalization | Integration testing, bug fixing, final report and presentation |

The core application should be prioritized before optional future enhancements.

# 16. Team Ownership and Responsibilities

| Team Member | Assigned Area | Main Deliverables |
|---|---|---|
| Laraib Safdar | Part 4 | Firestore, save, History, Favorites, design details, download, share, final report and presentation |
| Muhammad Usman Siddique | Part 3 | Result screen, customization, regeneration, Undo/Redo and session version management |
| Haris Faisal | Part 2 | Photo upload, room type/style/color selection, AI API testing and integration, prompt construction and error handling |
| Dildar Ali | Part 1 | Application setup, Firebase authentication, home screen, profile, theme, before-and-after comparison and overall testing |

All team members must integrate their work into one application using the shared classes, methods, constants and Intent extras specified in the SRS and SDS.

# 17. Product Risks

| Risk | Potential Impact | Mitigation Approach |
|---|---|---|
| AI provider unavailable | Core generation feature cannot operate | Evaluate and test providers before final integration |
| AI service costs or limits | Restricted testing and usage | Evaluate student access, pricing and quotas |
| Poor input photograph | Unsatisfactory generated output | Provide clear photo-selection guidance |
| Slow network or generation | Poor user experience | Display loading feedback and handle timeouts |
| API key exposure | Unauthorized API usage | Evaluate a secure credential strategy; consider a backend proxy |
| Local image loss | Saved design image may become unavailable | Resolve the storage strategy and communicate its limitations |
| Firestore authorization errors | Unauthorized data access or failed operations | Apply and test user-specific security rules |
| Team integration conflicts | Inconsistent application behavior | Follow shared interfaces, Git branches and integration testing |
| Persistent version-history ambiguity | Confusing Save and History behavior | Resolve the version-persistence decision before promising it |

# 18. Product Analytics and Evaluation

The academic project will evaluate the product primarily through functional demonstrations and testing.

Useful evaluation observations include:

- Whether users can complete the main design journey.
- Whether AI generation succeeds with the selected provider.
- Whether the generated result is displayed correctly.
- Whether customization uses the original photograph.
- Whether saved designs are retrieved for the correct user.
- Whether download and sharing work on the target Android device.
- Whether errors are handled without application crashes.

No analytics SDK, user-tracking system or numerical adoption target is included in the current product scope.

# 19. Requirements and Design Traceability

The PRD describes product goals and user-facing behavior. Detailed implementation and test obligations remain governed by the SRS and SDS.

| PRD Area | SRS Reference Area | SDS Reference Area |
|---|---|---|
| Authentication | FR-REG, FR-LOGIN | Authentication Module |
| Home and navigation | Navigation and Profile requirements | Home and Navigation Module |
| Image upload | Image Upload requirements | Image Upload Module |
| Room configuration | Room Type, Style and Color requirements | Design Selection Module |
| AI generation | FR-AI and FR-ERR | AI Image Generation Module |
| Result and comparison | Result and Comparison requirements | Result and Before/After Modules |
| Customization | FR-CUS | Customization Module |
| Regeneration | FR-REG | AI and Result Modules |
| Undo and Redo | FR-UR | Version Management Module |
| Save and History | FR-SAVE and FR-HIST | Save, History and Favorites Modules |
| Favorites | FR-FAV | History and Favorites Module |
| Design details | FR-DET | Data and UI Modules |
| Download | FR-DL | Download and Share Module |
| Share | FR-SH | Download and Share Module |
| Security | NFR and security constraints | Security and Privacy Design |

The exact requirement IDs and implementation contracts must be taken from the approved SRS and SDS versions.

# 20. Approval and Sign-Off

This PRD is prepared as the product-level description of AI Interior Design Mobile Application. It should be reviewed alongside the SRS and SDS before being treated as the approved product baseline.

| Role | Name | Signature | Date |
|---|---|---|---|
| Project Team Member | Laraib Safdar | __________ | __________ |
| Project Team Member | Muhammad Usman Siddique | __________ | __________ |
| Project Team Member | Haris Faisal | __________ | __________ |
| Project Team Member | Dildar Ali | __________ | __________ |
| Project Instructor | Sir Shaban | __________ | __________ |

---

**End of Product Requirements Document**

**Document Version:** 1.0  
**Product:** AI Interior Design – Mobile Application  
**Institution:** Shifa Tameer-e-Millat University
