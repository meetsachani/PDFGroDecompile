package org.bouncycastle.jcajce.provider.drbg;

import java.security.AccessController;
import java.security.SecureRandom;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOO0O0o.DxDJysLV5r;
import oOOO0O0O.oOO0O0o.OooO0O0;
import oOOO0O0O.oOO0O0o.SJowARcXwM;
import oOOO0O0O.oOO0O0o.eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.oOOO00oO.cWbN6pumKk;
import oOOO0O0O.ooooO0oo.C10028Wja3o2vx62;
import oOOO0O0O.ooooO0oo.C10029eyd3OXAZgV;
import oOOO0O0O.ooooO0oo.R7N8DF4OVS;
import org.bouncycastle.crypto.prng.SP800SecureRandom;

public abstract class Wja3o2vx62 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String PREFIX = "org.bouncycastle.jcajce.provider.drbg.Wja3o2vx62";
    /* access modifiers changed from: private */
    public static DxDJysLV5r entropyDaemon;
    private static Thread entropyThread;
    private static final String[][] initialEntropySourceNames = {new String[]{"sun.security.provider.Sun", "sun.security.provider.SecureRandom"}, new String[]{"org.apache.harmony.security.provider.crypto.CryptoProvider", "org.apache.harmony.security.provider.crypto.SHA1PRNG_SecureRandomImpl"}, new String[]{"com.android.org.conscrypt.OpenSSLProvider", "com.android.org.conscrypt.OpenSSLRandom"}, new String[]{"org.conscrypt.OpenSSLProvider", "org.conscrypt.OpenSSLRandom"}};

    static {
        entropyDaemon = null;
        entropyThread = null;
        entropyDaemon = new DxDJysLV5r();
        Thread thread = new Thread(entropyDaemon, "BC Entropy Daemon");
        entropyThread = thread;
        thread.setDaemon(true);
        entropyThread.start();
    }

    public static final Object[] DxDJysLV5r() {
        int i = 0;
        while (true) {
            String[][] strArr = initialEntropySourceNames;
            if (i >= strArr.length) {
                return null;
            }
            String[] strArr2 = strArr[i];
            try {
                return new Object[]{Class.forName(strArr2[0]).newInstance(), Class.forName(strArr2[1]).newInstance()};
            } catch (Throwable unused) {
                i++;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.ooooO0oo.eyd3OXAZgV, java.lang.Object] */
    public static SP800SecureRandom HISPj7KHQ7(boolean z) {
        byte[] bArr;
        byte[] bArr2;
        if (cWbN6pumKk.HISPj7KHQ7("org.bouncycastle.drbg.entropysource") != null) {
            C10029eyd3OXAZgV eyd3oxazgv = (C10029eyd3OXAZgV) AccessController.doPrivileged(new eyd3OXAZgV(cWbN6pumKk.HISPj7KHQ7("org.bouncycastle.drbg.entropysource"), 0));
            C10028Wja3o2vx62 wja3o2vx62 = eyd3oxazgv.get(128);
            if (z) {
                byte[] Wja3o2vx62 = wja3o2vx62.Wja3o2vx62();
                byte[] eyd3OXAZgV = OooO00o.eyd3OXAZgV("Default");
                byte[] bArr3 = new byte[8];
                C4651Wja3o2vx62.Oooo0o0(Thread.currentThread().getId(), bArr3, 0);
                byte[] bArr4 = new byte[8];
                C4651Wja3o2vx62.Oooo0o0(System.currentTimeMillis(), bArr4, 0);
                bArr2 = C3607eyd3OXAZgV.OooOOOO(eyd3OXAZgV, Wja3o2vx62, bArr3, bArr4);
            } else {
                byte[] Wja3o2vx622 = wja3o2vx62.Wja3o2vx62();
                byte[] eyd3OXAZgV2 = OooO00o.eyd3OXAZgV("Nonce");
                long id = Thread.currentThread().getId();
                byte[] bArr5 = new byte[8];
                C4651Wja3o2vx62.OooOoo((int) (id & 4294967295L), 0, bArr5);
                C4651Wja3o2vx62.OooOoo((int) (id >>> 32), 4, bArr5);
                long currentTimeMillis = System.currentTimeMillis();
                byte[] bArr6 = new byte[8];
                C4651Wja3o2vx62.OooOoo((int) (4294967295L & currentTimeMillis), 0, bArr6);
                C4651Wja3o2vx62.OooOoo((int) (currentTimeMillis >>> 32), 4, bArr6);
                bArr2 = C3607eyd3OXAZgV.OooOOOO(eyd3OXAZgV2, Wja3o2vx622, bArr5, bArr6);
            }
            R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(eyd3oxazgv);
            r7n8df4ovs.DxDJysLV5r(bArr2);
            return r7n8df4ovs.eyd3OXAZgV(new oOOO0O0O.oOO00o0.OooO00o(), wja3o2vx62.Wja3o2vx62(), z);
        }
        SJowARcXwM sJowARcXwM = new SJowARcXwM(entropyDaemon, 256);
        byte[] Wja3o2vx623 = sJowARcXwM.Wja3o2vx62();
        if (z) {
            byte[] eyd3OXAZgV3 = OooO00o.eyd3OXAZgV("Default");
            byte[] bArr7 = new byte[8];
            C4651Wja3o2vx62.Oooo0o0(Thread.currentThread().getId(), bArr7, 0);
            byte[] bArr8 = new byte[8];
            C4651Wja3o2vx62.Oooo0o0(System.currentTimeMillis(), bArr8, 0);
            bArr = C3607eyd3OXAZgV.OooOOOO(eyd3OXAZgV3, Wja3o2vx623, bArr7, bArr8);
        } else {
            byte[] eyd3OXAZgV4 = OooO00o.eyd3OXAZgV("Nonce");
            long id2 = Thread.currentThread().getId();
            byte[] bArr9 = new byte[8];
            C4651Wja3o2vx62.OooOoo((int) (id2 & 4294967295L), 0, bArr9);
            C4651Wja3o2vx62.OooOoo((int) (id2 >>> 32), 4, bArr9);
            long currentTimeMillis2 = System.currentTimeMillis();
            byte[] bArr10 = new byte[8];
            C4651Wja3o2vx62.OooOoo((int) (4294967295L & currentTimeMillis2), 0, bArr10);
            C4651Wja3o2vx62.OooOoo((int) (currentTimeMillis2 >>> 32), 4, bArr10);
            bArr = C3607eyd3OXAZgV.OooOOOO(eyd3OXAZgV4, Wja3o2vx623, bArr9, bArr10);
        }
        R7N8DF4OVS r7n8df4ovs2 = new R7N8DF4OVS(new Object());
        r7n8df4ovs2.DxDJysLV5r(bArr);
        return r7n8df4ovs2.eyd3OXAZgV(new oOOO0O0O.oOO00o0.OooO00o(), sJowARcXwM.Wja3o2vx62(), z);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, java.security.PrivilegedAction] */
    /* JADX WARNING: type inference failed for: r0v5, types: [java.lang.Object, java.security.PrivilegedAction] */
    public static OooO0O0 eyd3OXAZgV() {
        return ((Boolean) AccessController.doPrivileged(new Object())).booleanValue() ? new OooO0O0((SecureRandom) AccessController.doPrivileged(new Object())) : new OooO0O0(new DRBG$CoreSecureRandom(DxDJysLV5r()));
    }
}
