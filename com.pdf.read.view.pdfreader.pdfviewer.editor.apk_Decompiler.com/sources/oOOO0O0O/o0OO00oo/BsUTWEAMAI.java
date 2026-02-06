package oOOO0O0O.o0OO00Oo;

import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import com.facebook.AccessToken;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.internal.Utility;
import com.facebook.internal.WorkQueue;
import com.facebook.share.model.ShareVideoContent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Collection;

public final class BsUTWEAMAI {
    public final String BsUTWEAMAI;
    public final String DxDJysLV5r;
    public final Uri HISPj7KHQ7;
    public String OooO00o;
    public InputStream OooO0O0;
    public long OooO0OO;
    public String OooO0Oo = "0";
    public WorkQueue.WorkItem OooO0o;
    public boolean OooO0o0;
    public final Bundle OooO0oO;
    public String OyIbF7L6XB;
    public final AccessToken R7N8DF4OVS = AccessToken.getCurrentAccessToken();
    public final GraphRequest.OnProgressCallback SJowARcXwM;
    public final String Wja3o2vx62;
    public final FacebookCallback cWbN6pumKk;
    public final String eyd3OXAZgV;

    public BsUTWEAMAI(ShareVideoContent shareVideoContent, String str, FacebookCallback facebookCallback, GraphRequest.OnProgressCallback onProgressCallback) {
        this.HISPj7KHQ7 = shareVideoContent.getVideo().getLocalUrl();
        this.Wja3o2vx62 = shareVideoContent.getContentTitle();
        this.eyd3OXAZgV = shareVideoContent.getContentDescription();
        this.DxDJysLV5r = shareVideoContent.getRef();
        this.BsUTWEAMAI = str;
        this.cWbN6pumKk = facebookCallback;
        this.SJowARcXwM = onProgressCallback;
        Bundle parameters = shareVideoContent.getVideo().getParameters();
        this.OooO0oO = parameters;
        if (!Utility.isNullOrEmpty((Collection<?>) shareVideoContent.getPeopleIds())) {
            parameters.putString("tags", TextUtils.join(", ", shareVideoContent.getPeopleIds()));
        }
        if (!Utility.isNullOrEmpty(shareVideoContent.getPlaceId())) {
            parameters.putString("place", shareVideoContent.getPlaceId());
        }
        if (!Utility.isNullOrEmpty(shareVideoContent.getRef())) {
            parameters.putString("ref", shareVideoContent.getRef());
        }
    }

    public static void HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI) {
        Uri uri = bsUTWEAMAI.HISPj7KHQ7;
        try {
            if (Utility.isFileUri(uri)) {
                ParcelFileDescriptor open = ParcelFileDescriptor.open(new File(uri.getPath()), 268435456);
                bsUTWEAMAI.OooO0OO = open.getStatSize();
                bsUTWEAMAI.OooO0O0 = new ParcelFileDescriptor.AutoCloseInputStream(open);
            } else if (Utility.isContentUri(uri)) {
                bsUTWEAMAI.OooO0OO = Utility.getContentSize(uri);
                bsUTWEAMAI.OooO0O0 = FacebookSdk.getApplicationContext().getContentResolver().openInputStream(uri);
            } else {
                throw new FacebookException("Uri must be a content:// or file:// uri");
            }
        } catch (FileNotFoundException e) {
            Utility.closeQuietly(bsUTWEAMAI.OooO0O0);
            throw e;
        }
    }
}
