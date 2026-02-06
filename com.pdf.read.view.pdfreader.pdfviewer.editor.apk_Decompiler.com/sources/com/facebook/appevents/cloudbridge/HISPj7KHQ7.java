package com.facebook.appevents.cloudbridge;

import com.facebook.GraphRequest;
import com.facebook.LoggingBehavior;
import com.facebook.internal.Logger;
import com.facebook.internal.Utility;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.dc;
import com.ironsource.ko;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.UninitializedPropertyAccessException;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.json.JSONArray;
import org.json.JSONObject;

public final /* synthetic */ class HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ GraphRequest o0000OO0;

    public /* synthetic */ HISPj7KHQ7(GraphRequest graphRequest) {
        this.o0000OO0 = graphRequest;
    }

    /* JADX WARNING: type inference failed for: r8v3, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    public final void run() {
        AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests = AppEventsConversionsAPITransformerWebRequests.INSTANCE;
        GraphRequest graphRequest = this.o0000OO0;
        C8255OooO0o0.OooOOO0(graphRequest, "$request");
        String graphPath = graphRequest.getGraphPath();
        List<Map<String, Object>> list = null;
        List o0000OO = graphPath != null ? OooOO0.o0000OO(graphPath, new String[]{RemoteSettings.FORWARD_SLASH_STRING}, 0, 6) : null;
        if (o0000OO == null || o0000OO.size() != 2) {
            Logger.Companion.log(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n GraphPathComponents Error when logging: \n%s", graphRequest);
            return;
        }
        try {
            AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests2 = AppEventsConversionsAPITransformerWebRequests.INSTANCE;
            String str = appEventsConversionsAPITransformerWebRequests2.getCredentials$facebook_core_release().getCloudBridgeURL() + "/capi/" + appEventsConversionsAPITransformerWebRequests2.getCredentials$facebook_core_release().getDatasetID() + "/events";
            JSONObject graphObject = graphRequest.getGraphObject();
            if (graphObject != null) {
                LinkedHashMap OooO0o = kotlin.collections.HISPj7KHQ7.OooO0o(Utility.convertJSONObjectToHashMap(graphObject));
                Object tag = graphRequest.getTag();
                C8255OooO0o0.OooOO0O(tag, "null cannot be cast to non-null type kotlin.Any");
                OooO0o.put("custom_events", tag);
                StringBuilder sb = new StringBuilder();
                for (String str2 : OooO0o.keySet()) {
                    sb.append(str2);
                    sb.append(" : ");
                    sb.append(OooO0o.get(str2));
                    sb.append(System.getProperty("line.separator"));
                }
                Logger.Companion.log(LoggingBehavior.APP_EVENTS, "CAPITransformerWebRequests", "\nGraph Request data: \n\n%s \n\n", sb);
                list = AppEventsConversionsAPITransformer.INSTANCE.conversionsAPICompatibleEvent$facebook_core_release(OooO0o);
            }
            if (list != null) {
                AppEventsConversionsAPITransformerWebRequests appEventsConversionsAPITransformerWebRequests3 = AppEventsConversionsAPITransformerWebRequests.INSTANCE;
                appEventsConversionsAPITransformerWebRequests3.appendEvents$facebook_core_release(list);
                int min = Math.min(appEventsConversionsAPITransformerWebRequests3.getTransformedEvents$facebook_core_release().size(), 10);
                List<Map<String, Object>> transformedEvents$facebook_core_release = appEventsConversionsAPITransformerWebRequests3.getTransformedEvents$facebook_core_release();
                ? r7n8df4ovs = new C8301R7N8DF4OVS(0, min - 1, 1);
                C8255OooO0o0.OooOOO0(transformedEvents$facebook_core_release, "<this>");
                List o0000oo0 = r7n8df4ovs.isEmpty() ? EmptyList.INSTANCE : oOOO0O0O.oO0oO0.OooOO0.o0000oo0(transformedEvents$facebook_core_release.subList(r7n8df4ovs.OooO0O0().intValue(), r7n8df4ovs.OooO00o().intValue() + 1));
                appEventsConversionsAPITransformerWebRequests3.getTransformedEvents$facebook_core_release().subList(0, min).clear();
                JSONArray jSONArray = new JSONArray(o0000oo0);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("data", jSONArray);
                linkedHashMap.put("accessKey", appEventsConversionsAPITransformerWebRequests3.getCredentials$facebook_core_release().getAccessKey());
                JSONObject jSONObject = new JSONObject(linkedHashMap);
                Logger.Companion companion = Logger.Companion;
                LoggingBehavior loggingBehavior = LoggingBehavior.APP_EVENTS;
                String jSONObject2 = jSONObject.toString(2);
                C8255OooO0o0.OooOO0o(jSONObject2, "jsonBodyStr.toString(2)");
                companion.log(loggingBehavior, "CAPITransformerWebRequests", "\nTransformed_CAPI_JSON:\nURL: %s\nFROM=========\n%s\n>>>>>>TO>>>>>>\n%s\n=============\n", str, graphRequest, jSONObject2);
                appEventsConversionsAPITransformerWebRequests3.makeHttpRequest$facebook_core_release(str, ko.f4878b, jSONObject.toString(), C8190OooOoO0.eyd3OXAZgV(new Pair(dc.K, dc.L)), 60000, new AppEventsConversionsAPITransformerWebRequests$transformGraphRequestAndSendToCAPIGEndPoint$1$1(o0000oo0));
            }
        } catch (UninitializedPropertyAccessException e) {
            Logger.Companion.log(LoggingBehavior.DEVELOPER_ERRORS, "CAPITransformerWebRequests", "\n Credentials not initialized Error when logging: \n%s", e);
        }
    }
}
