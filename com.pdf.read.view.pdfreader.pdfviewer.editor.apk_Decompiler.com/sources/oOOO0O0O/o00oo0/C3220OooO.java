package oOOO0O0O.o00oo0;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oo00O.OooOO0O;
import oOOO0O0O.o00oo0o0.C3296OooO0Oo;
import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00oo0.OooO  reason: case insensitive filesystem */
public final class C3220OooO extends C3217BsUTWEAMAI {
    private List<OooOO0O> shapeModifiers;
    private final Path tempPath = new Path();
    private final C3296OooO0Oo tempShapeData = new C3296OooO0Oo();
    private Path valueCallbackEndPath;
    private Path valueCallbackStartPath;

    public C3220OooO(List list) {
        super(list);
    }

    public final boolean OooO0Oo() {
        List<OooOO0O> list = this.shapeModifiers;
        return list != null && !list.isEmpty();
    }

    public final void OooO0o0(ArrayList arrayList) {
        this.shapeModifiers = arrayList;
    }

    public final Object cWbN6pumKk(C3312HISPj7KHQ7 hISPj7KHQ7, float f) {
        C3296OooO0Oo oooO0Oo = (C3296OooO0Oo) hISPj7KHQ7.HISPj7KHQ7;
        C3296OooO0Oo oooO0Oo2 = (C3296OooO0Oo) hISPj7KHQ7.Wja3o2vx62;
        this.tempShapeData.eyd3OXAZgV(oooO0Oo, oooO0Oo2 == null ? oooO0Oo : oooO0Oo2, f);
        C3296OooO0Oo oooO0Oo3 = this.tempShapeData;
        List<OooOO0O> list = this.shapeModifiers;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                oooO0Oo3 = this.shapeModifiers.get(size).SJowARcXwM(oooO0Oo3);
            }
        }
        C3321OyIbF7L6XB.BsUTWEAMAI(oooO0Oo3, this.tempPath);
        if (this.eyd3OXAZgV == null) {
            return this.tempPath;
        }
        if (this.valueCallbackStartPath == null) {
            this.valueCallbackStartPath = new Path();
            this.valueCallbackEndPath = new Path();
        }
        C3321OyIbF7L6XB.BsUTWEAMAI(oooO0Oo, this.valueCallbackStartPath);
        if (oooO0Oo2 != null) {
            C3321OyIbF7L6XB.BsUTWEAMAI(oooO0Oo2, this.valueCallbackEndPath);
        }
        C3314eyd3OXAZgV eyd3oxazgv = this.eyd3OXAZgV;
        float floatValue = hISPj7KHQ7.cWbN6pumKk.floatValue();
        Path path = this.valueCallbackStartPath;
        return (Path) eyd3oxazgv.Wja3o2vx62(hISPj7KHQ7.R7N8DF4OVS, floatValue, path, oooO0Oo2 == null ? path : this.valueCallbackEndPath, f, BsUTWEAMAI(), this.Wja3o2vx62);
    }
}
