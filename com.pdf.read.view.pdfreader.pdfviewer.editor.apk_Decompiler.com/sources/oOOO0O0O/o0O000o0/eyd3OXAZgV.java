package oOOO0O0O.o0O000o0;

import java.lang.ref.WeakReference;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocketFactory;

public final class eyd3OXAZgV extends SSLSocketFactory {
    public SSLSocketFactory HISPj7KHQ7;
    private WeakReference<Socket> c;

    public final Socket HISPj7KHQ7() {
        WeakReference<Socket> weakReference = this.c;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final Socket createSocket(String str, int i) {
        Socket createSocket = this.HISPj7KHQ7.createSocket(str, i);
        this.c = new WeakReference<>(createSocket);
        return createSocket;
    }

    public final String[] getDefaultCipherSuites() {
        return this.HISPj7KHQ7.getDefaultCipherSuites();
    }

    public final String[] getSupportedCipherSuites() {
        return this.HISPj7KHQ7.getDefaultCipherSuites();
    }

    public final Socket createSocket(String str, int i, InetAddress inetAddress, int i2) {
        Socket createSocket = this.HISPj7KHQ7.createSocket(str, i, inetAddress, i2);
        this.c = new WeakReference<>(createSocket);
        return createSocket;
    }

    public final Socket createSocket(InetAddress inetAddress, int i) {
        Socket createSocket = this.HISPj7KHQ7.createSocket(inetAddress, i);
        this.c = new WeakReference<>(createSocket);
        return createSocket;
    }

    public final Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) {
        Socket createSocket = this.HISPj7KHQ7.createSocket(inetAddress, i, inetAddress2, i2);
        this.c = new WeakReference<>(createSocket);
        return createSocket;
    }

    public final Socket createSocket(Socket socket, String str, int i, boolean z) {
        Socket createSocket = this.HISPj7KHQ7.createSocket(socket, str, i, z);
        this.c = new WeakReference<>(createSocket);
        return createSocket;
    }
}
