package com.facebook.gamingservices;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.AccessToken;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.gamingservices.cloudgaming.CloudGameLoginHandler;
import com.facebook.gamingservices.cloudgaming.DaemonRequest;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKMessageEnum;
import com.facebook.internal.AppCall;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.FacebookDialogBase;
import com.facebook.internal.FragmentWrapper;
import com.facebook.internal.instrument.crashshield.AutoHandleExceptions;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.json.JSONException;
import org.json.JSONObject;

@AutoHandleExceptions
public class FriendFinderDialog extends FacebookDialogBase<Void, Result> {
    private static final int DEFAULT_REQUEST_CODE = CallbackManagerImpl.RequestCodeOffset.GamingFriendFinder.toRequestCode();
    /* access modifiers changed from: private */
    public FacebookCallback mCallback;

    public static class Result {
    }

    public FriendFinderDialog(Activity activity) {
        super(activity, DEFAULT_REQUEST_CODE);
    }

    public final List BsUTWEAMAI() {
        return null;
    }

    public final void OyIbF7L6XB() {
        AccessToken currentAccessToken = AccessToken.getCurrentAccessToken();
        if (currentAccessToken == null || currentAccessToken.isExpired()) {
            throw new FacebookException("Attempted to open GamingServices FriendFinder with an invalid access token");
        }
        String applicationId = currentAccessToken.getApplicationId();
        if (CloudGameLoginHandler.isRunningInCloud()) {
            Activity DxDJysLV5r = DxDJysLV5r();
            OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(this);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("id", applicationId);
                jSONObject.put(SDKConstants.PARAM_DEEP_LINK, "FRIEND_FINDER");
                DaemonRequest.executeAsync((Context) DxDJysLV5r, jSONObject, (DaemonRequest.Callback) oyIbF7L6XB, SDKMessageEnum.OPEN_GAMING_SERVICES_DEEP_LINK);
            } catch (JSONException unused) {
                FacebookCallback facebookCallback = this.mCallback;
                if (facebookCallback != null) {
                    facebookCallback.onError(new FacebookException("Couldn't prepare Friend Finder Dialog"));
                }
            }
        } else {
            cWbN6pumKk(new Intent("android.intent.action.VIEW", Uri.parse(C0810OooO0o.OooO0o("https://fb.gg/me/friendfinder/", applicationId))), getRequestCode());
        }
    }

    public final void R7N8DF4OVS(CallbackManagerImpl callbackManagerImpl, FacebookCallback facebookCallback) {
        this.mCallback = facebookCallback;
        callbackManagerImpl.registerCallback(getRequestCode(), new OooO00o(facebookCallback));
    }

    public final AppCall eyd3OXAZgV() {
        return null;
    }

    public FriendFinderDialog(Fragment fragment) {
        super(new FragmentWrapper(fragment), DEFAULT_REQUEST_CODE);
    }

    public void show() {
        OyIbF7L6XB();
    }

    public FriendFinderDialog(androidx.fragment.app.Fragment fragment) {
        super(new FragmentWrapper(fragment), DEFAULT_REQUEST_CODE);
    }

    public void show(Void voidR) {
        OyIbF7L6XB();
    }
}
