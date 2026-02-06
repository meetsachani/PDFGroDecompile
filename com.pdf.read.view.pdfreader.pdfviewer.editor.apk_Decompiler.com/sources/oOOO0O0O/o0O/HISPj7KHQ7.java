package oOOO0O0O.o0O;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.gamingservices.cloudgaming.DaemonReceiver;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.concurrent.CompletableFuture;
import org.json.JSONException;
import org.json.JSONObject;

public final class HISPj7KHQ7 extends BroadcastReceiver {
    public final void onReceive(Context context, Intent intent) {
        CompletableFuture completableFuture;
        try {
            JSONObject jSONObject = new JSONObject(intent.getStringExtra(SDKConstants.RECEIVER_PAYLOAD));
            String string = jSONObject.getString(SDKConstants.REQUEST_ID);
            if (DaemonReceiver.requestStore.containsKey(string) && (completableFuture = (CompletableFuture) DaemonReceiver.requestStore.remove(string)) != null) {
                completableFuture.complete(DaemonReceiver.Wja3o2vx62(jSONObject, string));
            }
        } catch (JSONException unused) {
        }
    }
}
