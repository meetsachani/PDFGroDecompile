package com.facebook.gamingservices;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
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
import com.facebook.share.model.GameRequestContent;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class GameRequestDialog extends FacebookDialogBase<GameRequestContent, Result> {
    private static final int DEFAULT_REQUEST_CODE = CallbackManagerImpl.RequestCodeOffset.GameRequest.toRequestCode();
    private static final String GAME_REQUEST_DIALOG = "apprequests";
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public FacebookCallback mCallback;

    public static final class Result {
        public String HISPj7KHQ7;
        public ArrayList Wja3o2vx62;

        public String getRequestId() {
            return this.HISPj7KHQ7;
        }

        public List<String> getRequestRecipients() {
            return this.Wja3o2vx62;
        }
    }

    public GameRequestDialog(Activity activity) {
        super(activity, DEFAULT_REQUEST_CODE);
    }

    public static boolean canShow() {
        return true;
    }

    public static void show(Activity activity, GameRequestContent gameRequestContent) {
        new GameRequestDialog(activity).show(gameRequestContent);
    }

    public final List BsUTWEAMAI() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new OooO0o(this));
        arrayList.add(new C3559OooO0o0(this));
        arrayList.add(new C3560OooO0oO(this));
        return arrayList;
    }

    public final void R7N8DF4OVS(CallbackManagerImpl callbackManagerImpl, FacebookCallback facebookCallback) {
        this.mCallback = facebookCallback;
        callbackManagerImpl.registerCallback(getRequestCode(), new OooO0OO(this, facebookCallback == null ? null : new OooO0O0(facebookCallback, facebookCallback)));
    }

    public final AppCall eyd3OXAZgV() {
        return new AppCall(getRequestCode());
    }

    public final void showImpl(Object obj, Object obj2) {
        GameRequestContent gameRequestContent = (GameRequestContent) obj;
        if (CloudGameLoginHandler.isRunningInCloud()) {
            Activity DxDJysLV5r = DxDJysLV5r();
            AccessToken currentAccessToken = AccessToken.getCurrentAccessToken();
            if (currentAccessToken == null || currentAccessToken.isExpired()) {
                throw new FacebookException("Attempted to open GameRequestDialog with an invalid access token");
            }
            C3558OooO0Oo oooO0Oo = new C3558OooO0Oo(this);
            String applicationId = currentAccessToken.getApplicationId();
            String name = gameRequestContent.getActionType() != null ? gameRequestContent.getActionType().name() : null;
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            try {
                jSONObject.put(SDKConstants.PARAM_APP_ID, applicationId);
                jSONObject.put(SDKConstants.PARAM_GAME_REQUESTS_ACTION_TYPE, name);
                jSONObject.put("message", gameRequestContent.getMessage());
                jSONObject.put("cta", gameRequestContent.getCta());
                jSONObject.put("title", gameRequestContent.getTitle());
                jSONObject.put("data", gameRequestContent.getData());
                jSONObject.put(SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, gameRequestContent.getFilters());
                if (gameRequestContent.getRecipients() != null) {
                    for (String put : gameRequestContent.getRecipients()) {
                        jSONArray.put(put);
                    }
                }
                jSONObject.put("to", jSONArray);
                DaemonRequest.executeAsync((Context) DxDJysLV5r, jSONObject, (DaemonRequest.Callback) oooO0Oo, SDKMessageEnum.OPEN_GAME_REQUESTS_DIALOG);
            } catch (JSONException unused) {
                FacebookCallback facebookCallback = this.mCallback;
                if (facebookCallback != null) {
                    facebookCallback.onError(new FacebookException("Couldn't prepare Game Request Dialog"));
                }
            }
        } else {
            super.showImpl(gameRequestContent, obj2);
        }
    }

    public GameRequestDialog(Fragment fragment) {
        super(new FragmentWrapper(fragment), DEFAULT_REQUEST_CODE);
    }

    public static void show(Fragment fragment, GameRequestContent gameRequestContent) {
        new GameRequestDialog(new FragmentWrapper(fragment)).show(gameRequestContent);
    }

    public GameRequestDialog(android.app.Fragment fragment) {
        super(new FragmentWrapper(fragment), DEFAULT_REQUEST_CODE);
    }

    public static void show(android.app.Fragment fragment, GameRequestContent gameRequestContent) {
        new GameRequestDialog(new FragmentWrapper(fragment)).show(gameRequestContent);
    }

    public GameRequestDialog(FragmentWrapper fragmentWrapper) {
        super(fragmentWrapper, DEFAULT_REQUEST_CODE);
    }
}
