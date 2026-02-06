package com.facebook.internal;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import com.facebook.FacebookSdk;
import com.facebook.share.internal.ShareConstants;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FacebookInitProvider extends ContentProvider {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private static final String TAG = "FacebookInitProvider";

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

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
        try {
            Context context = getContext();
            if (context != null) {
                FacebookSdk.sdkInitialize(context);
                return false;
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        } catch (Exception e) {
            Log.i(TAG, "Failed to auto initialize the Facebook SDK", e);
            return false;
        }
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
