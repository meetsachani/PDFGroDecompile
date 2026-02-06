package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import java.util.concurrent.atomic.AtomicBoolean;

public class VH implements Bm, Runnable {
    private boolean Da;
    private long EM;
    private final Handler Eq;
    private View Is;
    private final AtomicBoolean VH = new AtomicBoolean(false);
    private final Is bTR;
    private long eV;
    private boolean rJU;
    private final Activity vDE;

    public interface Is {
        View Is();

        void vDE();
    }

    private VH(Activity activity, int i, Is is) {
        this.bTR = is;
        this.vDE = activity;
        this.Eq = new Handler(Looper.getMainLooper());
        this.EM = (long) i;
        this.Is = EM();
    }

    private View EM() {
        Is is = this.bTR;
        if (is != null) {
            return is.Is();
        }
        return null;
    }

    public static Bm Is(Activity activity, Is is) {
        int uiI = vZ.eC().uiI();
        if (uiI < 0) {
            return new Bm() {
                public void Eq() {
                }

                public void Is() {
                }

                public void vDE() {
                }

                public void Is(long j) {
                }
            };
        }
        return new VH(activity, Math.min(uiI, 50) * 1000, is);
    }

    private void bTR() {
        ViewParent parent = this.Is.getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.indexOfChild(this.Is) != viewGroup.getChildCount() - 1) {
                this.Is.bringToFront();
            }
        }
    }

    private void eV() {
        this.Da = false;
        this.eV = SystemClock.elapsedRealtime();
        Handler handler = this.Eq;
        if (handler != null) {
            handler.postDelayed(this, this.EM);
        }
    }

    private void rJU() {
        Activity activity;
        View childAt;
        if (!this.rJU && (activity = this.vDE) != null && !activity.isFinishing() && !this.vDE.isDestroyed()) {
            if (this.Is == null) {
                this.Is = EM();
            }
            View view = this.Is;
            if (view != null) {
                if (vDE(view)) {
                    Is(this.Is);
                    View view2 = this.Is;
                    if ((view2 instanceof ViewGroup) && ((ViewGroup) view2).getChildCount() > 0 && (childAt = ((ViewGroup) this.Is).getChildAt(0)) != null && vDE(childAt)) {
                        Is(childAt);
                    }
                    Is is = this.bTR;
                    if (is != null) {
                        is.vDE();
                    }
                }
                bTR();
            }
            this.rJU = true;
        }
    }

    public void Eq() {
        if (!this.rJU) {
            this.rJU = true;
            Handler handler = this.Eq;
            if (handler != null) {
                try {
                    handler.removeCallbacks(this);
                } catch (Throwable th) {
                    ySz.Eq(th.getMessage(), new Object[0]);
                }
            }
        }
    }

    public void run() {
        rJU();
    }

    public void vDE() {
        if (this.eV > 0 && !this.rJU) {
            if (!this.Da) {
                this.EM -= SystemClock.elapsedRealtime() - this.eV;
            }
            this.Da = true;
            if (this.EM <= 0) {
                rJU();
                return;
            }
            Handler handler = this.Eq;
            if (handler != null) {
                try {
                    handler.removeCallbacks(this);
                } catch (Throwable th) {
                    ySz.Eq(th.getMessage(), new Object[0]);
                }
            }
        }
    }

    public void Is(long j) {
        if (this.VH.compareAndSet(false, true)) {
            if (j < 0) {
                j = 0;
            }
            this.EM += j;
            eV();
        }
    }

    public void Is() {
        if (this.eV != 0 && this.Da) {
            eV();
        }
    }

    private void Is(View view) {
        view.setVisibility(0);
        view.setAlpha(1.0f);
    }

    private boolean vDE(View view) {
        if (view == null) {
            return true;
        }
        boolean isShown = view.isShown();
        float alpha = view.getAlpha();
        if (!isShown || ((double) alpha) <= 0.9d) {
            return true;
        }
        return false;
    }
}
