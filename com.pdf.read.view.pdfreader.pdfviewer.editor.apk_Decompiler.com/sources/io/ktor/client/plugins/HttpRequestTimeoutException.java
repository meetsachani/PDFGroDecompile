package io.ktor.client.plugins;

import java.io.IOException;

public final class HttpRequestTimeoutException extends IOException {
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public HttpRequestTimeoutException(@org.jetbrains.annotations.NotNull java.lang.String r3, @org.jetbrains.annotations.Nullable java.lang.Long r4) {
        /*
            r2 = this;
            java.lang.String r0 = "url"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Request timeout has expired [url="
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = ", request_timeout="
            r0.append(r3)
            if (r4 != 0) goto L_0x0018
            java.lang.String r4 = "unknown"
        L_0x0018:
            java.lang.String r3 = " ms]"
            java.lang.String r3 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0(r0, r4, r3)
            r2.<init>(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpRequestTimeoutException.<init>(java.lang.String, java.lang.Long):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public HttpRequestTimeoutException(@org.jetbrains.annotations.NotNull io.ktor.client.request.Wja3o2vx62 r4) {
        /*
            r3 = this;
            java.lang.String r0 = "request"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            io.ktor.http.R7N8DF4OVS r0 = r4.OyIbF7L6XB()
            r0.HISPj7KHQ7()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = 256(0x100, float:3.59E-43)
            r1.<init>(r2)
            io.ktor.http.Wja3o2vx62.HISPj7KHQ7(r0, r1)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "appendTo(StringBuilder(256)).toString()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)
            io.ktor.client.plugins.OyIbF7L6XB r1 = oOOO0O0O.oO0O00o0.C7690OooOo0o.HISPj7KHQ7
            java.lang.Object r4 = r4.R7N8DF4OVS()
            oOOO0O0O.oO0O00o0.OooOo0O r4 = (oOOO0O0O.oO0O00o0.C7689OooOo0O) r4
            if (r4 == 0) goto L_0x002e
            java.lang.Long r4 = r4.DxDJysLV5r()
            goto L_0x002f
        L_0x002e:
            r4 = 0
        L_0x002f:
            r3.<init>(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpRequestTimeoutException.<init>(io.ktor.client.request.Wja3o2vx62):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public HttpRequestTimeoutException(@org.jetbrains.annotations.NotNull oOOO0O0O.oO0O0O0.eyd3OXAZgV r3) {
        /*
            r2 = this;
            java.lang.String r0 = "request"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            io.ktor.http.SJowARcXwM r0 = r3.SJowARcXwM()
            java.lang.String r0 = r0.toString()
            io.ktor.client.plugins.OyIbF7L6XB r1 = oOOO0O0O.oO0O00o0.C7690OooOo0o.HISPj7KHQ7
            java.lang.Object r3 = r3.eyd3OXAZgV()
            oOOO0O0O.oO0O00o0.OooOo0O r3 = (oOOO0O0O.oO0O00o0.C7689OooOo0O) r3
            if (r3 == 0) goto L_0x001c
            java.lang.Long r3 = r3.DxDJysLV5r()
            goto L_0x001d
        L_0x001c:
            r3 = 0
        L_0x001d:
            r2.<init>(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.HttpRequestTimeoutException.<init>(oOOO0O0O.oO0O0O0.eyd3OXAZgV):void");
    }
}
