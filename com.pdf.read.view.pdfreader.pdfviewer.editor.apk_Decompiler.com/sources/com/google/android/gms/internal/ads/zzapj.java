package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.facebook.internal.security.OidcSecurityUtil;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class zzapj {
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.io.RandomAccessFile} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: java.io.RandomAccessFile} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v33, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v16, resolved type: java.io.RandomAccessFile} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v18, resolved type: java.io.RandomAccessFile} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v19, resolved type: java.io.RandomAccessFile} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: java.io.RandomAccessFile} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: java.io.RandomAccessFile} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: java.io.RandomAccessFile} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.security.cert.X509Certificate[][] zza(java.lang.String r22) throws com.google.android.gms.internal.ads.zzapf, java.lang.SecurityException, java.io.IOException {
        /*
            java.lang.String r0 = "Not an APK file: ZIP End of Central Directory record not found in file with "
            java.lang.String r1 = "APK Signing Block size out of range: "
            java.lang.String r2 = "end > capacity: "
            java.lang.String r3 = " < 8"
            java.lang.String r4 = "end < start: "
            java.lang.String r5 = "APK Signing Block sizes in header and footer do not match: "
            java.lang.String r6 = "APK Signing Block offset out of range: "
            java.lang.String r7 = "APK too small for APK Signing Block. ZIP Central Directory offset: "
            java.lang.String r8 = "ZIP Central Directory offset out of range: "
            java.io.RandomAccessFile r9 = new java.io.RandomAccessFile
            java.lang.String r10 = "r"
            r11 = r22
            r9.<init>(r11, r10)
            android.util.Pair r10 = com.google.android.gms.internal.ads.zzapk.zzc(r9)     // Catch:{ all -> 0x029c }
            if (r10 == 0) goto L_0x02eb
            java.lang.Object r0 = r10.first     // Catch:{ all -> 0x029c }
            r19 = r0
            java.nio.ByteBuffer r19 = (java.nio.ByteBuffer) r19     // Catch:{ all -> 0x029c }
            java.lang.Object r0 = r10.second     // Catch:{ all -> 0x029c }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x029c }
            long r13 = r0.longValue()     // Catch:{ all -> 0x029c }
            r10 = -20
            long r10 = r10 + r13
            r15 = 0
            int r0 = (r10 > r15 ? 1 : (r10 == r15 ? 0 : -1))
            if (r0 >= 0) goto L_0x0039
            goto L_0x0045
        L_0x0039:
            r9.seek(r10)     // Catch:{ all -> 0x029c }
            int r0 = r9.readInt()     // Catch:{ all -> 0x029c }
            r10 = 1347094023(0x504b0607, float:1.36246794E10)
            if (r0 == r10) goto L_0x02e2
        L_0x0045:
            long r10 = com.google.android.gms.internal.ads.zzapk.zza(r19)     // Catch:{ all -> 0x029c }
            int r0 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r0 >= 0) goto L_0x02c5
            long r17 = com.google.android.gms.internal.ads.zzapk.zzb(r19)     // Catch:{ all -> 0x029c }
            long r17 = r10 + r17
            int r0 = (r17 > r13 ? 1 : (r17 == r13 ? 0 : -1))
            if (r0 != 0) goto L_0x02bc
            r17 = 32
            int r0 = (r10 > r17 ? 1 : (r10 == r17 ? 0 : -1))
            if (r0 < 0) goto L_0x02a8
            r0 = 24
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)     // Catch:{ all -> 0x029c }
            java.nio.ByteOrder r7 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch:{ all -> 0x029c }
            r0.order(r7)     // Catch:{ all -> 0x029c }
            int r8 = r0.capacity()     // Catch:{ all -> 0x029c }
            r17 = r13
            long r12 = (long) r8     // Catch:{ all -> 0x029c }
            long r12 = r10 - r12
            r9.seek(r12)     // Catch:{ all -> 0x029c }
            byte[] r8 = r0.array()     // Catch:{ all -> 0x029c }
            int r12 = r0.arrayOffset()     // Catch:{ all -> 0x029c }
            int r13 = r0.capacity()     // Catch:{ all -> 0x029c }
            r9.readFully(r8, r12, r13)     // Catch:{ all -> 0x029c }
            r8 = 8
            long r12 = r0.getLong(r8)     // Catch:{ all -> 0x029c }
            r20 = 2334950737559900225(0x20676953204b5041, double:1.3968830566012645E-152)
            int r12 = (r12 > r20 ? 1 : (r12 == r20 ? 0 : -1))
            if (r12 != 0) goto L_0x029f
            r12 = 16
            long r12 = r0.getLong(r12)     // Catch:{ all -> 0x029c }
            r20 = 3617552046287187010(0x3234206b636f6c42, double:7.465385175170059E-67)
            int r12 = (r12 > r20 ? 1 : (r12 == r20 ? 0 : -1))
            if (r12 != 0) goto L_0x029f
            r12 = 0
            long r13 = r0.getLong(r12)     // Catch:{ all -> 0x029c }
            int r0 = r0.capacity()     // Catch:{ all -> 0x029c }
            r21 = r9
            long r8 = (long) r0
            int r0 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r0 < 0) goto L_0x0285
            r8 = 2147483639(0x7ffffff7, double:1.060997891E-314)
            int r0 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r0 > 0) goto L_0x0285
            r0 = 8
            long r0 = r0 + r13
            int r0 = (int) r0
            long r8 = (long) r0
            long r8 = r10 - r8
            int r1 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            if (r1 < 0) goto L_0x0271
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)     // Catch:{ all -> 0x026c }
            r0.order(r7)     // Catch:{ all -> 0x026c }
            r1 = r21
            r1.seek(r8)     // Catch:{ all -> 0x019e }
            byte[] r6 = r0.array()     // Catch:{ all -> 0x019e }
            int r15 = r0.arrayOffset()     // Catch:{ all -> 0x019e }
            int r12 = r0.capacity()     // Catch:{ all -> 0x019e }
            r1.readFully(r6, r15, r12)     // Catch:{ all -> 0x019e }
            r20 = r10
            r6 = 0
            long r10 = r0.getLong(r6)     // Catch:{ all -> 0x019e }
            int r6 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r6 != 0) goto L_0x0252
            java.lang.Long r5 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x019e }
            android.util.Pair r0 = android.util.Pair.create(r0, r5)     // Catch:{ all -> 0x019e }
            java.lang.Object r5 = r0.first     // Catch:{ all -> 0x019e }
            java.nio.ByteBuffer r5 = (java.nio.ByteBuffer) r5     // Catch:{ all -> 0x019e }
            java.lang.Object r0 = r0.second     // Catch:{ all -> 0x019e }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ all -> 0x019e }
            long r13 = r0.longValue()     // Catch:{ all -> 0x019e }
            java.nio.ByteOrder r0 = r5.order()     // Catch:{ all -> 0x019e }
            if (r0 != r7) goto L_0x024a
            int r0 = r5.capacity()     // Catch:{ all -> 0x019e }
            int r0 = r0 + -24
            r6 = 8
            if (r0 < r6) goto L_0x0235
            int r3 = r5.capacity()     // Catch:{ all -> 0x019e }
            int r4 = r5.capacity()     // Catch:{ all -> 0x019e }
            if (r0 > r4) goto L_0x021b
            int r2 = r5.limit()     // Catch:{ all -> 0x019e }
            int r3 = r5.position()     // Catch:{ all -> 0x019e }
            r4 = 0
            r5.position(r4)     // Catch:{ all -> 0x020f }
            r5.limit(r0)     // Catch:{ all -> 0x020f }
            r0 = 8
            r5.position(r0)     // Catch:{ all -> 0x020f }
            java.nio.ByteBuffer r0 = r5.slice()     // Catch:{ all -> 0x020f }
            java.nio.ByteOrder r4 = r5.order()     // Catch:{ all -> 0x020f }
            r0.order(r4)     // Catch:{ all -> 0x020f }
            r4 = 0
            r5.position(r4)     // Catch:{ all -> 0x019e }
            r5.limit(r2)     // Catch:{ all -> 0x019e }
            r5.position(r3)     // Catch:{ all -> 0x019e }
            r12 = 0
        L_0x0141:
            boolean r2 = r0.hasRemaining()     // Catch:{ all -> 0x019e }
            if (r2 == 0) goto L_0x0207
            int r12 = r12 + 1
            int r2 = r0.remaining()     // Catch:{ all -> 0x019e }
            r3 = 8
            if (r2 < r3) goto L_0x01f0
            long r4 = r0.getLong()     // Catch:{ all -> 0x019e }
            r6 = 4
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            java.lang.String r6 = " size out of range: "
            java.lang.String r7 = "APK Signing Block entry #"
            if (r2 < 0) goto L_0x01d5
            r8 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r2 > 0) goto L_0x01d5
            int r2 = r0.position()     // Catch:{ all -> 0x019e }
            int r4 = (int) r4     // Catch:{ all -> 0x019e }
            int r2 = r2 + r4
            int r5 = r0.remaining()     // Catch:{ all -> 0x019e }
            if (r4 > r5) goto L_0x01ae
            int r5 = r0.getInt()     // Catch:{ all -> 0x019e }
            r6 = 1896449818(0x7109871a, float:6.810044E29)
            if (r5 != r6) goto L_0x01a2
            int r4 = r4 + -4
            java.nio.ByteBuffer r12 = zze(r0, r4)     // Catch:{ all -> 0x019e }
            com.google.android.gms.internal.ads.zzape r0 = new com.google.android.gms.internal.ads.zzape     // Catch:{ all -> 0x019e }
            r2 = 0
            r4 = r20
            r11 = r0
            r6 = r17
            r15 = r4
            r20 = r2
            r11.<init>(r12, r13, r15, r17, r19, r20)     // Catch:{ all -> 0x019e }
            java.nio.channels.FileChannel r2 = r1.getChannel()     // Catch:{ all -> 0x019e }
            java.security.cert.X509Certificate[][] r0 = zzl(r2, r0)     // Catch:{ all -> 0x019e }
            r1.close()     // Catch:{ all -> 0x019e }
            r1.close()     // Catch:{ IOException -> 0x019d }
        L_0x019d:
            return r0
        L_0x019e:
            r0 = move-exception
        L_0x019f:
            r2 = r1
            goto L_0x0307
        L_0x01a2:
            r6 = r17
            r4 = r20
            r0.position(r2)     // Catch:{ all -> 0x019e }
            r20 = r4
            r17 = r6
            goto L_0x0141
        L_0x01ae:
            com.google.android.gms.internal.ads.zzapf r2 = new com.google.android.gms.internal.ads.zzapf     // Catch:{ all -> 0x019e }
            int r0 = r0.remaining()     // Catch:{ all -> 0x019e }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x019e }
            r3.<init>()     // Catch:{ all -> 0x019e }
            r3.append(r7)     // Catch:{ all -> 0x019e }
            r3.append(r12)     // Catch:{ all -> 0x019e }
            r3.append(r6)     // Catch:{ all -> 0x019e }
            r3.append(r4)     // Catch:{ all -> 0x019e }
            java.lang.String r4 = ", available: "
            r3.append(r4)     // Catch:{ all -> 0x019e }
            r3.append(r0)     // Catch:{ all -> 0x019e }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x019e }
            r2.<init>(r0)     // Catch:{ all -> 0x019e }
            throw r2     // Catch:{ all -> 0x019e }
        L_0x01d5:
            com.google.android.gms.internal.ads.zzapf r0 = new com.google.android.gms.internal.ads.zzapf     // Catch:{ all -> 0x019e }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x019e }
            r2.<init>()     // Catch:{ all -> 0x019e }
            r2.append(r7)     // Catch:{ all -> 0x019e }
            r2.append(r12)     // Catch:{ all -> 0x019e }
            r2.append(r6)     // Catch:{ all -> 0x019e }
            r2.append(r4)     // Catch:{ all -> 0x019e }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x019e }
            r0.<init>(r2)     // Catch:{ all -> 0x019e }
            throw r0     // Catch:{ all -> 0x019e }
        L_0x01f0:
            com.google.android.gms.internal.ads.zzapf r0 = new com.google.android.gms.internal.ads.zzapf     // Catch:{ all -> 0x019e }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x019e }
            r2.<init>()     // Catch:{ all -> 0x019e }
            java.lang.String r3 = "Insufficient data to read size of APK Signing Block entry #"
            r2.append(r3)     // Catch:{ all -> 0x019e }
            r2.append(r12)     // Catch:{ all -> 0x019e }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x019e }
            r0.<init>(r2)     // Catch:{ all -> 0x019e }
            throw r0     // Catch:{ all -> 0x019e }
        L_0x0207:
            com.google.android.gms.internal.ads.zzapf r0 = new com.google.android.gms.internal.ads.zzapf     // Catch:{ all -> 0x019e }
            java.lang.String r2 = "No APK Signature Scheme v2 block in APK Signing Block"
            r0.<init>(r2)     // Catch:{ all -> 0x019e }
            throw r0     // Catch:{ all -> 0x019e }
        L_0x020f:
            r0 = move-exception
            r4 = 0
            r5.position(r4)     // Catch:{ all -> 0x019e }
            r5.limit(r2)     // Catch:{ all -> 0x019e }
            r5.position(r3)     // Catch:{ all -> 0x019e }
            throw r0     // Catch:{ all -> 0x019e }
        L_0x021b:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x019e }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x019e }
            r5.<init>(r2)     // Catch:{ all -> 0x019e }
            r5.append(r0)     // Catch:{ all -> 0x019e }
            java.lang.String r0 = " > "
            r5.append(r0)     // Catch:{ all -> 0x019e }
            r5.append(r3)     // Catch:{ all -> 0x019e }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x019e }
            r4.<init>(r0)     // Catch:{ all -> 0x019e }
            throw r4     // Catch:{ all -> 0x019e }
        L_0x0235:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x019e }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x019e }
            r5.<init>(r4)     // Catch:{ all -> 0x019e }
            r5.append(r0)     // Catch:{ all -> 0x019e }
            r5.append(r3)     // Catch:{ all -> 0x019e }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x019e }
            r2.<init>(r0)     // Catch:{ all -> 0x019e }
            throw r2     // Catch:{ all -> 0x019e }
        L_0x024a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x019e }
            java.lang.String r2 = "ByteBuffer byte order must be little endian"
            r0.<init>(r2)     // Catch:{ all -> 0x019e }
            throw r0     // Catch:{ all -> 0x019e }
        L_0x0252:
            com.google.android.gms.internal.ads.zzapf r0 = new com.google.android.gms.internal.ads.zzapf     // Catch:{ all -> 0x019e }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x019e }
            r2.<init>(r5)     // Catch:{ all -> 0x019e }
            r2.append(r10)     // Catch:{ all -> 0x019e }
            java.lang.String r3 = " vs "
            r2.append(r3)     // Catch:{ all -> 0x019e }
            r2.append(r13)     // Catch:{ all -> 0x019e }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x019e }
            r0.<init>(r2)     // Catch:{ all -> 0x019e }
            throw r0     // Catch:{ all -> 0x019e }
        L_0x026c:
            r0 = move-exception
            r1 = r21
            goto L_0x019f
        L_0x0271:
            r1 = r21
            com.google.android.gms.internal.ads.zzapf r0 = new com.google.android.gms.internal.ads.zzapf     // Catch:{ all -> 0x019e }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x019e }
            r2.<init>(r6)     // Catch:{ all -> 0x019e }
            r2.append(r8)     // Catch:{ all -> 0x019e }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x019e }
            r0.<init>(r2)     // Catch:{ all -> 0x019e }
            throw r0     // Catch:{ all -> 0x019e }
        L_0x0285:
            r2 = r21
            com.google.android.gms.internal.ads.zzapf r0 = new com.google.android.gms.internal.ads.zzapf     // Catch:{ all -> 0x0299 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0299 }
            r3.<init>(r1)     // Catch:{ all -> 0x0299 }
            r3.append(r13)     // Catch:{ all -> 0x0299 }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x0299 }
            r0.<init>(r1)     // Catch:{ all -> 0x0299 }
            throw r0     // Catch:{ all -> 0x0299 }
        L_0x0299:
            r0 = move-exception
            goto L_0x0307
        L_0x029c:
            r0 = move-exception
            r2 = r9
            goto L_0x0307
        L_0x029f:
            r2 = r9
            com.google.android.gms.internal.ads.zzapf r0 = new com.google.android.gms.internal.ads.zzapf     // Catch:{ all -> 0x0299 }
            java.lang.String r1 = "No APK Signing Block before ZIP Central Directory"
            r0.<init>(r1)     // Catch:{ all -> 0x0299 }
            throw r0     // Catch:{ all -> 0x0299 }
        L_0x02a8:
            r2 = r9
            r4 = r10
            com.google.android.gms.internal.ads.zzapf r0 = new com.google.android.gms.internal.ads.zzapf     // Catch:{ all -> 0x0299 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0299 }
            r1.<init>(r7)     // Catch:{ all -> 0x0299 }
            r1.append(r4)     // Catch:{ all -> 0x0299 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0299 }
            r0.<init>(r1)     // Catch:{ all -> 0x0299 }
            throw r0     // Catch:{ all -> 0x0299 }
        L_0x02bc:
            r2 = r9
            com.google.android.gms.internal.ads.zzapf r0 = new com.google.android.gms.internal.ads.zzapf     // Catch:{ all -> 0x0299 }
            java.lang.String r1 = "ZIP Central Directory is not immediately followed by End of Central Directory"
            r0.<init>(r1)     // Catch:{ all -> 0x0299 }
            throw r0     // Catch:{ all -> 0x0299 }
        L_0x02c5:
            r2 = r9
            r4 = r10
            r6 = r13
            com.google.android.gms.internal.ads.zzapf r0 = new com.google.android.gms.internal.ads.zzapf     // Catch:{ all -> 0x0299 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0299 }
            r1.<init>(r8)     // Catch:{ all -> 0x0299 }
            r1.append(r4)     // Catch:{ all -> 0x0299 }
            java.lang.String r3 = ". ZIP End of Central Directory offset: "
            r1.append(r3)     // Catch:{ all -> 0x0299 }
            r1.append(r6)     // Catch:{ all -> 0x0299 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0299 }
            r0.<init>(r1)     // Catch:{ all -> 0x0299 }
            throw r0     // Catch:{ all -> 0x0299 }
        L_0x02e2:
            r2 = r9
            com.google.android.gms.internal.ads.zzapf r0 = new com.google.android.gms.internal.ads.zzapf     // Catch:{ all -> 0x0299 }
            java.lang.String r1 = "ZIP64 APK not supported"
            r0.<init>(r1)     // Catch:{ all -> 0x0299 }
            throw r0     // Catch:{ all -> 0x0299 }
        L_0x02eb:
            r2 = r9
            com.google.android.gms.internal.ads.zzapf r1 = new com.google.android.gms.internal.ads.zzapf     // Catch:{ all -> 0x0299 }
            long r3 = r2.length()     // Catch:{ all -> 0x0299 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0299 }
            r5.<init>(r0)     // Catch:{ all -> 0x0299 }
            r5.append(r3)     // Catch:{ all -> 0x0299 }
            java.lang.String r0 = " bytes"
            r5.append(r0)     // Catch:{ all -> 0x0299 }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x0299 }
            r1.<init>(r0)     // Catch:{ all -> 0x0299 }
            throw r1     // Catch:{ all -> 0x0299 }
        L_0x0307:
            r2.close()     // Catch:{ IOException -> 0x030a }
        L_0x030a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzapj.zza(java.lang.String):java.security.cert.X509Certificate[][]");
    }

    private static int zzb(int i) {
        if (i == 1) {
            return 32;
        }
        if (i == 2) {
            return 64;
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Unknown content digest algorthm: "));
    }

    private static int zzc(int i) {
        if (i == 513) {
            return 1;
        }
        if (i == 514) {
            return 2;
        }
        if (i == 769) {
            return 1;
        }
        switch (i) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString((long) i))));
        }
    }

    private static String zzd(int i) {
        if (i == 1) {
            return "SHA-256";
        }
        if (i == 2) {
            return "SHA-512";
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Unknown content digest algorthm: "));
    }

    private static ByteBuffer zze(ByteBuffer byteBuffer, int i) throws BufferUnderflowException {
        int limit = byteBuffer.limit();
        int position = byteBuffer.position();
        int i2 = i + position;
        if (i2 < position || i2 > limit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i2);
        try {
            ByteBuffer slice = byteBuffer.slice();
            slice.order(byteBuffer.order());
            byteBuffer.position(i2);
            return slice;
        } finally {
            byteBuffer.limit(limit);
        }
    }

    private static ByteBuffer zzf(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() >= 4) {
            int i = byteBuffer.getInt();
            if (i < 0) {
                throw new IllegalArgumentException("Negative length");
            } else if (i <= byteBuffer.remaining()) {
                return zze(byteBuffer, i);
            } else {
                throw new IOException(C8900eyd3OXAZgV.eyd3OXAZgV(i, byteBuffer.remaining(), "Length-prefixed field longer than remaining buffer. Field length: ", ", remaining: "));
            }
        } else {
            throw new IOException(C2371HISPj7KHQ7.cWbN6pumKk(byteBuffer.remaining(), "Remaining buffer too short to contain length of length-prefixed field. Remaining: "));
        }
    }

    private static void zzg(int i, byte[] bArr, int i2) {
        bArr[1] = (byte) (i & 255);
        bArr[2] = (byte) ((i >>> 8) & 255);
        bArr[3] = (byte) ((i >>> 16) & 255);
        bArr[4] = (byte) (i >> 24);
    }

    private static void zzh(Map map, FileChannel fileChannel, long j, long j2, long j3, ByteBuffer byteBuffer) throws SecurityException {
        int i = 0;
        if (!map.isEmpty()) {
            zzapd zzapd = new zzapd(fileChannel, 0, j);
            zzapd zzapd2 = new zzapd(fileChannel, j2, j3 - j2);
            ByteBuffer duplicate = byteBuffer.duplicate();
            duplicate.order(ByteOrder.LITTLE_ENDIAN);
            zzapk.zzd(duplicate, j);
            zzapb zzapb = new zzapb(duplicate);
            int size = map.size();
            int[] iArr = new int[size];
            int i2 = 0;
            for (Integer intValue : map.keySet()) {
                iArr[i2] = intValue.intValue();
                i2++;
            }
            try {
                byte[][] zzk = zzk(iArr, new zzapc[]{zzapd, zzapd2, zzapb});
                while (i < size) {
                    int i3 = iArr[i];
                    Map map2 = map;
                    if (MessageDigest.isEqual((byte[]) map.get(Integer.valueOf(i3)), zzk[i])) {
                        i++;
                    } else {
                        throw new SecurityException(zzd(i3).concat(" digest of contents did not verify"));
                    }
                }
            } catch (DigestException e) {
                throw new SecurityException("Failed to compute digest(s) of contents", e);
            }
        } else {
            throw new SecurityException("No digests provided");
        }
    }

    private static byte[] zzi(ByteBuffer byteBuffer) throws IOException {
        int i = byteBuffer.getInt();
        if (i < 0) {
            throw new IOException("Negative length");
        } else if (i <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            return bArr;
        } else {
            throw new IOException(C8900eyd3OXAZgV.eyd3OXAZgV(i, byteBuffer.remaining(), "Underflow while reading length-prefixed value. Length: ", ", available: "));
        }
    }

    private static X509Certificate[] zzj(ByteBuffer byteBuffer, Map map, CertificateFactory certificateFactory) throws SecurityException, IOException {
        String str;
        Pair pair;
        ByteBuffer zzf = zzf(byteBuffer);
        ByteBuffer zzf2 = zzf(byteBuffer);
        byte[] zzi = zzi(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = null;
        byte[] bArr2 = null;
        int i = -1;
        int i2 = 0;
        while (zzf2.hasRemaining()) {
            i2++;
            try {
                ByteBuffer zzf3 = zzf(zzf2);
                if (zzf3.remaining() >= 8) {
                    int i3 = zzf3.getInt();
                    arrayList.add(Integer.valueOf(i3));
                    if (!(i3 == 513 || i3 == 514 || i3 == 769)) {
                        switch (i3) {
                            case 257:
                            case 258:
                            case 259:
                            case 260:
                                break;
                            default:
                                continue;
                        }
                    }
                    if (i != -1) {
                        int zzc = zzc(i3);
                        int zzc2 = zzc(i);
                        if (zzc != 1) {
                            if (zzc2 != 1) {
                            }
                        }
                    }
                    bArr2 = zzi(zzf3);
                    i = i3;
                } else {
                    throw new SecurityException("Signature record too short");
                }
            } catch (IOException e) {
                e = e;
                throw new SecurityException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "Failed to parse signature record #"), e);
            } catch (BufferUnderflowException e2) {
                e = e2;
                throw new SecurityException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "Failed to parse signature record #"), e);
            }
        }
        if (i != -1) {
            if (i == 513 || i == 514) {
                str = "EC";
            } else if (i != 769) {
                switch (i) {
                    case 257:
                    case 258:
                    case 259:
                    case 260:
                        str = "RSA";
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString((long) i))));
                }
            } else {
                str = "DSA";
            }
            if (i == 513) {
                pair = Pair.create("SHA256withECDSA", (Object) null);
            } else if (i == 514) {
                pair = Pair.create("SHA512withECDSA", (Object) null);
            } else if (i != 769) {
                switch (i) {
                    case 257:
                        pair = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                        break;
                    case 258:
                        pair = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                        break;
                    case 259:
                        pair = Pair.create(OidcSecurityUtil.SIGNATURE_ALGORITHM_SHA256, (Object) null);
                        break;
                    case 260:
                        pair = Pair.create("SHA512withRSA", (Object) null);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString((long) i))));
                }
            } else {
                pair = Pair.create("SHA256withDSA", (Object) null);
            }
            String str2 = (String) pair.first;
            AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pair.second;
            try {
                PublicKey generatePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(zzi));
                Signature instance = Signature.getInstance(str2);
                instance.initVerify(generatePublic);
                if (algorithmParameterSpec != null) {
                    instance.setParameter(algorithmParameterSpec);
                }
                instance.update(zzf);
                if (instance.verify(bArr2)) {
                    zzf.clear();
                    ByteBuffer zzf4 = zzf(zzf);
                    ArrayList arrayList2 = new ArrayList();
                    int i4 = 0;
                    while (zzf4.hasRemaining()) {
                        i4++;
                        try {
                            ByteBuffer zzf5 = zzf(zzf4);
                            if (zzf5.remaining() >= 8) {
                                int i5 = zzf5.getInt();
                                arrayList2.add(Integer.valueOf(i5));
                                if (i5 == i) {
                                    bArr = zzi(zzf5);
                                }
                            } else {
                                throw new IOException("Record too short");
                            }
                        } catch (IOException e3) {
                            e = e3;
                            throw new IOException(C2371HISPj7KHQ7.cWbN6pumKk(i4, "Failed to parse digest record #"), e);
                        } catch (BufferUnderflowException e4) {
                            e = e4;
                            throw new IOException(C2371HISPj7KHQ7.cWbN6pumKk(i4, "Failed to parse digest record #"), e);
                        }
                    }
                    if (arrayList.equals(arrayList2)) {
                        int zzc3 = zzc(i);
                        byte[] bArr3 = (byte[]) map.put(Integer.valueOf(zzc3), bArr);
                        if (bArr3 == null || MessageDigest.isEqual(bArr3, bArr)) {
                            ByteBuffer zzf6 = zzf(zzf);
                            ArrayList arrayList3 = new ArrayList();
                            int i6 = 0;
                            while (zzf6.hasRemaining()) {
                                i6++;
                                byte[] zzi2 = zzi(zzf6);
                                try {
                                    arrayList3.add(new zzapg((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(zzi2)), zzi2));
                                } catch (CertificateException e5) {
                                    throw new SecurityException(C2371HISPj7KHQ7.cWbN6pumKk(i6, "Failed to decode certificate #"), e5);
                                }
                            }
                            if (arrayList3.isEmpty()) {
                                throw new SecurityException("No certificates listed");
                            } else if (Arrays.equals(zzi, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                                return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
                            } else {
                                throw new SecurityException("Public key mismatch between certificate and signature record");
                            }
                        } else {
                            throw new SecurityException(zzd(zzc3).concat(" contents digest does not match the digest specified by a preceding signer"));
                        }
                    } else {
                        throw new SecurityException("Signature algorithms don't match between digests and signatures records");
                    }
                } else {
                    throw new SecurityException(String.valueOf(str2).concat(" signature did not verify"));
                }
            } catch (NoSuchAlgorithmException e6) {
                e = e6;
                throw new SecurityException(OooOOO0.OooO00o("Failed to verify ", str2, " signature"), e);
            } catch (InvalidKeySpecException e7) {
                e = e7;
                throw new SecurityException(OooOOO0.OooO00o("Failed to verify ", str2, " signature"), e);
            } catch (InvalidKeyException e8) {
                e = e8;
                throw new SecurityException(OooOOO0.OooO00o("Failed to verify ", str2, " signature"), e);
            } catch (InvalidAlgorithmParameterException e9) {
                e = e9;
                throw new SecurityException(OooOOO0.OooO00o("Failed to verify ", str2, " signature"), e);
            } catch (SignatureException e10) {
                e = e10;
                throw new SecurityException(OooOOO0.OooO00o("Failed to verify ", str2, " signature"), e);
            }
        } else if (i2 == 0) {
            throw new SecurityException("No signatures found");
        } else {
            throw new SecurityException("No supported signatures found");
        }
    }

    private static byte[][] zzk(int[] iArr, zzapc[] zzapcArr) throws DigestException {
        long j;
        int i;
        int length;
        int[] iArr2 = iArr;
        int i2 = 0;
        long j2 = 0;
        int i3 = 0;
        long j3 = 0;
        while (true) {
            j = 1048576;
            if (i3 >= 3) {
                break;
            }
            j3 += (zzapcArr[i3].zza() + 1048575) / 1048576;
            i3++;
        }
        if (j3 < 2097151) {
            byte[][] bArr = new byte[iArr2.length][];
            int i4 = 0;
            while (true) {
                length = iArr2.length;
                if (i4 >= length) {
                    break;
                }
                int i5 = (int) j3;
                byte[] bArr2 = new byte[((zzb(iArr2[i4]) * i5) + 5)];
                bArr2[0] = 90;
                zzg(i5, bArr2, 1);
                bArr[i4] = bArr2;
                i4++;
            }
            byte[] bArr3 = new byte[5];
            bArr3[0] = -91;
            MessageDigest[] messageDigestArr = new MessageDigest[length];
            int i6 = 0;
            while (i6 < iArr2.length) {
                String zzd = zzd(iArr2[i6]);
                try {
                    messageDigestArr[i6] = MessageDigest.getInstance(zzd);
                    i6++;
                } catch (NoSuchAlgorithmException e) {
                    throw new RuntimeException(zzd.concat(" digest not supported"), e);
                }
            }
            int i7 = 0;
            int i8 = 0;
            for (i = 3; i7 < i; i = 3) {
                zzapc zzapc = zzapcArr[i7];
                long j4 = j2;
                long zza = zzapc.zza();
                while (zza > j2) {
                    int min = (int) Math.min(zza, j);
                    zzg(min, bArr3, 1);
                    for (int i9 = 0; i9 < length; i9++) {
                        messageDigestArr[i9].update(bArr3);
                    }
                    long j5 = j4;
                    try {
                        zzapc.zzb(messageDigestArr, j5, min);
                        byte[] bArr4 = bArr3;
                        int i10 = 0;
                        while (i10 < iArr2.length) {
                            int i11 = iArr2[i10];
                            zzapc zzapc2 = zzapc;
                            byte[] bArr5 = bArr[i10];
                            int zzb = zzb(i11);
                            int i12 = length;
                            MessageDigest messageDigest = messageDigestArr[i10];
                            MessageDigest[] messageDigestArr2 = messageDigestArr;
                            int digest = messageDigest.digest(bArr5, (i8 * zzb) + 5, zzb);
                            if (digest == zzb) {
                                i10++;
                                zzapc = zzapc2;
                                length = i12;
                                messageDigestArr = messageDigestArr2;
                            } else {
                                throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + digest);
                            }
                        }
                        zzapc zzapc3 = zzapc;
                        int i13 = length;
                        long j6 = (long) min;
                        long j7 = j5 + j6;
                        zza -= j6;
                        i8++;
                        j2 = 0;
                        j = 1048576;
                        long j8 = j7;
                        bArr3 = bArr4;
                        j4 = j8;
                        messageDigestArr = messageDigestArr;
                    } catch (IOException e2) {
                        throw new DigestException(C8900eyd3OXAZgV.eyd3OXAZgV(i8, i2, "Failed to digest chunk #", " of section #"), e2);
                    }
                }
                byte[] bArr6 = bArr3;
                MessageDigest[] messageDigestArr3 = messageDigestArr;
                int i14 = length;
                i2++;
                i7++;
                j2 = 0;
                j = 1048576;
            }
            byte[][] bArr7 = new byte[iArr2.length][];
            int i15 = 0;
            while (i15 < iArr2.length) {
                int i16 = iArr2[i15];
                byte[] bArr8 = bArr[i15];
                String zzd2 = zzd(i16);
                try {
                    bArr7[i15] = MessageDigest.getInstance(zzd2).digest(bArr8);
                    i15++;
                } catch (NoSuchAlgorithmException e3) {
                    throw new RuntimeException(zzd2.concat(" digest not supported"), e3);
                }
            }
            return bArr7;
        }
        throw new DigestException(OooOOO0.BsUTWEAMAI(j3, "Too many chunks: "));
    }

    private static X509Certificate[][] zzl(FileChannel fileChannel, zzape zzape) throws SecurityException {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory instance = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer zzf = zzf(zzape.zza);
                int i = 0;
                while (zzf.hasRemaining()) {
                    i++;
                    try {
                        arrayList.add(zzj(zzf(zzf), hashMap, instance));
                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                        throw new SecurityException(OooOOO0.SJowARcXwM("Failed to parse/verify signer #", i, " block"), e);
                    }
                }
                if (i <= 0) {
                    throw new SecurityException("No signers found");
                } else if (!hashMap.isEmpty()) {
                    zzh(hashMap, fileChannel, zzape.zzb, zzape.zzc, zzape.zzd, zzape.zze);
                    return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
                } else {
                    throw new SecurityException("No content digests found");
                }
            } catch (IOException e2) {
                throw new SecurityException("Failed to read list of signers", e2);
            }
        } catch (CertificateException e3) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e3);
        }
    }
}
