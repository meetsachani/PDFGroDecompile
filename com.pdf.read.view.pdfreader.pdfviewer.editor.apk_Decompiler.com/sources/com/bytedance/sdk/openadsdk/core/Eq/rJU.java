package com.bytedance.sdk.openadsdk.core.Eq;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.by;
import com.bytedance.sdk.openadsdk.utils.jT;

public class rJU extends com.bytedance.adsdk.ugeno.rJU.Is<View> implements zN.Is {
    private vDE Da;
    /* access modifiers changed from: private */
    public final Handler EM = new zN(Bm.vDE().getLooper(), this);
    private final ViewTreeObserver.OnScrollChangedListener PLq = new ViewTreeObserver.OnScrollChangedListener() {
        public void onScrollChanged() {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (elapsedRealtime - rJU.this.eV > 500) {
                long unused = rJU.this.eV = elapsedRealtime;
                rJU.this.EM.sendEmptyMessageDelayed(1, 500);
            }
        }
    };
    /* access modifiers changed from: private */
    public Is VH;
    /* access modifiers changed from: private */
    public boolean bTR = true;
    /* access modifiers changed from: private */
    public long eV;
    private final Runnable nO = new Runnable() {
        public void run() {
            if (rJU.this.VH != null) {
                rJU.this.VH.Is(rJU.this.bTR);
            }
        }
    };
    private boolean rJU = true;

    public interface Is {
        void Is(boolean z);
    }

    public interface vDE {
        void Is(boolean z);
    }

    public rJU(Context context) {
        super(context);
    }

    private void bTR() {
        boolean Is2 = by.Is(this, 50, -1, false);
        this.bTR = Is2;
        if (Is2 != this.rJU) {
            this.rJU = Is2;
            jT.Is(this.nO);
        }
    }

    public View nO(int i) {
        return (View) this.Is.get(i);
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.PLq);
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnScrollChangedListener(this.PLq);
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        vDE vde = this.Da;
        if (vde != null) {
            vde.Is(z);
        }
    }

    public void setSwiperVisibleChangeListener(Is is) {
        this.VH = is;
    }

    public void setSwiperWindowFocusChangedListener(vDE vde) {
        this.Da = vde;
    }

    public void Is(Message message) {
        if (message.what == 1) {
            bTR();
        }
    }
}
