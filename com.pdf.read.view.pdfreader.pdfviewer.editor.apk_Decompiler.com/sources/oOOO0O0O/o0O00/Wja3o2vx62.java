package oOOO0O0O.o0O00;

import java.io.File;
import java.io.IOException;

public final class Wja3o2vx62 {
    public final /* synthetic */ BsUTWEAMAI HISPj7KHQ7;
    private boolean committed;
    /* access modifiers changed from: private */
    public final eyd3OXAZgV entry;
    /* access modifiers changed from: private */
    public final boolean[] written;

    public Wja3o2vx62(BsUTWEAMAI bsUTWEAMAI, eyd3OXAZgV eyd3oxazgv) {
        this.HISPj7KHQ7 = bsUTWEAMAI;
        this.entry = eyd3oxazgv;
        this.written = eyd3oxazgv.readable ? null : new boolean[bsUTWEAMAI.valueCount];
    }

    public final void BsUTWEAMAI() {
        BsUTWEAMAI.OyIbF7L6XB(this.HISPj7KHQ7, this, true);
        this.committed = true;
    }

    public final void HISPj7KHQ7() {
        BsUTWEAMAI.OyIbF7L6XB(this.HISPj7KHQ7, this, false);
    }

    public final File R7N8DF4OVS() {
        File file;
        synchronized (this.HISPj7KHQ7) {
            try {
                if (this.entry.currentEditor == this) {
                    if (!this.entry.readable) {
                        this.written[0] = true;
                    }
                    file = this.entry.Wja3o2vx62[0];
                    this.HISPj7KHQ7.directory.mkdirs();
                } else {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public final void Wja3o2vx62() {
        if (!this.committed) {
            try {
                HISPj7KHQ7();
            } catch (IOException unused) {
            }
        }
    }
}
