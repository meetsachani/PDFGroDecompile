package oOOO0O0O.o0O0oo;

import com.facebook.appevents.AppEvent;
import com.facebook.appevents.gps.ara.GpsAraTriggersManager;
import com.facebook.appevents.ondeviceprocessing.OnDeviceProcessingManager;
import com.facebook.appevents.ondeviceprocessing.RemoteServiceWrapper;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0O0oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C3942HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ AppEvent o0000OOO;

    public /* synthetic */ C3942HISPj7KHQ7(String str, AppEvent appEvent, int i) {
        this.o0000OO0 = i;
        this.o0000OO = str;
        this.o0000OOO = appEvent;
    }

    public final void run() {
        AppEvent appEvent = this.o0000OOO;
        String str = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                GpsAraTriggersManager gpsAraTriggersManager = GpsAraTriggersManager.INSTANCE;
                Class<GpsAraTriggersManager> cls = GpsAraTriggersManager.class;
                if (!CrashShieldHandler.isObjectCrashing(cls)) {
                    try {
                        C8255OooO0o0.OooOOO0(str, "$applicationId");
                        C8255OooO0o0.OooOOO0(appEvent, "$event");
                        GpsAraTriggersManager.INSTANCE.registerTrigger(str, appEvent);
                        return;
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, cls);
                        return;
                    }
                } else {
                    return;
                }
            default:
                OnDeviceProcessingManager onDeviceProcessingManager = OnDeviceProcessingManager.INSTANCE;
                Class<OnDeviceProcessingManager> cls2 = OnDeviceProcessingManager.class;
                if (!CrashShieldHandler.isObjectCrashing(cls2)) {
                    try {
                        C8255OooO0o0.OooOOO0(str, "$applicationId");
                        C8255OooO0o0.OooOOO0(appEvent, "$event");
                        RemoteServiceWrapper.sendCustomEvents(str, C8368OooOo0o.Oooo0o0(appEvent));
                        return;
                    } catch (Throwable th2) {
                        CrashShieldHandler.handleThrowable(th2, cls2);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
