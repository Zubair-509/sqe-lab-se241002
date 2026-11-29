# Test Plan: University Student Portal - Course Registration Module

## 1. Introduction
This test plan describes how the Course Registration module of the University Student Portal will be tested.

## 2. Objectives
- Check that students can register for open courses with available seats.
- Check that students cannot register for full courses.
- Check that students cannot register for more than 6 courses in a semester.
- Check that students cannot register for the same course twice.
- Check that students can drop registered courses before the drop deadline.

## 3. Scope
**In scope:** Course registration, seat availability, course registration limit, duplicate course registration and course dropping.

**Out of scope:** Student login testing, fee payment, examination results, attendance and performance testing.

## 4. Requirements to be Tested

| ID | Requirement |
|----|-------------|
| REQ-01 | A logged-in student can add a course that is open and has seats available. |
| REQ-02 | The system shall not allow adding a course that is full. |
| REQ-03 | The system shall not allow a student to register for more than 6 courses in a semester. |
| REQ-04 | The system shall not allow adding the same course twice. |
| REQ-05 | A student can drop a registered course before the drop deadline. |

## 5. Test Approach
- Manual testing using test cases written in Microsoft Excel.
- Both positive and negative test cases will be written.
- Boundary testing will be used to check the registration of the 6th and 7th courses.
- Defects will be recorded in GitHub Issues.

## 6. Test Environment
- Windows 11 laptop.
- Google Chrome browser.
- Test site of the University Student Portal.
- Microsoft Excel for test cases and RTM.
- Test student account: S1001.
- Open courses with available seats.
- Courses with no available seats.
- Student accounts with 5 and 6 registered courses.
- Test dates before and after the course drop deadline.

## 7. Roles

| Role | Name | Responsibility |
|------|------|----------------|
| Test Lead | Muhammad Zubair | Prepares the test plan and reviews the results. |
| Tester | Muhammad Zubair | Writes and runs the test cases. |

## 8. Schedule

| Activity | Day |
|----------|-----|
| Prepare the test plan | Day 1 |
| Write test cases and RTM | Day 2 |
| Run the test cases | Day 3 to 4 |
| Report defects and test results | Day 5 |

## 9. Entry and Exit Criteria

**Entry:**
- Requirements are approved.
- Test site is available.
- Test student accounts are created.
- Course data and drop deadlines are available.

**Exit:**
- All test cases have been run.
- No open High priority defects remain.
- Every requirement has at least one test case.
- Requirement coverage is 100%.

## 10. Risks

| Risk | What we will do |
|------|-----------------|
| Test site is not available | Ask the developers for a backup test server. |
| Course registration requirements change | Update the test plan, test cases and RTM. |
| Incorrect course or student data | Check and prepare the test data before testing. |
| Course drop deadline changes | Update the test data and test cases. |

## 11. Deliverables
- Test plan (test-plan.md).
- Test cases.
- Requirements Traceability Matrix (RTM).
- Defect list after test execution.