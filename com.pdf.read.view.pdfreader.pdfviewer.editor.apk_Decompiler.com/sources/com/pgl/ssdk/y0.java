package com.pgl.ssdk;

public class y0 {
    public static String a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", new Class[]{String.class}).invoke((Object) null, new Object[]{str});
        } catch (Throwable unused) {
            return null;
        }
    }
}
