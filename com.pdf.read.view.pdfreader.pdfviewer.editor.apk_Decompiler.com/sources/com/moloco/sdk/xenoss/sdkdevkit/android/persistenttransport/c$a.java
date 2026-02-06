package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.service_locator.OyIbF7L6XB;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public final class c$a extends Lambda implements Function0<HISPj7KHQ7> {
    public static final c$a a = new c$a();

    public c$a() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final HISPj7KHQ7 invoke() {
        eyd3OXAZgV eyd3oxazgv;
        C8218SJowARcXwM sJowARcXwM = Wja3o2vx62.HISPj7KHQ7;
        try {
            eyd3oxazgv = OyIbF7L6XB.Wja3o2vx62();
        } catch (Exception e) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "BestAttemptHttpRequest", "Failed to create PersistentHttpRequest, invoking NonPersistendHttpRequest", e, false, 8, (Object) null);
            eyd3oxazgv = (DxDJysLV5r) BsUTWEAMAI.HISPj7KHQ7.getValue();
        }
        return new HISPj7KHQ7(eyd3oxazgv);
    }
}
