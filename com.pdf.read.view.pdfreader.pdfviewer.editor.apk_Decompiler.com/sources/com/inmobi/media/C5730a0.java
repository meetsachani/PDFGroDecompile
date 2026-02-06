package com.inmobi.media;

import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;

/* renamed from: com.inmobi.media.a0  reason: case insensitive filesystem */
public final class C5730a0 extends Lambda implements Function0 {
    public final /* synthetic */ C5760c0 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5730a0(C5760c0 c0Var) {
        super(0);
        this.a = c0Var;
    }

    public final Object invoke() {
        C5760c0 c0Var = this.a;
        c0Var.getClass();
        Log.i("AdQualityBeaconExecutor", "beacon handler execute");
        c0Var.f4468b.set(true);
        ScheduledExecutorService scheduledExecutorService = C5790e0.a;
        C8218SJowARcXwM sJowARcXwM = Db.a;
        int a2 = R1.a((R1) (C5805f0) sJowARcXwM.getValue());
        C5805f0 f0Var = (C5805f0) sJowARcXwM.getValue();
        f0Var.getClass();
        Log.i("AdQualityDao", "peek");
        List<AdQualityResult> a3 = R1.a(f0Var, (String) null, (String[]) null, (String) null, (String) null, (String) null, Integer.valueOf(a2), 31);
        if (a3.isEmpty()) {
            a3 = EmptyList.INSTANCE;
        }
        for (AdQualityResult adQualityResult : a3) {
            if (adQualityResult != null) {
                AdConfig adConfig = c0Var.a;
                C5736a6 a6Var = new C5736a6(adQualityResult, new Kc(adConfig.getIncludeIdParams()), adConfig.getAdQuality());
                C5745b0 b0Var = new C5745b0(c0Var, adQualityResult);
                Log.i("JsonBeaconRequest", "hitBeacon");
                a6Var.f();
                a6Var.w = new C5906lb(a6Var.z.getMaxRetries(), a6Var.z.getRetryInterval());
                a6Var.a((Function1) new Z5(b0Var));
            }
        }
        c0Var.c.set(true);
        return Unit.INSTANCE;
    }
}
