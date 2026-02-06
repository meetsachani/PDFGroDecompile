package com.google.android.exoplayer2.upstream;

import java.io.IOException;
import oOOO0O0O.o0Oo0Oo0.C4658OooO0oO;

public final class HttpDataSource$CleartextNotPermittedException extends HttpDataSource$HttpDataSourceException {
    public HttpDataSource$CleartextNotPermittedException(IOException iOException, C4658OooO0oO oooO0oO) {
        super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", iOException, oooO0oO, 2007, 1);
    }
}
