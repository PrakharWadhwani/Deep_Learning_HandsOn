# Agile Methodology & User Stories

## Epic: Student Course Portal

### User Story 1: Course Browsing & Enrollment
- **As a** Student
- **I want to** browse available courses and toggle my enrollment status
- **So that** I can manage my learning plan efficiently.
- **INVEST Evaluation:**
  - **I**ndependent: Can be developed separately from student profile settings.
  - **N**egotiable: Card UI layout and filter mechanisms can be refined.
  - **V**aluable: Directly enables primary user goal of enrolling in courses.
  - **E**stimable: Estimated at 5 Story Points.
  - **S**mall: Fits comfortably within a 2-week sprint.
  - **T**estable: Acceptance criteria verified via automated unit/UI tests.
- **Acceptance Criteria (Given-When-Then):**
  - **Given** I am on the Student Course Portal home page,
  - **When** I view the course catalog,
  - **Then** I should see course cards displaying title, instructor, rating, and duration formatted in hours.
  - **When** I click the "Enroll Now" button on an unenrolled course,
  - **Then** the button text changes to "Unenroll", the card border turns green, and the header enrolled count increments by 1.

---

### User Story 2: Reactive Student Registration
- **As a** Prospect Student
- **I want to** submit a registration form with instant validation
- **So that** I am immediately informed of missing required fields before submission.
- **Acceptance Criteria (Given-When-Then):**
  - **Given** I am on the Registration page,
  - **When** I leave the Full Name field empty and focus away,
  - **Then** an error message "Name is required (min 3 characters)" is displayed in red below the input.
  - **When** all fields (Name, Email, Course) are validly populated,
  - **Then** the "Register" button becomes enabled.
