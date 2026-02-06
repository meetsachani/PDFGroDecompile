package com.bytedance.sdk.openadsdk.Xfp.vDE;

import android.view.View;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.core.model.feP;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public abstract class vDE {
    private final Integer Da;
    private final AtomicLong EM;
    protected final AtomicBoolean Eq;
    protected WeakReference<View> Is;
    private volatile boolean VH = false;
    private final int bTR;
    private final AtomicBoolean eV;
    private final eV.Is rJU;
    protected feP vDE;

    public vDE(Integer num, View view, feP fep, int i, eV.Is is) {
        this.Da = num;
        this.bTR = i;
        this.vDE = fep;
        this.rJU = is;
        Is(view);
        this.Eq = new AtomicBoolean(false);
        this.EM = new AtomicLong(-1);
        this.eV = new AtomicBoolean(false);
    }

    public static vDE Is(boolean z, Integer num, View view, feP fep, eV.Is is) {
        return z ? new Da(num, view, fep, is) : new Eq(num, view, fep, is);
    }

    public void Da() {
        this.EM.set(-1);
    }

    public void EM() {
        if (this.eV.compareAndSet(false, true)) {
            EM.Is(this.vDE, eV(), this.rJU);
        }
    }

    public abstract boolean Eq();

    public Integer PLq() {
        return this.Da;
    }

    public boolean VH() {
        return this.eV.get();
    }

    public void bTR() {
        if (!VH()) {
            if (!this.Eq.get()) {
                Da();
            } else if (!this.EM.compareAndSet(-1, System.currentTimeMillis()) && System.currentTimeMillis() - this.EM.get() >= ((long) this.bTR)) {
                EM();
            }
        }
    }

    public boolean eAq() {
        return this.Eq.get();
    }

    public Is eV() {
        WeakReference<View> weakReference = this.Is;
        if (weakReference == null) {
            return new Is(-1, -1, -1.0f);
        }
        View view = weakReference.get();
        return view == null ? new Is(0, 0, 0.0f) : new Is(view.getWidth(), view.getHeight(), view.getAlpha());
    }

    public void nO() {
        this.VH = true;
        bTR.vDE(this);
    }

    public abstract int rJU();

    public int vDE() {
        if (VH()) {
            return 1;
        }
        WeakReference<View> weakReference = this.Is;
        View view = weakReference != null ? weakReference.get() : null;
        if (view == null || this.VH) {
            return 3;
        }
        if (!PLq().equals(view.getTag(33554433))) {
            nO();
            eV.vDE(PLq());
            return 3;
        } else if (!PLq().equals(view.getTag(33554433)) || !Eq()) {
            return 2;
        } else {
            return 1;
        }
    }

    public abstract void vDE(int i);

    public void vZ() {
        this.Eq.set(false);
        Da();
    }

    public void Is() {
        if (this.Eq.compareAndSet(false, true)) {
            bTR.Is(this);
        }
    }

    public void Is(int i) {
        if (i == 4) {
            Is();
        } else if (i == 8) {
            vZ();
        } else if (i == 9) {
            EM();
        } else {
            vDE(i);
        }
    }

    public void Is(View view) {
        if (view != null) {
            view.setTag(33554433, PLq());
        }
        this.Is = new WeakReference<>(view);
    }
}
