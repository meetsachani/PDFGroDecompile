package com.facebook.gamingservices.cloudgaming;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.annotation.Nullable;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKLogger;
import java.net.HttpURLConnection;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public class DaemonReceiver {
    private static SDKLogger mLogger;
    /* access modifiers changed from: private */
    public static ConcurrentHashMap<String, CompletableFuture<GraphResponse>> requestStore;
    @Nullable
    private static DaemonReceiver single_instance;

    public DaemonReceiver(Context context) {
        IntentFilter intentFilter = new IntentFilter(SDKConstants.RECEIVER_INTENT);
        HandlerThread handlerThread = new HandlerThread(SDKConstants.RECEIVER_HANDLER);
        handlerThread.start();
        context.registerReceiver(new BroadcastReceiver(), intentFilter, (String) null, new Handler(handlerThread.getLooper()));
        requestStore = new ConcurrentHashMap<>();
        mLogger = SDKLogger.getInstance(context);
    }

    public static synchronized DaemonReceiver DxDJysLV5r(Context context) {
        DaemonReceiver daemonReceiver;
        synchronized (DaemonReceiver.class) {
            try {
                if (single_instance == null) {
                    single_instance = new DaemonReceiver(context);
                }
                daemonReceiver = single_instance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return daemonReceiver;
    }

    public static GraphResponse Wja3o2vx62(JSONObject jSONObject, String str) {
        if (!jSONObject.isNull("success")) {
            if (jSONObject.optJSONObject("success") != null) {
                mLogger.logSendingSuccessResponse(str);
                return new GraphResponse(new GraphRequest(), (HttpURLConnection) null, "", jSONObject.optJSONObject("success"));
            } else if (jSONObject.optJSONArray("success") == null) {
                return eyd3OXAZgV(new FacebookRequestError(20, "UNSUPPORTED_FORMAT", "The response format is invalid."), str);
            } else {
                mLogger.logSendingSuccessResponse(str);
                return new GraphResponse(new GraphRequest(), (HttpURLConnection) null, "", jSONObject.optJSONArray("success"));
            }
        } else if (jSONObject.isNull("error")) {
            return eyd3OXAZgV(new FacebookRequestError(20, "UNSUPPORTED_FORMAT", "The response format is invalid."), str);
        } else {
            JSONObject optJSONObject = jSONObject.optJSONObject("error");
            return optJSONObject != null ? eyd3OXAZgV(new FacebookRequestError(optJSONObject.optInt("code"), optJSONObject.optString("type"), optJSONObject.optString("message")), str) : eyd3OXAZgV(new FacebookRequestError(20, "UNSUPPORTED_FORMAT", "The response format is invalid."), str);
        }
    }

    public static GraphResponse eyd3OXAZgV(FacebookRequestError facebookRequestError, String str) {
        mLogger.logSendingErrorResponse(facebookRequestError, str);
        return new GraphResponse(new GraphRequest(), (HttpURLConnection) null, facebookRequestError);
    }

    public final synchronized ConcurrentHashMap BsUTWEAMAI() {
        return requestStore;
    }
}
