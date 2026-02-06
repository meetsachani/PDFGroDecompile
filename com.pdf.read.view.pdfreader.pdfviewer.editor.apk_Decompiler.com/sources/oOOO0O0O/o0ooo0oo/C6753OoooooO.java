package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.ExceptionConverter;
import com.itextpdf.text.pdf.HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0ooO0OO.OoooooO  reason: case insensitive filesystem */
public final class C6753OoooooO implements Comparable {
    private HISPj7KHQ7 font;
    public float o0000OO0 = 1.0f;
    private float size;

    public C6753OoooooO(HISPj7KHQ7 hISPj7KHQ7, float f) {
        this.size = f;
        this.font = hISPj7KHQ7;
    }

    public static C6753OoooooO Wja3o2vx62() {
        try {
            return new C6753OoooooO(HISPj7KHQ7.DxDJysLV5r("Helvetica", "Cp1252", false, true, (byte[]) null, false), 12.0f);
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public final float BsUTWEAMAI(int i) {
        HISPj7KHQ7 hISPj7KHQ7 = this.font;
        return ((float) hISPj7KHQ7.OooO0Oo(i)) * 0.001f * this.size * this.o0000OO0;
    }

    public final float DxDJysLV5r() {
        return this.size;
    }

    /* renamed from: HISPj7KHQ7 */
    public final int compareTo(C6753OoooooO ooooooO) {
        if (ooooooO == null) {
            return -1;
        }
        try {
            if (this.font != ooooooO.font) {
                return 1;
            }
            return this.size != ooooooO.size ? 2 : 0;
        } catch (ClassCastException unused) {
            return -2;
        }
    }

    public final float R7N8DF4OVS(String str) {
        return this.font.OooO0o(str, this.size) * this.o0000OO0;
    }

    public final HISPj7KHQ7 eyd3OXAZgV() {
        return this.font;
    }
}
