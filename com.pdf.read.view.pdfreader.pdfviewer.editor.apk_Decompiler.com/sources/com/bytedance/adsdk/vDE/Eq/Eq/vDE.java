package com.bytedance.adsdk.vDE.Eq.Eq;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.LongSparseArray;
import com.bytedance.adsdk.vDE.Eq.Eq.eV;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.bTR;
import com.bytedance.adsdk.vDE.rJU.rJU;
import java.util.ArrayList;
import java.util.List;

public class vDE extends Is {
    private final List<Is> Da = new ArrayList();
    private final Paint PLq = new Paint();
    private final RectF VH = new RectF();
    private Is<Float, Float> bTR;
    private boolean eAq = true;
    private final RectF nO = new RectF();

    /* renamed from: com.bytedance.adsdk.vDE.Eq.Eq.vDE$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Is;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.bytedance.adsdk.vDE.Eq.Eq.eV$vDE[] r0 = com.bytedance.adsdk.vDE.Eq.Eq.eV.vDE.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Is = r0
                com.bytedance.adsdk.vDE.Eq.Eq.eV$vDE r1 = com.bytedance.adsdk.vDE.Eq.Eq.eV.vDE.ADD     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x001d }
                com.bytedance.adsdk.vDE.Eq.Eq.eV$vDE r1 = com.bytedance.adsdk.vDE.Eq.Eq.eV.vDE.INVERT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.Eq.Eq.vDE.AnonymousClass1.<clinit>():void");
        }
    }

    public vDE(VH vh, eV eVVar, List<eV> list, bTR btr, Context context) {
        super(vh, eVVar);
        int i;
        Is is;
        eV.vDE eAq2;
        int i2;
        com.bytedance.adsdk.vDE.Eq.Is.vDE feP = eVVar.feP();
        if (feP != null) {
            Is<Float, Float> Is = feP.Is();
            this.bTR = Is;
            Is((Is<?, ?>) Is);
            this.bTR.Is((Is.C0043Is) this);
        } else {
            this.bTR = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(btr.vZ().size());
        int size = list.size() - 1;
        Is is2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            eV eVVar2 = list.get(size);
            Is Is2 = Is.Is(this, eVVar2, vh, btr, context);
            if (Is2 != null) {
                longSparseArray.put(Is2.vDE().eV(), Is2);
                if (is2 != null) {
                    is2.Is(Is2);
                    is2 = null;
                } else {
                    this.Da.add(0, Is2);
                    if (!(eVVar2 == null || (eAq2 = eVVar2.eAq()) == null || ((i2 = AnonymousClass1.Is[eAq2.ordinal()]) != 1 && i2 != 2))) {
                        is2 = Is2;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            Is is3 = (Is) longSparseArray.get(longSparseArray.keyAt(i));
            if (!(is3 == null || (is = (Is) longSparseArray.get(is3.vDE().vZ())) == null)) {
                is3.vDE(is);
            }
        }
    }

    public void Is(boolean z) {
        super.Is(z);
        for (Is Is : this.Da) {
            Is.Is(z);
        }
    }

    public List<Is> eAq() {
        return this.Da;
    }

    public void vDE(boolean z) {
        this.eAq = z;
    }

    public void vDE(Canvas canvas, Matrix matrix, int i) {
        super.vDE(canvas, matrix, i);
        com.bytedance.adsdk.vDE.eV.Is("CompositionLayer#draw");
        this.nO.set(0.0f, 0.0f, this.Eq.Da(), this.Eq.VH());
        matrix.mapRect(this.nO);
        boolean z = this.vDE.VH() && this.Da.size() > 1 && i != 255;
        if (z) {
            this.PLq.setAlpha(i);
            rJU.Is(canvas, this.nO, this.PLq);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.Da.size() - 1; size >= 0; size--) {
            if (((this.eAq || !"__container".equals(this.Eq.rJU())) && !this.nO.isEmpty()) ? canvas.clipRect(this.nO) : true) {
                this.Da.get(size).Is(canvas, matrix, i);
            }
        }
        canvas.restore();
        com.bytedance.adsdk.vDE.eV.vDE("CompositionLayer#draw");
    }

    public void Is(RectF rectF, Matrix matrix, boolean z) {
        super.Is(rectF, matrix, z);
        for (int size = this.Da.size() - 1; size >= 0; size--) {
            this.VH.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.Da.get(size).Is(this.VH, this.Is, true);
            rectF.union(this.VH);
        }
    }

    public void Is(float f) {
        super.Is(f);
        if (this.bTR != null) {
            f = ((this.Eq.Is().eAq() * this.bTR.bTR().floatValue()) - this.Eq.Is().rJU()) / (this.vDE.SSI().uQ() + 0.01f);
        }
        if (this.bTR == null) {
            f -= this.Eq.Eq();
        }
        if (this.Eq.vDE() != 0.0f && !"__container".equals(this.Eq.rJU())) {
            f /= this.Eq.vDE();
        }
        for (int size = this.Da.size() - 1; size >= 0; size--) {
            this.Da.get(size).Is(f);
        }
    }
}
