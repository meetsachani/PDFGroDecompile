package oOOO0O0O.oO00ooo;

import io.grpc.okhttp.internal.Platform$TlsExtensionType;
import io.grpc.okhttp.internal.Protocol;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.security.Provider;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;

/* renamed from: oOOO0O0O.oO00ooo.OooO00o  reason: case insensitive filesystem */
public final class C7633OooO00o extends C7635OooO0OO {
    private final Class<?> clientProviderClass;
    private final Method getMethod;
    private final Method putMethod;
    private final Method removeMethod;
    private final Class<?> serverProviderClass;

    public C7633OooO00o(Method method, Method method2, Method method3, Class cls, Class cls2, Provider provider) {
        super(provider);
        this.putMethod = method;
        this.getMethod = method2;
        this.removeMethod = method3;
        this.clientProviderClass = cls;
        this.serverProviderClass = cls2;
    }

    public final void HISPj7KHQ7(SSLSocket sSLSocket) {
        try {
            this.removeMethod.invoke((Object) null, new Object[]{sSLSocket});
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (InvocationTargetException e) {
            C7635OooO0OO.HISPj7KHQ7.log(Level.FINE, "Failed to remove SSLSocket from Jetty ALPN", e);
        }
    }

    public final String R7N8DF4OVS(SSLSocket sSLSocket) {
        try {
            C7634OooO0O0 oooO0O0 = (C7634OooO0O0) Proxy.getInvocationHandler(this.getMethod.invoke((Object) null, new Object[]{sSLSocket}));
            if (!oooO0O0.unsupported && oooO0O0.selected == null) {
                C7635OooO0OO.HISPj7KHQ7.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. Is alpn-boot on the boot class path?");
                return null;
            } else if (oooO0O0.unsupported) {
                return null;
            } else {
                return oooO0O0.selected;
            }
        } catch (InvocationTargetException unused) {
            throw new AssertionError();
        } catch (IllegalAccessException unused2) {
            throw new AssertionError();
        }
    }

    public final Platform$TlsExtensionType cWbN6pumKk() {
        return Platform$TlsExtensionType.ALPN_AND_NPN;
    }

    public final void eyd3OXAZgV(SSLSocket sSLSocket, String str, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Protocol protocol = (Protocol) list.get(i);
            if (protocol != Protocol.HTTP_1_0) {
                arrayList.add(protocol.toString());
            }
        }
        try {
            this.putMethod.invoke((Object) null, new Object[]{sSLSocket, Proxy.newProxyInstance(C7635OooO0OO.class.getClassLoader(), new Class[]{this.clientProviderClass, this.serverProviderClass}, new C7634OooO0O0(arrayList))});
        } catch (InvocationTargetException e) {
            throw new AssertionError(e);
        } catch (IllegalAccessException e2) {
            throw new AssertionError(e2);
        }
    }
}
