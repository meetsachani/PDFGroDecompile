package oOOO0O0O.oO0Oo0oo;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState;
import oOOO0O0O.ooOOOOoo.C9951HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0Oo0oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7939eyd3OXAZgV implements Runnable {
    public final /* synthetic */ int o0000OO;
    public int o0000OO0 = 0;
    public final /* synthetic */ Boolean o0000OOO;
    public final /* synthetic */ boolean o0000OOo = true;
    public final /* synthetic */ SmartRefreshLayout o0000Oo0;

    public C7939eyd3OXAZgV(SmartRefreshLayout smartRefreshLayout, int i, Boolean bool) {
        this.o0000Oo0 = smartRefreshLayout;
        this.o0000OO = i;
        this.o0000OOO = bool;
    }

    public final void run() {
        int i = this.o0000OO0;
        C9951HISPj7KHQ7 hISPj7KHQ7 = null;
        SmartRefreshLayout smartRefreshLayout = this.o0000Oo0;
        if (i == 0) {
            RefreshState refreshState = smartRefreshLayout.o000oooO;
            RefreshState refreshState2 = RefreshState.None;
            Boolean bool = this.o0000OOO;
            if (refreshState == refreshState2 && smartRefreshLayout.o000oooo == RefreshState.Refreshing) {
                smartRefreshLayout.o000oooo = refreshState2;
            } else {
                ValueAnimator valueAnimator = smartRefreshLayout.o00O00O;
                if (valueAnimator != null && refreshState.isHeader && (refreshState.isDragging || refreshState == RefreshState.RefreshReleased)) {
                    valueAnimator.setDuration(0);
                    smartRefreshLayout.o00O00O.cancel();
                    smartRefreshLayout.o00O00O = null;
                    if (smartRefreshLayout.o000ooo.OooO0oo(0) == null) {
                        smartRefreshLayout.OooOO0(refreshState2);
                    } else {
                        smartRefreshLayout.OooOO0(RefreshState.PullDownCanceled);
                    }
                } else if (!(refreshState != RefreshState.Refreshing || smartRefreshLayout.o000oo == null || smartRefreshLayout.o000ooO == null)) {
                    this.o0000OO0 = i + 1;
                    smartRefreshLayout.o000ooo0.postDelayed(this, (long) this.o0000OO);
                    smartRefreshLayout.OooOO0(RefreshState.RefreshFinish);
                    if (bool == Boolean.FALSE) {
                        smartRefreshLayout.OooOO0o(false);
                    }
                }
            }
            if (bool == Boolean.TRUE) {
                smartRefreshLayout.OooOO0o(true);
                return;
            }
            return;
        }
        int BsUTWEAMAI = smartRefreshLayout.o000oo.BsUTWEAMAI(smartRefreshLayout, this.o0000OOo);
        if (BsUTWEAMAI < Integer.MAX_VALUE) {
            if (smartRefreshLayout.o0000ooO || smartRefreshLayout.oooo00o) {
                long currentTimeMillis = System.currentTimeMillis();
                if (smartRefreshLayout.o0000ooO) {
                    float f = smartRefreshLayout.o0000o;
                    smartRefreshLayout.o0000o0O = f;
                    smartRefreshLayout.o0000OOo = 0;
                    smartRefreshLayout.o0000ooO = false;
                    long j = currentTimeMillis;
                    C7939eyd3OXAZgV.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, j, 0, smartRefreshLayout.o0000o0o, (f + ((float) smartRefreshLayout.o0000OO)) - ((float) (smartRefreshLayout.o0000OO0 * 2)), 0));
                    C7939eyd3OXAZgV.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, j, 2, smartRefreshLayout.o0000o0o, smartRefreshLayout.o0000o + ((float) smartRefreshLayout.o0000OO), 0));
                }
                if (smartRefreshLayout.oooo00o) {
                    smartRefreshLayout.o000o00o = 0;
                    C7939eyd3OXAZgV.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout.o0000o0o, smartRefreshLayout.o0000o, 0));
                    smartRefreshLayout.oooo00o = false;
                    smartRefreshLayout.o0000OOo = 0;
                }
            }
            int i2 = smartRefreshLayout.o0000OO;
            if (i2 > 0) {
                ValueAnimator OooO0Oo = smartRefreshLayout.OooO0Oo(0, BsUTWEAMAI, smartRefreshLayout.o000OO0O, smartRefreshLayout.o0000Oo);
                if (smartRefreshLayout.o000Oo) {
                    hISPj7KHQ7 = smartRefreshLayout.o000ooO.eyd3OXAZgV(smartRefreshLayout.o0000OO);
                }
                if (OooO0Oo != null && hISPj7KHQ7 != null) {
                    OooO0Oo.addUpdateListener(hISPj7KHQ7);
                }
            } else if (i2 < 0) {
                smartRefreshLayout.OooO0Oo(0, BsUTWEAMAI, smartRefreshLayout.o000OO0O, smartRefreshLayout.o0000Oo);
            } else {
                smartRefreshLayout.o000ooo.OooOO0O(0, false);
                smartRefreshLayout.o000ooo.OooOOo0(RefreshState.None);
            }
        }
    }
}
