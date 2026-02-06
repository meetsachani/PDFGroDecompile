package oOOO0O0O.oOo0000O;

import io.grpc.StatusRuntimeException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7563OooOO0o;
import oOOO0O0O.oO00ooOo.C7566OooOOOO;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooo0.C7651OooOO0o;
import oOOO0O0O.oO00ooo0.OooOOO0;
import oOOO0O0O.oO00oooo.C7661HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class o000O0O0 implements o00O0O {
    private static final byte COMPRESSED = 1;
    private static final int HEADER_LENGTH = 5;
    private static final int NO_MAX_OUTBOUND_MESSAGE_SIZE = -1;
    private static final byte UNCOMPRESSED = 0;
    private o00oOOo buffer;
    /* access modifiers changed from: private */
    public final C9723o00O0o0 bufferAllocator;
    private boolean closed;
    private C7566OooOOOO compressor = C7563OooOO0o.Wja3o2vx62;
    private int currentMessageSeqNo = -1;
    private long currentMessageWireSize;
    private final ByteBuffer headerScratch = ByteBuffer.allocate(5);
    private int maxOutboundMessageSize = -1;
    private boolean messageCompression = true;
    private int messagesBuffered;
    private final o000O0Oo outputStreamAdapter = new o000O0Oo(this);
    private final o000OO0O sink;
    private final o00O0OOO statsTraceCtx;

    public o000O0O0(o000OO0O o000oo0o, OooOOO0 oooOOO0, o00O0OOO o00o0ooo) {
        C5505OooOOO0.OoooO0O(o000oo0o, "sink");
        this.sink = o000oo0o;
        this.bufferAllocator = oooOOO0;
        this.statsTraceCtx = o00o0ooo;
    }

    public final o00O0O BsUTWEAMAI(C7566OooOOOO oooOOOO) {
        this.compressor = oooOOOO;
        return this;
    }

    /* JADX INFO: finally extract failed */
    public final int DxDJysLV5r(C7661HISPj7KHQ7 hISPj7KHQ7) {
        o000O0 o000o0 = new o000O0(this);
        OutputStream eyd3OXAZgV = this.compressor.eyd3OXAZgV(o000o0);
        try {
            int Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62(eyd3OXAZgV);
            eyd3OXAZgV.close();
            int i = this.maxOutboundMessageSize;
            if (i < 0 || Wja3o2vx62 <= i) {
                eyd3OXAZgV(o000o0, true);
                return Wja3o2vx62;
            }
            C7622o0000oO o0000oo = C7622o0000oO.cWbN6pumKk;
            Locale locale = Locale.US;
            throw new StatusRuntimeException(o0000oo.OooO0OO("message too large " + Wja3o2vx62 + " > " + i));
        } catch (Throwable th) {
            eyd3OXAZgV.close();
            throw th;
        }
    }

    public final int OyIbF7L6XB(C7661HISPj7KHQ7 hISPj7KHQ7, int i) {
        if (i != -1) {
            this.currentMessageWireSize = (long) i;
            int i2 = this.maxOutboundMessageSize;
            if (i2 < 0 || i <= i2) {
                this.headerScratch.clear();
                this.headerScratch.put((byte) 0).putInt(i);
                if (this.buffer == null) {
                    this.buffer = ((OooOOO0) this.bufferAllocator).HISPj7KHQ7(this.headerScratch.position() + i);
                }
                SJowARcXwM(0, this.headerScratch.position(), this.headerScratch.array());
                return hISPj7KHQ7.Wja3o2vx62(this.outputStreamAdapter);
            }
            C7622o0000oO o0000oo = C7622o0000oO.cWbN6pumKk;
            Locale locale = Locale.US;
            throw new StatusRuntimeException(o0000oo.OooO0OO("message too large " + i + " > " + i2));
        }
        o000O0 o000o0 = new o000O0(this);
        int Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62(o000o0);
        eyd3OXAZgV(o000o0, false);
        return Wja3o2vx62;
    }

    public final void R7N8DF4OVS(int i) {
        C5505OooOOO0.OoooOoO(this.maxOutboundMessageSize == -1, "max size already set");
        this.maxOutboundMessageSize = i;
    }

    public final void SJowARcXwM(int i, int i2, byte[] bArr) {
        while (i2 > 0) {
            o00oOOo o00oooo = this.buffer;
            if (o00oooo != null && ((C7651OooOO0o) o00oooo).eyd3OXAZgV() == 0) {
                Wja3o2vx62(false, false);
            }
            if (this.buffer == null) {
                this.buffer = ((OooOOO0) this.bufferAllocator).HISPj7KHQ7(i2);
            }
            int min = Math.min(i2, ((C7651OooOO0o) this.buffer).eyd3OXAZgV());
            ((C7651OooOO0o) this.buffer).BsUTWEAMAI(bArr, i, min);
            i += min;
            i2 -= min;
        }
    }

    public final void Wja3o2vx62(boolean z, boolean z2) {
        o00oOOo o00oooo = this.buffer;
        this.buffer = null;
        ((eyd3OXAZgV) this.sink).OooOOO0(o00oooo, z, z2, this.messagesBuffered);
        this.messagesBuffered = 0;
    }

    public final void cWbN6pumKk(C7661HISPj7KHQ7 hISPj7KHQ7) {
        if (!this.closed) {
            boolean z = true;
            this.messagesBuffered++;
            int i = this.currentMessageSeqNo + 1;
            this.currentMessageSeqNo = i;
            this.currentMessageWireSize = 0;
            this.statsTraceCtx.SJowARcXwM(i);
            if (!this.messageCompression || this.compressor == C7563OooOO0o.Wja3o2vx62) {
                z = false;
            }
            try {
                int available = hISPj7KHQ7.available();
                int OyIbF7L6XB = (available == 0 || !z) ? OyIbF7L6XB(hISPj7KHQ7, available) : DxDJysLV5r(hISPj7KHQ7);
                if (available == -1 || OyIbF7L6XB == available) {
                    long j = (long) OyIbF7L6XB;
                    this.statsTraceCtx.OooO00o(j);
                    this.statsTraceCtx.OooO0O0(this.currentMessageWireSize);
                    this.statsTraceCtx.OyIbF7L6XB(this.currentMessageSeqNo, this.currentMessageWireSize, j);
                    return;
                }
                throw new StatusRuntimeException(C7622o0000oO.OyIbF7L6XB.OooO0OO(C8900eyd3OXAZgV.eyd3OXAZgV(OyIbF7L6XB, available, "Message length inaccurate ", " != ")));
            } catch (IOException e) {
                throw new StatusRuntimeException(C7622o0000oO.OyIbF7L6XB.OooO0OO("Failed to frame message").OooO0O0(e));
            } catch (StatusRuntimeException e2) {
                throw e2;
            } catch (RuntimeException e3) {
                throw new StatusRuntimeException(C7622o0000oO.OyIbF7L6XB.OooO0OO("Failed to frame message").OooO0O0(e3));
            }
        } else {
            throw new IllegalStateException("Framer already closed");
        }
    }

    public final void close() {
        if (!this.closed) {
            this.closed = true;
            o00oOOo o00oooo = this.buffer;
            if (!(o00oooo == null || ((C7651OooOO0o) o00oooo).Wja3o2vx62() != 0 || this.buffer == null)) {
                this.buffer = null;
            }
            Wja3o2vx62(true, true);
        }
    }

    public final void eyd3OXAZgV(o000O0 o000o0, boolean z) {
        int Wja3o2vx62 = o000O0.Wja3o2vx62(o000o0);
        int i = this.maxOutboundMessageSize;
        if (i < 0 || Wja3o2vx62 <= i) {
            this.headerScratch.clear();
            this.headerScratch.put(z ? (byte) 1 : 0).putInt(Wja3o2vx62);
            C7651OooOO0o HISPj7KHQ7 = ((OooOOO0) this.bufferAllocator).HISPj7KHQ7(5);
            HISPj7KHQ7.BsUTWEAMAI(this.headerScratch.array(), 0, this.headerScratch.position());
            if (Wja3o2vx62 == 0) {
                this.buffer = HISPj7KHQ7;
                return;
            }
            ((eyd3OXAZgV) this.sink).OooOOO0(HISPj7KHQ7, false, false, this.messagesBuffered - 1);
            this.messagesBuffered = 1;
            List eyd3OXAZgV = o000o0.bufferList;
            for (int i2 = 0; i2 < eyd3OXAZgV.size() - 1; i2++) {
                ((eyd3OXAZgV) this.sink).OooOOO0((o00oOOo) eyd3OXAZgV.get(i2), false, false, 0);
            }
            this.buffer = (o00oOOo) C3038OoooO.OooO00o(1, eyd3OXAZgV);
            this.currentMessageWireSize = (long) Wja3o2vx62;
            return;
        }
        C7622o0000oO o0000oo = C7622o0000oO.cWbN6pumKk;
        Locale locale = Locale.US;
        throw new StatusRuntimeException(o0000oo.OooO0OO("message too large " + Wja3o2vx62 + " > " + i));
    }

    public final void flush() {
        o00oOOo o00oooo = this.buffer;
        if (o00oooo != null && ((C7651OooOO0o) o00oooo).Wja3o2vx62() > 0) {
            Wja3o2vx62(false, true);
        }
    }

    public final boolean isClosed() {
        return this.closed;
    }
}
