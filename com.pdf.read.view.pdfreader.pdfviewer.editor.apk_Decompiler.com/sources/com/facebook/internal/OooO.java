package com.facebook.internal;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OooO extends BufferedInputStream {
    @NotNull
    private HttpURLConnection connection;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO(InputStream inputStream, HttpURLConnection httpURLConnection) {
        super(inputStream, 8192);
        C8255OooO0o0.OooOOO0(httpURLConnection, "connection");
        this.connection = httpURLConnection;
    }

    public final void close() {
        super.close();
        Utility.disconnectQuietly(this.connection);
    }
}
