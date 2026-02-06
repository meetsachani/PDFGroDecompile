package com.facebook.gamingservices.cloudgaming;

import android.content.Context;
import androidx.annotation.Nullable;
import com.facebook.FacebookRequestError;
import com.facebook.GraphResponse;
import com.facebook.gamingservices.cloudgaming.internal.SDKLogger;
import com.facebook.gamingservices.cloudgaming.internal.SDKMessageEnum;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import oOOO0O0O.o0O.Wja3o2vx62;
import org.json.JSONException;
import org.json.JSONObject;

public class DaemonRequest {
    /* access modifiers changed from: private */
    public Callback mCallback;
    /* access modifiers changed from: private */
    public Context mContext;
    /* access modifiers changed from: private */
    public SDKLogger mLogger;
    /* access modifiers changed from: private */
    public JSONObject mParameters;
    /* access modifiers changed from: private */
    public ConcurrentHashMap<String, CompletableFuture<GraphResponse>> mRequestStore;

    public interface Callback {
        void onCompleted(GraphResponse graphResponse);
    }

    public DaemonRequest(Context context, JSONObject jSONObject, Callback callback) {
        this.mContext = context;
        this.mParameters = jSONObject;
        this.mCallback = callback;
        this.mRequestStore = DaemonReceiver.DxDJysLV5r(context).BsUTWEAMAI();
        this.mLogger = SDKLogger.getInstance(context);
    }

    public static GraphResponse executeAndWait(Context context, @Nullable JSONObject jSONObject, SDKMessageEnum sDKMessageEnum) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            try {
                jSONObject2 = new JSONObject().put("type", sDKMessageEnum.toString());
            } catch (InterruptedException | ExecutionException | JSONException unused) {
                return DaemonReceiver.eyd3OXAZgV(new FacebookRequestError(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request or obtain response"), (String) null);
            }
        } else {
            jSONObject2 = jSONObject.put("type", sDKMessageEnum.toString());
        }
        return (GraphResponse) CompletableFuture.supplyAsync(new Wja3o2vx62(new DaemonRequest(context, jSONObject2, (Callback) null))).get();
    }

    public static void executeAsync(Context context, @Nullable JSONObject jSONObject, Callback callback, SDKMessageEnum sDKMessageEnum) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            try {
                jSONObject2 = new JSONObject().put("type", sDKMessageEnum.toString());
            } catch (InterruptedException | ExecutionException | JSONException unused) {
                if (callback != null) {
                    callback.onCompleted(DaemonReceiver.eyd3OXAZgV(new FacebookRequestError(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request or obtain response"), (String) null));
                    return;
                }
                return;
            }
        } else {
            jSONObject2 = jSONObject.put("type", sDKMessageEnum.toString());
        }
        DaemonRequest daemonRequest = new DaemonRequest(context, jSONObject2, callback);
        CompletableFuture.supplyAsync(new Wja3o2vx62(daemonRequest)).thenAccept(new HISPj7KHQ7(daemonRequest));
    }

    public final GraphResponse R7N8DF4OVS(int i) {
        return (GraphResponse) CompletableFuture.supplyAsync(new Wja3o2vx62(this)).get((long) i, TimeUnit.SECONDS);
    }

    public static GraphResponse executeAndWait(Context context, @Nullable JSONObject jSONObject, SDKMessageEnum sDKMessageEnum, int i) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            try {
                jSONObject2 = new JSONObject().put("type", sDKMessageEnum.toString());
            } catch (InterruptedException | ExecutionException | TimeoutException | JSONException unused) {
                return DaemonReceiver.eyd3OXAZgV(new FacebookRequestError(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request or obtain response"), (String) null);
            }
        } else {
            jSONObject2 = jSONObject.put("type", sDKMessageEnum.toString());
        }
        return new DaemonRequest(context, jSONObject2, (Callback) null).R7N8DF4OVS(i);
    }

    public static void executeAsync(Context context, @Nullable JSONObject jSONObject, Callback callback, String str) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            try {
                jSONObject2 = new JSONObject().put("type", str);
            } catch (InterruptedException | ExecutionException | JSONException unused) {
                if (callback != null) {
                    callback.onCompleted(DaemonReceiver.eyd3OXAZgV(new FacebookRequestError(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request or obtain response"), (String) null));
                    return;
                }
                return;
            }
        } else {
            jSONObject2 = jSONObject.put("type", str);
        }
        DaemonRequest daemonRequest = new DaemonRequest(context, jSONObject2, callback);
        CompletableFuture.supplyAsync(new Wja3o2vx62(daemonRequest)).thenAccept(new HISPj7KHQ7(daemonRequest));
    }
}
