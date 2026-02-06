package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import androidx.compose.runtime.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.C6960OooO0oO;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0953OooO0o0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oO00o.C8207OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class e$a extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ C0953OooO0o0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C6960OooO0oO f6566b;
    public final /* synthetic */ Function10<C0953OooO0o0, Boolean, Boolean, Function0<Unit>, Function1<? super eyd3OXAZgV, Unit>, Boolean, C8207OooO0oO, C8207OooO0oO, C3061cWbN6pumKk, Integer, Unit> c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;

    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, C6960OooO0oO.class, "goNextAdPartOrDismissAd", "goNextAdPartOrDismissAd()V", 0);
        }

        public final void a() {
            ((C6960OooO0oO) this.receiver).y();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<eyd3OXAZgV, Unit> {
        public b(Object obj) {
            super(1, obj, C6960OooO0oO.class, "onButtonRendered", "onButtonRendered(Lcom/moloco/sdk/xenoss/sdkdevkit/android/core/services/CustomUserEventBuilderService$UserInteraction$Button;)V", 0);
        }

        public final void a(@NotNull eyd3OXAZgV eyd3oxazgv) {
            C8255OooO0o0.OooOOO0(eyd3oxazgv, "p0");
            ((C6960OooO0oO) this.receiver).HISPj7KHQ7(eyd3oxazgv);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((eyd3OXAZgV) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$a(C0953OooO0o0 oooO0o0, C6960OooO0oO oooO0oO, Function10<? super C0953OooO0o0, ? super Boolean, ? super Boolean, ? super Function0<Unit>, ? super Function1<? super eyd3OXAZgV, Unit>, ? super Boolean, ? super C8207OooO0oO, ? super C8207OooO0oO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function10, boolean z, int i) {
        super(2);
        this.a = oooO0o0;
        this.f6566b = oooO0oO;
        this.c = function10;
        this.d = z;
        this.e = i;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        BsUTWEAMAI.Wja3o2vx62(this.a, this.f6566b.m(), new a(this.f6566b), new b(this.f6566b), this.c, this.d, cwbn6pumkk, (this.e & 14) | 64);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
