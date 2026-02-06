package oOOO0O0O.OoooO0;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

/* renamed from: oOOO0O0O.OoooO0.OooOoOO  reason: case insensitive filesystem */
public final class C0689OooOoOO extends SeekBar {
    private final C0691OooOoo0 mAppCompatSeekBarHelper;

    public C0689OooOoOO(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        o00000O.HISPj7KHQ7(this, getContext());
        C0691OooOoo0 oooOoo0 = new C0691OooOoo0(this);
        this.mAppCompatSeekBarHelper = oooOoo0;
        oooOoo0.Wja3o2vx62(attributeSet, R.attr.seekBarStyle);
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.mAppCompatSeekBarHelper.R7N8DF4OVS();
    }

    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.mAppCompatSeekBarHelper.cWbN6pumKk();
    }

    public final synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mAppCompatSeekBarHelper.BsUTWEAMAI(canvas);
    }
}
