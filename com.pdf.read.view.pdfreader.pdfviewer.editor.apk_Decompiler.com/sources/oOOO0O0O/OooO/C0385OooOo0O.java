package oOOO0O0O.OooO;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import com.grow.pdfpro.ui.activities.ExecutingSuccessActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.MergeReorderActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000OoOo.C1467HISPj7KHQ7;
import oOOO0O0O.o00o000.C2662cWbN6pumKk;
import oOOO0O0O.o00o000.C2663eyd3OXAZgV;
import oOOO0O0O.o00o0000.OooOOO;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OoOo.OooO0o;
import oOOO0O0O.o0OoOo00.C5111OooOO0;
import oOOO0O0O.o0oOoO.C6368HISPj7KHQ7;
import oOOO0O0O.o0oOoOoo.C5642OyIbF7L6XB;
import oOOO0O0O.o0oo00o.C6462HISPj7KHQ7;
import oOOO0O0O.o0ooOOoo.C5657SJowARcXwM;
import oOOO0O0O.o0oooOo.C7032DxDJysLV5r;
import oOOO0O0O.o0oooOo.C7033HISPj7KHQ7;
import oOOO0O0O.oO000.OyIbF7L6XB;
import oOOO0O0O.oO0OOo0O.C7873Wja3o2vx62;
import oOOO0O0O.oO0Oo0oo.C7934DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooO.OooOo0O  reason: case insensitive filesystem */
public final class C0385OooOo0O extends AnimatorListenerAdapter {
    public Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0385OooOo0O() {
        this.o0000OO0 = 1;
    }

    public void onAnimationCancel(Animator animator) {
        switch (this.o0000OO0) {
            case 2:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.o0000OO;
                actionBarOverlayLayout.o0000OOO = null;
                actionBarOverlayLayout.o0000OO = false;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    public void onAnimationEnd(Animator animator) {
        RCCommonDetailsModel eyd3OXAZgV;
        RefreshState refreshState;
        RefreshState refreshState2;
        switch (this.o0000OO0) {
            case 0:
                ((C0387OooOoO) this.o0000OO).OooOooO();
                animator.removeListener(this);
                return;
            case 1:
                ((View) this.o0000OO).setLayerType(0, (Paint) null);
                animator.removeListener(this);
                return;
            case 2:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.o0000OO;
                actionBarOverlayLayout.o0000OOO = null;
                actionBarOverlayLayout.o0000OO = false;
                return;
            case 3:
                C2662cWbN6pumKk cwbn6pumkk = (C2662cWbN6pumKk) this.o0000OO;
                ArrayList arrayList = new ArrayList(cwbn6pumkk.o0000OOO);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((C2663eyd3OXAZgV) arrayList.get(i)).HISPj7KHQ7(cwbn6pumkk);
                }
                return;
            case 4:
                ((OooOOO) this.o0000OO).OooO0Oo();
                animator.removeListener(this);
                return;
            case 5:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.o0000OO;
                bottomSheetBehavior.OoooOO0(5);
                WeakReference weakReference = bottomSheetBehavior.o0000oO0;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) bottomSheetBehavior.o0000oO0.get()).requestLayout();
                    return;
                }
                return;
            case 7:
                C5111OooOO0 oooOO0 = (C5111OooOO0) this.o0000OO;
                if (oooOO0.HISPj7KHQ7 == animator) {
                    oooOO0.HISPj7KHQ7 = null;
                    return;
                }
                return;
            case 8:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.o0000OO;
                sideSheetBehavior.OooOooO(5);
                if (sideSheetBehavior.viewRef != null && sideSheetBehavior.viewRef.get() != null) {
                    ((View) sideSheetBehavior.viewRef.get()).requestLayout();
                    return;
                }
                return;
            case 9:
                ((ExpandableTransformationBehavior) this.o0000OO).currentAnimation = null;
                return;
            case 10:
                C5642OyIbF7L6XB oyIbF7L6XB = (C5642OyIbF7L6XB) this.o0000OO;
                oyIbF7L6XB.OooO0oo();
                oyIbF7L6XB.fadeInAnim.start();
                return;
            case 11:
                C8255OooO0o0.OooOOO0(animator, "animation");
                PreferenceHolder preferenceHolder = PreferenceHolder.INSTANCE;
                ExecutingSuccessActivity executingSuccessActivity = (ExecutingSuccessActivity) this.o0000OO;
                if (!preferenceHolder.getIsRated(executingSuccessActivity)) {
                    int i2 = ExecutingSuccessActivity.o0000OOO;
                    if (!executingSuccessActivity.isFinishing() && !executingSuccessActivity.isDestroyed() && !preferenceHolder.getIsRated(executingSuccessActivity) && (eyd3OXAZgV = eyd3OXAZgV.eyd3OXAZgV()) != null && eyd3OXAZgV.getSuccessRates()) {
                        HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_rateus_dialog_show, executingSuccessActivity));
                        String packageName = executingSuccessActivity.getPackageName();
                        C8255OooO0o0.OooOO0o(packageName, "getPackageName(...)");
                        OyIbF7L6XB oyIbF7L6XB2 = new OyIbF7L6XB(executingSuccessActivity, packageName, new C6368HISPj7KHQ7(5), new C6462HISPj7KHQ7(executingSuccessActivity, 0), (DxDJysLV5r) null);
                        if (!oyIbF7L6XB2.isShowing()) {
                            oyIbF7L6XB2.show();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((HideBottomViewOnScrollBehavior) this.o0000OO).currentAnimator = null;
                return;
            case 13:
                C5657SJowARcXwM sJowARcXwM = (C5657SJowARcXwM) this.o0000OO;
                sJowARcXwM.HISPj7KHQ7.setTranslationY(0.0f);
                sJowARcXwM.cWbN6pumKk(0.0f);
                return;
            case 14:
                C8255OooO0o0.OooOOO0(animator, "animation");
                super.onAnimationEnd(animator);
                int i3 = MergeReorderActivity.o0000OOO;
                MergeReorderActivity mergeReorderActivity = (MergeReorderActivity) this.o0000OO;
                mergeReorderActivity.OooO0o().BsUTWEAMAI.setVisibility(8);
                if (C7032DxDJysLV5r.instance == null) {
                    C7032DxDJysLV5r.instance = new C7032DxDJysLV5r(mergeReorderActivity);
                }
                C7032DxDJysLV5r HISPj7KHQ7 = C7032DxDJysLV5r.instance;
                C8255OooO0o0.OooOO0(HISPj7KHQ7);
                HISPj7KHQ7.DxDJysLV5r(C7033HISPj7KHQ7.Wja3o2vx62());
                return;
            case 15:
                C8255OooO0o0.OooOOO0(animator, "animation");
                C7873Wja3o2vx62 wja3o2vx62 = (C7873Wja3o2vx62) this.o0000OO;
                wja3o2vx62.OooOOo(0.0f);
                wja3o2vx62.OooO0O0().invalidate();
                return;
            case 16:
                if (animator == null || animator.getDuration() != 0) {
                    SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.o0000OO;
                    smartRefreshLayout.o00O00O = null;
                    if (smartRefreshLayout.o0000OO != 0 || (refreshState = smartRefreshLayout.o000oooO) == (refreshState2 = RefreshState.None) || refreshState.isOpening || refreshState.isDragging) {
                        RefreshState refreshState3 = smartRefreshLayout.o000oooO;
                        if (refreshState3 != smartRefreshLayout.o000oooo) {
                            smartRefreshLayout.setViceState(refreshState3);
                            return;
                        }
                        return;
                    }
                    smartRefreshLayout.OooOO0(refreshState2);
                    return;
                }
                return;
            case 17:
                if (animator == null || animator.getDuration() != 0) {
                    C1467HISPj7KHQ7 hISPj7KHQ7 = (C1467HISPj7KHQ7) this.o0000OO;
                    C7934DxDJysLV5r dxDJysLV5r = (C7934DxDJysLV5r) hISPj7KHQ7.o0000OOO;
                    SmartRefreshLayout smartRefreshLayout2 = dxDJysLV5r.o0000Oo0;
                    smartRefreshLayout2.o00oOoo = false;
                    if (dxDJysLV5r.o0000OOO) {
                        smartRefreshLayout2.OooOO0o(true);
                    }
                    SmartRefreshLayout smartRefreshLayout3 = ((C7934DxDJysLV5r) hISPj7KHQ7.o0000OOO).o0000Oo0;
                    if (smartRefreshLayout3.o000oooO == RefreshState.LoadFinish) {
                        smartRefreshLayout3.OooOO0(RefreshState.None);
                        return;
                    }
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                return;
        }
    }

    public void onAnimationRepeat(Animator animator) {
        switch (this.o0000OO0) {
            case 6:
                super.onAnimationRepeat(animator);
                OooO0o oooO0o = (OooO0o) this.o0000OO;
                oooO0o.newIndicatorColorIndex = (oooO0o.newIndicatorColorIndex + 1) % oooO0o.baseSpec.eyd3OXAZgV.length;
                oooO0o.dirtyColors = true;
                return;
            default:
                super.onAnimationRepeat(animator);
                return;
        }
    }

    public void onAnimationStart(Animator animator) {
        switch (this.o0000OO0) {
            case 1:
                ((View) this.o0000OO).setLayerType(2, (Paint) null);
                return;
            case 3:
                C2662cWbN6pumKk cwbn6pumkk = (C2662cWbN6pumKk) this.o0000OO;
                ArrayList arrayList = new ArrayList(cwbn6pumkk.o0000OOO);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ((C2663eyd3OXAZgV) arrayList.get(i)).Wja3o2vx62(cwbn6pumkk);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public /* synthetic */ C0385OooOo0O(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }
}
