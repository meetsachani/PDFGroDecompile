package com.facebook.gamingservices.internal;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.GraphRequestAsyncTask;
import com.facebook.HttpMethod;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.AutoHandleExceptions;
import com.facebook.share.internal.ShareConstants;
import java.io.File;
import java.io.FileNotFoundException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@AutoHandleExceptions
public final class GamingMediaUploader {
    @NotNull
    public static final GamingMediaUploader INSTANCE = new Object();
    @NotNull
    private static final String photoUploadEdge = "me/photos";

    @NotNull
    public static final GraphRequestAsyncTask uploadToGamingServices(@Nullable String str, @NotNull Bitmap bitmap, @Nullable Bundle bundle, @Nullable GraphRequest.Callback callback) {
        C8255OooO0o0.OooOOO0(bitmap, "imageBitmap");
        return GraphRequest.Companion.newUploadPhotoRequest(AccessToken.Companion.getCurrentAccessToken(), photoUploadEdge, bitmap, str, bundle, callback).executeAsync();
    }

    @NotNull
    public static final GraphRequestAsyncTask uploadToGamingServices(@Nullable String str, @NotNull File file, @Nullable Bundle bundle, @Nullable GraphRequest.Callback callback) throws FileNotFoundException {
        C8255OooO0o0.OooOOO0(file, "imageFile");
        return GraphRequest.Companion.newUploadPhotoRequest(AccessToken.Companion.getCurrentAccessToken(), photoUploadEdge, file, str, bundle, callback).executeAsync();
    }

    @NotNull
    public static final GraphRequestAsyncTask uploadToGamingServices(@Nullable String str, @NotNull Uri uri, @Nullable Bundle bundle, @Nullable GraphRequest.Callback callback) throws FileNotFoundException {
        C8255OooO0o0.OooOOO0(uri, "imageUri");
        if (Utility.isFileUri(uri) || Utility.isContentUri(uri)) {
            return GraphRequest.Companion.newUploadPhotoRequest(AccessToken.Companion.getCurrentAccessToken(), photoUploadEdge, uri, str, bundle, callback).executeAsync();
        }
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putString("url", uri.toString());
        if (!(str == null || str.length() == 0)) {
            bundle2.putString(ShareConstants.FEED_CAPTION_PARAM, str);
        }
        return new GraphRequest(AccessToken.Companion.getCurrentAccessToken(), photoUploadEdge, bundle2, HttpMethod.POST, callback, (String) null, 32, (C8263OyIbF7L6XB) null).executeAsync();
    }
}
