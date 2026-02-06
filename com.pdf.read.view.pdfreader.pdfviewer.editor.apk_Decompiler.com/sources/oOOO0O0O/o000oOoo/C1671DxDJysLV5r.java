package oOOO0O0O.o000oOoo;

/* renamed from: oOOO0O0O.o000oOoo.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C1671DxDJysLV5r {
    private static boolean ASSUME_ANDROID;
    private static final boolean IS_ROBOLECTRIC;
    private static final Class<?> MEMORY_CLASS;

    static {
        Class<?> cls;
        boolean z;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        MEMORY_CLASS = cls;
        if (!ASSUME_ANDROID) {
            try {
                cls2 = Class.forName("org.robolectric.Robolectric");
            } catch (Throwable unused2) {
            }
            if (cls2 != null) {
                z = true;
                IS_ROBOLECTRIC = z;
            }
        }
        z = false;
        IS_ROBOLECTRIC = z;
    }

    public static Class HISPj7KHQ7() {
        return MEMORY_CLASS;
    }

    public static boolean Wja3o2vx62() {
        return ASSUME_ANDROID || (MEMORY_CLASS != null && !IS_ROBOLECTRIC);
    }
}
