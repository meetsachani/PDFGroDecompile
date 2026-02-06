package oOOO0O0O.oO00ooo;

import io.grpc.okhttp.internal.Platform$TlsExtensionType;
import io.grpc.okhttp.internal.Protocol;
import java.security.Provider;
import java.util.List;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;

/* renamed from: oOOO0O0O.oO00ooo.OooO0OO  reason: case insensitive filesystem */
public class C7635OooO0OO {
    private static final String[] ANDROID_SECURITY_PROVIDERS = {"com.google.android.gms.org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLProvider", "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider", "com.google.android.libraries.stitch.sslguard.SslGuardProvider"};
    public static final Logger HISPj7KHQ7;
    private static final C7635OooO0OO PLATFORM;
    private final Provider sslProvider;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oO00ooo.OooO0OO] */
    /* JADX WARNING: type inference failed for: r0v10 */
    /* JADX WARNING: type inference failed for: r0v36 */
    /* JADX WARNING: type inference failed for: r17v2, types: [oOOO0O0O.oO00ooo.OooO00o] */
    /* JADX WARNING: type inference failed for: r17v3, types: [oOOO0O0O.oO00ooo.SJowARcXwM] */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:47|48) */
    /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
        r2 = java.lang.Class.forName("org.eclipse.jetty.alpn.ALPN");
        r3 = java.lang.Class.forName("org.eclipse.jetty.alpn.ALPN" + "$Provider");
        r17 = new oOOO0O0O.oO00ooo.C7633OooO00o(r2.getMethod("put", new java.lang.Class[]{r5, r3}), r2.getMethod("get", new java.lang.Class[]{r5}), r2.getMethod("remove", new java.lang.Class[]{r5}), java.lang.Class.forName("org.eclipse.jetty.alpn.ALPN" + "$ClientProvider"), java.lang.Class.forName("org.eclipse.jetty.alpn.ALPN" + "$ServerProvider"), r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x01c2, code lost:
        r0 = new oOOO0O0O.oO00ooo.C7635OooO0OO(r1);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x0157 */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.String r0 = "org.eclipse.jetty.alpn.ALPN"
            r2 = 1
            java.lang.Class<oOOO0O0O.oO00ooo.OooO0OO> r3 = oOOO0O0O.oO00ooo.C7635OooO0OO.class
            java.lang.String r4 = r3.getName()
            java.util.logging.Logger r4 = java.util.logging.Logger.getLogger(r4)
            HISPj7KHQ7 = r4
            java.lang.String r4 = "org.conscrypt.OpenSSLProvider"
            java.lang.String r5 = "com.android.org.conscrypt.OpenSSLProvider"
            java.lang.String r6 = "com.google.android.gms.org.conscrypt.OpenSSLProvider"
            java.lang.String r7 = "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider"
            java.lang.String r8 = "com.google.android.libraries.stitch.sslguard.SslGuardProvider"
            java.lang.String[] r4 = new java.lang.String[]{r6, r4, r5, r7, r8}
            ANDROID_SECURITY_PROVIDERS = r4
            java.lang.Class<java.net.Socket> r4 = java.net.Socket.class
            java.lang.Class<javax.net.ssl.SSLSocket> r5 = javax.net.ssl.SSLSocket.class
            java.security.Provider[] r6 = java.security.Security.getProviders()
            int r7 = r6.length
            r8 = 0
        L_0x0029:
            java.util.logging.Logger r9 = HISPj7KHQ7
            r10 = 0
            if (r8 >= r7) goto L_0x0054
            r11 = r6[r8]
            java.lang.String[] r12 = ANDROID_SECURITY_PROVIDERS
            int r13 = r12.length
            r14 = 0
        L_0x0034:
            if (r14 >= r13) goto L_0x0052
            r15 = r12[r14]
            java.lang.Class r16 = r11.getClass()
            java.lang.String r1 = r16.getName()
            boolean r1 = r15.equals(r1)
            if (r1 == 0) goto L_0x0050
            java.util.logging.Level r1 = java.util.logging.Level.FINE
            java.lang.String r6 = "Found registered provider {0}"
            r9.log(r1, r6, r15)
            r24 = r11
            goto L_0x005d
        L_0x0050:
            int r14 = r14 + r2
            goto L_0x0034
        L_0x0052:
            int r8 = r8 + r2
            goto L_0x0029
        L_0x0054:
            java.util.logging.Level r1 = java.util.logging.Level.WARNING
            java.lang.String r6 = "Unable to find Conscrypt"
            r9.log(r1, r6)
            r24 = r10
        L_0x005d:
            if (r24 == 0) goto L_0x0115
            oOOO0O0O.oO00ooo.R7N8DF4OVS r1 = new oOOO0O0O.oO00ooo.R7N8DF4OVS
            java.lang.Class r0 = java.lang.Boolean.TYPE
            java.lang.Class[] r0 = new java.lang.Class[]{r0}
            java.lang.String r2 = "setUseSessionTickets"
            r1.<init>(r10, r2, r0)
            oOOO0O0O.oO00ooo.R7N8DF4OVS r2 = new oOOO0O0O.oO00ooo.R7N8DF4OVS
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0}
            java.lang.String r5 = "setHostname"
            r2.<init>(r10, r5, r0)
            oOOO0O0O.oO00ooo.R7N8DF4OVS r5 = new oOOO0O0O.oO00ooo.R7N8DF4OVS
            r0 = 0
            java.lang.Class[] r0 = new java.lang.Class[r0]
            java.lang.String r6 = "getAlpnSelectedProtocol"
            java.lang.Class<byte[]> r7 = byte[].class
            r5.<init>(r7, r6, r0)
            oOOO0O0O.oO00ooo.R7N8DF4OVS r6 = new oOOO0O0O.oO00ooo.R7N8DF4OVS
            java.lang.String r0 = "setAlpnProtocols"
            java.lang.Class[] r7 = new java.lang.Class[]{r7}
            r6.<init>(r10, r0, r7)
            java.lang.String r0 = "android.net.TrafficStats"
            java.lang.Class r0 = java.lang.Class.forName(r0)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x00af }
            java.lang.String r7 = "tagSocket"
            java.lang.Class[] r8 = new java.lang.Class[]{r4}     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x00af }
            java.lang.reflect.Method r7 = r0.getMethod(r7, r8)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x00af }
            java.lang.String r8 = "untagSocket"
            java.lang.Class[] r4 = new java.lang.Class[]{r4}     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x00aa }
            java.lang.reflect.Method r10 = r0.getMethod(r8, r4)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x00aa }
        L_0x00aa:
            r20 = r7
            r21 = r10
            goto L_0x00b1
        L_0x00af:
            r7 = r10
            goto L_0x00aa
        L_0x00b1:
            java.lang.String r0 = r24.getName()
            java.lang.String r4 = "GmsCore_OpenSSL"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L_0x0101
            java.lang.String r0 = r24.getName()
            java.lang.String r4 = "Conscrypt"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L_0x0101
            java.lang.String r0 = r24.getName()
            java.lang.String r4 = "Ssl_Guard"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x00d6
            goto L_0x0101
        L_0x00d6:
            java.lang.ClassLoader r0 = r3.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x00e4 }
            java.lang.String r4 = "android.net.Network"
            r0.loadClass(r4)     // Catch:{ ClassNotFoundException -> 0x00e4 }
            io.grpc.okhttp.internal.Platform$TlsExtensionType r0 = io.grpc.okhttp.internal.Platform$TlsExtensionType.ALPN_AND_NPN
        L_0x00e1:
            r25 = r0
            goto L_0x0104
        L_0x00e4:
            r0 = move-exception
            java.util.logging.Level r4 = java.util.logging.Level.FINE
            java.lang.String r7 = "Can't find class"
            r9.log(r4, r7, r0)
            java.lang.ClassLoader r0 = r3.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x00f8 }
            java.lang.String r3 = "android.app.ActivityOptions"
            r0.loadClass(r3)     // Catch:{ ClassNotFoundException -> 0x00f8 }
            io.grpc.okhttp.internal.Platform$TlsExtensionType r0 = io.grpc.okhttp.internal.Platform$TlsExtensionType.NPN
            goto L_0x00e1
        L_0x00f8:
            r0 = move-exception
            java.util.logging.Level r3 = java.util.logging.Level.FINE
            r9.log(r3, r7, r0)
            io.grpc.okhttp.internal.Platform$TlsExtensionType r0 = io.grpc.okhttp.internal.Platform$TlsExtensionType.NONE
            goto L_0x00e1
        L_0x0101:
            io.grpc.okhttp.internal.Platform$TlsExtensionType r0 = io.grpc.okhttp.internal.Platform$TlsExtensionType.ALPN_AND_NPN
            goto L_0x00e1
        L_0x0104:
            oOOO0O0O.oO00ooo.SJowARcXwM r0 = new oOOO0O0O.oO00ooo.SJowARcXwM
            r17 = r0
            r18 = r1
            r19 = r2
            r22 = r5
            r23 = r6
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25)
            goto L_0x01c7
        L_0x0115:
            javax.net.ssl.SSLContext r1 = javax.net.ssl.SSLContext.getDefault()     // Catch:{ NoSuchAlgorithmException -> 0x01ca }
            java.security.Provider r1 = r1.getProvider()     // Catch:{ NoSuchAlgorithmException -> 0x01ca }
            java.lang.String r3 = "TLS"
            javax.net.ssl.SSLContext r3 = javax.net.ssl.SSLContext.getInstance(r3, r1)     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            r3.init(r10, r10, r10)     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            javax.net.ssl.SSLEngine r3 = r3.createSSLEngine()     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            oOOO0O0O.oO00ooo.cWbN6pumKk r4 = new oOOO0O0O.oO00ooo.cWbN6pumKk     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            r6 = 0
            r4.<init>(r6)     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            java.lang.Object r4 = java.security.AccessController.doPrivileged(r4)     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            r4.invoke(r3, r10)     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            oOOO0O0O.oO00ooo.cWbN6pumKk r3 = new oOOO0O0O.oO00ooo.cWbN6pumKk     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            r3.<init>(r2)     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            java.lang.Object r2 = java.security.AccessController.doPrivileged(r3)     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            oOOO0O0O.oO00ooo.cWbN6pumKk r3 = new oOOO0O0O.oO00ooo.cWbN6pumKk     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            r4 = 2
            r3.<init>(r4)     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            java.lang.Object r3 = java.security.AccessController.doPrivileged(r3)     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            oOOO0O0O.oO00ooo.OyIbF7L6XB r4 = new oOOO0O0O.oO00ooo.OyIbF7L6XB     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            r4.<init>(r1, r2, r3)     // Catch:{ IllegalAccessException | InvocationTargetException | KeyManagementException | NoSuchAlgorithmException | PrivilegedActionException -> 0x0157 }
            r0 = r4
            goto L_0x01c7
        L_0x0157:
            java.lang.Class r2 = java.lang.Class.forName(r0)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            r3.<init>()     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            r3.append(r0)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.String r4 = "$Provider"
            r3.append(r4)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.String r3 = r3.toString()     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            r4.<init>()     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            r4.append(r0)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.String r6 = "$ClientProvider"
            r4.append(r6)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.String r4 = r4.toString()     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.Class r21 = java.lang.Class.forName(r4)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            r4.<init>()     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            r4.append(r0)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.String r0 = "$ServerProvider"
            r4.append(r0)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.String r0 = r4.toString()     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.Class r22 = java.lang.Class.forName(r0)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.String r0 = "put"
            java.lang.Class[] r3 = new java.lang.Class[]{r5, r3}     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.reflect.Method r18 = r2.getMethod(r0, r3)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.String r0 = "get"
            java.lang.Class[] r3 = new java.lang.Class[]{r5}     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.reflect.Method r19 = r2.getMethod(r0, r3)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.String r0 = "remove"
            java.lang.Class[] r3 = new java.lang.Class[]{r5}     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            java.lang.reflect.Method r20 = r2.getMethod(r0, r3)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            oOOO0O0O.oO00ooo.OooO00o r0 = new oOOO0O0O.oO00ooo.OooO00o     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            r17 = r0
            r23 = r1
            r17.<init>(r18, r19, r20, r21, r22, r23)     // Catch:{ ClassNotFoundException | NoSuchMethodException -> 0x01c2 }
            goto L_0x01c7
        L_0x01c2:
            oOOO0O0O.oO00ooo.OooO0OO r0 = new oOOO0O0O.oO00ooo.OooO0OO
            r0.<init>(r1)
        L_0x01c7:
            PLATFORM = r0
            return
        L_0x01ca:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooo.C7635OooO0OO.<clinit>():void");
    }

    public C7635OooO0OO(Provider provider) {
        this.sslProvider = provider;
    }

    public static C7635OooO0OO DxDJysLV5r() {
        return PLATFORM;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public static byte[] Wja3o2vx62(List list) {
        ? obj = new Object();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Protocol protocol = (Protocol) list.get(i);
            if (protocol != Protocol.HTTP_1_0) {
                obj.o00000o0(protocol.toString().length());
                obj.o0000OOo(protocol.toString());
            }
        }
        return obj.OooooOO();
    }

    public final Provider BsUTWEAMAI() {
        return this.sslProvider;
    }

    public void HISPj7KHQ7(SSLSocket sSLSocket) {
    }

    public String R7N8DF4OVS(SSLSocket sSLSocket) {
        return null;
    }

    public Platform$TlsExtensionType cWbN6pumKk() {
        return Platform$TlsExtensionType.NONE;
    }

    public void eyd3OXAZgV(SSLSocket sSLSocket, String str, List list) {
    }
}
