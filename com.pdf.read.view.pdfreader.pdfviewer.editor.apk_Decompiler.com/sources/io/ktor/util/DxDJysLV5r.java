package io.ktor.util;

import java.nio.ByteBuffer;
import java.util.zip.CRC32;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public abstract class DxDJysLV5r {
    @NotNull
    private static final byte[] GZIP_HEADER_PADDING = new byte[7];

    public static final void BsUTWEAMAI(CRC32 crc32, ByteBuffer byteBuffer) {
        C8255OooO0o0.OooOOO0(crc32, "<this>");
        C8255OooO0o0.OooOOO0(byteBuffer, "buffer");
        if (byteBuffer.hasArray()) {
            crc32.update(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
            return;
        }
        throw new IllegalArgumentException("buffer need to be array-backed".toString());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: java.util.zip.Deflater} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object DxDJysLV5r(oOOO0O0O.oO0O0oo0.cWbN6pumKk r7, java.util.zip.CRC32 r8, java.util.zip.Deflater r9, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r10) {
        /*
            boolean r0 = r10 instanceof io.ktor.util.DeflaterKt$putGzipTrailer$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            io.ktor.util.DeflaterKt$putGzipTrailer$1 r0 = (io.ktor.util.DeflaterKt$putGzipTrailer$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.util.DeflaterKt$putGzipTrailer$1 r0 = new io.ktor.util.DeflaterKt$putGzipTrailer$1
            r0.<init>(r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 == r4) goto L_0x0032
            if (r2 != r3) goto L_0x002a
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x006e
        L_0x002a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0032:
            java.lang.Object r7 = r0.L$1
            r9 = r7
            java.util.zip.Deflater r9 = (java.util.zip.Deflater) r9
            java.lang.Object r7 = r0.L$0
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r7 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x0058
        L_0x003f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            long r5 = r8.getValue()
            int r8 = (int) r5
            int r8 = java.lang.Integer.reverseBytes(r8)
            r0.L$0 = r7
            r0.L$1 = r9
            r0.label = r4
            java.lang.Object r8 = r7.OooO0Oo(r8, r0)
            if (r8 != r1) goto L_0x0058
            return r1
        L_0x0058:
            int r8 = r9.getTotalIn()
            int r8 = java.lang.Integer.reverseBytes(r8)
            r9 = 0
            r0.L$0 = r9
            r0.L$1 = r9
            r0.label = r3
            java.lang.Object r7 = r7.OooO0Oo(r8, r0)
            if (r7 != r1) goto L_0x006e
            return r1
        L_0x006e:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.DxDJysLV5r.DxDJysLV5r(oOOO0O0O.oO0O0oo0.cWbN6pumKk, java.util.zip.CRC32, java.util.zip.Deflater, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v29, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v30, resolved type: java.util.zip.Deflater} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v30, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v13, resolved type: oOOO0O0O.oO0OO00.BsUTWEAMAI} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0155 A[Catch:{ all -> 0x01f3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0194 A[Catch:{ all -> 0x01d4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01f5 A[SYNTHETIC, Splitter:B:80:0x01f5] */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01fb A[Catch:{ all -> 0x01f3 }] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0225 A[SYNTHETIC, Splitter:B:87:0x0225] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x024d A[SYNTHETIC, Splitter:B:93:0x024d] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(oOOO0O0O.oO0O0oo0.R7N8DF4OVS r19, oOOO0O0O.oO0O0oo0.cWbN6pumKk r20, boolean r21, oOOO0O0O.oO0OO00.BsUTWEAMAI r22, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r23) {
        /*
            r0 = r20
            r1 = r21
            r2 = r23
            boolean r3 = r2 instanceof io.ktor.util.DeflaterKt$deflateTo$1
            if (r3 == 0) goto L_0x0019
            r3 = r2
            io.ktor.util.DeflaterKt$deflateTo$1 r3 = (io.ktor.util.DeflaterKt$deflateTo$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001e
        L_0x0019:
            io.ktor.util.DeflaterKt$deflateTo$1 r3 = new io.ktor.util.DeflaterKt$deflateTo$1
            r3.<init>(r2)
        L_0x001e:
            java.lang.Object r2 = r3.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 5
            r7 = 4
            r8 = 3
            r9 = 2
            r10 = 0
            r11 = 1
            if (r5 == 0) goto L_0x0103
            if (r5 == r11) goto L_0x00dd
            if (r5 == r9) goto L_0x00af
            if (r5 == r8) goto L_0x0083
            if (r5 == r7) goto L_0x005b
            if (r5 != r6) goto L_0x0053
            java.lang.Object r0 = r3.L$3
            r1 = r0
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
            java.lang.Object r0 = r3.L$2
            r4 = r0
            java.nio.ByteBuffer r4 = (java.nio.ByteBuffer) r4
            java.lang.Object r0 = r3.L$1
            r5 = r0
            java.util.zip.Deflater r5 = (java.util.zip.Deflater) r5
            java.lang.Object r0 = r3.L$0
            r3 = r0
            oOOO0O0O.oO0OO00.BsUTWEAMAI r3 = (oOOO0O0O.oO0OO00.BsUTWEAMAI) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)     // Catch:{ all -> 0x004f }
            goto L_0x023e
        L_0x004f:
            r0 = move-exception
            r13 = r3
            goto L_0x024e
        L_0x0053:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x005b:
            boolean r0 = r3.Z$0
            java.lang.Object r1 = r3.L$5
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
            java.lang.Object r5 = r3.L$4
            java.nio.ByteBuffer r5 = (java.nio.ByteBuffer) r5
            java.lang.Object r7 = r3.L$3
            java.util.zip.Deflater r7 = (java.util.zip.Deflater) r7
            java.lang.Object r8 = r3.L$2
            java.util.zip.CRC32 r8 = (java.util.zip.CRC32) r8
            java.lang.Object r9 = r3.L$1
            oOOO0O0O.oO0OO00.BsUTWEAMAI r9 = (oOOO0O0O.oO0OO00.BsUTWEAMAI) r9
            java.lang.Object r11 = r3.L$0
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r11 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)     // Catch:{ all -> 0x007d }
            r13 = r9
            r2 = r11
            r11 = r7
            goto L_0x0223
        L_0x007d:
            r0 = move-exception
            r4 = r5
            r5 = r7
            r13 = r9
            goto L_0x024e
        L_0x0083:
            boolean r0 = r3.Z$0
            java.lang.Object r1 = r3.L$6
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
            java.lang.Object r5 = r3.L$5
            java.nio.ByteBuffer r5 = (java.nio.ByteBuffer) r5
            java.lang.Object r11 = r3.L$4
            java.util.zip.Deflater r11 = (java.util.zip.Deflater) r11
            java.lang.Object r12 = r3.L$3
            java.util.zip.CRC32 r12 = (java.util.zip.CRC32) r12
            java.lang.Object r13 = r3.L$2
            oOOO0O0O.oO0OO00.BsUTWEAMAI r13 = (oOOO0O0O.oO0OO00.BsUTWEAMAI) r13
            java.lang.Object r14 = r3.L$1
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r14 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r14
            java.lang.Object r15 = r3.L$0
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r15 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r15
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)     // Catch:{ all -> 0x00aa }
            r2 = r1
            r1 = r0
            r0 = r14
        L_0x00a7:
            r14 = r15
            goto L_0x01d0
        L_0x00aa:
            r0 = move-exception
        L_0x00ab:
            r4 = r5
            r5 = r11
            goto L_0x024e
        L_0x00af:
            boolean r0 = r3.Z$0
            java.lang.Object r1 = r3.L$6
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
            java.lang.Object r5 = r3.L$5
            java.nio.ByteBuffer r5 = (java.nio.ByteBuffer) r5
            java.lang.Object r11 = r3.L$4
            java.util.zip.Deflater r11 = (java.util.zip.Deflater) r11
            java.lang.Object r12 = r3.L$3
            java.util.zip.CRC32 r12 = (java.util.zip.CRC32) r12
            java.lang.Object r13 = r3.L$2
            oOOO0O0O.oO0OO00.BsUTWEAMAI r13 = (oOOO0O0O.oO0OO00.BsUTWEAMAI) r13
            java.lang.Object r14 = r3.L$1
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r14 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r14
            java.lang.Object r15 = r3.L$0
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r15 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r15
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)     // Catch:{ all -> 0x00aa }
            r18 = r1
            r1 = r0
            r0 = r14
            r14 = r13
            r13 = r12
            r12 = r11
            r11 = r5
            r5 = r3
            r3 = r18
            goto L_0x0180
        L_0x00dd:
            boolean r0 = r3.Z$0
            java.lang.Object r1 = r3.L$6
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
            java.lang.Object r5 = r3.L$5
            java.nio.ByteBuffer r5 = (java.nio.ByteBuffer) r5
            java.lang.Object r11 = r3.L$4
            java.util.zip.Deflater r11 = (java.util.zip.Deflater) r11
            java.lang.Object r12 = r3.L$3
            java.util.zip.CRC32 r12 = (java.util.zip.CRC32) r12
            java.lang.Object r13 = r3.L$2
            oOOO0O0O.oO0OO00.BsUTWEAMAI r13 = (oOOO0O0O.oO0OO00.BsUTWEAMAI) r13
            java.lang.Object r14 = r3.L$1
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r14 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r14
            java.lang.Object r15 = r3.L$0
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r15 = (oOOO0O0O.oO0O0oo0.R7N8DF4OVS) r15
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)     // Catch:{ all -> 0x00aa }
            r2 = r1
            r1 = r0
            r0 = r14
            goto L_0x01ed
        L_0x0103:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            java.util.zip.CRC32 r12 = new java.util.zip.CRC32
            r12.<init>()
            java.util.zip.Deflater r5 = new java.util.zip.Deflater
            r2 = -1
            r5.<init>(r2, r11)
            java.lang.Object r2 = r22.OooooO0()
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            java.lang.Object r13 = r22.OooooO0()
            java.nio.ByteBuffer r13 = (java.nio.ByteBuffer) r13
            if (r1 == 0) goto L_0x0147
            r14 = r19
            r3.L$0 = r14     // Catch:{ all -> 0x0143 }
            r3.L$1 = r0     // Catch:{ all -> 0x0143 }
            r15 = r22
            r3.L$2 = r15     // Catch:{ all -> 0x013d }
            r3.L$3 = r12     // Catch:{ all -> 0x013d }
            r3.L$4 = r5     // Catch:{ all -> 0x013d }
            r3.L$5 = r2     // Catch:{ all -> 0x013d }
            r3.L$6 = r13     // Catch:{ all -> 0x013d }
            r3.Z$0 = r1     // Catch:{ all -> 0x013d }
            r3.label = r11     // Catch:{ all -> 0x013d }
            java.lang.Object r11 = eyd3OXAZgV(r0, r3)     // Catch:{ all -> 0x013d }
            if (r11 != r4) goto L_0x014b
            goto L_0x024c
        L_0x013d:
            r0 = move-exception
        L_0x013e:
            r4 = r2
            r1 = r13
            r13 = r15
            goto L_0x024e
        L_0x0143:
            r0 = move-exception
            r15 = r22
            goto L_0x013e
        L_0x0147:
            r14 = r19
            r15 = r22
        L_0x014b:
            r11 = r5
            r5 = r2
            r2 = r13
            r13 = r15
        L_0x014f:
            boolean r15 = r14.OooOo0O()     // Catch:{ all -> 0x01f3 }
            if (r15 != 0) goto L_0x01f5
            r5.clear()     // Catch:{ all -> 0x01f3 }
            r3.L$0 = r14     // Catch:{ all -> 0x01f3 }
            r3.L$1 = r0     // Catch:{ all -> 0x01f3 }
            r3.L$2 = r13     // Catch:{ all -> 0x01f3 }
            r3.L$3 = r12     // Catch:{ all -> 0x01f3 }
            r3.L$4 = r11     // Catch:{ all -> 0x01f3 }
            r3.L$5 = r5     // Catch:{ all -> 0x01f3 }
            r3.L$6 = r2     // Catch:{ all -> 0x01f3 }
            r3.Z$0 = r1     // Catch:{ all -> 0x01f3 }
            r3.label = r9     // Catch:{ all -> 0x01f3 }
            r15 = r14
            io.ktor.utils.io.HISPj7KHQ7 r15 = (io.ktor.utils.io.HISPj7KHQ7) r15     // Catch:{ all -> 0x01f3 }
            java.lang.Object r15 = r15.OoooOOo(r5, r3)     // Catch:{ all -> 0x01f3 }
            if (r15 != r4) goto L_0x0175
            goto L_0x024c
        L_0x0175:
            r18 = r3
            r3 = r2
            r2 = r15
            r15 = r14
            r14 = r13
            r13 = r12
            r12 = r11
            r11 = r5
            r5 = r18
        L_0x0180:
            java.lang.Number r2 = (java.lang.Number) r2     // Catch:{ all -> 0x01d4 }
            int r2 = r2.intValue()     // Catch:{ all -> 0x01d4 }
            if (r2 <= 0) goto L_0x01e7
            r11.flip()     // Catch:{ all -> 0x01d4 }
            BsUTWEAMAI(r13, r11)     // Catch:{ all -> 0x01d4 }
            boolean r2 = r11.hasArray()     // Catch:{ all -> 0x01d4 }
            if (r2 == 0) goto L_0x01db
            byte[] r2 = r11.array()     // Catch:{ all -> 0x01d4 }
            int r16 = r11.arrayOffset()     // Catch:{ all -> 0x01d4 }
            int r17 = r11.position()     // Catch:{ all -> 0x01d4 }
            int r9 = r17 + r16
            int r6 = r11.remaining()     // Catch:{ all -> 0x01d4 }
            r12.setInput(r2, r9, r6)     // Catch:{ all -> 0x01d4 }
            io.ktor.util.DeflaterKt$deflateTo$2 r2 = new io.ktor.util.DeflaterKt$deflateTo$2     // Catch:{ all -> 0x01d4 }
            r2.<init>(r12)     // Catch:{ all -> 0x01d4 }
            r5.L$0 = r15     // Catch:{ all -> 0x01d4 }
            r5.L$1 = r0     // Catch:{ all -> 0x01d4 }
            r5.L$2 = r14     // Catch:{ all -> 0x01d4 }
            r5.L$3 = r13     // Catch:{ all -> 0x01d4 }
            r5.L$4 = r12     // Catch:{ all -> 0x01d4 }
            r5.L$5 = r11     // Catch:{ all -> 0x01d4 }
            r5.L$6 = r3     // Catch:{ all -> 0x01d4 }
            r5.Z$0 = r1     // Catch:{ all -> 0x01d4 }
            r5.label = r8     // Catch:{ all -> 0x01d4 }
            java.lang.Object r2 = Wja3o2vx62(r0, r12, r3, r2, r5)     // Catch:{ all -> 0x01d4 }
            if (r2 != r4) goto L_0x01c8
            goto L_0x024c
        L_0x01c8:
            r2 = r3
            r3 = r5
            r5 = r11
            r11 = r12
            r12 = r13
            r13 = r14
            goto L_0x00a7
        L_0x01d0:
            r6 = 5
            r9 = 2
            goto L_0x014f
        L_0x01d4:
            r0 = move-exception
            r1 = r3
            r4 = r11
            r5 = r12
            r13 = r14
            goto L_0x024e
        L_0x01db:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x01d4 }
            java.lang.String r1 = "buffer need to be array-backed"
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x01d4 }
            r0.<init>(r1)     // Catch:{ all -> 0x01d4 }
            throw r0     // Catch:{ all -> 0x01d4 }
        L_0x01e7:
            r2 = r3
            r3 = r5
            r5 = r11
            r11 = r12
            r12 = r13
            r13 = r14
        L_0x01ed:
            r14 = r15
            goto L_0x014f
        L_0x01f0:
            r1 = r2
            goto L_0x00ab
        L_0x01f3:
            r0 = move-exception
            goto L_0x01f0
        L_0x01f5:
            java.lang.Throwable r6 = r14.HISPj7KHQ7()     // Catch:{ all -> 0x01f3 }
            if (r6 != 0) goto L_0x024d
            r11.finish()     // Catch:{ all -> 0x01f3 }
            io.ktor.util.DeflaterKt$deflateTo$4 r6 = new io.ktor.util.DeflaterKt$deflateTo$4     // Catch:{ all -> 0x01f3 }
            r6.<init>(r11)     // Catch:{ all -> 0x01f3 }
            r3.L$0 = r0     // Catch:{ all -> 0x01f3 }
            r3.L$1 = r13     // Catch:{ all -> 0x01f3 }
            r3.L$2 = r12     // Catch:{ all -> 0x01f3 }
            r3.L$3 = r11     // Catch:{ all -> 0x01f3 }
            r3.L$4 = r5     // Catch:{ all -> 0x01f3 }
            r3.L$5 = r2     // Catch:{ all -> 0x01f3 }
            r3.L$6 = r10     // Catch:{ all -> 0x01f3 }
            r3.Z$0 = r1     // Catch:{ all -> 0x01f3 }
            r3.label = r7     // Catch:{ all -> 0x01f3 }
            java.lang.Object r6 = Wja3o2vx62(r0, r11, r2, r6, r3)     // Catch:{ all -> 0x01f3 }
            if (r6 != r4) goto L_0x021c
            goto L_0x024c
        L_0x021c:
            r8 = r12
            r18 = r2
            r2 = r0
            r0 = r1
            r1 = r18
        L_0x0223:
            if (r0 == 0) goto L_0x0241
            r3.L$0 = r13     // Catch:{ all -> 0x00aa }
            r3.L$1 = r11     // Catch:{ all -> 0x00aa }
            r3.L$2 = r5     // Catch:{ all -> 0x00aa }
            r3.L$3 = r1     // Catch:{ all -> 0x00aa }
            r3.L$4 = r10     // Catch:{ all -> 0x00aa }
            r3.L$5 = r10     // Catch:{ all -> 0x00aa }
            r0 = 5
            r3.label = r0     // Catch:{ all -> 0x00aa }
            java.lang.Object r0 = DxDJysLV5r(r2, r8, r11, r3)     // Catch:{ all -> 0x00aa }
            if (r0 != r4) goto L_0x023b
            goto L_0x024c
        L_0x023b:
            r4 = r5
            r5 = r11
            r3 = r13
        L_0x023e:
            r13 = r3
            r11 = r5
            r5 = r4
        L_0x0241:
            r11.end()
            r13.o00000O0(r5)
            r13.o00000O0(r1)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L_0x024c:
            return r4
        L_0x024d:
            throw r6     // Catch:{ all -> 0x01f3 }
        L_0x024e:
            r5.end()
            r13.o00000O0(r4)
            r13.o00000O0(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.DxDJysLV5r.HISPj7KHQ7(oOOO0O0O.oO0O0oo0.R7N8DF4OVS, oOOO0O0O.oO0O0oo0.cWbN6pumKk, boolean, oOOO0O0O.oO0OO00.BsUTWEAMAI, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(oOOO0O0O.oO0O0oo0.cWbN6pumKk r7, java.util.zip.Deflater r8, java.nio.ByteBuffer r9, kotlin.jvm.functions.Function0 r10, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            boolean r0 = r11 instanceof io.ktor.util.DeflaterKt$deflateWhile$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            io.ktor.util.DeflaterKt$deflateWhile$1 r0 = (io.ktor.util.DeflaterKt$deflateWhile$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.util.DeflaterKt$deflateWhile$1 r0 = new io.ktor.util.DeflaterKt$deflateWhile$1
            r0.<init>(r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0045
            if (r2 != r3) goto L_0x003d
            java.lang.Object r7 = r0.L$3
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            java.lang.Object r8 = r0.L$2
            java.nio.ByteBuffer r8 = (java.nio.ByteBuffer) r8
            java.lang.Object r9 = r0.L$1
            java.util.zip.Deflater r9 = (java.util.zip.Deflater) r9
            java.lang.Object r10 = r0.L$0
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r10 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r10
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            r5 = r10
            r10 = r7
            r7 = r5
            r6 = r9
            r9 = r8
            r8 = r6
            goto L_0x0048
        L_0x003d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0045:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
        L_0x0048:
            java.lang.Object r11 = r10.invoke()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x0090
            r9.clear()
            boolean r11 = r9.hasRemaining()
            if (r11 == 0) goto L_0x007a
            byte[] r11 = r9.array()
            int r2 = r9.arrayOffset()
            int r4 = r9.position()
            int r4 = r4 + r2
            int r2 = r9.remaining()
            int r11 = r8.deflate(r11, r4, r2)
            int r2 = r9.position()
            int r2 = r2 + r11
            r9.position(r2)
        L_0x007a:
            r9.flip()
            r0.L$0 = r7
            r0.L$1 = r8
            r0.L$2 = r9
            r0.L$3 = r10
            r0.label = r3
            io.ktor.utils.io.HISPj7KHQ7 r7 = (io.ktor.utils.io.HISPj7KHQ7) r7
            java.lang.Object r11 = r7.o00000oo(r9, r0)
            if (r11 != r1) goto L_0x0048
            return r1
        L_0x0090:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.DxDJysLV5r.Wja3o2vx62(oOOO0O0O.oO0O0oo0.cWbN6pumKk, java.util.zip.Deflater, java.nio.ByteBuffer, kotlin.jvm.functions.Function0, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0066 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007b A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object eyd3OXAZgV(oOOO0O0O.oO0O0oo0.cWbN6pumKk r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.util.DeflaterKt$putGzipHeader$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            io.ktor.util.DeflaterKt$putGzipHeader$1 r0 = (io.ktor.util.DeflaterKt$putGzipHeader$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.util.DeflaterKt$putGzipHeader$1 r0 = new io.ktor.util.DeflaterKt$putGzipHeader$1
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0045
            if (r2 == r5) goto L_0x003d
            if (r2 == r4) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x007c
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0035:
            java.lang.Object r6 = r0.L$0
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r6 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0067
        L_0x003d:
            java.lang.Object r6 = r0.L$0
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r6 = (oOOO0O0O.oO0O0oo0.cWbN6pumKk) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x005a
        L_0x0045:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r7 = -29921(0xffffffffffff8b1f, float:NaN)
            short r7 = (short) r7
            short r7 = java.lang.Short.reverseBytes(r7)
            r0.L$0 = r6
            r0.label = r5
            java.lang.Object r7 = r6.R7N8DF4OVS(r7, r0)
            if (r7 != r1) goto L_0x005a
            return r1
        L_0x005a:
            r0.L$0 = r6
            r0.label = r4
            r7 = 8
            java.lang.Object r7 = r6.cWbN6pumKk(r7, r0)
            if (r7 != r1) goto L_0x0067
            return r1
        L_0x0067:
            byte[] r7 = GZIP_HEADER_PADDING
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            int r2 = r7.length
            r3 = 0
            java.lang.Object r6 = r6.OooO0o0(r7, r3, r2, r0)
            if (r6 != r1) goto L_0x0077
            goto L_0x0079
        L_0x0077:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
        L_0x0079:
            if (r6 != r1) goto L_0x007c
            return r1
        L_0x007c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.DxDJysLV5r.eyd3OXAZgV(oOOO0O0O.oO0O0oo0.cWbN6pumKk, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
