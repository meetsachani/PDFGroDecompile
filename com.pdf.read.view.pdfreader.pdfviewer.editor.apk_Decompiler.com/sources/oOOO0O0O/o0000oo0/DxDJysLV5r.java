package oOOO0O0O.o0000Oo0;

import android.graphics.Rect;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class DxDJysLV5r extends C1219HISPj7KHQ7 {
    private static final ResolvedTextDirection DirectionEnd = ResolvedTextDirection.Ltr;
    private static final ResolvedTextDirection DirectionStart = ResolvedTextDirection.Rtl;
    /* access modifiers changed from: private */
    public static DxDJysLV5r pageInstance;
    private OooOO0O layoutResult;
    private androidx.compose.ui.semantics.DxDJysLV5r node;
    private Rect tempRect = new Rect();

    public final int[] DxDJysLV5r(int i) {
        int i2;
        if (eyd3OXAZgV().length() <= 0 || i <= 0) {
            return null;
        }
        try {
            androidx.compose.ui.semantics.DxDJysLV5r dxDJysLV5r = this.node;
            if (dxDJysLV5r != null) {
                int OoooOO0 = C8275HISPj7KHQ7.OoooOO0(dxDJysLV5r.DxDJysLV5r().SJowARcXwM());
                int length = eyd3OXAZgV().length();
                if (length <= i) {
                    i = length;
                }
                OooOO0O oooOO0O = this.layoutResult;
                if (oooOO0O != null) {
                    int OooO0o0 = oooOO0O.OooO0o0(i);
                    OooOO0O oooOO0O2 = this.layoutResult;
                    if (oooOO0O2 != null) {
                        float OooOO0 = oooOO0O2.OooOO0(OooO0o0) - ((float) OoooOO0);
                        if (OooOO0 > 0.0f) {
                            OooOO0O oooOO0O3 = this.layoutResult;
                            if (oooOO0O3 != null) {
                                i2 = oooOO0O3.OooO0o(OooOO0);
                            } else {
                                C8255OooO0o0.Ooooo00("layoutResult");
                                throw null;
                            }
                        } else {
                            i2 = 0;
                        }
                        if (i == eyd3OXAZgV().length() && i2 < OooO0o0) {
                            i2++;
                        }
                        return Wja3o2vx62(cWbN6pumKk(i2, DirectionStart), i);
                    }
                    C8255OooO0o0.Ooooo00("layoutResult");
                    throw null;
                }
                C8255OooO0o0.Ooooo00("layoutResult");
                throw null;
            }
            C8255OooO0o0.Ooooo00("node");
            throw null;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int[] HISPj7KHQ7(int i) {
        int OooO0O0;
        if (eyd3OXAZgV().length() <= 0 || i >= eyd3OXAZgV().length()) {
            return null;
        }
        try {
            androidx.compose.ui.semantics.DxDJysLV5r dxDJysLV5r = this.node;
            if (dxDJysLV5r != null) {
                int OoooOO0 = C8275HISPj7KHQ7.OoooOO0(dxDJysLV5r.DxDJysLV5r().SJowARcXwM());
                if (i <= 0) {
                    i = 0;
                }
                OooOO0O oooOO0O = this.layoutResult;
                if (oooOO0O != null) {
                    int OooO0o0 = oooOO0O.OooO0o0(i);
                    OooOO0O oooOO0O2 = this.layoutResult;
                    if (oooOO0O2 != null) {
                        float OooOO0 = oooOO0O2.OooOO0(OooO0o0) + ((float) OoooOO0);
                        OooOO0O oooOO0O3 = this.layoutResult;
                        if (oooOO0O3 != null) {
                            if (OooOO0 < oooOO0O3.OooOO0(oooOO0O3.OooO0O0() - 1)) {
                                OooOO0O oooOO0O4 = this.layoutResult;
                                if (oooOO0O4 != null) {
                                    OooO0O0 = oooOO0O4.OooO0o(OooOO0);
                                } else {
                                    C8255OooO0o0.Ooooo00("layoutResult");
                                    throw null;
                                }
                            } else {
                                OooOO0O oooOO0O5 = this.layoutResult;
                                if (oooOO0O5 != null) {
                                    OooO0O0 = oooOO0O5.OooO0O0();
                                } else {
                                    C8255OooO0o0.Ooooo00("layoutResult");
                                    throw null;
                                }
                            }
                            return Wja3o2vx62(i, cWbN6pumKk(OooO0O0 - 1, DirectionEnd) + 1);
                        }
                        C8255OooO0o0.Ooooo00("layoutResult");
                        throw null;
                    }
                    C8255OooO0o0.Ooooo00("layoutResult");
                    throw null;
                }
                C8255OooO0o0.Ooooo00("layoutResult");
                throw null;
            }
            C8255OooO0o0.Ooooo00("node");
            throw null;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final void SJowARcXwM(String str, OooOO0O oooOO0O, androidx.compose.ui.semantics.DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(str, "text");
        C8255OooO0o0.OooOOO0(oooOO0O, "layoutResult");
        this.HISPj7KHQ7 = str;
        this.layoutResult = oooOO0O;
        this.node = dxDJysLV5r;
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
