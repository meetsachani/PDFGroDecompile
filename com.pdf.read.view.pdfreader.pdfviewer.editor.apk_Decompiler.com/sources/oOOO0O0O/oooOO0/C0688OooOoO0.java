package oOOO0O0O.OoooO0;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

/* renamed from: oOOO0O0O.OoooO0.OooOoO0  reason: case insensitive filesystem */
public final class C0688OooOoO0 extends RatingBar {
    private final C0686OooOo0o mAppCompatProgressBarHelper;

    public C0688OooOoO0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.ratingBarStyle);
        o00000O.HISPj7KHQ7(this, getContext());
        C0686OooOo0o oooOo0o = new C0686OooOo0o(this);
        this.mAppCompatProgressBarHelper = oooOo0o;
        oooOo0o.Wja3o2vx62(attributeSet, R.attr.ratingBarStyle);
    }

    public final synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap HISPj7KHQ7 = this.mAppCompatProgressBarHelper.HISPj7KHQ7();
        if (HISPj7KHQ7 != null) {
            setMeasuredDimension(View.resolveSizeAndState(HISPj7KHQ7.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }
}
