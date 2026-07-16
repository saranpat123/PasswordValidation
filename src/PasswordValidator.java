// ดูโจทย์ spec และวิธีทำใน README.md
public class PasswordValidator {

    static final int MIN_LEN = 8;
    static final int MAX_LEN = 20;
// TODO: implement ตาม spec ใน README.md (R1-R6)
    static boolean validate(String pw) {

        if (pw == null) {
            throw new IllegalArgumentException();
        }

        if (pw.length() < 8 || pw.length() > 20)
            return false;

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpace = false;

        for (int i = 0; i < pw.length(); i++) {

            if (Character.isUpperCase(pw.charAt(i)))
                hasUpper = true;

            if (Character.isLowerCase(pw.charAt(i)))
                hasLower = true;

            if (Character.isDigit(pw.charAt(i)))
                hasDigit = true;

            if (pw.charAt(i) == ' ')
                hasSpace = true;
        }


        return hasLower && hasUpper && hasDigit && !hasSpace;
    }
}