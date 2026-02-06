package oOOO0O0O.oO00o0O0;

import android.util.Log;
import java.io.IOException;
import oOOO0O0O.oO00OooO.C7398eyd3OXAZgV;
import oOOO0O0O.oO0OooOO.C8023BsUTWEAMAI;
import oOOO0O0O.oO0OooOO.C8024DxDJysLV5r;
import oOOO0O0O.oO0OooOO.C8026OyIbF7L6XB;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00o0O0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C7415HISPj7KHQ7 implements C7398eyd3OXAZgV {
    private static final int FLAG_HIDDEN = 2;
    private static final int FLAG_INVISIBLE = 1;
    private static final int FLAG_LOCKED = 128;
    private static final int FLAG_LOCKED_CONTENTS = 512;
    private static final int FLAG_NO_ROTATE = 16;
    private static final int FLAG_NO_VIEW = 32;
    private static final int FLAG_NO_ZOOM = 8;
    private static final int FLAG_PRINTED = 4;
    private static final int FLAG_READ_ONLY = 64;
    private static final int FLAG_TOGGLE_NO_VIEW = 256;
    private final C9556DxDJysLV5r dictionary;

    public C7415HISPj7KHQ7(C9556DxDJysLV5r dxDJysLV5r) {
        this.dictionary = dxDJysLV5r;
        C9559OooO00o oooO00o = C9559OooO00o.o00OO0;
        C9574Wja3o2vx62 o000oOoO = dxDJysLV5r.o000oOoO(oooO00o);
        if (o000oOoO == null) {
            dxDJysLV5r.o000OO(oooO00o, C9559OooO00o.o0000Oo);
        } else if (!C9559OooO00o.o0000Oo.equals(o000oOoO)) {
            Log.w("PdfBox-Android", "Annotation has type " + o000oOoO + ", further mayhem may follow");
        }
    }

    public static C7415HISPj7KHQ7 HISPj7KHQ7(C9556DxDJysLV5r dxDJysLV5r) {
        if (dxDJysLV5r instanceof C9556DxDJysLV5r) {
            C9559OooO00o oooO00o = C9559OooO00o.o00O;
            String o000000 = dxDJysLV5r.o000000(oooO00o);
            if ("FileAttachment".equals(o000000)) {
                return new C7415HISPj7KHQ7(dxDJysLV5r);
            }
            if ("Line".equals(o000000)) {
                return new C7415HISPj7KHQ7(dxDJysLV5r);
            }
            if (C8026OyIbF7L6XB.OooOoo.equals(o000000)) {
                return new C7415HISPj7KHQ7(dxDJysLV5r);
            }
            if ("Popup".equals(o000000)) {
                return new C7415HISPj7KHQ7(dxDJysLV5r);
            }
            if ("Stamp".equals(o000000)) {
                return new C7415HISPj7KHQ7(dxDJysLV5r);
            }
            if (C8023BsUTWEAMAI.o0000o0o.equals(o000000) || C8023BsUTWEAMAI.o0000OOo.equals(o000000)) {
                return new C7415HISPj7KHQ7(dxDJysLV5r);
            }
            if ("Text".equals(o000000)) {
                return new C7415HISPj7KHQ7(dxDJysLV5r);
            }
            if ("Highlight".equals(o000000) || C8024DxDJysLV5r.o000OOO.equals(o000000) || "Squiggly".equals(o000000) || "StrikeOut".equals(o000000)) {
                return new C7415HISPj7KHQ7(dxDJysLV5r);
            }
            if ("Widget".equals(o000000)) {
                C7415HISPj7KHQ7 hISPj7KHQ7 = new C7415HISPj7KHQ7(dxDJysLV5r);
                hISPj7KHQ7.dictionary.o0000OO0(oooO00o, "Widget");
                return hISPj7KHQ7;
            } else if ("FreeText".equals(o000000) || "Polygon".equals(o000000) || "PolyLine".equals(o000000) || "Caret".equals(o000000) || "Ink".equals(o000000) || "Sound".equals(o000000)) {
                return new C7415HISPj7KHQ7(dxDJysLV5r);
            } else {
                C7415HISPj7KHQ7 hISPj7KHQ72 = new C7415HISPj7KHQ7(dxDJysLV5r);
                Log.d("PdfBox-Android", "Unknown or unsupported annotation subtype " + o000000);
                return hISPj7KHQ72;
            }
        } else {
            throw new IOException("Error: Unknown annotation type " + dxDJysLV5r);
        }
    }

    public final C9574Wja3o2vx62 DxDJysLV5r() {
        return this.dictionary;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7415HISPj7KHQ7)) {
            return false;
        }
        return ((C7415HISPj7KHQ7) obj).dictionary.equals(this.dictionary);
    }

    public final int hashCode() {
        return this.dictionary.hashCode();
    }
}
