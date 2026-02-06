package oOOO0O0O.oO0OoOo0;

import java.math.BigInteger;
import java.security.cert.X509Certificate;
import oOOO0O0O.ooooO000.OooO0o;
import org.bouncycastle.cert.X509CertificateHolder;

/* renamed from: oOOO0O0O.oO0OoOo0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C7977cWbN6pumKk extends C7973OyIbF7L6XB {
    private static final String SUBFILTER4 = "adbe.pkcs7.s4";
    private static final String SUBFILTER5 = "adbe.pkcs7.s5";

    public C7977cWbN6pumKk() {
    }

    public static void OooO0oO(StringBuilder sb, OooO0o oooO0o, X509Certificate x509Certificate, X509CertificateHolder x509CertificateHolder) {
        BigInteger Wja3o2vx62 = oooO0o.Wja3o2vx62();
        if (Wja3o2vx62 != null) {
            BigInteger serialNumber = x509Certificate.getSerialNumber();
            String bigInteger = serialNumber != null ? serialNumber.toString(16) : "unknown";
            sb.append("serial-#: rid ");
            sb.append(Wja3o2vx62.toString(16));
            sb.append(" vs. cert ");
            sb.append(bigInteger);
            sb.append(" issuer: rid '");
            sb.append(oooO0o.HISPj7KHQ7());
            sb.append("' vs. cert '");
            sb.append(x509CertificateHolder == null ? "null" : x509CertificateHolder.getIssuer());
            sb.append("' ");
        }
    }

    /* JADX WARNING: type inference failed for: r7v10, types: [oOOO0O0O.ooooOoOo.cWbN6pumKk, oOOO0O0O.ooooOoOo.R7N8DF4OVS] */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0210 A[Catch:{ NoSuchAlgorithmException -> 0x01da, NoSuchAlgorithmException -> 0x0198, NoSuchAlgorithmException -> 0x0164, CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005f A[Catch:{ NoSuchAlgorithmException -> 0x01da, NoSuchAlgorithmException -> 0x0198, NoSuchAlgorithmException -> 0x0164, CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0072 A[Catch:{ NoSuchAlgorithmException -> 0x01da, NoSuchAlgorithmException -> 0x0198, NoSuchAlgorithmException -> 0x0164, CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0089 A[Catch:{ NoSuchAlgorithmException -> 0x01da, NoSuchAlgorithmException -> 0x0198, NoSuchAlgorithmException -> 0x0164, CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO00o(oOOO0O0O.oO0OoOo0.C7978eyd3OXAZgV r22, oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7 r23, oOOO0O0O.o00O0O.SJowARcXwM r24) {
        /*
            r21 = this;
            r1 = r21
            r0 = r24
            boolean r5 = r0 instanceof oOOO0O0O.oO0OoOo0.C7966BsUTWEAMAI
            if (r5 == 0) goto L_0x022a
            r22.getClass()
            oOOO0O0O.oOOoOOO0.OooO00o r5 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000OOO
            r6 = r22
            oOOO0O0O.oO0OoOo0.Wja3o2vx62 r5 = r6.Wja3o2vx62(r5)
            r7 = 0
            if (r5 == 0) goto L_0x0043
            oOOO0O0O.oOOoOOO0.OooO00o r8 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000ooo0
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r9 = r5.o0000OO0
            r10 = 40
            int r9 = r9.o0OOO0o(r8, r7, r10)
            if (r9 == 0) goto L_0x0043
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r9 = r5.o0000OO0
            int r8 = r9.o0OOO0o(r8, r7, r10)
            short r8 = (short) r8
            r1.HISPj7KHQ7 = r8
            oOOO0O0O.oOOoOOO0.OooO00o r8 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000Oooo
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r9 = r5.o0000OO0
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r8 = r9.o000oOoO(r8)
            boolean r9 = r8 instanceof oOOO0O0O.oOOoOOO0.C9576eyd3OXAZgV
            if (r9 == 0) goto L_0x003e
            oOOO0O0O.oOOoOOO0.eyd3OXAZgV r8 = (oOOO0O0O.oOOoOOO0.C9576eyd3OXAZgV) r8
            boolean r8 = r8.OooOOOo()
            goto L_0x003f
        L_0x003e:
            r8 = 1
        L_0x003f:
            r1.OooO0Oo(r8)
            goto L_0x0057
        L_0x0043:
            int r8 = r22.eyd3OXAZgV()
            if (r8 == 0) goto L_0x0057
            int r8 = r22.eyd3OXAZgV()
            short r8 = (short) r8
            r1.HISPj7KHQ7 = r8
            boolean r8 = r22.OooO0oO()
            r1.OooO0Oo(r8)
        L_0x0057:
            oOOO0O0O.oO0OoOo0.BsUTWEAMAI r0 = (oOOO0O0O.oO0OoOo0.C7966BsUTWEAMAI) r0
            java.security.cert.X509Certificate r8 = r0.Oooo0oo()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            if (r8 == 0) goto L_0x0072
            org.bouncycastle.cert.X509CertificateHolder r9 = new org.bouncycastle.cert.X509CertificateHolder     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            byte[] r10 = r8.getEncoded()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r9.<init>((byte[]) r10)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            goto L_0x0073
        L_0x0069:
            r0 = move-exception
            goto L_0x0218
        L_0x006c:
            r0 = move-exception
            goto L_0x021e
        L_0x006f:
            r0 = move-exception
            goto L_0x0224
        L_0x0072:
            r9 = r7
        L_0x0073:
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r10 = r22.HISPj7KHQ7()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            oOOO0O0O.oOOoOOO0.OooO00o r11 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00O0Oo     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            oOOO0O0O.oOOoOOO0.HISPj7KHQ7 r10 = r10.Oooo000(r11)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            if (r10 != 0) goto L_0x0087
            if (r5 == 0) goto L_0x0087
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r10 = r5.o0000OO0     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            oOOO0O0O.oOOoOOO0.HISPj7KHQ7 r10 = r10.Oooo000(r11)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
        L_0x0087:
            if (r10 == 0) goto L_0x0210
            int r11 = r10.size()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            byte[][] r12 = new byte[r11][]     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r13.<init>()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r15 = 0
            r16 = 0
            r17 = 0
        L_0x0099:
            int r2 = r10.size()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            if (r15 >= r2) goto L_0x0115
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r2 = r10.OoooOoO(r15)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            oOOO0O0O.oOOoOOO0.OooO r2 = (oOOO0O0O.oOOoOOO0.C9558OooO) r2     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            byte[] r2 = r2.OooOOOo()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            oOOO0O0O.ooooO000.eyd3OXAZgV r14 = new oOOO0O0O.ooooO000.eyd3OXAZgV     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r14.<init>(r2)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            oOOO0O0O.ooooO000.OooOOO r14 = r14.o0000OO0     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            java.util.ArrayList r14 = r14.HISPj7KHQ7()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            java.util.Iterator r14 = r14.iterator()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r18 = 0
        L_0x00ba:
            boolean r19 = r14.hasNext()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            if (r19 == 0) goto L_0x0109
            java.lang.Object r19 = r14.next()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r3 = r19
            oOOO0O0O.ooooO000.OooOOO0 r3 = (oOOO0O0O.ooooO000.OooOOO0) r3     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            oOOO0O0O.ooooO000.OooOO0o r4 = r3.HISPj7KHQ7     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            if (r16 != 0) goto L_0x00e7
            boolean r20 = r4.Oooo00O(r9)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            if (r20 == 0) goto L_0x00e7
            java.security.Key r4 = r0.Oooo()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            java.security.PrivateKey r4 = (java.security.PrivateKey) r4     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            oOOO0O0O.ooooOoOo.R7N8DF4OVS r7 = new oOOO0O0O.ooooOoOo.R7N8DF4OVS     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r7.<init>(r4)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            byte[] r3 = r3.HISPj7KHQ7(r7)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r20 = r0
            r7 = r3
            r16 = 1
            goto L_0x010b
        L_0x00e7:
            r20 = r0
            r3 = 1
            int r0 = r18 + 1
            if (r8 == 0) goto L_0x0104
            r3 = 10
            r13.append(r3)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r13.append(r0)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            java.lang.String r3 = ": "
            r13.append(r3)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            boolean r3 = r4 instanceof oOOO0O0O.ooooO000.OooO0o     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            if (r3 == 0) goto L_0x0104
            oOOO0O0O.ooooO000.OooO0o r4 = (oOOO0O0O.ooooO000.OooO0o) r4     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            OooO0oO(r13, r4, r8, r9)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
        L_0x0104:
            r18 = r0
            r0 = r20
            goto L_0x00ba
        L_0x0109:
            r20 = r0
        L_0x010b:
            r12[r15] = r2     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            int r0 = r2.length     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            int r17 = r17 + r0
            r0 = 1
            int r15 = r15 + r0
            r0 = r20
            goto L_0x0099
        L_0x0115:
            if (r16 == 0) goto L_0x01e9
            if (r7 == 0) goto L_0x01e9
            int r0 = r7.length     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r2 = 24
            if (r0 != r2) goto L_0x01e1
            r0 = 4
            byte[] r3 = new byte[r0]     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r4 = 0
            r8 = 20
            java.lang.System.arraycopy(r7, r8, r3, r4, r0)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            oOOO0O0O.oO0OoOo0.HISPj7KHQ7 r0 = new oOOO0O0O.oO0OoOo0.HISPj7KHQ7     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r0.<init>((byte[]) r3)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r0.eyd3OXAZgV()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r1.OooO0OO(r0)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            int r0 = r17 + 20
            byte[] r3 = new byte[r0]     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r4 = 0
            java.lang.System.arraycopy(r7, r4, r3, r4, r8)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r7 = r4
        L_0x013b:
            if (r7 >= r11) goto L_0x0149
            r9 = r12[r7]     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            int r10 = r9.length     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            java.lang.System.arraycopy(r9, r4, r3, r8, r10)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            int r4 = r9.length     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            int r8 = r8 + r4
            r4 = 1
            int r7 = r7 + r4
            r4 = 0
            goto L_0x013b
        L_0x0149:
            r4 = 1
            int r7 = r22.OooO0o()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            java.lang.String r8 = "SHA-1"
            r9 = 4
            if (r7 == r9) goto L_0x016c
            int r7 = r22.OooO0o()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r9 = 5
            if (r7 != r9) goto L_0x015b
            goto L_0x016c
        L_0x015b:
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r8)     // Catch:{ NoSuchAlgorithmException -> 0x0164 }
            byte[] r0 = r0.digest(r3)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            goto L_0x01cb
        L_0x0164:
            r0 = move-exception
            r2 = r0
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r0.<init>(r2)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            throw r0     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
        L_0x016c:
            boolean r7 = r21.SJowARcXwM()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            if (r7 != 0) goto L_0x0188
            int r2 = r17 + 24
            byte[] r7 = new byte[r2]     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            int r2 = java.lang.Math.min(r0, r2)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r9 = 0
            java.lang.System.arraycopy(r3, r9, r7, r9, r2)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r2 = 4
            byte[] r3 = new byte[r2]     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r3 = {-1, -1, -1, -1} // fill-array     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            java.lang.System.arraycopy(r3, r9, r7, r0, r2)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r3 = r7
        L_0x0188:
            int r0 = r22.OooO0o()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r2 = 4
            if (r0 != r2) goto L_0x01a0
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r8)     // Catch:{ NoSuchAlgorithmException -> 0x0198 }
            byte[] r0 = r0.digest(r3)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            goto L_0x01aa
        L_0x0198:
            r0 = move-exception
            r2 = r0
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r0.<init>(r2)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            throw r0     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
        L_0x01a0:
            java.lang.String r0 = "SHA-256"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch:{ NoSuchAlgorithmException -> 0x01da }
            byte[] r0 = r0.digest(r3)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
        L_0x01aa:
            if (r5 == 0) goto L_0x01cb
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r2 = r5.o0000OO0     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            oOOO0O0O.oOOoOOO0.OooO00o r3 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000Oo0     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r2 = r2.o000oOoO(r3)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            oOOO0O0O.oOOoOOO0.OooO00o r2 = (oOOO0O0O.oOOoOOO0.C9559OooO00o) r2     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            oOOO0O0O.oOOoOOO0.OooO00o r3 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o0000OOO     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            boolean r3 = r3.equals(r2)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            if (r3 != 0) goto L_0x01c8
            oOOO0O0O.oOOoOOO0.OooO00o r3 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o0000OOo     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            boolean r2 = r3.equals(r2)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            if (r2 == 0) goto L_0x01c7
            goto L_0x01c8
        L_0x01c7:
            r4 = 0
        L_0x01c8:
            r1.OooO0O0(r4)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
        L_0x01cb:
            short r2 = r1.HISPj7KHQ7     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            int r3 = r2 / 8
            byte[] r3 = new byte[r3]     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r1.Wja3o2vx62 = r3     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            int r2 = r2 / 8
            r4 = 0
            java.lang.System.arraycopy(r0, r4, r3, r4, r2)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            return
        L_0x01da:
            r0 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r2.<init>(r0)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            throw r2     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
        L_0x01e1:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            java.lang.String r2 = "The enveloped data does not contain 24 bytes"
            r0.<init>(r2)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            throw r0     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
        L_0x01e9:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r2.<init>()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            java.lang.String r3 = "The certificate matches none of "
            r2.append(r3)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            int r3 = r10.size()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r2.append(r3)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            java.lang.String r3 = " recipient entries"
            r2.append(r3)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            java.lang.String r3 = r13.toString()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r2.append(r3)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            java.lang.String r2 = r2.toString()     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            r0.<init>(r2)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            throw r0     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
        L_0x0210:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            java.lang.String r2 = "/Recipients entry is missing in encryption dictionary"
            r0.<init>(r2)     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
            throw r0     // Catch:{ CMSException -> 0x006f, KeyStoreException -> 0x006c, CertificateEncodingException -> 0x0069 }
        L_0x0218:
            java.io.IOException r2 = new java.io.IOException
            r2.<init>(r0)
            throw r2
        L_0x021e:
            java.io.IOException r2 = new java.io.IOException
            r2.<init>(r0)
            throw r2
        L_0x0224:
            java.io.IOException r2 = new java.io.IOException
            r2.<init>(r0)
            throw r2
        L_0x022a:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "Provided decryption material is not compatible with the document - did you pass a null keyStore?"
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0OoOo0.C7977cWbN6pumKk.OooO00o(oOOO0O0O.oO0OoOo0.eyd3OXAZgV, oOOO0O0O.oOOoOOO0.HISPj7KHQ7, oOOO0O0O.o00O0O.SJowARcXwM):void");
    }

    public C7977cWbN6pumKk(C7974R7N8DF4OVS r7n8df4ovs) {
        throw null;
    }
}
