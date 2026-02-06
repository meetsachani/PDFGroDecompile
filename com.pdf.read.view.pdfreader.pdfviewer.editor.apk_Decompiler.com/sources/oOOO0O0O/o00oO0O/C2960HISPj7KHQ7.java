package oOOO0O0O.o00oO0O;

import androidx.compose.runtime.changelist.HISPj7KHQ7;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3001OooO0OO;
import oOOO0O0O.o00oO0o.C3002OooO0Oo;
import oOOO0O0O.o00oO0o.C3003OooO0o;
import oOOO0O0O.o00oO0o.C3033Oooo0OO;
import oOOO0O0O.o00oO0o.C3035Oooo0o0;
import oOOO0O0O.o00oO0o.C3055OoooooO;
import oOOO0O0O.o00oO0o.C3060Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3066o00o0O;
import oOOO0O0O.o00oO0o.o00O0O;
import oOOO0O0O.o0O0O00.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

/* renamed from: oOOO0O0O.o00oO0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C2960HISPj7KHQ7 extends C2983OooOoO0 {
    private final HISPj7KHQ7 operations = new HISPj7KHQ7();

    public final boolean BsUTWEAMAI() {
        return this.operations.OooO();
    }

    public final boolean DxDJysLV5r() {
        return this.operations.OooO0oo();
    }

    public final String HISPj7KHQ7(String str) {
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O("ChangeList instance containing ");
        OooOO0O.append(this.operations.OooO0oO());
        OooOO0O.append(" operations");
        if (OooOO0O.length() > 0) {
            OooOO0O.append(":\n");
            OooOO0O.append(this.operations.HISPj7KHQ7(str));
        }
        String sb = OooOO0O.toString();
        C8255OooO0o0.OooOO0o(sb, "StringBuilder().apply(builderAction).toString()");
        return sb;
    }

    public final void OooO(C2960HISPj7KHQ7 hISPj7KHQ7, eyd3OXAZgV eyd3oxazgv) {
        if (hISPj7KHQ7.operations.OooO()) {
            HISPj7KHQ7 hISPj7KHQ72 = this.operations;
            C2985R7N8DF4OVS r7n8df4ovs = C2985R7N8DF4OVS.HISPj7KHQ7;
            hISPj7KHQ72.OooOOO0(r7n8df4ovs);
            C6887OooO0oo.OoooO0(hISPj7KHQ72, 0, hISPj7KHQ7);
            C6887OooO0oo.OoooO0(hISPj7KHQ72, 1, eyd3oxazgv);
            if (hISPj7KHQ72.pushedIntMask != HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ72, r7n8df4ovs.Wja3o2vx62()) || hISPj7KHQ72.pushedObjectMask != HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ72, r7n8df4ovs.DxDJysLV5r())) {
                StringBuilder sb = new StringBuilder();
                int Wja3o2vx62 = r7n8df4ovs.Wja3o2vx62();
                int i = 0;
                for (int i2 = 0; i2 < Wja3o2vx62; i2++) {
                    if (((1 << i2) & hISPj7KHQ72.pushedIntMask) != 0) {
                        if (i > 0) {
                            sb.append(", ");
                        }
                        sb.append(r7n8df4ovs.BsUTWEAMAI(i2));
                        i++;
                    }
                }
                String sb2 = sb.toString();
                StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
                int DxDJysLV5r = r7n8df4ovs.DxDJysLV5r();
                int i3 = 0;
                for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                    if (((1 << i4) & hISPj7KHQ72.pushedObjectMask) != 0) {
                        if (i > 0) {
                            OooO0oO.append(", ");
                        }
                        OooO0oO.append(r7n8df4ovs.R7N8DF4OVS(i4));
                        i3++;
                    }
                }
                String sb3 = OooO0oO.toString();
                C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb4 = new StringBuilder("Error while pushing ");
                sb4.append(r7n8df4ovs);
                sb4.append(". Not all arguments were provided. Missing ");
                OooOOO0.OooOOo0(sb4, i, " int arguments (", sb2, ") and ");
                OooOOO0.OooOo0(sb4, i3, " object arguments (", sb3, ").");
                throw null;
            }
        }
    }

    public final void OooO00o() {
        this.operations.OooOO0o(C2984OyIbF7L6XB.HISPj7KHQ7);
    }

    public final void OooO0O0(eyd3OXAZgV eyd3oxazgv, C3060Wja3o2vx62 wja3o2vx62) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2962OooO00o oooO00o = C2962OooO00o.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(oooO00o);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 0, eyd3oxazgv);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 1, wja3o2vx62);
        if (hISPj7KHQ7.pushedIntMask != HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooO00o.Wja3o2vx62()) || hISPj7KHQ7.pushedObjectMask != HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooO00o.DxDJysLV5r())) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooO00o.Wja3o2vx62();
            int i = 0;
            for (int i2 = 0; i2 < Wja3o2vx62; i2++) {
                if (((1 << i2) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooO00o.BsUTWEAMAI(i2));
                    i++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooO00o.DxDJysLV5r();
            int i3 = 0;
            for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                if (((1 << i4) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooO00o.R7N8DF4OVS(i4));
                    i3++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooO00o);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i3, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void OooO0OO(Object[] objArr) {
        if (!(objArr.length == 0)) {
            HISPj7KHQ7 hISPj7KHQ7 = this.operations;
            C2963OooO0O0 oooO0O0 = C2963OooO0O0.HISPj7KHQ7;
            hISPj7KHQ7.OooOOO0(oooO0O0);
            C6887OooO0oo.OoooO0(hISPj7KHQ7, 0, objArr);
            if (hISPj7KHQ7.pushedIntMask != HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooO0O0.Wja3o2vx62()) || hISPj7KHQ7.pushedObjectMask != HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooO0O0.DxDJysLV5r())) {
                StringBuilder sb = new StringBuilder();
                int Wja3o2vx62 = oooO0O0.Wja3o2vx62();
                int i = 0;
                for (int i2 = 0; i2 < Wja3o2vx62; i2++) {
                    if (((1 << i2) & hISPj7KHQ7.pushedIntMask) != 0) {
                        if (i > 0) {
                            sb.append(", ");
                        }
                        sb.append(oooO0O0.BsUTWEAMAI(i2));
                        i++;
                    }
                }
                String sb2 = sb.toString();
                StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
                int DxDJysLV5r = oooO0O0.DxDJysLV5r();
                int i3 = 0;
                for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                    if (((1 << i4) & hISPj7KHQ7.pushedObjectMask) != 0) {
                        if (i > 0) {
                            OooO0oO.append(", ");
                        }
                        OooO0oO.append(oooO0O0.R7N8DF4OVS(i4));
                        i3++;
                    }
                }
                String sb3 = OooO0oO.toString();
                C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb4 = new StringBuilder("Error while pushing ");
                sb4.append(oooO0O0);
                sb4.append(". Not all arguments were provided. Missing ");
                OooOOO0.OooOOo0(sb4, i, " int arguments (", sb2, ") and ");
                OooOOO0.OooOo0(sb4, i3, " object arguments (", sb3, ").");
                throw null;
            }
        }
    }

    public final void OooO0Oo(Function1 function1, C3001OooO0OO oooO0OO) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2964OooO0OO oooO0OO2 = C2964OooO0OO.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(oooO0OO2);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 0, function1);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 1, oooO0OO);
        if (hISPj7KHQ7.pushedIntMask != HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooO0OO2.Wja3o2vx62()) || hISPj7KHQ7.pushedObjectMask != HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooO0OO2.DxDJysLV5r())) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooO0OO2.Wja3o2vx62();
            int i = 0;
            for (int i2 = 0; i2 < Wja3o2vx62; i2++) {
                if (((1 << i2) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooO0OO2.BsUTWEAMAI(i2));
                    i++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooO0OO2.DxDJysLV5r();
            int i3 = 0;
            for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                if (((1 << i4) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooO0OO2.R7N8DF4OVS(i4));
                    i3++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooO0OO2);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i3, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void OooO0o() {
        this.operations.OooOO0o(C2967OooO0o0.HISPj7KHQ7);
    }

    public final void OooO0o0() {
        this.operations.OooOO0o(C2965OooO0Oo.HISPj7KHQ7);
    }

    public final void OooO0oO(C3060Wja3o2vx62 wja3o2vx62) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2966OooO0o oooO0o = C2966OooO0o.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(oooO0o);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 0, wja3o2vx62);
        if (!(hISPj7KHQ7.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooO0o.Wja3o2vx62()) && hISPj7KHQ7.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooO0o.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooO0o.Wja3o2vx62();
            int i = 0;
            for (int i2 = 0; i2 < Wja3o2vx62; i2++) {
                if (((1 << i2) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooO0o.BsUTWEAMAI(i2));
                    i++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooO0o.DxDJysLV5r();
            int i3 = 0;
            for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                if (((1 << i4) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooO0o.R7N8DF4OVS(i4));
                    i3++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooO0o);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i3, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void OooO0oo() {
        this.operations.OooOO0o(C2968OooO0oO.HISPj7KHQ7);
    }

    public final void OooOO0(C3060Wja3o2vx62 wja3o2vx62, o00O0O o00o0o) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2961OooO oooO = C2961OooO.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(oooO);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 0, wja3o2vx62);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 1, o00o0o);
        if (!(hISPj7KHQ7.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooO.Wja3o2vx62()) && hISPj7KHQ7.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooO.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooO.Wja3o2vx62();
            int i = 0;
            for (int i2 = 0; i2 < Wja3o2vx62; i2++) {
                if (((1 << i2) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooO.BsUTWEAMAI(i2));
                    i++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooO.DxDJysLV5r();
            int i3 = 0;
            for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                if (((1 << i4) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooO.R7N8DF4OVS(i4));
                    i3++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooO);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i3, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void OooOO0O(C3060Wja3o2vx62 wja3o2vx62, o00O0O o00o0o, C2989eyd3OXAZgV eyd3oxazgv) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2970OooOO0 oooOO0 = C2970OooOO0.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(oooOO0);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 0, wja3o2vx62);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 1, o00o0o);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 2, eyd3oxazgv);
        if (!(hISPj7KHQ7.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOO0.Wja3o2vx62()) && hISPj7KHQ7.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOO0.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooOO0.Wja3o2vx62();
            int i = 0;
            for (int i2 = 0; i2 < Wja3o2vx62; i2++) {
                if (((1 << i2) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooOO0.BsUTWEAMAI(i2));
                    i++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooOO0.DxDJysLV5r();
            int i3 = 0;
            for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                if (((1 << i4) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooOO0.R7N8DF4OVS(i4));
                    i3++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooOO0);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i3, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void OooOO0o(int i) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2971OooOO0O oooOO0O = C2971OooOO0O.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(oooOO0O);
        C6887OooO0oo.OoooO00(hISPj7KHQ7, 0, i);
        if (!(hISPj7KHQ7.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOO0O.Wja3o2vx62()) && hISPj7KHQ7.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOO0O.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooOO0O.Wja3o2vx62();
            int i2 = 0;
            for (int i3 = 0; i3 < Wja3o2vx62; i3++) {
                if (((1 << i3) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooOO0O.BsUTWEAMAI(i3));
                    i2++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooOO0O.DxDJysLV5r();
            int i4 = 0;
            for (int i5 = 0; i5 < DxDJysLV5r; i5++) {
                if (((1 << i5) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i2 > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooOO0O.R7N8DF4OVS(i5));
                    i4++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooOO0O);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i2, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i4, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void OooOOO(C3055OoooooO ooooooO) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2974OooOOO0 oooOOO0 = C2974OooOOO0.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(oooOOO0);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 0, ooooooO);
        if (!(hISPj7KHQ7.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOOO0.Wja3o2vx62()) && hISPj7KHQ7.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOOO0.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooOOO0.Wja3o2vx62();
            int i = 0;
            for (int i2 = 0; i2 < Wja3o2vx62; i2++) {
                if (((1 << i2) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooOOO0.BsUTWEAMAI(i2));
                    i++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooOOO0.DxDJysLV5r();
            int i3 = 0;
            for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                if (((1 << i4) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooOOO0.R7N8DF4OVS(i4));
                    i3++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooOOO0);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i3, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void OooOOO0(int i, int i2, int i3) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2972OooOO0o oooOO0o = C2972OooOO0o.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(oooOO0o);
        C6887OooO0oo.OoooO00(hISPj7KHQ7, 1, i);
        C6887OooO0oo.OoooO00(hISPj7KHQ7, 0, i2);
        C6887OooO0oo.OoooO00(hISPj7KHQ7, 2, i3);
        if (!(hISPj7KHQ7.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOO0o.Wja3o2vx62()) && hISPj7KHQ7.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOO0o.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooOO0o.Wja3o2vx62();
            int i4 = 0;
            for (int i5 = 0; i5 < Wja3o2vx62; i5++) {
                if (((1 << i5) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i4 > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooOO0o.BsUTWEAMAI(i5));
                    i4++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooOO0o.DxDJysLV5r();
            int i6 = 0;
            for (int i7 = 0; i7 < DxDJysLV5r; i7++) {
                if (((1 << i7) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i4 > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooOO0o.R7N8DF4OVS(i7));
                    i6++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooOO0o);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i4, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i6, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void OooOOOO() {
        this.operations.OooOO0o(C2973OooOOO.HISPj7KHQ7);
    }

    public final void OooOOOo(int i, int i2) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2975OooOOOO oooOOOO = C2975OooOOOO.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(oooOOOO);
        C6887OooO0oo.OoooO00(hISPj7KHQ7, 0, i);
        C6887OooO0oo.OoooO00(hISPj7KHQ7, 1, i2);
        if (!(hISPj7KHQ7.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOOOO.Wja3o2vx62()) && hISPj7KHQ7.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOOOO.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooOOOO.Wja3o2vx62();
            int i3 = 0;
            for (int i4 = 0; i4 < Wja3o2vx62; i4++) {
                if (((1 << i4) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i3 > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooOOOO.BsUTWEAMAI(i4));
                    i3++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooOOOO.DxDJysLV5r();
            int i5 = 0;
            for (int i6 = 0; i6 < DxDJysLV5r; i6++) {
                if (((1 << i6) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i3 > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooOOOO.R7N8DF4OVS(i6));
                    i5++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooOOOO);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i3, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i5, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void OooOOo(Function0 function0) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2978OooOOo0 oooOOo0 = C2978OooOOo0.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(oooOOo0);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 0, function0);
        if (!(hISPj7KHQ7.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOOo0.Wja3o2vx62()) && hISPj7KHQ7.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOOo0.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooOOo0.Wja3o2vx62();
            int i = 0;
            for (int i2 = 0; i2 < Wja3o2vx62; i2++) {
                if (((1 << i2) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooOOo0.BsUTWEAMAI(i2));
                    i++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooOOo0.DxDJysLV5r();
            int i3 = 0;
            for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                if (((1 << i4) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooOOo0.R7N8DF4OVS(i4));
                    i3++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooOOo0);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i3, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void OooOOo0() {
        this.operations.OooOO0o(C2976OooOOOo.HISPj7KHQ7);
    }

    public final void OooOOoo() {
        this.operations.OooOO0o(C2977OooOOo.HISPj7KHQ7);
    }

    public final void OooOo(int i, Object obj) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2969OooO0oo oooO0oo = C2969OooO0oo.BsUTWEAMAI;
        hISPj7KHQ7.OooOOO0(oooO0oo);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 0, obj);
        C6887OooO0oo.OoooO00(hISPj7KHQ7, 0, i);
        if (!(hISPj7KHQ7.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooO0oo.Wja3o2vx62()) && hISPj7KHQ7.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooO0oo.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooO0oo.Wja3o2vx62();
            int i2 = 0;
            for (int i3 = 0; i3 < Wja3o2vx62; i3++) {
                if (((1 << i3) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooO0oo.BsUTWEAMAI(i3));
                    i2++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooO0oo.DxDJysLV5r();
            int i4 = 0;
            for (int i5 = 0; i5 < DxDJysLV5r; i5++) {
                if (((1 << i5) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i2 > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooO0oo.R7N8DF4OVS(i5));
                    i4++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooO0oo);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i2, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i4, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void OooOo0(Object obj, C3060Wja3o2vx62 wja3o2vx62, int i) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2969OooO0oo oooO0oo = C2969OooO0oo.DxDJysLV5r;
        hISPj7KHQ7.OooOOO0(oooO0oo);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 0, obj);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 1, wja3o2vx62);
        C6887OooO0oo.OoooO00(hISPj7KHQ7, 0, i);
        if (!(hISPj7KHQ7.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooO0oo.Wja3o2vx62()) && hISPj7KHQ7.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooO0oo.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooO0oo.Wja3o2vx62();
            int i2 = 0;
            for (int i3 = 0; i3 < Wja3o2vx62; i3++) {
                if (((1 << i3) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooO0oo.BsUTWEAMAI(i3));
                    i2++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooO0oo.DxDJysLV5r();
            int i4 = 0;
            for (int i5 = 0; i5 < DxDJysLV5r; i5++) {
                if (((1 << i5) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i2 > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooO0oo.R7N8DF4OVS(i5));
                    i4++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooO0oo);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i2, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i4, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void OooOo00(int i) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2979OooOOoo oooOOoo = C2979OooOOoo.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(oooOOoo);
        C6887OooO0oo.OoooO00(hISPj7KHQ7, 0, i);
        if (!(hISPj7KHQ7.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOOoo.Wja3o2vx62()) && hISPj7KHQ7.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOOoo.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooOOoo.Wja3o2vx62();
            int i2 = 0;
            for (int i3 = 0; i3 < Wja3o2vx62; i3++) {
                if (((1 << i3) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooOOoo.BsUTWEAMAI(i3));
                    i2++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooOOoo.DxDJysLV5r();
            int i4 = 0;
            for (int i5 = 0; i5 < DxDJysLV5r; i5++) {
                if (((1 << i5) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i2 > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooOOoo.R7N8DF4OVS(i5));
                    i4++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooOOoo);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i2, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i4, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void OooOo0O(Object obj) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        OooOo00 oooOo00 = OooOo00.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(oooOo00);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 0, obj);
        if (!(hISPj7KHQ7.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOo00.Wja3o2vx62()) && hISPj7KHQ7.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOo00.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooOo00.Wja3o2vx62();
            int i = 0;
            for (int i2 = 0; i2 < Wja3o2vx62; i2++) {
                if (((1 << i2) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooOo00.BsUTWEAMAI(i2));
                    i++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooOo00.DxDJysLV5r();
            int i3 = 0;
            for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                if (((1 << i4) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooOo00.R7N8DF4OVS(i4));
                    i3++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooOo00);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i3, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void OooOo0o(Object obj, Function2 function2) {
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

    public final void OooOoO0(int i) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2981OooOo0O oooOo0O = C2981OooOo0O.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(oooOo0O);
        C6887OooO0oo.OoooO00(hISPj7KHQ7, 0, i);
        if (!(hISPj7KHQ7.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOo0O.Wja3o2vx62()) && hISPj7KHQ7.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, oooOo0O.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = oooOo0O.Wja3o2vx62();
            int i2 = 0;
            for (int i3 = 0; i3 < Wja3o2vx62; i3++) {
                if (((1 << i3) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(oooOo0O.BsUTWEAMAI(i3));
                    i2++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = oooOo0O.DxDJysLV5r();
            int i4 = 0;
            for (int i5 = 0; i5 < DxDJysLV5r; i5++) {
                if (((1 << i5) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i2 > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(oooOo0O.R7N8DF4OVS(i5));
                    i4++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(oooOo0O);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i2, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i4, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void OyIbF7L6XB(C3033Oooo0OO oooo0OO, C3002OooO0Oo oooO0Oo, C3035Oooo0o0 oooo0o0, C3035Oooo0o0 oooo0o02) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2986SJowARcXwM sJowARcXwM = C2986SJowARcXwM.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(sJowARcXwM);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 0, oooo0OO);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 1, oooO0Oo);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 3, oooo0o02);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 2, oooo0o0);
        if (hISPj7KHQ7.pushedIntMask != HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, sJowARcXwM.Wja3o2vx62()) || hISPj7KHQ7.pushedObjectMask != HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, sJowARcXwM.DxDJysLV5r())) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = sJowARcXwM.Wja3o2vx62();
            int i = 0;
            for (int i2 = 0; i2 < Wja3o2vx62; i2++) {
                if (((1 << i2) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(sJowARcXwM.BsUTWEAMAI(i2));
                    i++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = sJowARcXwM.DxDJysLV5r();
            int i3 = 0;
            for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                if (((1 << i4) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(sJowARcXwM.R7N8DF4OVS(i4));
                    i3++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(sJowARcXwM);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i3, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void R7N8DF4OVS(int i) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2959DxDJysLV5r dxDJysLV5r = C2959DxDJysLV5r.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(dxDJysLV5r);
        C6887OooO0oo.OoooO00(hISPj7KHQ7, 0, i);
        if (!(hISPj7KHQ7.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, dxDJysLV5r.Wja3o2vx62()) && hISPj7KHQ7.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, dxDJysLV5r.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = dxDJysLV5r.Wja3o2vx62();
            int i2 = 0;
            for (int i3 = 0; i3 < Wja3o2vx62; i3++) {
                if (((1 << i3) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(dxDJysLV5r.BsUTWEAMAI(i3));
                    i2++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = dxDJysLV5r.DxDJysLV5r();
            int i4 = 0;
            for (int i5 = 0; i5 < DxDJysLV5r; i5++) {
                if (((1 << i5) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i2 > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(dxDJysLV5r.R7N8DF4OVS(i5));
                    i4++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(dxDJysLV5r);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i2, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i4, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void SJowARcXwM(ArrayList arrayList, eyd3OXAZgV eyd3oxazgv) {
        if (!arrayList.isEmpty()) {
            HISPj7KHQ7 hISPj7KHQ7 = this.operations;
            C2988cWbN6pumKk cwbn6pumkk = C2988cWbN6pumKk.HISPj7KHQ7;
            hISPj7KHQ7.OooOOO0(cwbn6pumkk);
            C6887OooO0oo.OoooO0(hISPj7KHQ7, 1, arrayList);
            C6887OooO0oo.OoooO0(hISPj7KHQ7, 0, eyd3oxazgv);
            if (hISPj7KHQ7.pushedIntMask != HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, cwbn6pumkk.Wja3o2vx62()) || hISPj7KHQ7.pushedObjectMask != HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, cwbn6pumkk.DxDJysLV5r())) {
                StringBuilder sb = new StringBuilder();
                int Wja3o2vx62 = cwbn6pumkk.Wja3o2vx62();
                int i = 0;
                for (int i2 = 0; i2 < Wja3o2vx62; i2++) {
                    if (((1 << i2) & hISPj7KHQ7.pushedIntMask) != 0) {
                        if (i > 0) {
                            sb.append(", ");
                        }
                        sb.append(cwbn6pumkk.BsUTWEAMAI(i2));
                        i++;
                    }
                }
                String sb2 = sb.toString();
                StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
                int DxDJysLV5r = cwbn6pumkk.DxDJysLV5r();
                int i3 = 0;
                for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                    if (((1 << i4) & hISPj7KHQ7.pushedObjectMask) != 0) {
                        if (i > 0) {
                            OooO0oO.append(", ");
                        }
                        OooO0oO.append(cwbn6pumkk.R7N8DF4OVS(i4));
                        i3++;
                    }
                }
                String sb3 = OooO0oO.toString();
                C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
                StringBuilder sb4 = new StringBuilder("Error while pushing ");
                sb4.append(cwbn6pumkk);
                sb4.append(". Not all arguments were provided. Missing ");
                OooOOO0.OooOOo0(sb4, i, " int arguments (", sb2, ") and ");
                OooOOO0.OooOo0(sb4, i3, " object arguments (", sb3, ").");
                throw null;
            }
        }
    }

    public final void Wja3o2vx62() {
        this.operations.OooO0Oo();
    }

    public final void cWbN6pumKk(C3060Wja3o2vx62 wja3o2vx62, Object obj) {
        HISPj7KHQ7 hISPj7KHQ7 = this.operations;
        C2958BsUTWEAMAI bsUTWEAMAI = C2958BsUTWEAMAI.HISPj7KHQ7;
        hISPj7KHQ7.OooOOO0(bsUTWEAMAI);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 0, wja3o2vx62);
        C6887OooO0oo.OoooO0(hISPj7KHQ7, 1, obj);
        if (!(hISPj7KHQ7.pushedIntMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, bsUTWEAMAI.Wja3o2vx62()) && hISPj7KHQ7.pushedObjectMask == HISPj7KHQ7.Wja3o2vx62(hISPj7KHQ7, bsUTWEAMAI.DxDJysLV5r()))) {
            StringBuilder sb = new StringBuilder();
            int Wja3o2vx62 = bsUTWEAMAI.Wja3o2vx62();
            int i = 0;
            for (int i2 = 0; i2 < Wja3o2vx62; i2++) {
                if (((1 << i2) & hISPj7KHQ7.pushedIntMask) != 0) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(bsUTWEAMAI.BsUTWEAMAI(i2));
                    i++;
                }
            }
            String sb2 = sb.toString();
            StringBuilder OooO0oO = OooOOO0.OooO0oO(sb2, "StringBuilder().apply(builderAction).toString()");
            int DxDJysLV5r = bsUTWEAMAI.DxDJysLV5r();
            int i3 = 0;
            for (int i4 = 0; i4 < DxDJysLV5r; i4++) {
                if (((1 << i4) & hISPj7KHQ7.pushedObjectMask) != 0) {
                    if (i > 0) {
                        OooO0oO.append(", ");
                    }
                    OooO0oO.append(bsUTWEAMAI.R7N8DF4OVS(i4));
                    i3++;
                }
            }
            String sb3 = OooO0oO.toString();
            C8255OooO0o0.OooOO0o(sb3, "StringBuilder().apply(builderAction).toString()");
            StringBuilder sb4 = new StringBuilder("Error while pushing ");
            sb4.append(bsUTWEAMAI);
            sb4.append(". Not all arguments were provided. Missing ");
            OooOOO0.OooOOo0(sb4, i, " int arguments (", sb2, ") and ");
            OooOOO0.OooOo0(sb4, i3, " object arguments (", sb3, ").");
            throw null;
        }
    }

    public final void eyd3OXAZgV(C2996DxDJysLV5r dxDJysLV5r, C3066o00o0O o00o0o, C3003OooO0o oooO0o) {
        this.operations.OooO0o0(dxDJysLV5r, o00o0o, oooO0o);
    }
}
