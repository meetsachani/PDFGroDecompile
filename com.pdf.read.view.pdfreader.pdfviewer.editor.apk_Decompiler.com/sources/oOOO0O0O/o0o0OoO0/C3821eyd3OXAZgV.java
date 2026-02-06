package oOOO0O0O.o0O0OoO0;

import com.bykv.vk.openvk.Is.Is.Is.Eq.Eq;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.component.vDE.Is.PLq;
import com.bytedance.sdk.component.vDE.Is.eAq;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O0OOO0.HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.json.JSONObject;

/* renamed from: oOOO0O0O.o0O0OoO0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3821eyd3OXAZgV implements C3819HISPj7KHQ7 {
    private volatile boolean Da = false;
    private File EM;
    /* access modifiers changed from: private */
    public File Eq;
    /* access modifiers changed from: private */
    public volatile long Is = -2147483648L;
    /* access modifiers changed from: private */
    public final Eq PLq;
    /* access modifiers changed from: private */
    public volatile boolean VH = false;
    private volatile int bTR = -100;
    /* access modifiers changed from: private */
    public long eV = 0;
    /* access modifiers changed from: private */
    public RandomAccessFile nO = null;
    private volatile long rJU = -1;
    /* access modifiers changed from: private */
    public final Object vDE = new Object();

    public C3821eyd3OXAZgV(Eq eq) {
        this.PLq = eq;
        try {
            this.Eq = C9591OooOO0o.OoooO0(eq.eV(), eq.uQ());
            File Wja3o2vx62 = C9591OooOO0o.Wja3o2vx62(eq.eV(), eq.uQ());
            this.EM = Wja3o2vx62;
            if (Wja3o2vx62.exists()) {
                this.nO = new RandomAccessFile(this.EM, CampaignEx.JSON_KEY_AD_R);
            } else {
                this.nO = new RandomAccessFile(this.Eq, "rw");
            }
            if (!this.EM.exists()) {
                this.eV = this.Eq.length();
                R7N8DF4OVS();
            }
        } catch (Throwable unused) {
            eq.YWK();
        }
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void HISPj7KHQ7(oOOO0O0O.o0O0OoO0.C3821eyd3OXAZgV r4) {
        /*
            java.lang.Object r0 = r4.vDE
            monitor-enter(r0)
            java.io.File r1 = r4.EM     // Catch:{ all -> 0x0017 }
            boolean r1 = r1.exists()     // Catch:{ all -> 0x0017 }
            if (r1 == 0) goto L_0x0019
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r1 = r4.PLq     // Catch:{ all -> 0x0017 }
            r1.YWK()     // Catch:{ all -> 0x0017 }
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r4 = r4.PLq     // Catch:{ all -> 0x0017 }
            r4.uQ()     // Catch:{ all -> 0x0017 }
            monitor-exit(r0)     // Catch:{ all -> 0x0017 }
            goto L_0x006c
        L_0x0017:
            r4 = move-exception
            goto L_0x006f
        L_0x0019:
            java.io.File r1 = r4.Eq     // Catch:{ all -> 0x002b }
            java.io.File r2 = r4.EM     // Catch:{ all -> 0x002b }
            boolean r1 = r1.renameTo(r2)     // Catch:{ all -> 0x002b }
            if (r1 == 0) goto L_0x0043
            java.io.RandomAccessFile r1 = r4.nO     // Catch:{ all -> 0x002b }
            if (r1 == 0) goto L_0x002d
            r1.close()     // Catch:{ all -> 0x002b }
            goto L_0x002d
        L_0x002b:
            r4 = move-exception
            goto L_0x0068
        L_0x002d:
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch:{ all -> 0x002b }
            java.io.File r2 = r4.EM     // Catch:{ all -> 0x002b }
            java.lang.String r3 = "rw"
            r1.<init>(r2, r3)     // Catch:{ all -> 0x002b }
            r4.nO = r1     // Catch:{ all -> 0x002b }
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r1 = r4.PLq     // Catch:{ all -> 0x002b }
            r1.uQ()     // Catch:{ all -> 0x002b }
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r4 = r4.PLq     // Catch:{ all -> 0x002b }
            r4.YWK()     // Catch:{ all -> 0x002b }
            goto L_0x006b
        L_0x0043:
            java.io.IOException r1 = new java.io.IOException     // Catch:{ all -> 0x002b }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x002b }
            java.lang.String r3 = "Error renaming file "
            r2.<init>(r3)     // Catch:{ all -> 0x002b }
            java.io.File r3 = r4.Eq     // Catch:{ all -> 0x002b }
            r2.append(r3)     // Catch:{ all -> 0x002b }
            java.lang.String r3 = " to "
            r2.append(r3)     // Catch:{ all -> 0x002b }
            java.io.File r4 = r4.EM     // Catch:{ all -> 0x002b }
            r2.append(r4)     // Catch:{ all -> 0x002b }
            java.lang.String r4 = " for completion!"
            r2.append(r4)     // Catch:{ all -> 0x002b }
            java.lang.String r4 = r2.toString()     // Catch:{ all -> 0x002b }
            r1.<init>(r4)     // Catch:{ all -> 0x002b }
            throw r1     // Catch:{ all -> 0x002b }
        L_0x0068:
            r4.getMessage()     // Catch:{ all -> 0x006d }
        L_0x006b:
            monitor-exit(r0)     // Catch:{ all -> 0x0017 }
        L_0x006c:
            return
        L_0x006d:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x0017 }
        L_0x006f:
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0OoO0.C3821eyd3OXAZgV.HISPj7KHQ7(oOOO0O0O.o0O0OoO0.eyd3OXAZgV):void");
    }

    public static void cWbN6pumKk(C3821eyd3OXAZgV eyd3oxazgv, int i, String str) {
        JSONObject Eq2;
        eyd3oxazgv.VH = false;
        eyd3oxazgv.bTR = i;
        eyd3oxazgv.Is = eyd3oxazgv.rJU;
        ySz.vDE("CSJ_MediaDLPlay", "handleFailResponse: ", Integer.valueOf(i), MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, str);
        Eq eq = eyd3oxazgv.PLq;
        if (eq != null && eq.Is() && (Eq2 = eyd3oxazgv.PLq.Eq()) != null) {
            try {
                Eq2.put("error_real_code", i);
                Eq2.put("error_real_msg", str);
            } catch (Throwable th) {
                ySz.Is("CSJ_MediaDLPlay", "handleFailResponse: ", th);
            }
        }
    }

    public final int BsUTWEAMAI(long j, byte[] bArr, int i, int i2) {
        try {
            if (j == this.Is) {
                return -1;
            }
            int i3 = 0;
            int i4 = 0;
            while (!this.Da) {
                synchronized (this.vDE) {
                    if (j < (this.EM.exists() ? this.EM.length() : this.Eq.length())) {
                        this.nO.seek(j);
                        i4 = this.nO.read(bArr, i, i2);
                    } else {
                        i3 += 33;
                        this.vDE.wait(33);
                    }
                }
                if (i4 > 0) {
                    return i4;
                }
                Eq eq = this.PLq;
                if (!(eq == null || !eq.Is() || this.bTR == -100)) {
                    if (!this.VH || this.Is == this.rJU) {
                        throw new IOException();
                    }
                }
                if (i3 >= 20000) {
                    throw new SocketTimeoutException();
                }
            }
            return -1;
        } catch (Throwable th) {
            if (th instanceof IOException) {
                throw th;
            }
            throw new IOException();
        }
    }

    public final void OooO0o() {
        try {
            if (!this.Da) {
                this.nO.close();
            }
            File file = this.Eq;
            if (file != null) {
                file.setLastModified(System.currentTimeMillis());
            }
            File file2 = this.EM;
            if (file2 != null) {
                file2.setLastModified(System.currentTimeMillis());
            }
        } catch (Throwable unused) {
        }
        this.Da = true;
    }

    public final void R7N8DF4OVS() {
        PLq.Is vDE2 = HISPj7KHQ7.HISPj7KHQ7() != null ? HISPj7KHQ7.HISPj7KHQ7().vDE() : new PLq.Is("v_cache");
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        vDE2.Is((long) this.PLq.Dv(), timeUnit).vDE((long) this.PLq.ySz(), timeUnit).Eq((long) this.PLq.feP(), timeUnit);
        PLq Is2 = vDE2.Is();
        this.PLq.uQ();
        Is2.Is(new eAq.Is().Is("RANGE", C2371HISPj7KHQ7.OooO0o(new StringBuilder("bytes="), this.eV, "-")).vDE(this.PLq.YWK()).Is().Is("videoLoadWhenPlaying").Is(9).vDE()).Is(new eyd3OXAZgV(this, 29));
    }

    public final long eyd3OXAZgV() {
        if (this.EM.exists()) {
            this.Is = this.EM.length();
        } else {
            synchronized (this.vDE) {
                int i = 0;
                do {
                    try {
                        if (this.Is == -2147483648L) {
                            i += 15;
                            this.vDE.wait(5);
                        }
                    } catch (InterruptedException unused) {
                        throw new IOException("total length InterruptException");
                    } catch (Throwable th) {
                        throw th;
                    }
                } while (i <= 20000);
                return -1;
            }
        }
        return this.Is;
    }
}
