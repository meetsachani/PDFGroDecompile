package oOOO0O0O.o00oO0O;

import androidx.compose.runtime.changelist.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3000OooO0O0;
import oOOO0O0O.o00oO0o.C3003OooO0o;
import oOOO0O0O.o00oO0o.C3060Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3066o00o0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

/* renamed from: oOOO0O0O.o00oO0O.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2989eyd3OXAZgV extends C2983OooOoO0 {
    private final HISPj7KHQ7 operations = new HISPj7KHQ7();
    private final HISPj7KHQ7 pendingOperations = new HISPj7KHQ7();

    public final void BsUTWEAMAI(C2996DxDJysLV5r dxDJysLV5r, C3066o00o0O o00o0o, C3003OooO0o oooO0o) {
        if (this.pendingOperations.OooO0oo()) {
            this.operations.OooO0o0(dxDJysLV5r, o00o0o, oooO0o);
        } else {
            C3000OooO0O0.DxDJysLV5r("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
            throw null;
        }
    }

    public final void DxDJysLV5r() {
        if (this.pendingOperations.OooO()) {
            this.pendingOperations.OooOO0O(this.operations);
        } else {
            C3000OooO0O0.DxDJysLV5r("Cannot end node insertion, there are no pending operations that can be realized.");
            throw null;
        }
    }

    public final String HISPj7KHQ7(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("FixupList instance containing " + this.operations.OooO0oO() + " operations");
        if (sb.length() > 0) {
            sb.append(":\n" + this.operations.HISPj7KHQ7(str));
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public final boolean R7N8DF4OVS() {
        return this.operations.OooO0oo();
    }

    public final void Wja3o2vx62() {
        this.pendingOperations.OooO0Oo();
        this.operations.OooO0Oo();
    }

    public final void cWbN6pumKk(Object obj, Function2 function2) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2980OooOo0 oooOo0 = C2980OooOo0.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(oooOo0);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 0, obj);
        C8255OooO0o0.OooOO0O(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        C8259OooOO0O.OooO0OO(2, function2);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 1, function2);
        if (hISPj7KHQ7.pushedIntMask != HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOo0.Wja3o2vx62()) || hISPj7KHQ7.pushedObjectMask != HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOo0.DxDJysLV5r())) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooOo0.Wja3o2vx62();
            int i = 0;
            for (int i2 = 0; i2 < Wja3o2vx62; i2++) {
                if (((1 << i2) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooOo0.BsUTWEAMAI(i2));
                    i++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooOo0.DxDJysLV5r();
            int i3 = 0;
            for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                if (((1 << i4) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooOo0.R7N8DF4OVS(i4));
                    i3++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooOo0);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i3, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void eyd3OXAZgV(Function0 function0, int i, C3060Wja3o2vx62 wja3o2vx62) {
        HISPj7KHQ7 hISPj7KHQ7;
        HISPj7KHQ7 hISPj7KHQ72;
        int i2 = i;
        C3060Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
        HISPj7KHQ7 hISPj7KHQ73 = this.operations;
        C2969OooO0oo oooO0oo = C2969OooO0oo.Wja3o2vx62;
        hISPj7KHQ73.OooOOO0(oooO0oo);
        C6887OooO0oo.OoooO0(hISPj7KHQ73, 0, function0);
        C6887OooO0oo.OoooO00(hISPj7KHQ73, 0, i2);
        int i3 = 1;
        C6887OooO0oo.OoooO0(hISPj7KHQ73, 1, wja3o2vx622);
        if (!(hISPj7KHQ73.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ73, oooO0oo.Wja3o2vx62()) && hISPj7KHQ73.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ73, oooO0oo.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooO0oo.Wja3o2vx62();
            int i4 = 0;
            int i5 = 0;
            while (i4 < Wja3o2vx62) {
                if (((i3 << i4) & hISPj7KHQ73.pushedIntMask) != 0) {
                    if (i5 > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooO0oo.BsUTWEAMAI(i4));
                    i5++;
                }
                i4++;
                i3 = 1;
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooO0oo.DxDJysLV5r();
            int i6 = 0;
            int i7 = 0;
            while (i7 < DxDJysLV5r) {
                if (((1 << i7) & hISPj7KHQ73.pushedObjectMask) != 0) {
                    if (i5 > 0) {
                        OooO0oO.append(", ");
                    }
                    hISPj7KHQ72 = hISPj7KHQ73;
                    OooO0oO.append(oooO0oo.R7N8DF4OVS(i7));
                    i6++;
                } else {
                    hISPj7KHQ72 = hISPj7KHQ73;
                }
                i7++;
                hISPj7KHQ73 = hISPj7KHQ72;
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooO0oo);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i5, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i6, " object arguments (", sb3, ").");
            throw null;
        }
        HISPj7KHQ7 hISPj7KHQ74 = this.pendingOperations;
        C2969OooO0oo oooO0oo2 = C2969OooO0oo.eyd3OXAZgV;
        hISPj7KHQ74.OooOOO0(oooO0oo2);
        C6887OooO0oo.OoooO00(hISPj7KHQ74, 0, i2);
        C6887OooO0oo.OoooO0(hISPj7KHQ74, 0, wja3o2vx622);
        if (!(hISPj7KHQ74.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ74, oooO0oo2.Wja3o2vx62()) && hISPj7KHQ74.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ74, oooO0oo2.DxDJysLV5r()))) {
            StringBuilder sb5 = new StringBuilder();
            int Wja3o2vx622 = oooO0oo2.Wja3o2vx62();
            int i8 = 0;
            for (int i9 = 0; i9 < Wja3o2vx622; i9++) {
                if (((1 << i9) & hISPj7KHQ74.pushedIntMask) != 0) {
                    if (i8 > 0) {
                        sb5.append(", ");
                    }
                    sb5.append(oooO0oo2.BsUTWEAMAI(i9));
                    i8++;
                }
            }
            String sb6 = sb5.toString();
            StringBuilder OooO0oO2 = OooOOO0.OooO0oO(sb6, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r2 = oooO0oo2.DxDJysLV5r();
            int i10 = 0;
            int i11 = 0;
            while (i11 < DxDJysLV5r2) {
                if (((1 << i11) & hISPj7KHQ74.pushedObjectMask) != 0) {
                    if (i8 > 0) {
                        OooO0oO2.append(", ");
                    }
                    hISPj7KHQ7 = hISPj7KHQ74;
                    OooO0oO2.append(oooO0oo2.R7N8DF4OVS(i11));
                    i10++;
                } else {
                    hISPj7KHQ7 = hISPj7KHQ74;
                }
                i11++;
                hISPj7KHQ74 = hISPj7KHQ7;
            }
            String sb7 = OooO0oO2.toString();
            C8255OooO0o0.OooOO0o(sb7, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb8 = new StringBuilder("Error while pushing ");
            sb8.append(oooO0oo2);
            sb8.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb8, i8, " int arguments (", sb6, ") and ");
            OooOOO0.OooOo0(sb8, i10, " object arguments (", sb7, ").");
            throw null;
        }
    }
}
