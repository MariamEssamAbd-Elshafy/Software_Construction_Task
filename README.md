# Software Construction Task

- **Student Name:** Menna Elsayed Mohamed Mohamed
- **Student ID:** `812140929`
- **Branch:** `fix/Menna-Elsayed-Mohamed-Mohamed`

---

## Task Overview

Refactor and fix `SoftwareConstructTask/src/UserManager.java` by:
1. Updating `STUDENT_ID` to the student's actual ID.
2. Scanning the code with Checkstyle (**Sun Checks**) and resolving all style and naming warnings with before/after screenshots.
3. Fixing all bugs, Java pitfalls, and code smells while documenting each fix with explanatory comments in the code.

---

## Summary of Fixes

### 1. Checkstyle & Naming Fixes (`Sun Checks`: 83 items → 0 problems)
- **Package Javadoc (`JavadocPackage`):** Added `SoftwareConstructTask/src/package-info.java` to document the default package.
- **Naming Conventions (`ConstantName`, `MemberName`, `MethodName`, `ParameterName`, `LocalVariableName`):**
  - Renamed `User_List` → `userList`
  - Renamed `process_UserData` → `processUserData`
  - Renamed `config_Path` → `configPath`
- **Magic Numbers (`MagicNumber`):** Extracted named constants `GOLD_BALANCE_THRESHOLD` (`5000.0`), `SILVER_BALANCE_THRESHOLD` (`1000.0`), `HIGH_ACCESS_LEVEL` (`500`), and `SAMPLE_BALANCE` (`6000.0`).
- **Final Parameters & Hidden Fields (`FinalParameters`, `HiddenField`):**
  - Marked all method and constructor parameters `final`.
  - Renamed `UserAccount` constructor parameters (`initialUsername`, `initialRole`, `initialUserID`, `initialBalance`, `initialAccessLevel`, `initialEmail`) and `setTier` parameter (`newTier`) to avoid hiding class fields.
- **Formatting & Documentation (`JavadocVariable`, `MissingJavadocMethod`, `NeedBraces`, `LeftCurly`, `LineLength`, `NewlineAtEndOfFile`, `DesignForExtension`):**
  - Added Javadoc comments for `STUDENT_ID`, all constants, fields, constructors, and methods.
  - Added `{}` braces to all `if` / `else` statements, moved single-line getter/setter braces to separate lines, wrapped lines within 80 characters, and ensured trailing newlines.

### 2. Bug Fixes, Java Pitfalls & Code Quality
- **Student ID:** Updated `STUDENT_ID` from `"123245657"` to `"812140929"`.
- **Dead Code Removal:** Removed unused constant `max_login_attempts` and unused local variable `Temp_Var`, with explanatory comments noting what was removed.
- **NullPointerException Guards:**
  - Added null checks for `account`, `account.getEmail()`, `configPath`, `line`, and `username` (in `findUser`).
  - Used `Objects.equals` in `findUser` and `UserAccount.equals`.
- **String & `Integer` Comparisons:**
  - Replaced `"=="` on `String` (`account.getRole() == "ADMIN"`) with `"ADMIN".equals(account.getRole())`.
  - Replaced `"=="` on boxed `Integer` (`account.getAccessLevel() == 500`) with `Integer.valueOf(HIGH_ACCESS_LEVEL).equals(account.getAccessLevel())` to avoid unboxing `NullPointerException` and integer caching pitfalls outside `[-128, 127]`.
- **Default Tier Handling:** Added an `else` branch setting the tier to `"STANDARD"` when balance is at or below `SILVER_BALANCE_THRESHOLD`.
- **Resource Leak & Exception Handling:**
  - Replaced the unclosed `BufferedReader` with a `try-with-resources` block.
  - Checked `line != null` and trimmed before `Integer.parseInt`.
  - Replaced broad `catch (Exception e)` with `catch (IOException | NumberFormatException e)` and logged the error via `System.err`.
- **Encapsulation & Immutability:**
  - Updated `getUsers()` to return `Collections.unmodifiableList(userList)` instead of exposing the mutable internal list.
  - Marked `userList` and immutable `UserAccount` fields (`username`, `role`, `userID`, `balance`, `accessLevel`, `email`) as `final`.
- **`equals` / `hashCode` Contract (`EqualsHashCode`):** Added `hashCode()` in `UserAccount` using `Objects.hash(userID)` to stay consistent with `equals()`.

---

## Checkstyle Scan Screenshots (`Sun Checks`)

### Before Fixes (83 items)

![Checkstyle Before - 1](screenshots/before/checkstyle-before-1.png)
![Checkstyle Before - 2](screenshots/before/checkstyle-before-2.png)
![Checkstyle Before - 3](screenshots/before/checkstyle-before-3.png)
![Checkstyle Before - 4](screenshots/before/checkstyle-before-4.png)

### After Fixes (0 problems)

![Checkstyle After - 0 Problems](screenshots/after/checkstyle-after.png)
