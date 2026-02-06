package kotlinx.android.extensions;

import kotlin.enums.HISPj7KHQ7;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import oOOO0O0O.oO0oOo.C8325HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public enum CacheImplementation {
    SPARSE_ARRAY,
    HASH_MAP,
    NO_CACHE;
    
    @NotNull
    public static final C8325HISPj7KHQ7 Companion = null;
    /* access modifiers changed from: private */
    @NotNull
    public static final CacheImplementation DEFAULT = null;

    /* JADX WARNING: type inference failed for: r1v5, types: [oOOO0O0O.oO0oOo.HISPj7KHQ7, java.lang.Object] */
    static {
        CacheImplementation cacheImplementation;
        CacheImplementation[] $values;
        $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
        Companion = new Object();
        DEFAULT = cacheImplementation;
    }

    @NotNull
    public static C8242HISPj7KHQ7 getEntries() {
        return $ENTRIES;
    }
}
