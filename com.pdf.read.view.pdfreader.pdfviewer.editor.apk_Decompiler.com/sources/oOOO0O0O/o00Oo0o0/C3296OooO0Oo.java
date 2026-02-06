package oOOO0O0O.o00oo0o0;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oo0O.C3256HISPj7KHQ7;
import oOOO0O0O.o00ooO00.C3316DxDJysLV5r;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00oo0o0.OooO0Oo  reason: case insensitive filesystem */
public final class C3296OooO0Oo {
    private boolean closed;
    private final List<C3256HISPj7KHQ7> curves;
    private PointF initialPoint;

    public C3296OooO0Oo(PointF pointF, boolean z, List list) {
        this.initialPoint = pointF;
        this.closed = z;
        this.curves = new ArrayList(list);
    }

    public final void BsUTWEAMAI(boolean z) {
        this.closed = z;
    }

    public final boolean DxDJysLV5r() {
        return this.closed;
    }

    public final List HISPj7KHQ7() {
        return this.curves;
    }

    public final void R7N8DF4OVS(float f, float f2) {
        if (this.initialPoint == null) {
            this.initialPoint = new PointF();
        }
        this.initialPoint.set(f, f2);
    }

    public final PointF Wja3o2vx62() {
        return this.initialPoint;
    }

    public final void eyd3OXAZgV(C3296OooO0Oo oooO0Oo, C3296OooO0Oo oooO0Oo2, float f) {
        if (this.initialPoint == null) {
            this.initialPoint = new PointF();
        }
        this.closed = oooO0Oo.closed || oooO0Oo2.closed;
        if (oooO0Oo.curves.size() != oooO0Oo2.curves.size()) {
            C3316DxDJysLV5r.eyd3OXAZgV("Curves must have the same number of control points. Shape 1: " + oooO0Oo.curves.size() + "\tShape 2: " + oooO0Oo2.curves.size());
        }
        int min = Math.min(oooO0Oo.curves.size(), oooO0Oo2.curves.size());
        if (this.curves.size() < min) {
            for (int size = this.curves.size(); size < min; size++) {
                this.curves.add(new C3256HISPj7KHQ7());
            }
        } else if (this.curves.size() > min) {
            for (int size2 = this.curves.size() - 1; size2 >= min; size2--) {
                List<C3256HISPj7KHQ7> list = this.curves;
                list.remove(list.size() - 1);
            }
        }
        PointF pointF = oooO0Oo.initialPoint;
        PointF pointF2 = oooO0Oo2.initialPoint;
        R7N8DF4OVS(C3321OyIbF7L6XB.R7N8DF4OVS(pointF.x, pointF2.x, f), C3321OyIbF7L6XB.R7N8DF4OVS(pointF.y, pointF2.y, f));
        for (int size3 = this.curves.size() - 1; size3 >= 0; size3--) {
            C3256HISPj7KHQ7 hISPj7KHQ7 = oooO0Oo.curves.get(size3);
            C3256HISPj7KHQ7 hISPj7KHQ72 = oooO0Oo2.curves.get(size3);
            PointF HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7();
            PointF Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62();
            PointF eyd3OXAZgV = hISPj7KHQ7.eyd3OXAZgV();
            PointF HISPj7KHQ72 = hISPj7KHQ72.HISPj7KHQ7();
            PointF Wja3o2vx622 = hISPj7KHQ72.Wja3o2vx62();
            PointF eyd3OXAZgV2 = hISPj7KHQ72.eyd3OXAZgV();
            this.curves.get(size3).DxDJysLV5r(C3321OyIbF7L6XB.R7N8DF4OVS(HISPj7KHQ7.x, HISPj7KHQ72.x, f), C3321OyIbF7L6XB.R7N8DF4OVS(HISPj7KHQ7.y, HISPj7KHQ72.y, f));
            this.curves.get(size3).BsUTWEAMAI(C3321OyIbF7L6XB.R7N8DF4OVS(Wja3o2vx62.x, Wja3o2vx622.x, f), C3321OyIbF7L6XB.R7N8DF4OVS(Wja3o2vx62.y, Wja3o2vx622.y, f));
            this.curves.get(size3).R7N8DF4OVS(C3321OyIbF7L6XB.R7N8DF4OVS(eyd3OXAZgV.x, eyd3OXAZgV2.x, f), C3321OyIbF7L6XB.R7N8DF4OVS(eyd3OXAZgV.y, eyd3OXAZgV2.y, f));
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShapeData{numCurves=");
        sb.append(this.curves.size());
        sb.append("closed=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.closed, '}');
    }

    public C3296OooO0Oo() {
        this.curves = new ArrayList();
    }
}
