package com.bytedance.sdk.openadsdk.multipro.aidl.Is;

import android.content.ContentValues;
import android.net.Uri;
import com.bytedance.sdk.component.rJU.Is.rJU;
import com.bytedance.sdk.openadsdk.core.settings.VH;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.Is.Is;
import com.bytedance.sdk.openadsdk.multipro.eV;
import java.util.Map;

public class rJU extends rJU.Is {
    private static volatile rJU Is;

    public static rJU vDE() {
        if (Is == null) {
            synchronized (rJU.class) {
                try {
                    if (Is == null) {
                        Is = new rJU();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public Map Is(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (!VH.Is()) {
            return null;
        }
        try {
            return Is.Is(eV.Is(uQ.Is()).Is(uri, strArr, str, strArr2, str2));
        } catch (Throwable unused) {
            return null;
        }
    }

    public String Is(Uri uri) {
        if (!VH.Is()) {
            return null;
        }
        return eV.Is(uQ.Is()).Is(uri);
    }

    public String Is(Uri uri, ContentValues contentValues) {
        Uri Is2;
        if (VH.Is() && (Is2 = eV.Is(uQ.Is()).Is(uri, contentValues)) != null) {
            return Is2.toString();
        }
        return null;
    }

    public int Is(Uri uri, String str, String[] strArr) {
        if (!VH.Is()) {
            return 0;
        }
        return eV.Is(uQ.Is()).Is(uri, str, strArr);
    }

    public int Is(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (!VH.Is()) {
            return 0;
        }
        return eV.Is(uQ.Is()).Is(uri, contentValues, str, strArr);
    }
}
