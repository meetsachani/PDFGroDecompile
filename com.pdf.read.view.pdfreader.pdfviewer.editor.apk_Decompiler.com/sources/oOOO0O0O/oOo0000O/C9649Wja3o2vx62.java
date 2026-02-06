package oOOO0O0O.oOo0000O;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.grpc.internal.ClientStreamListener$RpcProgress;
import java.util.logging.Level;
import oOOO0O0O.OoooO00.BsUTWEAMAI;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7576OooOoO;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO00ooo0.OooO0O0;

/* renamed from: oOOO0O0O.oOo0000O.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C9649Wja3o2vx62 extends BsUTWEAMAI {
    private C7576OooOoO decompressorRegistry = C7576OooOoO.HISPj7KHQ7();
    private boolean deframerClosed = false;
    private Runnable deframerClosedTask;
    private boolean fullStreamDecompression;
    private C9620OooOooo listener;
    private boolean listenerClosed;
    private volatile boolean outboundClosed;
    private final o00O0OOO statsTraceCtx;
    private boolean statusReported;
    private boolean statusReportedIsOk;

    public C9649Wja3o2vx62(int i, o00O0OOO o00o0ooo, C9724o00O0o00 o00o0o00) {
        super(i, o00o0ooo, o00o0o00);
        this.statsTraceCtx = o00o0ooo;
    }

    public static void OooOO0(OooO0O0 oooO0O0, boolean z) {
        oooO0O0.fullStreamDecompression = z;
    }

    public static void OooOO0O(OooO0O0 oooO0O0, C7576OooOoO oooOoO) {
        C5505OooOOO0.OoooOoO(oooO0O0.listener == null, "Already called start");
        C5505OooOOO0.OoooO0O(oooOoO, "decompressorRegistry");
        oooO0O0.decompressorRegistry = oooOoO;
    }

    public static void OooOO0o(OooO0O0 oooO0O0) {
        oooO0O0.outboundClosed = true;
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    public void DxDJysLV5r(boolean z) {
        C5505OooOOO0.OoooOoO(this.statusReported, "status should have been reported on deframer closed");
        this.deframerClosed = true;
        if (this.statusReportedIsOk && z) {
            OooOo00(C7622o0000oO.OyIbF7L6XB.OooO0OO("Encountered end-of-stream mid-frame"), new Object(), true);
        }
        Runnable runnable = this.deframerClosedTask;
        if (runnable != null) {
            runnable.run();
            this.deframerClosedTask = null;
        }
    }

    public final C9620OooOooo OooO0O0() {
        return this.listener;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x001e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOO(oOOO0O0O.oO00ooo0.OooO r5) {
        /*
            r4 = this;
            r0 = 1
            boolean r1 = r4.statusReported     // Catch:{ all -> 0x0014 }
            if (r1 == 0) goto L_0x0016
            java.util.logging.Logger r1 = oOOO0O0O.oOo0000O.eyd3OXAZgV.log     // Catch:{ all -> 0x0014 }
            java.util.logging.Level r2 = java.util.logging.Level.INFO     // Catch:{ all -> 0x0014 }
            java.lang.String r3 = "Received data on closed stream"
            r1.log(r2, r3)     // Catch:{ all -> 0x0014 }
            r5.close()
            return
        L_0x0014:
            r1 = move-exception
            goto L_0x001c
        L_0x0016:
            r4.SJowARcXwM(r5)     // Catch:{ all -> 0x001a }
            return
        L_0x001a:
            r1 = move-exception
            r0 = 0
        L_0x001c:
            if (r0 == 0) goto L_0x0021
            r5.close()
        L_0x0021:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9649Wja3o2vx62.OooOOO(oOOO0O0O.oO00ooo0.OooO):void");
    }

    public final void OooOOO0(C7622o0000oO o0000oo, ClientStreamListener$RpcProgress clientStreamListener$RpcProgress, o0OO00O o0oo00o) {
        if (!this.listenerClosed) {
            this.listenerClosed = true;
            this.statsTraceCtx.OooO0OO(o0000oo);
            if (OyIbF7L6XB() != null) {
                OyIbF7L6XB().R7N8DF4OVS(o0000oo.OooO00o());
            }
            this.listener.OooO0Oo(o0000oo, clientStreamListener$RpcProgress, o0oo00o);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0058  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOOO(oOOO0O0O.oO00ooOo.o0OO00O r4) {
        /*
            r3 = this;
            boolean r0 = r3.statusReported
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "Received headers on closed stream"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooOoO(r0, r2)
            oOOO0O0O.oOo0000O.o00O0OOO r0 = r3.statsTraceCtx
            r0.HISPj7KHQ7()
            oOOO0O0O.oO00ooOo.o00oO0O r0 = oOOO0O0O.oOo0000O.oo000o.DxDJysLV5r
            java.lang.Object r0 = r4.DxDJysLV5r(r0)
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = r3.fullStreamDecompression
            if (r2 == 0) goto L_0x004d
            if (r0 == 0) goto L_0x004d
            java.lang.String r2 = "gzip"
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 == 0) goto L_0x002d
            io.grpc.internal.R7N8DF4OVS r0 = new io.grpc.internal.R7N8DF4OVS
            r0.<init>()
            r3.OooO0oo(r0)
            goto L_0x004e
        L_0x002d:
            java.lang.String r1 = "identity"
            boolean r1 = r0.equalsIgnoreCase(r1)
            if (r1 != 0) goto L_0x004d
            oOOO0O0O.oO00ooOo.o0000oO r4 = oOOO0O0O.oO00ooOo.C7622o0000oO.OyIbF7L6XB
            java.lang.String r1 = "Can't find full stream decompressor for "
            java.lang.String r0 = r1.concat(r0)
            oOOO0O0O.oO00ooOo.o0000oO r4 = r4.OooO0OO(r0)
            io.grpc.StatusRuntimeException r0 = new io.grpc.StatusRuntimeException
            r0.<init>(r4)
            r4 = r3
            oOOO0O0O.oO00ooo0.OooO0O0 r4 = (oOOO0O0O.oO00ooo0.OooO0O0) r4
            r4.eyd3OXAZgV(r0)
            return
        L_0x004d:
            r1 = 0
        L_0x004e:
            oOOO0O0O.oO00ooOo.o00oO0O r0 = oOOO0O0O.oOo0000O.oo000o.Wja3o2vx62
            java.lang.Object r0 = r4.DxDJysLV5r(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L_0x0095
            oOOO0O0O.oO00ooOo.OooOoO r2 = r3.decompressorRegistry
            oOOO0O0O.oO00ooOo.OooOo r2 = r2.eyd3OXAZgV(r0)
            if (r2 != 0) goto L_0x0078
            oOOO0O0O.oO00ooOo.o0000oO r4 = oOOO0O0O.oO00ooOo.C7622o0000oO.OyIbF7L6XB
            java.lang.String r1 = "Can't find decompressor for "
            java.lang.String r0 = r1.concat(r0)
            oOOO0O0O.oO00ooOo.o0000oO r4 = r4.OooO0OO(r0)
            io.grpc.StatusRuntimeException r0 = new io.grpc.StatusRuntimeException
            r0.<init>(r4)
            r4 = r3
            oOOO0O0O.oO00ooo0.OooO0O0 r4 = (oOOO0O0O.oO00ooo0.OooO0O0) r4
            r4.eyd3OXAZgV(r0)
            return
        L_0x0078:
            oOOO0O0O.oO00ooOo.OooOO0o r0 = oOOO0O0O.oO00ooOo.C7563OooOO0o.Wja3o2vx62
            if (r2 == r0) goto L_0x0095
            if (r1 == 0) goto L_0x0092
            oOOO0O0O.oO00ooOo.o0000oO r4 = oOOO0O0O.oO00ooOo.C7622o0000oO.OyIbF7L6XB
            java.lang.String r0 = "Full stream and gRPC message encoding cannot both be set"
            oOOO0O0O.oO00ooOo.o0000oO r4 = r4.OooO0OO(r0)
            io.grpc.StatusRuntimeException r0 = new io.grpc.StatusRuntimeException
            r0.<init>(r4)
            r4 = r3
            oOOO0O0O.oO00ooo0.OooO0O0 r4 = (oOOO0O0O.oO00ooo0.OooO0O0) r4
            r4.eyd3OXAZgV(r0)
            return
        L_0x0092:
            r3.OooO0oO(r2)
        L_0x0095:
            oOOO0O0O.oOo0000O.OooOooo r0 = r3.listener
            r0.Wja3o2vx62(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9649Wja3o2vx62.OooOOOO(oOOO0O0O.oO00ooOo.o0OO00O):void");
    }

    public final void OooOOOo(C7622o0000oO o0000oo, o0OO00O o0oo00o) {
        if (this.statusReported) {
            eyd3OXAZgV.log.log(Level.INFO, "Received trailers on closed stream:\n {1}\n {2}", new Object[]{o0000oo, o0oo00o});
            return;
        }
        this.statsTraceCtx.Wja3o2vx62(o0oo00o);
        OooOo00(o0000oo, o0oo00o, false);
    }

    public final void OooOOo(C9620OooOooo oooOooo) {
        C5505OooOOO0.OoooOoO(this.listener == null, "Already called setListener");
        C5505OooOOO0.OoooO0O(oooOooo, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = oooOooo;
    }

    public final boolean OooOOo0() {
        return this.outboundClosed;
    }

    public final void OooOOoo(C7622o0000oO o0000oo, ClientStreamListener$RpcProgress clientStreamListener$RpcProgress, boolean z, o0OO00O o0oo00o) {
        C5505OooOOO0.OoooO0O(o0000oo, "status");
        if (!this.statusReported || z) {
            this.statusReported = true;
            this.statusReportedIsOk = o0000oo.OooO00o();
            OooO0o0();
            if (this.deframerClosed) {
                this.deframerClosedTask = null;
                OooOOO0(o0000oo, clientStreamListener$RpcProgress, o0oo00o);
                return;
            }
            this.deframerClosedTask = new BsUTWEAMAI(this, o0000oo, clientStreamListener$RpcProgress, o0oo00o, 4);
            cWbN6pumKk(z);
        }
    }

    public final void OooOo00(C7622o0000oO o0000oo, o0OO00O o0oo00o, boolean z) {
        OooOOoo(o0000oo, ClientStreamListener$RpcProgress.PROCESSED, z, o0oo00o);
    }
}
