package oOOO0O0O.oO0oOoOO;

import java.nio.file.Path;
import java.util.Iterator;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oOoOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8424eyd3OXAZgV {
    @Nullable
    private Iterator<C8424eyd3OXAZgV> contentIterator;
    @Nullable
    private final Object key;
    @Nullable
    private final C8424eyd3OXAZgV parent;
    @NotNull
    private final Path path;

    public C8424eyd3OXAZgV(Path path2, Object obj, C8424eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(path2, "path");
        this.path = path2;
        this.key = obj;
        this.parent = eyd3oxazgv;
    }

    public final Iterator HISPj7KHQ7() {
        return this.contentIterator;
    }

    public final C8424eyd3OXAZgV Wja3o2vx62() {
        return this.parent;
    }

    public final Path eyd3OXAZgV() {
        return this.path;
    }
}
