package oOOO0O0O.o0O00Oo;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import oOOO0O0O.o0O00.BsUTWEAMAI;
import oOOO0O0O.o0O00.DxDJysLV5r;
import oOOO0O0O.o0O00.Wja3o2vx62;
import oOOO0O0O.o0O00OO.cWbN6pumKk;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0O00Oo.SJowARcXwM  reason: case insensitive filesystem */
public final class C3650SJowARcXwM implements C3651Wja3o2vx62 {
    private static final int APP_VERSION = 1;
    private static final String TAG = "DiskLruCacheWrapper";
    private static final int VALUE_COUNT = 1;
    private static C3650SJowARcXwM wrapper;
    private final File directory;
    private BsUTWEAMAI diskLruCache;
    private final long maxSize;
    private final C3639OooO safeKeyGenerator;
    private final C3636BsUTWEAMAI writeLocker = new C3636BsUTWEAMAI();

    public C3650SJowARcXwM(File file, long j) {
        this.directory = file;
        this.maxSize = j;
        this.safeKeyGenerator = new C3639OooO();
    }

    public final synchronized BsUTWEAMAI HISPj7KHQ7() {
        try {
            if (this.diskLruCache == null) {
                this.diskLruCache = BsUTWEAMAI.Oooo000(this.directory, this.maxSize);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.diskLruCache;
    }

    public final void OooOOo0(C4724BsUTWEAMAI bsUTWEAMAI, cWbN6pumKk cwbn6pumkk) {
        Wja3o2vx62 OooOOOo;
        String HISPj7KHQ7 = this.safeKeyGenerator.HISPj7KHQ7(bsUTWEAMAI);
        this.writeLocker.HISPj7KHQ7(HISPj7KHQ7);
        try {
            if (Log.isLoggable(TAG, 2)) {
                Log.v(TAG, "Put: Obtained: " + HISPj7KHQ7 + " for for Key: " + bsUTWEAMAI);
            }
            try {
                BsUTWEAMAI HISPj7KHQ72 = HISPj7KHQ7();
                if (HISPj7KHQ72.OooOo0o(HISPj7KHQ7) == null) {
                    OooOOOo = HISPj7KHQ72.OooOOOo(HISPj7KHQ7);
                    if (OooOOOo != null) {
                        if (cwbn6pumkk.HISPj7KHQ7(OooOOOo.R7N8DF4OVS())) {
                            OooOOOo.BsUTWEAMAI();
                        }
                        OooOOOo.Wja3o2vx62();
                        this.writeLocker.Wja3o2vx62(HISPj7KHQ7);
                        return;
                    }
                    throw new IllegalStateException("Had two simultaneous puts for: ".concat(HISPj7KHQ7));
                }
            } catch (IOException e) {
                if (Log.isLoggable(TAG, 5)) {
                    Log.w(TAG, "Unable to put to disk cache", e);
                }
            } catch (Throwable th) {
                OooOOOo.Wja3o2vx62();
                throw th;
            }
        } finally {
            this.writeLocker.Wja3o2vx62(HISPj7KHQ7);
        }
    }

    public final File OyIbF7L6XB(C4724BsUTWEAMAI bsUTWEAMAI) {
        String HISPj7KHQ7 = this.safeKeyGenerator.HISPj7KHQ7(bsUTWEAMAI);
        if (Log.isLoggable(TAG, 2)) {
            Log.v(TAG, "Get: Obtained: " + HISPj7KHQ7 + " for for Key: " + bsUTWEAMAI);
        }
        try {
            DxDJysLV5r OooOo0o = HISPj7KHQ7().OooOo0o(HISPj7KHQ7);
            if (OooOo0o != null) {
                return OooOo0o.HISPj7KHQ7();
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable(TAG, 5)) {
                return null;
            }
            Log.w(TAG, "Unable to get from disk cache", e);
            return null;
        }
    }
}
