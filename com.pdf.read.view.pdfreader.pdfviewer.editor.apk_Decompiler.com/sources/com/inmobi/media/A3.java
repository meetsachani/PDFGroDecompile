package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Pair;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class A3 {
    public volatile CrashConfig a;

    /* renamed from: b  reason: collision with root package name */
    public final C5842h7 f4329b;
    public final List c;

    public A3(Context context, CrashConfig crashConfig, C5842h7 h7Var) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(crashConfig, "crashConfig");
        C8255OooO0o0.OooOOO0(h7Var, "eventBus");
        this.a = crashConfig;
        this.f4329b = h7Var;
        List synchronizedList = Collections.synchronizedList(new ArrayList());
        C8255OooO0o0.OooOO0o(synchronizedList, "synchronizedList(...)");
        this.c = synchronizedList;
        if (this.a.getCrashConfig().getEnabled()) {
            synchronizedList.add(new C5823g3(Thread.getDefaultUncaughtExceptionHandler(), this));
        }
        if (this.a.getANRConfig().getAppExitReason().getEnabled() && E3.a.z()) {
            synchronizedList.add(new C5731a1(context, this, this.a.getANRConfig().getAppExitReason().getIncidentWaitInterval(), this.a.getANRConfig().getAppExitReason().getMaxNumberOfLines()));
        }
        if (this.a.getANRConfig().getWatchdog().getEnabled()) {
            synchronizedList.add(new C5744b(this.a.getANRConfig().getWatchdog().getInterval(), this));
        }
    }

    public final void a(C6072x5 x5Var) {
        int i;
        C8255OooO0o0.OooOOO0(x5Var, "incidentEvent");
        if ((x5Var instanceof C5746b1) && this.a.getANRConfig().getAppExitReason().getEnabled()) {
            i = 152;
        } else if ((x5Var instanceof C5838h3) && this.a.getCrashConfig().getEnabled()) {
            i = 150;
        } else if ((x5Var instanceof zd) && this.a.getANRConfig().getWatchdog().getEnabled()) {
            i = 151;
        } else {
            return;
        }
        this.f4329b.b(new C5747b2(i, x5Var.a, C8190OooOoO0.eyd3OXAZgV(new Pair("data", x5Var))));
    }
}
