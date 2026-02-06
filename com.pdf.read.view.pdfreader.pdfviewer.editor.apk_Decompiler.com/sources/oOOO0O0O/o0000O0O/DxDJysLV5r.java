package oOOO0O0O.o0000o0O;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r implements CharSequence {
    private final List<eyd3OXAZgV> annotations;
    private final List<eyd3OXAZgV> paragraphStyles;
    private final List<eyd3OXAZgV> spanStyles;
    private final String text;

    public DxDJysLV5r(String str, List list, List list2, List list3) {
        C8255OooO0o0.OooOOO0(str, "text");
        C8255OooO0o0.OooOOO0(list3, "annotations");
        this.text = str;
        this.spanStyles = list;
        this.paragraphStyles = list2;
        this.annotations = list3;
        int size = list2.size();
        int i = -1;
        int i2 = 0;
        while (i2 < size) {
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) list2.get(i2);
            if (eyd3oxazgv.R7N8DF4OVS() < i) {
                throw new IllegalArgumentException("ParagraphStyle should not overlap".toString());
            } else if (eyd3oxazgv.DxDJysLV5r() <= this.text.length()) {
                i = eyd3oxazgv.DxDJysLV5r();
                i2++;
            } else {
                throw new IllegalArgumentException(("ParagraphStyle range [" + eyd3oxazgv.R7N8DF4OVS() + ", " + eyd3oxazgv.DxDJysLV5r() + ") is out of boundary").toString());
            }
        }
    }

    public final String BsUTWEAMAI() {
        return this.text;
    }

    public final ArrayList DxDJysLV5r(int i) {
        List<eyd3OXAZgV> list = this.annotations;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            eyd3OXAZgV eyd3oxazgv = list.get(i2);
            eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
            if ((eyd3oxazgv2.BsUTWEAMAI() instanceof String) && "androidx.compose.foundation.text.inlineContent".equals(eyd3oxazgv2.cWbN6pumKk()) && BsUTWEAMAI.eyd3OXAZgV(0, i, eyd3oxazgv2.R7N8DF4OVS(), eyd3oxazgv2.DxDJysLV5r())) {
                arrayList.add(eyd3oxazgv);
            }
        }
        return arrayList;
    }

    public final List HISPj7KHQ7() {
        return this.annotations;
    }

    public final ArrayList R7N8DF4OVS(int i) {
        List<eyd3OXAZgV> list = this.annotations;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            eyd3OXAZgV eyd3oxazgv = list.get(i2);
            eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
            if ((eyd3oxazgv2.BsUTWEAMAI() instanceof C1304OooOOOo) && BsUTWEAMAI.eyd3OXAZgV(0, i, eyd3oxazgv2.R7N8DF4OVS(), eyd3oxazgv2.DxDJysLV5r())) {
                arrayList.add(eyd3oxazgv);
            }
        }
        return arrayList;
    }

    /* renamed from: SJowARcXwM */
    public final DxDJysLV5r subSequence(int i, int i2) {
        if (i > i2) {
            throw new IllegalArgumentException(("start (" + i + ") should be less or equal to end (" + i2 + ')').toString());
        } else if (i == 0 && i2 == this.text.length()) {
            return this;
        } else {
            String substring = this.text.substring(i, i2);
            C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return new DxDJysLV5r(substring, BsUTWEAMAI.HISPj7KHQ7(i, i2, this.spanStyles), BsUTWEAMAI.HISPj7KHQ7(i, i2, this.paragraphStyles), BsUTWEAMAI.HISPj7KHQ7(i, i2, this.annotations));
        }
    }

    public final List Wja3o2vx62() {
        return this.paragraphStyles;
    }

    public final DxDJysLV5r cWbN6pumKk(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "other");
        C1305Wja3o2vx62 wja3o2vx62 = new C1305Wja3o2vx62(this);
        wja3o2vx62.Wja3o2vx62(dxDJysLV5r);
        return wja3o2vx62.eyd3OXAZgV();
    }

    public final char charAt(int i) {
        return this.text.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DxDJysLV5r)) {
            return false;
        }
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) obj;
        return C8255OooO0o0.OooO0o(this.text, dxDJysLV5r.text) && C8255OooO0o0.OooO0o(this.spanStyles, dxDJysLV5r.spanStyles) && C8255OooO0o0.OooO0o(this.paragraphStyles, dxDJysLV5r.paragraphStyles) && C8255OooO0o0.OooO0o(this.annotations, dxDJysLV5r.annotations);
    }

    public final List eyd3OXAZgV() {
        return this.spanStyles;
    }

    public final int hashCode() {
        return this.annotations.hashCode() + C0810OooO0o.BsUTWEAMAI(C0810OooO0o.BsUTWEAMAI(this.text.hashCode() * 31, 31, this.spanStyles), 31, this.paragraphStyles);
    }

    public final int length() {
        return this.text.length();
    }

    public final String toString() {
        return this.text;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public DxDJysLV5r(java.lang.String r2, java.util.List r3, int r4) {
        /*
            r1 = this;
            r4 = r4 & 2
            if (r4 == 0) goto L_0x0006
            kotlin.collections.EmptyList r3 = kotlin.collections.EmptyList.INSTANCE
        L_0x0006:
            kotlin.collections.EmptyList r4 = kotlin.collections.EmptyList.INSTANCE
            java.lang.String r0 = "text"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.lang.String r0 = "spanStyles"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            java.lang.String r0 = "paragraphStyles"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            r1.<init>(r2, r3, r4, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0000o0O.DxDJysLV5r.<init>(java.lang.String, java.util.List, int):void");
    }
}
