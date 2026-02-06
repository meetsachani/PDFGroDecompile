package com.bytedance.sdk.component.eV.Eq.Is;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.bytedance.sdk.component.eV.vDE;
import java.io.File;

public class Is implements vDE, Cloneable {
    private static volatile vDE rJU;
    private boolean EM;
    private boolean Eq;
    private long Is;
    private File eV;
    private int vDE;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public Is(int i, long j, File file) {
        this(i, j, i != 0, j != 0, file);
    }

    private static long PLq() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }

    public static vDE nO() {
        return rJU;
    }

    public File Da() {
        return this.eV;
    }

    public int EM() {
        return 0;
    }

    public int Eq() {
        return 0;
    }

    public long Is() {
        return this.Is;
    }

    public boolean VH() {
        return true;
    }

    public boolean bTR() {
        return this.EM;
    }

    public boolean eV() {
        return this.Eq;
    }

    public boolean rJU() {
        return false;
    }

    public int vDE() {
        return this.vDE;
    }

    public Is(int i, long j, boolean z, boolean z2, File file) {
        this.Is = j;
        this.vDE = i;
        this.Eq = z;
        this.EM = z2;
        this.eV = file;
    }

    public static void Is(Context context, vDE vde) {
        if (vde != null) {
            rJU = vde;
        } else {
            rJU = Is(new File(context.getCacheDir(), "image"));
        }
    }

    public static vDE Is(File file) {
        long j;
        int i;
        file.mkdirs();
        if (rJU == null) {
            i = Math.min(Long.valueOf(Runtime.getRuntime().maxMemory()).intValue() / 16, 31457280);
            j = Math.min(PLq() / 16, 41943040);
        } else {
            i = Math.min(rJU.vDE() / 2, 31457280);
            j = Math.min(rJU.Is() / 2, 41943040);
        }
        return new Is(Math.max(i, 26214400), Math.max(j, 20971520), file);
    }
}
