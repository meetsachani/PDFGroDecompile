package com.vungle.ads.internal.task;

import android.content.Context;
import android.os.Bundle;
import com.vungle.ads.ServiceLocator$Companion;
import java.io.File;
import java.io.IOException;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.OooO00o;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OooOo.C8033Wja3o2vx62;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00oO0.C9892HISPj7KHQ7;
import oOOO0O0O.oOo00oO0.C9903SJowARcXwM;
import oOOO0O0O.oOo00oO0.C9904Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

public final class CleanupJob implements C9904Wja3o2vx62 {
    @NotNull
    private static final String AD_ID_KEY = "AD_ID_KEY";
    @NotNull
    public static final C9892HISPj7KHQ7 Companion = new C9892HISPj7KHQ7((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String TAG = "CleanupJob";
    @NotNull
    private final Context context;
    @NotNull
    private final OooOO0O pathProvider;

    public CleanupJob(@NotNull Context context2, @NotNull OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(oooOO0O, "pathProvider");
        this.context = context2;
        this.pathProvider = oooOO0O;
    }

    private final void checkIfSdkUpgraded() {
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        C8218SJowARcXwM HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new CleanupJob$checkIfSdkUpgraded$$inlined$inject$1(this.context));
        int i = m4382checkIfSdkUpgraded$lambda3(HISPj7KHQ7).getInt("VERSION_CODE", -1);
        if (i < 70500) {
            if (i < 70000) {
                dropV6Data();
            }
            if (i < 70100) {
                dropV700Data();
            }
            if (i < 70301) {
                dropV730TempData();
            }
            if (i < 70500) {
                dropV742TpatData();
            }
            m4382checkIfSdkUpgraded$lambda3(HISPj7KHQ7).put("VERSION_CODE", (int) oOOO0O0O.oO0OOOo0.OooOO0O.VERSION_CODE).apply();
        }
    }

    /* renamed from: checkIfSdkUpgraded$lambda-3  reason: not valid java name */
    private static final C8033Wja3o2vx62 m4382checkIfSdkUpgraded$lambda3(C8218SJowARcXwM sJowARcXwM) {
        return (C8033Wja3o2vx62) sJowARcXwM.getValue();
    }

    private final void dropV6Data() {
        OooO.Companion.d(TAG, "CleanupJob: drop old files data");
        File file = new File(this.context.getNoBackupFilesDir(), "vungle_db");
        if (file.exists()) {
            OooO00o.delete(file);
            OooO00o.delete(new File(file.getPath() + "-journal"));
        } else {
            this.context.deleteDatabase("vungle_db");
        }
        String string = this.context.getSharedPreferences("com.vungle.sdk", 0).getString("cache_path", (String) null);
        this.context.deleteSharedPreferences("com.vungle.sdk");
        File noBackupFilesDir = this.context.getNoBackupFilesDir();
        C8255OooO0o0.OooOO0o(noBackupFilesDir, "{\n            context.noBackupFilesDir\n        }");
        OooO00o.delete(new File(noBackupFilesDir, "vungle_settings"));
        if (string != null) {
            OooO00o.delete(new File(string));
        }
    }

    private final void dropV700Data() {
        OooO00o.delete(new File(this.context.getApplicationInfo().dataDir, "vungle"));
    }

    private final void dropV730TempData() {
        try {
            OooO00o.delete(new File(this.pathProvider.getSharedPrefsDir(), "vungleSettings"));
            OooO00o.delete(new File(this.pathProvider.getSharedPrefsDir(), "failedTpatSet"));
        } catch (Exception e) {
            OooO.Companion.e(TAG, "Failed to delete temp data", e);
        }
    }

    private final void dropV742TpatData() {
        File noBackupFilesDir = this.context.getNoBackupFilesDir();
        try {
            OooO00o.delete(new File(noBackupFilesDir, "failedTpats"));
            OooO00o.delete(new File(noBackupFilesDir, "failedGenericTpats"));
        } catch (Exception e) {
            OooO.Companion.e(TAG, "Failed to delete 742 tpat data", e);
        }
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final OooOO0O getPathProvider() {
        return this.pathProvider;
    }

    public int onRunJob(@NotNull Bundle bundle, @NotNull C9903SJowARcXwM sJowARcXwM) {
        File file;
        C8255OooO0o0.OooOOO0(bundle, "bundle");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "jobRunner");
        File downloadDir = this.pathProvider.getDownloadDir();
        String string = bundle.getString(AD_ID_KEY);
        if (string == null || (file = this.pathProvider.getDownloadsDirForAd(string)) == null) {
            file = downloadDir;
        }
        OooO.Companion.d(TAG, "CleanupJob: Current directory snapshot");
        try {
            if (C8255OooO0o0.OooO0o(file, downloadDir)) {
                checkIfSdkUpgraded();
                OooO00o.deleteContents(file);
                return 0;
            }
            OooO00o.delete(file);
            return 0;
        } catch (IOException unused) {
            return 1;
        }
    }
}
