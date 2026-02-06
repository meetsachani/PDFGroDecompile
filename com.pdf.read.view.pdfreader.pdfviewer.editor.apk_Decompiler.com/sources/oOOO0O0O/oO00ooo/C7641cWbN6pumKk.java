package oOOO0O0O.oO00ooo;

import java.security.PrivilegedExceptionAction;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* renamed from: oOOO0O0O.oO00ooo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C7641cWbN6pumKk implements PrivilegedExceptionAction {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C7641cWbN6pumKk(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final Object run() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return SSLEngine.class.getMethod("getApplicationProtocol", (Class[]) null);
            case 1:
                return SSLParameters.class.getMethod("setApplicationProtocols", new Class[]{String[].class});
            default:
                return SSLSocket.class.getMethod("getApplicationProtocol", (Class[]) null);
        }
    }
}
