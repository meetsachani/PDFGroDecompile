package oOOO0O0O.o0o0OOoo;

import android.content.Context;
import android.content.SharedPreferences;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0o0OOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6295HISPj7KHQ7 {
    @NotNull
    private static final String PREFS_NAME = "AppRedirectorPrefs";

    public static int HISPj7KHQ7(Context context, String str) {
        C8255OooO0o0.OooOO0(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_NAME, 0);
        C8255OooO0o0.OooOO0(sharedPreferences);
        return sharedPreferences.getInt(str, 0);
    }
}
