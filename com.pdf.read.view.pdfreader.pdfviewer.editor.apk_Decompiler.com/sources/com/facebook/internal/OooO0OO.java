package com.facebook.internal;

import java.io.File;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class OooO0OO implements Comparable {
    private static final int HASH_MULTIPLIER = 37;
    private static final int HASH_SEED = 29;
    @NotNull
    private final File file;
    private final long modified;

    static {
        new FileLruCache$ModifiedFile$Companion((C8263OyIbF7L6XB) null);
    }

    public OooO0OO(File file2) {
        this.file = file2;
        this.modified = file2.lastModified();
    }

    /* renamed from: HISPj7KHQ7 */
    public final int compareTo(OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(oooO0OO, "another");
        long j = this.modified;
        long j2 = oooO0OO.modified;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        return this.file.compareTo(oooO0OO.file);
    }

    public final File Wja3o2vx62() {
        return this.file;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof OooO0OO) && compareTo((OooO0OO) obj) == 0;
    }

    public final long eyd3OXAZgV() {
        return this.modified;
    }

    public final int hashCode() {
        return ((this.file.hashCode() + 1073) * 37) + ((int) (this.modified % ((long) Integer.MAX_VALUE)));
    }
}
