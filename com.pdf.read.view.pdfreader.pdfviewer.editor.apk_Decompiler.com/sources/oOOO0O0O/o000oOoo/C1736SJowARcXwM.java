package oOOO0O0O.o000oOoo;

import java.lang.ref.SoftReference;

/* renamed from: oOOO0O0O.o000oOoo.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C1736SJowARcXwM {
    private static final ThreadLocal<SoftReference<byte[]>> BUFFER = new ThreadLocal<>();
    private static final float BUFFER_REALLOCATION_THRESHOLD = 0.5f;
    private static final long CHANNEL_FIELD_OFFSET;
    private static final Class<?> FILE_OUTPUT_STREAM_CLASS;
    private static final int MAX_CACHED_BUFFER_SIZE = 16384;
    private static final int MIN_CACHED_BUFFER_SIZE = 1024;

    static {
        Class<?> cls;
        long j;
        try {
            cls = Class.forName("java.io.FileOutputStream");
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        FILE_OUTPUT_STREAM_CLASS = cls;
        if (cls != null) {
            try {
                if (C1745o00oO0O.OooOO0o()) {
                    j = C1745o00oO0O.OooOOO(cls.getDeclaredField("channel"));
                    CHANNEL_FIELD_OFFSET = j;
                }
            } catch (Throwable unused2) {
            }
        }
        j = -1;
        CHANNEL_FIELD_OFFSET = j;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: byte[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void HISPj7KHQ7(java.nio.ByteBuffer r7, java.io.OutputStream r8) {
        /*
            int r0 = r7.position()
            boolean r1 = r7.hasArray()     // Catch:{ all -> 0x0020 }
            if (r1 == 0) goto L_0x0023
            byte[] r1 = r7.array()     // Catch:{ all -> 0x0020 }
            int r2 = r7.arrayOffset()     // Catch:{ all -> 0x0020 }
            int r3 = r7.position()     // Catch:{ all -> 0x0020 }
            int r2 = r2 + r3
            int r3 = r7.remaining()     // Catch:{ all -> 0x0020 }
            r8.write(r1, r2, r3)     // Catch:{ all -> 0x0020 }
            goto L_0x0091
        L_0x0020:
            r8 = move-exception
            goto L_0x0095
        L_0x0023:
            long r1 = CHANNEL_FIELD_OFFSET     // Catch:{ all -> 0x0020 }
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r4 = 0
            if (r3 < 0) goto L_0x0042
            java.lang.Class<?> r3 = FILE_OUTPUT_STREAM_CLASS     // Catch:{ all -> 0x0020 }
            boolean r3 = r3.isInstance(r8)     // Catch:{ all -> 0x0020 }
            if (r3 == 0) goto L_0x0042
            java.lang.Object r1 = oOOO0O0O.o000oOoo.C1745o00oO0O.OooOO0(r8, r1)     // Catch:{ ClassCastException -> 0x003b }
            java.nio.channels.WritableByteChannel r1 = (java.nio.channels.WritableByteChannel) r1     // Catch:{ ClassCastException -> 0x003b }
            goto L_0x003c
        L_0x003b:
            r1 = r4
        L_0x003c:
            if (r1 == 0) goto L_0x0042
            r1.write(r7)     // Catch:{ all -> 0x0020 }
            goto L_0x0091
        L_0x0042:
            int r1 = r7.remaining()     // Catch:{ all -> 0x0020 }
            r2 = 1024(0x400, float:1.435E-42)
            int r1 = java.lang.Math.max(r1, r2)     // Catch:{ all -> 0x0020 }
            java.lang.ThreadLocal<java.lang.ref.SoftReference<byte[]>> r2 = BUFFER     // Catch:{ all -> 0x0020 }
            java.lang.Object r3 = r2.get()     // Catch:{ all -> 0x0020 }
            java.lang.ref.SoftReference r3 = (java.lang.ref.SoftReference) r3     // Catch:{ all -> 0x0020 }
            if (r3 != 0) goto L_0x0057
            goto L_0x005e
        L_0x0057:
            java.lang.Object r3 = r3.get()     // Catch:{ all -> 0x0020 }
            r4 = r3
            byte[] r4 = (byte[]) r4     // Catch:{ all -> 0x0020 }
        L_0x005e:
            if (r4 == 0) goto L_0x006c
            int r3 = r4.length     // Catch:{ all -> 0x0020 }
            if (r3 >= r1) goto L_0x007a
            float r3 = (float) r3     // Catch:{ all -> 0x0020 }
            float r5 = (float) r1     // Catch:{ all -> 0x0020 }
            r6 = 1056964608(0x3f000000, float:0.5)
            float r5 = r5 * r6
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L_0x007a
        L_0x006c:
            byte[] r4 = new byte[r1]     // Catch:{ all -> 0x0020 }
            r3 = 16384(0x4000, float:2.2959E-41)
            if (r1 > r3) goto L_0x007a
            java.lang.ref.SoftReference r1 = new java.lang.ref.SoftReference     // Catch:{ all -> 0x0020 }
            r1.<init>(r4)     // Catch:{ all -> 0x0020 }
            r2.set(r1)     // Catch:{ all -> 0x0020 }
        L_0x007a:
            boolean r1 = r7.hasRemaining()     // Catch:{ all -> 0x0020 }
            if (r1 == 0) goto L_0x0091
            int r1 = r7.remaining()     // Catch:{ all -> 0x0020 }
            int r2 = r4.length     // Catch:{ all -> 0x0020 }
            int r1 = java.lang.Math.min(r1, r2)     // Catch:{ all -> 0x0020 }
            r2 = 0
            r7.get(r4, r2, r1)     // Catch:{ all -> 0x0020 }
            r8.write(r4, r2, r1)     // Catch:{ all -> 0x0020 }
            goto L_0x007a
        L_0x0091:
            r7.position(r0)
            return
        L_0x0095:
            r7.position(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000oOoo.C1736SJowARcXwM.HISPj7KHQ7(java.nio.ByteBuffer, java.io.OutputStream):void");
    }
}
