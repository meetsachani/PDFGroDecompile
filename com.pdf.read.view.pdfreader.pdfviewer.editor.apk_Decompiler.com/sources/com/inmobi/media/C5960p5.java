package com.inmobi.media;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.ThreadFactory;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.inmobi.media.p5  reason: case insensitive filesystem */
public final class C5960p5 implements ThreadFactory {
    public final boolean a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4552b;

    public C5960p5(@NotNull String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "name");
        this.a = z;
        this.f4552b = C5820g0.a("TIM-", str);
    }

    public final boolean a() {
        return this.a;
    }

    @Nullable
    public Thread newThread(@NotNull Runnable runnable) {
        C8255OooO0o0.OooOOO0(runnable, CampaignEx.JSON_KEY_AD_R);
        try {
            Thread thread = new Thread(runnable, this.f4552b);
            thread.setDaemon(this.a);
            return thread;
        } catch (InternalError e) {
            e.toString();
            return null;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5960p5(String str, boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, (i & 2) != 0 ? false : z);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C5960p5(@NotNull String str) {
        this(str, false);
        C8255OooO0o0.OooOOO0(str, "name");
    }
}
