package oOOO0O0O.oO0oooOO;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oO0.OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooOO0  reason: case insensitive filesystem */
public abstract class C8777OooOO0 extends C8768OooO {
    @NotNull
    private final C8768OooO delegate;

    public C8777OooOO0(C8768OooO oooO) {
        C8255OooO0o0.OooOOO0(oooO, "delegate");
        this.delegate = oooO;
    }

    public final void BsUTWEAMAI(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "path");
        this.delegate.BsUTWEAMAI(oooOo);
    }

    public final void DxDJysLV5r(C8787OooOo oooOo) {
        this.delegate.DxDJysLV5r(oooOo);
    }

    public final C8797OooOooO HISPj7KHQ7(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "file");
        return this.delegate.HISPj7KHQ7(oooOo);
    }

    public final C8776OooO0oo OooO0O0(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "path");
        C8776OooO0oo OooO0O0 = this.delegate.OooO0O0(oooOo);
        if (OooO0O0 == null) {
            return null;
        }
        if (OooO0O0.DxDJysLV5r() == null) {
            return OooO0O0;
        }
        C8787OooOo DxDJysLV5r = OooO0O0.DxDJysLV5r();
        C8255OooO0o0.OooOOO0(DxDJysLV5r, "path");
        return C8776OooO0oo.HISPj7KHQ7(OooO0O0, DxDJysLV5r);
    }

    public final C8775OooO0oO OooO0OO(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "file");
        return this.delegate.OooO0OO(oooOo);
    }

    public final C8775OooO0oO OooO0Oo(C8787OooOo oooOo) {
        return this.delegate.OooO0Oo(oooOo);
    }

    public final Oooo000 OooO0o(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "file");
        return this.delegate.OooO0o(oooOo);
    }

    public C8797OooOooO OooO0o0(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "file");
        return this.delegate.OooO0o0(oooOo);
    }

    public final List OyIbF7L6XB(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "dir");
        List<C8787OooOo> OyIbF7L6XB = this.delegate.OyIbF7L6XB(oooOo);
        if (OyIbF7L6XB == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C8787OooOo oooOo2 : OyIbF7L6XB) {
            C8255OooO0o0.OooOOO0(oooOo2, "path");
            arrayList.add(oooOo2);
        }
        OooOOOO.o0ooOOo(arrayList);
        return arrayList;
    }

    public final List SJowARcXwM(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "dir");
        ArrayList arrayList = new ArrayList();
        for (C8787OooOo oooOo2 : this.delegate.SJowARcXwM(oooOo)) {
            C8255OooO0o0.OooOOO0(oooOo2, "path");
            arrayList.add(oooOo2);
        }
        OooOOOO.o0ooOOo(arrayList);
        return arrayList;
    }

    public final void Wja3o2vx62(C8787OooOo oooOo, C8787OooOo oooOo2) {
        C8255OooO0o0.OooOOO0(oooOo, "source");
        C8255OooO0o0.OooOOO0(oooOo2, "target");
        this.delegate.Wja3o2vx62(oooOo, oooOo2);
    }

    public final String toString() {
        return C8256OooO0oO.Wja3o2vx62(getClass()).getSimpleName() + '(' + this.delegate + ')';
    }
}
