package oOOO0O0O.o0000OO0;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0000oO.C1318HISPj7KHQ7;

public final class HISPj7KHQ7 implements C1318HISPj7KHQ7 {
    private final float horizontalScrollPixels;
    private final long uptimeMillis;
    private final float verticalScrollPixels;

    public HISPj7KHQ7(float f, float f2, long j) {
        this.verticalScrollPixels = f;
        this.horizontalScrollPixels = f2;
        this.uptimeMillis = j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof HISPj7KHQ7) {
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
            return hISPj7KHQ7.verticalScrollPixels == this.verticalScrollPixels && hISPj7KHQ7.horizontalScrollPixels == this.horizontalScrollPixels && hISPj7KHQ7.uptimeMillis == this.uptimeMillis;
        }
    }

    public final int hashCode() {
        return Long.hashCode(this.uptimeMillis) + C0810OooO0o.HISPj7KHQ7(this.horizontalScrollPixels, Float.hashCode(this.verticalScrollPixels) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RotaryScrollEvent(verticalScrollPixels=");
        sb.append(this.verticalScrollPixels);
        sb.append(",horizontalScrollPixels=");
        sb.append(this.horizontalScrollPixels);
        sb.append(",uptimeMillis=");
        return C0810OooO0o.OooO(sb, this.uptimeMillis, ')');
    }
}
