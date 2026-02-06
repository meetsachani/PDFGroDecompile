package oOOO0O0O.o0OO0o0O;

/* renamed from: oOOO0O0O.o0OO0o0O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3986HISPj7KHQ7 {
    public final C3984BsUTWEAMAI DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final long eyd3OXAZgV;

    public C3986HISPj7KHQ7(int i, int i2, long j, C3984BsUTWEAMAI bsUTWEAMAI) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = j;
        this.DxDJysLV5r = bsUTWEAMAI;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0006, code lost:
        r7 = (oOOO0O0O.o0OO0o0O.C3986HISPj7KHQ7) r7;
        r0 = r7.HISPj7KHQ7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof oOOO0O0O.o0OO0o0O.C3986HISPj7KHQ7
            r1 = 0
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            oOOO0O0O.o0OO0o0O.HISPj7KHQ7 r7 = (oOOO0O0O.o0OO0o0O.C3986HISPj7KHQ7) r7
            int r0 = r7.HISPj7KHQ7
            int r2 = r6.HISPj7KHQ7
            if (r2 != r0) goto L_0x0027
            int r0 = r6.Wja3o2vx62
            int r2 = r7.Wja3o2vx62
            if (r0 != r2) goto L_0x0027
            long r2 = r6.eyd3OXAZgV
            long r4 = r7.eyd3OXAZgV
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x0027
            oOOO0O0O.o0OO0o0O.BsUTWEAMAI r0 = r6.DxDJysLV5r
            oOOO0O0O.o0OO0o0O.BsUTWEAMAI r7 = r7.DxDJysLV5r
            boolean r7 = r0.equals(r7)
            if (r7 == 0) goto L_0x0027
            r1 = 1
        L_0x0027:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0o0O.C3986HISPj7KHQ7.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i;
        int i2 = 2;
        int i3 = this.HISPj7KHQ7;
        if (i3 == 1) {
            i = 1;
        } else if (i3 == 2) {
            i = 2;
        } else {
            throw null;
        }
        int i4 = (i + 2969) * 2969;
        int i5 = this.Wja3o2vx62;
        if (i5 == 1) {
            i2 = 1;
        } else if (i5 != 2) {
            i2 = 3;
            if (i5 != 3) {
                throw null;
            }
        }
        return this.DxDJysLV5r.hashCode() + ((((i2 + i4) * 2969) + ((int) this.eyd3OXAZgV)) * 2969);
    }
}
