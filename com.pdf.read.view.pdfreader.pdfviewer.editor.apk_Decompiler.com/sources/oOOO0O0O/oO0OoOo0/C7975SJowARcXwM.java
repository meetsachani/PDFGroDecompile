package oOOO0O0O.oO0OoOo0;

import java.io.OutputStream;

/* renamed from: oOOO0O0O.oO0OoOo0.SJowARcXwM  reason: case insensitive filesystem */
public final class C7975SJowARcXwM {

    /* renamed from: b  reason: collision with root package name */
    private int f6919b;
    private int c;
    private final int[] salt = new int[256];

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(byte[] r7) {
        /*
            r6 = this;
            r0 = 0
            r6.f6919b = r0
            r6.c = r0
            int r1 = r7.length
            r2 = 1
            if (r1 < r2) goto L_0x003a
            int r1 = r7.length
            r2 = 32
            if (r1 > r2) goto L_0x003a
            r1 = r0
        L_0x000f:
            int[] r2 = r6.salt
            int r3 = r2.length
            if (r1 >= r3) goto L_0x0019
            r2[r1] = r1
            int r1 = r1 + 1
            goto L_0x000f
        L_0x0019:
            r1 = r0
            r2 = r1
        L_0x001b:
            int[] r3 = r6.salt
            int r4 = r3.length
            if (r0 >= r4) goto L_0x0039
            byte r4 = r7[r1]
            if (r4 >= 0) goto L_0x0026
            int r4 = r4 + 256
        L_0x0026:
            r5 = r3[r0]
            int r4 = r4 + r5
            int r4 = r4 + r2
            int r2 = r4 % 256
            r4 = r3[r2]
            r3[r0] = r4
            r3[r2] = r5
            int r1 = r1 + 1
            int r3 = r7.length
            int r1 = r1 % r3
            int r0 = r0 + 1
            goto L_0x001b
        L_0x0039:
            return
        L_0x003a:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "number of bytes must be between 1 and 32"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0OoOo0.C7975SJowARcXwM.HISPj7KHQ7(byte[]):void");
    }

    public final void Wja3o2vx62(byte b2, OutputStream outputStream) {
        int i = (this.f6919b + 1) % 256;
        this.f6919b = i;
        int[] iArr = this.salt;
        int i2 = iArr[i];
        int i3 = (this.c + i2) % 256;
        this.c = i3;
        iArr[i] = iArr[i3];
        iArr[i3] = i2;
        outputStream.write(b2 ^ ((byte) iArr[(iArr[i] + i2) % 256]));
    }
}
