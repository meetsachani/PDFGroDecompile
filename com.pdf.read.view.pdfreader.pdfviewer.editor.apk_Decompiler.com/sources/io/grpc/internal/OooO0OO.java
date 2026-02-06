package io.grpc.internal;

import io.grpc.StatusRuntimeException;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7563OooOO0o;
import oOOO0O0O.oO00ooOo.C7571OooOo;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooo0.OooO;
import oOOO0O0O.oOo0000O.C9625Oooo0OO;
import oOOO0O0O.oOo0000O.C9629Oooo0oo;
import oOOO0O0O.oOo0000O.C9691o000o00o;
import oOOO0O0O.oOo0000O.C9693o000o0O0;
import oOOO0O0O.oOo0000O.C9724o00O0o00;
import oOOO0O0O.oOo0000O.o000O00;
import oOOO0O0O.oOo0000O.o000O00O;
import oOOO0O0O.oOo0000O.o000Oo0;
import oOOO0O0O.oOo0000O.o00O0OOO;

public final class OooO0OO implements Closeable, C9629Oooo0oo {
    private static final int COMPRESSED_FLAG_MASK = 1;
    private static final int HEADER_LENGTH = 5;
    private static final int MAX_BUFFER_SIZE = 2097152;
    private static final int RESERVED_MASK = 254;
    private boolean closeWhenComplete = false;
    private boolean compressedFlag;
    private int currentMessageSeqNo = -1;
    private C7571OooOo decompressor;
    private R7N8DF4OVS fullStreamDecompressor;
    private boolean inDelivery = false;
    private int inboundBodyWireSize;
    private byte[] inflatedBuffer;
    private int inflatedIndex;
    private o000Oo0 listener;
    private int maxInboundMessageSize;
    private C9625Oooo0OO nextFrame;
    private long pendingDeliveries;
    private int requiredLength = 5;
    private MessageDeframer$State state = MessageDeframer$State.HEADER;
    private final o00O0OOO statsTraceCtx;
    private volatile boolean stopDelivery = false;
    private final C9724o00O0o00 transportTracer;
    private C9625Oooo0OO unprocessed = new C9625Oooo0OO();

    public OooO0OO(o000Oo0 o000oo0, int i, o00O0OOO o00o0ooo, C9724o00O0o00 o00o0o00) {
        C7563OooOO0o oooOO0o = C7563OooOO0o.Wja3o2vx62;
        C5505OooOOO0.OoooO0O(o000oo0, "sink");
        this.listener = o000oo0;
        this.decompressor = oooOO0o;
        this.maxInboundMessageSize = i;
        this.statsTraceCtx = o00o0ooo;
        C5505OooOOO0.OoooO0O(o00o0o00, "transportTracer");
        this.transportTracer = o00o0o00;
    }

    public final void DxDJysLV5r(int i) {
        this.maxInboundMessageSize = i;
    }

    public final void OooO0O0() {
        if (!this.inDelivery) {
            boolean z = true;
            this.inDelivery = true;
            while (!this.stopDelivery && this.pendingDeliveries > 0 && OooOOOo()) {
                try {
                    int i = OooO0O0.HISPj7KHQ7[this.state.ordinal()];
                    if (i == 1) {
                        OooOOO();
                    } else if (i == 2) {
                        OooO0oo();
                        this.pendingDeliveries--;
                    } else {
                        throw new AssertionError("Invalid state: " + this.state);
                    }
                } catch (Throwable th) {
                    this.inDelivery = false;
                    throw th;
                }
            }
            if (this.stopDelivery) {
                close();
                this.inDelivery = false;
                return;
            }
            if (this.closeWhenComplete) {
                R7N8DF4OVS r7n8df4ovs = this.fullStreamDecompressor;
                if (r7n8df4ovs != null) {
                    z = r7n8df4ovs.Oooo00O();
                } else if (this.unprocessed.OooO0OO() != 0) {
                    z = false;
                }
                if (z) {
                    close();
                }
            }
            this.inDelivery = false;
        }
    }

    public final void OooO0oo() {
        InputStream inputStream;
        this.statsTraceCtx.BsUTWEAMAI(this.currentMessageSeqNo, (long) this.inboundBodyWireSize);
        this.inboundBodyWireSize = 0;
        if (this.compressedFlag) {
            C7571OooOo oooOo = this.decompressor;
            if (oooOo != C7563OooOO0o.Wja3o2vx62) {
                try {
                    C9625Oooo0OO oooo0OO = this.nextFrame;
                    int i = C9693o000o0O0.HISPj7KHQ7;
                    inputStream = new o000O00O(oooOo.Wja3o2vx62(new C9691o000o00o(oooo0OO)), this.maxInboundMessageSize, this.statsTraceCtx);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else {
                throw new StatusRuntimeException(C7622o0000oO.OyIbF7L6XB.OooO0OO("Can't decode compressed gRPC message as compression not configured"));
            }
        } else {
            this.statsTraceCtx.R7N8DF4OVS((long) this.nextFrame.OooO0OO());
            C9625Oooo0OO oooo0OO2 = this.nextFrame;
            int i2 = C9693o000o0O0.HISPj7KHQ7;
            inputStream = new C9691o000o00o(oooo0OO2);
        }
        this.nextFrame.getClass();
        this.nextFrame = null;
        this.listener.HISPj7KHQ7(new o000O00(inputStream));
        this.state = MessageDeframer$State.HEADER;
        this.requiredLength = 5;
    }

    public final void OooOOO() {
        int readUnsignedByte = this.nextFrame.readUnsignedByte();
        if ((readUnsignedByte & RESERVED_MASK) == 0) {
            this.compressedFlag = (readUnsignedByte & 1) != 0;
            C9625Oooo0OO oooo0OO = this.nextFrame;
            oooo0OO.Wja3o2vx62(4);
            int readUnsignedByte2 = oooo0OO.readUnsignedByte() | (oooo0OO.readUnsignedByte() << 24) | (oooo0OO.readUnsignedByte() << 16) | (oooo0OO.readUnsignedByte() << 8);
            this.requiredLength = readUnsignedByte2;
            if (readUnsignedByte2 < 0 || readUnsignedByte2 > this.maxInboundMessageSize) {
                C7622o0000oO o0000oo = C7622o0000oO.cWbN6pumKk;
                Locale locale = Locale.US;
                int i = this.maxInboundMessageSize;
                int i2 = this.requiredLength;
                throw new StatusRuntimeException(o0000oo.OooO0OO("gRPC message exceeds maximum size " + i + ": " + i2));
            }
            int i3 = this.currentMessageSeqNo + 1;
            this.currentMessageSeqNo = i3;
            this.statsTraceCtx.DxDJysLV5r(i3);
            this.transportTracer.DxDJysLV5r();
            this.state = MessageDeframer$State.BODY;
            return;
        }
        throw new StatusRuntimeException(C7622o0000oO.OyIbF7L6XB.OooO0OO("gRPC frame header malformed: reserved bits not zero"));
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0090 A[SYNTHETIC, Splitter:B:37:0x0090] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0067 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OooOOOo() {
        /*
            r9 = this;
            r0 = 0
            oOOO0O0O.oOo0000O.Oooo0OO r1 = r9.nextFrame     // Catch:{ all -> 0x000d }
            if (r1 != 0) goto L_0x0011
            oOOO0O0O.oOo0000O.Oooo0OO r1 = new oOOO0O0O.oOo0000O.Oooo0OO     // Catch:{ all -> 0x000d }
            r1.<init>()     // Catch:{ all -> 0x000d }
            r9.nextFrame = r1     // Catch:{ all -> 0x000d }
            goto L_0x0011
        L_0x000d:
            r1 = move-exception
            r2 = r0
            goto L_0x0126
        L_0x0011:
            r1 = r0
            r2 = r1
        L_0x0013:
            int r3 = r9.requiredLength     // Catch:{ all -> 0x002c }
            oOOO0O0O.oOo0000O.Oooo0OO r4 = r9.nextFrame     // Catch:{ all -> 0x002c }
            int r4 = r4.OooO0OO()     // Catch:{ all -> 0x002c }
            int r3 = r3 - r4
            if (r3 <= 0) goto L_0x00fc
            io.grpc.internal.R7N8DF4OVS r4 = r9.fullStreamDecompressor     // Catch:{ all -> 0x002c }
            if (r4 == 0) goto L_0x00b3
            byte[] r4 = r9.inflatedBuffer     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            if (r4 == 0) goto L_0x0037
            int r5 = r9.inflatedIndex     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            int r4 = r4.length     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            if (r5 != r4) goto L_0x0043
            goto L_0x0037
        L_0x002c:
            r0 = move-exception
            r8 = r1
            r1 = r0
            r0 = r8
            goto L_0x0126
        L_0x0032:
            r0 = move-exception
            goto L_0x00a7
        L_0x0034:
            r0 = move-exception
            goto L_0x00ad
        L_0x0037:
            r4 = 2097152(0x200000, float:2.938736E-39)
            int r4 = java.lang.Math.min(r3, r4)     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            byte[] r4 = new byte[r4]     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            r9.inflatedBuffer = r4     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            r9.inflatedIndex = r0     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
        L_0x0043:
            byte[] r4 = r9.inflatedBuffer     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            int r4 = r4.length     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            int r5 = r9.inflatedIndex     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            int r4 = r4 - r5
            int r3 = java.lang.Math.min(r3, r4)     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            io.grpc.internal.R7N8DF4OVS r4 = r9.fullStreamDecompressor     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            byte[] r5 = r9.inflatedBuffer     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            int r6 = r9.inflatedIndex     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            int r3 = r4.Oooo000(r6, r3, r5)     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            io.grpc.internal.R7N8DF4OVS r4 = r9.fullStreamDecompressor     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            int r4 = r4.OooOOoo()     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            int r1 = r1 + r4
            io.grpc.internal.R7N8DF4OVS r4 = r9.fullStreamDecompressor     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            int r4 = r4.OooOo0o()     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            int r2 = r2 + r4
            if (r3 != 0) goto L_0x0090
            if (r1 <= 0) goto L_0x008f
            oOOO0O0O.oOo0000O.o000Oo0 r3 = r9.listener
            r3.Wja3o2vx62(r1)
            io.grpc.internal.MessageDeframer$State r3 = r9.state
            io.grpc.internal.MessageDeframer$State r4 = io.grpc.internal.MessageDeframer$State.BODY
            if (r3 != r4) goto L_0x008f
            io.grpc.internal.R7N8DF4OVS r3 = r9.fullStreamDecompressor
            if (r3 == 0) goto L_0x0084
            oOOO0O0O.oOo0000O.o00O0OOO r1 = r9.statsTraceCtx
            long r3 = (long) r2
            r1.cWbN6pumKk(r3)
            int r1 = r9.inboundBodyWireSize
            int r1 = r1 + r2
            r9.inboundBodyWireSize = r1
            goto L_0x008f
        L_0x0084:
            oOOO0O0O.oOo0000O.o00O0OOO r2 = r9.statsTraceCtx
            long r3 = (long) r1
            r2.cWbN6pumKk(r3)
            int r2 = r9.inboundBodyWireSize
            int r2 = r2 + r1
            r9.inboundBodyWireSize = r2
        L_0x008f:
            return r0
        L_0x0090:
            oOOO0O0O.oOo0000O.Oooo0OO r4 = r9.nextFrame     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            byte[] r5 = r9.inflatedBuffer     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            int r6 = r9.inflatedIndex     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            int r7 = oOOO0O0O.oOo0000O.C9693o000o0O0.HISPj7KHQ7     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            oOOO0O0O.oOo0000O.oooo00o r7 = new oOOO0O0O.oOo0000O.oooo00o     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            r7.<init>(r5, r6, r3)     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            r4.eyd3OXAZgV(r7)     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            int r4 = r9.inflatedIndex     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            int r4 = r4 + r3
            r9.inflatedIndex = r4     // Catch:{ IOException -> 0x0034, DataFormatException -> 0x0032 }
            goto L_0x0013
        L_0x00a7:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException     // Catch:{ all -> 0x002c }
            r3.<init>(r0)     // Catch:{ all -> 0x002c }
            throw r3     // Catch:{ all -> 0x002c }
        L_0x00ad:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException     // Catch:{ all -> 0x002c }
            r3.<init>(r0)     // Catch:{ all -> 0x002c }
            throw r3     // Catch:{ all -> 0x002c }
        L_0x00b3:
            oOOO0O0O.oOo0000O.Oooo0OO r4 = r9.unprocessed     // Catch:{ all -> 0x002c }
            int r4 = r4.OooO0OO()     // Catch:{ all -> 0x002c }
            if (r4 != 0) goto L_0x00e4
            if (r1 <= 0) goto L_0x00e3
            oOOO0O0O.oOo0000O.o000Oo0 r3 = r9.listener
            r3.Wja3o2vx62(r1)
            io.grpc.internal.MessageDeframer$State r3 = r9.state
            io.grpc.internal.MessageDeframer$State r4 = io.grpc.internal.MessageDeframer$State.BODY
            if (r3 != r4) goto L_0x00e3
            io.grpc.internal.R7N8DF4OVS r3 = r9.fullStreamDecompressor
            if (r3 == 0) goto L_0x00d8
            oOOO0O0O.oOo0000O.o00O0OOO r1 = r9.statsTraceCtx
            long r3 = (long) r2
            r1.cWbN6pumKk(r3)
            int r1 = r9.inboundBodyWireSize
            int r1 = r1 + r2
            r9.inboundBodyWireSize = r1
            goto L_0x00e3
        L_0x00d8:
            oOOO0O0O.oOo0000O.o00O0OOO r2 = r9.statsTraceCtx
            long r3 = (long) r1
            r2.cWbN6pumKk(r3)
            int r2 = r9.inboundBodyWireSize
            int r2 = r2 + r1
            r9.inboundBodyWireSize = r2
        L_0x00e3:
            return r0
        L_0x00e4:
            oOOO0O0O.oOo0000O.Oooo0OO r4 = r9.unprocessed     // Catch:{ all -> 0x002c }
            int r4 = r4.OooO0OO()     // Catch:{ all -> 0x002c }
            int r3 = java.lang.Math.min(r3, r4)     // Catch:{ all -> 0x002c }
            int r1 = r1 + r3
            oOOO0O0O.oOo0000O.Oooo0OO r4 = r9.nextFrame     // Catch:{ all -> 0x002c }
            oOOO0O0O.oOo0000O.Oooo0OO r5 = r9.unprocessed     // Catch:{ all -> 0x002c }
            oOOO0O0O.oOo0000O.o000o00O r3 = r5.OooOO0(r3)     // Catch:{ all -> 0x002c }
            r4.eyd3OXAZgV(r3)     // Catch:{ all -> 0x002c }
            goto L_0x0013
        L_0x00fc:
            if (r1 <= 0) goto L_0x0124
            oOOO0O0O.oOo0000O.o000Oo0 r0 = r9.listener
            r0.Wja3o2vx62(r1)
            io.grpc.internal.MessageDeframer$State r0 = r9.state
            io.grpc.internal.MessageDeframer$State r3 = io.grpc.internal.MessageDeframer$State.BODY
            if (r0 != r3) goto L_0x0124
            io.grpc.internal.R7N8DF4OVS r0 = r9.fullStreamDecompressor
            if (r0 == 0) goto L_0x0119
            oOOO0O0O.oOo0000O.o00O0OOO r0 = r9.statsTraceCtx
            long r3 = (long) r2
            r0.cWbN6pumKk(r3)
            int r0 = r9.inboundBodyWireSize
            int r0 = r0 + r2
            r9.inboundBodyWireSize = r0
            goto L_0x0124
        L_0x0119:
            oOOO0O0O.oOo0000O.o00O0OOO r0 = r9.statsTraceCtx
            long r2 = (long) r1
            r0.cWbN6pumKk(r2)
            int r0 = r9.inboundBodyWireSize
            int r0 = r0 + r1
            r9.inboundBodyWireSize = r0
        L_0x0124:
            r0 = 1
            return r0
        L_0x0126:
            if (r0 <= 0) goto L_0x014e
            oOOO0O0O.oOo0000O.o000Oo0 r3 = r9.listener
            r3.Wja3o2vx62(r0)
            io.grpc.internal.MessageDeframer$State r3 = r9.state
            io.grpc.internal.MessageDeframer$State r4 = io.grpc.internal.MessageDeframer$State.BODY
            if (r3 != r4) goto L_0x014e
            io.grpc.internal.R7N8DF4OVS r3 = r9.fullStreamDecompressor
            if (r3 == 0) goto L_0x0143
            oOOO0O0O.oOo0000O.o00O0OOO r0 = r9.statsTraceCtx
            long r3 = (long) r2
            r0.cWbN6pumKk(r3)
            int r0 = r9.inboundBodyWireSize
            int r0 = r0 + r2
            r9.inboundBodyWireSize = r0
            goto L_0x014e
        L_0x0143:
            oOOO0O0O.oOo0000O.o00O0OOO r2 = r9.statsTraceCtx
            long r3 = (long) r0
            r2.cWbN6pumKk(r3)
            int r2 = r9.inboundBodyWireSize
            int r2 = r2 + r0
            r9.inboundBodyWireSize = r2
        L_0x014e:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.OooO0OO.OooOOOo():boolean");
    }

    public final void OooOOoo(R7N8DF4OVS r7n8df4ovs) {
        boolean z = false;
        C5505OooOOO0.OoooOoO(this.decompressor == C7563OooOO0o.Wja3o2vx62, "per-message decompressor already set");
        if (this.fullStreamDecompressor == null) {
            z = true;
        }
        C5505OooOOO0.OoooOoO(z, "full stream decompressor already set");
        this.fullStreamDecompressor = r7n8df4ovs;
        this.unprocessed = null;
    }

    public final void OooOo0o(o000Oo0 o000oo0) {
        this.listener = o000oo0;
    }

    public final void OooOoOO() {
        this.stopDelivery = true;
    }

    public final void OyIbF7L6XB(C7571OooOo oooOo) {
        C5505OooOOO0.OoooOoO(this.fullStreamDecompressor == null, "Already set full stream decompressor");
        this.decompressor = oooOo;
    }

    public final void Wja3o2vx62(OooO oooO) {
        boolean z = true;
        try {
            if (!isClosed()) {
                if (!this.closeWhenComplete) {
                    R7N8DF4OVS r7n8df4ovs = this.fullStreamDecompressor;
                    if (r7n8df4ovs != null) {
                        r7n8df4ovs.OooOOOo(oooO);
                    } else {
                        this.unprocessed.eyd3OXAZgV(oooO);
                    }
                    try {
                        OooO0O0();
                        return;
                    } catch (Throwable th) {
                        th = th;
                        z = false;
                    }
                }
            }
            oooO.close();
        } catch (Throwable th2) {
            th = th2;
            if (z) {
                oooO.close();
            }
            throw th;
        }
    }

    public final void close() {
        if (!isClosed()) {
            C9625Oooo0OO oooo0OO = this.nextFrame;
            boolean z = false;
            boolean z2 = oooo0OO != null && oooo0OO.OooO0OO() > 0;
            try {
                R7N8DF4OVS r7n8df4ovs = this.fullStreamDecompressor;
                if (r7n8df4ovs != null) {
                    if (!z2) {
                        if (r7n8df4ovs.OooOoOO()) {
                        }
                        this.fullStreamDecompressor.close();
                        z2 = z;
                    }
                    z = true;
                    this.fullStreamDecompressor.close();
                    z2 = z;
                }
                C9625Oooo0OO oooo0OO2 = this.unprocessed;
                if (oooo0OO2 != null) {
                    oooo0OO2.close();
                }
                C9625Oooo0OO oooo0OO3 = this.nextFrame;
                if (oooo0OO3 != null) {
                    oooo0OO3.close();
                }
                this.fullStreamDecompressor = null;
                this.unprocessed = null;
                this.nextFrame = null;
                this.listener.DxDJysLV5r(z2);
            } catch (Throwable th) {
                this.fullStreamDecompressor = null;
                this.unprocessed = null;
                this.nextFrame = null;
                throw th;
            }
        }
    }

    public final void eyd3OXAZgV() {
        if (!isClosed()) {
            R7N8DF4OVS r7n8df4ovs = this.fullStreamDecompressor;
            if (r7n8df4ovs != null ? r7n8df4ovs.Oooo00O() : this.unprocessed.OooO0OO() == 0) {
                close();
            } else {
                this.closeWhenComplete = true;
            }
        }
    }

    public final boolean isClosed() {
        return this.unprocessed == null && this.fullStreamDecompressor == null;
    }

    public final void request() {
        if (!isClosed()) {
            this.pendingDeliveries += (long) 2;
            OooO0O0();
        }
    }
}
