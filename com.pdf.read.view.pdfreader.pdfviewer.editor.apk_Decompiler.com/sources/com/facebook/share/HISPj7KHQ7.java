package com.facebook.share;

import com.facebook.FacebookCallback;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.internal.Mutable;
import com.facebook.share.internal.ShareInternalUtility;
import java.util.ArrayList;
import org.json.JSONObject;

public final class HISPj7KHQ7 implements GraphRequest.Callback {
    public final /* synthetic */ FacebookCallback DxDJysLV5r;
    public final /* synthetic */ ArrayList HISPj7KHQ7;
    public final /* synthetic */ ArrayList Wja3o2vx62;
    public final /* synthetic */ Mutable eyd3OXAZgV;

    public HISPj7KHQ7(ArrayList arrayList, ArrayList arrayList2, Mutable mutable, FacebookCallback facebookCallback) {
        this.HISPj7KHQ7 = arrayList;
        this.Wja3o2vx62 = arrayList2;
        this.eyd3OXAZgV = mutable;
        this.DxDJysLV5r = facebookCallback;
    }

    public final void onCompleted(GraphResponse graphResponse) {
        JSONObject jSONObject = graphResponse.getJSONObject();
        ArrayList arrayList = this.HISPj7KHQ7;
        if (jSONObject != null) {
            arrayList.add(jSONObject);
        }
        FacebookRequestError error = graphResponse.getError();
        ArrayList arrayList2 = this.Wja3o2vx62;
        if (error != null) {
            arrayList2.add(graphResponse);
        }
        Mutable mutable = this.eyd3OXAZgV;
        mutable.value = Integer.valueOf(((Integer) mutable.value).intValue() - 1);
        if (((Integer) mutable.value).intValue() == 0) {
            boolean isEmpty = arrayList2.isEmpty();
            FacebookCallback facebookCallback = this.DxDJysLV5r;
            if (!isEmpty) {
                ShareInternalUtility.invokeCallbackWithResults(facebookCallback, (String) null, (GraphResponse) arrayList2.get(0));
            } else if (!arrayList.isEmpty()) {
                ShareInternalUtility.invokeCallbackWithResults(facebookCallback, ((JSONObject) arrayList.get(0)).optString("id"), graphResponse);
            }
        }
    }
}
