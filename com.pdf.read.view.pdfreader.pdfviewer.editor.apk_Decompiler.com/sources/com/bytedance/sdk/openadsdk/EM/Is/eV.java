package com.bytedance.sdk.openadsdk.EM.Is;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.sdk.component.rJU.Is.vDE.vDE.vDE;
import com.bytedance.sdk.openadsdk.multipro.Is;

public class eV implements Is {
    private final vDE Is;

    public eV(vDE vde) {
        this.Is = vde;
    }

    public String Is() {
        vDE vde = this.Is;
        if (vde != null) {
            return vde.Eq();
        }
        return null;
    }

    public String Is(Uri uri) {
        vDE vde = this.Is;
        if (vde != null) {
            return vde.Is(uri);
        }
        return null;
    }

    public Cursor Is(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        vDE vde = this.Is;
        if (vde != null) {
            return vde.Is(uri, strArr, str, strArr2, str2);
        }
        return null;
    }

    public Uri Is(Uri uri, ContentValues contentValues) {
        vDE vde = this.Is;
        if (vde != null) {
            return vde.Is(uri, contentValues);
        }
        return null;
    }

    public int Is(Uri uri, String str, String[] strArr) {
        vDE vde = this.Is;
        if (vde != null) {
            return vde.Is(uri, str, strArr);
        }
        return 0;
    }

    public int Is(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        vDE vde = this.Is;
        if (vde != null) {
            return vde.Is(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
