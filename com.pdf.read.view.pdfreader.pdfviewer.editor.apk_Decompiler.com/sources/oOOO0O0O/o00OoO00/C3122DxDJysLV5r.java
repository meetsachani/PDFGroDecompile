package oOOO0O0O.o00oOo00;

import android.graphics.Bitmap;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOo00.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3122DxDJysLV5r {
    private final Bitmap bitmap;
    private final Map<String, Object> extras;

    public C3122DxDJysLV5r(Bitmap bitmap2, Map map) {
        this.bitmap = bitmap2;
        this.extras = map;
    }

    public final Bitmap HISPj7KHQ7() {
        return this.bitmap;
    }

    public final Map Wja3o2vx62() {
        return this.extras;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3122DxDJysLV5r) {
            C3122DxDJysLV5r dxDJysLV5r = (C3122DxDJysLV5r) obj;
            return C8255OooO0o0.OooO0o(this.bitmap, dxDJysLV5r.bitmap) && C8255OooO0o0.OooO0o(this.extras, dxDJysLV5r.extras);
        }
    }

    public final int hashCode() {
        return this.extras.hashCode() + (this.bitmap.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Value(bitmap=");
        sb.append(this.bitmap);
        sb.append(", extras=");
        return C3038OoooO.OooO0oO(sb, this.extras, ')');
    }
}
