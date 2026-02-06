package oOOO0O0O.oO0OO00O;

import android.util.Log;
import java.util.regex.Pattern;
import kotlin.text.Regex;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OO00O.OooO0oo  reason: case insensitive filesystem */
public final class C7754OooO0oo {
    private C7754OooO0oo() {
    }

    public final int d(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "message");
        if (!OooO.enabled) {
            return -1;
        }
        return Log.d(str, eraseSensitiveData(str2));
    }

    public final int e(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "message");
        if (!OooO.enabled) {
            return -1;
        }
        return Log.e(str, eraseSensitiveData(str2));
    }

    public final void enable(boolean z) {
        OooO.enabled = z;
    }

    @NotNull
    public final String eraseSensitiveData(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        Pattern compile = Pattern.compile("[\\d]{1,3}\\.[\\d]{1,3}\\.[\\d]{1,3}\\.[\\d]{1,3}");
        C8255OooO0o0.OooOO0o(compile, "compile(\"[\\\\d]{1,3}\\\\.[\\…[\\\\d]{1,3}\\\\.[\\\\d]{1,3}\")");
        return new Regex(compile).replace((CharSequence) str, "xxx.xxx.xxx.xxx");
    }

    public final int i(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "message");
        if (!OooO.enabled) {
            return -1;
        }
        return Log.i(str, eraseSensitiveData(str2));
    }

    public final int w(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "message");
        if (!OooO.enabled) {
            return -1;
        }
        return Log.w(str, eraseSensitiveData(str2));
    }

    public /* synthetic */ C7754OooO0oo(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }

    public final int e(@NotNull String str, @NotNull String str2, @NotNull Throwable th) {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "message");
        C8255OooO0o0.OooOOO0(th, "throwable");
        if (!OooO.enabled) {
            return -1;
        }
        return Log.e(str, eraseSensitiveData(str2) + "; error: " + th.getLocalizedMessage());
    }

    public final int i(@NotNull String str, @NotNull String str2, @NotNull Throwable th) {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "message");
        C8255OooO0o0.OooOOO0(th, "throwable");
        if (!OooO.enabled) {
            return -1;
        }
        return Log.i(str, eraseSensitiveData(str2) + "; error: " + th.getLocalizedMessage());
    }

    public final int w(@NotNull String str, @NotNull String str2, @NotNull Throwable th) {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "message");
        C8255OooO0o0.OooOOO0(th, "throwable");
        if (!OooO.enabled) {
            return -1;
        }
        return Log.w(str, eraseSensitiveData(str2) + "; error: " + th.getLocalizedMessage());
    }
}
