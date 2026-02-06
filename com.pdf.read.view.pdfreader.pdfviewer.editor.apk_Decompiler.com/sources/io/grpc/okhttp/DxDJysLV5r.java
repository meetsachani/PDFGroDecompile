package io.grpc.okhttp;

import io.grpc.Status$Code;
import io.grpc.internal.ClientStreamListener$RpcProgress;
import io.grpc.internal.GrpcUtil$Http2Error;
import io.grpc.okhttp.internal.framed.ErrorCode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO00ooo0.OooO0OO;
import oOOO0O0O.oO00ooo0.OooO0o;
import oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oOo0000O.C9731o0ooOoO;
import oOOO0O0O.oOo000oo.C9748OooO0Oo;
import oOOO0O0O.oOo000oo.C9752SJowARcXwM;
import okio.ByteString;

public final class DxDJysLV5r implements Runnable {
    private final BsUTWEAMAI logger = new BsUTWEAMAI(Level.FINE);
    public boolean o0000OO = true;
    public final C9752SJowARcXwM o0000OO0;
    public final /* synthetic */ OooO0o o0000OOO;

    public DxDJysLV5r(OooO0o oooO0o, C9752SJowARcXwM sJowARcXwM) {
        this.o0000OOO = oooO0o;
        this.o0000OO0 = sJowARcXwM;
    }

    public final void BsUTWEAMAI(ArrayList arrayList, int i, int i2) {
        this.logger.cWbN6pumKk(OkHttpFrameLogger$Direction.INBOUND, i, i2, arrayList);
        synchronized (this.o0000OOO.lock) {
            this.o0000OOO.frameWriter.o0000oo(i, ErrorCode.PROTOCOL_ERROR);
        }
    }

    public final void DxDJysLV5r(boolean z, int i, int i2) {
        C9731o0ooOoO o0ooooo;
        long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
        this.logger.BsUTWEAMAI(OkHttpFrameLogger$Direction.INBOUND, j);
        if (!z) {
            synchronized (this.o0000OOO.lock) {
                this.o0000OOO.frameWriter.ping(true, i, i2);
            }
            return;
        }
        synchronized (this.o0000OOO.lock) {
            try {
                if (this.o0000OOO.ping == null) {
                    OooO0o.log.warning("Received unexpected ping ack. No ping outstanding");
                } else if (this.o0000OOO.ping.BsUTWEAMAI() == j) {
                    o0ooooo = this.o0000OOO.ping;
                    this.o0000OOO.ping = null;
                } else {
                    Logger OooOOO0 = OooO0o.log;
                    Level level = Level.WARNING;
                    Locale locale = Locale.US;
                    long BsUTWEAMAI = this.o0000OOO.ping.BsUTWEAMAI();
                    OooOOO0.log(level, "Received unexpected ping ack. Expecting " + BsUTWEAMAI + ", got " + j);
                }
                o0ooooo = null;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (o0ooooo != null) {
            o0ooooo.Wja3o2vx62();
        }
    }

    /* JADX WARNING: type inference failed for: r8v8, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public final void HISPj7KHQ7(boolean z, int i, C8770OooO0O0 oooO0O0, int i2, int i3) {
        this.logger.Wja3o2vx62(OkHttpFrameLogger$Direction.INBOUND, i, oooO0O0.HISPj7KHQ7(), i2, z);
        OooO0OO Oooo0o0 = this.o0000OOO.Oooo0o0(i);
        if (Oooo0o0 != null) {
            long j = (long) i2;
            oooO0O0.OoooO0(j);
            ? obj = new Object();
            obj.write(oooO0O0.HISPj7KHQ7(), j);
            Oooo0o0.OooOoo0().getClass();
            C7767Wja3o2vx62.DxDJysLV5r();
            synchronized (this.o0000OOO.lock) {
                Oooo0o0.OooOoo0().Oooo00o(i3 - i2, z, obj);
            }
        } else if (this.o0000OOO.Oooo0oO(i)) {
            synchronized (this.o0000OOO.lock) {
                this.o0000OOO.frameWriter.o0000oo(i, ErrorCode.STREAM_CLOSED);
            }
            oooO0O0.skip((long) i2);
        } else {
            OooO0o oooO0o = this.o0000OOO;
            ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
            OooO0o.OooOOOO(oooO0o, errorCode, "Received data for unknown stream: " + i);
            return;
        }
        OooO0o.OooOOo(this.o0000OOO, i3);
        if (((float) this.o0000OOO.connectionUnacknowledgedBytesRead) >= ((float) this.o0000OOO.initialWindowSize) * 0.5f) {
            synchronized (this.o0000OOO.lock) {
                this.o0000OOO.frameWriter.windowUpdate(0, (long) this.o0000OOO.connectionUnacknowledgedBytesRead);
            }
            this.o0000OOO.connectionUnacknowledgedBytesRead = 0;
        }
    }

    public final void R7N8DF4OVS(int i, ErrorCode errorCode) {
        this.logger.SJowARcXwM(OkHttpFrameLogger$Direction.INBOUND, i, errorCode);
        C7622o0000oO eyd3OXAZgV = OooO0o.OoooOo0(errorCode).eyd3OXAZgV("Rst Stream");
        boolean z = eyd3OXAZgV.SJowARcXwM() == Status$Code.CANCELLED || eyd3OXAZgV.SJowARcXwM() == Status$Code.DEADLINE_EXCEEDED;
        synchronized (this.o0000OOO.lock) {
            try {
                OooO0OO oooO0OO = (OooO0OO) this.o0000OOO.streams.get(Integer.valueOf(i));
                if (oooO0OO != null) {
                    oooO0OO.OooOoo0().getClass();
                    C7767Wja3o2vx62.DxDJysLV5r();
                    this.o0000OOO.Oooo00O(i, eyd3OXAZgV, errorCode == ErrorCode.REFUSED_STREAM ? ClientStreamListener$RpcProgress.REFUSED : ClientStreamListener$RpcProgress.PROCESSED, z, (ErrorCode) null, (o0OO00O) null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0075, code lost:
        if (r9 == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0077, code lost:
        r9 = r7.o0000OOO;
        r10 = io.grpc.okhttp.internal.framed.ErrorCode.PROTOCOL_ERROR;
        oOOO0O0O.oO00ooo0.OooO0o.OooOOOO(r9, r10, "Received window_update for unknown stream: " + r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM(int r8, long r9) {
        /*
            r7 = this;
            io.grpc.okhttp.BsUTWEAMAI r0 = r7.logger
            io.grpc.okhttp.OkHttpFrameLogger$Direction r1 = io.grpc.okhttp.OkHttpFrameLogger$Direction.INBOUND
            r0.OooO0O0(r1, r8, r9)
            r0 = 0
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x002c
            java.lang.String r9 = "Received 0 flow control window increment."
            if (r8 != 0) goto L_0x0019
            oOOO0O0O.oO00ooo0.OooO0o r8 = r7.o0000OOO
            io.grpc.okhttp.internal.framed.ErrorCode r10 = io.grpc.okhttp.internal.framed.ErrorCode.PROTOCOL_ERROR
            oOOO0O0O.oO00ooo0.OooO0o.OooOOOO(r8, r10, r9)
            goto L_0x002b
        L_0x0019:
            oOOO0O0O.oO00ooo0.OooO0o r0 = r7.o0000OOO
            oOOO0O0O.oO00ooOo.o0000oO r10 = oOOO0O0O.oO00ooOo.C7622o0000oO.OyIbF7L6XB
            oOOO0O0O.oO00ooOo.o0000oO r2 = r10.OooO0OO(r9)
            io.grpc.internal.ClientStreamListener$RpcProgress r3 = io.grpc.internal.ClientStreamListener$RpcProgress.PROCESSED
            io.grpc.okhttp.internal.framed.ErrorCode r5 = io.grpc.okhttp.internal.framed.ErrorCode.PROTOCOL_ERROR
            r6 = 0
            r4 = 0
            r1 = r8
            r0.Oooo00O(r1, r2, r3, r4, r5, r6)
        L_0x002b:
            return
        L_0x002c:
            oOOO0O0O.oO00ooo0.OooO0o r0 = r7.o0000OOO
            java.lang.Object r0 = r0.lock
            monitor-enter(r0)
            if (r8 != 0) goto L_0x0044
            oOOO0O0O.oO00ooo0.OooO0o r8 = r7.o0000OOO     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO00ooo0.OooOOo0 r8 = r8.outboundFlow     // Catch:{ all -> 0x0042 }
            r1 = 0
            int r9 = (int) r9     // Catch:{ all -> 0x0042 }
            r8.R7N8DF4OVS(r1, r9)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return
        L_0x0042:
            r8 = move-exception
            goto L_0x008d
        L_0x0044:
            oOOO0O0O.oO00ooo0.OooO0o r1 = r7.o0000OOO     // Catch:{ all -> 0x0042 }
            java.util.Map r1 = r1.streams     // Catch:{ all -> 0x0042 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0042 }
            java.lang.Object r1 = r1.get(r2)     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO00ooo0.OooO0OO r1 = (oOOO0O0O.oO00ooo0.OooO0OO) r1     // Catch:{ all -> 0x0042 }
            if (r1 == 0) goto L_0x0069
            oOOO0O0O.oO00ooo0.OooO0o r2 = r7.o0000OOO     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO00ooo0.OooOOo0 r2 = r2.outboundFlow     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO00ooo0.OooO0O0 r1 = r1.OooOoo0()     // Catch:{ all -> 0x0042 }
            oOOO0O0O.oO00ooo0.OooOOOO r1 = r1.OooOooO()     // Catch:{ all -> 0x0042 }
            int r9 = (int) r9     // Catch:{ all -> 0x0042 }
            r2.R7N8DF4OVS(r1, r9)     // Catch:{ all -> 0x0042 }
            goto L_0x0073
        L_0x0069:
            oOOO0O0O.oO00ooo0.OooO0o r9 = r7.o0000OOO     // Catch:{ all -> 0x0042 }
            boolean r9 = r9.Oooo0oO(r8)     // Catch:{ all -> 0x0042 }
            if (r9 != 0) goto L_0x0073
            r9 = 1
            goto L_0x0074
        L_0x0073:
            r9 = 0
        L_0x0074:
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            if (r9 == 0) goto L_0x008c
            oOOO0O0O.oO00ooo0.OooO0o r9 = r7.o0000OOO
            io.grpc.okhttp.internal.framed.ErrorCode r10 = io.grpc.okhttp.internal.framed.ErrorCode.PROTOCOL_ERROR
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Received window_update for unknown stream: "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            oOOO0O0O.oO00ooo0.OooO0o.OooOOOO(r9, r10, r8)
        L_0x008c:
            return
        L_0x008d:
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.DxDJysLV5r.SJowARcXwM(int, long):void");
    }

    public final void Wja3o2vx62(int i, ErrorCode errorCode, ByteString byteString) {
        this.logger.eyd3OXAZgV(OkHttpFrameLogger$Direction.INBOUND, i, errorCode, byteString);
        ErrorCode errorCode2 = ErrorCode.ENHANCE_YOUR_CALM;
        OooO0o oooO0o = this.o0000OOO;
        if (errorCode == errorCode2) {
            String utf8 = byteString.utf8();
            Logger OooOOO0 = OooO0o.log;
            Level level = Level.WARNING;
            OooOOO0.log(level, this + ": Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: " + utf8);
            if ("too_many_pings".equals(utf8)) {
                oooO0o.tooManyPingsRunnable.run();
            }
        }
        C7622o0000oO eyd3OXAZgV = GrpcUtil$Http2Error.statusForCode((long) errorCode.httpCode).eyd3OXAZgV("Received Goaway");
        if (byteString.size() > 0) {
            eyd3OXAZgV = eyd3OXAZgV.eyd3OXAZgV(byteString.utf8());
        }
        int i2 = OooO0o.eyd3OXAZgV;
        oooO0o.OoooO(i, (ErrorCode) null, eyd3OXAZgV);
    }

    public final void cWbN6pumKk(C9748OooO0Oo oooO0Oo) {
        boolean z;
        this.logger.OyIbF7L6XB(OkHttpFrameLogger$Direction.INBOUND, oooO0Oo);
        synchronized (this.o0000OOO.lock) {
            try {
                if (oooO0Oo.DxDJysLV5r(4)) {
                    this.o0000OOO.maxConcurrentStreams = oooO0Oo.HISPj7KHQ7(4);
                }
                if (oooO0Oo.DxDJysLV5r(7)) {
                    z = this.o0000OOO.outboundFlow.BsUTWEAMAI(oooO0Oo.HISPj7KHQ7(7));
                } else {
                    z = false;
                }
                if (this.o0000OO) {
                    OooO0o oooO0o = this.o0000OOO;
                    oooO0o.attributes = oooO0o.listener.OyIbF7L6XB(this.o0000OOO.attributes);
                    this.o0000OOO.listener.R7N8DF4OVS();
                    this.o0000OO = false;
                }
                this.o0000OOO.frameWriter.OooOOOO(oooO0Oo);
                if (z) {
                    this.o0000OOO.outboundFlow.cWbN6pumKk();
                }
                this.o0000OOO.OoooOO0();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r11v2, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public final void eyd3OXAZgV(int r9, java.util.ArrayList r10, boolean r11) {
        /*
            r8 = this;
            r0 = 1
            io.grpc.okhttp.BsUTWEAMAI r1 = r8.logger
            io.grpc.okhttp.OkHttpFrameLogger$Direction r2 = io.grpc.okhttp.OkHttpFrameLogger$Direction.INBOUND
            r1.DxDJysLV5r(r2, r9, r10, r11)
            oOOO0O0O.oO00ooo0.OooO0o r1 = r8.o0000OOO
            int r1 = r1.maxInboundMetadataSize
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            if (r1 == r2) goto L_0x007a
            r1 = 0
            r4 = r3
        L_0x0017:
            int r5 = r10.size()
            if (r4 >= r5) goto L_0x0036
            java.lang.Object r5 = r10.get(r4)
            oOOO0O0O.oOo000oo.Wja3o2vx62 r5 = (oOOO0O0O.oOo000oo.C9753Wja3o2vx62) r5
            okio.ByteString r6 = r5.HISPj7KHQ7
            int r6 = r6.size()
            int r6 = r6 + 32
            okio.ByteString r5 = r5.Wja3o2vx62
            int r5 = r5.size()
            int r5 = r5 + r6
            long r5 = (long) r5
            long r1 = r1 + r5
            int r4 = r4 + r0
            goto L_0x0017
        L_0x0036:
            r4 = 2147483647(0x7fffffff, double:1.060997895E-314)
            long r1 = java.lang.Math.min(r1, r4)
            int r1 = (int) r1
            oOOO0O0O.oO00ooo0.OooO0o r2 = r8.o0000OOO
            int r2 = r2.maxInboundMetadataSize
            if (r1 <= r2) goto L_0x007a
            oOOO0O0O.oO00ooOo.o0000oO r2 = oOOO0O0O.oO00ooOo.C7622o0000oO.cWbN6pumKk
            java.util.Locale r4 = java.util.Locale.US
            if (r11 == 0) goto L_0x004f
            java.lang.String r4 = "trailer"
            goto L_0x0051
        L_0x004f:
            java.lang.String r4 = "header"
        L_0x0051:
            oOOO0O0O.oO00ooo0.OooO0o r5 = r8.o0000OOO
            int r5 = r5.maxInboundMetadataSize
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Response "
            r6.<init>(r7)
            r6.append(r4)
            java.lang.String r4 = " metadata larger than "
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = ": "
            r6.append(r4)
            r6.append(r1)
            java.lang.String r1 = r6.toString()
            oOOO0O0O.oO00ooOo.o0000oO r1 = r2.OooO0OO(r1)
            goto L_0x007b
        L_0x007a:
            r1 = 0
        L_0x007b:
            oOOO0O0O.oO00ooo0.OooO0o r2 = r8.o0000OOO
            java.lang.Object r2 = r2.lock
            monitor-enter(r2)
            oOOO0O0O.oO00ooo0.OooO0o r4 = r8.o0000OOO     // Catch:{ all -> 0x00a8 }
            java.util.Map r4 = r4.streams     // Catch:{ all -> 0x00a8 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x00a8 }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ all -> 0x00a8 }
            oOOO0O0O.oO00ooo0.OooO0OO r4 = (oOOO0O0O.oO00ooo0.OooO0OO) r4     // Catch:{ all -> 0x00a8 }
            if (r4 != 0) goto L_0x00aa
            oOOO0O0O.oO00ooo0.OooO0o r10 = r8.o0000OOO     // Catch:{ all -> 0x00a8 }
            boolean r10 = r10.Oooo0oO(r9)     // Catch:{ all -> 0x00a8 }
            if (r10 == 0) goto L_0x00f7
            oOOO0O0O.oO00ooo0.OooO0o r10 = r8.o0000OOO     // Catch:{ all -> 0x00a8 }
            io.grpc.okhttp.HISPj7KHQ7 r10 = r10.frameWriter     // Catch:{ all -> 0x00a8 }
            io.grpc.okhttp.internal.framed.ErrorCode r11 = io.grpc.okhttp.internal.framed.ErrorCode.STREAM_CLOSED     // Catch:{ all -> 0x00a8 }
            r10.o0000oo(r9, r11)     // Catch:{ all -> 0x00a8 }
            goto L_0x00f6
        L_0x00a8:
            r9 = move-exception
            goto L_0x0110
        L_0x00aa:
            if (r1 != 0) goto L_0x00dd
            oOOO0O0O.oO00ooo0.OooO0O0 r0 = r4.OooOoo0()     // Catch:{ all -> 0x00a8 }
            r0.getClass()     // Catch:{ all -> 0x00a8 }
            oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62.DxDJysLV5r()     // Catch:{ all -> 0x00a8 }
            oOOO0O0O.oO00ooo0.OooO0O0 r0 = r4.OooOoo0()     // Catch:{ all -> 0x00a8 }
            r0.getClass()     // Catch:{ all -> 0x00a8 }
            if (r11 == 0) goto L_0x00ce
            byte[][] r10 = oOOO0O0O.oO00ooo0.C7653OooOOo.HISPj7KHQ7(r10)     // Catch:{ all -> 0x00a8 }
            java.nio.charset.Charset r11 = oOOO0O0O.oO00ooOo.C7596OoooOO0.HISPj7KHQ7     // Catch:{ all -> 0x00a8 }
            oOOO0O0O.oO00ooOo.o0OO00O r11 = new oOOO0O0O.oO00ooOo.o0OO00O     // Catch:{ all -> 0x00a8 }
            r11.<init>(r10)     // Catch:{ all -> 0x00a8 }
            r0.OooOo(r11)     // Catch:{ all -> 0x00a8 }
            goto L_0x00f6
        L_0x00ce:
            byte[][] r10 = oOOO0O0O.oO00ooo0.C7653OooOOo.HISPj7KHQ7(r10)     // Catch:{ all -> 0x00a8 }
            java.nio.charset.Charset r11 = oOOO0O0O.oO00ooOo.C7596OoooOO0.HISPj7KHQ7     // Catch:{ all -> 0x00a8 }
            oOOO0O0O.oO00ooOo.o0OO00O r11 = new oOOO0O0O.oO00ooOo.o0OO00O     // Catch:{ all -> 0x00a8 }
            r11.<init>(r10)     // Catch:{ all -> 0x00a8 }
            r0.OooOo0o(r11)     // Catch:{ all -> 0x00a8 }
            goto L_0x00f6
        L_0x00dd:
            if (r11 != 0) goto L_0x00ea
            oOOO0O0O.oO00ooo0.OooO0o r10 = r8.o0000OOO     // Catch:{ all -> 0x00a8 }
            io.grpc.okhttp.HISPj7KHQ7 r10 = r10.frameWriter     // Catch:{ all -> 0x00a8 }
            io.grpc.okhttp.internal.framed.ErrorCode r11 = io.grpc.okhttp.internal.framed.ErrorCode.CANCEL     // Catch:{ all -> 0x00a8 }
            r10.o0000oo(r9, r11)     // Catch:{ all -> 0x00a8 }
        L_0x00ea:
            oOOO0O0O.oO00ooo0.OooO0O0 r10 = r4.OooOoo0()     // Catch:{ all -> 0x00a8 }
            oOOO0O0O.oO00ooOo.o0OO00O r11 = new oOOO0O0O.oO00ooOo.o0OO00O     // Catch:{ all -> 0x00a8 }
            r11.<init>()     // Catch:{ all -> 0x00a8 }
            r10.OooOo00(r1, r11, r3)     // Catch:{ all -> 0x00a8 }
        L_0x00f6:
            r0 = r3
        L_0x00f7:
            monitor-exit(r2)     // Catch:{ all -> 0x00a8 }
            if (r0 == 0) goto L_0x010f
            oOOO0O0O.oO00ooo0.OooO0o r10 = r8.o0000OOO
            io.grpc.okhttp.internal.framed.ErrorCode r11 = io.grpc.okhttp.internal.framed.ErrorCode.PROTOCOL_ERROR
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Received header for unknown stream: "
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            oOOO0O0O.oO00ooo0.OooO0o.OooOOOO(r10, r11, r9)
        L_0x010f:
            return
        L_0x0110:
            monitor-exit(r2)     // Catch:{ all -> 0x00a8 }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.DxDJysLV5r.eyd3OXAZgV(int, java.util.ArrayList, boolean):void");
    }

    public final void run() {
        C7622o0000oO OooOO0o;
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("OkHttpClientTransport");
        while (this.o0000OO0.Wja3o2vx62(this)) {
            try {
                if (this.o0000OOO.keepAliveManager != null) {
                    this.o0000OOO.keepAliveManager.OooO0OO();
                }
            } catch (Throwable th) {
                try {
                    this.o0000OO0.close();
                } catch (IOException e) {
                    OooO0o.log.log(Level.INFO, "Exception closing frame reader", e);
                } catch (RuntimeException e2) {
                    if (!"bio == null".equals(e2.getMessage())) {
                        throw e2;
                    }
                }
                this.o0000OOO.listener.OooO0Oo();
                Thread.currentThread().setName(name);
                throw th;
            }
        }
        synchronized (this.o0000OOO.lock) {
            OooOO0o = this.o0000OOO.goAwayStatus;
        }
        if (OooOO0o == null) {
            OooOO0o = C7622o0000oO.OooO00o.OooO0OO("End of stream or IOException");
        }
        this.o0000OOO.OoooO(0, ErrorCode.INTERNAL_ERROR, OooOO0o);
        try {
            this.o0000OO0.close();
        } catch (IOException e3) {
            e = e3;
        } catch (RuntimeException e4) {
            if (!"bio == null".equals(e4.getMessage())) {
                throw e4;
            }
        }
        this.o0000OOO.listener.OooO0Oo();
        Thread.currentThread().setName(name);
        OooO0o.log.log(Level.INFO, "Exception closing frame reader", e);
        this.o0000OOO.listener.OooO0Oo();
        Thread.currentThread().setName(name);
    }
}
