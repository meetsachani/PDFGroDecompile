package com.google.android.exoplayer2.upstream;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0Oo0Oo0.C4658OooO0oO;

public final class HttpDataSource$InvalidContentTypeException extends HttpDataSource$HttpDataSourceException {
    public final String contentType;

    public HttpDataSource$InvalidContentTypeException(String str, C4658OooO0oO oooO0oO) {
        super(C0810OooO0o.OooO0o("Invalid content type: ", str), oooO0oO, 2003, 1);
        this.contentType = str;
    }
}
