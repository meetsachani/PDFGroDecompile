package com.bytedance.sdk.component.eV.EM.Eq.Is.vDE;

import com.bytedance.sdk.component.eV.EM.Eq.Is.Eq;
import com.bytedance.sdk.component.eV.ID;

public class vDE implements ID {
    private Eq<String, byte[]> EM;
    private int Eq;
    private long Is = 1048576;
    private int vDE;

    public vDE(int i, int i2) {
        this.Eq = i;
        this.vDE = i2;
        this.EM = new Eq<>(i2);
    }

    public boolean vDE(String str) {
        try {
            return this.EM.Is(str) != null;
        } catch (Throwable unused) {
        }
    }

    public boolean Is(String str, byte[] bArr) {
        if (!(str == null || bArr == null)) {
            try {
                if (((long) bArr.length) > this.Is) {
                    return false;
                }
                this.EM.Is(str, bArr);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public byte[] Is(String str) {
        try {
            return this.EM.Is(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
