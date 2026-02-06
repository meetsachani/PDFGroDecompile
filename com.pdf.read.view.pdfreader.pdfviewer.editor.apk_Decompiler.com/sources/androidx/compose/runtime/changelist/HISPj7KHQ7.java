package androidx.compose.runtime.changelist;

import com.ironsource.d9;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.collections.EmptyList;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oO0O.C2982OooOo0o;
import oOOO0O0O.o00oO0O.C2983OooOoO0;
import oOOO0O0O.o00oO0O.OooOo;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3003OooO0o;
import oOOO0O0O.o00oO0o.C3066o00o0O;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.C8180OooO0oo;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 extends C2983OooOoO0 {
    private static final int MaxResizeAmount = 1024;
    /* access modifiers changed from: private */
    public int[] intArgs = new int[16];
    private int intArgsSize;
    /* access modifiers changed from: private */
    public Object[] objectArgs = new Object[16];
    private int objectArgsSize;
    /* access modifiers changed from: private */
    public C2982OooOo0o[] opCodes = new C2982OooOo0o[16];
    /* access modifiers changed from: private */
    public int opCodesSize;
    /* access modifiers changed from: private */
    public int pushedIntMask;
    /* access modifiers changed from: private */
    public int pushedObjectMask;

    public static final int OooO0O0(HISPj7KHQ7 hISPj7KHQ7, int i) {
        return (hISPj7KHQ7.intArgsSize - hISPj7KHQ7.OooOO0().Wja3o2vx62()) + i;
    }

    public static final int OooO0OO(HISPj7KHQ7 hISPj7KHQ7, int i) {
        return (hISPj7KHQ7.objectArgsSize - hISPj7KHQ7.OooOO0().DxDJysLV5r()) + i;
    }

    public static final int Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, int i) {
        hISPj7KHQ7.getClass();
        if (i == 0) {
            return 0;
        }
        return -1 >>> (32 - i);
    }

    public final String HISPj7KHQ7(String str) {
        String str2;
        String str3 = str;
        StringBuilder sb = new StringBuilder();
        if (OooO()) {
            OooOo oooOo = new OooOo(this);
            int i = 1;
            while (true) {
                sb.append(str3);
                int i2 = i + 1;
                sb.append(i);
                sb.append(". ");
                C2982OooOo0o eyd3OXAZgV = oooOo.eyd3OXAZgV();
                if (eyd3OXAZgV.Wja3o2vx62() == 0 && eyd3OXAZgV.DxDJysLV5r() == 0) {
                    str2 = eyd3OXAZgV.eyd3OXAZgV();
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(eyd3OXAZgV.eyd3OXAZgV());
                    sb2.append('(');
                    String str4 = str3 + "    ";
                    int Wja3o2vx62 = eyd3OXAZgV.Wja3o2vx62();
                    boolean z = true;
                    for (int i3 = 0; i3 < Wja3o2vx62; i3++) {
                        String BsUTWEAMAI = eyd3OXAZgV.BsUTWEAMAI(i3);
                        if (!z) {
                            sb2.append(", ");
                        } else {
                            z = false;
                        }
                        sb2.append(10);
                        sb2.append(str4);
                        sb2.append(BsUTWEAMAI);
                        sb2.append(" = ");
                        sb2.append(oooOo.HISPj7KHQ7(i3));
                    }
                    int DxDJysLV5r = eyd3OXAZgV.DxDJysLV5r();
                    for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                        String R7N8DF4OVS = eyd3OXAZgV.R7N8DF4OVS(i4);
                        if (!z) {
                            sb2.append(", ");
                        } else {
                            z = false;
                        }
                        sb2.append(10);
                        sb2.append(str4);
                        sb2.append(R7N8DF4OVS);
                        sb2.append(" = ");
                        sb2.append(OooO0o(oooOo.Wja3o2vx62(i4), str4));
                    }
                    sb2.append(10);
                    sb2.append(str3);
                    sb2.append(")");
                    str2 = sb2.toString();
                    C8255OooO0o0.OooOO0o(str2, "StringBuilder().apply(builderAction).toString()");
                }
                sb.append(str2);
                sb.append(10);
                if (!oooOo.DxDJysLV5r()) {
                    break;
                }
                i = i2;
            }
        }
        String sb3 = sb.toString();
        C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    public final boolean OooO() {
        return this.opCodesSize != 0;
    }

    public final void OooO0Oo() {
        this.opCodesSize = 0;
        this.intArgsSize = 0;
        C8179OooO0oO.o00O0O(0, this.objectArgsSize, (Object) null, this.objectArgs);
        this.objectArgsSize = 0;
    }

    public final String OooO0o(Object obj, String str) {
        if (obj == null) {
            return "null";
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            return OooOOO(objArr.length == 0 ? EmptyList.INSTANCE : new C8180OooO0oo(objArr, 0), str);
        } else if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            return OooOOO(iArr.length == 0 ? EmptyList.INSTANCE : new C8180OooO0oo(iArr, 1), str);
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            return OooOOO(jArr.length == 0 ? EmptyList.INSTANCE : new C8180OooO0oo(jArr, 2), str);
        } else if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            return OooOOO(fArr.length == 0 ? EmptyList.INSTANCE : new C8180OooO0oo(fArr, 3), str);
        } else if (!(obj instanceof double[])) {
            return obj instanceof Iterable ? OooOOO((Iterable) obj, str) : obj instanceof C2983OooOoO0 ? ((C2983OooOoO0) obj).HISPj7KHQ7(str) : obj.toString();
        } else {
            double[] dArr = (double[]) obj;
            return OooOOO(dArr.length == 0 ? EmptyList.INSTANCE : new C8180OooO0oo(dArr, 4), str);
        }
    }

    public final void OooO0o0(C2996DxDJysLV5r dxDJysLV5r, C3066o00o0O o00o0o, C3003OooO0o oooO0o) {
        if (OooO()) {
            OooOo oooOo = new OooOo(this);
            do {
                oooOo.eyd3OXAZgV().HISPj7KHQ7(oooOo, dxDJysLV5r, o00o0o, oooO0o);
            } while (oooOo.DxDJysLV5r());
        }
        OooO0Oo();
    }

    public final int OooO0oO() {
        return this.opCodesSize;
    }

    public final boolean OooO0oo() {
        return this.opCodesSize == 0;
    }

    public final C2982OooOo0o OooOO0() {
        C2982OooOo0o oooOo0o = this.opCodes[this.opCodesSize - 1];
        C8255OooO0o0.OooOO0(oooOo0o);
        return oooOo0o;
    }

    public final void OooOO0O(HISPj7KHQ7 hISPj7KHQ7) {
        if (!OooO0oo()) {
            C2982OooOo0o[] oooOo0oArr = this.opCodes;
            int i = this.opCodesSize - 1;
            this.opCodesSize = i;
            C2982OooOo0o oooOo0o = oooOo0oArr[i];
            C8255OooO0o0.OooOO0(oooOo0o);
            this.opCodes[this.opCodesSize] = null;
            hISPj7KHQ7.OooOOO0(oooOo0o);
            int i2 = this.objectArgsSize;
            int i3 = hISPj7KHQ7.objectArgsSize;
            int DxDJysLV5r = oooOo0o.DxDJysLV5r();
            for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                i3--;
                i2--;
                Object[] objArr = hISPj7KHQ7.objectArgs;
                Object[] objArr2 = this.objectArgs;
                objArr[i3] = objArr2[i2];
                objArr2[i2] = null;
            }
            int i5 = this.intArgsSize;
            int i6 = hISPj7KHQ7.intArgsSize;
            int Wja3o2vx62 = oooOo0o.Wja3o2vx62();
            for (int i7 = 0; i7 < Wja3o2vx62; i7++) {
                i6--;
                i5--;
                int[] iArr = hISPj7KHQ7.intArgs;
                int[] iArr2 = this.intArgs;
                iArr[i6] = iArr2[i5];
                iArr2[i5] = 0;
            }
            this.objectArgsSize -= oooOo0o.DxDJysLV5r();
            this.intArgsSize -= oooOo0o.Wja3o2vx62();
            return;
        }
        throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
    }

    public final void OooOO0o(C2982OooOo0o oooOo0o) {
        if (oooOo0o.Wja3o2vx62() == 0 && oooOo0o.DxDJysLV5r() == 0) {
            OooOOO0(oooOo0o);
            return;
        }
        SJowARcXwM.Oooo00O("Cannot push " + oooOo0o + " without arguments because it expects " + oooOo0o.Wja3o2vx62() + " ints and " + oooOo0o.DxDJysLV5r() + " objects.");
        throw null;
    }

    public final String OooOOO(Iterable iterable, String str) {
        return OooOO0.o0000O0O(iterable, ", ", d9.i.d, d9.i.e, new Operations$toCollectionString$1(this, str), 24);
    }

    public final void OooOOO0(C2982OooOo0o oooOo0o) {
        this.pushedIntMask = 0;
        this.pushedObjectMask = 0;
        int i = this.opCodesSize;
        C2982OooOo0o[] oooOo0oArr = this.opCodes;
        int i2 = 1024;
        if (i == oooOo0oArr.length) {
            Object[] copyOf = Arrays.copyOf(oooOo0oArr, i + (i > 1024 ? 1024 : i));
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
            this.opCodes = (C2982OooOo0o[]) copyOf;
        }
        int Wja3o2vx62 = oooOo0o.Wja3o2vx62() + this.intArgsSize;
        int[] iArr = this.intArgs;
        int length = iArr.length;
        if (Wja3o2vx62 > length) {
            int i3 = length + (length > 1024 ? 1024 : length);
            if (i3 >= Wja3o2vx62) {
                Wja3o2vx62 = i3;
            }
            int[] copyOf2 = Arrays.copyOf(iArr, Wja3o2vx62);
            C8255OooO0o0.OooOO0o(copyOf2, "copyOf(this, newSize)");
            this.intArgs = copyOf2;
        }
        int DxDJysLV5r = oooOo0o.DxDJysLV5r() + this.objectArgsSize;
        Object[] objArr = this.objectArgs;
        int length2 = objArr.length;
        if (DxDJysLV5r > length2) {
            if (length2 <= 1024) {
                i2 = length2;
            }
            int i4 = length2 + i2;
            if (i4 >= DxDJysLV5r) {
                DxDJysLV5r = i4;
            }
            Object[] copyOf3 = Arrays.copyOf(objArr, DxDJysLV5r);
            C8255OooO0o0.OooOO0o(copyOf3, "copyOf(this, newSize)");
            this.objectArgs = copyOf3;
        }
        C2982OooOo0o[] oooOo0oArr2 = this.opCodes;
        int i5 = this.opCodesSize;
        this.opCodesSize = i5 + 1;
        oooOo0oArr2[i5] = oooOo0o;
        this.intArgsSize = oooOo0o.Wja3o2vx62() + this.intArgsSize;
        this.objectArgsSize = oooOo0o.DxDJysLV5r() + this.objectArgsSize;
    }
}
