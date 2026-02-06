package com.inmobi.media;

import android.util.Log;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class I6 {
    public static byte a;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f4364b;

    public static final void a(byte b2, @NotNull String str, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, "tag");
        if (f4364b) {
            System.out.println(str2);
        }
        if (b2 == 1) {
            byte b3 = a;
            if (2 == b3 || 1 == b3 || 3 == b3) {
                C8255OooO0o0.OooOO0(str2);
                Log.e("[InMobi]", str2);
            }
        } else if (b2 == 2) {
            byte b4 = a;
            if (2 == b4 || 3 == b4) {
                C8255OooO0o0.OooOO0(str2);
                Log.d("[InMobi]", str2);
            }
        } else if (b2 == 3) {
            C8255OooO0o0.OooOO0(str2);
            if (str2.length() > 4000) {
                b(str, str2);
            } else {
                Log.d(str, str2);
            }
        }
    }

    public static void b(String str, String str2) {
        if (str2.length() > 4000) {
            String substring = str2.substring(0, 4000);
            C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            Log.d(str, substring);
            String substring2 = str2.substring(4000);
            C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String).substring(startIndex)");
            b(str, substring2);
            return;
        }
        Log.d(str, str2);
    }

    public static final void a(@NotNull String str, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, "tag");
        a((byte) 3, str, str2);
    }

    public static final void a(@Nullable String str, @Nullable String str2, @Nullable Throwable th) {
        a((byte) 3, str, str2, th);
    }

    public static final void a(byte b2, @Nullable String str, @Nullable String str2, @Nullable Throwable th) {
        if (f4364b) {
            System.out.println(str2);
        }
        if (b2 == 1) {
            byte b3 = a;
            if (2 == b3 || 1 == b3 || 3 == b3) {
                Log.e("[InMobi]", str2, th);
            }
        } else if (b2 == 2) {
            byte b4 = a;
            if (2 == b4 || 3 == b4) {
                Log.d("[InMobi]", str2, th);
            }
        } else if (b2 == 3) {
            Log.d(str, str2, th);
        }
    }

    public static final void a(byte b2) {
        a = b2;
    }

    public static final void a(boolean z) {
        f4364b = z;
    }
}
