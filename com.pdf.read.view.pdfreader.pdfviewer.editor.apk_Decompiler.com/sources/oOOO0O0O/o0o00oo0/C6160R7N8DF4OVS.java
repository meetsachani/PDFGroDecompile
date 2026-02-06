package oOOO0O0O.o0o00oo0;

/* renamed from: oOOO0O0O.o0o00oo0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C6160R7N8DF4OVS {
    private static boolean ASSUME_ANDROID;
    private static final boolean IS_ROBOLECTRIC = false;
    private static final Class<?> MEMORY_CLASS = getClassForName("libcore.io.Memory");

    private C6160R7N8DF4OVS() {
    }

    private static <T> Class<T> getClassForName(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Class<?> getMemoryClass() {
        return MEMORY_CLASS;
    }

    public static boolean isOnAndroidDevice() {
        return true;
    }
}
