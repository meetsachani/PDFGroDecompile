package com.bytedance.adsdk.vDE.Is.Is;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.bytedance.adsdk.vDE.Eq.Is.eAq;
import com.bytedance.adsdk.vDE.Eq.vDE.Eq;
import com.bytedance.adsdk.vDE.Is.vDE.Is;
import com.bytedance.adsdk.vDE.Is.vDE.YWK;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.bTR;
import com.bytedance.adsdk.vDE.rJU.rJU;
import java.util.ArrayList;
import java.util.List;

public class EM implements eV, vZ, Is.C0043Is {
    private final List<Eq> Da;
    private final Path EM;
    private final Matrix Eq;
    private final Paint Is;
    private YWK PLq;
    private final VH VH;
    private final boolean bTR;
    private final RectF eV;
    private List<vZ> nO;
    private final String rJU;
    private final RectF vDE;

    public EM(VH vh, com.bytedance.adsdk.vDE.Eq.Eq.Is is, com.bytedance.adsdk.vDE.Eq.vDE.YWK ywk, bTR btr) {
        this(vh, is, ywk.Is(), ywk.Eq(), Is(vh, btr, is, ywk.vDE()), Is(ywk.vDE()));
    }

    private static List<Eq> Is(VH vh, bTR btr, com.bytedance.adsdk.vDE.Eq.Eq.Is is, List<Eq> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            Eq Is2 = list.get(i).Is(vh, btr, is);
            if (Is2 != null) {
                arrayList.add(Is2);
            }
        }
        return arrayList;
    }

    private boolean eV() {
        int i = 0;
        for (int i2 = 0; i2 < this.Da.size(); i2++) {
            if ((this.Da.get(i2) instanceof eV) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    public Path EM() {
        this.Eq.reset();
        YWK ywk = this.PLq;
        if (ywk != null) {
            this.Eq.set(ywk.EM());
        }
        this.EM.reset();
        if (this.bTR) {
            return this.EM;
        }
        for (int size = this.Da.size() - 1; size >= 0; size--) {
            Eq eq = this.Da.get(size);
            if (eq instanceof vZ) {
                this.EM.addPath(((vZ) eq).EM(), this.Eq);
            }
        }
        return this.EM;
    }

    public Matrix Eq() {
        YWK ywk = this.PLq;
        if (ywk != null) {
            return ywk.EM();
        }
        this.Eq.reset();
        return this.Eq;
    }

    public List<vZ> vDE() {
        if (this.nO == null) {
            this.nO = new ArrayList();
            for (int i = 0; i < this.Da.size(); i++) {
                Eq eq = this.Da.get(i);
                if (eq instanceof vZ) {
                    this.nO.add((vZ) eq);
                }
            }
        }
        return this.nO;
    }

    public EM(VH vh, com.bytedance.adsdk.vDE.Eq.Eq.Is is, String str, boolean z, List<Eq> list, eAq eaq) {
        this.Is = new com.bytedance.adsdk.vDE.Is.Is();
        this.vDE = new RectF();
        this.Eq = new Matrix();
        this.EM = new Path();
        this.eV = new RectF();
        this.rJU = str;
        this.VH = vh;
        this.bTR = z;
        this.Da = list;
        if (eaq != null) {
            YWK nO2 = eaq.nO();
            this.PLq = nO2;
            nO2.Is(is);
            this.PLq.Is((Is.C0043Is) this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            Eq eq = list.get(size);
            if (eq instanceof nO) {
                arrayList.add((nO) eq);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((nO) arrayList.get(size2)).Is(list.listIterator(list.size()));
        }
    }

    public static eAq Is(List<Eq> list) {
        for (int i = 0; i < list.size(); i++) {
            Eq eq = list.get(i);
            if (eq instanceof eAq) {
                return (eAq) eq;
            }
        }
        return null;
    }

    public void Is() {
        this.VH.invalidateSelf();
    }

    public void Is(List<Eq> list, List<Eq> list2) {
        ArrayList arrayList = new ArrayList(this.Da.size() + list.size());
        arrayList.addAll(list);
        for (int size = this.Da.size() - 1; size >= 0; size--) {
            Eq eq = this.Da.get(size);
            eq.Is(arrayList, this.Da.subList(0, size));
            arrayList.add(eq);
        }
    }

    public void Is(Canvas canvas, Matrix matrix, int i) {
        if (!this.bTR) {
            this.Eq.set(matrix);
            YWK ywk = this.PLq;
            if (ywk != null) {
                this.Eq.preConcat(ywk.EM());
                i = (int) ((((((float) (this.PLq.Is() == null ? 100 : this.PLq.Is().bTR().intValue())) / 100.0f) * ((float) i)) / 255.0f) * 255.0f);
            }
            boolean z = this.VH.VH() && eV() && i != 255;
            if (z) {
                this.vDE.set(0.0f, 0.0f, 0.0f, 0.0f);
                Is(this.vDE, this.Eq, true);
                this.Is.setAlpha(i);
                rJU.Is(canvas, this.vDE, this.Is);
            }
            if (z) {
                i = 255;
            }
            for (int size = this.Da.size() - 1; size >= 0; size--) {
                Eq eq = this.Da.get(size);
                if (eq instanceof eV) {
                    ((eV) eq).Is(canvas, this.Eq, i);
                }
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    public void Is(RectF rectF, Matrix matrix, boolean z) {
        this.Eq.set(matrix);
        YWK ywk = this.PLq;
        if (ywk != null) {
            this.Eq.preConcat(ywk.EM());
        }
        this.eV.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.Da.size() - 1; size >= 0; size--) {
            Eq eq = this.Da.get(size);
            if (eq instanceof eV) {
                ((eV) eq).Is(this.eV, this.Eq, z);
                rectF.union(this.eV);
            }
        }
    }
}
