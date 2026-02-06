package com.moloco.sdk.internal.publisher;

import com.ironsource.mediationsdk.l;
import com.moloco.sdk.acm.HISPj7KHQ7;
import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.client_metrics_data.c;
import com.moloco.sdk.publisher.MolocoAdKt;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$listenToAdDisplayState$1$2", f = "Banner.kt", l = {}, m = "invokeSuspend")
public final class m$g extends SuspendLambda implements Function2<Boolean, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ boolean f6318b;
    public final /* synthetic */ C6888OooOO0o c;
    public final /* synthetic */ OooO0o d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m$g(C6888OooOO0o oooOO0o, OooO0o oooO0o, C9872eyd3OXAZgV<? super m$g> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = oooOO0o;
        this.d = oooO0o;
    }

    @Nullable
    public final Object a(boolean z, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((m$g) create(Boolean.valueOf(z), eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        m$g m_g = new m$g(this.c, this.d, eyd3oxazgv);
        m_g.f6318b = ((Boolean) obj).booleanValue();
        return m_g;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Boolean) obj).booleanValue(), (C9872eyd3OXAZgV) obj2);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            if (this.f6318b) {
                SJowARcXwM sJowARcXwM = this.c.o0000oOo;
                if (sJowARcXwM != null) {
                    HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
                    String b2 = c.AdType.b();
                    String lowerCase = l.a.toLowerCase(Locale.ROOT);
                    C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    sJowARcXwM.R7N8DF4OVS(b2, lowerCase);
                    HISPj7KHQ7.OooO0oo(sJowARcXwM);
                }
                C6888OooOO0o oooOO0o = this.c;
                com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx62 = oooOO0o.o000O000;
                if (wja3o2vx62 != null) {
                    wja3o2vx62.onAdShowSuccess(MolocoAdKt.createAdInfo$default(oooOO0o.o0000OOo, (Float) null, 2, (Object) null));
                }
            } else {
                C6888OooOO0o oooOO0o2 = this.c;
                com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 wja3o2vx622 = oooOO0o2.o000O000;
                if (wja3o2vx622 != null) {
                    wja3o2vx622.onAdHidden(MolocoAdKt.createAdInfo$default(oooOO0o2.o0000OOo, (Float) null, 2, (Object) null));
                }
                C8395OoooOoO ooooOoO = this.d.DxDJysLV5r;
                if (ooooOoO != null) {
                    ooooOoO.Wja3o2vx62((CancellationException) null);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
