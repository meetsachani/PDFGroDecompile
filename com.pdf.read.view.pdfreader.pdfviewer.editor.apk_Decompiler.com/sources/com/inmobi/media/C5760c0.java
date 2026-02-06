package com.inmobi.media;

import android.util.Log;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.c0  reason: case insensitive filesystem */
public final class C5760c0 {
    public AdConfig a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicBoolean f4468b = new AtomicBoolean(false);
    public final AtomicBoolean c = new AtomicBoolean(false);
    public final HashMap d = new HashMap();

    public C5760c0(AdConfig adConfig) {
        C8255OooO0o0.OooOOO0(adConfig, "adConfig");
        this.a = adConfig;
        Log.i("AdQualityBeaconExecutor", "adding listener to dao");
        Kb.a((Runnable) new C6573cWbN6pumKk(this, 8));
    }

    public static final void a(C5760c0 c0Var) {
        C8255OooO0o0.OooOOO0(c0Var, "this$0");
        ScheduledExecutorService scheduledExecutorService = C5790e0.a;
        C5805f0 f0Var = (C5805f0) Db.a.getValue();
        f0Var.getClass();
        f0Var.f4490b = c0Var;
    }

    public final void a() {
        if (this.f4468b.get()) {
            Log.i("AdQualityBeaconExecutor", "executor already started. ignore.");
        } else if (!this.a.getAdQuality().getEnabled()) {
            Log.i("AdQualityBeaconExecutor", "kill switch encountered. skip");
        } else {
            Log.i("AdQualityBeaconExecutor", "beacon executor starting");
            C5730a0 a0Var = new C5730a0(this);
            ScheduledExecutorService scheduledExecutorService = C5790e0.a;
            C5790e0.a(new C5759c(a0Var));
        }
    }
}
