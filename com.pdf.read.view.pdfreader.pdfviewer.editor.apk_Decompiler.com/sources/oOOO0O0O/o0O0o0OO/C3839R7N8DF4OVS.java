package oOOO0O0O.o0O0o0OO;

import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: oOOO0O0O.o0O0o0OO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3839R7N8DF4OVS extends SSLSocketFactory {
    private final SSLSocketFactory a;

    public C3839R7N8DF4OVS(SSLSocketFactory sSLSocketFactory) {
        this.a = sSLSocketFactory;
    }

    public final Socket createSocket(String str, int i) {
        Socket createSocket = this.a.createSocket(str, i);
        C3842cWbN6pumKk.DxDJysLV5r((SSLSocket) createSocket);
        return createSocket;
    }

    public final String[] getDefaultCipherSuites() {
        return this.a.getDefaultCipherSuites();
    }

    public final String[] getSupportedCipherSuites() {
        return this.a.getSupportedCipherSuites();
    }

    public final Socket createSocket(String str, int i, InetAddress inetAddress, int i2) {
        Socket createSocket = this.a.createSocket(str, i, inetAddress, i2);
        C3842cWbN6pumKk.DxDJysLV5r((SSLSocket) createSocket);
        return createSocket;
    }

    public final Socket createSocket(InetAddress inetAddress, int i) {
        Socket createSocket = this.a.createSocket(inetAddress, i);
        C3842cWbN6pumKk.DxDJysLV5r((SSLSocket) createSocket);
        return createSocket;
    }

    public final Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
        Socket createSocket = this.a.createSocket(inetAddress, i, inetAddress2, i2);
        C3842cWbN6pumKk.DxDJysLV5r((SSLSocket) createSocket);
        return createSocket;
    }

    public final Socket createSocket(Socket socket, String str, int i, boolean z) {
        Socket createSocket = this.a.createSocket(socket, str, i, z);
        C3842cWbN6pumKk.DxDJysLV5r((SSLSocket) createSocket);
        return createSocket;
    }
}
