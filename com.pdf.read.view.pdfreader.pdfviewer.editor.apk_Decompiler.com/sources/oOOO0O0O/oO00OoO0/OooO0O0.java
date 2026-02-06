package oOOO0O0O.oO00ooo0;

import io.grpc.internal.ClientStreamListener$RpcProgress;
import io.grpc.okhttp.HISPj7KHQ7;
import io.grpc.okhttp.internal.framed.ErrorCode;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o00oO0O;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO0OO0Oo.C7766HISPj7KHQ7;
import oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62;
import oOOO0O0O.oO0OO0Oo.eyd3OXAZgV;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oOo0000O.C9719o00O0Oo;
import oOOO0O0O.oOo0000O.C9730o0ooOO0;
import oOOO0O0O.oOo0000O.o00O0OOO;
import oOOO0O0O.oOo0000O.oo000o;
import oOOO0O0O.oOo000oo.C9753Wja3o2vx62;
import okio.ByteString;

public final class OooO0O0 extends C9730o0ooOO0 implements OooOOO {
    public final /* synthetic */ OooO0OO HISPj7KHQ7;
    private boolean canStart = true;
    private boolean cancelSent = false;
    private boolean flushPendingData = false;
    private final HISPj7KHQ7 frameWriter;
    private int id = -1;
    private final int initialWindowSize;
    /* access modifiers changed from: private */
    public final Object lock;
    private final C7654OooOOo0 outboundFlow;
    private OooOOOO outboundFlowState;
    private C8803OyIbF7L6XB pendingData = new Object();
    private boolean pendingDataHasEndOfStream = false;
    private int processedWindow;
    private List<C9753Wja3o2vx62> requestHeaders;
    private final eyd3OXAZgV tag;
    private final OooO0o transport;
    private int window;

    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooO0O0(OooO0OO oooO0OO, int i, o00O0OOO o00o0ooo, Object obj, HISPj7KHQ7 hISPj7KHQ7, C7654OooOOo0 oooOOo0, OooO0o oooO0o, int i2) {
        super(i, o00o0ooo, oooO0OO.OooOOOO());
        this.HISPj7KHQ7 = oooO0OO;
        C5505OooOOO0.OoooO0O(obj, "lock");
        this.lock = obj;
        this.frameWriter = hISPj7KHQ7;
        this.outboundFlow = oooOOo0;
        this.transport = oooO0o;
        this.window = i2;
        this.processedWindow = i2;
        this.initialWindowSize = i2;
        C7767Wja3o2vx62.Wja3o2vx62();
        this.tag = C7766HISPj7KHQ7.HISPj7KHQ7;
    }

    public static void OooOoOO(OooO0O0 oooO0O0, o0OO00O o0oo00o, String str) {
        OooO0OO oooO0OO = oooO0O0.HISPj7KHQ7;
        String OooOo0O = oooO0OO.authority;
        String OooOo0o = oooO0OO.userAgent;
        boolean OooOOoo = oooO0OO.useGet;
        boolean Oooo0o = oooO0O0.transport.Oooo0o();
        C9753Wja3o2vx62 wja3o2vx62 = C7656R7N8DF4OVS.HISPj7KHQ7;
        C5505OooOOO0.OoooO0O(o0oo00o, "headers");
        C5505OooOOO0.OoooO0O(str, "defaultPath");
        C5505OooOOO0.OoooO0O(OooOo0O, "authority");
        o0oo00o.Wja3o2vx62(oo000o.cWbN6pumKk);
        o0oo00o.Wja3o2vx62(oo000o.SJowARcXwM);
        o00oO0O o00oo0o = oo000o.OyIbF7L6XB;
        o0oo00o.Wja3o2vx62(o00oo0o);
        ArrayList arrayList = new ArrayList(o0oo00o.BsUTWEAMAI() + 7);
        if (Oooo0o) {
            arrayList.add(C7656R7N8DF4OVS.Wja3o2vx62);
        } else {
            arrayList.add(C7656R7N8DF4OVS.HISPj7KHQ7);
        }
        if (OooOOoo) {
            arrayList.add(C7656R7N8DF4OVS.DxDJysLV5r);
        } else {
            arrayList.add(C7656R7N8DF4OVS.eyd3OXAZgV);
        }
        arrayList.add(new C9753Wja3o2vx62(C9753Wja3o2vx62.SJowARcXwM, OooOo0O));
        arrayList.add(new C9753Wja3o2vx62(C9753Wja3o2vx62.R7N8DF4OVS, str));
        arrayList.add(new C9753Wja3o2vx62(o00oo0o.Wja3o2vx62(), OooOo0o));
        arrayList.add(C7656R7N8DF4OVS.BsUTWEAMAI);
        arrayList.add(C7656R7N8DF4OVS.R7N8DF4OVS);
        byte[][] Wja3o2vx62 = C9719o00O0Oo.Wja3o2vx62(o0oo00o);
        for (int i = 0; i < Wja3o2vx62.length; i += 2) {
            ByteString of = ByteString.of(Wja3o2vx62[i]);
            if (!(of.size() == 0 || of.getByte(0) == 58)) {
                arrayList.add(new C9753Wja3o2vx62(of, ByteString.of(Wja3o2vx62[i + 1])));
            }
        }
        oooO0O0.requestHeaders = arrayList;
        oooO0O0.transport.OoooOOo(oooO0OO);
    }

    public static void OooOoo0(OooO0O0 oooO0O0, C8803OyIbF7L6XB oyIbF7L6XB, boolean z, boolean z2) {
        if (!oooO0O0.cancelSent) {
            if (oooO0O0.canStart) {
                oooO0O0.pendingData.write(oyIbF7L6XB, (long) ((int) oyIbF7L6XB.o000oOoO()));
                oooO0O0.pendingDataHasEndOfStream |= z;
                oooO0O0.flushPendingData |= z2;
                return;
            }
            C5505OooOOO0.OoooOoO(oooO0O0.id != -1, "streamId should be set");
            oooO0O0.outboundFlow.DxDJysLV5r(z, oooO0O0.outboundFlowState, oyIbF7L6XB, z2);
        }
    }

    public final void DxDJysLV5r(boolean z) {
        if (!OooOOo0()) {
            this.transport.Oooo00O(this.id, (C7622o0000oO) null, ClientStreamListener$RpcProgress.PROCESSED, false, ErrorCode.CANCEL, (o0OO00O) null);
        } else {
            this.transport.Oooo00O(this.id, (C7622o0000oO) null, ClientStreamListener$RpcProgress.PROCESSED, false, (ErrorCode) null, (o0OO00O) null);
        }
        super.DxDJysLV5r(z);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: oOOO0O0O.oO00ooOo.o0OO00O} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: oOOO0O0O.oO00ooOo.o0OO00O} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: oOOO0O0O.oO00ooOo.o0OO00O} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOoo(oOOO0O0O.oO00ooOo.C7622o0000oO r9, oOOO0O0O.oO00ooOo.o0OO00O r10, boolean r11) {
        /*
            r8 = this;
            boolean r0 = r8.cancelSent
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            r0 = 1
            r8.cancelSent = r0
            boolean r1 = r8.canStart
            if (r1 == 0) goto L_0x002a
            oOOO0O0O.oO00ooo0.OooO0o r11 = r8.transport
            oOOO0O0O.oO00ooo0.OooO0OO r1 = r8.HISPj7KHQ7
            r11.OoooO0(r1)
            r11 = 0
            r8.requestHeaders = r11
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r11 = r8.pendingData
            r11.Wja3o2vx62()
            r11 = 0
            r8.canStart = r11
            if (r10 == 0) goto L_0x0021
            goto L_0x0026
        L_0x0021:
            oOOO0O0O.oO00ooOo.o0OO00O r10 = new oOOO0O0O.oO00ooOo.o0OO00O
            r10.<init>()
        L_0x0026:
            r8.OooOo00(r9, r10, r0)
            goto L_0x0038
        L_0x002a:
            oOOO0O0O.oO00ooo0.OooO0o r1 = r8.transport
            int r2 = r8.id
            io.grpc.internal.ClientStreamListener$RpcProgress r4 = io.grpc.internal.ClientStreamListener$RpcProgress.PROCESSED
            io.grpc.okhttp.internal.framed.ErrorCode r6 = io.grpc.okhttp.internal.framed.ErrorCode.CANCEL
            r3 = r9
            r5 = r11
            r7 = r10
            r1.Oooo00O(r2, r3, r4, r5, r6, r7)
        L_0x0038:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooo0.OooO0O0.OooOoo(oOOO0O0O.oO00ooOo.o0000oO, oOOO0O0O.oO00ooOo.o0OO00O, boolean):void");
    }

    public final OooOOOO OooOooO() {
        OooOOOO oooOOOO;
        synchronized (this.lock) {
            oooOOOO = this.outboundFlowState;
        }
        return oooOOOO;
    }

    public final int OooOooo() {
        return this.id;
    }

    public final void Oooo000(Runnable runnable) {
        synchronized (this.lock) {
            runnable.run();
        }
    }

    public final void Oooo00O(int i) {
        C5505OooOOO0.OoooOOO(i, "the stream has been started with id %s", this.id == -1);
        this.id = i;
        this.outboundFlowState = this.outboundFlow.eyd3OXAZgV(this, i);
        OooO0OO oooO0OO = this.HISPj7KHQ7;
        OooO0O0 OooOo = oooO0OO.state;
        super.OooO0Oo();
        OooOo.OyIbF7L6XB().eyd3OXAZgV();
        if (this.canStart) {
            this.frameWriter.OooOoo(this.id, this.requestHeaders, oooO0OO.useGet);
            oooO0OO.statsTraceCtx.eyd3OXAZgV();
            this.requestHeaders = null;
            if (this.pendingData.o000oOoO() > 0) {
                this.outboundFlow.DxDJysLV5r(this.pendingDataHasEndOfStream, this.outboundFlowState, this.pendingData, this.flushPendingData);
            }
            this.canStart = false;
        }
    }

    public final void Oooo00o(int i, boolean z, C8803OyIbF7L6XB oyIbF7L6XB) {
        int o000oOoO = this.window - (((int) oyIbF7L6XB.o000oOoO()) + i);
        this.window = o000oOoO;
        this.processedWindow -= i;
        if (o000oOoO < 0) {
            this.frameWriter.o0000oo(this.id, ErrorCode.FLOW_CONTROL_ERROR);
            this.transport.Oooo00O(this.id, C7622o0000oO.OyIbF7L6XB.OooO0OO("Received data size exceeded our receiving window size"), ClientStreamListener$RpcProgress.PROCESSED, false, (ErrorCode) null, (o0OO00O) null);
            return;
        }
        OooOo0O(new OooO(oyIbF7L6XB), z);
    }

    public final void Wja3o2vx62(int i) {
        int i2 = this.processedWindow - i;
        this.processedWindow = i2;
        int i3 = this.initialWindowSize;
        if (((float) i2) <= ((float) i3) * 0.5f) {
            int i4 = i3 - i2;
            this.window += i4;
            this.processedWindow = i2 + i4;
            this.frameWriter.windowUpdate(this.id, (long) i4);
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    public final void eyd3OXAZgV(Throwable th) {
        OooOoo(C7622o0000oO.R7N8DF4OVS(th), new Object(), true);
    }
}
