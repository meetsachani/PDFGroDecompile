package oOOO0O0O.oOooo0o;

import androidx.navigation.serialization.eyd3OXAZgV;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.oOooo0o.OooOOO0  reason: case insensitive filesystem */
public final class C3499OooOOO0 {
    private final int enterAnim;
    private final int exitAnim;
    private final int popEnterAnim;
    private final int popExitAnim;
    private final int popUpToId;
    private final boolean popUpToInclusive;
    private String popUpToRoute;
    private KClass<?> popUpToRouteClass;
    private Object popUpToRouteObject;
    private final boolean popUpToSaveState;
    private final boolean restoreState;
    private final boolean singleTop;

    public C3499OooOOO0(boolean z, boolean z2, int i, boolean z3, boolean z4, int i2, int i3, int i4, int i5) {
        this.singleTop = z;
        this.restoreState = z2;
        this.popUpToId = i;
        this.popUpToInclusive = z3;
        this.popUpToSaveState = z4;
        this.enterAnim = i2;
        this.exitAnim = i3;
        this.popEnterAnim = i4;
        this.popExitAnim = i5;
    }

    public final int BsUTWEAMAI() {
        return this.popUpToId;
    }

    public final int DxDJysLV5r() {
        return this.popExitAnim;
    }

    public final int HISPj7KHQ7() {
        return this.enterAnim;
    }

    public final boolean OooO00o() {
        return this.singleTop;
    }

    public final boolean OooO0O0() {
        return this.popUpToSaveState;
    }

    public final boolean OooO0OO() {
        return this.restoreState;
    }

    public final boolean OyIbF7L6XB() {
        return this.popUpToInclusive;
    }

    public final String R7N8DF4OVS() {
        return this.popUpToRoute;
    }

    public final Object SJowARcXwM() {
        return this.popUpToRouteObject;
    }

    public final int Wja3o2vx62() {
        return this.exitAnim;
    }

    public final KClass cWbN6pumKk() {
        return this.popUpToRouteClass;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3499OooOOO0)) {
            return false;
        }
        C3499OooOOO0 oooOOO0 = (C3499OooOOO0) obj;
        return this.singleTop == oooOOO0.singleTop && this.restoreState == oooOOO0.restoreState && this.popUpToId == oooOOO0.popUpToId && C8255OooO0o0.OooO0o(this.popUpToRoute, oooOOO0.popUpToRoute) && C8255OooO0o0.OooO0o(this.popUpToRouteClass, oooOOO0.popUpToRouteClass) && C8255OooO0o0.OooO0o(this.popUpToRouteObject, oooOOO0.popUpToRouteObject) && this.popUpToInclusive == oooOOO0.popUpToInclusive && this.popUpToSaveState == oooOOO0.popUpToSaveState && this.enterAnim == oooOOO0.enterAnim && this.exitAnim == oooOOO0.exitAnim && this.popEnterAnim == oooOOO0.popEnterAnim && this.popExitAnim == oooOOO0.popExitAnim;
    }

    public final int eyd3OXAZgV() {
        return this.popEnterAnim;
    }

    public final int hashCode() {
        int i = (((((this.singleTop ? 1 : 0) * true) + (this.restoreState ? 1 : 0)) * 31) + this.popUpToId) * 31;
        String str = this.popUpToRoute;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        KClass<?> kClass = this.popUpToRouteClass;
        int hashCode2 = (hashCode + (kClass != null ? kClass.hashCode() : 0)) * 31;
        Object obj = this.popUpToRouteObject;
        if (obj != null) {
            i2 = obj.hashCode();
        }
        return ((((((((((((hashCode2 + i2) * 31) + (this.popUpToInclusive ? 1 : 0)) * 31) + (this.popUpToSaveState ? 1 : 0)) * 31) + this.enterAnim) * 31) + this.exitAnim) * 31) + this.popEnterAnim) * 31) + this.popExitAnim;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C3499OooOOO0.class.getSimpleName());
        sb.append("(");
        if (this.singleTop) {
            sb.append("launchSingleTop ");
        }
        if (this.restoreState) {
            sb.append("restoreState ");
        }
        String str = this.popUpToRoute;
        if (!((str == null && this.popUpToId == -1) || str == null)) {
            sb.append("popUpTo(");
            String str2 = this.popUpToRoute;
            if (str2 != null) {
                sb.append(str2);
            } else {
                KClass<?> kClass = this.popUpToRouteClass;
                if (kClass != null) {
                    sb.append(kClass);
                } else {
                    Object obj = this.popUpToRouteObject;
                    if (obj != null) {
                        sb.append(obj);
                    } else {
                        sb.append("0x");
                        sb.append(Integer.toHexString(this.popUpToId));
                    }
                }
            }
            if (this.popUpToInclusive) {
                sb.append(" inclusive");
            }
            if (this.popUpToSaveState) {
                sb.append(" saveState");
            }
            sb.append(")");
        }
        if (!(this.enterAnim == -1 && this.exitAnim == -1 && this.popEnterAnim == -1 && this.popExitAnim == -1)) {
            sb.append("anim(enterAnim=0x");
            sb.append(Integer.toHexString(this.enterAnim));
            sb.append(" exitAnim=0x");
            sb.append(Integer.toHexString(this.exitAnim));
            sb.append(" popEnterAnim=0x");
            sb.append(Integer.toHexString(this.popEnterAnim));
            sb.append(" popExitAnim=0x");
            sb.append(Integer.toHexString(this.popExitAnim));
            sb.append(")");
        }
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "sb.toString()");
        return sb2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C3499OooOOO0(boolean r13, boolean r14, java.lang.String r15, boolean r16, boolean r17, int r18, int r19, int r20, int r21) {
        /*
            r12 = this;
            r0 = r15
            int r1 = androidx.navigation.cWbN6pumKk.o0000OO0
            if (r0 == 0) goto L_0x000c
            java.lang.String r1 = "android-app://androidx.navigation/"
            java.lang.String r1 = r1.concat(r15)
            goto L_0x000e
        L_0x000c:
            java.lang.String r1 = ""
        L_0x000e:
            int r5 = r1.hashCode()
            r2 = r12
            r3 = r13
            r4 = r14
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r11 = r21
            r2.<init>((boolean) r3, (boolean) r4, (int) r5, (boolean) r6, (boolean) r7, (int) r8, (int) r9, (int) r10, (int) r11)
            r1 = r12
            r1.popUpToRoute = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOooo0o.C3499OooOOO0.<init>(boolean, boolean, java.lang.String, boolean, boolean, int, int, int, int):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C3499OooOOO0(boolean z, boolean z2, KClass kClass, boolean z3, boolean z4, int i, int i2, int i3, int i4) {
        this(z, z2, eyd3OXAZgV.HISPj7KHQ7(C8368OooOo0o.OoooOoO(kClass)), z3, z4, i, i2, i3, i4);
        C8255OooO0o0.OooOO0(kClass);
        this.popUpToRouteClass = kClass;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C3499OooOOO0(boolean z, boolean z2, Object obj, boolean z3, boolean z4, int i, int i2, int i3, int i4) {
        this(z, z2, eyd3OXAZgV.HISPj7KHQ7(C8368OooOo0o.OoooOoO(C8256OooO0oO.Wja3o2vx62(obj.getClass()))), z3, z4, i, i2, i3, i4);
        C8255OooO0o0.OooOOO0(obj, "popUpToRouteObject");
        this.popUpToRouteObject = obj;
    }
}
