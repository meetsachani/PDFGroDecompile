package com.bytedance.sdk.component.adexpress.Is.Is;

import android.content.ContentValues;
import android.database.Cursor;

public interface vDE {
    int Is(String str, ContentValues contentValues, String str2, String[] strArr);

    int Is(String str, String str2, String[] strArr);

    Cursor Is(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5);

    void Is(String str, ContentValues contentValues);
}
