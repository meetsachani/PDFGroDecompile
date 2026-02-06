package oOOO0O0O.oOo00oo0;

import java.io.IOException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8779OooOO0o;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.Oooo000;

/* renamed from: oOOO0O0O.oOo00oo0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C9907BsUTWEAMAI extends C8779OooOO0o {
    private long bytesReceived;
    private final long size;
    private final boolean truncate;

    public C9907BsUTWEAMAI(Oooo000 oooo000, long j, boolean z) {
        super(oooo000);
        this.size = j;
        this.truncate = z;
    }

    /* JADX WARNING: type inference failed for: r0v7, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public final long read(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
        long j2 = this.bytesReceived;
        long j3 = this.size;
        if (j2 > j3) {
            j = 0;
        } else if (this.truncate) {
            long j4 = j3 - j2;
            if (j4 == 0) {
                return -1;
            }
            j = Math.min(j, j4);
        }
        long read = super.read(oyIbF7L6XB, j);
        int i = (read > -1 ? 1 : (read == -1 ? 0 : -1));
        if (i != 0) {
            this.bytesReceived += read;
        }
        long j5 = this.bytesReceived;
        long j6 = this.size;
        if ((j5 >= j6 || i != 0) && j5 <= j6) {
            return read;
        }
        if (read > 0 && j5 > j6) {
            long o000oOoO = oyIbF7L6XB.o000oOoO() - (this.bytesReceived - this.size);
            ? obj = new Object();
            obj.Ooooo0o(oyIbF7L6XB);
            oyIbF7L6XB.write(obj, o000oOoO);
            obj.Wja3o2vx62();
        }
        throw new IOException("expected " + this.size + " bytes but got " + this.bytesReceived);
    }
}
