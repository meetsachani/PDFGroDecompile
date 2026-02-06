package com.bytedance.adsdk.ugeno.yoga;

import com.bytedance.adsdk.ugeno.yoga.Is.Is;
import java.util.ArrayList;
import java.util.List;

@Is
public abstract class YogaNodeJNIBase extends nO implements Cloneable {
    private bTR EM;
    private List<YogaNodeJNIBase> Eq;
    protected long Is;
    @Is
    private float[] arr;
    private boolean bTR;
    private vDE eV;
    @Is
    private int mLayoutDirection;
    private Object rJU;
    private YogaNodeJNIBase vDE;

    private YogaNodeJNIBase(long j) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.bTR = true;
        if (j != 0) {
            this.Is = j;
            return;
        }
        throw new IllegalStateException("Failed to allocate native memory");
    }

    @Is
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i) {
        List<YogaNodeJNIBase> list = this.Eq;
        if (list != null) {
            list.remove(i);
            this.Eq.add(i, yogaNodeJNIBase);
            yogaNodeJNIBase.vDE = this;
            return yogaNodeJNIBase.Is;
        }
        throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
    }

    public void Da(float f) {
        YogaNative.jni_YGNodeStyleSetMinWidthJNI(this.Is, f);
    }

    /* renamed from: EM */
    public YogaNodeJNIBase vDE(int i) {
        List<YogaNodeJNIBase> list = this.Eq;
        if (list != null) {
            YogaNodeJNIBase remove = list.remove(i);
            remove.vDE = null;
            YogaNative.jni_YGNodeRemoveChildJNI(this.Is, remove.Is);
            return remove;
        }
        throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
    }

    /* renamed from: Eq */
    public YogaNodeJNIBase Is(int i) {
        List<YogaNodeJNIBase> list = this.Eq;
        if (list != null) {
            return list.get(i);
        }
        throw new IllegalStateException("YogaNode does not have children");
    }

    /* renamed from: PLq */
    public YogaNodeJNIBase vDE() {
        return this.vDE;
    }

    public void VH(float f) {
        YogaNative.jni_YGNodeStyleSetMinHeightJNI(this.Is, f);
    }

    public void bTR(float f) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.Is, f);
    }

    @Is
    public final float baseline(float f, float f2) {
        return this.eV.Is(this, f, f2);
    }

    public void eAq(float f) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.Is, f);
    }

    public void eV(float f) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.Is, f);
    }

    @Is
    public final long measure(float f, int i, float f2, int i2) {
        if (eAq()) {
            return this.EM.Is(this, f, Da.Is(i), f2, Da.Is(i2));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    public void nO(float f) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.Is, f);
    }

    public void rJU(float f) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.Is, f);
    }

    public float Da() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    public int Is() {
        List<YogaNodeJNIBase> list = this.Eq;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void PLq(float f) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.Is, f);
    }

    public float VH() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }

    public float bTR() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    public boolean eAq() {
        return this.EM != null;
    }

    public void eV() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.Is);
    }

    public Object nO() {
        return this.rJU;
    }

    public float rJU() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    private void vDE(nO nOVar) {
        nO();
    }

    public void Is(nO nOVar, int i) {
        if (nOVar instanceof YogaNodeJNIBase) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) nOVar;
            if (yogaNodeJNIBase.vDE == null) {
                if (this.Eq == null) {
                    this.Eq = new ArrayList(4);
                }
                this.Eq.add(i, yogaNodeJNIBase);
                yogaNodeJNIBase.vDE = this;
                YogaNative.jni_YGNodeInsertChildJNI(this.Is, yogaNodeJNIBase.Is, i);
                return;
            }
            throw new IllegalStateException("Child already has a parent, it must be removed first.");
        }
    }

    public void Eq(Is is) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.Is, is.Is());
    }

    public void vDE(Is is) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.Is, is.Is());
    }

    public void Eq(float f) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.Is, f);
    }

    public void vDE(float f) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.Is, f);
    }

    public void EM(float f) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.Is, f);
    }

    public void Eq() {
        YogaNative.jni_YGNodeStyleSetFlexBasisAutoJNI(this.Is);
    }

    public void vDE(EM em, float f) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.Is, em.Is(), f);
    }

    public YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    public void EM() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.Is);
    }

    public void Eq(EM em, float f) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.Is, em.Is(), f);
    }

    public int Is(nO nOVar) {
        List<YogaNodeJNIBase> list = this.Eq;
        if (list == null) {
            return -1;
        }
        return list.indexOf(nOVar);
    }

    public void Is(float f, float f2) {
        vDE((nO) null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (int i = 0; i < arrayList.size(); i++) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) arrayList.get(i);
            List<YogaNodeJNIBase> list = yogaNodeJNIBase.Eq;
            if (list != null) {
                for (YogaNodeJNIBase next : list) {
                    next.vDE((nO) yogaNodeJNIBase);
                    arrayList.add(next);
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i2 = 0; i2 < yogaNodeJNIBaseArr.length; i2++) {
            jArr[i2] = yogaNodeJNIBaseArr[i2].Is;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.Is, f, f2, jArr, yogaNodeJNIBaseArr);
    }

    public void Is(Eq eq) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.Is, eq.Is());
    }

    public void Is(eV eVVar) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.Is, eVVar.Is());
    }

    public void Is(rJU rju) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.Is, rju.Is());
    }

    public void Is(Is is) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.Is, is.Is());
    }

    public void Is(vZ vZVar) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.Is, vZVar.Is());
    }

    public void Is(Bm bm) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.Is, bm.Is());
    }

    public void Is(float f) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.Is, f);
    }

    public void Is(EM em, float f) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.Is, em.Is(), f);
    }

    public void Is(bTR btr) {
        this.EM = btr;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(this.Is, btr != null);
    }

    public void Is(boolean z) {
        YogaNative.jni_YGNodeSetAlwaysFormsContainingBlockJNI(this.Is, z);
    }

    public void Is(Object obj) {
        this.rJU = obj;
    }
}
