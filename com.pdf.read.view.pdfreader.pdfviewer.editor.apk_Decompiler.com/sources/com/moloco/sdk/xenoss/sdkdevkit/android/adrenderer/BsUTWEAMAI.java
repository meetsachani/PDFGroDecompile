package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.OooO00o;
import kotlin.HISPj7KHQ7;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class BsUTWEAMAI extends FrameLayout implements OooO00o, DxDJysLV5r, Wja3o2vx62, OooO0O0 {
    public R7N8DF4OVS o0000OO;
    public final C8365OooOo0 o0000OO0;
    public View o0000OOO;
    public final C8218SJowARcXwM o0000OOo = HISPj7KHQ7.Wja3o2vx62(new c0$b(this));
    public final C8218SJowARcXwM o0000Oo = HISPj7KHQ7.Wja3o2vx62(new c0$a(this));
    public final C7031OooOo0o o0000Oo0 = C8503Oooooo0.HISPj7KHQ7(Boolean.FALSE);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BsUTWEAMAI(Context context, C8365OooOo0 oooOo0) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        this.o0000OO0 = oooOo0;
    }

    public static /* synthetic */ void getAdView$annotations() {
    }

    public final void HISPj7KHQ7(long j, eyd3OXAZgV eyd3oxazgv) {
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.o0000OO0, (C9869SJowARcXwM) null, (CoroutineStart) null, new c0$c(this, j, eyd3oxazgv, (C9872eyd3OXAZgV<? super c0$c>) null), 3);
    }

    public abstract void Wja3o2vx62();

    /* JADX WARNING: type inference failed for: r0v1, types: [android.view.ViewParent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void destroy() {
        /*
            r3 = this;
            oOOO0O0O.oO0oOoO0.OooOo0 r0 = r3.o0000OO0
            r1 = 0
            com.moloco.sdk.internal.publisher.C6887OooO0oo.OooO0oo(r0, r1)
            r3.setAdView(r1)
            android.view.ViewParent r0 = r3.getParent()
            boolean r2 = r0 instanceof android.view.ViewGroup
            if (r2 == 0) goto L_0x0014
            r1 = r0
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L_0x0014:
            if (r1 == 0) goto L_0x0019
            r1.removeView(r3)
        L_0x0019:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.BsUTWEAMAI.destroy():void");
    }

    @NotNull
    public abstract DxDJysLV5r getAdLoader();

    @Nullable
    public R7N8DF4OVS getAdShowListener() {
        return this.o0000OO;
    }

    @Nullable
    public final View getAdView() {
        return this.o0000OOO;
    }

    @Nullable
    public abstract /* synthetic */ i getCreativeType();

    public final C8501OooooOo isLoaded() {
        return (C8501OooooOo) this.o0000OOo.getValue();
    }

    public C8501OooooOo m() {
        return (C8501OooooOo) this.o0000Oo.getValue();
    }

    public final void onVisibilityChanged(View view, int i) {
        C8255OooO0o0.OooOOO0(view, "changedView");
        super.onVisibilityChanged(view, i);
        Boolean valueOf = Boolean.valueOf(i == 0);
        C7031OooOo0o oooOo0o = this.o0000Oo0;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, valueOf);
    }

    public void setAdShowListener(@Nullable R7N8DF4OVS r7n8df4ovs) {
        this.o0000OO = r7n8df4ovs;
    }

    public final void setAdView(@Nullable View view) {
        View view2 = this.o0000OOO;
        this.o0000OOO = view;
        removeAllViews();
        OooO00o oooO00o = view2 instanceof OooO00o ? (OooO00o) view2 : null;
        if (oooO00o != null) {
            oooO00o.DxDJysLV5r();
        }
        if (view != null) {
            addView(view, new ViewGroup.LayoutParams(-1, -1));
        }
    }
}
