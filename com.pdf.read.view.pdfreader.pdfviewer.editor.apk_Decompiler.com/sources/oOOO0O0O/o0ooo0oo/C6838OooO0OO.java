package oOOO0O0O.o0ooo0oo;

import com.itextpdf.xmp.XMPException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0O0o0.HISPj7KHQ7;
import oOOO0O0O.o0oooO0.C6851Wja3o2vx62;
import oOOO0O0O.o0oooO0.C6852eyd3OXAZgV;
import okhttp3.HttpUrl;

/* renamed from: oOOO0O0O.o0ooo0oo.OooO0OO  reason: case insensitive filesystem */
public final class C6838OooO0OO implements Comparable {
    private boolean alias;
    private List children = null;
    private boolean hasAliases;
    private boolean hasValueChild;
    private boolean implicit;
    private String name;
    private C6852eyd3OXAZgV options;
    private C6838OooO0OO parent;
    private List qualifier = null;
    private String value;

    public C6838OooO0OO(String str, String str2, C6852eyd3OXAZgV eyd3oxazgv) {
        this.name = str;
        this.value = str2;
        this.options = eyd3oxazgv;
    }

    public static C6838OooO0OO BsUTWEAMAI(String str, List list) {
        if (list == null) {
            return null;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C6838OooO0OO oooO0OO = (C6838OooO0OO) it2.next();
            if (oooO0OO.name.equals(str)) {
                return oooO0OO;
            }
        }
        return null;
    }

    public final void DxDJysLV5r(String str) {
        if (!HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str) && BsUTWEAMAI(str, SJowARcXwM()) != null) {
            throw new XMPException(OooOOO0.OooO00o("Duplicate property or field node '", str, "'"), 203);
        }
    }

    public final void HISPj7KHQ7(int i, C6838OooO0OO oooO0OO) {
        DxDJysLV5r(oooO0OO.name);
        oooO0OO.parent = this;
        SJowARcXwM().add(i - 1, oooO0OO);
    }

    public final String OooO() {
        return this.value;
    }

    public final boolean OooO00o() {
        return this.hasAliases;
    }

    public final boolean OooO0O0() {
        return this.hasValueChild;
    }

    public final String OooO0OO() {
        return this.name;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o0oooO0.eyd3OXAZgV, oOOO0O0O.o0oooO0.Wja3o2vx62] */
    public final C6852eyd3OXAZgV OooO0Oo() {
        if (this.options == null) {
            this.options = new C6851Wja3o2vx62();
        }
        return this.options;
    }

    public final List OooO0o() {
        if (this.qualifier == null) {
            this.qualifier = new ArrayList(0);
        }
        return this.qualifier;
    }

    public final C6838OooO0OO OooO0o0() {
        return this.parent;
    }

    public final C6838OooO0OO OooO0oO(int i) {
        return (C6838OooO0OO) OooO0o().get(i - 1);
    }

    public final int OooO0oo() {
        List list = this.qualifier;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final boolean OooOO0() {
        List list = this.children;
        return list != null && list.size() > 0;
    }

    public final boolean OooOO0O() {
        List list = this.qualifier;
        return list != null && list.size() > 0;
    }

    public final boolean OooOO0o() {
        return this.alias;
    }

    public final Iterator OooOOO() {
        return this.children != null ? SJowARcXwM().iterator() : Collections.EMPTY_LIST.listIterator();
    }

    public final boolean OooOOO0() {
        return this.implicit;
    }

    public final Iterator OooOOOO() {
        return this.qualifier != null ? new HISPj7KHQ7(OooO0o().iterator(), 1) : Collections.EMPTY_LIST.iterator();
    }

    public final void OooOOOo(int i) {
        SJowARcXwM().remove(i - 1);
        if (this.children.isEmpty()) {
            this.children = null;
        }
    }

    public final void OooOOo() {
        this.children = null;
    }

    public final void OooOOo0(C6838OooO0OO oooO0OO) {
        SJowARcXwM().remove(oooO0OO);
        if (this.children.isEmpty()) {
            this.children = null;
        }
    }

    public final void OooOOoo(C6838OooO0OO oooO0OO) {
        C6852eyd3OXAZgV OooO0Oo = OooO0Oo();
        if ("xml:lang".equals(oooO0OO.name)) {
            OooO0Oo.cWbN6pumKk(64, false);
        } else if ("rdf:type".equals(oooO0OO.name)) {
            OooO0Oo.cWbN6pumKk(128, false);
        }
        OooO0o().remove(oooO0OO);
        if (this.qualifier.isEmpty()) {
            OooO0Oo.cWbN6pumKk(16, false);
            this.qualifier = null;
        }
    }

    public final void OooOo(boolean z) {
        this.hasValueChild = z;
    }

    public final void OooOo0(int i, C6838OooO0OO oooO0OO) {
        oooO0OO.parent = this;
        SJowARcXwM().set(i - 1, oooO0OO);
    }

    public final void OooOo00() {
        C6852eyd3OXAZgV OooO0Oo = OooO0Oo();
        OooO0Oo.cWbN6pumKk(16, false);
        OooO0Oo.cWbN6pumKk(64, false);
        OooO0Oo.cWbN6pumKk(128, false);
        this.qualifier = null;
    }

    public final void OooOo0O(boolean z) {
        this.alias = z;
    }

    public final void OooOo0o(boolean z) {
        this.hasAliases = z;
    }

    public final void OooOoO(String str) {
        this.name = str;
    }

    public final void OooOoO0(boolean z) {
        this.implicit = z;
    }

    public final void OooOoOO(C6852eyd3OXAZgV eyd3oxazgv) {
        this.options = eyd3oxazgv;
    }

    public final void OooOoo() {
        if (OooOO0O()) {
            C6838OooO0OO[] oooO0OOArr = (C6838OooO0OO[]) OooO0o().toArray(new C6838OooO0OO[OooO0oo()]);
            int i = 0;
            while (oooO0OOArr.length > i && ("xml:lang".equals(oooO0OOArr[i].name) || "rdf:type".equals(oooO0OOArr[i].name))) {
                oooO0OOArr[i].OooOoo();
                i++;
            }
            Arrays.sort(oooO0OOArr, i, oooO0OOArr.length);
            ListIterator listIterator = this.qualifier.listIterator();
            for (int i2 = 0; i2 < oooO0OOArr.length; i2++) {
                listIterator.next();
                listIterator.set(oooO0OOArr[i2]);
                oooO0OOArr[i2].OooOoo();
            }
        }
        if (OooOO0()) {
            if (!OooO0Oo().DxDJysLV5r(512)) {
                Collections.sort(this.children);
            }
            Iterator OooOOO = OooOOO();
            while (OooOOO.hasNext()) {
                ((C6838OooO0OO) OooOOO.next()).OooOoo();
            }
        }
    }

    public final void OooOoo0(String str) {
        this.value = str;
    }

    public final int OyIbF7L6XB() {
        List list = this.children;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final C6838OooO0OO R7N8DF4OVS(String str) {
        return BsUTWEAMAI(str, this.qualifier);
    }

    public final List SJowARcXwM() {
        if (this.children == null) {
            this.children = new ArrayList(0);
        }
        return this.children;
    }

    public final void Wja3o2vx62(C6838OooO0OO oooO0OO) {
        DxDJysLV5r(oooO0OO.name);
        oooO0OO.parent = this;
        SJowARcXwM().add(oooO0OO);
    }

    public final C6838OooO0OO cWbN6pumKk(int i) {
        return (C6838OooO0OO) SJowARcXwM().get(i - 1);
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [oOOO0O0O.o0oooO0.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r0v4, types: [oOOO0O0O.o0oooO0.Wja3o2vx62] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object clone() {
        /*
            r4 = this;
            oOOO0O0O.o0oooO0.eyd3OXAZgV r0 = new oOOO0O0O.o0oooO0.eyd3OXAZgV     // Catch:{ XMPException -> 0x000e }
            oOOO0O0O.o0oooO0.eyd3OXAZgV r1 = r4.OooO0Oo()     // Catch:{ XMPException -> 0x000e }
            int r1 = r1.BsUTWEAMAI()     // Catch:{ XMPException -> 0x000e }
            r0.<init>(r1)     // Catch:{ XMPException -> 0x000e }
            goto L_0x0013
        L_0x000e:
            oOOO0O0O.o0oooO0.eyd3OXAZgV r0 = new oOOO0O0O.o0oooO0.eyd3OXAZgV
            r0.<init>()
        L_0x0013:
            oOOO0O0O.o0ooo0oo.OooO0OO r1 = new oOOO0O0O.o0ooo0oo.OooO0OO
            java.lang.String r2 = r4.name
            java.lang.String r3 = r4.value
            r1.<init>(r2, r3, r0)
            java.util.Iterator r0 = r4.OooOOO()     // Catch:{ XMPException -> 0x0050 }
        L_0x0020:
            boolean r2 = r0.hasNext()     // Catch:{ XMPException -> 0x0050 }
            if (r2 == 0) goto L_0x0036
            java.lang.Object r2 = r0.next()     // Catch:{ XMPException -> 0x0050 }
            oOOO0O0O.o0ooo0oo.OooO0OO r2 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r2     // Catch:{ XMPException -> 0x0050 }
            java.lang.Object r2 = r2.clone()     // Catch:{ XMPException -> 0x0050 }
            oOOO0O0O.o0ooo0oo.OooO0OO r2 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r2     // Catch:{ XMPException -> 0x0050 }
            r1.Wja3o2vx62(r2)     // Catch:{ XMPException -> 0x0050 }
            goto L_0x0020
        L_0x0036:
            java.util.Iterator r0 = r4.OooOOOO()     // Catch:{ XMPException -> 0x0050 }
        L_0x003a:
            boolean r2 = r0.hasNext()     // Catch:{ XMPException -> 0x0050 }
            if (r2 == 0) goto L_0x0050
            java.lang.Object r2 = r0.next()     // Catch:{ XMPException -> 0x0050 }
            oOOO0O0O.o0ooo0oo.OooO0OO r2 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r2     // Catch:{ XMPException -> 0x0050 }
            java.lang.Object r2 = r2.clone()     // Catch:{ XMPException -> 0x0050 }
            oOOO0O0O.o0ooo0oo.OooO0OO r2 = (oOOO0O0O.o0ooo0oo.C6838OooO0OO) r2     // Catch:{ XMPException -> 0x0050 }
            r1.eyd3OXAZgV(r2)     // Catch:{ XMPException -> 0x0050 }
            goto L_0x003a
        L_0x0050:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooo0oo.C6838OooO0OO.clone():java.lang.Object");
    }

    public final int compareTo(Object obj) {
        return OooO0Oo().DxDJysLV5r(Integer.MIN_VALUE) ? this.value.compareTo(((C6838OooO0OO) obj).value) : this.name.compareTo(((C6838OooO0OO) obj).name);
    }

    public final void eyd3OXAZgV(C6838OooO0OO oooO0OO) {
        String str = oooO0OO.name;
        if (HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(str) || BsUTWEAMAI(str, this.qualifier) == null) {
            oooO0OO.parent = this;
            oooO0OO.OooO0Oo().cWbN6pumKk(32, true);
            OooO0Oo().cWbN6pumKk(16, true);
            if ("xml:lang".equals(oooO0OO.name)) {
                this.options.cWbN6pumKk(64, true);
                OooO0o().add(0, oooO0OO);
            } else if ("rdf:type".equals(oooO0OO.name)) {
                this.options.cWbN6pumKk(128, true);
                OooO0o().add(this.options.DxDJysLV5r(64) ? 1 : 0, oooO0OO);
            } else {
                OooO0o().add(oooO0OO);
            }
        } else {
            throw new XMPException(OooOOO0.OooO00o("Duplicate '", str, "' qualifier"), 203);
        }
    }
}
