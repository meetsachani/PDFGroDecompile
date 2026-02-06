package com.moloco.sdk.internal.ilrd;

import android.content.Context;
import com.moloco.sdk.Init$SDKInitResponse$SupportedNetworks;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ilrd.provider.DxDJysLV5r;
import com.moloco.sdk.internal.ilrd.provider.Wja3o2vx62;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public final class e$b extends Lambda implements Function0<List<? extends OooO0O0>> {
    public final /* synthetic */ List<Init$SDKInitResponse$SupportedNetworks> a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f6291b;
    public final /* synthetic */ C6862OooO0Oo c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$b(List<? extends Init$SDKInitResponse$SupportedNetworks> list, Context context, C6862OooO0Oo oooO0Oo) {
        super(0);
        this.a = list;
        this.f6291b = context;
        this.c = oooO0Oo;
    }

    @NotNull
    /* renamed from: a */
    public final List<OooO0O0> invoke() {
        ArrayList arrayList = new ArrayList();
        if (this.a.contains(Init$SDKInitResponse$SupportedNetworks.MAX)) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdService", "Adding AppLovin as ILRD provider", (Throwable) null, false, 12, (Object) null);
            arrayList.add(new Wja3o2vx62(this.f6291b, (C8577R7N8DF4OVS) this.c.HISPj7KHQ7));
        }
        if (this.a.contains(Init$SDKInitResponse$SupportedNetworks.LEVEL_PLAY)) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdService", "Adding IronSource as ILRD provider", (Throwable) null, false, 12, (Object) null);
            arrayList.add(new DxDJysLV5r(this.f6291b, (C8577R7N8DF4OVS) this.c.HISPj7KHQ7));
        }
        return OooOO0.o0000oo0(arrayList);
    }
}
