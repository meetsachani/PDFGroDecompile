package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class p9 {
    @NotNull
    private final Throwable a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f5062b;
    private final boolean c;

    public p9(@NotNull Throwable th) {
        C8255OooO0o0.OooOOO0(th, "throwable");
        this.a = th;
        StringBuilder sb = new StringBuilder();
        StackTraceElement[] stackTrace = th.getStackTrace();
        C8255OooO0o0.OooOO0o(stackTrace, "throwable.stackTrace");
        sb.append(th.toString());
        sb.append(System.lineSeparator());
        boolean z = false;
        for (StackTraceElement stackTraceElement : stackTrace) {
            sb.append(stackTraceElement.toString());
            sb.append(";" + System.lineSeparator());
            String stackTraceElement2 = stackTraceElement.toString();
            C8255OooO0o0.OooOO0o(stackTraceElement2, "elem.toString()");
            String e = q9.d().e();
            C8255OooO0o0.OooOO0o(e, "getInstance().keyword");
            if (OooOO0.o0Oo0oo(stackTraceElement2, e, false)) {
                z = true;
            }
        }
        Throwable cause = this.a.getCause();
        if (cause != null) {
            sb.append("--CAUSE");
            sb.append(System.lineSeparator());
            sb.append(cause.toString());
            sb.append(System.lineSeparator());
            StackTraceElement[] stackTrace2 = cause.getStackTrace();
            C8255OooO0o0.OooOO0o(stackTrace2, "cause.stackTrace");
            for (StackTraceElement stackTraceElement3 : stackTrace2) {
                sb.append(stackTraceElement3.toString());
                sb.append(";" + System.lineSeparator());
                String stackTraceElement4 = stackTraceElement3.toString();
                C8255OooO0o0.OooOO0o(stackTraceElement4, "elem.toString()");
                String e2 = q9.d().e();
                C8255OooO0o0.OooOO0o(e2, "getInstance().keyword");
                if (OooOO0.o0Oo0oo(stackTraceElement4, e2, false)) {
                    z = true;
                }
            }
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "builder.toString()");
        this.f5062b = sb2;
        this.c = z;
    }

    public static /* synthetic */ p9 a(p9 p9Var, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = p9Var.a;
        }
        return p9Var.a(th);
    }

    @NotNull
    public final String b() {
        return this.f5062b;
    }

    @NotNull
    public final Throwable c() {
        return this.a;
    }

    public final boolean d() {
        return this.c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p9) && C8255OooO0o0.OooO0o(this.a, ((p9) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "CrashReportWrapper(throwable=" + this.a + ')';
    }

    @NotNull
    public final p9 a(@NotNull Throwable th) {
        C8255OooO0o0.OooOOO0(th, "throwable");
        return new p9(th);
    }

    @NotNull
    public final Throwable a() {
        return this.a;
    }
}
