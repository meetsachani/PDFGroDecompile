package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.CertificateParsingException;
import java.util.Date;
import java.util.Enumeration;
import javax.security.auth.x500.X500Principal;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8850Oooo0o;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oOO00OOO.SJowARcXwM;
import oOOO0O0O.oOO00OOO.cWbN6pumKk;
import oOOO0O0O.oOO0O0OO.BsUTWEAMAI;
import oOOO0O0O.oOO0O0Oo.C8972Wja3o2vx62;
import oOOO0O0O.oOO0OO.Wja3o2vx62;
import oOOO0O0O.oOO0OO0O.eyd3OXAZgV;

class X509CertificateObject extends X509CertificateImpl implements Wja3o2vx62 {
    private Wja3o2vx62 attrCarrier = new BsUTWEAMAI();
    private final Object cacheLock = new Object();
    private volatile int hashValue;
    private volatile boolean hashValueSet;
    private X509CertificateInternal internalCertificateValue;
    private X500Principal issuerValue;
    private PublicKey publicKeyValue;
    private X500Principal subjectValue;
    private long[] validityValues;

    public static class X509CertificateEncodingException extends CertificateEncodingException {
        private final Throwable cause;

        public X509CertificateEncodingException(Throwable th) {
            this.cause = th;
        }

        public Throwable getCause() {
            return this.cause;
        }
    }

    public X509CertificateObject(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM) throws CertificateParsingException {
        super(eyd3oxazgv, sJowARcXwM, createBasicConstraints(sJowARcXwM), createKeyUsage(sJowARcXwM), createSigAlgName(sJowARcXwM), createSigAlgParams(sJowARcXwM));
    }

    private static cWbN6pumKk createBasicConstraints(SJowARcXwM sJowARcXwM) throws CertificateParsingException {
        try {
            byte[] extensionOctets = X509CertificateImpl.getExtensionOctets(sJowARcXwM, "2.5.29.19");
            if (extensionOctets == null) {
                return null;
            }
            return cWbN6pumKk.OooO00o(C8825OooOOO0.OooO0oo(extensionOctets));
        } catch (Exception e) {
            throw new CertificateParsingException("cannot construct BasicConstraints: " + e);
        }
    }

    private static boolean[] createKeyUsage(SJowARcXwM sJowARcXwM) throws CertificateParsingException {
        try {
            byte[] extensionOctets = X509CertificateImpl.getExtensionOctets(sJowARcXwM, "2.5.29.15");
            if (extensionOctets == null) {
                return null;
            }
            C8850Oooo0o OooOOOO = C8850Oooo0o.OooOOOO(C8825OooOOO0.OooO0oo(extensionOctets));
            byte[] OooOO0o = OooOOOO.OooOO0o();
            int length = (OooOO0o.length * 8) - OooOOOO.Wja3o2vx62();
            int i = 9;
            if (length >= 9) {
                i = length;
            }
            boolean[] zArr = new boolean[i];
            for (int i2 = 0; i2 != length; i2++) {
                zArr[i2] = (OooOO0o[i2 / 8] & (128 >>> (i2 % 8))) != 0;
            }
            return zArr;
        } catch (Exception e) {
            throw new CertificateParsingException("cannot construct KeyUsage: " + e);
        }
    }

    private static String createSigAlgName(SJowARcXwM sJowARcXwM) throws CertificateParsingException {
        try {
            return C8972Wja3o2vx62.Wja3o2vx62(sJowARcXwM.o0000OOO);
        } catch (Exception e) {
            throw new CertificateParsingException("cannot construct SigAlgName: " + e);
        }
    }

    private static byte[] createSigAlgParams(SJowARcXwM sJowARcXwM) throws CertificateParsingException {
        try {
            C8877cWbN6pumKk OooO0OO = sJowARcXwM.o0000OOO.OooO0OO();
            if (OooO0OO == null) {
                return null;
            }
            return OooO0OO.BsUTWEAMAI().SJowARcXwM();
        } catch (Exception e) {
            throw new CertificateParsingException("cannot construct SigAlgParams: " + e);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0013, code lost:
        r11 = null;
        r10 = r12.c.SJowARcXwM();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0016, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0017, code lost:
        r10 = null;
        r11 = new org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.X509CertificateEncodingException(r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal getInternalCertificate() {
        /*
            r12 = this;
            java.lang.Object r0 = r12.cacheLock
            monitor-enter(r0)
            org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal r1 = r12.internalCertificateValue     // Catch:{ all -> 0x0009 }
            if (r1 == 0) goto L_0x000b
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return r1
        L_0x0009:
            r1 = move-exception
            goto L_0x0042
        L_0x000b:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            r0 = 0
            oOOO0O0O.oOO00OOO.SJowARcXwM r1 = r12.c     // Catch:{ IOException -> 0x0016 }
            byte[] r1 = r1.SJowARcXwM()     // Catch:{ IOException -> 0x0016 }
            r11 = r0
            r10 = r1
            goto L_0x001e
        L_0x0016:
            r1 = move-exception
            org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject$X509CertificateEncodingException r2 = new org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject$X509CertificateEncodingException
            r2.<init>(r1)
            r10 = r0
            r11 = r2
        L_0x001e:
            org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal r0 = new org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal
            oOOO0O0O.oOO0OO0O.eyd3OXAZgV r4 = r12.bcHelper
            oOOO0O0O.oOO00OOO.SJowARcXwM r5 = r12.c
            oOOO0O0O.oOO00OOO.cWbN6pumKk r6 = r12.basicConstraints
            boolean[] r7 = r12.keyUsage
            java.lang.String r8 = r12.sigAlgName
            byte[] r9 = r12.sigAlgParams
            r3 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r1 = r12.cacheLock
            monitor-enter(r1)
            org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal r2 = r12.internalCertificateValue     // Catch:{ all -> 0x003a }
            if (r2 != 0) goto L_0x003c
            r12.internalCertificateValue = r0     // Catch:{ all -> 0x003a }
            goto L_0x003c
        L_0x003a:
            r0 = move-exception
            goto L_0x0040
        L_0x003c:
            org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal r0 = r12.internalCertificateValue     // Catch:{ all -> 0x003a }
            monitor-exit(r1)     // Catch:{ all -> 0x003a }
            return r0
        L_0x0040:
            monitor-exit(r1)     // Catch:{ all -> 0x003a }
            throw r0
        L_0x0042:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.getInternalCertificate():org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateInternal");
    }

    public void checkValidity(Date date) throws CertificateExpiredException, CertificateNotYetValidException {
        long time = date.getTime();
        long[] validityValues2 = getValidityValues();
        if (time > validityValues2[1]) {
            throw new CertificateExpiredException("certificate expired on " + this.c.o0000OO.o0000OoO.OooO0OO());
        } else if (time < validityValues2[0]) {
            throw new CertificateNotYetValidException("certificate not valid till " + this.c.o0000OO.o0000Oo.OooO0OO());
        }
    }

    public boolean equals(Object obj) {
        X509CertificateInternal internalCertificate;
        C8878eyd3OXAZgV eyd3oxazgv;
        if (obj == this) {
            return true;
        }
        if (obj instanceof X509CertificateObject) {
            X509CertificateObject x509CertificateObject = (X509CertificateObject) obj;
            if (!this.hashValueSet || !x509CertificateObject.hashValueSet) {
                if ((this.internalCertificateValue == null || x509CertificateObject.internalCertificateValue == null) && (eyd3oxazgv = this.c.o0000OOo) != null && !eyd3oxazgv.OooO0oO(x509CertificateObject.c.o0000OOo)) {
                    return false;
                }
            } else if (this.hashValue != x509CertificateObject.hashValue) {
                return false;
            }
            internalCertificate = getInternalCertificate();
            obj = x509CertificateObject.getInternalCertificate();
        } else {
            internalCertificate = getInternalCertificate();
        }
        return internalCertificate.equals(obj);
    }

    public C8877cWbN6pumKk getBagAttribute(C8812OooO oooO) {
        return this.attrCarrier.getBagAttribute(oooO);
    }

    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    public byte[] getEncoded() throws CertificateEncodingException {
        return C3607eyd3OXAZgV.OooO0o(getInternalCertificate().getEncoded());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x000c, code lost:
        r0 = super.getIssuerX500Principal();
        r1 = r3.cacheLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0012, code lost:
        monitor-enter(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0015, code lost:
        if (r3.issuerValue != null) goto L_0x001c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0017, code lost:
        r3.issuerValue = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x001c, code lost:
        r0 = r3.issuerValue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x001e, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x001f, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0021, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.security.auth.x500.X500Principal getIssuerX500Principal() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.cacheLock
            monitor-enter(r0)
            javax.security.auth.x500.X500Principal r1 = r3.issuerValue     // Catch:{ all -> 0x0009 }
            if (r1 == 0) goto L_0x000b
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return r1
        L_0x0009:
            r1 = move-exception
            goto L_0x0022
        L_0x000b:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            javax.security.auth.x500.X500Principal r0 = super.getIssuerX500Principal()
            java.lang.Object r1 = r3.cacheLock
            monitor-enter(r1)
            javax.security.auth.x500.X500Principal r2 = r3.issuerValue     // Catch:{ all -> 0x001a }
            if (r2 != 0) goto L_0x001c
            r3.issuerValue = r0     // Catch:{ all -> 0x001a }
            goto L_0x001c
        L_0x001a:
            r0 = move-exception
            goto L_0x0020
        L_0x001c:
            javax.security.auth.x500.X500Principal r0 = r3.issuerValue     // Catch:{ all -> 0x001a }
            monitor-exit(r1)     // Catch:{ all -> 0x001a }
            return r0
        L_0x0020:
            monitor-exit(r1)     // Catch:{ all -> 0x001a }
            throw r0
        L_0x0022:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.getIssuerX500Principal():javax.security.auth.x500.X500Principal");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x000c, code lost:
        r0 = super.getPublicKey();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0010, code lost:
        if (r0 != null) goto L_0x0014;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0012, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0014, code lost:
        r1 = r3.cacheLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0016, code lost:
        monitor-enter(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0019, code lost:
        if (r3.publicKeyValue != null) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x001b, code lost:
        r3.publicKeyValue = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x001e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0020, code lost:
        r0 = r3.publicKeyValue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0022, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0023, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0025, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.security.PublicKey getPublicKey() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.cacheLock
            monitor-enter(r0)
            java.security.PublicKey r1 = r3.publicKeyValue     // Catch:{ all -> 0x0009 }
            if (r1 == 0) goto L_0x000b
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return r1
        L_0x0009:
            r1 = move-exception
            goto L_0x0026
        L_0x000b:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            java.security.PublicKey r0 = super.getPublicKey()
            if (r0 != 0) goto L_0x0014
            r0 = 0
            return r0
        L_0x0014:
            java.lang.Object r1 = r3.cacheLock
            monitor-enter(r1)
            java.security.PublicKey r2 = r3.publicKeyValue     // Catch:{ all -> 0x001e }
            if (r2 != 0) goto L_0x0020
            r3.publicKeyValue = r0     // Catch:{ all -> 0x001e }
            goto L_0x0020
        L_0x001e:
            r0 = move-exception
            goto L_0x0024
        L_0x0020:
            java.security.PublicKey r0 = r3.publicKeyValue     // Catch:{ all -> 0x001e }
            monitor-exit(r1)     // Catch:{ all -> 0x001e }
            return r0
        L_0x0024:
            monitor-exit(r1)     // Catch:{ all -> 0x001e }
            throw r0
        L_0x0026:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.getPublicKey():java.security.PublicKey");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x000c, code lost:
        r0 = super.getSubjectX500Principal();
        r1 = r3.cacheLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0012, code lost:
        monitor-enter(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0015, code lost:
        if (r3.subjectValue != null) goto L_0x001c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0017, code lost:
        r3.subjectValue = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x001c, code lost:
        r0 = r3.subjectValue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x001e, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x001f, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0021, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public javax.security.auth.x500.X500Principal getSubjectX500Principal() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.cacheLock
            monitor-enter(r0)
            javax.security.auth.x500.X500Principal r1 = r3.subjectValue     // Catch:{ all -> 0x0009 }
            if (r1 == 0) goto L_0x000b
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return r1
        L_0x0009:
            r1 = move-exception
            goto L_0x0022
        L_0x000b:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            javax.security.auth.x500.X500Principal r0 = super.getSubjectX500Principal()
            java.lang.Object r1 = r3.cacheLock
            monitor-enter(r1)
            javax.security.auth.x500.X500Principal r2 = r3.subjectValue     // Catch:{ all -> 0x001a }
            if (r2 != 0) goto L_0x001c
            r3.subjectValue = r0     // Catch:{ all -> 0x001a }
            goto L_0x001c
        L_0x001a:
            r0 = move-exception
            goto L_0x0020
        L_0x001c:
            javax.security.auth.x500.X500Principal r0 = r3.subjectValue     // Catch:{ all -> 0x001a }
            monitor-exit(r1)     // Catch:{ all -> 0x001a }
            return r0
        L_0x0020:
            monitor-exit(r1)     // Catch:{ all -> 0x001a }
            throw r0
        L_0x0022:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.getSubjectX500Principal():javax.security.auth.x500.X500Principal");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x000c, code lost:
        r4 = new long[]{super.getNotBefore().getTime(), super.getNotAfter().getTime()};
        r1 = r6.cacheLock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0027, code lost:
        monitor-enter(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002a, code lost:
        if (r6.validityValues != null) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002c, code lost:
        r6.validityValues = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0031, code lost:
        r0 = r6.validityValues;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0033, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0034, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0036, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long[] getValidityValues() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.cacheLock
            monitor-enter(r0)
            long[] r1 = r6.validityValues     // Catch:{ all -> 0x0009 }
            if (r1 == 0) goto L_0x000b
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return r1
        L_0x0009:
            r1 = move-exception
            goto L_0x0037
        L_0x000b:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            java.util.Date r0 = super.getNotBefore()
            long r0 = r0.getTime()
            java.util.Date r2 = super.getNotAfter()
            long r2 = r2.getTime()
            r4 = 2
            long[] r4 = new long[r4]
            r5 = 0
            r4[r5] = r0
            r0 = 1
            r4[r0] = r2
            java.lang.Object r1 = r6.cacheLock
            monitor-enter(r1)
            long[] r0 = r6.validityValues     // Catch:{ all -> 0x002f }
            if (r0 != 0) goto L_0x0031
            r6.validityValues = r4     // Catch:{ all -> 0x002f }
            goto L_0x0031
        L_0x002f:
            r0 = move-exception
            goto L_0x0035
        L_0x0031:
            long[] r0 = r6.validityValues     // Catch:{ all -> 0x002f }
            monitor-exit(r1)     // Catch:{ all -> 0x002f }
            return r0
        L_0x0035:
            monitor-exit(r1)     // Catch:{ all -> 0x002f }
            throw r0
        L_0x0037:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.X509CertificateObject.getValidityValues():long[]");
    }

    public int hashCode() {
        if (!this.hashValueSet) {
            this.hashValue = getInternalCertificate().hashCode();
            this.hashValueSet = true;
        }
        return this.hashValue;
    }

    public int originalHashCode() {
        try {
            byte[] encoded = getInternalCertificate().getEncoded();
            int i = 0;
            for (int i2 = 1; i2 < encoded.length; i2++) {
                i += encoded[i2] * i2;
            }
            return i;
        } catch (CertificateEncodingException unused) {
            return 0;
        }
    }

    public void setBagAttribute(C8812OooO oooO, C8877cWbN6pumKk cwbn6pumkk) {
        this.attrCarrier.setBagAttribute(oooO, cwbn6pumkk);
    }
}
