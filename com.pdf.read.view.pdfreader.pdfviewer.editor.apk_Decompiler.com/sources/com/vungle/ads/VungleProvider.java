package com.vungle.ads;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.facebook.share.internal.ShareConstants;
import oOOO0O0O.oO0OO00O.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class VungleProvider extends ContentProvider {
    public int delete(@NotNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return 0;
    }

    @Nullable
    public String getType(@NotNull Uri uri) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return null;
    }

    @Nullable
    public Uri insert(@NotNull Uri uri, @Nullable ContentValues contentValues) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return null;
    }

    public boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            return true;
        }
        DxDJysLV5r.Companion.init(context);
        return true;
    }

    @Nullable
    public Cursor query(@NotNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return null;
    }

    public int update(@NotNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return 0;
    }
}
