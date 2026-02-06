package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.activity.ComponentActivity;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.moloco.sdk.acm.db.HISPj7KHQ7;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ortb.model.OooO0o;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI;
import com.moloco.sdk.service_locator.OooO0O0;
import com.moloco.sdk.service_locator.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.C6933OooO0Oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.C6962OooOO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OooO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OooOO0O;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.eyd3OXAZgV;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.C7028OooOOoo;
import oOOO0O0O.Oooo00O.C0605eyd3OXAZgV;
import oOOO0O0O.OooooOo.C0953OooO0o0;
import oOOO0O0O.OooooOo.C0973OooOoOO;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO00o.C8207OooO0oO;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoo0.C8462OooOOo0;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8492OoooOOO;
import oOOO0O0O.oO0oOoo0.C8497Ooooo00;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MraidActivity extends ComponentActivity {
    public static final HISPj7KHQ7 o0000OoO = new HISPj7KHQ7(8);
    public static final C7028OooOOoo o0000o0 = C8497Ooooo00.Wja3o2vx62(0, 0, (BufferOverflow) null, 7);
    public final C8577R7N8DF4OVS o0000OO = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);
    public final C8218SJowARcXwM o0000OOO = kotlin.HISPj7KHQ7.Wja3o2vx62(c.a);
    public OyIbF7L6XB o0000OOo;
    public boolean o0000Oo;
    public cWbN6pumKk o0000Oo0;

    public static final class c extends Lambda implements Function0<com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB> {
        public static final c a = new c();

        public c() {
            super(0);
        }

        @NotNull
        /* renamed from: a */
        public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB invoke() {
            return OooO0O0.HISPj7KHQ7();
        }
    }

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity$onCreate$1", f = "MraidActivity.kt", l = {116}, m = "invokeSuspend")
    public final class d extends SuspendLambda implements Function2<DxDJysLV5r, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f6489b;

        public d(C9872eyd3OXAZgV<? super d> eyd3oxazgv) {
            super(2, eyd3oxazgv);
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull DxDJysLV5r dxDJysLV5r, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((d) create(dxDJysLV5r, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            d dVar = new d(eyd3oxazgv);
            dVar.f6489b = obj;
            return dVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            DxDJysLV5r dxDJysLV5r;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) this.f6489b;
                C7028OooOOoo oooOOoo = MraidActivity.o0000o0;
                this.f6489b = dxDJysLV5r2;
                this.a = 1;
                if (oooOOoo.emit(dxDJysLV5r2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                dxDJysLV5r = dxDJysLV5r2;
            } else if (i == 1) {
                dxDJysLV5r = (DxDJysLV5r) this.f6489b;
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            HISPj7KHQ7 hISPj7KHQ7 = MraidActivity.o0000OoO;
            if (dxDJysLV5r instanceof eyd3OXAZgV) {
                MraidActivity.this.finish();
            } else if (C8255OooO0o0.OooO0o(dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.Wja3o2vx62.BsUTWEAMAI)) {
                MraidActivity mraidActivity = MraidActivity.this;
                mraidActivity.o0000Oo = true;
                mraidActivity.finish();
            }
            return Unit.INSTANCE;
        }
    }

    public final class e extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.HISPj7KHQ7 f6490b;
        public final /* synthetic */ cWbN6pumKk c;
        public final /* synthetic */ Function9<Context, WebView, Integer, C8491OoooOO0, Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV, Unit>, Function0<Unit>, C6914OooO0oO, C1482DxDJysLV5r, Boolean, View> d;
        public final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Function10<C0953OooO0o0, Boolean, Boolean, Function0<Unit>, Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV, Unit>, Boolean, C8207OooO0oO, C8207OooO0oO, C3061cWbN6pumKk, Integer, Unit>> e;

        public static final class a extends Lambda implements Function1<com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV, Unit> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            public final void a(@NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV eyd3oxazgv) {
                C8255OooO0o0.OooOOO0(eyd3oxazgv, "it");
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV) obj);
                return Unit.INSTANCE;
            }
        }

        public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
            public b(Object obj) {
                super(0, obj, cWbN6pumKk.class, "onSkipOrClose", "onSkipOrClose()V", 0);
            }

            public final void a() {
                OooO00o oooO00o = (OooO00o) ((cWbN6pumKk) this.receiver);
                oooO00o.getClass();
                kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(oooO00o.o0000OO, (C9869SJowARcXwM) null, (CoroutineStart) null, new k$b(oooO00o, l.SkipOrClose, (C9872eyd3OXAZgV<? super k$b>) null), 3);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.HISPj7KHQ7 hISPj7KHQ7, cWbN6pumKk cwbn6pumkk, Function9<? super Context, ? super WebView, ? super Integer, ? super C8491OoooOO0, ? super Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV, Unit>, ? super Function0<Unit>, ? super C6914OooO0oO, ? super C1482DxDJysLV5r, ? super Boolean, ? extends View> function9, Function2<? super C3061cWbN6pumKk, ? super Integer, ? extends Function10<? super C0953OooO0o0, ? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV, Unit>, ? super Boolean, ? super C8207OooO0oO, ? super C8207OooO0oO, ? super C3061cWbN6pumKk, ? super Integer, Unit>> function2) {
            super(2);
            this.f6490b = hISPj7KHQ7;
            this.c = cwbn6pumkk;
            this.d = function9;
            this.e = function2;
        }

        public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
            C3061cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
            if ((i & 11) == 2) {
                androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk2;
                if (dxDJysLV5r.OoooO0()) {
                    dxDJysLV5r.o0OoOo0();
                    return;
                }
            }
            MraidActivity mraidActivity = MraidActivity.this;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.HISPj7KHQ7 hISPj7KHQ7 = this.f6490b;
            WebView webView = ((OooO00o) this.c).o0000OOO;
            Intent intent = mraidActivity.getIntent();
            C8255OooO0o0.OooOO0o(intent, SDKConstants.PARAM_INTENT);
            int intExtra = intent.getIntExtra("CLOSE_DELAY_SECONDS", 0);
            a aVar = a.a;
            b bVar = new b(this.c);
            Function9<Context, WebView, Integer, C8491OoooOO0, Function1<? super com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV, Unit>, Function0<Unit>, C6914OooO0oO, C1482DxDJysLV5r, Boolean, View> function9 = this.d;
            b bVar2 = bVar;
            C3061cWbN6pumKk cwbn6pumkk3 = cwbn6pumkk;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.HISPj7KHQ7.Wja3o2vx62(mraidActivity, hISPj7KHQ7, webView, intExtra, aVar, bVar2, function9, Wja3o2vx62.cWbN6pumKk, this.e.invoke(cwbn6pumkk2, 0), oOOO0O0O.oOOO0OO0.Wja3o2vx62.DxDJysLV5r((oOOO0O0O.o000000o.DxDJysLV5r) null, (C0973OooOoOO) null, 0, 0, 0, (C6933OooO0Oo) null, (OooO0o) null, cwbn6pumkk3, 255), cwbn6pumkk3, 25096);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public final /* synthetic */ class f extends AdaptedFunctionReference implements Function2<C6929OooO0oO, C9872eyd3OXAZgV<? super Unit>, Object> {
        public f(Object obj) {
            super(2, obj, MraidActivity.class, "setOrientation", "setOrientation(Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/mraid/MraidJsCommand$SetOrientationProperties;)V", 4);
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@Nullable C6929OooO0oO oooO0oO, @NotNull C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            HISPj7KHQ7 hISPj7KHQ7 = MraidActivity.o0000OoO;
            ((MraidActivity) this.receiver).OooO00o(oooO0oO);
            return Unit.INSTANCE;
        }
    }

    public MraidActivity() {
        int i = C8374OooOooO.HISPj7KHQ7;
    }

    public final void OooO00o(C6929OooO0oO oooO0oO) {
        p pVar;
        Integer num;
        if (oooO0oO != null && (pVar = oooO0oO.eyd3OXAZgV) != null) {
            int i = HISPj7KHQ7.HISPj7KHQ7[pVar.ordinal()];
            if (i == 1) {
                num = 1;
            } else if (i == 2) {
                num = 0;
            } else if (i == 3) {
                num = null;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            if (num != null) {
                setRequestedOrientation(num.intValue());
            }
        }
    }

    public final void onCreate(Bundle bundle) {
        OyIbF7L6XB oyIbF7L6XB;
        OooO oooO;
        super.onCreate(bundle);
        oOOO0O0O.o0000O0.DxDJysLV5r.eyd3OXAZgV(getApplicationContext());
        WeakReference weakReference = Wja3o2vx62.HISPj7KHQ7;
        Wja3o2vx62.Wja3o2vx62 = new WeakReference(this);
        Function2 function2 = Wja3o2vx62.DxDJysLV5r;
        Function9 function9 = Wja3o2vx62.eyd3OXAZgV;
        if (function9 == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidActivity", "can't display ad: MraidRenderer is missing", (Throwable) null, false, 12, (Object) null);
            finish();
            return;
        }
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) Wja3o2vx62.HISPj7KHQ7.get();
        if (cwbn6pumkk == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidActivity", "can't display ad: mraid controller is missing", (Throwable) null, false, 12, (Object) null);
            finish();
            return;
        }
        eyd3OXAZgV eyd3oxazgv = Wja3o2vx62.R7N8DF4OVS;
        if (eyd3oxazgv != null) {
            C6920OooOOOo HISPj7KHQ7 = SJowARcXwM.HISPj7KHQ7();
            Intent intent = getIntent();
            C8255OooO0o0.OooOO0o(intent, SDKConstants.PARAM_INTENT);
            int intExtra = intent.getIntExtra("DEC_DELAY_SECONDS", 0);
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB oyIbF7L6XB2 = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB) this.o0000OOO.getValue();
            C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "customUserEventBuilderService");
            OooOO0O oooOO0O = new OooOO0O(cwbn6pumkk);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooOO0O oooOO0O2 = eyd3oxazgv.HISPj7KHQ7;
            if (oooOO0O2 != null) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.HISPj7KHQ7 hISPj7KHQ7 = r0;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.HISPj7KHQ7 hISPj7KHQ72 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.HISPj7KHQ7(oooOO0O2, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.SJowARcXwM) null, intExtra < 0 ? 0 : intExtra, this, oyIbF7L6XB2, HISPj7KHQ7);
                oooO = new OooO(hISPj7KHQ7);
            } else {
                oooO = null;
            }
            oyIbF7L6XB = new OyIbF7L6XB(C8179OooO0oO.o00o0O(new C6962OooOO0o[]{oooOO0O, oooO}), (BsUTWEAMAI) null);
        } else {
            oyIbF7L6XB = null;
        }
        if (oyIbF7L6XB == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidActivity", "can't display ad: mraid ad data is missing", (Throwable) null, false, 12, (Object) null);
            finish();
            return;
        }
        C8492OoooOOO ooooOOO = ((OooO00o) cwbn6pumkk).o0000OoO;
        OooO00o((C6929OooO0oO) ooooOOO.getValue());
        C8462OooOOo0 oooOOo0 = new C8462OooOOo0(ooooOOO, new f(this), 1);
        C8577R7N8DF4OVS r7n8df4ovs = this.o0000OO;
        kotlinx.coroutines.flow.BsUTWEAMAI.OooO0o(oooOOo0, r7n8df4ovs);
        kotlinx.coroutines.flow.BsUTWEAMAI.OooO0o(new C8462OooOOo0(oyIbF7L6XB.o0000o0O, new d((C9872eyd3OXAZgV<? super d>) null), 1), r7n8df4ovs);
        C0605eyd3OXAZgV.HISPj7KHQ7(this, new androidx.compose.runtime.internal.HISPj7KHQ7(-1048815572, new e(oyIbF7L6XB, cwbn6pumkk, function9, function2), true));
        oyIbF7L6XB.eyd3OXAZgV();
        this.o0000OOo = oyIbF7L6XB;
        this.o0000Oo0 = cwbn6pumkk;
    }

    public final void onDestroy() {
        Function0 function0;
        super.onDestroy();
        if (!this.o0000Oo && (function0 = Wja3o2vx62.SJowARcXwM) != null) {
            function0.invoke();
        }
        Function0 function02 = Wja3o2vx62.BsUTWEAMAI;
        if (function02 != null) {
            function02.invoke();
        }
        HISPj7KHQ7.SJowARcXwM(this.o0000Oo0);
        OyIbF7L6XB oyIbF7L6XB = this.o0000OOo;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.destroy();
        }
        this.o0000OOo = null;
        C6887OooO0oo.OooO0oo(this.o0000OO, (CancellationException) null);
    }
}
