package com.ironsource;

import androidx.core.app.NotificationCompat;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class u3 extends u7 {
    public u3() {
        this.H = "outcome";
        this.G = 4;
        this.I = IronSourceConstants.APP_EVENT_TYPE;
        e();
    }

    public int c(@Nullable zb zbVar) {
        return 1;
    }

    public void d() {
    }

    @NotNull
    public String e(int i) {
        return "";
    }

    public void f(@Nullable zb zbVar) {
    }

    public boolean h(@Nullable zb zbVar) {
        return false;
    }

    public boolean j(@Nullable zb zbVar) {
        return false;
    }

    public boolean d(@NotNull zb zbVar) {
        C8255OooO0o0.OooOOO0(zbVar, NotificationCompat.CATEGORY_EVENT);
        int c = zbVar.c();
        return c == ac.FIRST_INSTANCE.b() || c == ac.INIT_COMPLETE.b() || c == ac.SDK_INIT_FAILED.b() || c == ac.SDK_INIT_SUCCESS.b();
    }
}
