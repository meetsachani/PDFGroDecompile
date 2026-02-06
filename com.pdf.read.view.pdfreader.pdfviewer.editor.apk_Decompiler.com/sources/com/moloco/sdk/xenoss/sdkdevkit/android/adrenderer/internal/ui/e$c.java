package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import androidx.compose.runtime.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.C7023OooO0oo;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.AdGoNextButtonKt$GoNextButton$1$1", f = "AdGoNextButton.kt", l = {87}, m = "invokeSuspend")
public final class e$c extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ o00000O f6568b;
    public final /* synthetic */ C3036Oooo0oO c;

    public static final class a extends Lambda implements Function0<Integer> {
        public final /* synthetic */ o00000O a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(o00000O o00000o) {
            super(0);
            this.a = o00000o;
        }

        @NotNull
        /* renamed from: a */
        public final Integer invoke() {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) this.a.getValue();
            DxDJysLV5r dxDJysLV5r = r7n8df4ovs instanceof DxDJysLV5r ? (DxDJysLV5r) r7n8df4ovs : null;
            return Integer.valueOf(dxDJysLV5r != null ? dxDJysLV5r.HISPj7KHQ7 : 0);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$c(o00000O o00000o, C3036Oooo0oO oooo0oO, C9872eyd3OXAZgV<? super e$c> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6568b = o00000o;
        this.c = oooo0oO;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((e$c) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new e$c(this.f6568b, this.c, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7023OooO0oo oooO0oo = new C7023OooO0oo(new OyIbF7L6XB(BsUTWEAMAI.OooO0O0(new a(this.f6568b)), 1));
            eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this.c, 0);
            this.a = 1;
            if (oooO0oo.collect(eyd3oxazgv, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
