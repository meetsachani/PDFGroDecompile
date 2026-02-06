package com.bytedance.sdk.component.eV.Eq.Is.vDE;

import com.bytedance.sdk.component.eV.ID;

public class Eq implements ID {
    private com.bytedance.sdk.component.eV.Eq.Is.Eq<String, byte[]> Eq;
    private int Is;
    private int vDE;

    public Eq(int i, int i2) {
        this.vDE = i;
        this.Is = i2;
        this.Eq = new com.bytedance.sdk.component.eV.Eq.Is.Eq<String, byte[]>(i) {
            /* renamed from: Is */
            public int vDE(String str, byte[] bArr) {
                if (bArr == null) {
                    return 0;
                }
                return bArr.length;
            }
        };
    }

    public boolean vDE(String str) {
        return this.Eq.Is(str) != null;
    }

    public boolean Is(String str, byte[] bArr) {
        if (str == null || bArr == null) {
            return false;
        }
        this.Eq.Is(str, bArr);
        return true;
    }

    public byte[] Is(String str) {
        return this.Eq.Is(str);
    }
}
