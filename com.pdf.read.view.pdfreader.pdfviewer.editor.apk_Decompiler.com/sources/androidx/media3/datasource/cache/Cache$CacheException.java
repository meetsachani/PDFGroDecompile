package androidx.media3.datasource.cache;

import java.io.IOException;

public class Cache$CacheException extends IOException {
    public Cache$CacheException(String str) {
        super(str);
    }

    public Cache$CacheException(Throwable th) {
        super(th);
    }

    public Cache$CacheException(String str, Throwable th) {
        super(str, th);
    }
}
