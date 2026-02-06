package com.bytedance.sdk.openadsdk.ID.Is;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bytedance.sdk.component.utils.EM;
import com.bytedance.sdk.component.utils.ySz;

public class vDE {
    private Bitmap EM;
    private byte[] Eq;
    int Is;
    private Bitmap eV;
    private Drawable vDE;

    public vDE(Drawable drawable, int i) {
        this.Eq = null;
        this.EM = null;
        this.eV = null;
        this.vDE = drawable;
        this.Is = i;
    }

    public Drawable EM() {
        return this.vDE;
    }

    public byte[] Eq() {
        try {
            if (this.Eq == null) {
                this.Eq = EM.Is(this.EM);
            }
        } catch (OutOfMemoryError e) {
            ySz.Eq("GifRequestResult", e.getMessage());
        }
        return this.Eq;
    }

    public Bitmap Is() {
        return this.EM;
    }

    public boolean eV() {
        if (this.EM != null || this.vDE != null) {
            return true;
        }
        byte[] bArr = this.Eq;
        return bArr != null && bArr.length > 0;
    }

    public Bitmap vDE() {
        return this.eV;
    }

    public vDE(byte[] bArr, int i) {
        this.vDE = null;
        this.EM = null;
        this.eV = null;
        this.Eq = bArr;
        this.Is = i;
    }

    public vDE(Bitmap bitmap, Bitmap bitmap2, int i) {
        this.vDE = null;
        this.Eq = null;
        this.eV = bitmap2;
        this.EM = bitmap;
        this.Is = i;
    }
}
