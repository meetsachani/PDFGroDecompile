package androidx.compose.ui.focus;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000O.HISPj7KHQ7;
import oOOO0O0O.o00000O.OooOOO;
import oOOO0O0O.o00000O.OooOOO0;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;

public abstract class SJowARcXwM {
    private static final String InvalidFocusDirection = "This function should only be used for 1-D focus search";
    private static final String NoActiveChild = "ActiveParent must have a focusedChild";

    public static final boolean BsUTWEAMAI(DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, int i, Function1 function1) {
        if (dxDJysLV5r.OooO() == FocusStateImpl.ActiveParent || dxDJysLV5r.OooO() == FocusStateImpl.DeactivatedParent) {
            dxDJysLV5r.OooO0O0().OooOOo0(new OyIbF7L6XB(4));
            if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Next)) {
                BsUTWEAMAI OooO0O0 = dxDJysLV5r.OooO0O0();
                C8301R7N8DF4OVS r7n8df4ovs = new C8301R7N8DF4OVS(0, OooO0O0.OooO0Oo() - 1, 1);
                int HISPj7KHQ7 = r7n8df4ovs.HISPj7KHQ7();
                int DxDJysLV5r = r7n8df4ovs.DxDJysLV5r();
                if (HISPj7KHQ7 <= DxDJysLV5r) {
                    boolean z = false;
                    while (true) {
                        if (z) {
                            DxDJysLV5r dxDJysLV5r3 = (DxDJysLV5r) OooO0O0.OooO0OO()[HISPj7KHQ7];
                            if (OooOOO0.BsUTWEAMAI(dxDJysLV5r3) && Wja3o2vx62(dxDJysLV5r3, function1)) {
                                return true;
                            }
                        }
                        if (C8255OooO0o0.OooO0o(OooO0O0.OooO0OO()[HISPj7KHQ7], dxDJysLV5r2)) {
                            z = true;
                        }
                        if (HISPj7KHQ7 == DxDJysLV5r) {
                            break;
                        }
                        HISPj7KHQ7++;
                    }
                }
            } else if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Previous)) {
                BsUTWEAMAI OooO0O02 = dxDJysLV5r.OooO0O0();
                C8301R7N8DF4OVS r7n8df4ovs2 = new C8301R7N8DF4OVS(0, OooO0O02.OooO0Oo() - 1, 1);
                int HISPj7KHQ72 = r7n8df4ovs2.HISPj7KHQ7();
                int DxDJysLV5r2 = r7n8df4ovs2.DxDJysLV5r();
                if (HISPj7KHQ72 <= DxDJysLV5r2) {
                    boolean z2 = false;
                    while (true) {
                        if (z2) {
                            DxDJysLV5r dxDJysLV5r4 = (DxDJysLV5r) OooO0O02.OooO0OO()[DxDJysLV5r2];
                            if (OooOOO0.BsUTWEAMAI(dxDJysLV5r4) && HISPj7KHQ7(dxDJysLV5r4, function1)) {
                                return true;
                            }
                        }
                        if (C8255OooO0o0.OooO0o(OooO0O02.OooO0OO()[DxDJysLV5r2], dxDJysLV5r2)) {
                            z2 = true;
                        }
                        if (DxDJysLV5r2 == HISPj7KHQ72) {
                            break;
                        }
                        DxDJysLV5r2--;
                    }
                }
            } else {
                throw new IllegalStateException(InvalidFocusDirection.toString());
            }
            if (HISPj7KHQ7.OyIbF7L6XB(i, HISPj7KHQ7.Next) || dxDJysLV5r.OooO() == FocusStateImpl.DeactivatedParent || dxDJysLV5r.OooOOo0() == null) {
                return false;
            }
            return ((Boolean) function1.invoke(dxDJysLV5r)).booleanValue();
        }
        throw new IllegalStateException("This function should only be used within a parent that has focus.".toString());
    }

    public static final boolean DxDJysLV5r(DxDJysLV5r dxDJysLV5r, Function1 function1) {
        dxDJysLV5r.OooO0O0().OooOOo0(new OyIbF7L6XB(4));
        BsUTWEAMAI OooO0O0 = dxDJysLV5r.OooO0O0();
        int OooO0Oo = OooO0O0.OooO0Oo();
        if (OooO0Oo <= 0) {
            return false;
        }
        int i = OooO0Oo - 1;
        Object[] OooO0OO = OooO0O0.OooO0OO();
        do {
            DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) OooO0OO[i];
            if (OooOOO0.BsUTWEAMAI(dxDJysLV5r2) && HISPj7KHQ7(dxDJysLV5r2, function1)) {
                return true;
            }
            i--;
        } while (i >= 0);
        return false;
    }

    public static final boolean HISPj7KHQ7(DxDJysLV5r dxDJysLV5r, Function1 function1) {
        FocusStateImpl OooO = dxDJysLV5r.OooO();
        int[] iArr = OooOOO.HISPj7KHQ7;
        switch (iArr[OooO.ordinal()]) {
            case 1:
            case 2:
                DxDJysLV5r OooOO0 = dxDJysLV5r.OooOO0();
                if (OooOO0 != null) {
                    switch (iArr[OooOO0.OooO().ordinal()]) {
                        case 1:
                            if (HISPj7KHQ7(OooOO0, function1) || ((Boolean) function1.invoke(OooOO0)).booleanValue()) {
                                return true;
                            }
                        case 2:
                            if (HISPj7KHQ7(OooOO0, function1) || eyd3OXAZgV(dxDJysLV5r, OooOO0, HISPj7KHQ7.Previous, function1)) {
                                return true;
                            }
                        case 3:
                        case 4:
                            return eyd3OXAZgV(dxDJysLV5r, OooOO0, HISPj7KHQ7.Previous, function1);
                        case 5:
                        case 6:
                            throw new IllegalStateException(NoActiveChild.toString());
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                } else {
                    throw new IllegalStateException(NoActiveChild.toString());
                }
            case 3:
            case 4:
            case 5:
                return DxDJysLV5r(dxDJysLV5r, function1);
            case 6:
                if (DxDJysLV5r(dxDJysLV5r, function1) || ((Boolean) function1.invoke(dxDJysLV5r)).booleanValue()) {
                    return true;
                }
            default:
                throw new NoWhenBranchMatchedException();
        }
        return false;
    }

    public static final boolean Wja3o2vx62(DxDJysLV5r dxDJysLV5r, Function1 function1) {
        switch (OooOOO.HISPj7KHQ7[dxDJysLV5r.OooO().ordinal()]) {
            case 1:
            case 2:
                DxDJysLV5r OooOO0 = dxDJysLV5r.OooOO0();
                if (OooOO0 == null) {
                    throw new IllegalStateException(NoActiveChild.toString());
                } else if (!Wja3o2vx62(OooOO0, function1) && !eyd3OXAZgV(dxDJysLV5r, OooOO0, HISPj7KHQ7.Next, function1)) {
                    return false;
                }
            case 3:
            case 4:
            case 5:
                dxDJysLV5r.OooO0O0().OooOOo0(new OyIbF7L6XB(4));
                BsUTWEAMAI OooO0O0 = dxDJysLV5r.OooO0O0();
                int OooO0Oo = OooO0O0.OooO0Oo();
                if (OooO0Oo <= 0) {
                    return false;
                }
                Object[] OooO0OO = OooO0O0.OooO0OO();
                int i = 0;
                do {
                    DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) OooO0OO[i];
                    if (OooOOO0.BsUTWEAMAI(dxDJysLV5r2) && Wja3o2vx62(dxDJysLV5r2, function1)) {
                        break;
                    } else {
                        i++;
                    }
                } while (i < OooO0Oo);
                return false;
            case 6:
                return ((Boolean) function1.invoke(dxDJysLV5r)).booleanValue();
            default:
                throw new NoWhenBranchMatchedException();
        }
        return true;
    }

    public static final boolean eyd3OXAZgV(DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, int i, Function1 function1) {
        if (BsUTWEAMAI(dxDJysLV5r, dxDJysLV5r2, i, function1)) {
            return true;
        }
        Boolean bool = (Boolean) C8255OooO0o0.OoooOOO(dxDJysLV5r, i, new OneDimensionalFocusSearchKt$generateAndSearchChildren$1(dxDJysLV5r, dxDJysLV5r2, i, function1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
