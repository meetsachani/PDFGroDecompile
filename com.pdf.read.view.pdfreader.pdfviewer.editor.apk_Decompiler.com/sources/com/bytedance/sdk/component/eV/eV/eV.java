package com.bytedance.sdk.component.eV.eV;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.eV.Eq.Eq;
import com.bytedance.sdk.component.eV.Eq.vDE.Is;
import com.bytedance.sdk.component.eV.rJU;
import oOOO0O0O.o000ooo0.OooOOO0;

public class eV extends Is {
    private byte[] Is;
    private rJU vDE;

    public eV(byte[] bArr, rJU rju) {
        this.Is = bArr;
        this.vDE = rju;
    }

    public void Is(Eq eq) {
        com.bytedance.sdk.component.eV.Eq.rJU ID = eq.ID();
        Is Is2 = ID.Is(eq);
        try {
            eq.feP();
            Bitmap Is3 = Is2.Is(this.Is);
            if (Is3 != null) {
                eq.Is((VH) new vZ(Is3, this.vDE, false));
                ID.Is(eq.Dv()).Is(eq.nO(), Is3);
                return;
            }
            Is(1002, "decode failed bitmap null", (Throwable) null, eq);
        } catch (Throwable th) {
            Is(1002, OooOOO0.OooO0o0(th, new StringBuilder("decode failed:")), th, eq);
        }
    }

    private void Is(int i, String str, Throwable th, Eq eq) {
        if (this.vDE == null) {
            eq.Is((VH) new PLq());
        } else {
            eq.Is((VH) new Da(i, str, th));
        }
    }

    public String Is() {
        return "decode";
    }
}
