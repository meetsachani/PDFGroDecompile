package oOOO0O0O.oO0Oo0oo;

import android.view.animation.AnimationUtils;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO000Oo.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0Oo0oo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7933BsUTWEAMAI implements Runnable {
    public final int o0000OO;
    public int o0000OO0 = 0;
    public long o0000OOO;
    public float o0000OOo = 0.0f;
    public final /* synthetic */ SmartRefreshLayout o0000Oo;
    public float o0000Oo0;

    public C7933BsUTWEAMAI(SmartRefreshLayout smartRefreshLayout, float f, int i) {
        this.o0000Oo = smartRefreshLayout;
        this.o0000Oo0 = f;
        this.o0000OO = i;
        this.o0000OOO = AnimationUtils.currentAnimationTimeMillis();
        smartRefreshLayout.o000ooo0.postDelayed(this, (long) 10);
        int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        C3471R7N8DF4OVS r7n8df4ovs = smartRefreshLayout.o000ooo;
        if (i2 > 0) {
            r7n8df4ovs.OooOOo0(RefreshState.PullDownToRefresh);
        } else {
            r7n8df4ovs.OooOOo0(RefreshState.PullUpToLoad);
        }
    }

    public final void run() {
        SmartRefreshLayout smartRefreshLayout = this.o0000Oo;
        if (smartRefreshLayout.o00O00 == this && !smartRefreshLayout.o000oooO.isFinishing) {
            int abs = Math.abs(smartRefreshLayout.o0000OO);
            int i = this.o0000OO;
            if (abs < Math.abs(i)) {
                double d = (double) this.o0000Oo0;
                int i2 = this.o0000OO0 + 1;
                this.o0000OO0 = i2;
                this.o0000Oo0 = (float) (Math.pow(0.949999988079071d, (double) (i2 * 2)) * d);
            } else if (i != 0) {
                double d2 = (double) this.o0000Oo0;
                int i3 = this.o0000OO0 + 1;
                this.o0000OO0 = i3;
                this.o0000Oo0 = (float) (Math.pow(0.44999998807907104d, (double) (i3 * 2)) * d2);
            } else {
                double d3 = (double) this.o0000Oo0;
                int i4 = this.o0000OO0 + 1;
                this.o0000OO0 = i4;
                this.o0000Oo0 = (float) (Math.pow(0.8500000238418579d, (double) (i4 * 2)) * d3);
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f = this.o0000Oo0 * ((((float) (currentAnimationTimeMillis - this.o0000OOO)) * 1.0f) / 1000.0f);
            if (Math.abs(f) >= 1.0f) {
                this.o0000OOO = currentAnimationTimeMillis;
                float f2 = this.o0000OOo + f;
                this.o0000OOo = f2;
                smartRefreshLayout.OooO(f2);
                smartRefreshLayout.o000ooo0.postDelayed(this, (long) 10);
                return;
            }
            RefreshState refreshState = smartRefreshLayout.o000oooo;
            boolean z = refreshState.isDragging;
            if (z && refreshState.isHeader) {
                smartRefreshLayout.o000ooo.OooOOo0(RefreshState.PullDownCanceled);
            } else if (z && refreshState.isFooter) {
                smartRefreshLayout.o000ooo.OooOOo0(RefreshState.PullUpCanceled);
            }
            smartRefreshLayout.o00O00 = null;
            if (Math.abs(smartRefreshLayout.o0000OO) >= Math.abs(i)) {
                smartRefreshLayout.OooO0Oo(i, 0, smartRefreshLayout.o000OO0O, Math.min(Math.max((int) HISPj7KHQ7.SJowARcXwM(Math.abs(smartRefreshLayout.o0000OO - i)), 30), 100) * 10);
            }
        }
    }
}
