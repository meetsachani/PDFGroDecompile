package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oooOO.C8772OooO0Oo;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

public final class MessageDeflater implements Closeable {
    @NotNull
    private final C8803OyIbF7L6XB deflatedBytes;
    @NotNull
    private final Deflater deflater;
    @NotNull
    private final C8772OooO0Oo deflaterSink;
    private final boolean noContextTakeover;

    /* JADX WARNING: type inference failed for: r4v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object, oOOO0O0O.oO0oooOO.OooOooO] */
    public MessageDeflater(boolean z) {
        this.noContextTakeover = z;
        ? obj = new Object();
        this.deflatedBytes = obj;
        Deflater deflater2 = new Deflater(-1, true);
        this.deflater = deflater2;
        this.deflaterSink = new C8772OooO0Oo(SJowARcXwM.OooO0OO(obj), deflater2);
    }

    private final boolean endsWith(C8803OyIbF7L6XB oyIbF7L6XB, ByteString byteString) {
        return oyIbF7L6XB.OooOoo0(oyIbF7L6XB.o000oOoO() - ((long) byteString.size()), byteString);
    }

    public void close() throws IOException {
        this.deflaterSink.close();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0051, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0052, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0055, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void deflate(@org.jetbrains.annotations.NotNull oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB r5) throws java.io.IOException {
        /*
            r4 = this;
            java.lang.String r0 = "buffer"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r0 = r4.deflatedBytes
            long r0 = r0.o000oOoO()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x0066
            boolean r0 = r4.noContextTakeover
            if (r0 == 0) goto L_0x001a
            java.util.zip.Deflater r0 = r4.deflater
            r0.reset()
        L_0x001a:
            oOOO0O0O.oO0oooOO.OooO0Oo r0 = r4.deflaterSink
            long r1 = r5.o000oOoO()
            r0.write(r5, r1)
            oOOO0O0O.oO0oooOO.OooO0Oo r0 = r4.deflaterSink
            r0.flush()
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r0 = r4.deflatedBytes
            okio.ByteString r1 = okhttp3.internal.ws.MessageDeflaterKt.EMPTY_DEFLATE_BLOCK
            boolean r0 = r4.endsWith(r0, r1)
            if (r0 == 0) goto L_0x0056
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r0 = r4.deflatedBytes
            long r0 = r0.o000oOoO()
            r2 = 4
            long r2 = (long) r2
            long r0 = r0 - r2
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r2 = r4.deflatedBytes
            oOOO0O0O.oO0oooOO.SJowARcXwM r3 = oOOO0O0O.oO0oooOO.C8806Wja3o2vx62.DxDJysLV5r()
            oOOO0O0O.oO0oooOO.SJowARcXwM r2 = r2.OooOOoo(r3)
            r2.Wja3o2vx62(r0)     // Catch:{ all -> 0x004f }
            r0 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r0)
            goto L_0x005c
        L_0x004f:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x0051 }
        L_0x0051:
            r0 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r5)
            throw r0
        L_0x0056:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r0 = r4.deflatedBytes
            r1 = 0
            r0.o00000o0(r1)
        L_0x005c:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r0 = r4.deflatedBytes
            long r1 = r0.o000oOoO()
            r5.write(r0, r1)
            return
        L_0x0066:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Failed requirement."
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.ws.MessageDeflater.deflate(oOOO0O0O.oO0oooOO.OyIbF7L6XB):void");
    }
}
