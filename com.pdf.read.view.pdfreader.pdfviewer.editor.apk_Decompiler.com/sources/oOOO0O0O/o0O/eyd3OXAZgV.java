package oOOO0O0O.o0O;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.HttpMethod;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;

public final class eyd3OXAZgV implements GraphRequest.Callback {
    public final GraphRequest.Callback HISPj7KHQ7;
    private String body;
    @Nullable
    private String payload;
    private int timeInterval;
    private String title;

    public eyd3OXAZgV(String str, String str2, int i, String str3, GraphRequest.Callback callback) {
        this.title = str;
        this.body = str2;
        this.timeInterval = i;
        this.payload = str3;
        this.HISPj7KHQ7 = callback;
    }

    public final void onCompleted(GraphResponse graphResponse) {
        if (graphResponse.getError() == null) {
            String optString = graphResponse.getJSONObject().optString("id");
            AccessToken currentAccessToken = AccessToken.getCurrentAccessToken();
            Bundle bundle = new Bundle();
            bundle.putString("title", this.title);
            bundle.putString("body", this.body);
            bundle.putInt(SDKConstants.PARAM_A2U_TIME_INTERVAL, this.timeInterval);
            String str = this.payload;
            if (str != null) {
                bundle.putString(SDKConstants.PARAM_A2U_PAYLOAD, str);
            }
            bundle.putString(SDKConstants.PARAM_A2U_MEDIA_ID, optString);
            new GraphRequest(currentAccessToken, SDKConstants.PARAM_A2U_GRAPH_PATH, bundle, HttpMethod.POST, this.HISPj7KHQ7).executeAsync();
            return;
        }
        throw new FacebookException(graphResponse.getError().getErrorMessage());
    }
}
