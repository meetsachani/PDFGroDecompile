package oOOO0O0O.o0O00OO;

import java.security.MessageDigest;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;

public final class R7N8DF4OVS implements C4724BsUTWEAMAI {
    private final C4724BsUTWEAMAI signature;
    private final C4724BsUTWEAMAI sourceKey;

    public R7N8DF4OVS(C4724BsUTWEAMAI bsUTWEAMAI, C4724BsUTWEAMAI bsUTWEAMAI2) {
        this.sourceKey = bsUTWEAMAI;
        this.signature = bsUTWEAMAI2;
    }

    public final void HISPj7KHQ7(MessageDigest messageDigest) {
        this.sourceKey.HISPj7KHQ7(messageDigest);
        this.signature.HISPj7KHQ7(messageDigest);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof R7N8DF4OVS)) {
            return false;
        }
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        return this.sourceKey.equals(r7n8df4ovs.sourceKey) && this.signature.equals(r7n8df4ovs.signature);
    }

    public final int hashCode() {
        return this.signature.hashCode() + (this.sourceKey.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.sourceKey + ", signature=" + this.signature + '}';
    }
}
