package com.bytedance.sdk.component.eV.Eq;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.eV.Eq.Eq;
import com.bytedance.sdk.component.eV.ID;
import com.bytedance.sdk.component.eV.nO;
import com.bytedance.sdk.component.eV.sWS;
import com.bytedance.sdk.component.eV.vZ;
import com.bytedance.sdk.component.utils.YWK;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;

public class vDE implements sWS {
    private volatile rJU Is;

    private vDE() {
    }

    public static sWS Is(Context context, vZ vZVar) {
        vDE vde = new vDE();
        vde.vDE(context, vZVar);
        return vde;
    }

    private void vDE(Context context, vZ vZVar) {
        if (this.Is != null) {
            Log.w("ImageLoader", "already init!");
        }
        if (vZVar == null) {
            vZVar = eV.Is(context);
        }
        this.Is = new rJU(context, vZVar);
    }

    public nO Is(String str) {
        return new Eq.vDE(this.Is).Eq(str);
    }

    public InputStream Is(String str, String str2) {
        if (this.Is != null) {
            if (TextUtils.isEmpty(str2)) {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                str2 = YWK.Is(str);
            }
            Collection<ID> vDE = this.Is.vDE();
            if (vDE != null) {
                for (ID Is2 : vDE) {
                    byte[] bArr = (byte[]) Is2.Is(str2);
                    if (bArr != null) {
                        return new ByteArrayInputStream(bArr);
                    }
                }
            }
            Collection<com.bytedance.sdk.component.eV.Eq> Eq = this.Is.Eq();
            if (Eq != null) {
                for (com.bytedance.sdk.component.eV.Eq Is3 : Eq) {
                    InputStream Is4 = Is3.Is(str2);
                    if (Is4 != null) {
                        return Is4;
                    }
                }
            }
        }
        return null;
    }

    public boolean Is(String str, String str2, String str3) {
        if (this.Is == null || TextUtils.isEmpty(str3)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            str2 = YWK.Is(str);
        }
        com.bytedance.sdk.component.eV.Eq Is2 = this.Is.Is(str3);
        if (Is2 != null) {
            return Is2.vDE(str2);
        }
        return false;
    }
}
