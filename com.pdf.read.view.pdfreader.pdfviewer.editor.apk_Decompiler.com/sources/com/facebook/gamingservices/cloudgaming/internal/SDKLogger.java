package com.facebook.gamingservices.cloudgaming.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.facebook.FacebookRequestError;
import com.facebook.appevents.InternalAppEventsLogger;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public class SDKLogger {
    private static SDKLogger instance;
    private String appID = null;
    private final InternalAppEventsLogger logger;
    private ConcurrentHashMap<String, String> requestIDToFunctionTypeMap;
    private String sessionID = null;
    private String userID = null;

    public SDKLogger(Context context) {
        this.logger = new InternalAppEventsLogger(context);
        this.requestIDToFunctionTypeMap = new ConcurrentHashMap<>();
    }

    public static synchronized SDKLogger getInstance(Context context) {
        SDKLogger sDKLogger;
        synchronized (SDKLogger.class) {
            try {
                if (instance == null) {
                    instance = new SDKLogger(context);
                }
                sDKLogger = instance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sDKLogger;
    }

    public static void logInternalError(Context context, SDKMessageEnum sDKMessageEnum, Exception exc) {
        getInstance(context).logInternalError(sDKMessageEnum, exc);
    }

    public final Bundle HISPj7KHQ7() {
        Bundle bundle = new Bundle();
        String str = this.appID;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = this.sessionID;
        if (str2 != null) {
            bundle.putString(SDKAnalyticsEvents.PARAMETER_SESSION_ID, str2);
        }
        return bundle;
    }

    public final Bundle Wja3o2vx62(String str) {
        Bundle HISPj7KHQ7 = HISPj7KHQ7();
        if (str != null) {
            String orDefault = this.requestIDToFunctionTypeMap.getOrDefault(str, (Object) null);
            HISPj7KHQ7.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, str);
            if (orDefault != null) {
                HISPj7KHQ7.putString(SDKAnalyticsEvents.PARAMETER_FUNCTION_TYPE, orDefault);
                this.requestIDToFunctionTypeMap.remove(str);
            }
        }
        return HISPj7KHQ7;
    }

    public void logGameLoadComplete() {
        this.logger.logEventImplicitly(SDKAnalyticsEvents.EVENT_GAME_LOAD_COMPLETE, HISPj7KHQ7());
    }

    public void logLoginSuccess() {
        this.logger.logEventImplicitly(SDKAnalyticsEvents.EVENT_LOGIN_SUCCESS, HISPj7KHQ7());
    }

    public void logPreparingRequest(String str, String str2, JSONObject jSONObject) {
        Bundle HISPj7KHQ7 = HISPj7KHQ7();
        HISPj7KHQ7.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, str2);
        HISPj7KHQ7.putString(SDKAnalyticsEvents.PARAMETER_FUNCTION_TYPE, str);
        HISPj7KHQ7.putString("payload", jSONObject.toString());
        this.logger.logEventImplicitly(SDKAnalyticsEvents.EVENT_PREPARING_REQUEST, HISPj7KHQ7);
    }

    public void logSendingErrorResponse(FacebookRequestError facebookRequestError, @Nullable String str) {
        Bundle Wja3o2vx62 = Wja3o2vx62(str);
        Wja3o2vx62.putString("error_code", Integer.toString(facebookRequestError.getErrorCode()));
        Wja3o2vx62.putString("error_type", facebookRequestError.getErrorType());
        Wja3o2vx62.putString("error_message", facebookRequestError.getErrorMessage());
        this.logger.logEventImplicitly(SDKAnalyticsEvents.EVENT_SENDING_ERROR_RESPONSE, Wja3o2vx62);
    }

    public void logSendingSuccessResponse(String str) {
        this.logger.logEventImplicitly(SDKAnalyticsEvents.EVENT_SENDING_SUCCESS_RESPONSE, Wja3o2vx62(str));
    }

    public void logSentRequest(String str, String str2, JSONObject jSONObject) {
        Bundle HISPj7KHQ7 = HISPj7KHQ7();
        HISPj7KHQ7.putString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, str2);
        HISPj7KHQ7.putString(SDKAnalyticsEvents.PARAMETER_FUNCTION_TYPE, str);
        this.requestIDToFunctionTypeMap.put(str2, str);
        HISPj7KHQ7.putString("payload", jSONObject.toString());
        this.logger.logEventImplicitly(SDKAnalyticsEvents.EVENT_SENT_REQUEST, HISPj7KHQ7);
    }

    public void setAppID(String str) {
        this.appID = str;
    }

    public void setSessionID(String str) {
        this.sessionID = str;
    }

    public void setUserID(String str) {
        this.userID = str;
    }

    public void logInternalError(SDKMessageEnum sDKMessageEnum, Exception exc) {
        Bundle HISPj7KHQ7 = HISPj7KHQ7();
        HISPj7KHQ7.putString(SDKAnalyticsEvents.PARAMETER_FUNCTION_TYPE, sDKMessageEnum.toString());
        HISPj7KHQ7.putString("error_type", exc.getClass().getName());
        HISPj7KHQ7.putString("error_message", exc.getMessage());
        this.logger.logEventImplicitly(SDKAnalyticsEvents.EVENT_INTERNAL_ERROR, HISPj7KHQ7);
    }
}
