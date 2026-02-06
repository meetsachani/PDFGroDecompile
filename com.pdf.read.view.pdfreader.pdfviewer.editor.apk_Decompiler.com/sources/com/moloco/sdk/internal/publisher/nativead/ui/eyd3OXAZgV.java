package com.moloco.sdk.internal.publisher.nativead.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.OooO00o;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.moloco.sdk.internal.DxDJysLV5r;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.b0$b;
import com.moloco.sdk.internal.cWbN6pumKk;
import com.moloco.sdk.internal.publisher.nativead.b$b;
import com.moloco.sdk.internal.scheduling.Wja3o2vx62;
import com.moloco.sdk.internal.scheduling.d$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.HISPj7KHQ7;
import kotlin.Result;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o00Ooo00.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.Nullable;

public final class eyd3OXAZgV extends FrameLayout {
    public final DxDJysLV5r o0000OO;
    public final HISPj7KHQ7 o0000OO0;
    public OooO00o o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public eyd3OXAZgV(Context context, HISPj7KHQ7 hISPj7KHQ7, com.moloco.sdk.acm.db.HISPj7KHQ7 hISPj7KHQ72, DxDJysLV5r dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.HISPj7KHQ7 hISPj7KHQ73, b$b.a aVar) {
        super(context);
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "viewLifecycleOwner");
        this.o0000OO0 = hISPj7KHQ7;
        this.o0000OO = dxDJysLV5r;
        androidx.compose.runtime.internal.HISPj7KHQ7 hISPj7KHQ74 = new androidx.compose.runtime.internal.HISPj7KHQ7(1867022133, new d$b(hISPj7KHQ73, this, aVar, hISPj7KHQ72), true);
        OooO00o oooO00o = new OooO00o(context);
        oooO00o.setContent(new androidx.compose.runtime.internal.HISPj7KHQ7(624754934, new b$a(hISPj7KHQ74), true));
        addView(oooO00o, new ViewGroup.LayoutParams(-1, -1));
        this.o0000OOO = oooO00o;
    }

    public static /* synthetic */ void getVideoView$annotations() {
    }

    @Nullable
    public final OooO00o getVideoView() {
        return this.o0000OOO;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "VideoContainer", "onAttachedToWindow", (Throwable) null, false, 12, (Object) null);
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.o0000OO;
        cwbn6pumkk.getClass();
        b0$b b0_b = new b0$b(this, cwbn6pumkk);
        C8577R7N8DF4OVS r7n8df4ovs = Wja3o2vx62.HISPj7KHQ7;
        kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(Wja3o2vx62.HISPj7KHQ7, (C9869SJowARcXwM) null, (CoroutineStart) null, new d$a(b0_b, (C9872eyd3OXAZgV<? super d$a>) null), 3);
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "VideoContainer", "onDetachedFromWindow", (Throwable) null, false, 12, (Object) null);
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.o0000OO;
        cwbn6pumkk.getClass();
        View rootView = getRootView();
        if (rootView == null) {
            MolocoLogger.warn$default(molocoLogger, "ViewLifecycleOwner", "RootView is absent, skipping", (Throwable) null, false, 12, (Object) null);
            return;
        }
        if (C8255OooO0o0.OooO0o(androidx.savedstate.HISPj7KHQ7.HISPj7KHQ7(rootView), cwbn6pumkk)) {
            MolocoLogger.info$default(molocoLogger, "ViewLifecycleOwner", "Removing ViewTreeSavedStateRegistryOwner", (Throwable) null, false, 12, (Object) null);
            androidx.savedstate.HISPj7KHQ7.Wja3o2vx62(rootView, (SJowARcXwM) null);
        }
        if (C8255OooO0o0.OooO0o(ViewTreeLifecycleOwner.get(rootView), cwbn6pumkk)) {
            MolocoLogger.info$default(molocoLogger, "ViewLifecycleOwner", "Removing ViewTreeLifecycleOwner", (Throwable) null, false, 12, (Object) null);
            ViewTreeLifecycleOwner.set(rootView, (LifecycleOwner) null);
        }
    }

    public final void onWindowFocusChanged(boolean z) {
        Object obj;
        Object obj2;
        super.onWindowFocusChanged(z);
        DxDJysLV5r dxDJysLV5r = this.o0000OO;
        if (z) {
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) dxDJysLV5r;
            cwbn6pumkk.getClass();
            View rootView = getRootView();
            C8255OooO0o0.OooOO0o(rootView, "resume$lambda$7");
            if (C8255OooO0o0.OooO0o(ViewTreeLifecycleOwner.get(rootView), cwbn6pumkk)) {
                try {
                    cwbn6pumkk.o0000OO0.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
                    obj2 = Result.m4391constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    obj2 = Result.m4391constructorimpl(kotlin.Wja3o2vx62.HISPj7KHQ7(th));
                }
                if (Result.m4398isSuccessimpl(obj2)) {
                    Unit unit = (Unit) obj2;
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "lifecycle resume success", (Throwable) null, false, 12, (Object) null);
                }
                Throwable r13 = Result.m4394exceptionOrNullimpl(obj2);
                if (r13 != null) {
                    MolocoLogger.warn$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "lifecycle resume failure", r13, false, 8, (Object) null);
                    return;
                }
                return;
            }
            return;
        }
        cWbN6pumKk cwbn6pumkk2 = (cWbN6pumKk) dxDJysLV5r;
        cwbn6pumkk2.getClass();
        View rootView2 = getRootView();
        C8255OooO0o0.OooOO0o(rootView2, "pause$lambda$9");
        if (C8255OooO0o0.OooO0o(ViewTreeLifecycleOwner.get(rootView2), cwbn6pumkk2)) {
            try {
                cwbn6pumkk2.o0000OO0.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
                obj = Result.m4391constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                obj = Result.m4391constructorimpl(kotlin.Wja3o2vx62.HISPj7KHQ7(th2));
            }
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, "ViewLifecycleOwner", "lifecycle pause success " + Result.m4398isSuccessimpl(obj), Result.m4394exceptionOrNullimpl(obj), false, 8, (Object) null);
        }
    }

    public final void setVideoView(@Nullable OooO00o oooO00o) {
        this.o0000OOO = oooO00o;
    }
}
