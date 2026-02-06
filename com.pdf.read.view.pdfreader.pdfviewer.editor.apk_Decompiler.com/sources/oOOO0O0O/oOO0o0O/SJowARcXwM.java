package oOOO0O0O.oOO0O0o;

import java.net.URL;
import java.security.Security;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOO00o0o.C8958HISPj7KHQ7;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.ooooO0oo.C10028Wja3o2vx62;
import oOOO0O0O.ooooO0oo.C10029eyd3OXAZgV;
import oOOO0O0O.ooooO0oo.R7N8DF4OVS;
import org.bouncycastle.crypto.prng.SP800SecureRandom;
import org.bouncycastle.jcajce.provider.drbg.Wja3o2vx62;

public final class SJowARcXwM implements C10028Wja3o2vx62 {
    private final byte[] additionalInput;
    private final int bytesRequired;
    private final SP800SecureRandom drbg;
    /* access modifiers changed from: private */
    public final cWbN6pumKk entropySource;
    private final AtomicInteger samples = new AtomicInteger(0);
    private final AtomicBoolean seedAvailable = new AtomicBoolean(false);

    public SJowARcXwM(DxDJysLV5r dxDJysLV5r, int i) {
        C10029eyd3OXAZgV eyd3oxazgv;
        byte[] bArr = new byte[8];
        C4651Wja3o2vx62.Oooo0o0(System.currentTimeMillis(), bArr, 0);
        this.additionalInput = bArr;
        int i2 = Wja3o2vx62.HISPj7KHQ7;
        if (Security.getProperty("securerandom.source") != null) {
            try {
                eyd3oxazgv = new C8975OooO0o0(new URL(Security.getProperty("securerandom.source")));
            } catch (Exception unused) {
            }
            this.bytesRequired = (i + 7) / 8;
            cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(dxDJysLV5r, this.seedAvailable, eyd3oxazgv);
            this.entropySource = cwbn6pumkk;
            R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(new BsUTWEAMAI(this));
            r7n8df4ovs.DxDJysLV5r(OooO00o.eyd3OXAZgV("Bouncy Castle Hybrid Entropy Source"));
            this.drbg = r7n8df4ovs.Wja3o2vx62(new C8958HISPj7KHQ7(new oOOO0O0O.oOO00o0.OooO00o()), cwbn6pumkk.HISPj7KHQ7(0));
        }
        eyd3oxazgv = Wja3o2vx62.eyd3OXAZgV();
        this.bytesRequired = (i + 7) / 8;
        cWbN6pumKk cwbn6pumkk2 = new cWbN6pumKk(dxDJysLV5r, this.seedAvailable, eyd3oxazgv);
        this.entropySource = cwbn6pumkk2;
        R7N8DF4OVS r7n8df4ovs2 = new R7N8DF4OVS(new BsUTWEAMAI(this));
        r7n8df4ovs2.DxDJysLV5r(OooO00o.eyd3OXAZgV("Bouncy Castle Hybrid Entropy Source"));
        this.drbg = r7n8df4ovs2.Wja3o2vx62(new C8958HISPj7KHQ7(new oOOO0O0O.oOO00o0.OooO00o()), cwbn6pumkk2.HISPj7KHQ7(0));
    }

    public final byte[] Wja3o2vx62() {
        byte[] bArr = new byte[this.bytesRequired];
        if (this.samples.getAndIncrement() > 20) {
            if (this.seedAvailable.getAndSet(false)) {
                this.samples.set(0);
                this.drbg.reseed(this.additionalInput);
            } else {
                this.entropySource.cWbN6pumKk();
            }
        }
        this.drbg.nextBytes(bArr);
        return bArr;
    }

    public final int eyd3OXAZgV() {
        return this.bytesRequired * 8;
    }
}
