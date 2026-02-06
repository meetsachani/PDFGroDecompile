package oOOO0O0O.o00oo0O;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oo0o0.OooO0o;

/* renamed from: oOOO0O0O.o00oo0O.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3255DxDJysLV5r {
    private final char character;
    private final String fontFamily;
    private final List<OooO0o> shapes;
    private final double size;
    private final String style;
    private final double width;

    public C3255DxDJysLV5r(ArrayList arrayList, char c, double d, double d2, String str, String str2) {
        this.shapes = arrayList;
        this.character = c;
        this.size = d;
        this.width = d2;
        this.style = str;
        this.fontFamily = str2;
    }

    public static int eyd3OXAZgV(char c, String str, String str2) {
        return str2.hashCode() + OooOOO0.HISPj7KHQ7(c * 31, 31, str);
    }

    public final List HISPj7KHQ7() {
        return this.shapes;
    }

    public final double Wja3o2vx62() {
        return this.width;
    }

    public final int hashCode() {
        return eyd3OXAZgV(this.character, this.fontFamily, this.style);
    }
}
