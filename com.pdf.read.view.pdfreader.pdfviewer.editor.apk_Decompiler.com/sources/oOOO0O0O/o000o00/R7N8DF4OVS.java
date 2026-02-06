package oOOO0O0O.o000O00;

import android.app.Dialog;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.DxDJysLV5r;
import androidx.compose.ui.window.cWbN6pumKk;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0000Oo0.o00Oo0;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3057OyIbF7L6XB;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS extends Dialog {
    private final View composeView;
    private final cWbN6pumKk dialogLayout;
    private final float maxSupportedElevation;
    private Function0<Unit> onDismissRequest;
    private DxDJysLV5r properties;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public R7N8DF4OVS(Function0 function0, DxDJysLV5r dxDJysLV5r, View view, LayoutDirection layoutDirection, C1491Wja3o2vx62 wja3o2vx62, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), R.style.DialogWindowTheme));
        C8255OooO0o0.OooOOO0(function0, "onDismissRequest");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "properties");
        C8255OooO0o0.OooOOO0(view, "composeView");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        this.onDismissRequest = function0;
        this.properties = dxDJysLV5r;
        this.composeView = view;
        float f = (float) 30;
        this.maxSupportedElevation = f;
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
            window.setBackgroundDrawableResource(17170445);
            Context context = getContext();
            C8255OooO0o0.OooOO0o(context, "context");
            cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(context, window);
            cwbn6pumkk.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
            cwbn6pumkk.setClipChildren(false);
            cwbn6pumkk.setElevation(wja3o2vx62.Oooo(f));
            cwbn6pumkk.setOutlineProvider(new o00Oo0(1));
            this.dialogLayout = cwbn6pumkk;
            View decorView = window.getDecorView();
            ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
            if (viewGroup != null) {
                HISPj7KHQ7(viewGroup);
            }
            setContentView(cwbn6pumkk);
            ViewTreeLifecycleOwner.set(cwbn6pumkk, ViewTreeLifecycleOwner.get(view));
            ViewTreeViewModelStoreOwner.set(cwbn6pumkk, ViewTreeViewModelStoreOwner.get(view));
            HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, HISPj7KHQ7.HISPj7KHQ7(view));
            DxDJysLV5r(this.onDismissRequest, this.properties, layoutDirection);
            return;
        }
        throw new IllegalStateException("Dialog has no window".toString());
    }

    public static final void HISPj7KHQ7(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (!(viewGroup instanceof cWbN6pumKk)) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                if (viewGroup2 != null) {
                    HISPj7KHQ7(viewGroup2);
                }
            }
        }
    }

    public final void DxDJysLV5r(Function0 function0, DxDJysLV5r dxDJysLV5r, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(function0, "onDismissRequest");
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "properties");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        this.onDismissRequest = function0;
        this.properties = dxDJysLV5r;
        boolean OooOoo0 = OooO0O0.OooOoo0(dxDJysLV5r.eyd3OXAZgV(), DxDJysLV5r.eyd3OXAZgV(this.composeView));
        Window window = getWindow();
        C8255OooO0o0.OooOO0(window);
        window.setFlags(OooOoo0 ? 8192 : -8193, 8192);
        cWbN6pumKk cwbn6pumkk = this.dialogLayout;
        int i = BsUTWEAMAI.HISPj7KHQ7[layoutDirection.ordinal()];
        int i2 = 1;
        if (i == 1) {
            i2 = 0;
        } else if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        cwbn6pumkk.setLayoutDirection(i2);
        this.dialogLayout.OooO0O0(dxDJysLV5r.DxDJysLV5r());
    }

    public final void Wja3o2vx62() {
        this.dialogLayout.DxDJysLV5r();
    }

    public final void cancel() {
    }

    public final void eyd3OXAZgV(C3057OyIbF7L6XB oyIbF7L6XB, androidx.compose.runtime.internal.HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "parentComposition");
        this.dialogLayout.OooO00o(oyIbF7L6XB, hISPj7KHQ7);
    }

    public final void onBackPressed() {
        if (this.properties.HISPj7KHQ7()) {
            this.onDismissRequest.invoke();
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, NotificationCompat.CATEGORY_EVENT);
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (onTouchEvent && this.properties.Wja3o2vx62()) {
            this.onDismissRequest.invoke();
        }
        return onTouchEvent;
    }
}
