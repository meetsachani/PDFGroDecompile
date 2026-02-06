package com.ping.abis.client.http;

import java.io.IOException;
import oOOO0O0O.oO00O0oO.BsUTWEAMAI;
import oOOO0O0O.oO00O0oO.R7N8DF4OVS;
import oOOO0O0O.oO00O0oO.eyd3OXAZgV;

public class HttpResponseException extends IOException {
    private static final long serialVersionUID = -1875819453475890043L;
    private final String content;
    private final transient eyd3OXAZgV headers;
    private final int statusCode;
    private final String statusMessage;

    public HttpResponseException(BsUTWEAMAI bsUTWEAMAI) {
        throw null;
    }

    public static StringBuilder computeMessageBuffer(BsUTWEAMAI bsUTWEAMAI) {
        throw null;
    }

    public final String getContent() {
        return this.content;
    }

    public eyd3OXAZgV getHeaders() {
        return null;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public final boolean isSuccessStatusCode() {
        int i = this.statusCode;
        return i >= 200 && i < 300;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpResponseException(R7N8DF4OVS r7n8df4ovs) {
        super((String) null);
        r7n8df4ovs.getClass();
        this.statusCode = 0;
        this.statusMessage = null;
        this.content = null;
    }
}
