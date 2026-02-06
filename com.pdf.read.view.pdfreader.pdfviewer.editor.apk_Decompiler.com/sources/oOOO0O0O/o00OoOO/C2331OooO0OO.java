package oOOO0O0O.o00OOoo;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: oOOO0O0O.o00OOoo.OooO0OO  reason: case insensitive filesystem */
public abstract class C2331OooO0OO {
    private static final int STORAGE_DEFAULT = 0;
    private static final int STORAGE_DEVICE_PROTECTED = 1;

    public static SharedPreferences HISPj7KHQ7(Context context) {
        return context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
    }
}
