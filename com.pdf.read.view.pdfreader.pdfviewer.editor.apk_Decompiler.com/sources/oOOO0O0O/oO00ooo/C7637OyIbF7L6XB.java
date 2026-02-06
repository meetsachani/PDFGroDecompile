package oOOO0O0O.oO00ooo;

import io.grpc.okhttp.internal.Platform$TlsExtensionType;
import io.grpc.okhttp.internal.Protocol;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* renamed from: oOOO0O0O.oO00ooo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C7637OyIbF7L6XB extends C7635OooO0OO {
    private final Method getApplicationProtocol;
    private final Method setApplicationProtocols;

    public C7637OyIbF7L6XB(Provider provider, Method method, Method method2) {
        super(provider);
        this.setApplicationProtocols = method;
        this.getApplicationProtocol = method2;
    }

    public final String R7N8DF4OVS(SSLSocket sSLSocket) {
        try {
            return (String) this.getApplicationProtocol.invoke(sSLSocket, (Object[]) null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    public final Platform$TlsExtensionType cWbN6pumKk() {
        return Platform$TlsExtensionType.ALPN_AND_NPN;
    }

    public final void eyd3OXAZgV(SSLSocket sSLSocket, String str, List list) {
        SSLParameters sSLParameters = sSLSocket.getSSLParameters();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Protocol protocol = (Protocol) it2.next();
            if (protocol != Protocol.HTTP_1_0) {
                arrayList.add(protocol.toString());
            }
        }
        try {
            this.setApplicationProtocols.invoke(sSLParameters, new Object[]{arrayList.toArray(new String[arrayList.size()])});
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }
}
