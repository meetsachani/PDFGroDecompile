package oOOO0O0O.o00oOOO0;

import android.os.StatFs;
import java.io.File;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oooOO.C8768OooO;
import oOOO0O0O.oO0oooOO.C8787OooOo;

/* renamed from: oOOO0O0O.o00oOOO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C3091HISPj7KHQ7 {
    private eyd3OXAZgV cleanupDispatcher = C8374OooOooO.Wja3o2vx62();
    private C8787OooOo directory;
    private C8768OooO fileSystem = C8768OooO.HISPj7KHQ7;
    private long maxSizeBytes;
    private double maxSizePercent = 0.02d;
    private long maximumMaxSizeBytes = 262144000;
    private long minimumMaxSizeBytes = 10485760;

    public final C3092OooO00o HISPj7KHQ7() {
        long j;
        C8787OooOo oooOo = this.directory;
        if (oooOo != null) {
            if (this.maxSizePercent > 0.0d) {
                try {
                    StatFs statFs = new StatFs(oooOo.SJowARcXwM().getAbsolutePath());
                    j = C6676OooO0o.OoooO0O((long) (this.maxSizePercent * ((double) statFs.getBlockCountLong()) * ((double) statFs.getBlockSizeLong())), this.minimumMaxSizeBytes, this.maximumMaxSizeBytes);
                } catch (Exception unused) {
                    j = this.minimumMaxSizeBytes;
                }
            } else {
                j = this.maxSizeBytes;
            }
            return new C3092OooO00o(j, this.cleanupDispatcher, this.fileSystem, oooOo);
        }
        throw new IllegalStateException("directory == null".toString());
    }

    public final void Wja3o2vx62(File file) {
        String str = C8787OooOo.o0000OO0;
        this.directory = C7678HISPj7KHQ7.DxDJysLV5r(file);
    }
}
