package androidx.compose.ui.text.input;

import androidx.compose.runtime.saveable.cWbN6pumKk;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class Wja3o2vx62 {
    private static final C1439BsUTWEAMAI Saver;
    private final DxDJysLV5r annotatedString;
    private final OooOOO0 composition;
    private final long selection;

    static {
        TextFieldValue$Companion$Saver$1 textFieldValue$Companion$Saver$1 = TextFieldValue$Companion$Saver$1.INSTANCE;
        TextFieldValue$Companion$Saver$2 textFieldValue$Companion$Saver$2 = TextFieldValue$Companion$Saver$2.INSTANCE;
        int i = cWbN6pumKk.HISPj7KHQ7;
        Saver = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62(15, (Object) textFieldValue$Companion$Saver$1, (Object) textFieldValue$Companion$Saver$2);
    }

    public Wja3o2vx62(DxDJysLV5r dxDJysLV5r, long j, OooOOO0 oooOOO0) {
        OooOOO0 oooOOO02;
        this.annotatedString = dxDJysLV5r;
        int length = dxDJysLV5r.BsUTWEAMAI().length();
        int i = OooOOO0.HISPj7KHQ7;
        int i2 = (int) (j >> 32);
        int OoooO00 = C6676OooO0o.OoooO00(i2, 0, length);
        int i3 = (int) (j & 4294967295L);
        int OoooO002 = C6676OooO0o.OoooO00(i3, 0, length);
        this.selection = (OoooO00 == i2 && OoooO002 == i3) ? j : C8368OooOo0o.OooO0o0(OoooO00, OoooO002);
        if (oooOOO0 != null) {
            long SJowARcXwM = oooOOO0.SJowARcXwM();
            int length2 = dxDJysLV5r.BsUTWEAMAI().length();
            int i4 = (int) (SJowARcXwM >> 32);
            int OoooO003 = C6676OooO0o.OoooO00(i4, 0, length2);
            int i5 = (int) (SJowARcXwM & 4294967295L);
            int OoooO004 = C6676OooO0o.OoooO00(i5, 0, length2);
            oooOOO02 = new OooOOO0((OoooO003 == i4 && OoooO004 == i5) ? SJowARcXwM : C8368OooOo0o.OooO0o0(OoooO003, OoooO004));
        } else {
            oooOOO02 = null;
        }
        this.composition = oooOOO02;
    }

    public static Wja3o2vx62 HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, String str) {
        long j = wja3o2vx62.selection;
        OooOOO0 oooOOO0 = wja3o2vx62.composition;
        wja3o2vx62.getClass();
        C8255OooO0o0.OooOOO0(str, "text");
        return new Wja3o2vx62(new DxDJysLV5r(str, (List) null, 6), j, oooOOO0);
    }

    public static Wja3o2vx62 Wja3o2vx62(Wja3o2vx62 wja3o2vx62, DxDJysLV5r dxDJysLV5r, long j, int i) {
        if ((i & 1) != 0) {
            dxDJysLV5r = wja3o2vx62.annotatedString;
        }
        if ((i & 2) != 0) {
            j = wja3o2vx62.selection;
        }
        OooOOO0 oooOOO0 = (i & 4) != 0 ? wja3o2vx62.composition : null;
        wja3o2vx62.getClass();
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "annotatedString");
        return new Wja3o2vx62(dxDJysLV5r, j, oooOOO0);
    }

    public final long BsUTWEAMAI() {
        return this.selection;
    }

    public final OooOOO0 DxDJysLV5r() {
        return this.composition;
    }

    public final String R7N8DF4OVS() {
        return this.annotatedString.BsUTWEAMAI();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Wja3o2vx62)) {
            return false;
        }
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) obj;
        return OooOOO0.Wja3o2vx62(this.selection, wja3o2vx62.selection) && C8255OooO0o0.OooO0o(this.composition, wja3o2vx62.composition) && C8255OooO0o0.OooO0o(this.annotatedString, wja3o2vx62.annotatedString);
    }

    public final DxDJysLV5r eyd3OXAZgV() {
        return this.annotatedString;
    }

    public final int hashCode() {
        long j = this.selection;
        int i = OooOOO0.HISPj7KHQ7;
        int DxDJysLV5r = C0810OooO0o.DxDJysLV5r(this.annotatedString.hashCode() * 31, 31, j);
        OooOOO0 oooOOO0 = this.composition;
        return DxDJysLV5r + (oooOOO0 != null ? Long.hashCode(oooOOO0.SJowARcXwM()) : 0);
    }

    public final String toString() {
        return "TextFieldValue(text='" + this.annotatedString + "', selection=" + OooOOO0.cWbN6pumKk(this.selection) + ", composition=" + this.composition + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public Wja3o2vx62(String str, long j, int i) {
        this(new DxDJysLV5r((i & 1) != 0 ? "" : str, (List) null, 6), (i & 2) != 0 ? OooOOO0.Zero : j, (OooOOO0) null);
    }
}
