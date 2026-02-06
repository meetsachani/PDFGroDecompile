package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public interface Is {
    int Is(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr);

    int Is(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr);

    Cursor Is(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2);

    Uri Is(@NonNull Uri uri, @Nullable ContentValues contentValues);

    @NonNull
    String Is();

    String Is(@NonNull Uri uri);
}
