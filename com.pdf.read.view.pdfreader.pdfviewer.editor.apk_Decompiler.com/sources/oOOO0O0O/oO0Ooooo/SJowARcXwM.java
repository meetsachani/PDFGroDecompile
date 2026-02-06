package oOOO0O0O.oO0OOoOo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.oO00OooO.C7393HISPj7KHQ7;
import oOOO0O0O.oO00OooO.C7398eyd3OXAZgV;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9562OooO0Oo;
import oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

public abstract class SJowARcXwM implements C7398eyd3OXAZgV {
    private final C9556DxDJysLV5r dictionary;

    public SJowARcXwM(String str) {
        C9556DxDJysLV5r dxDJysLV5r = new C9556DxDJysLV5r();
        this.dictionary = dxDJysLV5r;
        dxDJysLV5r.o0000OO0(C9559OooO00o.o00OO0, str);
    }

    public static SJowARcXwM BsUTWEAMAI(C9556DxDJysLV5r dxDJysLV5r) {
        String o000000 = dxDJysLV5r.o000000(C9559OooO00o.o00OO0);
        if ("StructTreeRoot".equals(o000000)) {
            return new OyIbF7L6XB(dxDJysLV5r);
        }
        if (o000000 == null || cWbN6pumKk.o0000OO0.equals(o000000)) {
            return new cWbN6pumKk(dxDJysLV5r);
        }
        throw new IllegalArgumentException("Dictionary must not include a Type entry with a value that is neither StructTreeRoot nor StructElem.");
    }

    private C7398eyd3OXAZgV cWbN6pumKk(C9556DxDJysLV5r dxDJysLV5r) {
        String o000000 = dxDJysLV5r.o000000(C9559OooO00o.o00OO0);
        if (o000000 == null || cWbN6pumKk.o0000OO0.equals(o000000)) {
            return new cWbN6pumKk(dxDJysLV5r);
        }
        if (BsUTWEAMAI.o0000OO0.equals(o000000)) {
            return new BsUTWEAMAI(dxDJysLV5r);
        }
        if (DxDJysLV5r.o0000OO0.equals(o000000)) {
            return new DxDJysLV5r(dxDJysLV5r);
        }
        return null;
    }

    public void HISPj7KHQ7(cWbN6pumKk cwbn6pumkk) {
        eyd3OXAZgV(cwbn6pumkk);
        cwbn6pumkk.OoooOO0(this);
    }

    public String OooO00o() {
        return DxDJysLV5r().o000000(C9559OooO00o.o00OO0);
    }

    public void OooO0O0(cWbN6pumKk cwbn6pumkk, Object obj) {
        OooO0Oo(cwbn6pumkk, obj);
    }

    public void OooO0OO(C9574Wja3o2vx62 wja3o2vx62, Object obj) {
        C9559OooO00o oooO00o;
        C9574Wja3o2vx62 o000oOoO;
        if (wja3o2vx62 != null && obj != null && (o000oOoO = DxDJysLV5r().o000oOoO(oooO00o)) != null) {
            C9574Wja3o2vx62 DxDJysLV5r = obj instanceof C7398eyd3OXAZgV ? ((C7398eyd3OXAZgV) obj).DxDJysLV5r() : null;
            if (o000oOoO instanceof C9557HISPj7KHQ7) {
                C9557HISPj7KHQ7 hISPj7KHQ7 = (C9557HISPj7KHQ7) o000oOoO;
                hISPj7KHQ7.OooOOOo(hISPj7KHQ7.o00ooo(DxDJysLV5r), wja3o2vx62);
                return;
            }
            boolean equals = o000oOoO.equals(DxDJysLV5r);
            if (!equals && (o000oOoO instanceof C9562OooO0Oo)) {
                equals = ((C9562OooO0Oo) o000oOoO).Oooo00O().equals(DxDJysLV5r);
            }
            if (equals) {
                C9557HISPj7KHQ7 hISPj7KHQ72 = new C9557HISPj7KHQ7();
                hISPj7KHQ72.OooOoOO(wja3o2vx62);
                hISPj7KHQ72.OooOoOO(DxDJysLV5r);
                DxDJysLV5r().o000OO((oooO00o = C9559OooO00o.o000oo), hISPj7KHQ72);
            }
        }
    }

    public void OooO0Oo(C7398eyd3OXAZgV eyd3oxazgv, Object obj) {
        if (eyd3oxazgv != null) {
            OooO0OO(eyd3oxazgv.DxDJysLV5r(), obj);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0004, code lost:
        r1 = SJowARcXwM();
        r2 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000oo;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean OooO0o(oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62 r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 != 0) goto L_0x0004
            return r0
        L_0x0004:
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r1 = r6.DxDJysLV5r()
            oOOO0O0O.oOOoOOO0.OooO00o r2 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000oo
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r1 = r1.o000oOoO(r2)
            if (r1 != 0) goto L_0x0011
            return r0
        L_0x0011:
            boolean r3 = r1 instanceof oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7
            r4 = 1
            if (r3 == 0) goto L_0x002e
            oOOO0O0O.oOOoOOO0.HISPj7KHQ7 r1 = (oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7) r1
            boolean r7 = r1.o0O0O00(r7)
            int r3 = r1.size()
            if (r3 != r4) goto L_0x002d
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r3 = r6.DxDJysLV5r()
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r0 = r1.OoooOoO(r0)
            r3.o000OO(r2, r0)
        L_0x002d:
            return r7
        L_0x002e:
            boolean r3 = r1.equals(r7)
            if (r3 != 0) goto L_0x0042
            boolean r5 = r1 instanceof oOOO0O0O.oOOoOOO0.C9562OooO0Oo
            if (r5 == 0) goto L_0x0042
            oOOO0O0O.oOOoOOO0.OooO0Oo r1 = (oOOO0O0O.oOOoOOO0.C9562OooO0Oo) r1
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r1 = r1.Oooo00O()
            boolean r3 = r1.equals(r7)
        L_0x0042:
            if (r3 == 0) goto L_0x004c
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r7 = r6.DxDJysLV5r()
            r7.o0000oO(r2)
            return r4
        L_0x004c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0OOoOo.SJowARcXwM.OooO0o(oOOO0O0O.oOOoOOO0.Wja3o2vx62):boolean");
    }

    public boolean OooO0o0(cWbN6pumKk cwbn6pumkk) {
        boolean OooO0oO = OooO0oO(cwbn6pumkk);
        if (OooO0oO) {
            cwbn6pumkk.OoooOO0((SJowARcXwM) null);
        }
        return OooO0oO;
    }

    public boolean OooO0oO(C7398eyd3OXAZgV eyd3oxazgv) {
        if (eyd3oxazgv == null) {
            return false;
        }
        return OooO0o(eyd3oxazgv.DxDJysLV5r());
    }

    public void OooO0oo(List<Object> list) {
        DxDJysLV5r().o000OO(C9559OooO00o.o000oo, C7393HISPj7KHQ7.HISPj7KHQ7(list));
    }

    public List<Object> OyIbF7L6XB() {
        ArrayList arrayList = new ArrayList();
        C9574Wja3o2vx62 o000oOoO = DxDJysLV5r().o000oOoO(C9559OooO00o.o000oo);
        if (o000oOoO instanceof C9557HISPj7KHQ7) {
            Iterator it2 = ((C9557HISPj7KHQ7) o000oOoO).iterator();
            while (it2.hasNext()) {
                Object R7N8DF4OVS = R7N8DF4OVS((C9574Wja3o2vx62) it2.next());
                if (R7N8DF4OVS != null) {
                    arrayList.add(R7N8DF4OVS);
                }
            }
        } else {
            Object R7N8DF4OVS2 = R7N8DF4OVS(o000oOoO);
            if (R7N8DF4OVS2 != null) {
                arrayList.add(R7N8DF4OVS2);
            }
        }
        return arrayList;
    }

    public Object R7N8DF4OVS(C9574Wja3o2vx62 wja3o2vx62) {
        C9556DxDJysLV5r dxDJysLV5r;
        if (wja3o2vx62 instanceof C9556DxDJysLV5r) {
            dxDJysLV5r = (C9556DxDJysLV5r) wja3o2vx62;
        } else {
            if (wja3o2vx62 instanceof C9562OooO0Oo) {
                C9574Wja3o2vx62 Oooo00O = ((C9562OooO0Oo) wja3o2vx62).Oooo00O();
                if (Oooo00O instanceof C9556DxDJysLV5r) {
                    dxDJysLV5r = (C9556DxDJysLV5r) Oooo00O;
                }
            }
            dxDJysLV5r = null;
        }
        if (dxDJysLV5r != null) {
            return cWbN6pumKk(dxDJysLV5r);
        }
        if (wja3o2vx62 instanceof C9571OyIbF7L6XB) {
            return Integer.valueOf(((C9571OyIbF7L6XB) wja3o2vx62).OooOoOO());
        }
        return null;
    }

    /* renamed from: SJowARcXwM */
    public C9556DxDJysLV5r DxDJysLV5r() {
        return this.dictionary;
    }

    public void Wja3o2vx62(C9574Wja3o2vx62 wja3o2vx62) {
        if (wja3o2vx62 != null) {
            C9556DxDJysLV5r SJowARcXwM = DxDJysLV5r();
            C9559OooO00o oooO00o = C9559OooO00o.o000oo;
            C9574Wja3o2vx62 o000oOoO = SJowARcXwM.o000oOoO(oooO00o);
            if (o000oOoO == null) {
                DxDJysLV5r().o000OO(oooO00o, wja3o2vx62);
            } else if (o000oOoO instanceof C9557HISPj7KHQ7) {
                ((C9557HISPj7KHQ7) o000oOoO).OooOoOO(wja3o2vx62);
            } else {
                C9557HISPj7KHQ7 hISPj7KHQ7 = new C9557HISPj7KHQ7();
                hISPj7KHQ7.OooOoOO(o000oOoO);
                hISPj7KHQ7.OooOoOO(wja3o2vx62);
                DxDJysLV5r().o000OO(oooO00o, hISPj7KHQ7);
            }
        }
    }

    public void eyd3OXAZgV(C7398eyd3OXAZgV eyd3oxazgv) {
        if (eyd3oxazgv != null) {
            Wja3o2vx62(eyd3oxazgv.DxDJysLV5r());
        }
    }

    public SJowARcXwM(C9556DxDJysLV5r dxDJysLV5r) {
        this.dictionary = dxDJysLV5r;
    }
}
