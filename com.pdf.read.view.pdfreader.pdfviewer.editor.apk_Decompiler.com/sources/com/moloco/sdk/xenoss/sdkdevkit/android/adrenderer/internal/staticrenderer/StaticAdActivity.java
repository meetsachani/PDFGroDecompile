package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.DxDJysLV5r;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6914OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.Oooo00O.C0605eyd3OXAZgV;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class StaticAdActivity extends ComponentActivity {
    public static final HISPj7KHQ7 o0000OO = new Object();
    public static Function9 o0000OOO;
    public static Wja3o2vx62 o0000OOo;
    public static Function0 o0000Oo;
    public static StaticAdActivity o0000Oo0;
    public static final C7031OooOo0o o0000OoO = C8503Oooooo0.HISPj7KHQ7(Boolean.FALSE);
    public static C6914OooO0oO o0000o0;

    public final class b extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Wja3o2vx62 f6517b;
        public final /* synthetic */ Function9<Context, WebView, Integer, C8491OoooOO0, Function1<? super eyd3OXAZgV, Unit>, Function0<Unit>, C6914OooO0oO, C1482DxDJysLV5r, Boolean, View> c;

        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<eyd3OXAZgV, Unit> {
            public a(Object obj) {
                super(1, obj, HISPj7KHQ7.class, "onButtonRendered", "onButtonRendered(Lcom/moloco/sdk/xenoss/sdkdevkit/android/core/services/CustomUserEventBuilderService$UserInteraction$Button;)V", 0);
            }

            public final void a(@NotNull eyd3OXAZgV eyd3oxazgv) {
                C8255OooO0o0.OooOOO0(eyd3oxazgv, "p0");
                ((HISPj7KHQ7) this.receiver).getClass();
                Wja3o2vx62 wja3o2vx62 = StaticAdActivity.o0000OOo;
                if (wja3o2vx62 != null) {
                    wja3o2vx62.HISPj7KHQ7(eyd3oxazgv);
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((eyd3OXAZgV) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.StaticAdActivity$b$b  reason: collision with other inner class name */
        public /* synthetic */ class C0268b extends FunctionReferenceImpl implements Function0<Unit> {
            public C0268b(Object obj) {
                super(0, obj, HISPj7KHQ7.class, "dismiss", "dismiss()V", 0);
            }

            public final void a() {
                HISPj7KHQ7.Wja3o2vx62((HISPj7KHQ7) this.receiver);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(Wja3o2vx62 wja3o2vx62, Function9<? super Context, ? super WebView, ? super Integer, ? super C8491OoooOO0, ? super Function1<? super eyd3OXAZgV, Unit>, ? super Function0<Unit>, ? super C6914OooO0oO, ? super C1482DxDJysLV5r, ? super Boolean, ? extends View> function9) {
            super(2);
            this.f6517b = wja3o2vx62;
            this.c = function9;
        }

        public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
            if ((i & 11) == 2) {
                DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                if (dxDJysLV5r.OoooO0()) {
                    dxDJysLV5r.o0OoOo0();
                    return;
                }
            }
            StaticAdActivity staticAdActivity = StaticAdActivity.this;
            Wja3o2vx62 wja3o2vx62 = this.f6517b;
            Intent intent = staticAdActivity.getIntent();
            C8255OooO0o0.OooOO0o(intent, SDKConstants.PARAM_INTENT);
            int intExtra = intent.getIntExtra("CLOSE_DELAY_SECONDS", 0);
            HISPj7KHQ7 hISPj7KHQ7 = StaticAdActivity.o0000OO;
            HISPj7KHQ7.HISPj7KHQ7(staticAdActivity, wja3o2vx62, intExtra, new a(hISPj7KHQ7), new C0268b(hISPj7KHQ7), this.c, StaticAdActivity.o0000o0, cwbn6pumkk, 64);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        oOOO0O0O.o0000O0.DxDJysLV5r.eyd3OXAZgV(getApplicationContext());
        o0000Oo0 = this;
        Function9 function9 = o0000OOO;
        Wja3o2vx62 wja3o2vx62 = o0000OOo;
        HISPj7KHQ7 hISPj7KHQ7 = o0000OO;
        if (wja3o2vx62 == null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "StaticAdActivity", "can't display ad: WebView is missing", (Throwable) null, false, 12, (Object) null);
            HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7);
        } else if (function9 == null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "StaticAdActivity", "can't display ad: StaticRenderer is missing", (Throwable) null, false, 12, (Object) null);
            HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7);
        } else {
            C0605eyd3OXAZgV.HISPj7KHQ7(this, new androidx.compose.runtime.internal.HISPj7KHQ7(1193619358, new b(wja3o2vx62, function9), true));
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        Function0 function0 = o0000Oo;
        if (function0 != null) {
            function0.invoke();
        }
        o0000Oo0 = null;
    }
}
