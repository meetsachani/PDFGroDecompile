package oOOO0O0O.oO00ooo0;

import io.grpc.okhttp.internal.Platform$TlsExtensionType;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import oOOO0O0O.oO00ooo.C7635OooO0OO;
import oOOO0O0O.oO00ooo.C7636OooO0Oo;
import oOOO0O0O.oO00ooo.C7638R7N8DF4OVS;

/* renamed from: oOOO0O0O.oO00ooo0.OooO0oO  reason: case insensitive filesystem */
public final class C7649OooO0oO extends C7650OooO0oo {
    private static final C7638R7N8DF4OVS GET_ALPN_SELECTED_PROTOCOL;
    private static final Method GET_APPLICATION_PROTOCOL;
    private static final Method GET_APPLICATION_PROTOCOLS;
    private static final C7638R7N8DF4OVS GET_NPN_SELECTED_PROTOCOL;
    private static final C7638R7N8DF4OVS SET_ALPN_PROTOCOLS;
    private static final Method SET_APPLICATION_PROTOCOLS;
    private static final C7638R7N8DF4OVS SET_HOSTNAME;
    private static final C7638R7N8DF4OVS SET_NPN_PROTOCOLS;
    private static final Method SET_SERVER_NAMES;
    private static final C7638R7N8DF4OVS SET_USE_SESSION_TICKETS;
    private static final Constructor<?> SNI_HOST_NAME;
    private static final Method SSL_SOCKETS_IS_SUPPORTED_SOCKET;
    private static final Method SSL_SOCKETS_SET_USE_SESSION_TICKET;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Method method7;
        Method method8;
        Class<?> cls;
        Class<SSLParameters> cls2 = SSLParameters.class;
        Class<SSLSocket> cls3 = SSLSocket.class;
        Class cls4 = Boolean.TYPE;
        Constructor<?> constructor = null;
        SET_USE_SESSION_TICKETS = new C7638R7N8DF4OVS((Class) null, "setUseSessionTickets", cls4);
        Class<String> cls5 = String.class;
        SET_HOSTNAME = new C7638R7N8DF4OVS((Class) null, "setHostname", cls5);
        Class<byte[]> cls6 = byte[].class;
        GET_ALPN_SELECTED_PROTOCOL = new C7638R7N8DF4OVS(cls6, "getAlpnSelectedProtocol", new Class[0]);
        SET_ALPN_PROTOCOLS = new C7638R7N8DF4OVS((Class) null, "setAlpnProtocols", cls6);
        GET_NPN_SELECTED_PROTOCOL = new C7638R7N8DF4OVS(cls6, "getNpnSelectedProtocol", new Class[0]);
        SET_NPN_PROTOCOLS = new C7638R7N8DF4OVS((Class) null, "setNpnProtocols", cls6);
        try {
            method4 = cls2.getMethod("setApplicationProtocols", new Class[]{String[].class});
            try {
                method3 = cls2.getMethod("getApplicationProtocols", (Class[]) null);
                try {
                    method2 = cls3.getMethod("getApplicationProtocol", (Class[]) null);
                } catch (ClassNotFoundException e) {
                    e = e;
                    method8 = null;
                    method = method2;
                    C7650OooO0oo.logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
                    method5 = null;
                    SET_APPLICATION_PROTOCOLS = method4;
                    GET_APPLICATION_PROTOCOLS = method3;
                    GET_APPLICATION_PROTOCOL = method2;
                    SSL_SOCKETS_IS_SUPPORTED_SOCKET = method;
                    SSL_SOCKETS_SET_USE_SESSION_TICKET = method5;
                    method6 = cls2.getMethod("setServerNames", new Class[]{List.class});
                    try {
                        constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(new Class[]{cls5});
                    } catch (ClassNotFoundException e2) {
                        e = e2;
                        C7650OooO0oo.logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", e);
                        SET_SERVER_NAMES = method6;
                        SNI_HOST_NAME = constructor;
                    } catch (NoSuchMethodException e3) {
                        e = e3;
                        C7650OooO0oo.logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", e);
                        SET_SERVER_NAMES = method6;
                        SNI_HOST_NAME = constructor;
                    }
                    SET_SERVER_NAMES = method6;
                    SNI_HOST_NAME = constructor;
                } catch (NoSuchMethodException e4) {
                    e = e4;
                    method2 = null;
                    method = method2;
                    C7650OooO0oo.logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
                    method5 = null;
                    SET_APPLICATION_PROTOCOLS = method4;
                    GET_APPLICATION_PROTOCOLS = method3;
                    GET_APPLICATION_PROTOCOL = method2;
                    SSL_SOCKETS_IS_SUPPORTED_SOCKET = method;
                    SSL_SOCKETS_SET_USE_SESSION_TICKET = method5;
                    method6 = cls2.getMethod("setServerNames", new Class[]{List.class});
                    constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(new Class[]{cls5});
                    SET_SERVER_NAMES = method6;
                    SNI_HOST_NAME = constructor;
                }
            } catch (ClassNotFoundException e5) {
                e = e5;
                method7 = null;
                method8 = method3;
                method = method2;
                C7650OooO0oo.logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
                method5 = null;
                SET_APPLICATION_PROTOCOLS = method4;
                GET_APPLICATION_PROTOCOLS = method3;
                GET_APPLICATION_PROTOCOL = method2;
                SSL_SOCKETS_IS_SUPPORTED_SOCKET = method;
                SSL_SOCKETS_SET_USE_SESSION_TICKET = method5;
                method6 = cls2.getMethod("setServerNames", new Class[]{List.class});
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(new Class[]{cls5});
                SET_SERVER_NAMES = method6;
                SNI_HOST_NAME = constructor;
            } catch (NoSuchMethodException e6) {
                e = e6;
                method3 = null;
                method2 = method3;
                method = method2;
                C7650OooO0oo.logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
                method5 = null;
                SET_APPLICATION_PROTOCOLS = method4;
                GET_APPLICATION_PROTOCOLS = method3;
                GET_APPLICATION_PROTOCOL = method2;
                SSL_SOCKETS_IS_SUPPORTED_SOCKET = method;
                SSL_SOCKETS_SET_USE_SESSION_TICKET = method5;
                method6 = cls2.getMethod("setServerNames", new Class[]{List.class});
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(new Class[]{cls5});
                SET_SERVER_NAMES = method6;
                SNI_HOST_NAME = constructor;
            }
            try {
                cls = Class.forName("android.net.ssl.SSLSockets");
                method = cls.getMethod("isSupportedSocket", new Class[]{cls3});
            } catch (ClassNotFoundException e7) {
                e = e7;
                method = null;
                C7650OooO0oo.logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
                method5 = null;
                SET_APPLICATION_PROTOCOLS = method4;
                GET_APPLICATION_PROTOCOLS = method3;
                GET_APPLICATION_PROTOCOL = method2;
                SSL_SOCKETS_IS_SUPPORTED_SOCKET = method;
                SSL_SOCKETS_SET_USE_SESSION_TICKET = method5;
                method6 = cls2.getMethod("setServerNames", new Class[]{List.class});
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(new Class[]{cls5});
                SET_SERVER_NAMES = method6;
                SNI_HOST_NAME = constructor;
            } catch (NoSuchMethodException e8) {
                e = e8;
                method = null;
                C7650OooO0oo.logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
                method5 = null;
                SET_APPLICATION_PROTOCOLS = method4;
                GET_APPLICATION_PROTOCOLS = method3;
                GET_APPLICATION_PROTOCOL = method2;
                SSL_SOCKETS_IS_SUPPORTED_SOCKET = method;
                SSL_SOCKETS_SET_USE_SESSION_TICKET = method5;
                method6 = cls2.getMethod("setServerNames", new Class[]{List.class});
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(new Class[]{cls5});
                SET_SERVER_NAMES = method6;
                SNI_HOST_NAME = constructor;
            }
            try {
                method5 = cls.getMethod("setUseSessionTickets", new Class[]{cls3, cls4});
            } catch (ClassNotFoundException e9) {
                e = e9;
                C7650OooO0oo.logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
                method5 = null;
                SET_APPLICATION_PROTOCOLS = method4;
                GET_APPLICATION_PROTOCOLS = method3;
                GET_APPLICATION_PROTOCOL = method2;
                SSL_SOCKETS_IS_SUPPORTED_SOCKET = method;
                SSL_SOCKETS_SET_USE_SESSION_TICKET = method5;
                method6 = cls2.getMethod("setServerNames", new Class[]{List.class});
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(new Class[]{cls5});
                SET_SERVER_NAMES = method6;
                SNI_HOST_NAME = constructor;
            } catch (NoSuchMethodException e10) {
                e = e10;
                C7650OooO0oo.logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
                method5 = null;
                SET_APPLICATION_PROTOCOLS = method4;
                GET_APPLICATION_PROTOCOLS = method3;
                GET_APPLICATION_PROTOCOL = method2;
                SSL_SOCKETS_IS_SUPPORTED_SOCKET = method;
                SSL_SOCKETS_SET_USE_SESSION_TICKET = method5;
                method6 = cls2.getMethod("setServerNames", new Class[]{List.class});
                constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(new Class[]{cls5});
                SET_SERVER_NAMES = method6;
                SNI_HOST_NAME = constructor;
            }
        } catch (ClassNotFoundException e11) {
            e = e11;
            method4 = null;
            method7 = null;
            method8 = method3;
            method = method2;
            C7650OooO0oo.logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
            method5 = null;
            SET_APPLICATION_PROTOCOLS = method4;
            GET_APPLICATION_PROTOCOLS = method3;
            GET_APPLICATION_PROTOCOL = method2;
            SSL_SOCKETS_IS_SUPPORTED_SOCKET = method;
            SSL_SOCKETS_SET_USE_SESSION_TICKET = method5;
            method6 = cls2.getMethod("setServerNames", new Class[]{List.class});
            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(new Class[]{cls5});
            SET_SERVER_NAMES = method6;
            SNI_HOST_NAME = constructor;
        } catch (NoSuchMethodException e12) {
            e = e12;
            method4 = null;
            method3 = null;
            method2 = method3;
            method = method2;
            C7650OooO0oo.logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
            method5 = null;
            SET_APPLICATION_PROTOCOLS = method4;
            GET_APPLICATION_PROTOCOLS = method3;
            GET_APPLICATION_PROTOCOL = method2;
            SSL_SOCKETS_IS_SUPPORTED_SOCKET = method;
            SSL_SOCKETS_SET_USE_SESSION_TICKET = method5;
            method6 = cls2.getMethod("setServerNames", new Class[]{List.class});
            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(new Class[]{cls5});
            SET_SERVER_NAMES = method6;
            SNI_HOST_NAME = constructor;
        }
        SET_APPLICATION_PROTOCOLS = method4;
        GET_APPLICATION_PROTOCOLS = method3;
        GET_APPLICATION_PROTOCOL = method2;
        SSL_SOCKETS_IS_SUPPORTED_SOCKET = method;
        SSL_SOCKETS_SET_USE_SESSION_TICKET = method5;
        try {
            method6 = cls2.getMethod("setServerNames", new Class[]{List.class});
            constructor = Class.forName("javax.net.ssl.SNIHostName").getConstructor(new Class[]{cls5});
        } catch (ClassNotFoundException e13) {
            e = e13;
            method6 = null;
            C7650OooO0oo.logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", e);
            SET_SERVER_NAMES = method6;
            SNI_HOST_NAME = constructor;
        } catch (NoSuchMethodException e14) {
            e = e14;
            method6 = null;
            C7650OooO0oo.logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", e);
            SET_SERVER_NAMES = method6;
            SNI_HOST_NAME = constructor;
        }
        SET_SERVER_NAMES = method6;
        SNI_HOST_NAME = constructor;
    }

    public final String DxDJysLV5r(SSLSocket sSLSocket) {
        Method method = GET_APPLICATION_PROTOCOL;
        if (method != null) {
            try {
                return (String) method.invoke(sSLSocket, (Object[]) null);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e2) {
                if (e2.getTargetException() instanceof UnsupportedOperationException) {
                    C7650OooO0oo.logger.log(Level.FINER, "Socket unsupported for getApplicationProtocol, will try old methods");
                } else {
                    throw new RuntimeException(e2);
                }
            }
        }
        C7635OooO0OO oooO0OO = this.HISPj7KHQ7;
        if (oooO0OO.cWbN6pumKk() == Platform$TlsExtensionType.ALPN_AND_NPN) {
            try {
                byte[] bArr = (byte[]) GET_ALPN_SELECTED_PROTOCOL.BsUTWEAMAI(sSLSocket, new Object[0]);
                if (bArr != null) {
                    return new String(bArr, C7636OooO0Oo.Wja3o2vx62);
                }
            } catch (Exception e3) {
                C7650OooO0oo.logger.log(Level.FINE, "Failed calling getAlpnSelectedProtocol()", e3);
            }
        }
        if (oooO0OO.cWbN6pumKk() != Platform$TlsExtensionType.NONE) {
            try {
                byte[] bArr2 = (byte[]) GET_NPN_SELECTED_PROTOCOL.BsUTWEAMAI(sSLSocket, new Object[0]);
                if (bArr2 != null) {
                    return new String(bArr2, C7636OooO0Oo.Wja3o2vx62);
                }
            } catch (Exception e4) {
                C7650OooO0oo.logger.log(Level.FINE, "Failed calling getNpnSelectedProtocol()", e4);
            }
        }
        return null;
    }

    public final String R7N8DF4OVS(SSLSocket sSLSocket, String str, List list) {
        String DxDJysLV5r = DxDJysLV5r(sSLSocket);
        return DxDJysLV5r == null ? super.R7N8DF4OVS(sSLSocket, str, list) : DxDJysLV5r;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0053, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0059, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0100, code lost:
        throw new java.lang.RuntimeException(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x010c, code lost:
        throw new java.lang.RuntimeException(r7);
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0053 A[Catch:{ InvocationTargetException -> 0x009e, IllegalAccessException -> 0x0059, InstantiationException -> 0x0053, IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }, ExcHandler: InstantiationException (r7v4 'e' java.lang.InstantiationException A[CUSTOM_DECLARE, Catch:{  }]), Splitter:B:6:0x002d] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0059 A[Catch:{ InvocationTargetException -> 0x009e, IllegalAccessException -> 0x0059, InstantiationException -> 0x0053, IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }, ExcHandler: IllegalAccessException (r7v2 'e' java.lang.IllegalAccessException A[CUSTOM_DECLARE, Catch:{  }]), Splitter:B:6:0x002d] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(javax.net.ssl.SSLSocket r7, java.lang.String r8, java.util.List r9) {
        /*
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r9.iterator()
        L_0x0009:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x001d
            java.lang.Object r2 = r1.next()
            io.grpc.okhttp.internal.Protocol r2 = (io.grpc.okhttp.internal.Protocol) r2
            java.lang.String r2 = r2.toString()
            r0.add(r2)
            goto L_0x0009
        L_0x001d:
            r1 = 0
            java.lang.String[] r2 = new java.lang.String[r1]
            java.lang.Object[] r0 = r0.toArray(r2)
            java.lang.String[] r0 = (java.lang.String[]) r0
            javax.net.ssl.SSLParameters r2 = r7.getSSLParameters()
            r3 = 0
            if (r8 == 0) goto L_0x008c
            boolean r4 = oOOO0O0O.oO00ooo0.C7650OooO0oo.BsUTWEAMAI(r8)     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            if (r4 == 0) goto L_0x008c
            java.lang.reflect.Method r4 = SSL_SOCKETS_IS_SUPPORTED_SOCKET     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            if (r4 == 0) goto L_0x005c
            java.lang.Object[] r5 = new java.lang.Object[]{r7}     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            java.lang.Object r4 = r4.invoke(r3, r5)     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            boolean r4 = r4.booleanValue()     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            if (r4 == 0) goto L_0x005c
            java.lang.reflect.Method r4 = SSL_SOCKETS_SET_USE_SESSION_TICKET     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            java.lang.Object[] r5 = new java.lang.Object[]{r7, r5}     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            r4.invoke(r3, r5)     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            goto L_0x0067
        L_0x0053:
            r7 = move-exception
            goto L_0x00fb
        L_0x0056:
            r7 = move-exception
            goto L_0x0101
        L_0x0059:
            r7 = move-exception
            goto L_0x0107
        L_0x005c:
            oOOO0O0O.oO00ooo.R7N8DF4OVS r4 = SET_USE_SESSION_TICKETS     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            r4.DxDJysLV5r(r7, r5)     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
        L_0x0067:
            java.lang.reflect.Method r4 = SET_SERVER_NAMES     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            if (r4 == 0) goto L_0x0083
            java.lang.reflect.Constructor<?> r5 = SNI_HOST_NAME     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            if (r5 == 0) goto L_0x0083
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            java.lang.Object r8 = r5.newInstance(r8)     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            java.util.List r8 = java.util.Collections.singletonList(r8)     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            r4.invoke(r2, r8)     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            goto L_0x008c
        L_0x0083:
            oOOO0O0O.oO00ooo.R7N8DF4OVS r4 = SET_HOSTNAME     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            java.lang.Object[] r8 = new java.lang.Object[]{r8}     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            r4.DxDJysLV5r(r7, r8)     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
        L_0x008c:
            java.lang.reflect.Method r8 = GET_APPLICATION_PROTOCOL     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            if (r8 == 0) goto L_0x00b4
            r8.invoke(r7, r3)     // Catch:{ InvocationTargetException -> 0x009e, IllegalAccessException -> 0x0059, InstantiationException -> 0x0053 }
            java.lang.reflect.Method r8 = SET_APPLICATION_PROTOCOLS     // Catch:{ InvocationTargetException -> 0x009e, IllegalAccessException -> 0x0059, InstantiationException -> 0x0053 }
            java.lang.Object[] r4 = new java.lang.Object[]{r0}     // Catch:{ InvocationTargetException -> 0x009e, IllegalAccessException -> 0x0059, InstantiationException -> 0x0053 }
            r8.invoke(r2, r4)     // Catch:{ InvocationTargetException -> 0x009e, IllegalAccessException -> 0x0059, InstantiationException -> 0x0053 }
            r1 = 1
            goto L_0x00b4
        L_0x009e:
            r8 = move-exception
            java.lang.Throwable r4 = r8.getTargetException()     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            boolean r4 = r4 instanceof java.lang.UnsupportedOperationException     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            if (r4 == 0) goto L_0x00b3
            java.util.logging.Logger r8 = oOOO0O0O.oO00ooo0.C7650OooO0oo.logger     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            java.util.logging.Level r4 = java.util.logging.Level.FINER     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            java.lang.String r5 = "setApplicationProtocol unsupported, will try old methods"
            r8.log(r4, r5)     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            goto L_0x00b4
        L_0x00b3:
            throw r8     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
        L_0x00b4:
            r7.setSSLParameters(r2)     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            if (r1 == 0) goto L_0x00ce
            java.lang.reflect.Method r8 = GET_APPLICATION_PROTOCOLS     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            if (r8 == 0) goto L_0x00ce
            javax.net.ssl.SSLParameters r1 = r7.getSSLParameters()     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            java.lang.Object r8 = r8.invoke(r1, r3)     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            java.lang.String[] r8 = (java.lang.String[]) r8     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            boolean r8 = java.util.Arrays.equals(r0, r8)     // Catch:{ IllegalAccessException -> 0x0059, InvocationTargetException -> 0x0056, InstantiationException -> 0x0053 }
            if (r8 == 0) goto L_0x00ce
            return
        L_0x00ce:
            byte[] r8 = oOOO0O0O.oO00ooo.C7635OooO0OO.Wja3o2vx62(r9)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            oOOO0O0O.oO00ooo.OooO0OO r9 = r6.HISPj7KHQ7
            io.grpc.okhttp.internal.Platform$TlsExtensionType r0 = r9.cWbN6pumKk()
            io.grpc.okhttp.internal.Platform$TlsExtensionType r1 = io.grpc.okhttp.internal.Platform$TlsExtensionType.ALPN_AND_NPN
            if (r0 != r1) goto L_0x00e5
            oOOO0O0O.oO00ooo.R7N8DF4OVS r0 = SET_ALPN_PROTOCOLS
            r0.BsUTWEAMAI(r7, r8)
        L_0x00e5:
            io.grpc.okhttp.internal.Platform$TlsExtensionType r9 = r9.cWbN6pumKk()
            io.grpc.okhttp.internal.Platform$TlsExtensionType r0 = io.grpc.okhttp.internal.Platform$TlsExtensionType.NONE
            if (r9 == r0) goto L_0x00f3
            oOOO0O0O.oO00ooo.R7N8DF4OVS r9 = SET_NPN_PROTOCOLS
            r9.BsUTWEAMAI(r7, r8)
            return
        L_0x00f3:
            java.lang.RuntimeException r7 = new java.lang.RuntimeException
            java.lang.String r8 = "We can not do TLS handshake on this Android version, please install the Google Play Services Dynamic Security Provider to use TLS"
            r7.<init>(r8)
            throw r7
        L_0x00fb:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            r8.<init>(r7)
            throw r8
        L_0x0101:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            r8.<init>(r7)
            throw r8
        L_0x0107:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            r8.<init>(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooo0.C7649OooO0oO.Wja3o2vx62(javax.net.ssl.SSLSocket, java.lang.String, java.util.List):void");
    }
}
