package oOOO0O0O.oO0O00o0;

import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0O00o0.OooO0o0  reason: case insensitive filesystem */
public final class C7680OooO0o0 {
    @NotNull
    private final Map<Charset, Float> charsetQuality = new LinkedHashMap();
    @NotNull
    private final Set<Charset> charsets = new LinkedHashSet();
    @NotNull
    private Charset responseCharsetFallback = eyd3OXAZgV.HISPj7KHQ7;
    @Nullable
    private Charset sendCharset;

    public final Charset DxDJysLV5r() {
        return this.sendCharset;
    }

    public final Map HISPj7KHQ7() {
        return this.charsetQuality;
    }

    public final Set Wja3o2vx62() {
        return this.charsets;
    }

    public final Charset eyd3OXAZgV() {
        return this.responseCharsetFallback;
    }
}
