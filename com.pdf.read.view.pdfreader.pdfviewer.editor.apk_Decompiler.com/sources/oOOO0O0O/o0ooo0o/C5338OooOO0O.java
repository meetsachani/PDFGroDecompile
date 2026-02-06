package oOOO0O0O.o0Ooo0O;

import android.content.Context;
import java.io.File;

/* renamed from: oOOO0O0O.o0Ooo0O.OooOO0O  reason: case insensitive filesystem */
public final class C5338OooOO0O {
    private final Context zza;

    public C5338OooOO0O(Context context) {
        this.zza = context;
    }

    public static long Wja3o2vx62(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] listFiles = file.listFiles();
        long j = 0;
        if (listFiles != null) {
            for (File Wja3o2vx62 : listFiles) {
                j += Wja3o2vx62(Wja3o2vx62);
            }
        }
        return j;
    }

    public final long HISPj7KHQ7() {
        return Wja3o2vx62(new File(this.zza.getFilesDir(), "assetpacks"));
    }
}
