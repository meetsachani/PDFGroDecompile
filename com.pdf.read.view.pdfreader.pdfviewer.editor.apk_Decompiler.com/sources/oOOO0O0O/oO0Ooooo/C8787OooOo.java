package oOOO0O0O.oO0oooOO;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00oo0.C9913eyd3OXAZgV;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooOo  reason: case insensitive filesystem */
public final class C8787OooOo implements Comparable {
    public static final String o0000OO0;
    @NotNull
    private final ByteString bytes;

    static {
        String str = File.separator;
        C8255OooO0o0.OooOO0o(str, "separator");
        o0000OO0 = str;
    }

    public C8787OooOo(ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "bytes");
        this.bytes = byteString;
    }

    public final C8787OooOo BsUTWEAMAI() {
        C8787OooOo oooOo;
        if (C8255OooO0o0.OooO0o(this.bytes, C9913eyd3OXAZgV.DOT) || C8255OooO0o0.OooO0o(this.bytes, C9913eyd3OXAZgV.SLASH) || C8255OooO0o0.OooO0o(this.bytes, C9913eyd3OXAZgV.BACKSLASH) || C9913eyd3OXAZgV.R7N8DF4OVS(this)) {
            return null;
        }
        int DxDJysLV5r = C9913eyd3OXAZgV.DxDJysLV5r(this);
        if (DxDJysLV5r != 2 || OooO00o() == null) {
            if (DxDJysLV5r == 1 && this.bytes.startsWith(C9913eyd3OXAZgV.BACKSLASH)) {
                return null;
            }
            if (DxDJysLV5r != -1 || OooO00o() == null) {
                if (DxDJysLV5r == -1) {
                    return new C8787OooOo(C9913eyd3OXAZgV.DOT);
                }
                if (DxDJysLV5r != 0) {
                    return new C8787OooOo(ByteString.substring$default(this.bytes, 0, DxDJysLV5r, 1, (Object) null));
                }
                oooOo = new C8787OooOo(ByteString.substring$default(this.bytes, 0, 1, 1, (Object) null));
            } else if (this.bytes.size() == 2) {
                return null;
            } else {
                oooOo = new C8787OooOo(ByteString.substring$default(this.bytes, 0, 2, 1, (Object) null));
            }
        } else if (this.bytes.size() == 3) {
            return null;
        } else {
            oooOo = new C8787OooOo(ByteString.substring$default(this.bytes, 0, 3, 1, (Object) null));
        }
        return oooOo;
    }

    public final C8787OooOo DxDJysLV5r() {
        return C7678HISPj7KHQ7.eyd3OXAZgV(this.bytes.utf8(), true);
    }

    public final ByteString HISPj7KHQ7() {
        return this.bytes;
    }

    public final Character OooO00o() {
        if (ByteString.indexOf$default(this.bytes, C9913eyd3OXAZgV.SLASH, 0, 2, (Object) null) != -1 || this.bytes.size() < 2 || this.bytes.getByte(1) != 58) {
            return null;
        }
        char c = (char) this.bytes.getByte(0);
        if (('a' > c || c >= '{') && ('A' > c || c >= '[')) {
            return null;
        }
        return Character.valueOf(c);
    }

    public final Path OyIbF7L6XB() {
        Path path = Paths.get(this.bytes.utf8(), new String[0]);
        C8255OooO0o0.OooOO0o(path, "get(toString())");
        return path;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public final C8787OooOo R7N8DF4OVS(C8787OooOo oooOo) {
        C8255OooO0o0.OooOOO0(oooOo, "other");
        int cWbN6pumKk = C9913eyd3OXAZgV.cWbN6pumKk(this);
        C8787OooOo oooOo2 = null;
        C8787OooOo oooOo3 = cWbN6pumKk == -1 ? null : new C8787OooOo(this.bytes.substring(0, cWbN6pumKk));
        int cWbN6pumKk2 = C9913eyd3OXAZgV.cWbN6pumKk(oooOo);
        if (cWbN6pumKk2 != -1) {
            oooOo2 = new C8787OooOo(oooOo.bytes.substring(0, cWbN6pumKk2));
        }
        if (C8255OooO0o0.OooO0o(oooOo3, oooOo2)) {
            ArrayList Wja3o2vx62 = Wja3o2vx62();
            ArrayList Wja3o2vx622 = oooOo.Wja3o2vx62();
            int min = Math.min(Wja3o2vx62.size(), Wja3o2vx622.size());
            int i = 0;
            while (i < min && C8255OooO0o0.OooO0o(Wja3o2vx62.get(i), Wja3o2vx622.get(i))) {
                i++;
            }
            if (i == min && this.bytes.size() == oooOo.bytes.size()) {
                return C7678HISPj7KHQ7.eyd3OXAZgV(".", false);
            }
            if (Wja3o2vx622.subList(i, Wja3o2vx622.size()).indexOf(C9913eyd3OXAZgV.DOT_DOT) == -1) {
                ? obj = new Object();
                ByteString OyIbF7L6XB = C9913eyd3OXAZgV.OyIbF7L6XB(oooOo);
                if (OyIbF7L6XB == null && (OyIbF7L6XB = C9913eyd3OXAZgV.OyIbF7L6XB(this)) == null) {
                    OyIbF7L6XB = C9913eyd3OXAZgV.OooO0OO(o0000OO0);
                }
                int size = Wja3o2vx622.size();
                for (int i2 = i; i2 < size; i2++) {
                    obj.o0Oo0oo(C9913eyd3OXAZgV.DOT_DOT);
                    obj.o0Oo0oo(OyIbF7L6XB);
                }
                int size2 = Wja3o2vx62.size();
                while (i < size2) {
                    obj.o0Oo0oo((ByteString) Wja3o2vx62.get(i));
                    obj.o0Oo0oo(OyIbF7L6XB);
                    i++;
                }
                return C9913eyd3OXAZgV.OooO00o(obj, false);
            }
            throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + oooOo).toString());
        }
        throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + oooOo).toString());
    }

    public final File SJowARcXwM() {
        return new File(this.bytes.utf8());
    }

    public final ArrayList Wja3o2vx62() {
        ArrayList arrayList = new ArrayList();
        int cWbN6pumKk = C9913eyd3OXAZgV.cWbN6pumKk(this);
        if (cWbN6pumKk == -1) {
            cWbN6pumKk = 0;
        } else if (cWbN6pumKk < this.bytes.size() && this.bytes.getByte(cWbN6pumKk) == 92) {
            cWbN6pumKk++;
        }
        int size = this.bytes.size();
        int i = cWbN6pumKk;
        while (cWbN6pumKk < size) {
            if (this.bytes.getByte(cWbN6pumKk) == 47 || this.bytes.getByte(cWbN6pumKk) == 92) {
                arrayList.add(this.bytes.substring(i, cWbN6pumKk));
                i = cWbN6pumKk + 1;
            }
            cWbN6pumKk++;
        }
        if (i < this.bytes.size()) {
            ByteString byteString = this.bytes;
            arrayList.add(byteString.substring(i, byteString.size()));
        }
        return arrayList;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public final C8787OooOo cWbN6pumKk(String str) {
        C8255OooO0o0.OooOOO0(str, "child");
        ? obj = new Object();
        obj.o0000OOo(str);
        return C9913eyd3OXAZgV.SJowARcXwM(this, C9913eyd3OXAZgV.OooO00o(obj, false), false);
    }

    public final int compareTo(Object obj) {
        C8787OooOo oooOo = (C8787OooOo) obj;
        C8255OooO0o0.OooOOO0(oooOo, "other");
        return this.bytes.compareTo(oooOo.bytes);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C8787OooOo) && C8255OooO0o0.OooO0o(((C8787OooOo) obj).bytes, this.bytes);
    }

    public final String eyd3OXAZgV() {
        int DxDJysLV5r = C9913eyd3OXAZgV.DxDJysLV5r(this);
        return (DxDJysLV5r != -1 ? ByteString.substring$default(this.bytes, DxDJysLV5r + 1, 0, 2, (Object) null) : (OooO00o() == null || this.bytes.size() != 2) ? this.bytes : ByteString.EMPTY).utf8();
    }

    public final int hashCode() {
        return this.bytes.hashCode();
    }

    public final String toString() {
        return this.bytes.utf8();
    }
}
