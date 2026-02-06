package com.moloco.sdk.internal.services.init;

import com.moloco.sdk.internal.services.C6900OooO0oO;
import com.moloco.sdk.internal.services.OooOOOO;
import com.moloco.sdk.publisher.MediationInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0O0O.C7702OooO0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class e$c extends Lambda implements Function1<C7702OooO0oo, Unit> {
    public final /* synthetic */ eyd3OXAZgV a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooOOOO f6393b;
    public final /* synthetic */ MediationInfo c;
    public final /* synthetic */ C6900OooO0oO d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$c(eyd3OXAZgV eyd3oxazgv, OooOOOO oooOOOO, MediationInfo mediationInfo, C6900OooO0oO oooO0oO) {
        super(1);
        this.a = eyd3oxazgv;
        this.f6393b = oooOOOO;
        this.c = mediationInfo;
        this.d = oooO0oO;
    }

    public final void a(@NotNull C7702OooO0oo oooO0oo) {
        C8255OooO0o0.OooOOO0(oooO0oo, "$this$headers");
        this.a.getClass();
        C3607eyd3OXAZgV.eyd3OXAZgV(oooO0oo, this.f6393b.BsUTWEAMAI, this.c);
        oooO0oo.DxDJysLV5r("X-Moloco-App-Bundle", this.d.HISPj7KHQ7);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((C7702OooO0oo) obj);
        return Unit.INSTANCE;
    }
}
