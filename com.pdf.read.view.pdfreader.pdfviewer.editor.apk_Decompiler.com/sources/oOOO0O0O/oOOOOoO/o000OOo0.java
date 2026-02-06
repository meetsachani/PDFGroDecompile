package oOOO0O0O.oOOOOoo;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import okhttp3.Cache;

public final class o000OOo0 implements C9370OoooOoo {
    private final C9325OooO0o0 additionalSdkStorage;
    private final C9351Oooo0 identityStorage;
    private final C9325OooO0o0 mediaCache;
    private final List<File> registeredFolders;
    private final Cache responseCache;
    private final File zendeskCacheDir;
    private final File zendeskDataDir;

    public o000OOo0(C9351Oooo0 oooo0, C9325OooO0o0 oooO0o0, Cache cache, C9325OooO0o0 oooO0o02, File file, File file2, File file3) {
        this.identityStorage = oooo0;
        this.additionalSdkStorage = oooO0o0;
        this.responseCache = cache;
        this.zendeskCacheDir = file;
        this.zendeskDataDir = file2;
        this.mediaCache = oooO0o02;
        this.registeredFolders = new ArrayList(Arrays.asList(new File[]{file, file2, file3}));
    }

    public static void Wja3o2vx62(File file) {
        if (file != null && file.exists()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null && file.isDirectory()) {
                if (!(listFiles.length == 0)) {
                    for (File Wja3o2vx62 : listFiles) {
                        Wja3o2vx62(Wja3o2vx62);
                    }
                }
            }
            file.delete();
        }
    }

    public final File DxDJysLV5r() {
        File file = this.zendeskDataDir;
        if (file.exists()) {
            C7543eyd3OXAZgV.Wja3o2vx62("SessionStorage", "Created dir %s, success: %s", file.getAbsolutePath(), Boolean.valueOf(file.mkdirs()));
        }
        return file;
    }

    public final void HISPj7KHQ7() {
        ((C9389o00000oO) this.identityStorage).HISPj7KHQ7();
        this.additionalSdkStorage.clear();
        this.mediaCache.clear();
        try {
            this.responseCache.evictAll();
        } catch (IOException unused) {
        }
        for (File Wja3o2vx62 : this.registeredFolders) {
            Wja3o2vx62(Wja3o2vx62);
        }
    }

    public final C9325OooO0o0 eyd3OXAZgV() {
        return this.additionalSdkStorage;
    }
}
