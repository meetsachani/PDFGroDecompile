package oOOO0O0O.o00o0000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Rect;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

/* renamed from: oOOO0O0O.o00o0000.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2691eyd3OXAZgV extends AnimatorListenerAdapter implements C2670OooOO0o {
    private final int mEndBottom;
    private final Rect mEndClip;
    private final boolean mEndClipIsNull;
    private final int mEndLeft;
    private final int mEndRight;
    private final int mEndTop;
    private boolean mIsCanceled;
    private final int mStartBottom;
    private final Rect mStartClip;
    private final boolean mStartClipIsNull;
    private final int mStartLeft;
    private final int mStartRight;
    private final int mStartTop;
    private final View mView;

    public C2691eyd3OXAZgV(View view, Rect rect, boolean z, Rect rect2, boolean z2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.mView = view;
        this.mStartClip = rect;
        this.mStartClipIsNull = z;
        this.mEndClip = rect2;
        this.mEndClipIsNull = z2;
        this.mStartLeft = i;
        this.mStartTop = i2;
        this.mStartRight = i3;
        this.mStartBottom = i4;
        this.mEndLeft = i5;
        this.mEndTop = i6;
        this.mEndRight = i7;
        this.mEndBottom = i8;
    }

    public final void DxDJysLV5r(OooOOO oooOOO) {
        this.mIsCanceled = true;
    }

    public final void HISPj7KHQ7() {
        this.mView.setTag(R.id.transition_clip, this.mView.getClipBounds());
        this.mView.setClipBounds(this.mEndClipIsNull ? null : this.mEndClip);
    }

    public final void R7N8DF4OVS(OooOOO oooOOO) {
    }

    public final void Wja3o2vx62(OooOOO oooOOO) {
    }

    public final void eyd3OXAZgV() {
        this.mView.setTag(R.id.transition_clip, (Object) null);
        this.mView.setClipBounds((Rect) this.mView.getTag(R.id.transition_clip));
    }

    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    public final void onAnimationStart(Animator animator) {
        onAnimationStart(animator, false);
    }

    public final void onAnimationEnd(Animator animator, boolean z) {
        if (!this.mIsCanceled) {
            Rect rect = null;
            if (z) {
                if (!this.mStartClipIsNull) {
                    rect = this.mStartClip;
                }
            } else if (!this.mEndClipIsNull) {
                rect = this.mEndClip;
            }
            this.mView.setClipBounds(rect);
            if (z) {
                C2678OooOoO.DxDJysLV5r(this.mView, this.mStartLeft, this.mStartTop, this.mStartRight, this.mStartBottom);
            } else {
                C2678OooOoO.DxDJysLV5r(this.mView, this.mEndLeft, this.mEndTop, this.mEndRight, this.mEndBottom);
            }
        }
    }

    public final void onAnimationStart(Animator animator, boolean z) {
        int max = Math.max(this.mStartRight - this.mStartLeft, this.mEndRight - this.mEndLeft);
        int max2 = Math.max(this.mStartBottom - this.mStartTop, this.mEndBottom - this.mEndTop);
        int i = z ? this.mEndLeft : this.mStartLeft;
        int i2 = z ? this.mEndTop : this.mStartTop;
        C2678OooOoO.DxDJysLV5r(this.mView, i, i2, max + i, max2 + i2);
        this.mView.setClipBounds(z ? this.mEndClip : this.mStartClip);
    }
}
