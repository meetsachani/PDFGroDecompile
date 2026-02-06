package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.service_locator.OooO0O0;
import com.moloco.sdk.service_locator.SJowARcXwM;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6920OooOOOo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.C6960OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.eyd3OXAZgV;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7028OooOOoo;
import oOOO0O0O.Oooo00O.C0605eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoo0.C8462OooOOo0;
import oOOO0O0O.oO0oOoo0.C8497Ooooo00;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class VastActivity extends ComponentActivity {
    public static final C7028OooOOoo o0000OOo = C8497Ooooo00.Wja3o2vx62(0, 0, (BufferOverflow) null, 7);
    public static HISPj7KHQ7 o0000Oo;
    public static WeakReference o0000Oo0 = new WeakReference((Object) null);
    public static Function2 o0000OoO;
    public static Function0 o0000o0;
    public static C8395OoooOoO o0000o0O;
    public static C6914OooO0oO o0000o0o;
    public OyIbF7L6XB o0000OO;
    public final C8577R7N8DF4OVS o0000OOO = C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7);

    @C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$onCreate$1", f = "VastActivity.kt", l = {97}, m = "invokeSuspend")
    public final class b extends SuspendLambda implements Function2<DxDJysLV5r, C9872eyd3OXAZgV<? super Unit>, Object> {
        public int a;

        /* renamed from: b  reason: collision with root package name */
        public /* synthetic */ Object f6604b;

        public b(C9872eyd3OXAZgV<? super b> eyd3oxazgv) {
            super(2, eyd3oxazgv);
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull DxDJysLV5r dxDJysLV5r, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((b) create(dxDJysLV5r, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            b bVar = new b(eyd3oxazgv);
            bVar.f6604b = obj;
            return bVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            DxDJysLV5r dxDJysLV5r;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) this.f6604b;
                C7028OooOOoo oooOOoo = VastActivity.o0000OOo;
                this.f6604b = dxDJysLV5r2;
                this.a = 1;
                if (oooOOoo.emit(dxDJysLV5r2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                dxDJysLV5r = dxDJysLV5r2;
            } else if (i == 1) {
                dxDJysLV5r = (DxDJysLV5r) this.f6604b;
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C7028OooOOoo oooOOoo2 = VastActivity.o0000OOo;
            if ((dxDJysLV5r instanceof eyd3OXAZgV) || C8255OooO0o0.OooO0o(dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.Wja3o2vx62.BsUTWEAMAI)) {
                VastActivity.this.finish();
            }
            return Unit.INSTANCE;
        }
    }

    public final class c extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.HISPj7KHQ7 f6605b;
        public final /* synthetic */ Function2<Context, C6960OooO0oO, View> c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.HISPj7KHQ7 hISPj7KHQ7, Function2<? super Context, ? super C6960OooO0oO, ? extends View> function2) {
            super(2);
            this.f6605b = hISPj7KHQ7;
            this.c = function2;
        }

        public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
            if ((i & 11) == 2) {
                androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
                if (dxDJysLV5r.OoooO0()) {
                    dxDJysLV5r.o0OoOo0();
                    return;
                }
            }
            C6938OooO0o0.OooO00o(VastActivity.this, this.f6605b, this.c, VastActivity.o0000o0o, cwbn6pumkk, 8, 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public VastActivity() {
        int i = C8374OooOooO.HISPj7KHQ7;
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        oOOO0O0O.o0000O0.DxDJysLV5r.eyd3OXAZgV(getApplicationContext());
        HISPj7KHQ7 hISPj7KHQ7 = o0000Oo;
        if (hISPj7KHQ7 == null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "VastActivity", "ad is missing", (Throwable) null, false, 12, (Object) null);
            finish();
            return;
        }
        Function2 function2 = o0000OoO;
        if (function2 == null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "VastActivity", "VastRenderer is missing", (Throwable) null, false, 12, (Object) null);
            finish();
            return;
        }
        C6920OooOOOo HISPj7KHQ7 = SJowARcXwM.HISPj7KHQ7();
        com.moloco.sdk.internal.services.events.HISPj7KHQ7 HISPj7KHQ72 = OooO0O0.HISPj7KHQ7();
        Intent intent = getIntent();
        C8255OooO0o0.OooOO0o(intent, SDKConstants.PARAM_INTENT);
        boolean booleanExtra = intent.getBooleanExtra("START_MUTED", true);
        Intent intent2 = getIntent();
        C8255OooO0o0.OooOO0o(intent2, SDKConstants.PARAM_INTENT);
        Boolean valueOf = intent2.hasExtra("SKIP_ENABLED") ? Boolean.valueOf(intent2.getBooleanExtra("SKIP_ENABLED", false)) : null;
        Intent intent3 = getIntent();
        C8255OooO0o0.OooOO0o(intent3, SDKConstants.PARAM_INTENT);
        int intExtra = intent3.getIntExtra("SKIP_DELAY_SECONDS", 0);
        Intent intent4 = getIntent();
        C8255OooO0o0.OooOO0o(intent4, SDKConstants.PARAM_INTENT);
        int intExtra2 = intent4.getIntExtra("CLOSE_DELAY_SECONDS", 0);
        Intent intent5 = getIntent();
        C8255OooO0o0.OooOO0o(intent5, SDKConstants.PARAM_INTENT);
        int intExtra3 = intent5.getIntExtra("DEC_DELAY_SECONDS", 0);
        Intent intent6 = getIntent();
        C8255OooO0o0.OooOO0o(intent6, SDKConstants.PARAM_INTENT);
        boolean booleanExtra2 = intent6.getBooleanExtra("AUTO_STORE_ON_SKIP", false);
        Intent intent7 = getIntent();
        C8255OooO0o0.OooOO0o(intent7, SDKConstants.PARAM_INTENT);
        OyIbF7L6XB Wja3o2vx62 = C8259OooOO0O.Wja3o2vx62(hISPj7KHQ7, HISPj7KHQ7, this, HISPj7KHQ72, booleanExtra, valueOf, intExtra, intExtra2, intExtra3, booleanExtra2, intent7.getBooleanExtra("AUTO_STORE_ON_COMPLETE", false));
        this.o0000OO = Wja3o2vx62;
        o0000Oo0 = new WeakReference(this);
        BsUTWEAMAI.OooO0o(new C8462OooOOo0(Wja3o2vx62.o0000o0O, new b((C9872eyd3OXAZgV<? super b>) null), 1), this.o0000OOO);
        C0605eyd3OXAZgV.HISPj7KHQ7(this, new androidx.compose.runtime.internal.HISPj7KHQ7(-1009520481, new c(Wja3o2vx62, function2), true));
        Wja3o2vx62.eyd3OXAZgV();
    }

    public final void onDestroy() {
        super.onDestroy();
        Function0 function0 = o0000o0;
        if (function0 != null) {
            function0.invoke();
        }
        OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
        if (oyIbF7L6XB != null) {
            oyIbF7L6XB.destroy();
        }
        this.o0000OO = null;
        C6887OooO0oo.OooO0oo(this.o0000OOO, (CancellationException) null);
        o0000Oo0 = new WeakReference((Object) null);
        com.moloco.sdk.acm.db.HISPj7KHQ7.OyIbF7L6XB();
    }
}
