package oOOO0O0O.oOOO0OOO;

import java.lang.reflect.InvocationTargetException;

public abstract class Wja3o2vx62 {
    private static final String ANDROID_COMPONENTS_IMPLEMENTATION_CLASS_NAME = "org.greenrobot.eventbus.android.AndroidComponentsImpl";

    public static boolean HISPj7KHQ7() {
        try {
            return Class.forName("android.os.Looper").getDeclaredMethod("getMainLooper", (Class[]) null).invoke((Object) null, (Object[]) null) != null;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }
}
