# Software_Construction_Task

"UserManager.java" code is faulty (contains some java pitfalls that we discussed previously and smelly code)

## What you need to do

1. change STUDENT_ID to your actual id !! (important)
2. take and include a screenshot of Checkstyle scan on code and fix the name style warnings it gives
3. fix all problems in code and include a comment telling what the problem was

## Steps to Submit

1. Fork this repository to your own GitHub account.
2. Clone your fork to your computer.
3. Create a new branch: fix/your name !! (important)
4. Fix the code
5. Commit and push your changes
6. Open a Pull Request (PR) against the original repository.

---

## Submission Details

- **Student Name:** Ahmed Ayman Muhammad Muhammad
- **Student ID:** `811959590`
- **Branch:** `fix/ahmed-ayman-muhammad-muhammad`
- **Environment & Tools:** OpenJDK `17.0.21.1`, Checkstyle `10.21.4` (`sun_checks.xml`), Antigravity / VS Code (with `.idea` Checkstyle & PMD configuration)

## Summary of Fixes & Best Practices Applied

1. **Architecture & Clean Code:**
   - Extracted `UserAccount` out of `UserManager` into its own top-level `final` class ([UserAccount.java](SoftwareConstructTask/src/UserAccount.java)).
   - Marked `UserManager` `final` ([UserManager.java](SoftwareConstructTask/src/UserManager.java)) and decomposed `processUserData` into focused single-responsibility helpers (`assignTier`, `logAccountStatus`, `readLogCount`).
   - Added [package-info.java](SoftwareConstructTask/src/package-info.java) to satisfy `JavadocPackage`.
   - Removed unused dead code (`max_login_attempts` and `Temp_Var`) with explanatory comments.
2. **Checkstyle (`sun_checks.xml` — 74 errors → 0 errors):**
   - Fixed all naming violations (`User_List` → `userList`, `process_UserData` → `processUserData`, `config_Path` → `configPath`, plus removal of badly named dead variables `max_login_attempts` and `Temp_Var`).
   - Added missing Javadocs, `{}` braces (`NeedBraces`), multi-line `{` formatting (`LeftCurly`), `<= 80` char line wrapping (`LineLength`), `final` parameters (`FinalParameters`), non-shadowing constructor/setter parameter names (`HiddenField`), and named constants replacing magic numbers (`MagicNumber`).
3. **Java Pitfalls & Defensive Fixes:**
   - Replaced `==` string reference check with null-safe `ADMIN_ROLE.equals(account.getRole())`.
   - Replaced `Integer == 500` with `Integer.valueOf(HIGH_ACCESS_LEVEL).equals(account.getAccessLevel())` to prevent `NullPointerException` on unboxing and avoid the `Integer` cache trap outside `[-128, 127]`.
   - Added `hashCode()` alongside `equals()` using `Objects.equals` / `Objects.hash` (`EqualsHashCode` contract).
   - Used `try-with-resources` for `BufferedReader`, guarded `readLine() != null`, and caught specific `IOException | NumberFormatException`.
   - Protected `userList` from external mutation via `Collections.unmodifiableList(userList)` and prevented duplicate/null entries.

## Checkstyle Scan Screenshots (`sun_checks.xml`)

### Before (74 errors)
![Checkstyle Scan Before Fix](screenshots/checkstyle_before.png)

### After (0 errors)
![Checkstyle Scan After Fix](screenshots/checkstyle_after.png)
