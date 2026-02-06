package oOOO0O0O.o0O0OO0;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import oOOO0O0O.o0O0OO0O.OooO0o;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;

public final class HISPj7KHQ7 implements C4724BsUTWEAMAI {
    private final C4724BsUTWEAMAI applicationVersion;
    private final int nightMode;

    public HISPj7KHQ7(int i, C4724BsUTWEAMAI bsUTWEAMAI) {
        this.nightMode = i;
        this.applicationVersion = bsUTWEAMAI;
    }

    public final void HISPj7KHQ7(MessageDigest messageDigest) {
        this.applicationVersion.HISPj7KHQ7(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.nightMode).array());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof HISPj7KHQ7)) {
            return false;
        }
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        return this.nightMode == hISPj7KHQ7.nightMode && this.applicationVersion.equals(hISPj7KHQ7.applicationVersion);
    }

    public final int hashCode() {
        return OooO0o.SJowARcXwM(this.nightMode, this.applicationVersion);
    }
}
