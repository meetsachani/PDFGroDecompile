package oOOO0O0O.o0000Oo0;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.C0351OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00000Oo.C1123eyd3OXAZgV;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Oo0.Oooo0O0  reason: case insensitive filesystem */
public class C1242Oooo0O0 extends ViewGroup {
    private boolean isDrawing;

    public C1242Oooo0O0(Context context) {
        super(context);
        setClipChildren(false);
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    public final void HISPj7KHQ7(OooO0o oooO0o, View view, long j) {
        C8255OooO0o0.OooOOO0(oooO0o, "canvas");
        C8255OooO0o0.OooOOO0(view, "view");
        super.drawChild(C1123eyd3OXAZgV.Wja3o2vx62(oooO0o), view, j);
    }

    public void dispatchDraw(Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        int childCount = super.getChildCount();
        int i = 0;
        while (i < childCount) {
            View childAt = getChildAt(i);
            if (childAt == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.compose.ui.platform.ViewLayer");
            } else if (((C0351OooO0oo) childAt).OooOO0()) {
                this.isDrawing = true;
                try {
                    super.dispatchDraw(canvas);
                    return;
                } finally {
                    this.isDrawing = false;
                }
            } else {
                i++;
            }
        }
    }

    public int getChildCount() {
        if (this.isDrawing) {
            return super.getChildCount();
        }
        return 0;
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }
}
