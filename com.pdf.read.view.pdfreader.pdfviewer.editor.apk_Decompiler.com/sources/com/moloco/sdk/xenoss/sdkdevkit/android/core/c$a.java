package com.moloco.sdk.xenoss.sdkdevkit.android.core;

import com.moloco.sdk.internal.MolocoLogger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;

public final class c$a extends Lambda implements Function0<String> {
    public final /* synthetic */ Wja3o2vx62 a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$a(Wja3o2vx62 wja3o2vx62) {
        super(0);
        this.a = wja3o2vx62;
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        try {
            String property = System.getProperty("http.agent");
            return (property == null || OooOO0.o0000Ooo(property)) ? "" : property;
        } catch (Exception e) {
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            this.a.getClass();
            MolocoLogger.error$default(molocoLogger, "WebBrowserUserAgentService", e.toString(), (Throwable) null, false, 12, (Object) null);
            return "";
        }
    }
}
