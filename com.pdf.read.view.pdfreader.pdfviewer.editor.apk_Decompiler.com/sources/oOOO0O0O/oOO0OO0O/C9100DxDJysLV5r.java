package oOOO0O0O.oOO0oO0O;

/* renamed from: oOOO0O0O.oOO0oO0O.DxDJysLV5r  reason: case insensitive filesystem */
public final class C9100DxDJysLV5r extends OyIbF7L6XB {
    private final int l;
    private final OooO0OO lmsPublicKey;

    public C9100DxDJysLV5r(int i, OooO0OO oooO0OO) {
        super(false);
        this.l = i;
        this.lmsPublicKey = oooO0OO;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x003b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.oOO0oO0O.C9100DxDJysLV5r HISPj7KHQ7(java.lang.Object r3) {
        /*
            boolean r0 = r3 instanceof oOOO0O0O.oOO0oO0O.C9100DxDJysLV5r
            if (r0 == 0) goto L_0x0007
            oOOO0O0O.oOO0oO0O.DxDJysLV5r r3 = (oOOO0O0O.oOO0oO0O.C9100DxDJysLV5r) r3
            return r3
        L_0x0007:
            boolean r0 = r3 instanceof java.io.DataInputStream
            if (r0 == 0) goto L_0x001c
            r0 = r3
            java.io.DataInputStream r0 = (java.io.DataInputStream) r0
            int r0 = r0.readInt()
            oOOO0O0O.oOO0oO0O.OooO0OO r3 = oOOO0O0O.oOO0oO0O.OooO0OO.HISPj7KHQ7(r3)
            oOOO0O0O.oOO0oO0O.DxDJysLV5r r1 = new oOOO0O0O.oOO0oO0O.DxDJysLV5r
            r1.<init>(r0, r3)
            return r1
        L_0x001c:
            boolean r0 = r3 instanceof byte[]
            if (r0 == 0) goto L_0x003f
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ all -> 0x0038 }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x0038 }
            byte[] r3 = (byte[]) r3     // Catch:{ all -> 0x0038 }
            r2.<init>(r3)     // Catch:{ all -> 0x0038 }
            r1.<init>(r2)     // Catch:{ all -> 0x0038 }
            oOOO0O0O.oOO0oO0O.DxDJysLV5r r3 = HISPj7KHQ7(r1)     // Catch:{ all -> 0x0035 }
            r1.close()
            return r3
        L_0x0035:
            r3 = move-exception
            r0 = r1
            goto L_0x0039
        L_0x0038:
            r3 = move-exception
        L_0x0039:
            if (r0 == 0) goto L_0x003e
            r0.close()
        L_0x003e:
            throw r3
        L_0x003f:
            boolean r0 = r3 instanceof java.io.InputStream
            if (r0 == 0) goto L_0x004e
            java.io.InputStream r3 = (java.io.InputStream) r3
            byte[] r3 = oOOO0O0O.oOOO0.C9185HISPj7KHQ7.HISPj7KHQ7(r3)
            oOOO0O0O.oOO0oO0O.DxDJysLV5r r3 = HISPj7KHQ7(r3)
            return r3
        L_0x004e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "cannot parse "
            java.lang.String r3 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0O0(r3, r1)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0oO0O.C9100DxDJysLV5r.HISPj7KHQ7(java.lang.Object):oOOO0O0O.oOO0oO0O.DxDJysLV5r");
    }

    public final int Wja3o2vx62() {
        return this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9100DxDJysLV5r.class != obj.getClass()) {
            return false;
        }
        C9100DxDJysLV5r dxDJysLV5r = (C9100DxDJysLV5r) obj;
        if (this.l != dxDJysLV5r.l) {
            return false;
        }
        return this.lmsPublicKey.equals(dxDJysLV5r.lmsPublicKey);
    }

    public final OooO0OO eyd3OXAZgV() {
        return this.lmsPublicKey;
    }

    public final byte[] getEncoded() {
        C9101HISPj7KHQ7 hISPj7KHQ7 = new C9101HISPj7KHQ7();
        hISPj7KHQ7.SJowARcXwM(this.l);
        hISPj7KHQ7.DxDJysLV5r(this.lmsPublicKey.Wja3o2vx62());
        return hISPj7KHQ7.Wja3o2vx62();
    }

    public final int hashCode() {
        return this.lmsPublicKey.hashCode() + (this.l * 31);
    }
}
