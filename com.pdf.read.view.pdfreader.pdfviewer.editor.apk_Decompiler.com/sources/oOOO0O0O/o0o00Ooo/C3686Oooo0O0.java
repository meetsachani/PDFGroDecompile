package oOOO0O0O.o0O00Ooo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o000OooO.C1502DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00Ooo.Oooo0O0  reason: case insensitive filesystem */
public final class C3686Oooo0O0 implements C3681OooOooO {
    private final C1502DxDJysLV5r exceptionListPool;
    private final List<C3681OooOooO> modelLoaders;

    public C3686Oooo0O0(ArrayList arrayList, C1502DxDJysLV5r dxDJysLV5r) {
        this.modelLoaders = arrayList;
        this.exceptionListPool = dxDJysLV5r;
    }

    public final boolean HISPj7KHQ7(Object obj) {
        for (C3681OooOooO HISPj7KHQ7 : this.modelLoaders) {
            if (HISPj7KHQ7.HISPj7KHQ7(obj)) {
                return true;
            }
        }
        return false;
    }

    public final C3679OooOoo Wja3o2vx62(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        C3679OooOoo Wja3o2vx62;
        int size = this.modelLoaders.size();
        ArrayList arrayList = new ArrayList(size);
        C4724BsUTWEAMAI bsUTWEAMAI = null;
        for (int i3 = 0; i3 < size; i3++) {
            C3681OooOooO oooOooO = this.modelLoaders.get(i3);
            if (oooOooO.HISPj7KHQ7(obj) && (Wja3o2vx62 = oooOooO.Wja3o2vx62(obj, i, i2, sJowARcXwM)) != null) {
                arrayList.add(Wja3o2vx62.eyd3OXAZgV);
                bsUTWEAMAI = Wja3o2vx62.HISPj7KHQ7;
            }
        }
        if (arrayList.isEmpty() || bsUTWEAMAI == null) {
            return null;
        }
        return new C3679OooOoo(bsUTWEAMAI, new Oooo0(arrayList, this.exceptionListPool));
    }

    public final String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.modelLoaders.toArray()) + '}';
    }
}
