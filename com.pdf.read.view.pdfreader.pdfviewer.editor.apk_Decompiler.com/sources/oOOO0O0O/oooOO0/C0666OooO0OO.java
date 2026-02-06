package oOOO0O0O.OoooO0;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.Wja3o2vx62;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

/* renamed from: oOOO0O0O.OoooO0.OooO0OO  reason: case insensitive filesystem */
public final class C0666OooO0OO extends AppCompatImageView implements C0669OooO0o0 {
    public final /* synthetic */ Wja3o2vx62 o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0666OooO0OO(Wja3o2vx62 wja3o2vx62, Context context) {
        super(context, (AttributeSet) null, R.attr.actionOverflowButtonStyle);
        this.o0000OO0 = wja3o2vx62;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        o0000O.HISPj7KHQ7(this, getContentDescription());
        setOnTouchListener(new C0665OooO0O0(this, this));
    }

    public final boolean HISPj7KHQ7() {
        return false;
    }

    public final boolean Wja3o2vx62() {
        return false;
    }

    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.o0000OO0.OooOOO();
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
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
        }
        return frame;
    }
}
