package oOOO0O0O.o0000o0O;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000o0O.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1305Wja3o2vx62 {
    private final List<C1298HISPj7KHQ7> annotations = new ArrayList();
    private final List<C1298HISPj7KHQ7> paragraphStyles = new ArrayList();
    private final List<C1298HISPj7KHQ7> spanStyles = new ArrayList();
    private final List<C1298HISPj7KHQ7> styleStack = new ArrayList();
    private final StringBuilder text = new StringBuilder(16);

    public C1305Wja3o2vx62(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "text");
        Wja3o2vx62(dxDJysLV5r);
    }

    public final void HISPj7KHQ7(C1302OooO0oo oooO0oo, int i, int i2) {
        C8255OooO0o0.OooOOO0(oooO0oo, "style");
        this.spanStyles.add(new C1298HISPj7KHQ7(oooO0oo, i, i2));
    }

    public final void Wja3o2vx62(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "text");
        int length = this.text.length();
        this.text.append(dxDJysLV5r.BsUTWEAMAI());
        List eyd3OXAZgV = dxDJysLV5r.eyd3OXAZgV();
        int size = eyd3OXAZgV.size();
        for (int i = 0; i < size; i++) {
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) eyd3OXAZgV.get(i);
            HISPj7KHQ7((C1302OooO0oo) eyd3oxazgv.BsUTWEAMAI(), eyd3oxazgv.R7N8DF4OVS() + length, eyd3oxazgv.DxDJysLV5r() + length);
        }
        List Wja3o2vx62 = dxDJysLV5r.Wja3o2vx62();
        int size2 = Wja3o2vx62.size();
        for (int i2 = 0; i2 < size2; i2++) {
            eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) Wja3o2vx62.get(i2);
            OooO0O0 oooO0O0 = (OooO0O0) eyd3oxazgv2.BsUTWEAMAI();
            C8255OooO0o0.OooOOO0(oooO0O0, "style");
            this.paragraphStyles.add(new C1298HISPj7KHQ7(oooO0O0, eyd3oxazgv2.R7N8DF4OVS() + length, eyd3oxazgv2.DxDJysLV5r() + length));
        }
        List HISPj7KHQ7 = dxDJysLV5r.HISPj7KHQ7();
        int size3 = HISPj7KHQ7.size();
        for (int i3 = 0; i3 < size3; i3++) {
            eyd3OXAZgV eyd3oxazgv3 = (eyd3OXAZgV) HISPj7KHQ7.get(i3);
            this.annotations.add(new C1298HISPj7KHQ7(eyd3oxazgv3.cWbN6pumKk(), eyd3oxazgv3.R7N8DF4OVS() + length, eyd3oxazgv3.DxDJysLV5r() + length, eyd3oxazgv3.BsUTWEAMAI()));
        }
    }

    public final DxDJysLV5r eyd3OXAZgV() {
        String sb = this.text.toString();
        C8255OooO0o0.OooOO0o(sb, "text.toString()");
        List<C1298HISPj7KHQ7> list = this.spanStyles;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(list.get(i).HISPj7KHQ7(this.text.length()));
        }
        List<C1298HISPj7KHQ7> list2 = this.paragraphStyles;
        ArrayList arrayList2 = new ArrayList(list2.size());
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            arrayList2.add(list2.get(i2).HISPj7KHQ7(this.text.length()));
        }
        List<C1298HISPj7KHQ7> list3 = this.annotations;
        ArrayList arrayList3 = new ArrayList(list3.size());
        int size3 = list3.size();
        for (int i3 = 0; i3 < size3; i3++) {
            arrayList3.add(list3.get(i3).HISPj7KHQ7(this.text.length()));
        }
        return new DxDJysLV5r(sb, arrayList, arrayList2, arrayList3);
    }
}
