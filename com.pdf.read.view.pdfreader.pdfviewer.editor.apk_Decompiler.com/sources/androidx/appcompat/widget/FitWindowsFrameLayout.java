package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import oOOO0O0O.OoooO0.C0720OoooooO;

public class FitWindowsFrameLayout extends FrameLayout {
    private C0720OoooooO mListener;

    public FitWindowsFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public void setOnFitSystemWindowsListener(C0720OoooooO ooooooO) {
    }
}
