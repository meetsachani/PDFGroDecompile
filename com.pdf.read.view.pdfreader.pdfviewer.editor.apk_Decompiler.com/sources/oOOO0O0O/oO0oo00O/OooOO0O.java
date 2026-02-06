package oOOO0O0O.oO0OO00O;

import android.content.Context;
import android.os.StatFs;
import java.io.File;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooOO0O {
    @NotNull
    private static final String CLEVER_CACHE_FOLDER = "clever_cache";
    @NotNull
    public static final OooOO0 Companion = new OooOO0((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String DOWNLOADS_FOLDER = "downloads";
    @NotNull
    private static final String JS_FOLDER = "js";
    private static final long UNKNOWN_SIZE = -1;
    @NotNull
    private static final String VUNGLE_FOLDER = "vungle_cache";
    @NotNull
    private final File cleverCacheDir;
    @NotNull
    private final Context context;
    @NotNull
    private final File downloadsDir;
    @NotNull
    private final File jsDir;
    @NotNull
    private final File vungleDir;

    public OooOO0O(@NotNull Context context2) {
        C8255OooO0o0.OooOOO0(context2, "context");
        this.context = context2;
        File file = new File(context2.getNoBackupFilesDir(), VUNGLE_FOLDER);
        this.vungleDir = file;
        File file2 = new File(file, DOWNLOADS_FOLDER);
        this.downloadsDir = file2;
        File file3 = new File(file, JS_FOLDER);
        this.jsDir = file3;
        File file4 = new File(file, CLEVER_CACHE_FOLDER);
        this.cleverCacheDir = file4;
        for (File file5 : oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(file, file2, file3, file4)) {
            if (!file5.exists()) {
                file5.mkdirs();
            }
        }
    }

    public final long getAvailableBytes(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "path");
        try {
            return new StatFs(str).getAvailableBytes();
        } catch (IllegalArgumentException e) {
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.w("PathProvider", "Failed to get available bytes " + e.getMessage());
            return -1;
        }
    }

    @NotNull
    public final File getCleverCacheDir() {
        if (!this.cleverCacheDir.exists()) {
            this.cleverCacheDir.mkdirs();
        }
        return this.cleverCacheDir;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final File getDownloadDir() {
        if (!this.downloadsDir.exists()) {
            this.downloadsDir.mkdirs();
        }
        return this.downloadsDir;
    }

    @Nullable
    public final File getDownloadsDirForAd(@Nullable String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        File downloadDir = getDownloadDir();
        StringBuilder sb = new StringBuilder();
        sb.append(downloadDir.getPath());
        File file = new File(C2371HISPj7KHQ7.OooO0oO(sb, File.separator, str));
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @NotNull
    public final File getJsAssetDir(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "jsVersion");
        File file = new File(getJsDir(), str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @NotNull
    public final File getJsDir() {
        if (!this.jsDir.exists()) {
            this.jsDir.mkdirs();
        }
        return this.jsDir;
    }

    @NotNull
    public final File getSharedPrefsDir() {
        File noBackupFilesDir = this.context.getNoBackupFilesDir();
        C8255OooO0o0.OooOO0o(noBackupFilesDir, "{\n        context.noBackupFilesDir\n    }");
        return noBackupFilesDir;
    }

    @NotNull
    public final File getUnclosedAdFile(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        return new File(getSharedPrefsDir(), str);
    }

    @NotNull
    public final File getVungleDir() {
        if (!this.vungleDir.exists()) {
            this.vungleDir.mkdirs();
        }
        return this.vungleDir;
    }
}
