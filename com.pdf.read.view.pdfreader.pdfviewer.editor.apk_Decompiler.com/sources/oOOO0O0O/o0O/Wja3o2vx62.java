package oOOO0O0O.o0O;

import android.content.Intent;
import com.facebook.FacebookRequestError;
import com.facebook.GraphResponse;
import com.facebook.gamingservices.cloudgaming.DaemonReceiver;
import com.facebook.gamingservices.cloudgaming.DaemonRequest;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKMessageEnum;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Supplier;
import org.json.JSONException;

public final class Wja3o2vx62 implements Supplier {
    public final /* synthetic */ DaemonRequest HISPj7KHQ7;

    public Wja3o2vx62(DaemonRequest daemonRequest) {
        this.HISPj7KHQ7 = daemonRequest;
    }

    public final Object get() {
        DaemonRequest daemonRequest = this.HISPj7KHQ7;
        String uuid = UUID.randomUUID().toString();
        try {
            daemonRequest.mParameters.put(SDKConstants.REQUEST_ID, uuid);
            Intent intent = new Intent();
            String string = daemonRequest.mParameters.getString("type");
            daemonRequest.mLogger.logPreparingRequest(string, uuid, daemonRequest.mParameters);
            if (!string.equals(SDKMessageEnum.GET_ACCESS_TOKEN.toString()) && !string.equals(SDKMessageEnum.IS_ENV_READY.toString())) {
                String string2 = daemonRequest.mContext.getSharedPreferences(SDKConstants.PREF_DAEMON_PACKAGE_NAME, 0).getString(SDKConstants.PARAM_DAEMON_PACKAGE_NAME, (String) null);
                if (string2 == null) {
                    return DaemonReceiver.eyd3OXAZgV(new FacebookRequestError(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request with a secure connection"), uuid);
                }
                intent.setPackage(string2);
            }
            intent.setAction(SDKConstants.REQUEST_ACTION);
            Iterator<String> keys = daemonRequest.mParameters.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                intent.putExtra(next, daemonRequest.mParameters.getString(next));
            }
            CompletableFuture completableFuture = new CompletableFuture();
            daemonRequest.mRequestStore.put(uuid, completableFuture);
            daemonRequest.mContext.sendBroadcast(intent);
            daemonRequest.mLogger.logSentRequest(string, uuid, daemonRequest.mParameters);
            return (GraphResponse) completableFuture.get();
        } catch (InterruptedException | ExecutionException | JSONException unused) {
            return DaemonReceiver.eyd3OXAZgV(new FacebookRequestError(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request or obtain response"), uuid);
        }
    }
}
