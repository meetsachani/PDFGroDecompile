package oOOO0O0O.oO0oOOOo;

import java.io.File;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oOOOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8282HISPj7KHQ7 {
    private final long maxMainMemoryBytes = -1;
    private final long maxStorageBytes = -1;
    private File tempDir;
    private final boolean useMainMemory = true;
    private final boolean useTempFile = false;

    public final boolean BsUTWEAMAI() {
        return this.maxStorageBytes > 0;
    }

    public final boolean DxDJysLV5r() {
        return this.maxMainMemoryBytes >= 0;
    }

    public final long HISPj7KHQ7() {
        return this.maxMainMemoryBytes;
    }

    public final boolean R7N8DF4OVS() {
        return this.useMainMemory;
    }

    public final long Wja3o2vx62() {
        return this.maxStorageBytes;
    }

    public final boolean cWbN6pumKk() {
        return this.useTempFile;
    }

    public final File eyd3OXAZgV() {
        return this.tempDir;
    }

    public final String toString() {
        if (!this.useMainMemory) {
            return BsUTWEAMAI() ? C2371HISPj7KHQ7.OooO0o(new StringBuilder("Scratch file only with max. of "), this.maxStorageBytes, " bytes") : "Scratch file only with no size restriction";
        }
        if (!this.useTempFile) {
            return DxDJysLV5r() ? C2371HISPj7KHQ7.OooO0o(new StringBuilder("Main memory only with max. of "), this.maxMainMemoryBytes, " bytes") : "Main memory only with no size restriction";
        }
        StringBuilder sb = new StringBuilder("Mixed mode with max. of ");
        sb.append(this.maxMainMemoryBytes);
        sb.append(" main memory bytes");
        sb.append(BsUTWEAMAI() ? C2371HISPj7KHQ7.OooO0o(new StringBuilder(" and max. of "), this.maxStorageBytes, " storage bytes") : " and unrestricted scratch file size");
        return sb.toString();
    }
}
