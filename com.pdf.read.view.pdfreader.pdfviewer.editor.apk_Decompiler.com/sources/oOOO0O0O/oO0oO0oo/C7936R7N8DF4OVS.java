package oOOO0O0O.oO0Oo0oo;

import android.view.View;
import android.view.animation.AnimationUtils;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout;
import oOOO0O0O.oO000Oo.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0Oo0oo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C7936R7N8DF4OVS implements Runnable {
    public float o0000OO;
    public int o0000OO0;
    public long o0000OOO = 0;
    public long o0000OOo = AnimationUtils.currentAnimationTimeMillis();
    public final /* synthetic */ SmartRefreshLayout o0000Oo0;

    public C7936R7N8DF4OVS(SmartRefreshLayout smartRefreshLayout, float f) {
        this.o0000Oo0 = smartRefreshLayout;
        this.o0000OO = f;
        this.o0000OO0 = smartRefreshLayout.o0000OO;
    }

    public final void run() {
        SmartRefreshLayout smartRefreshLayout = this.o0000Oo0;
        if (smartRefreshLayout.o00O00 == this && !smartRefreshLayout.o000oooO.isFinishing) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float pow = (float) (Math.pow((double) 0.98f, (double) (((float) (currentAnimationTimeMillis - this.o0000OOO)) / (1000.0f / ((float) 10)))) * ((double) this.o0000OO));
            this.o0000OO = pow;
            float f = ((((float) (currentAnimationTimeMillis - this.o0000OOo)) * 1.0f) / 1000.0f) * pow;
            if (Math.abs(f) > 1.0f) {
                this.o0000OOo = currentAnimationTimeMillis;
                int i = (int) (((float) this.o0000OO0) + f);
                this.o0000OO0 = i;
                if (smartRefreshLayout.o0000OO * i > 0) {
                    smartRefreshLayout.o000ooo.OooOO0O(i, true);
                    smartRefreshLayout.o000ooo0.postDelayed(this, (long) 10);
                    return;
                }
                smartRefreshLayout.o00O00 = null;
                smartRefreshLayout.o000ooo.OooOO0O(0, true);
                View view = smartRefreshLayout.o000ooO.o0000OOO;
                int i2 = (int) (-this.o0000OO);
                int i3 = HISPj7KHQ7.HISPj7KHQ7;
                if (view instanceof ScrollView) {
                    ((ScrollView) view).fling(i2);
                } else if (view instanceof AbsListView) {
                    ((AbsListView) view).fling(i2);
                } else if (view instanceof WebView) {
                    ((WebView) view).flingScroll(0, i2);
                } else if (view instanceof NestedScrollView) {
                    ((NestedScrollView) view).OooO0OO(i2);
                } else if (view instanceof RecyclerView) {
                    ((RecyclerView) view).fling(0, i2);
                }
                if (smartRefreshLayout.o00oOoo && f > 0.0f) {
                    smartRefreshLayout.o00oOoo = false;
                    return;
                }
                return;
            }
            smartRefreshLayout.o00O00 = null;
        }
    }
}
