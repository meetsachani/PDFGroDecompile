package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6913OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.l;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$a$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.Wja3o2vx62;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.eyd3OXAZgV;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.C7028OooOOoo;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastFullscreenAdImpl$show$1", f = "VastFullscreenAd.kt", l = {89}, m = "invokeSuspend")
public final class i0$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooOO0 f6473b;
    public final /* synthetic */ C6913OooO0o0 c;
    public final /* synthetic */ OooO0o d;

    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, OooOO0.class, "onClose", "onClose()V", 0);
        }

        public final void a() {
            OooOO0 oooOO0 = (OooOO0) this.receiver;
            C7031OooOo0o oooOo0o = oooOO0.o0000o0;
            Boolean bool = Boolean.TRUE;
            oooOo0o.getClass();
            oooOo0o.OooO0o0((Object) null, bool);
            Boolean bool2 = Boolean.FALSE;
            C7031OooOo0o oooOo0o2 = oooOO0.o0000Oo;
            oooOo0o2.getClass();
            oooOo0o2.OooO0o0((Object) null, bool2);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    public static final class b extends Lambda implements Function1<DxDJysLV5r, Unit> {
        public final /* synthetic */ OooOO0 a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ C6913OooO0o0 f6474b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(OooOO0 oooOO0, C6913OooO0o0 oooO0o0) {
            super(1);
            this.a = oooOO0;
            this.f6474b = oooO0o0;
        }

        public final void a(@NotNull DxDJysLV5r dxDJysLV5r) {
            C8255OooO0o0.OooOOO0(dxDJysLV5r, NotificationCompat.CATEGORY_EVENT);
            OooOO0 oooOO0 = this.a;
            C6913OooO0o0 oooO0o0 = this.f6474b;
            oooOO0.getClass();
            boolean equals = dxDJysLV5r.equals(Wja3o2vx62.R7N8DF4OVS);
            C7031OooOo0o oooOo0o = oooOO0.o0000Oo;
            if (equals) {
                Boolean bool = Boolean.TRUE;
                oooOo0o.getClass();
                oooOo0o.OooO0o0((Object) null, bool);
            } else if (dxDJysLV5r.equals(Wja3o2vx62.Wja3o2vx62)) {
                Boolean bool2 = Boolean.TRUE;
                oooOo0o.getClass();
                oooOo0o.OooO0o0((Object) null, bool2);
            } else if (dxDJysLV5r.equals(Wja3o2vx62.DxDJysLV5r)) {
                Boolean bool3 = Boolean.TRUE;
                oooOo0o.getClass();
                oooOo0o.OooO0o0((Object) null, bool3);
            } else if (dxDJysLV5r.equals(Wja3o2vx62.SJowARcXwM)) {
                if (oooO0o0 != null) {
                    oooO0o0.a(true);
                }
            } else if (dxDJysLV5r.equals(Wja3o2vx62.eyd3OXAZgV)) {
                if (oooO0o0 != null) {
                    oooO0o0.a(false);
                }
            } else if (dxDJysLV5r.equals(Wja3o2vx62.HISPj7KHQ7)) {
                if (oooO0o0 != null) {
                    oooO0o0.a();
                }
            } else if (dxDJysLV5r instanceof eyd3OXAZgV) {
                if (oooO0o0 != null) {
                    oooO0o0.HISPj7KHQ7(((eyd3OXAZgV) dxDJysLV5r).HISPj7KHQ7);
                }
            } else if (!dxDJysLV5r.equals(Wja3o2vx62.cWbN6pumKk)) {
                dxDJysLV5r.equals(Wja3o2vx62.BsUTWEAMAI);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((DxDJysLV5r) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i0$a(OooOO0 oooOO0, C6913OooO0o0 oooO0o0, OooO0o oooO0o, C9872eyd3OXAZgV<? super i0$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6473b = oooOO0;
        this.c = oooO0o0;
        this.d = oooO0o;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((i0$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new i0$a(this.f6473b, this.c, this.d, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            OooOOO0 oooOOO0 = this.f6473b.o0000Oo0.o0000Oo;
            if (oooOOO0 instanceof OooOO0O) {
                HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) ((OooOO0O) oooOOO0).HISPj7KHQ7;
                C6913OooO0o0 oooO0o0 = this.c;
                if (oooO0o0 != null) {
                    oooO0o0.HISPj7KHQ7(hISPj7KHQ7);
                }
                return Unit.INSTANCE;
            } else if (oooOOO0 instanceof C6861OooOO0o) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7 hISPj7KHQ72 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7) ((C6861OooOO0o) oooOOO0).HISPj7KHQ7;
                if (!hISPj7KHQ72.HISPj7KHQ7.Wja3o2vx62.exists()) {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "VastFullscreenAdImpl", "VAST ad media file does not exist", (Throwable) null, false, 12, (Object) null);
                    C6913OooO0o0 oooO0o02 = this.c;
                    if (oooO0o02 != null) {
                        oooO0o02.HISPj7KHQ7(l.VAST_AD_EXOPLAYER_SET_MEDIA_FILE_NOT_EXISTS_ERROR);
                    }
                    return Unit.INSTANCE;
                }
                C7028OooOOoo oooOOoo = VastActivity.o0000OOo;
                Context context = this.f6473b.o0000OO0;
                OooO0o oooO0o = this.d;
                a aVar = new a(this.f6473b);
                OooOO0 oooOO0 = this.f6473b;
                C6914OooO0oO oooO0oO = oooOO0.o0000OO;
                b bVar = new b(oooOO0, this.c);
                this.a = 1;
                VastActivity.o0000o0o = oooO0oO;
                VastActivity.o0000o0 = aVar;
                int i2 = C8374OooOooO.HISPj7KHQ7;
                Object OooO0Oo = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(C8562OooO0oo.HISPj7KHQ7, new VastActivity$a$a(hISPj7KHQ72, oooO0o, bVar, context, (C9872eyd3OXAZgV<? super VastActivity$a$a>) null), this);
                if (OooO0Oo != coroutineSingletons) {
                    OooO0Oo = Unit.INSTANCE;
                }
                if (OooO0Oo == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else if (i == 1) {
            try {
                kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th) {
                C7031OooOo0o oooOo0o = this.f6473b.o0000Oo;
                Boolean bool = Boolean.FALSE;
                oooOo0o.getClass();
                oooOo0o.OooO0o0((Object) null, bool);
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C7031OooOo0o oooOo0o2 = this.f6473b.o0000Oo;
        Boolean bool2 = Boolean.FALSE;
        oooOo0o2.getClass();
        oooOo0o2.OooO0o0((Object) null, bool2);
        return Unit.INSTANCE;
    }
}
