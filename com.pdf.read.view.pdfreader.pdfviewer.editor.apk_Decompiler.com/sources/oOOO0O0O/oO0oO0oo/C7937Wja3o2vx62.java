package oOOO0O0O.oO0Oo0oo;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState;
import com.pdf.read.view.pdfreader.pdfviewer.editor.fragment.search.MasterDocsFragment;
import oOOO0O0O.oO000oO0.Wja3o2vx62;
import oOOO0O0O.oO0OO0oo.C7771BsUTWEAMAI;

/* renamed from: oOOO0O0O.oO0Oo0oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7937Wja3o2vx62 extends AnimatorListenerAdapter {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ SmartRefreshLayout o0000OOO;

    public /* synthetic */ C7937Wja3o2vx62(int i, SmartRefreshLayout smartRefreshLayout, boolean z) {
        this.o0000OO0 = i;
        this.o0000OOO = smartRefreshLayout;
        this.o0000OO = z;
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                if (animator == null || animator.getDuration() != 0) {
                    this.o0000OOO.setStateDirectLoading(this.o0000OO);
                    return;
                }
                return;
            default:
                if (animator == null || animator.getDuration() != 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout = this.o0000OOO;
                    smartRefreshLayout.o00 = currentTimeMillis;
                    smartRefreshLayout.OooOO0(RefreshState.Refreshing);
                    Wja3o2vx62 wja3o2vx62 = smartRefreshLayout.o000o00O;
                    if (wja3o2vx62 == null) {
                        smartRefreshLayout.o000ooo0.postDelayed(new C7939eyd3OXAZgV(smartRefreshLayout, 0, Boolean.FALSE), (long) IronSourceError.ERROR_CAPPING_VALIDATION_FAILED);
                    } else if (this.o0000OO) {
                        MasterDocsFragment.eyd3OXAZgV(wja3o2vx62.o0000OO, smartRefreshLayout);
                    }
                    C7771BsUTWEAMAI bsUTWEAMAI = smartRefreshLayout.o000oo;
                    if (bsUTWEAMAI != null) {
                        int i = smartRefreshLayout.o000o0Oo;
                        bsUTWEAMAI.Wja3o2vx62(smartRefreshLayout, i, (int) (smartRefreshLayout.o000oo00 * ((float) i)));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
