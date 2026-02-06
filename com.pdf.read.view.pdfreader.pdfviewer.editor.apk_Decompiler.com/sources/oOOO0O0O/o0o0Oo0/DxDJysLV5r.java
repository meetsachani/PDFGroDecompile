package oOOO0O0O.o0O0OO0;

import java.security.MessageDigest;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class DxDJysLV5r implements C4724BsUTWEAMAI {
    private final Object object;

    public DxDJysLV5r(Object obj) {
        C8368OooOo0o.OooOOo0(obj, "Argument must not be null");
        this.object = obj;
    }

    public final void HISPj7KHQ7(MessageDigest messageDigest) {
        messageDigest.update(this.object.toString().getBytes(C4724BsUTWEAMAI.HISPj7KHQ7));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DxDJysLV5r) {
            return this.object.equals(((DxDJysLV5r) obj).object);
        }
        return false;
    }

    public final int hashCode() {
        return this.object.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.object + '}';
    }
}
