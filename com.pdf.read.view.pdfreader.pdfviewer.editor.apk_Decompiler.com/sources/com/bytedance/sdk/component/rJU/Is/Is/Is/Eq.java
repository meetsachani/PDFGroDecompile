package com.bytedance.sdk.component.rJU.Is.Is.Is;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.rJU.Is.EM.Is;
import java.util.List;

public class Eq {
    public static void Is(Context context, String str, ContentValues contentValues) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            try {
                Is.Is(context).Is().Is(str, (String) null, contentValues);
            } catch (Throwable unused) {
            }
        }
    }

    public static void Is(Context context, String str, List<Is> list) {
        if (list != null && !TextUtils.isEmpty(str)) {
            try {
                Is.Is(context).Is().Is(str, (String) null, list);
            } catch (Throwable unused) {
            }
        }
    }

    public static int Is(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Is.Is(context).Is().Is(str, str2, strArr);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int Is(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            try {
                return Is.Is(context).Is().Is(str, contentValues, str2, strArr);
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    public static Cursor Is(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Is.Is(context).Is().Is(str, strArr, str2, strArr2, (String) null, (String) null, str5);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void Is(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Is.Is(context).Is().Is(Uri.decode(str));
            } catch (Throwable unused) {
            }
        }
    }
}
