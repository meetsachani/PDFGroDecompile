package oOOO0O0O.oOo00oo0;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8787OooOo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oOo00oo0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C9912cWbN6pumKk {
    @NotNull
    private final C8787OooOo canonicalPath;
    @NotNull
    private final List<C8787OooOo> children;
    @NotNull
    private final String comment;
    private final long compressedSize;
    private final int compressionMethod;
    private final long crc;
    private final boolean isDirectory;
    @Nullable
    private final Long lastModifiedAtMillis;
    private final long offset;
    private final long size;

    public /* synthetic */ C9912cWbN6pumKk(C8787OooOo oooOo) {
        this(oooOo, true, "", -1, -1, -1, -1, (Long) null, -1);
    }

    public final Long BsUTWEAMAI() {
        return this.lastModifiedAtMillis;
    }

    public final int DxDJysLV5r() {
        return this.compressionMethod;
    }

    public final C8787OooOo HISPj7KHQ7() {
        return this.canonicalPath;
    }

    public final long R7N8DF4OVS() {
        return this.offset;
    }

    public final boolean SJowARcXwM() {
        return this.isDirectory;
    }

    public final List Wja3o2vx62() {
        return this.children;
    }

    public final long cWbN6pumKk() {
        return this.size;
    }

    public final long eyd3OXAZgV() {
        return this.compressedSize;
    }

    public C9912cWbN6pumKk(C8787OooOo oooOo, boolean z, String str, long j, long j2, long j3, int i, Long l, long j4) {
        C8255OooO0o0.OooOOO0(str, "comment");
        this.canonicalPath = oooOo;
        this.isDirectory = z;
        this.comment = str;
        this.crc = j;
        this.compressedSize = j2;
        this.size = j3;
        this.compressionMethod = i;
        this.lastModifiedAtMillis = l;
        this.offset = j4;
        this.children = new ArrayList();
    }
}
