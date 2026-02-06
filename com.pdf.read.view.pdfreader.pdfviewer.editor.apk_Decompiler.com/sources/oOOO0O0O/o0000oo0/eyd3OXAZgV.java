package oOOO0O0O.o0000Oo0;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class eyd3OXAZgV extends C1219HISPj7KHQ7 {
    private static final ResolvedTextDirection DirectionEnd = ResolvedTextDirection.Ltr;
    private static final ResolvedTextDirection DirectionStart = ResolvedTextDirection.Rtl;
    /* access modifiers changed from: private */
    public static eyd3OXAZgV lineInstance;
    private OooOO0O layoutResult;

    public final int[] DxDJysLV5r(int i) {
        int i2;
        if (eyd3OXAZgV().length() <= 0 || i <= 0) {
            return null;
        }
        if (i > eyd3OXAZgV().length()) {
            OooOO0O oooOO0O = this.layoutResult;
            if (oooOO0O != null) {
                i2 = oooOO0O.OooO0o0(eyd3OXAZgV().length());
            } else {
                C8255OooO0o0.Ooooo00("layoutResult");
                throw null;
            }
        } else {
            OooOO0O oooOO0O2 = this.layoutResult;
            if (oooOO0O2 != null) {
                int OooO0o0 = oooOO0O2.OooO0o0(i);
                i2 = cWbN6pumKk(OooO0o0, DirectionEnd) + 1 == i ? OooO0o0 : OooO0o0 - 1;
            } else {
                C8255OooO0o0.Ooooo00("layoutResult");
                throw null;
            }
        }
        if (i2 < 0) {
            return null;
        }
        return Wja3o2vx62(cWbN6pumKk(i2, DirectionStart), cWbN6pumKk(i2, DirectionEnd) + 1);
    }

    public final int[] HISPj7KHQ7(int i) {
        int i2;
        if (eyd3OXAZgV().length() <= 0 || i >= eyd3OXAZgV().length()) {
            return null;
        }
        if (i < 0) {
            OooOO0O oooOO0O = this.layoutResult;
            if (oooOO0O != null) {
                i2 = oooOO0O.OooO0o0(0);
            } else {
                C8255OooO0o0.Ooooo00("layoutResult");
                throw null;
            }
        } else {
            OooOO0O oooOO0O2 = this.layoutResult;
            if (oooOO0O2 != null) {
                int OooO0o0 = oooOO0O2.OooO0o0(i);
                i2 = cWbN6pumKk(OooO0o0, DirectionStart) == i ? OooO0o0 : OooO0o0 + 1;
            } else {
                C8255OooO0o0.Ooooo00("layoutResult");
                throw null;
            }
        }
        OooOO0O oooOO0O3 = this.layoutResult;
        if (oooOO0O3 == null) {
            C8255OooO0o0.Ooooo00("layoutResult");
            throw null;
        } else if (i2 >= oooOO0O3.OooO0O0()) {
            return null;
        } else {
            return Wja3o2vx62(cWbN6pumKk(i2, DirectionStart), cWbN6pumKk(i2, DirectionEnd) + 1);
        }
    }

    public final void SJowARcXwM(String str, OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(str, "text");
        C8255OooO0o0.OooOOO0(oooOO0O, "layoutResult");
        this.HISPj7KHQ7 = str;
        this.layoutResult = oooOO0O;
    }

    public final int cWbN6pumKk(int i, ResolvedTextDirection resolvedTextDirection) {
        OooOO0O oooOO0O = this.layoutResult;
        if (oooOO0O != null) {
            int OooO = oooOO0O.OooO(i);
            OooOO0O oooOO0O2 = this.layoutResult;
            if (oooOO0O2 == null) {
                C8255OooO0o0.Ooooo00("layoutResult");
                throw null;
            } else if (resolvedTextDirection != oooOO0O2.OooOOO0(OooO)) {
                OooOO0O oooOO0O3 = this.layoutResult;
                if (oooOO0O3 != null) {
                    return oooOO0O3.OooO(i);
                }
                C8255OooO0o0.Ooooo00("layoutResult");
                throw null;
            } else {
                OooOO0O oooOO0O4 = this.layoutResult;
                if (oooOO0O4 != null) {
                    return OooOO0O.OooO0Oo(oooOO0O4, i) - 1;
                }
                C8255OooO0o0.Ooooo00("layoutResult");
                throw null;
            }
        } else {
            C8255OooO0o0.Ooooo00("layoutResult");
            throw null;
        }
    }
}
