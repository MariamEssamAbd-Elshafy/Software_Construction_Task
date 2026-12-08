import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Manages user accounts, access levels, and system logs.
 */
public class UserManager {


    private static final String STUDENT_ID = "812478749";

    // مستخدمتهوش
    //private static final int max_login_attempts = 3;
    private static final double GOLD_BALANCE = 5000;
    private static final double SILVER_BALANCE = 1000;
    private static final int HIGH_ACCESS_LEVEL = 500;

    private List<UserAccount> userList = new ArrayList<>();

    public static void main(String[] args) {
        UserManager manager = new UserManager();
        UserAccount user = new UserAccount("testUser", "ADMIN", "u1", 6000.0, 500, "test@test.com");

        System.out.println("Running code...");
        manager.processUserData(user, "config.txt");
        System.out.println("Code finished running.");
    }
    //(long method)
    // قسمته ل اجزاء اصغر علشان performance يبقا افضل (extract method)
    public void processUserData(UserAccount account, String configPath) {
        // مستخدمتهوش
        // int Temp_Var = 0;
        assignTier(account);
        checkAccount(account);
        readLogCount(configPath);
        userList.add(account);
    }
    //المشكله: الارقام هناا كانت مكتوبه جوه الكود و دا مش حاجه كويسه
    // الحل: استخدمت constants
    private void assignTier(UserAccount account) {
        if (account.getBalance() > GOLD_BALANCE) account.setTier("GOLD");
        else if (account.getBalance() > SILVER_BALANCE) account.setTier("SILVER");
    }

    private void checkAccount(UserAccount account) {
        // المشكلة: إننا بنقارن Text باستخدام == وده ممكن تطلع نتيجة غلط
        //الحل: ان انا استخدم equals علشان نقارن text و كمان علشان لو فى قيم null يقدر يتعامل معاه
        if ("ADMIN".equals(account.getRole())) {
            System.out.println("Admin logged in.");
        }
        // (integer cache)
        // المشكله: access level نوعهاا integer و هو مش بشتغل بشكل صح غير على range من -128 ل 127
        // و دا هسبب مشكله فى المقارنه لو الرقم زاد او قل عن كدا زى المثال بتاعنا
        // الحل: إنى استخدمت int العادى اللى  بيخزن القيمة مباشرة ومش محتاج مقارنة Objects
        if (account.getAccessLevel() == HIGH_ACCESS_LEVEL) {
            System.out.println("High level access granted.");
        }
        // المشكلة: إن @ لوحدهاا مش كفايه علشان اتحقق من شكل الإيميل وكمان ممكن يعمل NLE لو القيمة null
        // الحل: إنى صفت مجموعه حاجات تانيه للتحقق من شكل الإيميل وكمان ن اتأكد الأول إنه مش قيمه null
        if (account.getEmail() != null && account.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            System.out.println("Valid email format.");
        }
    }
    // (resource leak)
    // المشكلة: ان BufferedReader اتفتح و معدش اتقفل بعد ما خلصنا
    // الحل: استخدمت try-with-resources علشان الملف يتقفل تلقائي حتى لو حصل exception
    private void readLogCount(String configPath) {
        try (BufferedReader br = new BufferedReader(new FileReader(configPath))) {
            String line = br.readLine();
            // (Check for Null Before Calling Methods)
            // اتأكدت إن الملف مش فاضي قبل ما حول لرقم
            if (line != null) {
                int count = Integer.parseInt(line);
                System.out.println("Log count: " + count);
            } else {
                System.out.println("Log file is empty.");
            }
            // المشكلة: استخدم  catch (Exception e) لوحدها غلط لان انا مش بقدر احدد الغلط نوع اى بالظبط
            //الحل: قسمته ل مجموعه من exception من الاخص للاعم علشان اقدر احدد الغلط نوعه اى بالظبط
        } catch (FileNotFoundException e) {
            System.out.println("File doesn't exist");
        } catch (IOException e) {
            System.out.println("IO error occurred");
        } catch (NumberFormatException e) {
            System.out.println("Log file does not contain a valid number");
        }
    }




    //(Mutable Objects)
    // الليستة اللي كانت بترجع هي الليستة الداخلية نفسها فأي كود برا يقدر يعدل فيها فعلشلن كداا رجعت نسخة منها
    public List<UserAccount> getUsers() {
        return new ArrayList<>(userList);
    }

    // (Avoid Returning Null)
    // المشكلة: الدالة كانت بترجع null لو المستخدم مش موجود وده ممكن يعمل NPE.
    // الحل: خليتها ترجع Optional بدل null.
    public Optional<UserAccount> findUser(String username) {
        for (UserAccount u : userList) {
            if (u.getUsername() != null && u.getUsername().equals(username)) {
                return Optional.of(u);
            }
        }
        return Optional.empty();
    }

    public String getStudentId() {
        return STUDENT_ID;
    }

    public static class UserAccount {
        private String username;
        private String role;
        private String userId;
        private double balance;
        private String tier;
        private int accessLevel;
        private String email;

        public UserAccount(String username, String role, String userId,double balance, int accessLevel, String email) {
            this.username = username;
            this.role = role;
            this.userId = userId;
            this.balance = balance;
            this.accessLevel = accessLevel;
            this.email = email;
        }

        public String getUsername() { return username; }
        public String getRole() { return role; }
        public String getUserId() { return userId; }
        public double getBalance() { return balance; }
        public String getTier() { return tier; }
        public void setTier(String tier) { this.tier = tier; }
        public int getAccessLevel() { return accessLevel; }
        public String getEmail() { return email; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof UserAccount)) return false;
            UserAccount that = (UserAccount) o;
            return userId.equals(that.userId);
        }
        // if you override equal  ---> you must override hashcode
        // لو عملت override ل equals لازم تعمل override ل hashCode و هناالكود عمل equals بس علشان كدا ضفت hashCode
        @Override
        public int hashCode() {
            return Objects.hash(userId);
        }
    }
}
