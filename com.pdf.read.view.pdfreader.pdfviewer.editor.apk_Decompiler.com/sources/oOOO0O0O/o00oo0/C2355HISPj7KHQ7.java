package oOOO0O0O.o00Oo0;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.text.BreakIterator;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.o0000oo0.C1377OooO0oO;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o00Oo0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C2355HISPj7KHQ7 {
    private DxDJysLV5r annotatedString;
    private final OooOO0O layoutResult;
    private final C1377OooO0oO offsetMapping;
    private final long originalSelection;
    private final DxDJysLV5r originalText;
    private long selection;
    private final OooOOO state;

    public C2355HISPj7KHQ7(DxDJysLV5r dxDJysLV5r, long j, OooOO0O oooOO0O, C1377OooO0oO oooO0oO, OooOOO oooOOO) {
        this.originalText = dxDJysLV5r;
        this.originalSelection = j;
        this.layoutResult = oooOO0O;
        this.offsetMapping = oooO0oO;
        this.state = oooOOO;
        this.selection = j;
        this.annotatedString = dxDJysLV5r;
    }

    public final Integer BsUTWEAMAI() {
        OooOO0O oooOO0O = this.layoutResult;
        if (oooOO0O == null) {
            return null;
        }
        C1377OooO0oO oooO0oO = this.offsetMapping;
        int DxDJysLV5r = OooOOO0.DxDJysLV5r(this.selection);
        ((C1303OooOO0o) oooO0oO).getClass();
        int OooO0o0 = oooOO0O.OooO0o0(DxDJysLV5r);
        C1377OooO0oO oooO0oO2 = this.offsetMapping;
        int OooO0OO = oooOO0O.OooO0OO(OooO0o0, true);
        ((C1303OooOO0o) oooO0oO2).getClass();
        return Integer.valueOf(OooO0OO);
    }

    public final DxDJysLV5r DxDJysLV5r() {
        return this.annotatedString;
    }

    public final void HISPj7KHQ7(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "or");
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() <= 0) {
            return;
        }
        if (OooOOO0.eyd3OXAZgV(this.selection)) {
            function1.invoke(this);
        } else if (OooO0oO()) {
            int BsUTWEAMAI = OooOOO0.BsUTWEAMAI(this.selection);
            OooOoO0(BsUTWEAMAI, BsUTWEAMAI);
        } else {
            int DxDJysLV5r = OooOOO0.DxDJysLV5r(this.selection);
            OooOoO0(DxDJysLV5r, DxDJysLV5r);
        }
    }

    public final void OooO() {
        OooOO0O oooOO0O;
        if (this.annotatedString.BsUTWEAMAI().length() > 0 && (oooOO0O = this.layoutResult) != null) {
            int OooO0oo = OooO0oo(oooOO0O, 1);
            OooOoO0(OooO0oo, OooO0oo);
        }
    }

    public final C1377OooO0oO OooO00o() {
        return this.offsetMapping;
    }

    public final int OooO0O0() {
        String BsUTWEAMAI = this.annotatedString.BsUTWEAMAI();
        long j = this.selection;
        int i = OooOOO0.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(BsUTWEAMAI, "<this>");
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(BsUTWEAMAI);
        return characterInstance.preceding((int) (j & 4294967295L));
    }

    public final int OooO0OO(OooOO0O oooOO0O, int i) {
        if (i < 0) {
            return 0;
        }
        int length = this.annotatedString.BsUTWEAMAI().length() - 1;
        if (i <= length) {
            length = i;
        }
        long OooOOo0 = oooOO0O.OooOOo0(length);
        int i2 = OooOOO0.HISPj7KHQ7;
        int i3 = (int) (OooOOo0 >> 32);
        if (i3 >= i) {
            return OooO0OO(oooOO0O, i - 1);
        }
        ((C1303OooOO0o) this.offsetMapping).getClass();
        return i3;
    }

    public final Integer OooO0Oo() {
        OooOO0O oooOO0O = this.layoutResult;
        if (oooOO0O != null) {
            return Integer.valueOf(OooO0OO(oooOO0O, OooOoO()));
        }
        return null;
    }

    public final String OooO0o() {
        return this.annotatedString.BsUTWEAMAI();
    }

    public final long OooO0o0() {
        return this.selection;
    }

    public final boolean OooO0oO() {
        ResolvedTextDirection resolvedTextDirection;
        OooOO0O oooOO0O = this.layoutResult;
        if (oooOO0O != null) {
            long j = this.selection;
            int i = OooOOO0.HISPj7KHQ7;
            resolvedTextDirection = oooOO0O.OooOOO0((int) (j & 4294967295L));
        } else {
            resolvedTextDirection = null;
        }
        return resolvedTextDirection != ResolvedTextDirection.Rtl;
    }

    public final int OooO0oo(OooOO0O oooOO0O, int i) {
        int OooOoO = OooOoO();
        if (this.state.HISPj7KHQ7() == null) {
            this.state.eyd3OXAZgV(Float.valueOf(oooOO0O.DxDJysLV5r(OooOoO).OyIbF7L6XB()));
        }
        int OooO0o0 = oooOO0O.OooO0o0(OooOoO) + i;
        if (OooO0o0 < 0) {
            return 0;
        }
        if (OooO0o0 >= oooOO0O.OooO0O0()) {
            return this.annotatedString.BsUTWEAMAI().length();
        }
        float OooO00o = oooOO0O.OooO00o(OooO0o0) - ((float) 1);
        Float HISPj7KHQ7 = this.state.HISPj7KHQ7();
        C8255OooO0o0.OooOO0(HISPj7KHQ7);
        float floatValue = HISPj7KHQ7.floatValue();
        if ((OooO0oO() && floatValue >= oooOO0O.OooO0oo(OooO0o0)) || (!OooO0oO() && floatValue <= oooOO0O.OooO0oO(OooO0o0))) {
            return oooOO0O.OooO0OO(OooO0o0, true);
        }
        int OooOO0o = oooOO0O.OooOO0o(Wja3o2vx62.BsUTWEAMAI(HISPj7KHQ7.floatValue(), OooO00o));
        ((C1303OooOO0o) this.offsetMapping).getClass();
        return OooOO0o;
    }

    public final void OooOO0() {
        int cWbN6pumKk;
        int OooO0O0;
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() <= 0) {
            return;
        }
        if (OooO0oO()) {
            this.state.Wja3o2vx62();
            if (this.annotatedString.BsUTWEAMAI().length() > 0 && (OooO0O0 = OooO0O0()) != -1) {
                OooOoO0(OooO0O0, OooO0O0);
                return;
            }
            return;
        }
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() > 0 && (cWbN6pumKk = cWbN6pumKk()) != -1) {
            OooOoO0(cWbN6pumKk, cWbN6pumKk);
        }
    }

    public final void OooOO0O() {
        Integer SJowARcXwM;
        Integer OooO0Oo;
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() <= 0) {
            return;
        }
        if (OooO0oO()) {
            this.state.Wja3o2vx62();
            if (this.annotatedString.BsUTWEAMAI().length() > 0 && (OooO0Oo = OooO0Oo()) != null) {
                int intValue = OooO0Oo.intValue();
                OooOoO0(intValue, intValue);
                return;
            }
            return;
        }
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() > 0 && (SJowARcXwM = SJowARcXwM()) != null) {
            int intValue2 = SJowARcXwM.intValue();
            OooOoO0(intValue2, intValue2);
        }
    }

    public final void OooOO0o() {
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() > 0) {
            int OooOOO = SJowARcXwM.OooOOO(this.annotatedString.BsUTWEAMAI(), OooOOO0.DxDJysLV5r(this.selection));
            OooOoO0(OooOOO, OooOOO);
        }
    }

    public final void OooOOO() {
        int OooO0O0;
        int cWbN6pumKk;
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() <= 0) {
            return;
        }
        if (OooO0oO()) {
            this.state.Wja3o2vx62();
            if (this.annotatedString.BsUTWEAMAI().length() > 0 && (cWbN6pumKk = cWbN6pumKk()) != -1) {
                OooOoO0(cWbN6pumKk, cWbN6pumKk);
                return;
            }
            return;
        }
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() > 0 && (OooO0O0 = OooO0O0()) != -1) {
            OooOoO0(OooO0O0, OooO0O0);
        }
    }

    public final void OooOOO0() {
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() > 0) {
            String BsUTWEAMAI = this.annotatedString.BsUTWEAMAI();
            int BsUTWEAMAI2 = OooOOO0.BsUTWEAMAI(this.selection);
            C8255OooO0o0.OooOOO0(BsUTWEAMAI, "<this>");
            int i = BsUTWEAMAI2 - 1;
            while (true) {
                if (i <= 0) {
                    i = 0;
                    break;
                } else if (BsUTWEAMAI.charAt(i - 1) == 10) {
                    break;
                } else {
                    i--;
                }
            }
            OooOoO0(i, i);
        }
    }

    public final void OooOOOO() {
        Integer OooO0Oo;
        Integer SJowARcXwM;
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() <= 0) {
            return;
        }
        if (OooO0oO()) {
            this.state.Wja3o2vx62();
            if (this.annotatedString.BsUTWEAMAI().length() > 0 && (SJowARcXwM = SJowARcXwM()) != null) {
                int intValue = SJowARcXwM.intValue();
                OooOoO0(intValue, intValue);
                return;
            }
            return;
        }
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() > 0 && (OooO0Oo = OooO0Oo()) != null) {
            int intValue2 = OooO0Oo.intValue();
            OooOoO0(intValue2, intValue2);
        }
    }

    public final void OooOOOo() {
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() > 0) {
            int length = this.annotatedString.BsUTWEAMAI().length();
            OooOoO0(length, length);
        }
    }

    public final void OooOOo() {
        Integer BsUTWEAMAI;
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() > 0 && (BsUTWEAMAI = BsUTWEAMAI()) != null) {
            int intValue = BsUTWEAMAI.intValue();
            OooOoO0(intValue, intValue);
        }
    }

    public final void OooOOo0() {
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() > 0) {
            OooOoO0(0, 0);
        }
    }

    public final void OooOOoo() {
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() <= 0) {
            return;
        }
        if (OooO0oO()) {
            OooOo0();
        } else {
            OooOOo();
        }
    }

    public final void OooOo() {
        if (this.annotatedString.BsUTWEAMAI().length() > 0) {
            long j = this.originalSelection;
            int i = OooOOO0.HISPj7KHQ7;
            this.selection = C8368OooOo0o.OooO0o0((int) (j >> 32), (int) (this.selection & 4294967295L));
        }
    }

    public final void OooOo0() {
        Integer R7N8DF4OVS;
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() > 0 && (R7N8DF4OVS = R7N8DF4OVS()) != null) {
            int intValue = R7N8DF4OVS.intValue();
            OooOoO0(intValue, intValue);
        }
    }

    public final void OooOo00() {
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() <= 0) {
            return;
        }
        if (OooO0oO()) {
            OooOOo();
        } else {
            OooOo0();
        }
    }

    public final void OooOo0O() {
        OooOO0O oooOO0O;
        if (this.annotatedString.BsUTWEAMAI().length() > 0 && (oooOO0O = this.layoutResult) != null) {
            int OooO0oo = OooO0oo(oooOO0O, -1);
            OooOoO0(OooO0oo, OooO0oo);
        }
    }

    public final void OooOo0o() {
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() > 0) {
            OooOoO0(0, this.annotatedString.BsUTWEAMAI().length());
        }
    }

    public final int OooOoO() {
        C1377OooO0oO oooO0oO = this.offsetMapping;
        long j = this.selection;
        int i = OooOOO0.HISPj7KHQ7;
        int i2 = (int) (j & 4294967295L);
        ((C1303OooOO0o) oooO0oO).getClass();
        return i2;
    }

    public final void OooOoO0(int i, int i2) {
        this.selection = C8368OooOo0o.OooO0o0(i, i2);
    }

    public final int OyIbF7L6XB(OooOO0O oooOO0O, int i) {
        if (i >= this.originalText.length()) {
            return this.originalText.length();
        }
        int length = this.annotatedString.BsUTWEAMAI().length() - 1;
        if (i <= length) {
            length = i;
        }
        long OooOOo0 = oooOO0O.OooOOo0(length);
        int i2 = OooOOO0.HISPj7KHQ7;
        int i3 = (int) (OooOOo0 & 4294967295L);
        if (i3 <= i) {
            return OyIbF7L6XB(oooOO0O, i + 1);
        }
        ((C1303OooOO0o) this.offsetMapping).getClass();
        return i3;
    }

    public final Integer R7N8DF4OVS() {
        OooOO0O oooOO0O = this.layoutResult;
        if (oooOO0O == null) {
            return null;
        }
        C1377OooO0oO oooO0oO = this.offsetMapping;
        int BsUTWEAMAI = OooOOO0.BsUTWEAMAI(this.selection);
        ((C1303OooOO0o) oooO0oO).getClass();
        int OooO0o0 = oooOO0O.OooO0o0(BsUTWEAMAI);
        C1377OooO0oO oooO0oO2 = this.offsetMapping;
        int OooO = oooOO0O.OooO(OooO0o0);
        ((C1303OooOO0o) oooO0oO2).getClass();
        return Integer.valueOf(OooO);
    }

    public final Integer SJowARcXwM() {
        OooOO0O oooOO0O = this.layoutResult;
        if (oooOO0O != null) {
            return Integer.valueOf(OyIbF7L6XB(oooOO0O, OooOoO()));
        }
        return null;
    }

    public final void Wja3o2vx62(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "or");
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() <= 0) {
            return;
        }
        if (OooOOO0.eyd3OXAZgV(this.selection)) {
            function1.invoke(this);
        } else if (OooO0oO()) {
            int DxDJysLV5r = OooOOO0.DxDJysLV5r(this.selection);
            OooOoO0(DxDJysLV5r, DxDJysLV5r);
        } else {
            int BsUTWEAMAI = OooOOO0.BsUTWEAMAI(this.selection);
            OooOoO0(BsUTWEAMAI, BsUTWEAMAI);
        }
    }

    public final int cWbN6pumKk() {
        String BsUTWEAMAI = this.annotatedString.BsUTWEAMAI();
        long j = this.selection;
        int i = OooOOO0.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(BsUTWEAMAI, "<this>");
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(BsUTWEAMAI);
        return characterInstance.following((int) (j & 4294967295L));
    }

    public final void eyd3OXAZgV() {
        this.state.Wja3o2vx62();
        if (this.annotatedString.BsUTWEAMAI().length() > 0) {
            long j = this.selection;
            int i = OooOOO0.HISPj7KHQ7;
            int i2 = (int) (j & 4294967295L);
            OooOoO0(i2, i2);
        }
    }
}
