package com.facebook;

import android.util.Log;
import com.facebook.AccessTokenManager;
import com.facebook.GraphRequest;
import com.facebook.appevents.AccessTokenAppIdPair;
import com.facebook.appevents.AppEventQueue;
import com.facebook.appevents.FlushStatistics;
import com.facebook.appevents.SessionEventsState;
import com.facebook.internal.Utility;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.login.DeviceAuthDialog;
import com.ironsource.qt;
import java.util.Date;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.json.JSONArray;
import org.json.JSONObject;

public final /* synthetic */ class Wja3o2vx62 implements GraphRequest.Callback {
    public final /* synthetic */ Object BsUTWEAMAI;
    public final /* synthetic */ Object DxDJysLV5r;
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;
    public final /* synthetic */ Object eyd3OXAZgV;

    public /* synthetic */ Wja3o2vx62(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
        this.eyd3OXAZgV = obj2;
        this.DxDJysLV5r = obj3;
        this.BsUTWEAMAI = obj4;
    }

    public final void onCompleted(GraphResponse graphResponse) {
        JSONArray optJSONArray;
        Object obj = this.eyd3OXAZgV;
        Object obj2 = this.Wja3o2vx62;
        Object obj3 = this.BsUTWEAMAI;
        Object obj4 = this.DxDJysLV5r;
        switch (this.HISPj7KHQ7) {
            case 0:
                AccessTokenManager.Companion companion = AccessTokenManager.Companion;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj2;
                C8255OooO0o0.OooOOO0(atomicBoolean, "$permissionsCallSucceeded");
                Set set = (Set) obj;
                C8255OooO0o0.OooOOO0(set, "$permissions");
                Set set2 = (Set) obj4;
                C8255OooO0o0.OooOOO0(set2, "$declinedPermissions");
                Set set3 = (Set) obj3;
                C8255OooO0o0.OooOOO0(set3, "$expiredPermissions");
                C8255OooO0o0.OooOOO0(graphResponse, qt.n);
                JSONObject jsonObject = graphResponse.getJsonObject();
                if (jsonObject != null && (optJSONArray = jsonObject.optJSONArray("data")) != null) {
                    atomicBoolean.set(true);
                    int length = optJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                        if (optJSONObject != null) {
                            String optString = optJSONObject.optString("permission");
                            String optString2 = optJSONObject.optString("status");
                            if (!Utility.isNullOrEmpty(optString) && !Utility.isNullOrEmpty(optString2)) {
                                C8255OooO0o0.OooOO0o(optString2, "status");
                                Locale locale = Locale.US;
                                String OooO0o = OooOOO0.OooO0o(locale, "US", optString2, locale, "this as java.lang.String).toLowerCase(locale)");
                                int hashCode = OooO0o.hashCode();
                                if (hashCode != -1309235419) {
                                    if (hashCode != 280295099) {
                                        if (hashCode == 568196142 && OooO0o.equals("declined")) {
                                            set2.add(optString);
                                        }
                                    } else if (OooO0o.equals("granted")) {
                                        set.add(optString);
                                    }
                                } else if (OooO0o.equals("expired")) {
                                    set3.add(optString);
                                }
                                Log.w(AccessTokenManager.TAG, "Unexpected status: ".concat(OooO0o));
                            }
                        }
                    }
                    return;
                }
                return;
            case 1:
                AccessTokenAppIdPair accessTokenAppIdPair = (AccessTokenAppIdPair) obj2;
                GraphRequest graphRequest = (GraphRequest) obj;
                SessionEventsState sessionEventsState = (SessionEventsState) obj4;
                FlushStatistics flushStatistics = (FlushStatistics) obj3;
                AppEventQueue appEventQueue = AppEventQueue.INSTANCE;
                Class<AppEventQueue> cls = AppEventQueue.class;
                if (!CrashShieldHandler.isObjectCrashing(cls)) {
                    try {
                        C8255OooO0o0.OooOOO0(accessTokenAppIdPair, "$accessTokenAppId");
                        C8255OooO0o0.OooOOO0(graphRequest, "$postRequest");
                        C8255OooO0o0.OooOOO0(sessionEventsState, "$appEvents");
                        C8255OooO0o0.OooOOO0(flushStatistics, "$flushState");
                        C8255OooO0o0.OooOOO0(graphResponse, qt.n);
                        AppEventQueue.handleResponse(accessTokenAppIdPair, graphRequest, graphResponse, sessionEventsState, flushStatistics);
                        return;
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, cls);
                        return;
                    }
                } else {
                    return;
                }
            default:
                DeviceAuthDialog.SJowARcXwM((DeviceAuthDialog) obj2, (String) obj, (Date) obj4, (Date) obj3, graphResponse);
                return;
        }
    }
}
