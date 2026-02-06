package com.bytedance.adsdk.vDE.Is.vDE;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;

public abstract class Is<K, A> {
    private float Da = -1.0f;
    private boolean EM = false;
    protected com.bytedance.adsdk.vDE.bTR.vDE<A> Eq;
    final List<C0043Is> Is = new ArrayList(1);
    private float bTR = -1.0f;
    private final Eq<K> eV;
    private A rJU = null;
    protected float vDE = 0.0f;

    public static final class EM<T> implements Eq<T> {
        private float EM = -1.0f;
        private com.bytedance.adsdk.vDE.bTR.Is<T> Eq = null;
        private final List<? extends com.bytedance.adsdk.vDE.bTR.Is<T>> Is;
        private com.bytedance.adsdk.vDE.bTR.Is<T> vDE;

        public EM(List<? extends com.bytedance.adsdk.vDE.bTR.Is<T>> list) {
            this.Is = list;
            this.vDE = Eq(0.0f);
        }

        private com.bytedance.adsdk.vDE.bTR.Is<T> Eq(float f) {
            com.bytedance.adsdk.vDE.bTR.Is<T> is = (com.bytedance.adsdk.vDE.bTR.Is) C3038OoooO.OooO00o(1, this.Is);
            if (f >= is.Eq()) {
                return is;
            }
            for (int size = this.Is.size() - 2; size > 0; size--) {
                com.bytedance.adsdk.vDE.bTR.Is<T> is2 = (com.bytedance.adsdk.vDE.bTR.Is) this.Is.get(size);
                if (this.vDE != is2 && is2.Is(f)) {
                    return is2;
                }
            }
            return (com.bytedance.adsdk.vDE.bTR.Is) this.Is.get(0);
        }

        public float EM() {
            return ((com.bytedance.adsdk.vDE.bTR.Is) C3038OoooO.OooO00o(1, this.Is)).EM();
        }

        public boolean Is() {
            return false;
        }

        public com.bytedance.adsdk.vDE.bTR.Is<T> vDE() {
            return this.vDE;
        }

        public boolean Is(float f) {
            if (!this.vDE.Is(f)) {
                this.vDE = Eq(f);
                return true;
            } else if (!this.vDE.eV()) {
                return true;
            } else {
                return false;
            }
        }

        public boolean vDE(float f) {
            com.bytedance.adsdk.vDE.bTR.Is<T> is = this.Eq;
            com.bytedance.adsdk.vDE.bTR.Is<T> is2 = this.vDE;
            if (is == is2 && this.EM == f) {
                return true;
            }
            this.Eq = is2;
            this.EM = f;
            return false;
        }

        public float Eq() {
            return ((com.bytedance.adsdk.vDE.bTR.Is) this.Is.get(0)).Eq();
        }
    }

    public interface Eq<T> {
        float EM();

        float Eq();

        boolean Is();

        boolean Is(float f);

        com.bytedance.adsdk.vDE.bTR.Is<T> vDE();

        boolean vDE(float f);
    }

    /* renamed from: com.bytedance.adsdk.vDE.Is.vDE.Is$Is  reason: collision with other inner class name */
    public interface C0043Is {
        void Is();
    }

    public static final class eV<T> implements Eq<T> {
        private final com.bytedance.adsdk.vDE.bTR.Is<T> Is;
        private float vDE = -1.0f;

        public eV(List<? extends com.bytedance.adsdk.vDE.bTR.Is<T>> list) {
            this.Is = (com.bytedance.adsdk.vDE.bTR.Is) list.get(0);
        }

        public float EM() {
            return this.Is.EM();
        }

        public float Eq() {
            return this.Is.Eq();
        }

        public boolean Is() {
            return false;
        }

        public com.bytedance.adsdk.vDE.bTR.Is<T> vDE() {
            return this.Is;
        }

        public boolean Is(float f) {
            return !this.Is.eV();
        }

        public boolean vDE(float f) {
            if (this.vDE == f) {
                return true;
            }
            this.vDE = f;
            return false;
        }
    }

    public static final class vDE<T> implements Eq<T> {
        private vDE() {
        }

        public float EM() {
            return 1.0f;
        }

        public float Eq() {
            return 0.0f;
        }

        public boolean Is() {
            return true;
        }

        public com.bytedance.adsdk.vDE.bTR.Is<T> vDE() {
            throw new IllegalStateException("not implemented");
        }

        public boolean Is(float f) {
            return false;
        }

        public boolean vDE(float f) {
            throw new IllegalStateException("not implemented");
        }
    }

    public Is(List<? extends com.bytedance.adsdk.vDE.bTR.Is<K>> list) {
        this.eV = Is(list);
    }

    private float VH() {
        if (this.bTR == -1.0f) {
            this.bTR = this.eV.Eq();
        }
        return this.bTR;
    }

    public float Da() {
        return this.vDE;
    }

    public float EM() {
        if (this.EM) {
            return 0.0f;
        }
        com.bytedance.adsdk.vDE.bTR.Is Eq2 = Eq();
        if (Eq2.eV()) {
            return 0.0f;
        }
        return (this.vDE - Eq2.Eq()) / (Eq2.EM() - Eq2.Eq());
    }

    public com.bytedance.adsdk.vDE.bTR.Is<K> Eq() {
        com.bytedance.adsdk.vDE.eV.Is("BaseKeyframeAnimation#getCurrentKeyframe");
        com.bytedance.adsdk.vDE.bTR.Is<K> vDE2 = this.eV.vDE();
        com.bytedance.adsdk.vDE.eV.vDE("BaseKeyframeAnimation#getCurrentKeyframe");
        return vDE2;
    }

    public abstract A Is(com.bytedance.adsdk.vDE.bTR.Is<K> is, float f);

    public void Is() {
        this.EM = true;
    }

    public A bTR() {
        float EM2 = EM();
        if (this.Eq == null && this.eV.vDE(EM2)) {
            return this.rJU;
        }
        com.bytedance.adsdk.vDE.bTR.Is Eq2 = Eq();
        Interpolator interpolator = Eq2.EM;
        A Is2 = (interpolator == null || Eq2.eV == null) ? Is(Eq2, eV()) : Is(Eq2, EM2, interpolator.getInterpolation(EM2), Eq2.eV.getInterpolation(EM2));
        this.rJU = Is2;
        return Is2;
    }

    public float eV() {
        com.bytedance.adsdk.vDE.bTR.Is Eq2 = Eq();
        if (Eq2 == null || Eq2.eV()) {
            return 0.0f;
        }
        return Eq2.Eq.getInterpolation(EM());
    }

    public float rJU() {
        if (this.Da == -1.0f) {
            this.Da = this.eV.EM();
        }
        return this.Da;
    }

    public void vDE() {
        for (int i = 0; i < this.Is.size(); i++) {
            this.Is.get(i).Is();
        }
    }

    public void Is(C0043Is is) {
        this.Is.add(is);
    }

    public void Is(float f) {
        if (!this.eV.Is()) {
            if (f < VH()) {
                f = VH();
            } else if (f > rJU()) {
                f = rJU();
            }
            if (f != this.vDE) {
                this.vDE = f;
                if (this.eV.Is(f)) {
                    vDE();
                }
            }
        }
    }

    public A Is(com.bytedance.adsdk.vDE.bTR.Is<K> is, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    private static <T> Eq<T> Is(List<? extends com.bytedance.adsdk.vDE.bTR.Is<T>> list) {
        if (list.isEmpty()) {
            return new vDE();
        }
        if (list.size() == 1) {
            return new eV(list);
        }
        return new EM(list);
    }
}
