# SYSTEM DESIGN DIAGRAMS — TECHNICAL AUDIT AND REVISION REPORT
## Version 1.0 to Version 1.1 Revision Package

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
| **Platform** | Android (API 24+ / 26+ TBD) |
| **Document** | Technical Audit and Revision Report |
| **Release Version** | 1.1 |
| **Audit Date** | 27 November 2026 |
| **Status** | Formal Technical Review & Correction Report |
| **Target Directory** | `05_System_Design_Diagrams/` |
| **Referenced Documents** | `SRS.md` (v1.2), `SDS.md` (v1.0), `PRD.md` (v1.0), `Project_Work_Division.docx` |

### Project Team

| # | Team Member | Registration Number | Assigned Area |
|---|---|---|---|
| 1 | **Laraib Safdar** | BSCS-24F-0193 | Part 1: Setup, Auth, Navigation, Comparison View |
| 2 | **Muhammad Usman Siddique** | BSCS-24F-0204 | Part 2: Image Ingestion, Selection, AI Generation |
| 3 | **Haris Faisal** | BSCS-24F-0190 | Part 3: Result Screen, Customization, Version Stack |
| 4 | **Dildar Ali** | BSCS-24F-0213 | Part 4: Data, Storage, History, Favorites, Export |

---

# 1. Executive Summary

Following a professional technical audit of the initial **System Design Diagrams Package (Version 1.0)** against the approved project source documents (`SRS.md` v1.2, `SDS.md` v1.0, `PRD.md` v1.0, and `Project_Work_Division.docx`), a targeted architectural revision pass has been completed, advancing the diagram suite to **Version 1.1**.

The audit identified eight (8) specific technical, terminology, encoding, and security discrepancies in the initial release. All twelve (12) `.drawio` source files, twelve (12) `.svg` vector exports, and twelve (12) high-resolution `.png` renders have been re-engineered, verified, and re-synchronized.

### Summary of Audit Outcomes:
- **Clean Draw.io Encoding:** Eliminated 968 instances of XML double-escaping (`&amp;lt;b&amp;gt;`) across the `.drawio` files, allowing diagrams.net to render rich HTML text, bold headers, and styled notes natively without displaying literal HTML tags.
- **Security Rule Hardening:** Identified a critical logical vulnerability in `SDS.md` §6.3 where a broad `allow read, write` rule inadvertently nullified narrower `allow create` ownership checks. Replaced it in the architecture diagrams with granular, non-relational CRUD authorization policies.
- **Open Issue Realignment:** Disentangled mislabeled references to **OI-25** (which governs `BeforeAfterView.setImages()` parameter types) and re-anchored API key security and backend proxy architecture to **OI-33**.
- **Storage Decision Clarification:** Accurately classified **Option A** (`LocalImageStore`) as the *Planned Implementation Baseline (Pending Approval)* and **Option B** (`Firebase Storage`) as the *Proposed Alternative* under **OI-03**, documenting the physical device boundary.
- **Strict Invariant Citation:** Corrected customization and workflow citations to explicitly reference **FR-CUS-006** and **FR-CUS-007** (original room photo invariant) and **FR-CUS-005** (`PromptBuilder.build`).

---

# 2. Detailed Technical Audit and Correction Register

The table below summarizes each audited issue, the technical correction applied, the affected diagrams, source requirement references, and validation results:

| Issue ID | Category | Original Problem in v1.0 | Technical Correction Applied in v1.1 | Affected Diagrams | Source Document Reference | Validation Result |
|:---:|---|---|---|---|---|:---:|
| **AUD-01** | Open Issue Alignment | API key protection and the Backend Proxy Gateway were incorrectly labeled as **OI-25**. | Replaced all API proxy references with **OI-33**. Preserved **OI-25** exclusively for `BeforeAfterView.setImages()` parameter types. | Diagrams 01, 02, 08, 09, Addendum | `SRS.md` §12 (OI-25, OI-33), `SDS.md` §13 | **RESOLVED** |
| **AUD-02** | Storage Architecture | Option A was described as an approved, confirmed final storage decision. | Reclassified Option A as `PLANNED BASELINE — PENDING TEAM/INSTRUCTOR APPROVAL` and Option B as `PROPOSED ALTERNATIVE` under **OI-03**. Documented that local paths do not sync across devices (**OI-26**). | Diagrams 01, 02, 03, 04, 07, 08, 11, 12, Addendum | `SRS.md` CON-11, A-07, OI-03, OI-26; `SDS.md` §6.4 | **RESOLVED** |
| **AUD-03** | Firestore Security Rules | Diagram 07 and SDS §6.3 utilized a broad `allow read, write` rule alongside a narrower `allow create` check, creating an OR-bypass. | Replaced broad rule with granular, independent `read`, `create`, `update`, and `delete` policies enforcing `request.auth.uid == userId` and immutable ownership. | Diagram 07, Addendum | `SDS.md` §6.3, §10.2; Firebase Security Guidelines | **RESOLVED** |
| **AUD-04** | Firestore ERD Terminology | Firestore ERD described `userId` as a relational "Foreign Key" and used relational table terminology. | Replaced relational phrasing with native NoSQL document hierarchy and Document Ownership Association. Confirmed `createdAt : Long` (epoch ms) and justified composite indexes. | Diagram 07, Addendum | `SRS.md` §6.1, `SDS.md` §6.1, §6.2 | **RESOLVED** |
| **AUD-05** | Customization Invariants | Customization diagrams cited FR-CUS-005 for the original-photo invariant and used non-existent method `buildCustomPrompt()`. | Realigned original-photo invariant to **FR-CUS-006** and **FR-CUS-007**. Realigned method signature to confirmed `PromptBuilder.build(...)` per **FR-CUS-005**. Marked endpoints illustrative/TBD. | Diagrams 01, 02, 03, 04, 05, 06, 09, 10, 11, Addendum | `SRS.md` FR-CUS-005, 006, 007; `SDS.md` §4.7 | **RESOLVED** |
| **AUD-06** | Version Management Scope | Session versioning and persistent history were conflated; redo branch behavior was unreferenced. | Reaffirmed `DesignVersionManager` as an in-memory session stack. Cited **OI-10** for clearing redo branch on new generation and **OI-32** for unresolved multi-version persistence. | Diagrams 01, 02, 05, 06, 07, 09, 12, Addendum | `SRS.md` A-05, A-06, OI-10, OI-32; `SDS.md` §4.8 | **RESOLVED** |
| **AUD-07** | Draw.io XML Encoding | Draw.io XML source files contained double-escaped entities (`&amp;lt;b&amp;gt;`), causing literal HTML tags to display on canvas. | Re-engineered `DrawIOBuilder` to sanitize and escape HTML tags properly into native XML attribute values. Eliminated 968 double-escaped instances across all 12 files. | All 12 `.drawio` files | diagrams.net XML specification | **RESOLVED** |
| **AUD-08** | Interface Harmonization | Minor method signature inconsistencies between Component, Class, and Sequence diagrams. | Harmonized `PromptBuilder.build()`, `AiClient.generateDesign()`, `LocalImageStore.persistGeneratedImage()`, and 6 Intent Extras across all 12 diagrams. | Diagrams 02, 04, 05, 09, 12 | `SDS.md` Section 7 | **RESOLVED** |

---

# 3. In-Depth Analysis of Critical Corrections

### 3.1 Issue 1: Open Issue Realignment (OI-25 vs. OI-33)
- **Original Discrepancy:** In Version 1.0, Diagram 01, Diagram 08, and the Addendum referenced **OI-25** when discussing client-side API key vulnerability and the proposed Backend Proxy Gateway.
- **Root Cause Analysis:** In `SRS.md` §12, **OI-25** is explicitly defined as:
  > *OI-25: What are the parameter types of `BeforeAfterView.setImages(original, generated)`? (String file paths vs. Bitmaps / Uris).*
  
  In contrast, **OI-33** is explicitly defined as:
  > *OI-33: API Key Protection in Distributed Builds: Storing the API key in `local.properties` protects the repository, but keys compiled into an APK can be extracted. A backend proxy service would keep the key secret, but introduces server costs and setup.*
- **Correction Made in v1.1:** 
  - Every reference to API key security, APK extraction risks, and the Backend Proxy Gateway in Diagrams 01, 08, and the Addendum has been updated to cite **OI-33**.
  - Diagrams 02 and 09 now correctly cite **OI-25** for `BeforeAfterView.setImages()` parameter types.

### 3.2 Issue 2: Storage Decision Status (Option A Baseline vs. Option B Proposed)
- **Original Discrepancy:** Version 1.0 labeled Option A as "Confirmed Baseline" and did not sufficiently emphasize that local filesystem paths stored in Cloud Firestore cannot retrieve image files from another physical device.
- **Root Cause Analysis:** `SRS.md` Constraint **CON-11** states that image storage architecture shall be Option A or Option B, and Section 12 (**OI-03**) leaves this decision open pending team and instructor agreement. Furthermore, `SRS.md` **A-07** and **OI-26** mandate clear disclosure that local storage does not support cross-device synchronization.
- **Correction Made in v1.1:**
  - Diagrams 01, 02, 03, 04, 07, 08, 11, and 12 now explicitly label Option A as:
    `PLANNED BASELINE — PENDING TEAM/INSTRUCTOR APPROVAL (OI-03)`.
  - Option B is explicitly labeled as: `PROPOSED ALTERNATIVE (OI-03)`.
  - Added explicit notes to Diagrams 01, 07, and 08 stating:
    *“Local filesystem paths stored in Firestore CANNOT retrieve image files from another physical device. No cross-device synchronization under Option A.”*

### 3.3 Issue 3: Cloud Firestore Security Design Flaw in SDS §6.3
- **Original Discrepancy:** Diagram 07 and `SDS.md` §6.3 presented the following Firestore Security Rule:
  ```javascript
  match /users/{userId}/designs/{designId} {
    allow read, write: if request.auth != null && request.auth.uid == userId;
    allow create: if request.auth != null 
                  && request.auth.uid == userId 
                  && request.resource.data.userId == userId;
  }
  ```
- **Vulnerability Analysis:** In Cloud Firestore Security Rules, permissions are evaluated using **short-circuit OR logic**. If any rule matches and evaluates to `true`, access is granted. Because `write` encompasses `create`, `update`, and `delete`, the rule `allow read, write: if request.auth != null && request.auth.uid == userId` immediately grants creation rights without ever checking `request.resource.data.userId == userId`. A malicious user could create a document under their path where the internal `userId` payload field pointed to a victim.
- **Correction Made in v1.1 (Diagram 07 & Addendum):**
  Replaced the flawed rule with a granular, defense-in-depth policy decomposition:
  ```javascript
  rules_version = '2';
  service cloud.firestore {
    match /databases/{database}/documents {
      match /users/{userId}/designs/{designId} {
        // 1. Separate read access restricted to authenticated document owner
        allow read: if request.auth != null && request.auth.uid == userId;

        // 2. Separate create access enforcing internal userId payload matches path userId
        allow create: if request.auth != null 
                      && request.auth.uid == userId 
                      && request.resource.data.userId == userId;

        // 3. Separate update access preventing ownership reassignment
        allow update: if request.auth != null 
                      && request.auth.uid == userId 
                      && request.resource.data.userId == resource.data.userId;

        // 4. Separate delete access restricted to document owner
        allow delete: if request.auth != null && request.auth.uid == userId;
      }
    }
  }
  ```

### 3.4 Issue 4: Firestore ERD Terminology & Schema Rigor
- **Original Discrepancy:** Diagram 07 described `userId` as a relational "Foreign Key" and used SQL entity-relationship terminology for a NoSQL document database.
- **Root Cause Analysis:** Cloud Firestore is a document-oriented NoSQL database. Documents in subcollections are associated hierarchically via path traversal (`users/{uid}/designs/{designId}`) rather than relational foreign key constraints.
- **Correction Made in v1.1:**
  - Removed all "foreign key" phrasing. Relabeled `userId` as:
    `userId : String [Document Owner UID, matches parent users/{uid} path]`.
  - Re-verified `createdAt` type against `SDS.md` §6.2 as `Long` (Unix timestamp in milliseconds).
  - Explicitly limited composite index documentation to the two queries actually implemented in `DesignRepository`:
    1. `userId ASC, createdAt DESC` (for `getDesigns()`)
    2. `userId ASC, isFavorite ASC, createdAt DESC` (for `getFavorites()`)

### 3.5 Issue 5: Customization Invariants and Method Signatures
- **Original Discrepancy:** Diagram 05 cited **FR-CUS-005** as the basis for sending the original room photo to AI, and used a non-existent method `PromptBuilder.buildCustomPrompt()`.
- **Root Cause Analysis:** In `SRS.md`, **FR-CUS-005** specifies calling `PromptBuilder.build(...)` to obtain the new prompt. The original photo input requirements are actually governed by:
  - **FR-CUS-006:** *“The application shall then call `AiClient.generate` with the path of the original image (`EXTRA_ORIGINAL_PATH`) and the new prompt.”*
  - **FR-CUS-007:** *“The application shall never use a previously generated image as the input image of a customization request.”*
- **Correction Made in v1.1:**
  - Diagrams 01, 03, 05, 06, and 11 now explicitly cite **FR-CUS-006** and **FR-CUS-007** for the original room photo invariant.
  - Step 9 in Diagram 05 and the class definitions in Diagram 09 now call `PromptBuilder.build(roomType, style, colors, customOptions)` per **FR-CUS-005**.
  - All AI REST endpoints are explicitly tagged as `[Illustrative / TBD Endpoint - OI-01, OI-05]`.

### 3.6 Issue 6: Version Management & Session Scope Boundary
- **Original Discrepancy:** Version 1.0 diagrams did not sufficiently clarify that `DesignVersionManager` is an ephemeral in-memory structure, nor did they reference the redo branch eviction policy.
- **Root Cause Analysis:** Proposal commitments mention reopening customized designs later, but the Work Division `Design` entity contains only one `generatedImagePath`. `SRS.md` **A-05**, **A-06**, **OI-10**, and **OI-32** formally isolate this distinction.
- **Correction Made in v1.1:**
  - Diagrams 01, 02, 05, 07, 09, and 12 prominently document that `DesignVersionManager` is an in-memory session stack active only during `ResultActivity`.
  - Step 19 in Diagram 05 explicitly models clearing the forward redo branch upon generating a new version after Undo, citing **OI-10**.
  - Reopening customized versions after app restarts is explicitly documented as an unresolved decision under **OI-32**.

### 3.7 Issue 7: Draw.io XML Entity Double-Escaping
- **Original Discrepancy:** In Version 1.0, the Python generation script escaped pre-formatted HTML tags, resulting in XML attributes containing `&amp;lt;b&amp;gt;Title&amp;lt;/b&amp;gt;`. When opened in diagrams.net, literal HTML tags (`<b>`, `</b>`, `<br>`) were displayed as plain text instead of rendering styled typography.
- **Root Cause Analysis:** `DrawIOBuilder` applied `saxutils.escape()` to strings that already contained escaped entities (`&lt;` and `&gt;`).
- **Correction Made in v1.1:**
  - Re-engineered `clean_html_value()` in `DrawIOBuilder` to normalize and unescape pre-existing entities before performing clean, single-pass XML attribute escaping.
  - An automated regex audit confirms **exactly 0 double-escaped entities** across all twelve `.drawio` files in Version 1.1.

---

# 4. Proposed Modifications to Source Documents

Per Section 7 of the user instructions (*"Do not modify SRS, SDS or PRD silently. If their own content must change, list the exact proposed changes separately for approval"*), the following formal modification is submitted for team and instructor review:

### Proposed Correction to `SDS.md` §6.3 (Firestore Security Rules)
- **Document:** `SDS.md` Version 1.0
- **Location:** Section 6.3 (*Cloud Firestore Security Rules*), lines 1502–1530
- **Identified Flaw:** Inclusion of `allow read, write: if request.auth != null && request.auth.uid == userId;` immediately prior to `allow create: if ... && request.resource.data.userId == userId;` renders the narrower creation rule completely ineffective due to OR evaluation.
- **Exact Proposed Replacement:**
```diff
--- SDS.md (v1.0 Baseline)
+++ SDS.md (Proposed v1.1 Revision)
@@ -1510,7 +1510,12 @@
     // Match any document within a user's personal designs sub-collection
     match /users/{userId}/designs/{designId} {
       
-      allow read, write: if request.auth != null && request.auth.uid == userId;
+      // Granular authorization policies enforcing strict document ownership:
+      allow read: if request.auth != null && request.auth.uid == userId;
+      allow create: if request.auth != null 
+                    && request.auth.uid == userId 
+                    && request.resource.data.userId == userId;
+      allow update: if request.auth != null 
+                    && request.auth.uid == userId 
+                    && request.resource.data.userId == resource.data.userId;
+      allow delete: if request.auth != null && request.auth.uid == userId;
```
*Status: Submitted for formal approval by Sir Shaban and the project team.*

---

# 5. Quality Assurance and Validation Audit Results

Every deliverable in `05_System_Design_Diagrams/` was subjected to rigorous automated verification:

| Diagram # | Base Filename | Draw.io XML Size | XML DOM Parse Status | Double-Escaped HTML Count | SVG Vector Size | PNG Raster Size | Headless Chrome Status |
|:---:|---|:---:|:---:|:---:|:---:|:---:|:---:|
| **01** | `01_system_architecture` | 30,008 B | **VALID XML** | **0 (Clean)** | 29,136 B | 290,192 B | **RENDERED OK** |
| **02** | `02_component_diagram` | 28,006 B | **VALID XML** | **0 (Clean)** | 26,340 B | 246,955 B | **RENDERED OK** |
| **03** | `03_use_case_diagram` | 23,069 B | **VALID XML** | **0 (Clean)** | 14,685 B | 215,319 B | **RENDERED OK** |
| **04** | `04_ai_generation_sequence_diagram` | 18,454 B | **VALID XML** | **0 (Clean)** | 21,990 B | 150,497 B | **RENDERED OK** |
| **05** | `05_customization_sequence_diagram` | 17,576 B | **VALID XML** | **0 (Clean)** | 20,024 B | 154,864 B | **RENDERED OK** |
| **06** | `06_activity_workflow_diagram` | 23,653 B | **VALID XML** | **0 (Clean)** | 14,147 B | 137,985 B | **RENDERED OK** |
| **07** | `07_database_erd` | 17,289 B | **VALID XML** | **0 (Clean)** | 17,153 B | 185,906 B | **RENDERED OK** |
| **08** | `08_deployment_diagram` | 17,638 B | **VALID XML** | **0 (Clean)** | 17,953 B | 227,584 B | **RENDERED OK** |
| **09** | `09_class_diagram` | 28,580 B | **VALID XML** | **0 (Clean)** | 26,564 B | 219,082 B | **RENDERED OK** |
| **10** | `10_navigation_flow_diagram` | 21,304 B | **VALID XML** | **0 (Clean)** | 20,801 B | 177,130 B | **RENDERED OK** |
| **11** | `11_data_flow_diagram` | 18,977 B | **VALID XML** | **0 (Clean)** | 19,997 B | 210,145 B | **RENDERED OK** |
| **12** | `12_saving_and_history_workflow` | 19,515 B | **VALID XML** | **0 (Clean)** | 21,816 B | 143,339 B | **RENDERED OK** |

---

# 6. Conclusion and Formal Sign-Off

The **System Design Diagrams Package (Version 1.1)** is now fully reconciled with the approved requirements, architectural constraints, and open issue boundaries of `SRS.md` (v1.2), `SDS.md` (v1.0), and `PRD.md` (v1.0).

All 36 diagram files (`.drawio`, `.svg`, and `.png`) along with `System_Design_Diagrams_Addendum.md` (v1.1) and this `System_Design_Diagrams_Revision_Report.md` are finalized and ready for submission to **Sir Shaban**.

| Role | Name | Registration # / Title | Signature | Date |
|---|---|---|:---:|:---:|
| **Part 1 Lead** | Laraib Safdar | BSCS-24F-0193 | ____________________ | 27 Nov 2026 |
| **Part 2 Lead** | Muhammad Usman Siddique | BSCS-24F-0204 | ____________________ | 27 Nov 2026 |
| **Part 3 Lead** | Haris Faisal | BSCS-24F-0190 | ____________________ | 27 Nov 2026 |
| **Part 4 Lead** | Dildar Ali | BSCS-24F-0213 | ____________________ | 27 Nov 2026 |
| **Instructor** | Sir Shaban | Department of Computing | ____________________ | 27 Nov 2026 |

---
**End of Technical Audit and Revision Report**
