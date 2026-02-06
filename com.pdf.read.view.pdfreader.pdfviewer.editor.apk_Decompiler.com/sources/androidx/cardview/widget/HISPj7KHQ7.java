package androidx.cardview.widget;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import oOOO0O0O.OoooOOo.C0766Wja3o2vx62;

public final class HISPj7KHQ7 implements C0766Wja3o2vx62 {
    public final /* synthetic */ CardView HISPj7KHQ7;
    private Drawable mCardBackground;

    public HISPj7KHQ7(CardView cardView) {
        this.HISPj7KHQ7 = cardView;
    }

    public final Drawable HISPj7KHQ7() {
        return this.mCardBackground;
    }

    public final void Wja3o2vx62(Drawable drawable) {
        this.mCardBackground = drawable;
        this.HISPj7KHQ7.setBackgroundDrawable(drawable);
    }

    public final void eyd3OXAZgV(int i, int i2, int i3, int i4) {
        CardView cardView = this.HISPj7KHQ7;
        cardView.mShadowBounds.set(i, i2, i3, i4);
        Rect rect = cardView.mContentPadding;
        HISPj7KHQ7.super.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
    }
}
