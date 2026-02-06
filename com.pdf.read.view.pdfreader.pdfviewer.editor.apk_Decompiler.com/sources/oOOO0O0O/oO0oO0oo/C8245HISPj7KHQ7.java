package oOOO0O0O.oO0oO0oo;

/* renamed from: oOOO0O0O.oO0oO0oo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8245HISPj7KHQ7 {
    public static final Integer HISPj7KHQ7;

    static {
        Integer num;
        Integer num2 = null;
        try {
            Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get((Object) null);
            if (obj instanceof Integer) {
                num = (Integer) obj;
                if (num != null && num.intValue() > 0) {
                    num2 = num;
                }
                HISPj7KHQ7 = num2;
            }
        } catch (Throwable unused) {
        }
        num = null;
        num2 = num;
        HISPj7KHQ7 = num2;
    }
}
