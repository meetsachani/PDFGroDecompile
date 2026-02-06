package oOOO0O0O.oO00OoOo;

import android.util.Log;
import com.tom_roush.pdfbox.io.HISPj7KHQ7;
import java.io.IOException;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOOOo.C8286cWbN6pumKk;
import oOOO0O0O.oOOoOOO0.C9555BsUTWEAMAI;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9562OooO0Oo;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00OoOo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C7373R7N8DF4OVS extends C7375Wja3o2vx62 {
    public C7373R7N8DF4OVS(HISPj7KHQ7 hISPj7KHQ7, String str, C8286cWbN6pumKk cwbn6pumkk) {
        super(hISPj7KHQ7, str);
        this.BsUTWEAMAI = hISPj7KHQ7.length();
        String property = System.getProperty("com.tom_roush.pdfbox.pdfparser.nonSequentialPDFParser.eofLookupRange");
        if (property != null) {
            try {
                OoooO0O(Integer.parseInt(property));
            } catch (NumberFormatException unused) {
                Log.w("PdfBox-Android", "System property com.tom_roush.pdfbox.pdfparser.nonSequentialPDFParser.eofLookupRange does not contain an integer value, but: '" + property + "'");
            }
        }
        this.Wja3o2vx62 = new C9555BsUTWEAMAI(cwbn6pumkk);
    }

    public final void OoooO() {
        C9556DxDJysLV5r Oooo = Oooo();
        for (C9574Wja3o2vx62 wja3o2vx62 : Oooo.o0000OO0.values()) {
            if (wja3o2vx62 instanceof C9562OooO0Oo) {
                Oooo00O((C9562OooO0Oo) wja3o2vx62, false);
            }
        }
        C9574Wja3o2vx62 o0Oo0oo = Oooo.o0Oo0oo(C9559OooO00o.o00O0o00);
        C9562OooO0Oo oooO0Oo = o0Oo0oo instanceof C9562OooO0Oo ? (C9562OooO0Oo) o0Oo0oo : null;
        if (oooO0Oo != null) {
            C9574Wja3o2vx62 Oooo00O = oooO0Oo.Oooo00O();
            if (Oooo00O instanceof C9556DxDJysLV5r) {
                C9556DxDJysLV5r dxDJysLV5r = (C9556DxDJysLV5r) Oooo00O;
                if (OooOoO0()) {
                    C9559OooO00o oooO00o = C9559OooO00o.o00OO0;
                    if (!dxDJysLV5r.o0000OO0.containsKey(oooO00o)) {
                        dxDJysLV5r.o000OO(oooO00o, C9559OooO00o.o000OoO);
                    }
                }
                OooOoo(dxDJysLV5r);
                C9574Wja3o2vx62 o000oOoO = Oooo.o000oOoO(C9559OooO00o.o000oo0O);
                if (o000oOoO instanceof C9556DxDJysLV5r) {
                    OooOoo((C9556DxDJysLV5r) o000oOoO);
                }
                OooOOOo(dxDJysLV5r);
                if (dxDJysLV5r.o000oOoO(C9559OooO00o.o00O0O00) instanceof C9556DxDJysLV5r) {
                    this.Wja3o2vx62.o000000();
                    this.R7N8DF4OVS = true;
                    return;
                }
                throw new IOException("Page tree root must be a dictionary");
            }
            throw new IOException("Expected root dictionary, but got this: " + Oooo00O);
        }
        throw new IOException("Missing root object specification in trailer.");
    }

    public final void OoooOO0() {
        try {
            if (!OooOooo("%PDF-", "1.4")) {
                if (!OooOooo("%FDF-", "1.0")) {
                    throw new IOException("Error: Header doesn't contain versioninfo");
                }
            }
            if (!this.R7N8DF4OVS) {
                OoooO();
            }
        } catch (Throwable th) {
            C9555BsUTWEAMAI bsUTWEAMAI = this.Wja3o2vx62;
            if (bsUTWEAMAI != null) {
                C4651Wja3o2vx62.OooOOO0(bsUTWEAMAI);
                this.Wja3o2vx62 = null;
            }
            throw th;
        }
    }
}
