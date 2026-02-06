package oOOO0O0O.o0ooO0OO;

import java.io.OutputStream;
import oOOO0O0O.o0oo0ooo.C6636DxDJysLV5r;

public final class o0000Ooo implements Comparable {
    private final int generation;
    private final long offset;
    private final int refnum;
    private final int type = 1;

    public o0000Ooo(int i, long j, int i2) {
        this.offset = j;
        this.refnum = i;
        this.generation = i2;
    }

    public final int HISPj7KHQ7() {
        return this.refnum;
    }

    public final void Wja3o2vx62(int i, C6756R7N8DF4OVS r7n8df4ovs) {
        r7n8df4ovs.OooO0oo((byte) ((byte) this.type));
        while (true) {
            i--;
            if (i >= 0) {
                r7n8df4ovs.OooO0oo((byte) ((byte) ((int) ((this.offset >>> (i * 8)) & 255))));
            } else {
                r7n8df4ovs.OooO0oo((byte) ((byte) ((this.generation >>> 8) & 255)));
                r7n8df4ovs.OooO0oo((byte) ((byte) (this.generation & 255)));
                return;
            }
        }
    }

    public final int compareTo(Object obj) {
        int i = this.refnum;
        int i2 = ((o0000Ooo) obj).refnum;
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof o0000Ooo) && this.refnum == ((o0000Ooo) obj).refnum;
    }

    public final void eyd3OXAZgV(OutputStream outputStream) {
        StringBuffer stringBuffer = new StringBuffer("0000000000");
        stringBuffer.append(this.offset);
        stringBuffer.delete(0, stringBuffer.length() - 10);
        StringBuffer stringBuffer2 = new StringBuffer("00000");
        stringBuffer2.append(this.generation);
        stringBuffer2.delete(0, stringBuffer2.length() - 5);
        stringBuffer.append(' ');
        stringBuffer.append(stringBuffer2);
        stringBuffer.append(this.generation == 65535 ? " f \n" : " n \n");
        outputStream.write(C6636DxDJysLV5r.R7N8DF4OVS(stringBuffer.toString()));
    }

    public final int hashCode() {
        return this.refnum;
    }

    public o0000Ooo(int i, long j) {
        this.offset = j;
        this.refnum = i;
        this.generation = 0;
    }

    public o0000Ooo(int i, long j, int i2, int i3) {
        this.offset = j;
        this.refnum = i;
        this.generation = i2;
    }
}
