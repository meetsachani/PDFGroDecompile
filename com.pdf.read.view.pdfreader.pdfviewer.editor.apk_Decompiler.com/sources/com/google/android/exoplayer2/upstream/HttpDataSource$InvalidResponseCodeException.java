package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo0.C4658OooO0oO;

public final class HttpDataSource$InvalidResponseCodeException extends HttpDataSource$HttpDataSourceException {
    public final Map<String, List<String>> headerFields;
    public final byte[] responseBody;
    public final int responseCode;
    @Nullable
    public final String responseMessage;

    @Deprecated
    public HttpDataSource$InvalidResponseCodeException(int i, Map<String, List<String>> map, C4658OooO0oO oooO0oO) {
        this(i, (String) null, (IOException) null, map, oooO0oO, C4650Oooo0o0.R7N8DF4OVS);
    }

    @Deprecated
    public HttpDataSource$InvalidResponseCodeException(int i, @Nullable String str, Map<String, List<String>> map, C4658OooO0oO oooO0oO) {
        this(i, str, (IOException) null, map, oooO0oO, C4650Oooo0o0.R7N8DF4OVS);
    }

    public HttpDataSource$InvalidResponseCodeException(int i, @Nullable String str, @Nullable IOException iOException, Map<String, List<String>> map, C4658OooO0oO oooO0oO, byte[] bArr) {
        super(C2371HISPj7KHQ7.cWbN6pumKk(i, "Response code: "), iOException, oooO0oO, 2004, 1);
        this.responseCode = i;
        this.responseMessage = str;
        this.headerFields = map;
        this.responseBody = bArr;
    }
}
