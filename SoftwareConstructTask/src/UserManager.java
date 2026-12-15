import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {

    // المشكلة: الـ ID كان وهمي، حطيت الـ ID بتاعي
    private static final String STUDENT_ID = "811932983";

    // المشكلة: اسم الثابت كان small letters، الثوابت لازم تتكتب كلها كابيتال
    private static final int MAX_LOGIN_ATTEMPTS = 3;

    // المشكلة: كان فيه أرقام مكتوبة في نص الكود (magic numbers)
    // خليتها ثوابت عشان الكود يبقى مفهوم
    private static final double GOLD_LIMIT = 5000.0;
    private static final double SILVER_LIMIT = 1000.0;
    private static final int HIGH_ACCESS = 500;
    private static final String ADMIN_ROLE = "ADMIN";

    // المشكلة: الاسم كان User_List ومخالف لـ camelCase
    private final List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }

    // المشكلة: اسم الدالة والباراميتر كانوا فيهم underscore ومخالفين لـ camelCase
    public void processUserData(UserAccount account, String configPath) {

        // المشكلة: كان فيه متغير Temp_Var مش مستخدم، مسحته

        // المشكلة: لو الأكونت null البرنامج كان هيضرب NullPointerException
        if (account == null) {
            System.out.println("Account is null.");
            return;
        }

        // المشكلة: الـ if كان من غير أقواس، وده بيعمل مشاكل لو زودنا سطر
        // وكمان لو الرصيد قليل الـ tier كان بيفضل null فحطيت له BASIC
        if (account.getBalance() > GOLD_LIMIT) {
            account.setTier("GOLD");
        } else if (account.getBalance() > SILVER_LIMIT) {
            account.setTier("SILVER");
        } else {
            account.setTier("BASIC");
        }

        // المشكلة: كان بيقارن الـ String بـ == وده بيقارن الـ reference مش القيمة
        // استخدمت equals
        if (ADMIN_ROLE.equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }

        // المشكلة: accessLevel كان Integer وبيتقارن بـ == وده ممكن يعمل مشاكل
        // غيرته لـ int عادي
        if (account.getAccessLevel() == HIGH_ACCESS) {
            System.out.println("High level access granted.");
        }

        // المشكلة: الإيميل ممكن يبقى null وساعتها contains هتضرب
        if (account.getEmail() != null && account.getEmail().contains("@")) {
            System.out.println("Valid email format.");
        }

        readLogCount(configPath);

        userList.add(account);
    }

    private void readLogCount(String configPath) {
        // المشكلة: الـ BufferedReader عمره ما كان بيتقفل (resource leak)
        // استخدمت try-with-resources عشان يتقفل لوحده
        try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
            String line = br.readLine();

            // المشكلة: لو الملف فاضي readLine بترجع null و parseInt كانت هتضرب
            if (line == null) {
                System.out.println("File is empty.");
                return;
            }

            int count = Integer.parseInt(line.trim());
            System.out.println("Log count: " + count);

            // المشكلة: كان catch (Exception) وده عام أوي ومش بيوضح الغلط فين
            // خليتهم اتنين محددين وبطبع رسالة الغلط
        } catch (IOException e) {
            System.out.println("Error reading log file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Invalid number in file: " + e.getMessage());
        }
    }

    public List<UserAccount> getUsers() {
        // المشكلة: كان بيرجع الليست نفسها فأي حد برة الكلاس يقدر يعدل فيها
        // رجعتها unmodifiable
        return Collections.unmodifiableList(userList);
    }

    // المشكلة: كان بيرجع null لو اليوزر مش موجود وده خطر
    // خليته يرجع Optional
    public Optional<UserAccount> findUser(String username) {
        for (UserAccount u : userList) {
            if (u.getUsername().equals(username)) {
                return Optional.of(u);
            }
        }
        return Optional.empty();
    }

    public String getStudentId() {
        return STUDENT_ID;
    }

    public static class UserAccount {
        // المشكلة: الحقول دي مبتتغيرش بعد ما الأوبجكت يتعمل فخليتها final
        private final String username;
        private final String role;
        private final String userID;
        private final double balance;
        private String tier;
        // المشكلة: Integer اتغير لـ int (اتشرح فوق)
        private final int accessLevel;
        private final String email;

        public UserAccount(String username, String role, String userID,
                           double balance, int accessLevel, String email) {
            this.username = username;
            this.role = role;
            this.userID = userID;
            this.balance = balance;
            this.accessLevel = accessLevel;
            this.email = email;
        }

        public String getUsername() {
            return username;
        }

        public String getRole() {
            return role;
        }

        public String getUserID() {
            return userID;
        }

        public double getBalance() {
            return balance;
        }

        public String getTier() {
            return tier;
        }

        public void setTier(String tier) {
            this.tier = tier;
        }

        public int getAccessLevel() {
            return accessLevel;
        }

        public String getEmail() {
            return email;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof UserAccount)) {
                return false;
            }
            UserAccount that = (UserAccount) o;
            // المشكلة: لو userID كان null كانت هتضرب، Objects.equals بتتعامل مع null
            return Objects.equals(userID, that.userID);
        }

        // المشكلة: كنت عامل equals من غير hashCode وده بيكسر قاعدة جافا
        // ومش هيشتغل صح مع HashMap و HashSet
        @Override
        public int hashCode() {
            return Objects.hash(userID);
        }
    }
}