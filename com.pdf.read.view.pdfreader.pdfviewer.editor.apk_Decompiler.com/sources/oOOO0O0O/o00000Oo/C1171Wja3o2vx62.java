package oOOO0O0O.o00000oo;

import com.ironsource.m5;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00000Oo.C1097OooOOoo;
import oOOO0O0O.o00000Oo.C1101OooOoO;
import oOOO0O0O.o00000Oo.OooOO0;
import oOOO0O0O.o00000Oo.cWbN6pumKk;
import oOOO0O0O.o0000Ooo.C1280OooO00o;
import oOOO0O0O.o0000Ooo.C1285R7N8DF4OVS;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0000Ooo.C1287Wja3o2vx62;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00000oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1171Wja3o2vx62 extends C1160OooOo0 {
    private final List<C1160OooOo0> children = new ArrayList();
    private C1101OooOoO clipPath;
    private List<? extends C1157OooOOo0> clipPathData = C1164OooOoO.BsUTWEAMAI();
    private float[] groupMatrix;
    private Function0<Unit> invalidateListener;
    private boolean isClipPathDirty = true;
    private boolean isMatrixDirty = true;
    private String name = "";
    private C1161OooOo00 parser;
    private float pivotX;
    private float pivotY;
    private float rotation;
    private float scaleX = 1.0f;
    private float scaleY = 1.0f;
    private float translationX;
    private float translationY;

    public final String BsUTWEAMAI() {
        return this.name;
    }

    public final void DxDJysLV5r(Function0 function0) {
        this.invalidateListener = function0;
        List<C1160OooOo0> list = this.children;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i).DxDJysLV5r(function0);
        }
    }

    public final void HISPj7KHQ7(C1286SJowARcXwM sJowARcXwM) {
        C1286SJowARcXwM sJowARcXwM2 = sJowARcXwM;
        C8255OooO0o0.OooOOO0(sJowARcXwM2, "<this>");
        if (this.isMatrixDirty) {
            float[] fArr = this.groupMatrix;
            if (fArr == null) {
                fArr = C1097OooOOoo.HISPj7KHQ7();
                this.groupMatrix = fArr;
            } else {
                C1097OooOOoo.DxDJysLV5r(fArr);
            }
            C1097OooOOoo.BsUTWEAMAI(fArr, this.translationX + this.pivotX, this.translationY + this.pivotY);
            double d = (((double) this.rotation) * 3.141592653589793d) / 180.0d;
            float cos = (float) Math.cos(d);
            float sin = (float) Math.sin(d);
            float f = fArr[0];
            float f2 = fArr[4];
            float f3 = (sin * f2) + (cos * f);
            float f4 = -sin;
            float f5 = (f2 * cos) + (f * f4);
            float f6 = fArr[1];
            float f7 = fArr[5];
            float f8 = (sin * f7) + (cos * f6);
            float f9 = (f7 * cos) + (f6 * f4);
            float f10 = fArr[2];
            float f11 = fArr[6];
            float f12 = (sin * f11) + (cos * f10);
            float f13 = (f11 * cos) + (f10 * f4);
            float f14 = fArr[3];
            float f15 = fArr[7];
            float f16 = (sin * f15) + (cos * f14);
            float f17 = (cos * f15) + (f4 * f14);
            fArr[0] = f3;
            fArr[1] = f8;
            fArr[2] = f12;
            fArr[3] = f16;
            fArr[4] = f5;
            fArr[5] = f9;
            fArr[6] = f13;
            fArr[7] = f17;
            float f18 = this.scaleX;
            float f19 = this.scaleY;
            fArr[0] = f3 * f18;
            fArr[1] = f8 * f18;
            fArr[2] = f12 * f18;
            fArr[3] = f16 * f18;
            fArr[4] = f5 * f19;
            fArr[5] = f9 * f19;
            fArr[6] = f13 * f19;
            fArr[7] = f17 * f19;
            fArr[8] = fArr[8] * 1.0f;
            fArr[9] = fArr[9] * 1.0f;
            fArr[10] = fArr[10] * 1.0f;
            fArr[11] = fArr[11] * 1.0f;
            C1097OooOOoo.BsUTWEAMAI(fArr, -this.pivotX, -this.pivotY);
            this.isMatrixDirty = false;
        }
        if (this.isClipPathDirty) {
            if (!this.clipPathData.isEmpty()) {
                C1161OooOo00 oooOo00 = this.parser;
                if (oooOo00 == null) {
                    oooOo00 = new C1161OooOo00();
                    this.parser = oooOo00;
                } else {
                    oooOo00.eyd3OXAZgV();
                }
                C1101OooOoO oooOoO = this.clipPath;
                if (oooOoO == null) {
                    oooOoO = C3595DxDJysLV5r.HISPj7KHQ7();
                    this.clipPath = oooOoO;
                } else {
                    ((cWbN6pumKk) oooOoO).OooOO0();
                }
                oooOo00.Wja3o2vx62(this.clipPathData);
                oooOo00.cWbN6pumKk(oooOoO);
            }
            this.isClipPathDirty = false;
        }
        C1287Wja3o2vx62 wja3o2vx62 = (C1287Wja3o2vx62) sJowARcXwM.OoooO0();
        long Wja3o2vx62 = wja3o2vx62.Wja3o2vx62();
        wja3o2vx62.HISPj7KHQ7().OooO0OO();
        C1280OooO00o eyd3OXAZgV = wja3o2vx62.eyd3OXAZgV();
        float[] fArr2 = this.groupMatrix;
        if (fArr2 != null) {
            float[] R7N8DF4OVS = new C1097OooOOoo(fArr2).R7N8DF4OVS();
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) eyd3OXAZgV;
            eyd3oxazgv.getClass();
            C8255OooO0o0.OooOOO0(R7N8DF4OVS, "matrix");
            ((C1287Wja3o2vx62) ((C1285R7N8DF4OVS) eyd3oxazgv.o0000OO)).HISPj7KHQ7().OooO0o(R7N8DF4OVS);
        }
        C1101OooOoO oooOoO2 = this.clipPath;
        if ((true ^ this.clipPathData.isEmpty()) && oooOoO2 != null) {
            int Wja3o2vx622 = OooOO0.Intersect;
            eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) eyd3OXAZgV;
            eyd3oxazgv2.getClass();
            ((C1287Wja3o2vx62) ((C1285R7N8DF4OVS) eyd3oxazgv2.o0000OO)).HISPj7KHQ7().eyd3OXAZgV(oooOoO2, Wja3o2vx622);
        }
        List<C1160OooOo0> list = this.children;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i).HISPj7KHQ7(sJowARcXwM2);
        }
        wja3o2vx62.HISPj7KHQ7().OyIbF7L6XB();
        wja3o2vx62.DxDJysLV5r(Wja3o2vx62);
    }

    public final void OooO(float f) {
        this.translationY = f;
        this.isMatrixDirty = true;
        eyd3OXAZgV();
    }

    public final void OooO00o(List list) {
        C8255OooO0o0.OooOOO0(list, "value");
        this.clipPathData = list;
        this.isClipPathDirty = true;
        eyd3OXAZgV();
    }

    public final void OooO0O0(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        this.name = str;
        eyd3OXAZgV();
    }

    public final void OooO0OO(float f) {
        this.pivotX = f;
        this.isMatrixDirty = true;
        eyd3OXAZgV();
    }

    public final void OooO0Oo(float f) {
        this.pivotY = f;
        this.isMatrixDirty = true;
        eyd3OXAZgV();
    }

    public final void OooO0o(float f) {
        this.scaleX = f;
        this.isMatrixDirty = true;
        eyd3OXAZgV();
    }

    public final void OooO0o0(float f) {
        this.rotation = f;
        this.isMatrixDirty = true;
        eyd3OXAZgV();
    }

    public final void OooO0oO(float f) {
        this.scaleY = f;
        this.isMatrixDirty = true;
        eyd3OXAZgV();
    }

    public final void OooO0oo(float f) {
        this.translationX = f;
        this.isMatrixDirty = true;
        eyd3OXAZgV();
    }

    public final void OyIbF7L6XB(int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (i < this.children.size()) {
                this.children.get(i).DxDJysLV5r((Function0) null);
                this.children.remove(i);
            }
        }
        eyd3OXAZgV();
    }

    public final int R7N8DF4OVS() {
        return this.children.size();
    }

    public final void SJowARcXwM(int i, int i2, int i3) {
        int i4 = 0;
        if (i > i2) {
            while (i4 < i3) {
                this.children.remove(i);
                this.children.add(i2, this.children.get(i));
                i2++;
                i4++;
            }
        } else {
            while (i4 < i3) {
                this.children.remove(i);
                this.children.add(i2 - 1, this.children.get(i));
                i4++;
            }
        }
        eyd3OXAZgV();
    }

    public final Function0 Wja3o2vx62() {
        return this.invalidateListener;
    }

    public final void cWbN6pumKk(int i, C1160OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, m5.p);
        if (i < this.children.size()) {
            this.children.set(i, oooOo0);
        } else {
            this.children.add(oooOo0);
        }
        oooOo0.DxDJysLV5r(this.invalidateListener);
        eyd3OXAZgV();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.name);
        List<C1160OooOo0> list = this.children;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append("\t");
            sb.append(list.get(i).toString());
            sb.append("\n");
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "sb.toString()");
        return sb2;
    }
}
