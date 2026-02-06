package com.moloco.sdk.internal.publisher.nativead;

import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOOO;
import com.moloco.sdk.internal.OooOOOO;
import com.moloco.sdk.internal.ortb.model.R7N8DF4OVS;
import com.moloco.sdk.internal.publisher.C6893OooOo0;
import com.moloco.sdk.internal.publisher.OooO0O0;
import com.moloco.sdk.internal.publisher.nativead.model.C6897OooO0o0;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdImpl$load$1", f = "NativeAdImpl.kt", l = {103}, m = "invokeSuspend")
public final class b$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public int f6323b;
    public final /* synthetic */ Wja3o2vx62 c;
    public final /* synthetic */ AdLoad.Listener d;
    public final /* synthetic */ String e;

    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, Wja3o2vx62.class, "handleGeneralAdClick", "handleGeneralAdClick()V", 0);
        }

        public final void a() {
            ((Wja3o2vx62) this.receiver).handleGeneralAdClick();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$b(Wja3o2vx62 wja3o2vx62, AdLoad.Listener listener, String str, C9872eyd3OXAZgV<? super b$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = wja3o2vx62;
        this.d = listener;
        this.e = str;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((b$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new b$b(this.c, this.d, this.e, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object obj2;
        C6893OooOo0 oooOo0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.f6323b;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Wja3o2vx62 wja3o2vx62 = this.c;
            SJowARcXwM sJowARcXwM = wja3o2vx62.o0000oO0;
            AdLoad.Listener listener = this.d;
            C8255OooO0o0.OooOOO0(sJowARcXwM, "acmLoadTimerEvent");
            AdFormatType adFormatType = wja3o2vx62.o0000o0o;
            C8255OooO0o0.OooOOO0(adFormatType, "adFormatType");
            OooO0O0 oooO0O0 = new OooO0O0(listener, (OooOOO) OooOOOO.HISPj7KHQ7.getValue(), sJowARcXwM, adFormatType);
            Wja3o2vx62 wja3o2vx622 = this.c;
            DxDJysLV5r dxDJysLV5r = wja3o2vx622.o0000OO;
            String str = this.e;
            this.a = oooO0O0;
            this.f6323b = 1;
            obj2 = dxDJysLV5r.cWbN6pumKk(str, wja3o2vx622.o0000oO0, oooO0O0, this);
            if (obj2 == coroutineSingletons) {
                return coroutineSingletons;
            }
            oooOo0 = oooO0O0;
        } else if (i == 1) {
            oooOo0 = (C6893OooOo0) this.a;
            Wja3o2vx62.Wja3o2vx62(obj);
            obj2 = ((Result) obj).m4400unboximpl();
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Throwable r4 = Result.m4394exceptionOrNullimpl(obj2);
        if (r4 == null) {
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj2;
            Wja3o2vx62 wja3o2vx623 = this.c;
            wja3o2vx623.o0000oOO = new R7N8DF4OVS(wja3o2vx623.o0000OO0, eyd3oxazgv.HISPj7KHQ7, eyd3oxazgv.Wja3o2vx62, wja3o2vx623.o0000OOo, wja3o2vx623.o0000Oo0, wja3o2vx623.o0000o0o, wja3o2vx623.o0000OoO, (C6920OooOOOo) wja3o2vx623.o0000Oo);
            C6897OooO0o0 oooO0o0 = eyd3oxazgv.eyd3OXAZgV;
            HISPj7KHQ7 hISPj7KHQ7 = wja3o2vx623.o0000OOO;
            hISPj7KHQ7.cWbN6pumKk = oooO0o0;
            hISPj7KHQ7.R7N8DF4OVS = new a(wja3o2vx623);
            R7N8DF4OVS r7n8df4ovs = eyd3oxazgv.HISPj7KHQ7;
            OooO0O0 oooO0O02 = (OooO0O0) oooOo0;
            oooO0O02.eyd3OXAZgV(MolocoAdKt.createAdInfo(wja3o2vx623.o0000OO0, new Float(r7n8df4ovs.Wja3o2vx62)), r7n8df4ovs.DxDJysLV5r.DxDJysLV5r);
            return Unit.INSTANCE;
        }
        MolocoLogger.warn$default(MolocoLogger.INSTANCE, "NativeAdImpl", "Failed to load native ad.", r4, false, 8, (Object) null);
        return Unit.INSTANCE;
    }
}
