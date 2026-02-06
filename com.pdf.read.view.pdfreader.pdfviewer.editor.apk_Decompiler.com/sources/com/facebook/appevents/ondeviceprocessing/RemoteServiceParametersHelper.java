package com.facebook.appevents.ondeviceprocessing;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.facebook.appevents.AppEvent;
import com.facebook.appevents.eventdeactivation.EventDeactivationManager;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper;
import com.facebook.internal.FetchedAppSettings;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

public final class RemoteServiceParametersHelper {
    @NotNull
    public static final RemoteServiceParametersHelper INSTANCE = new Object();
    private static final String TAG = "RemoteServiceWrapper";

    @Nullable
    public static final Bundle buildEventsBundle(@NotNull RemoteServiceWrapper.EventType eventType, @NotNull String str, @NotNull List<AppEvent> list) {
        Class<RemoteServiceParametersHelper> cls = RemoteServiceParametersHelper.class;
        if (CrashShieldHandler.isObjectCrashing(cls)) {
            return null;
        }
        try {
            C8255OooO0o0.OooOOO0(eventType, "eventType");
            C8255OooO0o0.OooOOO0(str, "applicationId");
            C8255OooO0o0.OooOOO0(list, "appEvents");
            Bundle bundle = new Bundle();
            bundle.putString(NotificationCompat.CATEGORY_EVENT, eventType.toString());
            bundle.putString("app_id", str);
            if (RemoteServiceWrapper.EventType.CUSTOM_APP_EVENTS == eventType) {
                JSONArray HISPj7KHQ7 = INSTANCE.HISPj7KHQ7(str, list);
                if (HISPj7KHQ7.length() == 0) {
                    return null;
                }
                bundle.putString("custom_events", HISPj7KHQ7.toString());
            }
            return bundle;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, cls);
            return null;
        }
    }

    public final JSONArray HISPj7KHQ7(String str, List list) {
        JSONArray jSONArray;
        ArrayList o0000ooO;
        boolean z;
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            jSONArray = new JSONArray();
            o0000ooO = OooOO0.o0000ooO(list);
            EventDeactivationManager.processEvents(o0000ooO);
            z = false;
            if (!CrashShieldHandler.isObjectCrashing(this)) {
                FetchedAppSettings queryAppSettings = FetchedAppSettingsManager.queryAppSettings(str, false);
                if (queryAppSettings != null) {
                    z = queryAppSettings.supportsImplicitLogging();
                }
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
        Iterator it2 = o0000ooO.iterator();
        while (it2.hasNext()) {
            AppEvent appEvent = (AppEvent) it2.next();
            if (!(!appEvent.isImplicit())) {
                if (appEvent.isImplicit() && z) {
                }
            }
            jSONArray.put(appEvent.getJsonObject());
        }
        return jSONArray;
    }
}
