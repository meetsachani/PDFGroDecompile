package androidx.media3.exoplayer.drm;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00O00OO.OyIbF7L6XB;

public final class MediaDrmCallbackException extends IOException {
    public final long bytesLoaded;
    public final OyIbF7L6XB dataSpec;
    public final Map<String, List<String>> responseHeaders;
    public final Uri uriAfterRedirects;

    public MediaDrmCallbackException(OyIbF7L6XB oyIbF7L6XB, Uri uri, Map<String, List<String>> map, long j, Throwable th) {
        super(th);
        this.dataSpec = oyIbF7L6XB;
        this.uriAfterRedirects = uri;
        this.responseHeaders = map;
        this.bytesLoaded = j;
    }
}
