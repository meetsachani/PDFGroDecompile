package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader;

import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$b;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.loader.WebViewAdLoad$load$1", f = "WebviewAdLoad.kt", l = {21}, m = "invokeSuspend")
public final class a$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HISPj7KHQ7 f6527b;
    public final /* synthetic */ long c;
    public final /* synthetic */ eyd3OXAZgV d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a$b(HISPj7KHQ7 hISPj7KHQ7, long j, eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super a$b> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.f6527b = hISPj7KHQ7;
        this.c = j;
        this.d = eyd3oxazgv;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((a$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new a$b(this.f6527b, this.c, this.d, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7 hISPj7KHQ7 = this.f6527b;
            DxDJysLV5r dxDJysLV5r = hISPj7KHQ7.o0000OOO;
            long j = this.c;
            this.a = 1;
            dxDJysLV5r.getClass();
            int i2 = C8374OooOooO.HISPj7KHQ7;
            obj = HISPj7KHQ7.OooO0Oo(C8562OooO0oo.HISPj7KHQ7, new b$b(dxDJysLV5r, hISPj7KHQ7.o0000OO0, j, (C9872eyd3OXAZgV<? super b$b>) null), this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        OooOOO0 oooOOO0 = (OooOOO0) obj;
        if (oooOOO0 instanceof C6861OooOO0o) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "WebViewAdLoad", "WebViewAdLoad: load success", (Throwable) null, false, 12, (Object) null);
            C7031OooOo0o oooOo0o = this.f6527b.o0000OOo;
            Boolean bool = Boolean.TRUE;
            oooOo0o.getClass();
            oooOo0o.OooO0o0((Object) null, bool);
            eyd3OXAZgV eyd3oxazgv = this.d;
            if (eyd3oxazgv != null) {
                eyd3oxazgv.a();
            }
        } else if (oooOOO0 instanceof OooOO0O) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "WebViewAdLoad", "WebViewAdLoad: load failure", (Throwable) null, false, 12, (Object) null);
            C7031OooOo0o oooOo0o2 = this.f6527b.o0000OOo;
            Boolean bool2 = Boolean.FALSE;
            oooOo0o2.getClass();
            oooOo0o2.OooO0o0((Object) null, bool2);
            eyd3OXAZgV eyd3oxazgv2 = this.d;
            if (eyd3oxazgv2 != null) {
                eyd3oxazgv2.HISPj7KHQ7((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7) ((OooOO0O) oooOOO0).HISPj7KHQ7);
            }
        }
        return Unit.INSTANCE;
    }
}
