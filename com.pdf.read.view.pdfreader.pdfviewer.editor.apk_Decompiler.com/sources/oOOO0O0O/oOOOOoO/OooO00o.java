package oOOO0O0O.OooOOoo;

import java.util.List;
import oOOO0O0O.oOOOo00.C5661BsUTWEAMAI;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;

public final class OooO00o implements Runnable {
    public final Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;

    public /* synthetic */ OooO00o(Object obj, int i, Object obj2, Object obj3) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
        this.o0000OOo = obj3;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v38, resolved type: javax.net.ssl.SSLSocket} */
    /* JADX WARNING: type inference failed for: r1v16, types: [java.lang.Object, oOOO0O0O.oO0oooOO.Oooo000] */
    /* JADX WARNING: type inference failed for: r3v45, types: [java.lang.Object, oOOO0O0O.oO00ooOo.Oooo0o0] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r12 = this;
            int r0 = r12.o0000OO0
            switch(r0) {
                case 0: goto L_0x049f;
                case 1: goto L_0x0429;
                case 2: goto L_0x03f0;
                case 3: goto L_0x03d0;
                case 4: goto L_0x02df;
                case 5: goto L_0x02d3;
                case 6: goto L_0x00f4;
                case 7: goto L_0x008e;
                case 8: goto L_0x0066;
                case 9: goto L_0x0052;
                case 10: goto L_0x003e;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r12.o0000OOo
            oOOO0O0O.oOo0000O.o0000OOo r0 = (oOOO0O0O.oOo0000O.C9655o0000OOo) r0
            io.grpc.internal.OooO00o r1 = r0.Wja3o2vx62
            oOOO0O0O.oOo0000O.o0000OOo r1 = r1.lbHelper
            if (r0 == r1) goto L_0x0012
            goto L_0x003d
        L_0x0012:
            io.grpc.internal.OooO00o r1 = r0.Wja3o2vx62
            java.lang.Object r2 = r12.o0000OO
            oOOO0O0O.oO00ooOo.Ooooooo r2 = (oOOO0O0O.oO00ooOo.C7610Ooooooo) r2
            r1.OoooooO(r2)
            io.grpc.ConnectivityState r1 = io.grpc.ConnectivityState.SHUTDOWN
            java.lang.Object r3 = r12.o0000OOO
            io.grpc.ConnectivityState r3 = (io.grpc.ConnectivityState) r3
            if (r3 == r1) goto L_0x003d
            io.grpc.internal.OooO00o r1 = r0.Wja3o2vx62
            oOOO0O0O.oO00ooOo.OooO0OO r1 = r1.channelLogger
            io.grpc.ChannelLogger$ChannelLogLevel r4 = io.grpc.ChannelLogger$ChannelLogLevel.INFO
            java.lang.String r5 = "Entering {0} state with picker: {1}"
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r2}
            r1.Wja3o2vx62(r4, r5, r2)
            io.grpc.internal.OooO00o r0 = r0.Wja3o2vx62
            oOOO0O0O.oOo0000O.Oooo0o r0 = r0.channelStateManager
            r0.HISPj7KHQ7(r3)
        L_0x003d:
            return
        L_0x003e:
            java.lang.Object r0 = r12.o0000OOo
            oOOO0O0O.oOo0000O.OoooO0O r0 = (oOOO0O0O.oOo0000O.C9633OoooO0O) r0
            oOOO0O0O.oO00ooOo.OooO0Oo r0 = r0.realListener
            java.lang.Object r1 = r12.o0000OO
            oOOO0O0O.oO00ooOo.o0000oO r1 = (oOOO0O0O.oO00ooOo.C7622o0000oO) r1
            java.lang.Object r2 = r12.o0000OOO
            oOOO0O0O.oO00ooOo.o0OO00O r2 = (oOOO0O0O.oO00ooOo.o0OO00O) r2
            r0.HISPj7KHQ7(r1, r2)
            return
        L_0x0052:
            java.lang.Object r0 = r12.o0000OOo
            oOOO0O0O.oOo0000O.OoooO r0 = (oOOO0O0O.oOo0000O.C9630OoooO) r0
            oOOO0O0O.oO00ooOo.OooO0o0 r0 = r0.realCall
            java.lang.Object r1 = r12.o0000OO
            oOOO0O0O.oO00ooOo.OooO0Oo r1 = (oOOO0O0O.oO00ooOo.C7556OooO0Oo) r1
            java.lang.Object r2 = r12.o0000OOO
            oOOO0O0O.oO00ooOo.o0OO00O r2 = (oOOO0O0O.oO00ooOo.o0OO00O) r2
            r0.BsUTWEAMAI(r1, r2)
            return
        L_0x0066:
            java.lang.Object r0 = r12.o0000OO
            oOOO0O0O.oOOOo00.BsUTWEAMAI r0 = (oOOO0O0O.oOOOo00.C5661BsUTWEAMAI) r0
            oOOO0O0O.oOOOOooO.o0OOO0o r1 = r0.supportUiStorage
            java.lang.String r2 = r0.cacheKey
            java.lang.Object r3 = r12.o0000OOo
            java.util.List r3 = (java.util.List) r3
            r1.Wja3o2vx62(r3, r2)
            java.lang.Object r1 = r12.o0000OOO
            oOOO0O0O.oOo000Oo.cWbN6pumKk r1 = (oOOO0O0O.oOo000Oo.C9741cWbN6pumKk) r1
            if (r1 == 0) goto L_0x008d
            java.util.concurrent.Executor r0 = r0.mainThreadExecutor
            oOOO0O0O.o0OOO0O0.Wja3o2vx62 r1 = new oOOO0O0O.o0OOO0O0.Wja3o2vx62
            r2 = 12
            r1.<init>(r12, r2)
            r0.execute(r1)
        L_0x008d:
            return
        L_0x008e:
            java.lang.Object r0 = r12.o0000OOo
            oOOO0O0O.oO0O000.OooOOo r0 = (oOOO0O0O.oO0O000.C7672OooOOo) r0
            oOOO0O0O.oOo0000O.oo0oOO0 r1 = r0.timeProvider
            oOOO0O0O.oOo0000O.o000O0oo r1 = (oOOO0O0O.oOo0000O.C9674o000O0oo) r1
            long r1 = r1.OooO0o()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            r0.detectionTimerStartNanos = r1
            oOOO0O0O.oO0O000.OooO0o r1 = r0.BsUTWEAMAI
            r1.SJowARcXwM()
            oOOO0O0O.o0Ooo.o00O0O r2 = com.google.common.collect.ImmutableList.builder()
            java.lang.Object r3 = r12.o0000OO
            oOOO0O0O.oO0O000.OooO r3 = (oOOO0O0O.oO0O000.OooO) r3
            oOOO0O0O.o000oOoO.Wja3o2vx62 r4 = r3.BsUTWEAMAI
            java.lang.Object r5 = r12.o0000OOO
            oOOO0O0O.oO00ooOo.OooO0OO r5 = (oOOO0O0O.oO00ooOo.C7555OooO0OO) r5
            if (r4 == 0) goto L_0x00c0
            oOOO0O0O.oO0O000.OooOOo0 r4 = new oOOO0O0O.oO0O000.OooOOo0
            r4.<init>(r3, r5)
            r2.Ooooo0o(r4)
        L_0x00c0:
            oOOO0O0O.o000oOoO.Wja3o2vx62 r4 = r3.R7N8DF4OVS
            if (r4 == 0) goto L_0x00cc
            oOOO0O0O.oO0O000.OooO0oo r4 = new oOOO0O0O.oO0O000.OooO0oo
            r4.<init>(r3, r5)
            r2.Ooooo0o(r4)
        L_0x00cc:
            com.google.common.collect.ImmutableList r2 = r2.OoooooO()
            java.util.Iterator r2 = r2.iterator()
        L_0x00d4:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00ec
            java.lang.Object r3 = r2.next()
            oOOO0O0O.oO0O000.OooOOOo r3 = (oOOO0O0O.oO0O000.C7671OooOOOo) r3
            java.lang.Long r4 = r0.detectionTimerStartNanos
            long r4 = r4.longValue()
            r3.HISPj7KHQ7(r1, r4)
            goto L_0x00d4
        L_0x00ec:
            java.lang.Long r0 = r0.detectionTimerStartNanos
            r1.BsUTWEAMAI(r0)
            return
        L_0x00f4:
            java.lang.String r0 = "Unsupported SocketAddress implementation "
            java.lang.Object r1 = r12.o0000OO     // Catch:{ InterruptedException -> 0x00fe }
            java.util.concurrent.CountDownLatch r1 = (java.util.concurrent.CountDownLatch) r1     // Catch:{ InterruptedException -> 0x00fe }
            r1.await()     // Catch:{ InterruptedException -> 0x00fe }
            goto L_0x0105
        L_0x00fe:
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L_0x0105:
            oOOO0O0O.oO00ooo0.OooO0o0 r1 = new oOOO0O0O.oO00ooo0.OooO0o0
            r1.<init>()
            oOOO0O0O.oO0oooOO.OooOoOO r1 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r1)
            java.lang.Object r2 = r12.o0000OOo     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.OooO0o r2 = (oOOO0O0O.oO00ooo0.OooO0o) r2     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            io.grpc.HttpConnectProxiedSocketAddress r3 = r2.HISPj7KHQ7     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            if (r3 != 0) goto L_0x0141
            javax.net.SocketFactory r0 = r2.socketFactory     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.Object r2 = r12.o0000OOo     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.OooO0o r2 = (oOOO0O0O.oO00ooo0.OooO0o) r2     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.net.InetSocketAddress r2 = r2.address     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.net.InetAddress r2 = r2.getAddress()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.Object r3 = r12.o0000OOo     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.OooO0o r3 = (oOOO0O0O.oO00ooo0.OooO0o) r3     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.net.InetSocketAddress r3 = r3.address     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            int r3 = r3.getPort()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.net.Socket r0 = r0.createSocket(r2, r3)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
        L_0x0136:
            r4 = r0
            goto L_0x0178
        L_0x0138:
            r0 = move-exception
            goto L_0x02b8
        L_0x013b:
            r0 = move-exception
            goto L_0x026f
        L_0x013e:
            r0 = move-exception
            goto L_0x0291
        L_0x0141:
            java.net.SocketAddress r2 = r3.getProxyAddress()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            boolean r2 = r2 instanceof java.net.InetSocketAddress     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            if (r2 == 0) goto L_0x0249
            java.lang.Object r0 = r12.o0000OOo     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.OooO0o r0 = (oOOO0O0O.oO00ooo0.OooO0o) r0     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            io.grpc.HttpConnectProxiedSocketAddress r2 = r0.HISPj7KHQ7     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.net.InetSocketAddress r2 = r2.getTargetAddress()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.Object r3 = r12.o0000OOo     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.OooO0o r3 = (oOOO0O0O.oO00ooo0.OooO0o) r3     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            io.grpc.HttpConnectProxiedSocketAddress r3 = r3.HISPj7KHQ7     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.net.SocketAddress r3 = r3.getProxyAddress()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.net.InetSocketAddress r3 = (java.net.InetSocketAddress) r3     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.Object r4 = r12.o0000OOo     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.OooO0o r4 = (oOOO0O0O.oO00ooo0.OooO0o) r4     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            io.grpc.HttpConnectProxiedSocketAddress r4 = r4.HISPj7KHQ7     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.String r4 = r4.getUsername()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.Object r5 = r12.o0000OOo     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.OooO0o r5 = (oOOO0O0O.oO00ooo0.OooO0o) r5     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            io.grpc.HttpConnectProxiedSocketAddress r5 = r5.HISPj7KHQ7     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.String r5 = r5.getPassword()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.net.Socket r0 = oOOO0O0O.oO00ooo0.OooO0o.OooOoOO(r0, r2, r3, r4, r5)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            goto L_0x0136
        L_0x0178:
            java.lang.Object r0 = r12.o0000OOo     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.OooO0o r0 = (oOOO0O0O.oO00ooo0.OooO0o) r0     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            javax.net.ssl.SSLSocketFactory r0 = r0.sslSocketFactory     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            if (r0 == 0) goto L_0x01b3
            java.lang.Object r0 = r12.o0000OOo     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.OooO0o r0 = (oOOO0O0O.oO00ooo0.OooO0o) r0     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            javax.net.ssl.SSLSocketFactory r2 = r0.sslSocketFactory     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.Object r0 = r12.o0000OOo     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.OooO0o r0 = (oOOO0O0O.oO00ooo0.OooO0o) r0     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            javax.net.ssl.HostnameVerifier r3 = r0.hostnameVerifier     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.Object r0 = r12.o0000OOo     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.OooO0o r0 = (oOOO0O0O.oO00ooo0.OooO0o) r0     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.String r5 = r0.Oooo0()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.Object r0 = r12.o0000OOo     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.OooO0o r0 = (oOOO0O0O.oO00ooo0.OooO0o) r0     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            int r6 = r0.Oooo0O0()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.Object r0 = r12.o0000OOo     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.OooO0o r0 = (oOOO0O0O.oO00ooo0.OooO0o) r0     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo.HISPj7KHQ7 r7 = r0.connectionSpec     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            javax.net.ssl.SSLSocket r4 = oOOO0O0O.oO00ooo0.OooOO0O.HISPj7KHQ7(r2, r3, r4, r5, r6, r7)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            javax.net.ssl.SSLSession r0 = r4.getSession()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            goto L_0x01b4
        L_0x01b3:
            r0 = 0
        L_0x01b4:
            r2 = 1
            r4.setTcpNoDelay(r2)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO0oooOO.Oooo000 r2 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo000(r4)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO0oooOO.OooOoOO r1 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r2)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.Object r2 = r12.o0000OOO     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.eyd3OXAZgV r2 = (oOOO0O0O.oO00ooo0.C7660eyd3OXAZgV) r2     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO0oooOO.OooOooO r3 = oOOO0O0O.o00O0O.SJowARcXwM.OooOoo0(r4)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            r2.OooOoOO(r3, r4)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.Object r2 = r12.o0000OOo     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.OooO0o r2 = (oOOO0O0O.oO00ooo0.OooO0o) r2     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooOo.eyd3OXAZgV r3 = r2.attributes     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            r3.getClass()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooOo.HISPj7KHQ7 r5 = new oOOO0O0O.oO00ooOo.HISPj7KHQ7     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            r5.<init>(r3)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooOo.Wja3o2vx62 r3 = oOOO0O0O.oO00ooOo.Oooo000.HISPj7KHQ7     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.net.SocketAddress r6 = r4.getRemoteSocketAddress()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            r5.eyd3OXAZgV(r3, r6)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooOo.Wja3o2vx62 r3 = oOOO0O0O.oO00ooOo.Oooo000.Wja3o2vx62     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.net.SocketAddress r6 = r4.getLocalSocketAddress()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            r5.eyd3OXAZgV(r3, r6)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooOo.Wja3o2vx62 r3 = oOOO0O0O.oO00ooOo.Oooo000.eyd3OXAZgV     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            r5.eyd3OXAZgV(r3, r0)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooOo.Wja3o2vx62 r3 = oOOO0O0O.oOo0000O.o00O0O00.o0000OO0     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            if (r0 != 0) goto L_0x01f9
            io.grpc.SecurityLevel r6 = io.grpc.SecurityLevel.NONE     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            goto L_0x01fb
        L_0x01f9:
            io.grpc.SecurityLevel r6 = io.grpc.SecurityLevel.PRIVACY_AND_INTEGRITY     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
        L_0x01fb:
            r5.eyd3OXAZgV(r3, r6)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooOo.eyd3OXAZgV r3 = r5.HISPj7KHQ7()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            r2.attributes = r3     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.Object r2 = r12.o0000OOo
            oOOO0O0O.oO00ooo0.OooO0o r2 = (oOOO0O0O.oO00ooo0.OooO0o) r2
            io.grpc.okhttp.DxDJysLV5r r3 = new io.grpc.okhttp.DxDJysLV5r
            oOOO0O0O.oOo000oo.OooO0o0 r5 = r2.variant
            oOOO0O0O.oOo000oo.OooO00o r5 = (oOOO0O0O.oOo000oo.OooO00o) r5
            r5.getClass()
            oOOO0O0O.oOo000oo.SJowARcXwM r5 = new oOOO0O0O.oOo000oo.SJowARcXwM
            r5.<init>(r1)
            r3.<init>(r2, r5)
            r2.clientFrameHandler = r3
            java.lang.Object r1 = r12.o0000OOo
            oOOO0O0O.oO00ooo0.OooO0o r1 = (oOOO0O0O.oO00ooo0.OooO0o) r1
            java.lang.Object r2 = r1.lock
            monitor-enter(r2)
            java.lang.Object r1 = r12.o0000OOo     // Catch:{ all -> 0x0243 }
            oOOO0O0O.oO00ooo0.OooO0o r1 = (oOOO0O0O.oO00ooo0.OooO0o) r1     // Catch:{ all -> 0x0243 }
            r1.socket = r4     // Catch:{ all -> 0x0243 }
            if (r0 == 0) goto L_0x0245
            java.lang.Object r1 = r12.o0000OOo     // Catch:{ all -> 0x0243 }
            oOOO0O0O.oO00ooo0.OooO0o r1 = (oOOO0O0O.oO00ooo0.OooO0o) r1     // Catch:{ all -> 0x0243 }
            oOOO0O0O.oO00ooOo.Oooo0o0 r3 = new oOOO0O0O.oO00ooOo.Oooo0o0     // Catch:{ all -> 0x0243 }
            oOOO0O0O.oO00ooOo.Oooo0o r4 = new oOOO0O0O.oO00ooOo.Oooo0o     // Catch:{ all -> 0x0243 }
            r4.<init>((javax.net.ssl.SSLSession) r0)     // Catch:{ all -> 0x0243 }
            r3.<init>()     // Catch:{ all -> 0x0243 }
            r1.securityInfo = r3     // Catch:{ all -> 0x0243 }
            goto L_0x0245
        L_0x0243:
            r0 = move-exception
            goto L_0x0247
        L_0x0245:
            monitor-exit(r2)     // Catch:{ all -> 0x0243 }
            goto L_0x02b7
        L_0x0247:
            monitor-exit(r2)     // Catch:{ all -> 0x0243 }
            throw r0
        L_0x0249:
            oOOO0O0O.oO00ooOo.o0000oO r2 = oOOO0O0O.oO00ooOo.C7622o0000oO.OyIbF7L6XB     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            r3.<init>(r0)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.Object r0 = r12.o0000OOo     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooo0.OooO0o r0 = (oOOO0O0O.oO00ooo0.OooO0o) r0     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            io.grpc.HttpConnectProxiedSocketAddress r0 = r0.HISPj7KHQ7     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.net.SocketAddress r0 = r0.getProxyAddress()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.Class r0 = r0.getClass()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            r3.append(r0)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            java.lang.String r0 = r3.toString()     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            oOOO0O0O.oO00ooOo.o0000oO r0 = r2.OooO0OO(r0)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            io.grpc.StatusException r2 = new io.grpc.StatusException     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            r2.<init>(r0)     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
            throw r2     // Catch:{ StatusException -> 0x013e, Exception -> 0x013b }
        L_0x026f:
            java.lang.Object r2 = r12.o0000OOo     // Catch:{ all -> 0x0138 }
            oOOO0O0O.oO00ooo0.OooO0o r2 = (oOOO0O0O.oO00ooo0.OooO0o) r2     // Catch:{ all -> 0x0138 }
            r2.Oooo(r0)     // Catch:{ all -> 0x0138 }
            java.lang.Object r0 = r12.o0000OOo
            oOOO0O0O.oO00ooo0.OooO0o r0 = (oOOO0O0O.oO00ooo0.OooO0o) r0
            io.grpc.okhttp.DxDJysLV5r r2 = new io.grpc.okhttp.DxDJysLV5r
            oOOO0O0O.oOo000oo.OooO0o0 r3 = r0.variant
            oOOO0O0O.oOo000oo.OooO00o r3 = (oOOO0O0O.oOo000oo.OooO00o) r3
            r3.getClass()
            oOOO0O0O.oOo000oo.SJowARcXwM r3 = new oOOO0O0O.oOo000oo.SJowARcXwM
            r3.<init>(r1)
            r2.<init>(r0, r3)
        L_0x028d:
            r0.clientFrameHandler = r2
            goto L_0x02b7
        L_0x0291:
            java.lang.Object r2 = r12.o0000OOo     // Catch:{ all -> 0x0138 }
            oOOO0O0O.oO00ooo0.OooO0o r2 = (oOOO0O0O.oO00ooo0.OooO0o) r2     // Catch:{ all -> 0x0138 }
            io.grpc.okhttp.internal.framed.ErrorCode r3 = io.grpc.okhttp.internal.framed.ErrorCode.INTERNAL_ERROR     // Catch:{ all -> 0x0138 }
            oOOO0O0O.oO00ooOo.o0000oO r0 = r0.getStatus()     // Catch:{ all -> 0x0138 }
            r4 = 0
            r2.OoooO(r4, r3, r0)     // Catch:{ all -> 0x0138 }
            java.lang.Object r0 = r12.o0000OOo
            oOOO0O0O.oO00ooo0.OooO0o r0 = (oOOO0O0O.oO00ooo0.OooO0o) r0
            io.grpc.okhttp.DxDJysLV5r r2 = new io.grpc.okhttp.DxDJysLV5r
            oOOO0O0O.oOo000oo.OooO0o0 r3 = r0.variant
            oOOO0O0O.oOo000oo.OooO00o r3 = (oOOO0O0O.oOo000oo.OooO00o) r3
            r3.getClass()
            oOOO0O0O.oOo000oo.SJowARcXwM r3 = new oOOO0O0O.oOo000oo.SJowARcXwM
            r3.<init>(r1)
            r2.<init>(r0, r3)
            goto L_0x028d
        L_0x02b7:
            return
        L_0x02b8:
            java.lang.Object r2 = r12.o0000OOo
            oOOO0O0O.oO00ooo0.OooO0o r2 = (oOOO0O0O.oO00ooo0.OooO0o) r2
            io.grpc.okhttp.DxDJysLV5r r3 = new io.grpc.okhttp.DxDJysLV5r
            oOOO0O0O.oOo000oo.OooO0o0 r4 = r2.variant
            oOOO0O0O.oOo000oo.OooO00o r4 = (oOOO0O0O.oOo000oo.OooO00o) r4
            r4.getClass()
            oOOO0O0O.oOo000oo.SJowARcXwM r4 = new oOOO0O0O.oOo000oo.SJowARcXwM
            r4.<init>(r1)
            r3.<init>(r2, r4)
            r2.clientFrameHandler = r3
            throw r0
        L_0x02d3:
            java.lang.Object r0 = r12.o0000OOo
            oOOO0O0O.oO00ooOo.o0000OO0 r0 = (oOOO0O0O.oO00ooOo.o0000OO0) r0
            java.lang.Object r1 = r12.o0000OO
            oOOO0O0O.oO00ooOo.o000OO r1 = (oOOO0O0O.oO00ooOo.o000OO) r1
            r0.execute(r1)
            return
        L_0x02df:
            java.lang.Object r0 = r12.o0000OO
            oOOO0O0O.o0OOO0O0.BsUTWEAMAI r0 = (oOOO0O0O.o0OOO0O0.BsUTWEAMAI) r0
            java.util.ArrayList r1 = r0.eyd3OXAZgV
            java.util.Iterator r1 = r1.iterator()
        L_0x02e9:
            boolean r2 = r1.hasNext()
            java.lang.Object r3 = r12.o0000OOo
            oOOO0O0O.o0OOO0O0.DxDJysLV5r r3 = (oOOO0O0O.o0OOO0O0.DxDJysLV5r) r3
            if (r2 == 0) goto L_0x03cc
            java.lang.Object r2 = r1.next()
            oOOO0O0O.o0OOO0O0.R7N8DF4OVS r2 = (oOOO0O0O.o0OOO0O0.R7N8DF4OVS) r2
            java.util.ArrayList r4 = r2.cWbN6pumKk
            oOOO0O0O.o0OO0o0.cWbN6pumKk r5 = r0.HISPj7KHQ7
            r4.remove(r5)
            java.util.ArrayList r4 = r2.R7N8DF4OVS
            r4.add(r5)
            boolean r4 = r2.OooO00o
            r6 = 0
            r7 = 1
            if (r4 == 0) goto L_0x030d
            goto L_0x039a
        L_0x030d:
            java.util.HashMap r4 = r2.SJowARcXwM
            if (r4 != 0) goto L_0x0318
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r2.SJowARcXwM = r4
        L_0x0318:
            java.util.HashMap r4 = r2.SJowARcXwM
            boolean r4 = r4.containsKey(r5)
            if (r4 != 0) goto L_0x032a
            java.util.HashMap r4 = r2.SJowARcXwM
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r4.put(r5, r8)
        L_0x032a:
            java.util.HashMap r4 = r2.SJowARcXwM
            java.lang.Object r4 = r4.get(r5)
            java.util.List r4 = (java.util.List) r4
            java.lang.String r5 = r5.HISPj7KHQ7
            java.lang.Object r8 = r12.o0000OOO
            oOOO0O0O.o0OO0o00.cWbN6pumKk r8 = (oOOO0O0O.o0OO0o00.cWbN6pumKk) r8
            java.lang.String r8 = r8.toString()
            java.lang.String r9 = "[Download "
            java.lang.String r10 = " failed with DetailedError: "
            java.lang.String r11 = "]"
            java.lang.String r5 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO00o(r9, r5, r10, r8, r11)
            r4.add(r5)
            int r5 = r4.size()
            r8 = 10
            if (r5 < r8) goto L_0x039a
            java.util.Locale r5 = java.util.Locale.US
            int r5 = r2.OyIbF7L6XB
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "["
            r8.<init>(r9)
            java.util.Iterator r4 = r4.iterator()
        L_0x0360:
            boolean r9 = r4.hasNext()
            if (r9 == 0) goto L_0x0375
            java.lang.Object r9 = r4.next()
            java.lang.String r9 = (java.lang.String) r9
            r8.append(r9)
            java.lang.String r9 = ","
            r8.append(r9)
            goto L_0x0360
        L_0x0375:
            r8.append(r11)
            java.lang.String r4 = r8.toString()
            java.lang.String r8 = "auxiliary resource cache download error is occurred "
            java.lang.String r9 = " times for ad ots: "
            java.lang.StringBuilder r5 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0(r5, r8, r9)
            java.lang.String r8 = r2.Wja3o2vx62
            java.lang.String r9 = ". errors: "
            java.lang.String r4 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0O(r5, r8, r9, r4)
            oOOO0O0O.o0OO.SJowARcXwM r5 = r2.eyd3OXAZgV
            java.lang.Object r5 = r5.o0000OO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62 r5 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62) r5
            r8 = 4
            oOOO0O0O.o0OO0Ooo.C3968OooO0oO.Wja3o2vx62(r8, r6, r4, r5)
            r2.OooO00o = r7
            r2.SJowARcXwM = r6
        L_0x039a:
            oOOO0O0O.o00OoO.o00000Oo r4 = r2.HISPj7KHQ7
            int r4 = r4.o0000OO0
            r3.getClass()
            int r5 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.HISPj7KHQ7(r4)
            if (r5 == 0) goto L_0x03c3
            if (r5 != r7) goto L_0x03ac
            oOOO0O0O.o0OOO0O0.cWbN6pumKk r3 = r3.OooO00o
            goto L_0x03c5
        L_0x03ac:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            if (r4 == r7) goto L_0x03b7
            r1 = 2
            if (r4 != r1) goto L_0x03b6
            java.lang.String r1 = "PLAYING"
            goto L_0x03b9
        L_0x03b6:
            throw r6
        L_0x03b7:
            java.lang.String r1 = "LOADED"
        L_0x03b9:
            java.lang.String r2 = "Unknown DownloadRequesterPriority: "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        L_0x03c3:
            oOOO0O0O.o0OOO0O0.cWbN6pumKk r3 = r3.OyIbF7L6XB
        L_0x03c5:
            java.util.HashSet r3 = r3.eyd3OXAZgV
            r3.add(r2)
            goto L_0x02e9
        L_0x03cc:
            r3.eyd3OXAZgV(r0)
            return
        L_0x03d0:
            boolean r0 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r12)
            if (r0 == 0) goto L_0x03d7
            goto L_0x03ef
        L_0x03d7:
            java.lang.Object r0 = r12.o0000OOo     // Catch:{ all -> 0x03eb }
            oOOO0O0O.o0OO00Oo.R7N8DF4OVS r0 = (oOOO0O0O.o0OO00Oo.R7N8DF4OVS) r0     // Catch:{ all -> 0x03eb }
            oOOO0O0O.o0OO00Oo.BsUTWEAMAI r1 = r0.o0000OO0     // Catch:{ all -> 0x03eb }
            java.lang.Object r2 = r12.o0000OO     // Catch:{ all -> 0x03eb }
            com.facebook.FacebookException r2 = (com.facebook.FacebookException) r2     // Catch:{ all -> 0x03eb }
            com.facebook.GraphResponse r0 = r0.o0000OOO     // Catch:{ all -> 0x03eb }
            java.lang.Object r3 = r12.o0000OOO     // Catch:{ all -> 0x03eb }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x03eb }
            com.facebook.share.internal.VideoUploader.eyd3OXAZgV(r1, r2, r0, r3)     // Catch:{ all -> 0x03eb }
            goto L_0x03ef
        L_0x03eb:
            r0 = move-exception
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r0, r12)
        L_0x03ef:
            return
        L_0x03f0:
            java.lang.Object r0 = r12.o0000OO
            android.content.Intent r0 = (android.content.Intent) r0
            java.lang.Object r1 = r12.o0000OOo
            com.dropbox.core.android.AuthActivity r1 = (com.dropbox.core.android.AuthActivity) r1
            java.lang.String r2 = com.dropbox.core.android.AuthActivity.f4058b
            java.lang.String r3 = "running startActivity in handler"
            android.util.Log.d(r2, r3)
            android.content.pm.PackageInfo r2 = oOOO0O0O.o0O0o0Oo.C3846eyd3OXAZgV.HISPj7KHQ7(r1, r0)     // Catch:{ ActivityNotFoundException -> 0x040f }
            java.lang.Object r3 = r12.o0000OOO
            java.lang.String r3 = (java.lang.String) r3
            if (r2 == 0) goto L_0x0411
            r1.startActivity(r0)     // Catch:{ ActivityNotFoundException -> 0x040f }
            goto L_0x0414
        L_0x040f:
            r0 = move-exception
            goto L_0x041c
        L_0x0411:
            com.dropbox.core.android.AuthActivity.HISPj7KHQ7(r1, r3)     // Catch:{ ActivityNotFoundException -> 0x040f }
        L_0x0414:
            r1.q = r3
            r0 = 0
            com.dropbox.core.android.AuthActivity.Wja3o2vx62(r0, r0, r0)
            goto L_0x0428
        L_0x041c:
            java.lang.String r2 = com.dropbox.core.android.AuthActivity.f4058b
            java.lang.String r3 = "Could not launch intent. User may have restricted profile"
            android.util.Log.e(r2, r3, r0)
            r1.finish()
        L_0x0428:
            return
        L_0x0429:
            java.lang.Object r0 = r12.o0000OOo
            android.content.BroadcastReceiver$PendingResult r0 = (android.content.BroadcastReceiver.PendingResult) r0
            java.lang.Object r1 = r12.o0000OOO
            android.content.Context r1 = (android.content.Context) r1
            java.lang.Object r2 = r12.o0000OO
            android.content.Intent r2 = (android.content.Intent) r2
            java.lang.String r3 = "Updating proxies: (BatteryNotLowProxy ("
            java.lang.String r4 = "KEY_BATTERY_NOT_LOW_PROXY_ENABLED"
            r5 = 0
            boolean r4 = r2.getBooleanExtra(r4, r5)     // Catch:{ all -> 0x049a }
            java.lang.String r6 = "KEY_BATTERY_CHARGING_PROXY_ENABLED"
            boolean r6 = r2.getBooleanExtra(r6, r5)     // Catch:{ all -> 0x049a }
            java.lang.String r7 = "KEY_STORAGE_NOT_LOW_PROXY_ENABLED"
            boolean r7 = r2.getBooleanExtra(r7, r5)     // Catch:{ all -> 0x049a }
            java.lang.String r8 = "KEY_NETWORK_STATE_PROXY_ENABLED"
            boolean r2 = r2.getBooleanExtra(r8, r5)     // Catch:{ all -> 0x049a }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x049a }
            r5.<init>(r3)     // Catch:{ all -> 0x049a }
            r5.append(r4)     // Catch:{ all -> 0x049a }
            java.lang.String r3 = "), BatteryChargingProxy ("
            r5.append(r3)     // Catch:{ all -> 0x049a }
            r5.append(r6)     // Catch:{ all -> 0x049a }
            java.lang.String r3 = "), StorageNotLowProxy ("
            r5.append(r3)     // Catch:{ all -> 0x049a }
            r5.append(r7)     // Catch:{ all -> 0x049a }
            java.lang.String r3 = "), NetworkStateProxy ("
            r5.append(r3)     // Catch:{ all -> 0x049a }
            r5.append(r2)     // Catch:{ all -> 0x049a }
            java.lang.String r3 = "), "
            r5.append(r3)     // Catch:{ all -> 0x049a }
            java.lang.String r3 = r5.toString()     // Catch:{ all -> 0x049a }
            oOOO0O0O.o00o0Oo0.OooO0oo r5 = oOOO0O0O.o00o0Oo0.C2830OooO0oo.BsUTWEAMAI()     // Catch:{ all -> 0x049a }
            java.lang.String r8 = androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver.HISPj7KHQ7     // Catch:{ all -> 0x049a }
            r5.HISPj7KHQ7(r8, r3)     // Catch:{ all -> 0x049a }
            java.lang.Class<androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy> r3 = androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy.class
            oOOO0O0O.o00o0oOO.C2922OooO0Oo.HISPj7KHQ7(r1, r3, r4)     // Catch:{ all -> 0x049a }
            java.lang.Class<androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy> r3 = androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy.class
            oOOO0O0O.o00o0oOO.C2922OooO0Oo.HISPj7KHQ7(r1, r3, r6)     // Catch:{ all -> 0x049a }
            java.lang.Class<androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy> r3 = androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy.class
            oOOO0O0O.o00o0oOO.C2922OooO0Oo.HISPj7KHQ7(r1, r3, r7)     // Catch:{ all -> 0x049a }
            java.lang.Class<androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy> r3 = androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy.class
            oOOO0O0O.o00o0oOO.C2922OooO0Oo.HISPj7KHQ7(r1, r3, r2)     // Catch:{ all -> 0x049a }
            r0.finish()
            return
        L_0x049a:
            r1 = move-exception
            r0.finish()
            throw r1
        L_0x049f:
            java.lang.Object r0 = r12.o0000OO     // Catch:{ Exception -> 0x04a8 }
            java.util.concurrent.Callable r0 = (java.util.concurrent.Callable) r0     // Catch:{ Exception -> 0x04a8 }
            java.lang.Object r0 = r0.call()     // Catch:{ Exception -> 0x04a8 }
            goto L_0x04a9
        L_0x04a8:
            r0 = 0
        L_0x04a9:
            oOOO0O0O.OooOO0o.R7N8DF4OVS r1 = new oOOO0O0O.OooOO0o.R7N8DF4OVS
            r2 = 1
            r1.<init>((int) r2, (java.lang.Object) r12, (java.lang.Object) r0)
            java.lang.Object r0 = r12.o0000OOO
            android.os.Handler r0 = (android.os.Handler) r0
            r0.post(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOOoo.OooO00o.run():void");
    }

    public String toString() {
        switch (this.o0000OO0) {
            case 5:
                return ((Runnable) this.o0000OOO).toString() + "(scheduled in SynchronizationContext)";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ OooO00o(Object obj, Object obj2, Object obj3, boolean z, int i) {
        this.o0000OO0 = i;
        this.o0000OOo = obj;
        this.o0000OO = obj2;
        this.o0000OOO = obj3;
    }

    public OooO00o(C5661BsUTWEAMAI bsUTWEAMAI, List list, C9741cWbN6pumKk cwbn6pumkk) {
        this.o0000OO0 = 8;
        this.o0000OO = bsUTWEAMAI;
        this.o0000OOo = list;
        this.o0000OOO = cwbn6pumkk;
    }
}
