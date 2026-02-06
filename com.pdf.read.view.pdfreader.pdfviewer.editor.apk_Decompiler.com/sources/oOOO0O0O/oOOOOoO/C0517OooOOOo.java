package oOOO0O0O.OooOooo;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.RatingBar;

/* renamed from: oOOO0O0O.OooOooo.OooOOOo  reason: case insensitive filesystem */
public final class C0517OooOOOo extends RatingBar {
    private final OooOOO mAppCompatProgressBarHelper;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0517OooOOOo(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            int r0 = android.supportv1.v7.appcompat.R.attr.ratingBarStyle
            r1.<init>(r2, r3, r0)
            oOOO0O0O.OooOooo.OooOOO r2 = new oOOO0O0O.OooOooo.OooOOO
            r2.<init>(r1)
            r1.mAppCompatProgressBarHelper = r2
            r2.Wja3o2vx62(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0517OooOOOo.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void onMeasure(int i, int i2) {
        synchronized (this) {
            super.onMeasure(i, i2);
            Bitmap HISPj7KHQ7 = this.mAppCompatProgressBarHelper.HISPj7KHQ7();
            if (HISPj7KHQ7 != null) {
                setMeasuredDimension(View.resolveSizeAndState(HISPj7KHQ7.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
            }
        }
    }
}
