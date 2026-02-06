package oOOO0O0O.o00oo00O;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oo0o0.C3301SJowARcXwM;

/* renamed from: oOOO0O0O.o00oo00O.OooO0o0  reason: case insensitive filesystem */
public final class C3248OooO0o0 implements OooO0o, OooO0O0 {
    private final Path firstPath = new Path();
    private final C3301SJowARcXwM mergePaths;
    private final String name;
    private final Path path = new Path();
    private final List<OooO0o> pathContents = new ArrayList();
    private final Path remainderPath = new Path();

    public C3248OooO0o0(C3301SJowARcXwM sJowARcXwM) {
        this.name = sJowARcXwM.eyd3OXAZgV();
        this.mergePaths = sJowARcXwM;
    }

    public final void HISPj7KHQ7(Path.Op op) {
        this.remainderPath.reset();
        this.firstPath.reset();
        for (int size = this.pathContents.size() - 1; size >= 1; size--) {
            OooO0o oooO0o = this.pathContents.get(size);
            if (oooO0o instanceof BsUTWEAMAI) {
                BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) oooO0o;
                List SJowARcXwM = bsUTWEAMAI.SJowARcXwM();
                for (int size2 = SJowARcXwM.size() - 1; size2 >= 0; size2--) {
                    Path path2 = ((OooO0o) SJowARcXwM.get(size2)).getPath();
                    path2.transform(bsUTWEAMAI.OyIbF7L6XB());
                    this.remainderPath.addPath(path2);
                }
            } else {
                this.remainderPath.addPath(oooO0o.getPath());
            }
        }
        OooO0o oooO0o2 = this.pathContents.get(0);
        if (oooO0o2 instanceof BsUTWEAMAI) {
            BsUTWEAMAI bsUTWEAMAI2 = (BsUTWEAMAI) oooO0o2;
            List SJowARcXwM2 = bsUTWEAMAI2.SJowARcXwM();
            for (int i = 0; i < SJowARcXwM2.size(); i++) {
                Path path3 = ((OooO0o) SJowARcXwM2.get(i)).getPath();
                path3.transform(bsUTWEAMAI2.OyIbF7L6XB());
                this.firstPath.addPath(path3);
            }
        } else {
            this.firstPath.set(oooO0o2.getPath());
        }
        this.path.op(this.firstPath, this.remainderPath, op);
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP:0: B:0:0x0000->B:3:0x000a, LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void R7N8DF4OVS(java.util.ListIterator r3) {
        /*
            r2 = this;
        L_0x0000:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L_0x000d
            java.lang.Object r0 = r3.previous()
            if (r0 == r2) goto L_0x000d
            goto L_0x0000
        L_0x000d:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L_0x0028
            java.lang.Object r0 = r3.previous()
            oOOO0O0O.o00oo00O.DxDJysLV5r r0 = (oOOO0O0O.o00oo00O.C3245DxDJysLV5r) r0
            boolean r1 = r0 instanceof oOOO0O0O.o00oo00O.OooO0o
            if (r1 == 0) goto L_0x000d
            java.util.List<oOOO0O0O.o00oo00O.OooO0o> r1 = r2.pathContents
            oOOO0O0O.o00oo00O.OooO0o r0 = (oOOO0O0O.o00oo00O.OooO0o) r0
            r1.add(r0)
            r3.remove()
            goto L_0x000d
        L_0x0028:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oo00O.C3248OooO0o0.R7N8DF4OVS(java.util.ListIterator):void");
    }

    public final void Wja3o2vx62(List list, List list2) {
        for (int i = 0; i < this.pathContents.size(); i++) {
            this.pathContents.get(i).Wja3o2vx62(list, list2);
        }
    }

    public final Path getPath() {
        this.path.reset();
        if (this.mergePaths.DxDJysLV5r()) {
            return this.path;
        }
        int i = C3247OooO0Oo.HISPj7KHQ7[this.mergePaths.Wja3o2vx62().ordinal()];
        if (i == 1) {
            for (int i2 = 0; i2 < this.pathContents.size(); i2++) {
                this.path.addPath(this.pathContents.get(i2).getPath());
            }
        } else if (i == 2) {
            HISPj7KHQ7(Path.Op.UNION);
        } else if (i == 3) {
            HISPj7KHQ7(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            HISPj7KHQ7(Path.Op.INTERSECT);
        } else if (i == 5) {
            HISPj7KHQ7(Path.Op.XOR);
        }
        return this.path;
    }
}
