package oOOO0O0O.o0000o0O;

import android.graphics.Matrix;
import android.graphics.Shader;
import androidx.compose.ui.text.HISPj7KHQ7;
import androidx.compose.ui.text.platform.Wja3o2vx62;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00000Oo.C1089OooO0Oo;
import oOOO0O0O.o00000Oo.C1090OooO0o0;
import oOOO0O0O.o00000Oo.C1101OooOoO;
import oOOO0O0O.o00000Oo.C1112Oooo0OO;
import oOOO0O0O.o00000Oo.C1114Oooo0o0;
import oOOO0O0O.o00000Oo.C1115Oooo0oO;
import oOOO0O0O.o00000Oo.OooO0o;
import oOOO0O0O.o00000Oo.cWbN6pumKk;
import oOOO0O0O.o000O0o.SJowARcXwM;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class R7N8DF4OVS {
    private final boolean didExceedMaxLines;
    private final float height;
    private final HISPj7KHQ7 intrinsics;
    private final int lineCount;
    private final int maxLines;
    private final List<SJowARcXwM> paragraphInfoList;
    private final List<DxDJysLV5r> placeholderRects;
    private final float width;

    public R7N8DF4OVS(HISPj7KHQ7 hISPj7KHQ7, long j, int i, boolean z) {
        boolean z2;
        int i2;
        float SJowARcXwM;
        int OooO0OO;
        this.intrinsics = hISPj7KHQ7;
        this.maxLines = i;
        if (C1483HISPj7KHQ7.OooO0O0(j) == 0 && C1483HISPj7KHQ7.OooO00o(j) == 0) {
            ArrayList arrayList = new ArrayList();
            List BsUTWEAMAI = hISPj7KHQ7.BsUTWEAMAI();
            int size = BsUTWEAMAI.size();
            float f = 0.0f;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i3 >= size) {
                    z2 = false;
                    break;
                }
                OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) BsUTWEAMAI.get(i3);
                OooO00o Wja3o2vx62 = oyIbF7L6XB.Wja3o2vx62();
                int OyIbF7L6XB = C1483HISPj7KHQ7.OyIbF7L6XB(j);
                if (C1483HISPj7KHQ7.DxDJysLV5r(j)) {
                    i2 = C1483HISPj7KHQ7.SJowARcXwM(j) - ((int) ((float) Math.ceil((double) f)));
                    if (i2 < 0) {
                        i2 = 0;
                    }
                } else {
                    i2 = C1483HISPj7KHQ7.SJowARcXwM(j);
                }
                long Wja3o2vx622 = C8275HISPj7KHQ7.Wja3o2vx62(OyIbF7L6XB, i2, 5);
                C8255OooO0o0.OooOOO0(Wja3o2vx62, "paragraphIntrinsics");
                androidx.compose.ui.text.platform.HISPj7KHQ7 hISPj7KHQ72 = new androidx.compose.ui.text.platform.HISPj7KHQ7((Wja3o2vx62) Wja3o2vx62, this.maxLines - i4, z, Wja3o2vx622);
                SJowARcXwM = hISPj7KHQ72.SJowARcXwM() + f;
                OooO0OO = hISPj7KHQ72.OooO0OO() + i4;
                SJowARcXwM sJowARcXwM = r6;
                SJowARcXwM sJowARcXwM2 = new SJowARcXwM(hISPj7KHQ72, oyIbF7L6XB.eyd3OXAZgV(), oyIbF7L6XB.HISPj7KHQ7(), i4, OooO0OO, f, SJowARcXwM);
                arrayList.add(sJowARcXwM);
                if (hISPj7KHQ72.R7N8DF4OVS() || (OooO0OO == this.maxLines && i3 != OooOO0O.o00Oo0(this.intrinsics.BsUTWEAMAI()))) {
                    z2 = true;
                    f = SJowARcXwM;
                    i4 = OooO0OO;
                } else {
                    i3++;
                    f = SJowARcXwM;
                    i4 = OooO0OO;
                }
            }
            z2 = true;
            f = SJowARcXwM;
            i4 = OooO0OO;
            this.height = f;
            this.lineCount = i4;
            this.didExceedMaxLines = z2;
            this.paragraphInfoList = arrayList;
            this.width = (float) C1483HISPj7KHQ7.OyIbF7L6XB(j);
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                SJowARcXwM sJowARcXwM3 = (SJowARcXwM) arrayList.get(i5);
                List OooOOOO = ((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM3.BsUTWEAMAI()).OooOOOO();
                ArrayList arrayList3 = new ArrayList(OooOOOO.size());
                int size3 = OooOOOO.size();
                for (int i6 = 0; i6 < size3; i6++) {
                    DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) OooOOOO.get(i6);
                    arrayList3.add(dxDJysLV5r != null ? sJowARcXwM3.OyIbF7L6XB(dxDJysLV5r) : null);
                }
                C8182OooOOOo.o0OOO0o(arrayList3, arrayList2);
            }
            if (arrayList2.size() < this.intrinsics.R7N8DF4OVS().size()) {
                int size4 = this.intrinsics.R7N8DF4OVS().size() - arrayList2.size();
                ArrayList arrayList4 = new ArrayList(size4);
                for (int i7 = 0; i7 < size4; i7++) {
                    arrayList4.add((Object) null);
                }
                arrayList2 = OooOO0.o0000OOo(arrayList4, arrayList2);
            }
            this.placeholderRects = arrayList2;
            return;
        }
        throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.".toString());
    }

    public final float BsUTWEAMAI() {
        if (this.paragraphInfoList.isEmpty()) {
            return 0.0f;
        }
        return ((androidx.compose.ui.text.platform.HISPj7KHQ7) this.paragraphInfoList.get(0).BsUTWEAMAI()).cWbN6pumKk();
    }

    public final boolean DxDJysLV5r() {
        return this.didExceedMaxLines;
    }

    public final ResolvedTextDirection HISPj7KHQ7(int i) {
        OooOOoo(i);
        SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(i == this.intrinsics.DxDJysLV5r().length() ? OooOO0O.o00Oo0(this.paragraphInfoList) : C8259OooOO0O.OooOo0(i, this.paragraphInfoList));
        return ((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).eyd3OXAZgV(sJowARcXwM.OooO0oO(i));
    }

    public final float OooO(int i) {
        OooOo00(i);
        SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(C8259OooOO0O.OooOo0O(i, this.paragraphInfoList));
        return sJowARcXwM.OooO0o0(((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).OooOO0(sJowARcXwM.OooO0oo(i)));
    }

    public final float OooO00o(int i) {
        OooOo00(i);
        SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(C8259OooOO0O.OooOo0O(i, this.paragraphInfoList));
        return sJowARcXwM.OooO0o0(((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).OooO0O0(sJowARcXwM.OooO0oo(i)));
    }

    public final int OooO0O0() {
        return this.lineCount;
    }

    public final int OooO0OO(int i, boolean z) {
        OooOo00(i);
        SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(C8259OooOO0O.OooOo0O(i, this.paragraphInfoList));
        return sJowARcXwM.OooO0OO(((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).OooO0Oo(sJowARcXwM.OooO0oo(i), z));
    }

    public final int OooO0Oo(int i) {
        OooOOoo(i);
        SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(i == this.intrinsics.DxDJysLV5r().length() ? OooOO0O.o00Oo0(this.paragraphInfoList) : C8259OooOO0O.OooOo0(i, this.paragraphInfoList));
        return sJowARcXwM.OooO0Oo(((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).OooO0o0(sJowARcXwM.OooO0oO(i)));
    }

    public final float OooO0o(int i) {
        OooOo00(i);
        SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(C8259OooOO0O.OooOo0O(i, this.paragraphInfoList));
        return ((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).OooO0oO(sJowARcXwM.OooO0oo(i));
    }

    public final int OooO0o0(float f) {
        SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(f <= 0.0f ? 0 : f >= this.height ? OooOO0O.o00Oo0(this.paragraphInfoList) : C8259OooOO0O.OooOo0o(f, this.paragraphInfoList));
        if (sJowARcXwM.DxDJysLV5r() == 0) {
            return Math.max(0, sJowARcXwM.R7N8DF4OVS() - 1);
        }
        return sJowARcXwM.OooO0Oo(((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).OooO0o(sJowARcXwM.OooO(f)));
    }

    public final float OooO0oO(int i) {
        OooOo00(i);
        SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(C8259OooOO0O.OooOo0O(i, this.paragraphInfoList));
        return ((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).OooO0oo(sJowARcXwM.OooO0oo(i));
    }

    public final int OooO0oo(int i) {
        OooOo00(i);
        SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(C8259OooOO0O.OooOo0O(i, this.paragraphInfoList));
        return sJowARcXwM.OooO0OO(((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).OooO(sJowARcXwM.OooO0oo(i)));
    }

    public final int OooOO0(long j) {
        int i;
        if (eyd3OXAZgV.cWbN6pumKk(j) <= 0.0f) {
            i = 0;
        } else if (eyd3OXAZgV.cWbN6pumKk(j) >= this.height) {
            i = OooOO0O.o00Oo0(this.paragraphInfoList);
        } else {
            i = C8259OooOO0O.OooOo0o(eyd3OXAZgV.cWbN6pumKk(j), this.paragraphInfoList);
        }
        SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(i);
        if (sJowARcXwM.DxDJysLV5r() == 0) {
            return Math.max(0, sJowARcXwM.R7N8DF4OVS() - 1);
        }
        return sJowARcXwM.OooO0OO(((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).OooOO0o(sJowARcXwM.OooO0o(j)));
    }

    public final ResolvedTextDirection OooOO0O(int i) {
        OooOOoo(i);
        SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(i == this.intrinsics.DxDJysLV5r().length() ? OooOO0O.o00Oo0(this.paragraphInfoList) : C8259OooOO0O.OooOo0(i, this.paragraphInfoList));
        return ((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).OooOOO0(sJowARcXwM.OooO0oO(i));
    }

    public final List OooOO0o() {
        return this.paragraphInfoList;
    }

    public final List OooOOO() {
        return this.placeholderRects;
    }

    public final cWbN6pumKk OooOOO0(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.intrinsics.DxDJysLV5r().BsUTWEAMAI().length()) {
            StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "Start(", ") or End(", ") is out of range [0..");
            BsUTWEAMAI.append(this.intrinsics.DxDJysLV5r().BsUTWEAMAI().length());
            BsUTWEAMAI.append("), or start > end!");
            throw new IllegalArgumentException(BsUTWEAMAI.toString().toString());
        } else if (i == i2) {
            return C3595DxDJysLV5r.HISPj7KHQ7();
        } else {
            cWbN6pumKk HISPj7KHQ7 = C3595DxDJysLV5r.HISPj7KHQ7();
            int size = this.paragraphInfoList.size();
            for (int OooOo0 = C8259OooOO0O.OooOo0(i, this.paragraphInfoList); OooOo0 < size; OooOo0++) {
                SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(OooOo0);
                if (sJowARcXwM.R7N8DF4OVS() >= i2) {
                    break;
                }
                if (sJowARcXwM.R7N8DF4OVS() != sJowARcXwM.Wja3o2vx62()) {
                    cWbN6pumKk OooOOO = ((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).OooOOO(sJowARcXwM.OooO0oO(i), sJowARcXwM.OooO0oO(i2));
                    sJowARcXwM.OooO00o(OooOOO);
                    C1101OooOoO.HISPj7KHQ7(HISPj7KHQ7, OooOOO);
                }
            }
            return HISPj7KHQ7;
        }
    }

    public final float OooOOOO() {
        return this.width;
    }

    public final long OooOOOo(int i) {
        OooOOoo(i);
        SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(i == this.intrinsics.DxDJysLV5r().length() ? OooOO0O.o00Oo0(this.paragraphInfoList) : C8259OooOO0O.OooOo0(i, this.paragraphInfoList));
        cWbN6pumKk BsUTWEAMAI = sJowARcXwM.BsUTWEAMAI();
        int OooO0oO = sJowARcXwM.OooO0oO(i);
        androidx.compose.ui.text.platform.HISPj7KHQ7 hISPj7KHQ7 = (androidx.compose.ui.text.platform.HISPj7KHQ7) BsUTWEAMAI;
        return sJowARcXwM.OooO0O0(C8368OooOo0o.OooO0o0(hISPj7KHQ7.OooOOo().Wja3o2vx62(OooO0oO), hISPj7KHQ7.OooOOo().HISPj7KHQ7(OooO0oO)));
    }

    public final void OooOOo(OooO0o oooO0o, long j, C1114Oooo0o0 oooo0o0, SJowARcXwM sJowARcXwM) {
        oooO0o.OooO0OO();
        List<SJowARcXwM> list = this.paragraphInfoList;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            SJowARcXwM sJowARcXwM2 = list.get(i);
            ((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM2.BsUTWEAMAI()).OooOo00(oooO0o, j, oooo0o0, sJowARcXwM);
            OooO0o oooO0o2 = oooO0o;
            oooO0o.cWbN6pumKk(0.0f, ((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM2.BsUTWEAMAI()).SJowARcXwM());
        }
        OooO0o oooO0o3 = oooO0o;
        oooO0o.OyIbF7L6XB();
    }

    public final void OooOOo0(OooO0o oooO0o, C1089OooO0Oo oooO0Oo, C1114Oooo0o0 oooo0o0, SJowARcXwM sJowARcXwM) {
        oooO0o.OooO0OO();
        if (this.paragraphInfoList.size() <= 1) {
            C3595DxDJysLV5r.OooOOoo(this, oooO0o, oooO0Oo, oooo0o0, sJowARcXwM);
        } else if (oooO0Oo instanceof C1115Oooo0oO) {
            C3595DxDJysLV5r.OooOOoo(this, oooO0o, oooO0Oo, oooo0o0, sJowARcXwM);
        } else if (oooO0Oo instanceof C1112Oooo0OO) {
            List<SJowARcXwM> list = this.paragraphInfoList;
            int size = list.size();
            float f = 0.0f;
            float f2 = 0.0f;
            for (int i = 0; i < size; i++) {
                SJowARcXwM sJowARcXwM2 = list.get(i);
                f2 += ((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM2.BsUTWEAMAI()).SJowARcXwM();
                f = Math.max(f, ((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM2.BsUTWEAMAI()).OooOOo0());
            }
            oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM(f, f2);
            Matrix matrix = new Matrix();
            Shader shader = ((C1090OooO0o0) ((C1112Oooo0OO) oooO0Oo)).HISPj7KHQ7;
            shader.getLocalMatrix(matrix);
            List<SJowARcXwM> list2 = this.paragraphInfoList;
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                SJowARcXwM sJowARcXwM3 = list2.get(i2);
                ((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM3.BsUTWEAMAI()).OooOOoo(oooO0o, new C1090OooO0o0(shader), oooo0o0, sJowARcXwM);
                oooO0o.cWbN6pumKk(0.0f, ((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM3.BsUTWEAMAI()).SJowARcXwM());
                matrix.setTranslate(0.0f, -((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM3.BsUTWEAMAI()).SJowARcXwM());
                shader.setLocalMatrix(matrix);
            }
        }
        oooO0o.OyIbF7L6XB();
    }

    public final void OooOOoo(int i) {
        if (i < 0 || i > this.intrinsics.DxDJysLV5r().BsUTWEAMAI().length()) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "offset(", ") is out of bounds [0, ");
            OooOO0.append(this.intrinsics.DxDJysLV5r().length());
            OooOO0.append(']');
            throw new IllegalArgumentException(OooOO0.toString().toString());
        }
    }

    public final void OooOo00(int i) {
        if (i < 0 || i >= this.lineCount) {
            throw new IllegalArgumentException(("lineIndex(" + i + ") is out of bounds [0, " + i + ')').toString());
        }
    }

    public final float OyIbF7L6XB() {
        if (this.paragraphInfoList.isEmpty()) {
            return 0.0f;
        }
        SJowARcXwM sJowARcXwM = (SJowARcXwM) OooOO0.o000OO(this.paragraphInfoList);
        return sJowARcXwM.OooO0o0(((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).OooO00o());
    }

    public final float R7N8DF4OVS() {
        return this.height;
    }

    public final HISPj7KHQ7 SJowARcXwM() {
        return this.intrinsics;
    }

    public final DxDJysLV5r Wja3o2vx62(int i) {
        if (i < 0 || i >= this.intrinsics.DxDJysLV5r().BsUTWEAMAI().length()) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "offset(", ") is out of bounds [0, ");
            OooOO0.append(this.intrinsics.DxDJysLV5r().length());
            OooOO0.append(')');
            throw new IllegalArgumentException(OooOO0.toString().toString());
        }
        SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(C8259OooOO0O.OooOo0(i, this.paragraphInfoList));
        return sJowARcXwM.OyIbF7L6XB(((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).DxDJysLV5r(sJowARcXwM.OooO0oO(i)));
    }

    public final float cWbN6pumKk(int i, boolean z) {
        OooOOoo(i);
        SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(i == this.intrinsics.DxDJysLV5r().length() ? OooOO0O.o00Oo0(this.paragraphInfoList) : C8259OooOO0O.OooOo0(i, this.paragraphInfoList));
        return ((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).OyIbF7L6XB(sJowARcXwM.OooO0oO(i), z);
    }

    public final DxDJysLV5r eyd3OXAZgV(int i) {
        OooOOoo(i);
        SJowARcXwM sJowARcXwM = this.paragraphInfoList.get(i == this.intrinsics.DxDJysLV5r().length() ? OooOO0O.o00Oo0(this.paragraphInfoList) : C8259OooOO0O.OooOo0(i, this.paragraphInfoList));
        return sJowARcXwM.OyIbF7L6XB(((androidx.compose.ui.text.platform.HISPj7KHQ7) sJowARcXwM.BsUTWEAMAI()).BsUTWEAMAI(sJowARcXwM.OooO0oO(i)));
    }
}
