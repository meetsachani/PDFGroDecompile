package oOOO0O0O.o00o0000;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

/* renamed from: oOOO0O0O.o00o0000.Oooo0OO  reason: case insensitive filesystem */
public final class C2688Oooo0OO extends AnimatorListenerAdapter implements C2670OooOO0o {
    private boolean mHasOverlay = true;
    private final ViewGroup mOverlayHost;
    private final View mOverlayView;
    private final View mStartView;
    public final /* synthetic */ C2689Oooo0o0 o0000OO0;

    public C2688Oooo0OO(C2689Oooo0o0 oooo0o0, ViewGroup viewGroup, View view, View view2) {
        this.o0000OO0 = oooo0o0;
        this.mOverlayHost = viewGroup;
        this.mOverlayView = view;
        this.mStartView = view2;
    }

    public final void DxDJysLV5r(OooOOO oooOOO) {
        if (this.mHasOverlay) {
            cWbN6pumKk();
        }
    }

    public final void HISPj7KHQ7() {
    }

    public final void R7N8DF4OVS(OooOOO oooOOO) {
        oooOOO.OooOo0O(this);
    }

    public final void Wja3o2vx62(OooOOO oooOOO) {
    }

    public final void cWbN6pumKk() {
        this.mStartView.setTag(R.id.save_overlay_view, (Object) null);
        this.mOverlayHost.getOverlay().remove(this.mOverlayView);
        this.mHasOverlay = false;
    }

    public final void eyd3OXAZgV() {
    }

    public final void onAnimationEnd(Animator animator) {
        cWbN6pumKk();
    }

    public final void onAnimationPause(Animator animator) {
        this.mOverlayHost.getOverlay().remove(this.mOverlayView);
    }

    public final void onAnimationResume(Animator animator) {
        if (this.mOverlayView.getParent() == null) {
            this.mOverlayHost.getOverlay().add(this.mOverlayView);
        } else {
            this.o0000OO0.cancel();
        }
    }

    public final void onAnimationStart(Animator animator, boolean z) {
        if (z) {
            this.mStartView.setTag(R.id.save_overlay_view, this.mOverlayView);
            this.mOverlayHost.getOverlay().add(this.mOverlayView);
            this.mHasOverlay = true;
        }
    }

    public final void onAnimationEnd(Animator animator, boolean z) {
        if (!z) {
            cWbN6pumKk();
        }
    }
}
