// ดูโจทย์ วิธีทำใน README.md
// หน้าที่ของคุณ: ออกแบบ test เอง แล้วเติม check(...) ให้ครบทุก branch
public class TestRunner {

    static int pass = 0, fail = 0;

    static void check(String name, boolean ok) {
        if (ok) { pass++; System.out.println("  [PASS] " + name); }
        else    { fail++; System.out.println("  [FAIL] " + name); }
    }

    public static void main(String[] a) {
        boolean ea = false;
        assert ea = true;
        if (!ea) System.out.println("** คำเตือน: assertion ปิดอยู่ รันด้วย  java -ea TestRunner **");

        System.out.println("== Password Validation ==");

        // ตัวอย่าง assertion ปกติ (ตัวแทนกลุ่ม valid)
        check("'Abcdef12' valid", PasswordValidator.validate("Abcdef12") == true);

        // ตัวอย่างแพตเทิร์นทดสอบ "ต้อง throw" ด้วย try/catch
        boolean threw = false;
        try { PasswordValidator.validate(null); }
        catch (IllegalArgumentException e) { threw = true; }
        check("throws IllegalArgumentException", threw);

        // TODO: R2 - boundary ความยาว (เช่น 7, 8, 20, 21)
        check("length = <8", PasswordValidator.validate("Abc1234") == false);
        check("length = =8", PasswordValidator.validate("Abcdef12") == true);
        check("length = 20", PasswordValidator.validate("Abcdefghijklmnop12A") == true);
        check("length = >20", PasswordValidator.validate("Abcdefghijklmnopqa12A") == false);

        // TODO: R3 - ไม่มีตัวพิมพ์ใหญ่ -> false
        check("password no upper", PasswordValidator.validate("abcdef12") == false);

        // TODO: R4 - ไม่มีตัวพิมพ์เล็ก -> false
        check("password no lower", PasswordValidator.validate("ABCDEFG1") == false);

        // TODO: R5 - ไม่มีตัวเลข -> false
        check("password no digit", PasswordValidator.validate("Abcdefgh") == false);

        // TODO: R6 - มีช่องว่าง -> false
        check("Space", PasswordValidator.validate("Abcd 123") == false);

        // TODO: boundary อื่นๆ ที่คุณคิดว่าจำเป็น
        check("special characters allowed", PasswordValidator.validate("Abcd!123") == true);
        check("password only digit", PasswordValidator.validate("12345678") == false);

        System.out.println("==================================");
        System.out.printf("PASS %d / FAIL %d%n", pass, fail);
        System.out.println("==================================");
        System.exit(fail == 0 ? 0 : 1);
    }
}