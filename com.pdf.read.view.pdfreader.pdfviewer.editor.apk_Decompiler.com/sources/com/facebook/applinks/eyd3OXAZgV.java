package com.facebook.applinks;

import android.net.Uri;
import com.facebook.FacebookRequestError;
import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import com.facebook.bolts.AppLink;
import com.facebook.bolts.TaskCompletionSource;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class eyd3OXAZgV implements GraphRequest.Callback {
    public final /* synthetic */ FacebookAppLinkResolver DxDJysLV5r;
    public final /* synthetic */ TaskCompletionSource HISPj7KHQ7;
    public final /* synthetic */ Map Wja3o2vx62;
    public final /* synthetic */ HashSet eyd3OXAZgV;

    public eyd3OXAZgV(FacebookAppLinkResolver facebookAppLinkResolver, TaskCompletionSource taskCompletionSource, HashMap hashMap, HashSet hashSet) {
        this.DxDJysLV5r = facebookAppLinkResolver;
        this.HISPj7KHQ7 = taskCompletionSource;
        this.Wja3o2vx62 = hashMap;
        this.eyd3OXAZgV = hashSet;
    }

    public final void onCompleted(GraphResponse graphResponse) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                FacebookRequestError error = graphResponse.getError();
                if (error != null) {
                    this.HISPj7KHQ7.setError(error.getException());
                    return;
                }
                JSONObject jSONObject = graphResponse.getJSONObject();
                if (jSONObject == null) {
                    this.HISPj7KHQ7.setResult(this.Wja3o2vx62);
                    return;
                }
                Iterator it2 = this.eyd3OXAZgV.iterator();
                while (it2.hasNext()) {
                    Uri uri = (Uri) it2.next();
                    if (jSONObject.has(uri.toString())) {
                        try {
                            JSONObject jSONObject2 = jSONObject.getJSONObject(uri.toString()).getJSONObject("app_links");
                            JSONArray jSONArray = jSONObject2.getJSONArray("android");
                            int length = jSONArray.length();
                            ArrayList arrayList = new ArrayList(length);
                            for (int i = 0; i < length; i++) {
                                AppLink.Target HISPj7KHQ72 = FacebookAppLinkResolver.HISPj7KHQ7(jSONArray.getJSONObject(i));
                                if (HISPj7KHQ72 != null) {
                                    arrayList.add(HISPj7KHQ72);
                                }
                            }
                            AppLink appLink = new AppLink(uri, arrayList, FacebookAppLinkResolver.Wja3o2vx62(uri, jSONObject2));
                            this.Wja3o2vx62.put(uri, appLink);
                            synchronized (FacebookAppLinkResolver.eyd3OXAZgV(this.DxDJysLV5r)) {
                                FacebookAppLinkResolver.eyd3OXAZgV(this.DxDJysLV5r).put(uri, appLink);
                            }
                        } catch (JSONException unused) {
                        }
                    }
                }
                this.HISPj7KHQ7.setResult(this.Wja3o2vx62);
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }
}
