package com.google.android.exoplayer2.drm;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0Oo0Oo0.C4658OooO0oO;

public final class MediaDrmCallbackException extends IOException {
    public final long bytesLoaded;
    public final C4658OooO0oO dataSpec;
    public final Map<String, List<String>> responseHeaders;
    public final Uri uriAfterRedirects;

    public MediaDrmCallbackException(C4658OooO0oO oooO0oO, Uri uri, Map<String, List<String>> map, long j, Throwable th) {
        super(th);
        this.dataSpec = oooO0oO;
        this.uriAfterRedirects = uri;
        this.responseHeaders = map;
        this.bytesLoaded = j;
    }
}
