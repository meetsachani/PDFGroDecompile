package oOOO0O0O.OooOooo;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.supportv1.v7.appcompat.R;
import android.util.AttributeSet;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.OooOooo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C0560R7N8DF4OVS extends C0515OooOO0O {
    private final float[] mTempPts = new float[2];
    public final /* synthetic */ C0563cWbN6pumKk o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0560R7N8DF4OVS(C0563cWbN6pumKk cwbn6pumkk, Context context) {
        super(context, (AttributeSet) null, R.attr.actionOverflowButtonStyle);
        this.o0000OO0 = cwbn6pumkk;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        C8368OooOo0o.OooooO0(this, getContentDescription());
        setOnTouchListener(new C0502BsUTWEAMAI(this, this));
    }

    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.o0000OO0.getClass();
        return true;
    }

    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (!(drawable == null || background == null)) {
            int width = getWidth();
            int height = getHeight();
            int max = Math.max(width, height) / 2;
            int paddingLeft = ((getPaddingLeft() - getPaddingRight()) + width) / 2;
            int paddingTop = ((getPaddingTop() - getPaddingBottom()) + height) / 2;
            background.setHotspotBounds(paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
        }
        return frame;
    }
}
