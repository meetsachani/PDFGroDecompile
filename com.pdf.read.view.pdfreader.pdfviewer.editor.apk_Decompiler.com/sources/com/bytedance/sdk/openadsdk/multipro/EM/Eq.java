package com.bytedance.sdk.openadsdk.multipro.EM;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.Is;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.Map;

public class Eq implements Is {
    private Context Is;

    private Context vDE() {
        Context context = this.Is;
        return context == null ? uQ.Is() : context;
    }

    @NonNull
    public String Is() {
        return "t_sp";
    }

    public Cursor Is(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        Map<String, ?> Eq;
        if (!uri.getPath().split(RemoteSettings.FORWARD_SLASH_STRING)[2].equals("get_all") || (Eq = vDE.Eq(vDE(), uri.getQueryParameter("sp_file_name"))) == null) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"cursor_name", "cursor_type", "cursor_value"});
        for (String next : Eq.keySet()) {
            Object[] objArr = new Object[3];
            objArr[0] = next;
            Object obj = Eq.get(next);
            objArr[2] = obj;
            if (obj instanceof Boolean) {
                objArr[1] = "boolean";
            } else if (obj instanceof String) {
                objArr[1] = "string";
            } else if (obj instanceof Integer) {
                objArr[1] = "int";
            } else if (obj instanceof Long) {
                objArr[1] = "long";
            } else if (obj instanceof Float) {
                objArr[1] = "float";
            }
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }

    public String Is(@NonNull Uri uri) {
        String[] split = uri.getPath().split(RemoteSettings.FORWARD_SLASH_STRING);
        String str = split[2];
        String str2 = split[3];
        if (str.equals("contain")) {
            return String.valueOf(vDE.Is(uQ.Is(), uri.getQueryParameter("sp_file_name"), str2));
        }
        return vDE.Is(vDE(), uri.getQueryParameter("sp_file_name"), str2, str);
    }

    public Uri Is(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        if (contentValues == null) {
            return null;
        }
        String str = uri.getPath().split(RemoteSettings.FORWARD_SLASH_STRING)[3];
        Object obj = contentValues.get("value");
        if (obj != null) {
            vDE.Is(vDE(), uri.getQueryParameter("sp_file_name"), str, obj);
        }
        return null;
    }

    public int Is(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        String[] split = uri.getPath().split(RemoteSettings.FORWARD_SLASH_STRING);
        if (split[2].equals("clean")) {
            vDE.vDE(vDE(), uri.getQueryParameter("sp_file_name"));
            return 0;
        }
        String str2 = split[3];
        if (vDE.Is(vDE(), uri.getQueryParameter("sp_file_name"), str2)) {
            vDE.vDE(vDE(), uri.getQueryParameter("sp_file_name"), str2);
        }
        return 0;
    }

    public int Is(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        if (contentValues == null) {
            return 0;
        }
        Is(uri, contentValues);
        return 0;
    }
}
