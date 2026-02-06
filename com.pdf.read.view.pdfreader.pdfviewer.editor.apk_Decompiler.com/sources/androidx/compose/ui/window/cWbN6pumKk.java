package androidx.compose.ui.window;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.platform.HISPj7KHQ7;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3057OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class cWbN6pumKk extends HISPj7KHQ7 {
    private final C3036Oooo0oO content$delegate = BsUTWEAMAI.cWbN6pumKk(BsUTWEAMAI.HISPj7KHQ7, C3031Oooo00o.o0000Oo);
    private boolean shouldCreateCompositionOnAttachedToWindow;
    private boolean usePlatformDefaultWidth;
    private final Window window;

    public cWbN6pumKk(Context context, Window window2) {
        super(context, (AttributeSet) null, 0);
        this.window = window2;
    }

    public final void HISPj7KHQ7(C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(1735448596);
        ((Function2) this.content$delegate.getValue()).invoke(dxDJysLV5r, 0);
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new DialogLayout$Content$4(this, i));
        }
    }

    public final void OooO00o(C3057OyIbF7L6XB oyIbF7L6XB, androidx.compose.runtime.internal.HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "parent");
        setParentCompositionContext(oyIbF7L6XB);
        this.content$delegate.setValue(hISPj7KHQ7);
        this.shouldCreateCompositionOnAttachedToWindow = true;
        eyd3OXAZgV();
    }

    public final void OooO0O0(boolean z) {
        this.usePlatformDefaultWidth = z;
    }

    public final void R7N8DF4OVS(int i, int i2, int i3, int i4, boolean z) {
        super.R7N8DF4OVS(i, i2, i3, i4, z);
        View childAt = getChildAt(0);
        if (childAt != null) {
            this.window.setLayout(childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
        }
    }

    public final void cWbN6pumKk(int i, int i2) {
        if (this.usePlatformDefaultWidth) {
            super.cWbN6pumKk(i, i2);
            return;
        }
        super.cWbN6pumKk(View.MeasureSpec.makeMeasureSpec(C8275HISPj7KHQ7.OoooOO0(((float) getContext().getResources().getConfiguration().screenWidthDp) * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(C8275HISPj7KHQ7.OoooOO0(((float) getContext().getResources().getConfiguration().screenHeightDp) * getContext().getResources().getDisplayMetrics().density), Integer.MIN_VALUE));
    }

    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.shouldCreateCompositionOnAttachedToWindow;
    }
}
