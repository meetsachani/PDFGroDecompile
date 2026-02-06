package oOOO0O0O.o0O00Oo;

import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O00Oo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C3636BsUTWEAMAI {
    private final Map<String, C3653eyd3OXAZgV> locks = new HashMap();
    private final C3637DxDJysLV5r writeLockPool = new C3637DxDJysLV5r();

    public final void HISPj7KHQ7(String str) {
        C3653eyd3OXAZgV eyd3oxazgv;
        synchronized (this) {
            try {
                eyd3oxazgv = this.locks.get(str);
                if (eyd3oxazgv == null) {
                    eyd3oxazgv = this.writeLockPool.HISPj7KHQ7();
                    this.locks.put(str, eyd3oxazgv);
                }
                eyd3oxazgv.Wja3o2vx62++;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        eyd3oxazgv.HISPj7KHQ7.lock();
    }

    public final void Wja3o2vx62(String str) {
        C3653eyd3OXAZgV eyd3oxazgv;
        synchronized (this) {
            try {
                C3653eyd3OXAZgV eyd3oxazgv2 = this.locks.get(str);
                C8368OooOo0o.OooOOo0(eyd3oxazgv2, "Argument must not be null");
                eyd3oxazgv = eyd3oxazgv2;
                int i = eyd3oxazgv.Wja3o2vx62;
                if (i >= 1) {
                    int i2 = i - 1;
                    eyd3oxazgv.Wja3o2vx62 = i2;
                    if (i2 == 0) {
                        C3653eyd3OXAZgV remove = this.locks.remove(str);
                        if (remove.equals(eyd3oxazgv)) {
                            this.writeLockPool.Wja3o2vx62(remove);
                        } else {
                            throw new IllegalStateException("Removed the wrong lock, expected to remove: " + eyd3oxazgv + ", but actually removed: " + remove + ", safeKey: " + str);
                        }
                    }
                } else {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + eyd3oxazgv.Wja3o2vx62);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        eyd3oxazgv.HISPj7KHQ7.unlock();
    }
}
