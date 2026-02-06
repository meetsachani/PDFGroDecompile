package com.facebook.gamingservices.cloudgaming;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookException;
import com.facebook.GraphResponse;
import com.facebook.Profile;
import com.facebook.gamingservices.GamingPayload;
import com.facebook.gamingservices.cloudgaming.DaemonRequest;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKLogger;
import com.facebook.gamingservices.cloudgaming.internal.SDKMessageEnum;
import java.util.ArrayList;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class CloudGameLoginHandler {
    private static final int DEFAULT_TIMEOUT_IN_SEC = 5;
    private static boolean IS_RUNNING_IN_CLOUD = false;
    private static SDKLogger mLogger;

    public static ArrayList HISPj7KHQ7(String str) {
        ArrayList arrayList = new ArrayList();
        if (!str.isEmpty()) {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.get(i).toString());
            }
        }
        return arrayList;
    }

    public static AccessToken Wja3o2vx62(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        String optString = jSONObject2.optString(SDKConstants.PARAM_ACCESS_TOKEN);
        String optString2 = jSONObject2.optString(SDKConstants.PARAM_ACCESS_TOKEN_SOURCE);
        String optString3 = jSONObject2.optString(SDKConstants.PARAM_APP_ID);
        String optString4 = jSONObject2.optString(SDKConstants.PARAM_DECLINED_PERMISSIONS);
        String optString5 = jSONObject2.optString(SDKConstants.PARAM_EXPIRED_PERMISSIONS);
        String optString6 = jSONObject2.optString(SDKConstants.PARAM_EXPIRATION_TIME);
        String optString7 = jSONObject2.optString(SDKConstants.PARAM_DATA_ACCESS_EXPIRATION_TIME);
        String optString8 = jSONObject2.optString(SDKConstants.PARAM_GRAPH_DOMAIN);
        String optString9 = jSONObject2.optString(SDKConstants.PARAM_LAST_REFRESH_TIME);
        String optString10 = jSONObject2.optString("permissions");
        String optString11 = jSONObject2.optString(SDKConstants.PARAM_USER_ID);
        String optString12 = jSONObject2.optString(SDKConstants.PARAM_SESSION_ID);
        String str = null;
        if (optString.isEmpty() || optString3.isEmpty() || optString11.isEmpty()) {
            return null;
        }
        SDKLogger sDKLogger = mLogger;
        if (sDKLogger != null) {
            sDKLogger.setAppID(optString3);
            mLogger.setUserID(optString11);
            mLogger.setSessionID(optString12);
        }
        ArrayList HISPj7KHQ7 = HISPj7KHQ7(optString10);
        ArrayList HISPj7KHQ72 = HISPj7KHQ7(optString4);
        ArrayList HISPj7KHQ73 = HISPj7KHQ7(optString5);
        AccessTokenSource valueOf = !optString2.isEmpty() ? AccessTokenSource.valueOf(optString2) : null;
        Date date = !optString6.isEmpty() ? new Date(((long) Integer.parseInt(optString6)) * 1000) : null;
        Date date2 = !optString9.isEmpty() ? new Date(((long) Integer.parseInt(optString9)) * 1000) : null;
        Date date3 = !optString7.isEmpty() ? new Date(((long) Integer.parseInt(optString7)) * 1000) : null;
        if (!optString8.isEmpty()) {
            str = optString8;
        }
        AccessToken accessToken = new AccessToken(optString, optString3, optString11, HISPj7KHQ7, HISPj7KHQ72, HISPj7KHQ73, valueOf, date, date2, date3, str);
        AccessToken.setCurrentAccessToken(accessToken);
        return accessToken;
    }

    public static void gameLoadComplete(Context context, DaemonRequest.Callback callback) {
        DaemonRequest.executeAsync(context, (JSONObject) null, callback, SDKMessageEnum.MARK_GAME_LOADED);
    }

    @Nullable
    public static synchronized AccessToken init(Context context) throws FacebookException {
        AccessToken init;
        synchronized (CloudGameLoginHandler.class) {
            init = init(context, 5);
        }
        return init;
    }

    public static boolean isRunningInCloud() {
        return IS_RUNNING_IN_CLOUD;
    }

    @Nullable
    public static synchronized AccessToken init(Context context, int i) throws FacebookException {
        AccessToken Wja3o2vx62;
        synchronized (CloudGameLoginHandler.class) {
            if (i <= 0) {
                i = 5;
            }
            GraphResponse executeAndWait = DaemonRequest.executeAndWait(context, (JSONObject) null, SDKMessageEnum.IS_ENV_READY, i);
            if (executeAndWait == null || executeAndWait.getJSONObject() == null || executeAndWait.getError() != null) {
                throw new FacebookException("Not running in Cloud environment.");
            }
            mLogger = SDKLogger.getInstance(context);
            GraphResponse executeAndWait2 = DaemonRequest.executeAndWait(context, (JSONObject) null, SDKMessageEnum.GET_ACCESS_TOKEN, i);
            if (executeAndWait2 == null || executeAndWait2.getJSONObject() == null) {
                throw new FacebookException("Cannot receive response.");
            } else if (executeAndWait2.getError() == null) {
                String optString = executeAndWait2.getJSONObject().optString(SDKConstants.PARAM_DAEMON_PACKAGE_NAME);
                if (!optString.isEmpty()) {
                    SharedPreferences.Editor edit = context.getSharedPreferences(SDKConstants.PREF_DAEMON_PACKAGE_NAME, 0).edit();
                    edit.putString(SDKConstants.PARAM_DAEMON_PACKAGE_NAME, optString);
                    edit.commit();
                    try {
                        Wja3o2vx62 = Wja3o2vx62(executeAndWait2.getJSONObject());
                        GamingPayload.loadPayloadFromCloudGame(executeAndWait2.getJSONObject().optString("payload"));
                        Profile.fetchProfileForCurrentAccessToken();
                        IS_RUNNING_IN_CLOUD = true;
                        mLogger.logLoginSuccess();
                    } catch (JSONException e) {
                        throw new FacebookException("Cannot properly handle response.", (Throwable) e);
                    }
                } else {
                    throw new FacebookException("Could not establish a secure connection.");
                }
            } else {
                throw new FacebookException(executeAndWait2.getError().getErrorMessage());
            }
        }
        return Wja3o2vx62;
    }
}
