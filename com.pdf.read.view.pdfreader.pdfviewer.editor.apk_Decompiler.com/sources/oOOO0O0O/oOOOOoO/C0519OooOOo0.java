package oOOO0O0O.OooOooo;

import android.graphics.Canvas;
import android.widget.SeekBar;

/* renamed from: oOOO0O0O.OooOooo.OooOOo0  reason: case insensitive filesystem */
public final class C0519OooOOo0 extends SeekBar {
    private final C0518OooOOo mAppCompatSeekBarHelper;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0519OooOOo0(android.content.Context r2, android.util.AttributeSet r3) {
        /*
            r1 = this;
            int r0 = android.supportv1.v7.appcompat.R.attr.seekBarStyle
            r1.<init>(r2, r3, r0)
            oOOO0O0O.OooOooo.OooOOo r2 = new oOOO0O0O.OooOooo.OooOOo
            r2.<init>(r1)
            r1.mAppCompatSeekBarHelper = r2
            r2.Wja3o2vx62(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOooo.C0519OooOOo0.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.mAppCompatSeekBarHelper.R7N8DF4OVS();
    }

    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.mAppCompatSeekBarHelper.cWbN6pumKk();
    }

    public final void onDraw(Canvas canvas) {
        synchronized (this) {
            super.onDraw(canvas);
            this.mAppCompatSeekBarHelper.BsUTWEAMAI(canvas);
        }
    }
}
