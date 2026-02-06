package io.grpc.okhttp;

import io.grpc.okhttp.internal.framed.ErrorCode;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooo0.C7644DxDJysLV5r;
import oOOO0O0O.oO00ooo0.C7658Wja3o2vx62;
import oOOO0O0O.oO00ooo0.OooO0o;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oOo000oo.C9747HISPj7KHQ7;
import oOOO0O0O.oOo000oo.C9748OooO0Oo;
import okio.ByteString;

public final class HISPj7KHQ7 implements C9747HISPj7KHQ7 {
    private static final Logger log = Logger.getLogger(OooO0o.class.getName());
    private final BsUTWEAMAI frameLogger = new BsUTWEAMAI(Level.FINE);
    private final C9747HISPj7KHQ7 frameWriter;
    private final C7644DxDJysLV5r transportExceptionHandler;

    public HISPj7KHQ7(C7644DxDJysLV5r dxDJysLV5r, C7658Wja3o2vx62 wja3o2vx62) {
        C5505OooOOO0.OoooO0O(dxDJysLV5r, "transportExceptionHandler");
        this.transportExceptionHandler = dxDJysLV5r;
        this.frameWriter = wja3o2vx62;
    }

    public final void OooOOOO(C9748OooO0Oo oooO0Oo) {
        this.frameLogger.OooO00o(OkHttpFrameLogger$Direction.OUTBOUND);
        try {
            this.frameWriter.OooOOOO(oooO0Oo);
        } catch (IOException e) {
            ((OooO0o) this.transportExceptionHandler).Oooo(e);
        }
    }

    public final void OooOoo(int i, List list, boolean z) {
        try {
            this.frameWriter.OooOoo(i, list, z);
        } catch (IOException e) {
            ((OooO0o) this.transportExceptionHandler).Oooo(e);
        }
    }

    public final void Oooo0oo(C9748OooO0Oo oooO0Oo) {
        this.frameLogger.OyIbF7L6XB(OkHttpFrameLogger$Direction.OUTBOUND, oooO0Oo);
        try {
            this.frameWriter.Oooo0oo(oooO0Oo);
        } catch (IOException e) {
            ((OooO0o) this.transportExceptionHandler).Oooo(e);
        }
    }

    public final void Ooooooo(ErrorCode errorCode, byte[] bArr) {
        this.frameLogger.eyd3OXAZgV(OkHttpFrameLogger$Direction.OUTBOUND, 0, errorCode, ByteString.of(bArr));
        try {
            this.frameWriter.Ooooooo(errorCode, bArr);
            this.frameWriter.flush();
        } catch (IOException e) {
            ((OooO0o) this.transportExceptionHandler).Oooo(e);
        }
    }

    public final void close() {
        try {
            this.frameWriter.close();
        } catch (IOException e) {
            log.log(e.getClass().equals(IOException.class) ? Level.FINE : Level.INFO, "Failed closing connection", e);
        }
    }

    public final void connectionPreface() {
        try {
            this.frameWriter.connectionPreface();
        } catch (IOException e) {
            ((OooO0o) this.transportExceptionHandler).Oooo(e);
        }
    }

    public final void data(boolean z, int i, C8803OyIbF7L6XB oyIbF7L6XB, int i2) {
        BsUTWEAMAI bsUTWEAMAI = this.frameLogger;
        OkHttpFrameLogger$Direction okHttpFrameLogger$Direction = OkHttpFrameLogger$Direction.OUTBOUND;
        oyIbF7L6XB.getClass();
        bsUTWEAMAI.Wja3o2vx62(okHttpFrameLogger$Direction, i, oyIbF7L6XB, i2, z);
        try {
            this.frameWriter.data(z, i, oyIbF7L6XB, i2);
        } catch (IOException e) {
            ((OooO0o) this.transportExceptionHandler).Oooo(e);
        }
    }

    public final void flush() {
        try {
            this.frameWriter.flush();
        } catch (IOException e) {
            ((OooO0o) this.transportExceptionHandler).Oooo(e);
        }
    }

    public final int maxDataLength() {
        return this.frameWriter.maxDataLength();
    }

    public final void o0000oo(int i, ErrorCode errorCode) {
        this.frameLogger.SJowARcXwM(OkHttpFrameLogger$Direction.OUTBOUND, i, errorCode);
        try {
            this.frameWriter.o0000oo(i, errorCode);
        } catch (IOException e) {
            ((OooO0o) this.transportExceptionHandler).Oooo(e);
        }
    }

    public final void ping(boolean z, int i, int i2) {
        if (z) {
            this.frameLogger.R7N8DF4OVS(OkHttpFrameLogger$Direction.OUTBOUND, (4294967295L & ((long) i2)) | (((long) i) << 32));
        } else {
            this.frameLogger.BsUTWEAMAI(OkHttpFrameLogger$Direction.OUTBOUND, (4294967295L & ((long) i2)) | (((long) i) << 32));
        }
        try {
            this.frameWriter.ping(z, i, i2);
        } catch (IOException e) {
            ((OooO0o) this.transportExceptionHandler).Oooo(e);
        }
    }

    public final void windowUpdate(int i, long j) {
        this.frameLogger.OooO0O0(OkHttpFrameLogger$Direction.OUTBOUND, i, j);
        try {
            this.frameWriter.windowUpdate(i, j);
        } catch (IOException e) {
            ((OooO0o) this.transportExceptionHandler).Oooo(e);
        }
    }
}
