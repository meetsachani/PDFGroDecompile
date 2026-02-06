package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.ListItem;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o0oo0ooo.C6658OooOo00;

/* renamed from: oOOO0O0O.o0ooO0OO.ooOO  reason: case insensitive filesystem */
public final class C6773ooOO {
    public float BsUTWEAMAI;
    public int DxDJysLV5r;
    public final ArrayList HISPj7KHQ7;
    public C6658OooOo00 OooO00o;
    public float OooO0O0;
    public float OooO0OO;
    public ListItem OyIbF7L6XB;
    public boolean R7N8DF4OVS;
    public final boolean SJowARcXwM;
    public float Wja3o2vx62;
    public float cWbN6pumKk;
    public float eyd3OXAZgV;

    public C6773ooOO(float f, float f2, int i, float f3) {
        this.R7N8DF4OVS = false;
        this.SJowARcXwM = false;
        this.OyIbF7L6XB = null;
        this.OooO00o = null;
        this.OooO0O0 = Float.NaN;
        this.OooO0OO = Float.NaN;
        this.Wja3o2vx62 = f;
        float f4 = f2 - f;
        this.eyd3OXAZgV = f4;
        this.cWbN6pumKk = f4;
        this.DxDJysLV5r = i;
        this.BsUTWEAMAI = f3;
        this.HISPj7KHQ7 = new ArrayList();
    }

    public final boolean BsUTWEAMAI() {
        int i = this.DxDJysLV5r;
        return ((i == 3 && !this.R7N8DF4OVS) || i == 8) && this.eyd3OXAZgV != 0.0f;
    }

    public final int DxDJysLV5r() {
        Iterator it2 = this.HISPj7KHQ7.iterator();
        int i = 0;
        while (it2.hasNext()) {
            C6736OoooO ooooO = (C6736OoooO) it2.next();
            if (!ooooO.R7N8DF4OVS("TAB")) {
                if (ooooO.R7N8DF4OVS("SEPARATOR") ? !((Boolean) ((Object[]) ooooO.Wja3o2vx62("SEPARATOR"))[1]).booleanValue() : false) {
                    i++;
                }
            } else if (!ooooO.R7N8DF4OVS("TABSETTINGS")) {
                return -1;
            }
        }
        return i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:77:0x01a4  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x01a8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0ooO0OO.C6736OoooO HISPj7KHQ7(oOOO0O0O.o0ooO0OO.C6736OoooO r10, float r11) {
        /*
            r9 = this;
            java.util.ArrayList r0 = r9.HISPj7KHQ7
            java.lang.String r1 = r10.HISPj7KHQ7
            java.lang.String r2 = ""
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0024
            java.lang.String r1 = r10.HISPj7KHQ7
            java.lang.String r3 = " "
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L_0x0024
            float r1 = r9.BsUTWEAMAI
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 < 0) goto L_0x0022
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x0024
        L_0x0022:
            r9.BsUTWEAMAI = r11
        L_0x0024:
            java.lang.String r11 = r10.HISPj7KHQ7
            boolean r11 = r11.equals(r2)
            r1 = 0
            if (r11 == 0) goto L_0x0030
        L_0x002d:
            r10 = r1
            goto L_0x01d5
        L_0x0030:
            float r11 = r9.eyd3OXAZgV
            oOOO0O0O.o0ooO0OO.OoooO r11 = r10.OyIbF7L6XB(r11)
            boolean r2 = r10.SJowARcXwM
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L_0x0041
            if (r11 != 0) goto L_0x003f
            goto L_0x0041
        L_0x003f:
            r2 = r4
            goto L_0x0042
        L_0x0041:
            r2 = r3
        L_0x0042:
            r9.R7N8DF4OVS = r2
            java.lang.String r2 = "TAB"
            boolean r5 = r10.R7N8DF4OVS(r2)
            r6 = 2
            r7 = 0
            if (r5 == 0) goto L_0x0101
            java.lang.Object r2 = r10.Wja3o2vx62(r2)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            java.lang.String r4 = "TABSETTINGS"
            boolean r4 = r10.R7N8DF4OVS(r4)
            if (r4 == 0) goto L_0x00cd
            r2 = r2[r3]
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L_0x006c
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x002d
        L_0x006c:
            r9.eyd3OXAZgV()
            r0 = 2143289344(0x7fc00000, float:NaN)
            r9.OooO0O0 = r0
            float r3 = r9.cWbN6pumKk
            float r4 = r9.eyd3OXAZgV
            float r3 = r3 - r4
            oOOO0O0O.o0oo0ooo.OooOo00 r3 = oOOO0O0O.o0ooO0OO.C6736OoooO.DxDJysLV5r(r10, r3)
            r9.OooO00o = r3
            float r4 = r3.HISPj7KHQ7
            float r5 = r9.cWbN6pumKk
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x00a3
            if (r2 == 0) goto L_0x008a
        L_0x0088:
            r10 = r1
            goto L_0x009f
        L_0x008a:
            float r11 = r9.eyd3OXAZgV
            float r5 = r5 - r11
            float r11 = java.lang.Math.abs(r5)
            double r2 = (double) r11
            r4 = 4562254508917369340(0x3f50624dd2f1a9fc, double:0.001)
            int r11 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r11 >= 0) goto L_0x009f
            r9.Wja3o2vx62(r10)
            goto L_0x0088
        L_0x009f:
            r9.eyd3OXAZgV = r7
            r11 = r10
            goto L_0x00fe
        L_0x00a3:
            java.util.HashMap r2 = r10.R7N8DF4OVS
            java.lang.String r4 = "TABSTOP"
            r2.put(r4, r3)
            boolean r2 = r9.SJowARcXwM
            if (r2 != 0) goto L_0x00c2
            oOOO0O0O.o0oo0ooo.OooOo00 r2 = r9.OooO00o
            com.itextpdf.text.TabStop$Alignment r3 = r2.Wja3o2vx62
            com.itextpdf.text.TabStop$Alignment r4 = com.itextpdf.text.TabStop$Alignment.LEFT
            if (r3 != r4) goto L_0x00c2
            float r3 = r9.cWbN6pumKk
            float r2 = r2.HISPj7KHQ7
            float r3 = r3 - r2
            r9.eyd3OXAZgV = r3
            r9.OooO00o = r1
            r9.OooO0OO = r0
            goto L_0x00c9
        L_0x00c2:
            float r0 = r9.cWbN6pumKk
            float r1 = r9.eyd3OXAZgV
            float r0 = r0 - r1
            r9.OooO0OO = r0
        L_0x00c9:
            r9.Wja3o2vx62(r10)
            goto L_0x00fe
        L_0x00cd:
            r0 = r2[r3]
            java.lang.Float r0 = (java.lang.Float) r0
            r0.getClass()
            r1 = r2[r6]
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L_0x00ed
            float r1 = r0.floatValue()
            float r2 = r9.cWbN6pumKk
            float r3 = r9.eyd3OXAZgV
            float r2 = r2 - r3
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x00ed
            goto L_0x01d5
        L_0x00ed:
            float r1 = r9.Wja3o2vx62
            r10.HISPj7KHQ7(r1)
            float r1 = r9.cWbN6pumKk
            float r0 = r0.floatValue()
            float r1 = r1 - r0
            r9.eyd3OXAZgV = r1
            r9.Wja3o2vx62(r10)
        L_0x00fe:
            r10 = r11
            goto L_0x01d5
        L_0x0101:
            java.lang.String r2 = r10.HISPj7KHQ7
            int r2 = r2.length()
            if (r2 > 0) goto L_0x01c0
            boolean r2 = r10.cWbN6pumKk()
            if (r2 == 0) goto L_0x0111
            goto L_0x01c0
        L_0x0111:
            int r10 = r0.size()
            if (r10 >= r3) goto L_0x01af
            float r10 = r9.eyd3OXAZgV
            r11.getClass()
            oOOO0O0O.o0ooO0OO.OoooooO r0 = r11.eyd3OXAZgV
            r2 = 32
            float r0 = r0.BsUTWEAMAI(r2)
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x013d
            java.lang.String r10 = r11.HISPj7KHQ7
            java.lang.String r10 = r10.substring(r3)
            java.lang.String r0 = r11.HISPj7KHQ7
            java.lang.String r0 = r0.substring(r4, r3)
            r11.HISPj7KHQ7 = r0
            oOOO0O0O.o0ooO0OO.OoooO r0 = new oOOO0O0O.o0ooO0OO.OoooO
            r0.<init>((java.lang.String) r10, (oOOO0O0O.o0ooO0OO.C6736OoooO) r11)
        L_0x013b:
            r10 = r0
            goto L_0x0191
        L_0x013d:
            java.lang.String r0 = r11.HISPj7KHQ7
            int r0 = r0.length()
            r2 = r4
            r5 = r2
        L_0x0145:
            if (r2 >= r0) goto L_0x0172
            java.lang.String r5 = r11.HISPj7KHQ7
            boolean r5 = oOOO0O0O.o0oo0ooo.C6651OooOOO0.DxDJysLV5r(r2, r5)
            if (r5 == 0) goto L_0x015c
            java.lang.String r8 = r11.HISPj7KHQ7
            int r8 = oOOO0O0O.o0oo0ooo.C6651OooOOO0.HISPj7KHQ7(r2, r8)
            float r8 = r11.eyd3OXAZgV(r8)
        L_0x0159:
            float r8 = r8 + r7
            r7 = r8
            goto L_0x0167
        L_0x015c:
            java.lang.String r8 = r11.HISPj7KHQ7
            char r8 = r8.charAt(r2)
            float r8 = r11.eyd3OXAZgV(r8)
            goto L_0x0159
        L_0x0167:
            int r8 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r8 <= 0) goto L_0x016c
            goto L_0x0172
        L_0x016c:
            if (r5 == 0) goto L_0x0170
            int r2 = r2 + 1
        L_0x0170:
            int r2 = r2 + r3
            goto L_0x0145
        L_0x0172:
            if (r2 != r0) goto L_0x0176
            r10 = r1
            goto L_0x0191
        L_0x0176:
            if (r2 != 0) goto L_0x017c
            if (r5 == 0) goto L_0x017d
            r3 = r6
            goto L_0x017d
        L_0x017c:
            r3 = r2
        L_0x017d:
            java.lang.String r10 = r11.HISPj7KHQ7
            java.lang.String r10 = r10.substring(r3)
            java.lang.String r0 = r11.HISPj7KHQ7
            java.lang.String r0 = r0.substring(r4, r3)
            r11.HISPj7KHQ7 = r0
            oOOO0O0O.o0ooO0OO.OoooO r0 = new oOOO0O0O.o0ooO0OO.OoooO
            r0.<init>((java.lang.String) r10, (oOOO0O0O.o0ooO0OO.C6736OoooO) r11)
            goto L_0x013b
        L_0x0191:
            float r0 = r9.eyd3OXAZgV
            java.lang.String r2 = r11.HISPj7KHQ7
            float r2 = r11.OooO0OO(r2)
            float r0 = r0 - r2
            r9.eyd3OXAZgV = r0
            java.lang.String r0 = r11.HISPj7KHQ7
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x01a8
            r9.Wja3o2vx62(r11)
            goto L_0x01d5
        L_0x01a8:
            if (r10 == 0) goto L_0x002d
            r9.Wja3o2vx62(r10)
            goto L_0x002d
        L_0x01af:
            float r10 = r9.eyd3OXAZgV
            java.lang.Object r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.BsUTWEAMAI(r3, r0)
            oOOO0O0O.o0ooO0OO.OoooO r0 = (oOOO0O0O.o0ooO0OO.C6736OoooO) r0
            float r0 = r0.OooO0O0()
            float r0 = r0 + r10
            r9.eyd3OXAZgV = r0
            goto L_0x00fe
        L_0x01c0:
            if (r11 == 0) goto L_0x01c5
            r10.OooO0O0()
        L_0x01c5:
            float r0 = r9.eyd3OXAZgV
            java.lang.String r1 = r10.HISPj7KHQ7
            float r1 = r10.OooO0OO(r1)
            float r0 = r0 - r1
            r9.eyd3OXAZgV = r0
            r9.Wja3o2vx62(r10)
            goto L_0x00fe
        L_0x01d5:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6773ooOO.HISPj7KHQ7(oOOO0O0O.o0ooO0OO.OoooO, float):oOOO0O0O.o0ooO0OO.OoooO");
    }

    public final void OyIbF7L6XB(float f) {
        this.Wja3o2vx62 += f;
        this.eyd3OXAZgV -= f;
        this.cWbN6pumKk -= f;
    }

    public final float R7N8DF4OVS() {
        float f;
        float f2;
        float f3;
        float f4;
        if (this.SJowARcXwM) {
            int i = this.DxDJysLV5r;
            if (i == 1) {
                f = this.Wja3o2vx62;
                f2 = this.eyd3OXAZgV;
                return (f2 / 2.0f) + f;
            } else if (i == 2) {
                return this.Wja3o2vx62;
            } else {
                if (i != 3) {
                    f3 = this.Wja3o2vx62;
                    f4 = this.eyd3OXAZgV;
                } else {
                    return this.Wja3o2vx62 + (BsUTWEAMAI() ? 0.0f : this.eyd3OXAZgV);
                }
            }
        } else {
            if (DxDJysLV5r() <= 0) {
                int i2 = this.DxDJysLV5r;
                if (i2 == 1) {
                    f = this.Wja3o2vx62;
                    f2 = this.eyd3OXAZgV;
                    return (f2 / 2.0f) + f;
                } else if (i2 == 2) {
                    f3 = this.Wja3o2vx62;
                    f4 = this.eyd3OXAZgV;
                }
            }
            return this.Wja3o2vx62;
        }
        return f3 + f4;
    }

    public final void SJowARcXwM() {
        if (this.DxDJysLV5r == 3) {
            this.DxDJysLV5r = 0;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002c, code lost:
        r0 = r4.HISPj7KHQ7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(oOOO0O0O.o0ooO0OO.C6736OoooO r4) {
        /*
            r3 = this;
            boolean r0 = r4.OooO0OO
            if (r0 == 0) goto L_0x001a
            boolean r0 = r4.cWbN6pumKk()
            if (r0 != 0) goto L_0x0015
            float r0 = r4.OooO0Oo
            float r1 = r3.BsUTWEAMAI
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x001a
            r3.BsUTWEAMAI = r0
            goto L_0x001a
        L_0x0015:
            r4.getClass()
            r4 = 0
            throw r4
        L_0x001a:
            oOOO0O0O.o0oo0ooo.OooOo00 r0 = r3.OooO00o
            if (r0 == 0) goto L_0x004d
            com.itextpdf.text.TabStop$Alignment r0 = r0.Wja3o2vx62
            com.itextpdf.text.TabStop$Alignment r1 = com.itextpdf.text.TabStop$Alignment.ANCHOR
            if (r0 != r1) goto L_0x004d
            float r0 = r3.OooO0O0
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L_0x004d
            java.lang.String r0 = r4.HISPj7KHQ7
            oOOO0O0O.o0oo0ooo.OooOo00 r1 = r3.OooO00o
            char r1 = r1.eyd3OXAZgV
            int r1 = r0.indexOf(r1)
            r2 = -1
            if (r1 == r2) goto L_0x004d
            int r2 = r0.length()
            java.lang.String r0 = r0.substring(r1, r2)
            float r0 = r4.OooO0OO(r0)
            float r1 = r3.cWbN6pumKk
            float r2 = r3.eyd3OXAZgV
            float r1 = r1 - r2
            float r1 = r1 - r0
            r3.OooO0O0 = r1
        L_0x004d:
            java.util.ArrayList r0 = r3.HISPj7KHQ7
            r0.add(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO0OO.C6773ooOO.Wja3o2vx62(oOOO0O0O.o0ooO0OO.OoooO):void");
    }

    public final boolean cWbN6pumKk() {
        return this.R7N8DF4OVS && this.DxDJysLV5r != 8;
    }

    public final void eyd3OXAZgV() {
        C6658OooOo00 oooOo00 = this.OooO00o;
        if (oooOo00 != null) {
            float f = this.cWbN6pumKk;
            float f2 = this.eyd3OXAZgV;
            float f3 = this.OooO0OO;
            float HISPj7KHQ72 = oooOo00.HISPj7KHQ7(f3, f - f2, this.OooO0O0);
            float f4 = this.cWbN6pumKk;
            float f5 = (f4 - HISPj7KHQ72) - ((f - f2) - f3);
            this.eyd3OXAZgV = f5;
            if (f5 < 0.0f) {
                HISPj7KHQ72 += f5;
            }
            if (!this.SJowARcXwM) {
                this.OooO00o.HISPj7KHQ7 = HISPj7KHQ72;
            } else {
                this.OooO00o.HISPj7KHQ7 = (f4 - f5) - this.OooO0OO;
            }
            this.OooO00o = null;
            this.OooO0OO = Float.NaN;
        }
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it2 = this.HISPj7KHQ7.iterator();
        while (it2.hasNext()) {
            stringBuffer.append(((C6736OoooO) it2.next()).HISPj7KHQ7);
        }
        return stringBuffer.toString();
    }

    public C6773ooOO(float f, float f2, int i, boolean z, ArrayList arrayList, boolean z2) {
        this.OyIbF7L6XB = null;
        this.OooO00o = null;
        this.OooO0O0 = Float.NaN;
        this.OooO0OO = Float.NaN;
        this.Wja3o2vx62 = 0.0f;
        this.cWbN6pumKk = f;
        this.eyd3OXAZgV = f2;
        this.DxDJysLV5r = i;
        this.HISPj7KHQ7 = arrayList;
        this.R7N8DF4OVS = z;
        this.SJowARcXwM = z2;
    }
}
