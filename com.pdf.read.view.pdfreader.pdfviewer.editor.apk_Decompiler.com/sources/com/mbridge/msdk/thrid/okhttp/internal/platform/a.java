package com.mbridge.msdk.thrid.okhttp.internal.platform;

import android.net.ssl.SSLSockets;
import com.mbridge.msdk.thrid.okhttp.u;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

class a extends b {
    public a(Class<?> cls) {
        super(cls, (f<Socket>) null, (f<Socket>) null, (f<Socket>) null, (f<Socket>) null);
    }

    private void c(SSLSocket sSLSocket) {
        if (SSLSockets.isSupportedSocket(sSLSocket)) {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
        }
    }

    public static g h() {
        if (!g.f()) {
            return null;
        }
        try {
            if (b.i() >= 29) {
                return new a(Class.forName("com.android.org.conscrypt.SSLParametersImpl"));
            }
        } catch (ClassNotFoundException unused) {
        }
        return null;
    }

    public void a(SSLSocket sSLSocket, String str, List<u> list) throws IOException {
        try {
            c(sSLSocket);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            sSLParameters.setApplicationProtocols((String[]) g.a(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }

    public String b(SSLSocket sSLSocket) {
        String BsUTWEAMAI = sSLSocket.getApplicationProtocol();
        if (BsUTWEAMAI == null || BsUTWEAMAI.isEmpty()) {
            return null;
        }
        return BsUTWEAMAI;
    }
}
