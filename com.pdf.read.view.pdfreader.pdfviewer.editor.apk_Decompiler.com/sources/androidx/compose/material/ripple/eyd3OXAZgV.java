package androidx.compose.material.ripple;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.Ooooo0o.C0891OooO0oO;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class eyd3OXAZgV implements C0891OooO0oO {
    private final boolean bounded;
    private final o00000O color;
    private final float radius;

    public eyd3OXAZgV(boolean z, float f, C3036Oooo0oO oooo0oO) {
        this.bounded = z;
        this.radius = f;
        this.color = oooo0oO;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v34, resolved type: androidx.compose.material.ripple.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: androidx.compose.material.ripple.HISPj7KHQ7} */
    /* JADX WARNING: type inference failed for: r1v18 */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x012e, code lost:
        if (r1 == oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()) goto L_0x0130;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.Ooooo0o.C0892OooO0oo HISPj7KHQ7(oOOO0O0O.OooooOO.C0932OooO0O0 r13, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r14) {
        /*
            r12 = this;
            java.lang.String r0 = "interactionSource"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            androidx.compose.runtime.DxDJysLV5r r14 = (androidx.compose.runtime.DxDJysLV5r) r14
            r0 = 988743187(0x3aef0613, float:0.0018236063)
            r14.o0ooOO0(r0)
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.material.ripple.BsUTWEAMAI.DxDJysLV5r()
            java.lang.Object r0 = r14.OooOOOO(r0)
            oOOO0O0O.oo000o.OooO00o r0 = (oOOO0O0O.oo000o.OooO00o) r0
            r1 = -1524341038(0xffffffffa52466d2, float:-1.425957E-16)
            r14.o0ooOO0(r1)
            oOOO0O0O.o00oO0o.o00000O r1 = r12.color
            java.lang.Object r1 = r1.getValue()
            oOOO0O0O.o00000Oo.OooOO0O r1 = (oOOO0O0O.o00000Oo.OooOO0O) r1
            long r1 = r1.OooO0oo()
            long r3 = oOOO0O0O.o00000Oo.OooOO0O.Unspecified
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L_0x003e
            oOOO0O0O.o00oO0o.o00000O r1 = r12.color
            java.lang.Object r1 = r1.getValue()
            oOOO0O0O.o00000Oo.OooOO0O r1 = (oOOO0O0O.o00000Oo.OooOO0O) r1
            long r1 = r1.OooO0oo()
            goto L_0x0042
        L_0x003e:
            long r1 = r0.Wja3o2vx62(r14)
        L_0x0042:
            r3 = 0
            r14.OooOo(r3)
            oOOO0O0O.o00000Oo.OooOO0O r4 = new oOOO0O0O.o00000Oo.OooOO0O
            r4.<init>(r1)
            oOOO0O0O.o00oO0o.Oooo0oO r8 = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(r4, r14)
            oOOO0O0O.oo000o.eyd3OXAZgV r0 = r0.HISPj7KHQ7(r14)
            oOOO0O0O.o00oO0o.Oooo0oO r9 = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(r0, r14)
            boolean r6 = r12.bounded
            float r7 = r12.radius
            r0 = r12
            oOOO0O0O.oo000o.Wja3o2vx62 r0 = (oOOO0O0O.oo000o.Wja3o2vx62) r0
            r1 = 331259447(0x13be9e37, float:4.8118755E-27)
            r14.o0ooOO0(r1)
            r1 = -1737891121(0xffffffff9869e2cf, float:-3.0229053E-24)
            r14.o0ooOO0(r1)
            oOOO0O0O.o00oO0o.OoooOo0 r1 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.cWbN6pumKk()
            java.lang.Object r1 = r14.OooOOOO(r1)
        L_0x0072:
            boolean r2 = r1 instanceof android.view.ViewGroup
            if (r2 != 0) goto L_0x00a5
            r2 = r1
            android.view.View r2 = (android.view.View) r2
            android.view.ViewParent r2 = r2.getParent()
            boolean r4 = r2 instanceof android.view.View
            if (r4 == 0) goto L_0x0088
            java.lang.String r1 = "parent"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r1)
            r1 = r2
            goto L_0x0072
        L_0x0088:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "Couldn't find a valid parent for "
            r13.<init>(r14)
            r13.append(r1)
            java.lang.String r14 = ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?"
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r13 = r13.toString()
            r14.<init>(r13)
            throw r14
        L_0x00a5:
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r14.OooOo(r3)
            r2 = 1643267286(0x61f244d6, float:5.5863403E20)
            r14.o0ooOO0(r2)
            boolean r2 = r1.isInEditMode()
            r4 = 0
            if (r2 == 0) goto L_0x00e6
            r1 = -3686552(0xffffffffffc7bf68, float:NaN)
            r14.o0ooOO0(r1)
            boolean r1 = r14.OooO0oO(r13)
            boolean r0 = r14.OooO0oO(r0)
            r0 = r0 | r1
            java.lang.Object r1 = r14.OooooOo()
            if (r0 != 0) goto L_0x00d2
            java.lang.Object r0 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r0) goto L_0x00da
        L_0x00d2:
            androidx.compose.material.ripple.Wja3o2vx62 r1 = new androidx.compose.material.ripple.Wja3o2vx62
            r1.<init>(r6, r7, r8, r9)
            r14.o000000(r1)
        L_0x00da:
            r14.OooOo(r3)
            androidx.compose.material.ripple.Wja3o2vx62 r1 = (androidx.compose.material.ripple.Wja3o2vx62) r1
            r14.OooOo(r3)
            r14.OooOo(r3)
            goto L_0x0143
        L_0x00e6:
            r14.OooOo(r3)
            int r2 = r1.getChildCount()
            r5 = r3
        L_0x00ee:
            if (r5 >= r2) goto L_0x00fc
            android.view.View r10 = r1.getChildAt(r5)
            boolean r11 = r10 instanceof oOOO0O0O.oo000o.BsUTWEAMAI
            if (r11 == 0) goto L_0x00f9
            goto L_0x00fd
        L_0x00f9:
            int r5 = r5 + 1
            goto L_0x00ee
        L_0x00fc:
            r10 = r4
        L_0x00fd:
            if (r10 != 0) goto L_0x0110
            oOOO0O0O.oo000o.BsUTWEAMAI r10 = new oOOO0O0O.oo000o.BsUTWEAMAI
            android.content.Context r2 = r1.getContext()
            java.lang.String r5 = "view.context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r5)
            r10.<init>(r2)
            r1.addView(r10)
        L_0x0110:
            r1 = -3686095(0xffffffffffc7c131, float:NaN)
            r14.o0ooOO0(r1)
            boolean r1 = r14.OooO0oO(r13)
            boolean r0 = r14.OooO0oO(r0)
            r0 = r0 | r1
            boolean r1 = r14.OooO0oO(r10)
            r0 = r0 | r1
            java.lang.Object r1 = r14.OooooOo()
            if (r0 != 0) goto L_0x0130
            java.lang.Object r0 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r0) goto L_0x013b
        L_0x0130:
            androidx.compose.material.ripple.HISPj7KHQ7 r1 = new androidx.compose.material.ripple.HISPj7KHQ7
            oOOO0O0O.oo000o.BsUTWEAMAI r10 = (oOOO0O0O.oo000o.BsUTWEAMAI) r10
            r5 = r1
            r5.<init>(r6, r7, r8, r9, r10)
            r14.o000000(r1)
        L_0x013b:
            r14.OooOo(r3)
            androidx.compose.material.ripple.HISPj7KHQ7 r1 = (androidx.compose.material.ripple.HISPj7KHQ7) r1
            r14.OooOo(r3)
        L_0x0143:
            androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1 r0 = new androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1
            r0.<init>(r13, r1, r4)
            oOOO0O0O.o00oO0o.C3017OooOo.DxDJysLV5r(r1, r13, r0, r14)
            r14.OooOo(r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.ripple.eyd3OXAZgV.HISPj7KHQ7(oOOO0O0O.OooooOO.OooO0O0, oOOO0O0O.o00oO0o.cWbN6pumKk):oOOO0O0O.Ooooo0o.OooO0oo");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eyd3OXAZgV)) {
            return false;
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        return this.bounded == eyd3oxazgv.bounded && C1482DxDJysLV5r.eyd3OXAZgV(this.radius, eyd3oxazgv.radius) && C8255OooO0o0.OooO0o(this.color, eyd3oxazgv.color);
    }

    public final int hashCode() {
        return this.color.hashCode() + C0810OooO0o.HISPj7KHQ7(this.radius, Boolean.hashCode(this.bounded) * 31, 31);
    }
}
