package oOOO0O0O.o0ooO00o;

/* renamed from: oOOO0O0O.o0ooO00o.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C6684cWbN6pumKk implements C6675OooO0Oo {
    private C6681R7N8DF4OVS currentSourceEntry;
    private final long size;
    private final C6681R7N8DF4OVS[] sources;

    public C6684cWbN6pumKk(C6675OooO0Oo[] oooO0OoArr) {
        this.sources = new C6681R7N8DF4OVS[oooO0OoArr.length];
        long j = 0;
        for (int i = 0; i < oooO0OoArr.length; i++) {
            this.sources[i] = new C6681R7N8DF4OVS(oooO0OoArr[i], j);
            j += oooO0OoArr[i].length();
        }
        this.size = j;
        C6681R7N8DF4OVS r7n8df4ovs = this.sources[oooO0OoArr.length - 1];
        this.currentSourceEntry = r7n8df4ovs;
        ((C6680OyIbF7L6XB) r7n8df4ovs.HISPj7KHQ7).eyd3OXAZgV();
    }

    public abstract void BsUTWEAMAI(C6675OooO0Oo oooO0Oo);

    public abstract int DxDJysLV5r(long j);

    public final int HISPj7KHQ7(long j, byte[] bArr, int i, int i2) {
        C6681R7N8DF4OVS eyd3OXAZgV = eyd3OXAZgV(j);
        if (eyd3OXAZgV == null) {
            return -1;
        }
        int i3 = i2;
        long j2 = j - eyd3OXAZgV.Wja3o2vx62;
        while (i3 > 0 && eyd3OXAZgV != null && j2 <= eyd3OXAZgV.HISPj7KHQ7.length()) {
            int HISPj7KHQ7 = eyd3OXAZgV.HISPj7KHQ7.HISPj7KHQ7(j2, bArr, i, i3);
            if (HISPj7KHQ7 == -1) {
                break;
            }
            i += HISPj7KHQ7;
            j += (long) HISPj7KHQ7;
            i3 -= HISPj7KHQ7;
            eyd3OXAZgV = eyd3OXAZgV(j);
            j2 = 0;
        }
        if (i3 == i2) {
            return -1;
        }
        return i2 - i3;
    }

    public final int Wja3o2vx62(long j) {
        C6681R7N8DF4OVS eyd3OXAZgV = eyd3OXAZgV(j);
        if (eyd3OXAZgV == null) {
            return -1;
        }
        return eyd3OXAZgV.HISPj7KHQ7.Wja3o2vx62(j - eyd3OXAZgV.Wja3o2vx62);
    }

    public void close() {
        for (C6681R7N8DF4OVS r7n8df4ovs : this.sources) {
            r7n8df4ovs.HISPj7KHQ7.close();
        }
    }

    public final C6681R7N8DF4OVS eyd3OXAZgV(long j) {
        if (j >= this.size) {
            return null;
        }
        C6681R7N8DF4OVS r7n8df4ovs = this.currentSourceEntry;
        if (j >= r7n8df4ovs.Wja3o2vx62 && j <= r7n8df4ovs.eyd3OXAZgV) {
            return r7n8df4ovs;
        }
        BsUTWEAMAI(r7n8df4ovs.HISPj7KHQ7);
        int DxDJysLV5r = DxDJysLV5r(j);
        while (true) {
            C6681R7N8DF4OVS[] r7n8df4ovsArr = this.sources;
            if (DxDJysLV5r >= r7n8df4ovsArr.length) {
                return null;
            }
            C6681R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovsArr[DxDJysLV5r];
            if (j < r7n8df4ovs2.Wja3o2vx62 || j > r7n8df4ovs2.eyd3OXAZgV) {
                DxDJysLV5r++;
            } else {
                this.currentSourceEntry = r7n8df4ovs2;
                ((C6680OyIbF7L6XB) r7n8df4ovs2.HISPj7KHQ7).eyd3OXAZgV();
                return this.currentSourceEntry;
            }
        }
    }

    public final long length() {
        return this.size;
    }
}
