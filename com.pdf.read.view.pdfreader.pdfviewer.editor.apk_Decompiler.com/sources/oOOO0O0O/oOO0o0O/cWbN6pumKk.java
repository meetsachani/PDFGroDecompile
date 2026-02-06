package oOOO0O0O.oOO0O0o;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.ooooO0oo.C10029eyd3OXAZgV;
import org.bouncycastle.jcajce.provider.drbg.Wja3o2vx62;

public final class cWbN6pumKk implements OyIbF7L6XB {
    private final int byteLength;
    /* access modifiers changed from: private */
    public final AtomicReference entropy = new AtomicReference();
    private final DxDJysLV5r entropyDaemon;
    private final OyIbF7L6XB entropySource;
    /* access modifiers changed from: private */
    public final long pause;
    private final AtomicBoolean scheduled = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public final AtomicBoolean seedAvailable;

    public cWbN6pumKk(DxDJysLV5r dxDJysLV5r, AtomicBoolean atomicBoolean, C10029eyd3OXAZgV eyd3oxazgv) {
        this.entropyDaemon = dxDJysLV5r;
        this.seedAvailable = atomicBoolean;
        this.entropySource = (OyIbF7L6XB) eyd3oxazgv.get(256);
        this.byteLength = 32;
        int i = Wja3o2vx62.HISPj7KHQ7;
        String HISPj7KHQ7 = oOOO0O0O.oOOO00oO.cWbN6pumKk.HISPj7KHQ7("org.bouncycastle.drbg.gather_pause_secs");
        long j = 5000;
        if (HISPj7KHQ7 != null) {
            try {
                j = Long.parseLong(HISPj7KHQ7) * 1000;
            } catch (Exception unused) {
            }
        }
        this.pause = j;
    }

    public final byte[] HISPj7KHQ7(long j) {
        byte[] bArr = (byte[]) this.entropy.getAndSet((Object) null);
        if (bArr == null || bArr.length != this.byteLength) {
            bArr = this.entropySource.HISPj7KHQ7(j);
        } else {
            this.scheduled.set(false);
        }
        cWbN6pumKk();
        return bArr;
    }

    public final byte[] Wja3o2vx62() {
        return HISPj7KHQ7(0);
    }

    public final void cWbN6pumKk() {
        if (!this.scheduled.getAndSet(true)) {
            this.entropyDaemon.HISPj7KHQ7(new R7N8DF4OVS(this, this.entropySource));
        }
    }

    public final int eyd3OXAZgV() {
        return this.byteLength * 8;
    }
}
