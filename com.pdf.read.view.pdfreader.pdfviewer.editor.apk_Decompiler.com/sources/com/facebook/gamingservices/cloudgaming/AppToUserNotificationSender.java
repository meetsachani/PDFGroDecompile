package com.facebook.gamingservices.cloudgaming;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.facebook.GraphRequest;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.gamingservices.internal.GamingMediaUploader;
import java.io.File;
import java.io.FileNotFoundException;
import oOOO0O0O.o0O.eyd3OXAZgV;

public abstract class AppToUserNotificationSender {
    public static void scheduleAppToUserNotification(String str, String str2, Bitmap bitmap, int i, @Nullable String str3, GraphRequest.Callback callback) throws FileNotFoundException {
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(str, str2, i, str3, callback);
        Bundle bundle = new Bundle();
        bundle.putString("upload_source", "A2U");
        GamingMediaUploader.uploadToGamingServices(SDKConstants.PARAM_A2U_CAPTION, bitmap, bundle, (GraphRequest.Callback) eyd3oxazgv);
    }

    public static void scheduleAppToUserNotification(String str, String str2, File file, int i, @Nullable String str3, GraphRequest.Callback callback) throws FileNotFoundException {
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(str, str2, i, str3, callback);
        Bundle bundle = new Bundle();
        bundle.putString("upload_source", "A2U");
        GamingMediaUploader.uploadToGamingServices(SDKConstants.PARAM_A2U_CAPTION, file, bundle, (GraphRequest.Callback) eyd3oxazgv);
    }

    public static void scheduleAppToUserNotification(String str, String str2, Uri uri, int i, @Nullable String str3, GraphRequest.Callback callback) throws FileNotFoundException {
        eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(str, str2, i, str3, callback);
        Bundle bundle = new Bundle();
        bundle.putString("upload_source", "A2U");
        GamingMediaUploader.uploadToGamingServices(SDKConstants.PARAM_A2U_CAPTION, uri, bundle, (GraphRequest.Callback) eyd3oxazgv);
    }
}
