package com.bytedance.sdk.component.eV.EM.Eq.Is;

import android.content.Context;
import java.io.File;

public class vDE implements com.bytedance.sdk.component.eV.vDE, Cloneable {
    private static volatile com.bytedance.sdk.component.eV.vDE VH;
    private File Da;
    private int EM;
    private int Eq;
    private long Is;
    private boolean bTR;
    private boolean eV;
    private boolean rJU;
    private int vDE;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public vDE(int i, int i2, int i3, long j, File file) {
        this(i, i2, i3, j, i2 != 0, j != 0, file);
    }

    public static com.bytedance.sdk.component.eV.vDE nO() {
        return VH;
    }

    public File Da() {
        return this.Da;
    }

    public int EM() {
        return this.EM;
    }

    public int Eq() {
        return this.Eq;
    }

    public long Is() {
        return this.Is;
    }

    public boolean VH() {
        return true;
    }

    public boolean bTR() {
        return this.rJU;
    }

    public boolean eV() {
        return this.eV;
    }

    public boolean rJU() {
        return this.bTR;
    }

    public int vDE() {
        return this.vDE;
    }

    public vDE(int i, int i2, int i3, long j, boolean z, boolean z2, File file) {
        this.Is = j;
        this.vDE = i;
        this.Eq = i2;
        this.EM = i3;
        this.eV = z;
        this.rJU = z2;
        this.Da = file;
        this.bTR = i3 != 0;
    }

    public static void Is(Context context, com.bytedance.sdk.component.eV.vDE vde) {
        if (vde != null) {
            VH = vde;
        } else {
            VH = Is(new File(context.getCacheDir(), "image"));
        }
    }

    public static com.bytedance.sdk.component.eV.vDE Is(File file) {
        long Is2;
        int Eq2;
        int EM2;
        file.mkdirs();
        if (VH == null) {
            Eq2 = 10;
            EM2 = 14;
            Is2 = 20;
        } else {
            Is2 = VH.Is();
            Eq2 = VH.Eq();
            EM2 = VH.EM();
        }
        return new vDE(0, Eq2, EM2, Is2, file);
    }
}
