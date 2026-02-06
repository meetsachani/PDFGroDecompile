package oOOO0O0O.o00oOo0O;

import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
import coil.memory.MemoryCache$Key;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oOo0O.OooO0oO  reason: case insensitive filesystem */
public final class C3137OooO0oO extends C3134OooO00o {
    private final DataSource dataSource;
    private final String diskCacheKey;
    private final Drawable drawable;
    private final boolean isPlaceholderCached;
    private final boolean isSampled;
    private final MemoryCache$Key memoryCacheKey;
    private final C3139OyIbF7L6XB request;

    public C3137OooO0oO(Drawable drawable2, C3139OyIbF7L6XB oyIbF7L6XB, DataSource dataSource2, MemoryCache$Key memoryCache$Key, String str, boolean z, boolean z2) {
        this.drawable = drawable2;
        this.request = oyIbF7L6XB;
        this.dataSource = dataSource2;
        this.memoryCacheKey = memoryCache$Key;
        this.diskCacheKey = str;
        this.isSampled = z;
        this.isPlaceholderCached = z2;
    }

    public final Drawable HISPj7KHQ7() {
        return this.drawable;
    }

    public final C3139OyIbF7L6XB Wja3o2vx62() {
        return this.request;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C3137OooO0oO) {
            C3137OooO0oO oooO0oO = (C3137OooO0oO) obj;
            return C8255OooO0o0.OooO0o(this.drawable, oooO0oO.drawable) && C8255OooO0o0.OooO0o(this.request, oooO0oO.request) && this.dataSource == oooO0oO.dataSource && C8255OooO0o0.OooO0o(this.memoryCacheKey, oooO0oO.memoryCacheKey) && C8255OooO0o0.OooO0o(this.diskCacheKey, oooO0oO.diskCacheKey) && this.isSampled == oooO0oO.isSampled && this.isPlaceholderCached == oooO0oO.isPlaceholderCached;
        }
    }

    public final int hashCode() {
        int hashCode = (this.dataSource.hashCode() + ((this.request.hashCode() + (this.drawable.hashCode() * 31)) * 31)) * 31;
        MemoryCache$Key memoryCache$Key = this.memoryCacheKey;
        int i = 0;
        int hashCode2 = (hashCode + (memoryCache$Key != null ? memoryCache$Key.hashCode() : 0)) * 31;
        String str = this.diskCacheKey;
        if (str != null) {
            i = str.hashCode();
        }
        return Boolean.hashCode(this.isPlaceholderCached) + C0810OooO0o.R7N8DF4OVS((hashCode2 + i) * 31, 31, this.isSampled);
    }
}
