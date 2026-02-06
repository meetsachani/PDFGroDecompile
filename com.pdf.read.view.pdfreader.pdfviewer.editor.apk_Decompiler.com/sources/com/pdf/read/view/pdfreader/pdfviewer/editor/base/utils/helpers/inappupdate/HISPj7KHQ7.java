package com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.inappupdate;

import android.content.IntentSender;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.facebook.cWbN6pumKk;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.inappupdate.InAppUpdateConstants;
import oOOO0O0O.o0Ooo00.OooO;
import oOOO0O0O.o0Ooo00.OooO0o;
import oOOO0O0O.o0Ooo0O.C5325BsUTWEAMAI;
import oOOO0O0O.o0Ooo0O.C5327HISPj7KHQ7;
import oOOO0O0O.o0Ooo0O.C5342OooOOOO;
import oOOO0O0O.o0Ooo0O.C5345SJowARcXwM;
import oOOO0O0O.o0Ooo0O.C5346Wja3o2vx62;
import oOOO0O0O.o0OoooO0.C5475HISPj7KHQ7;
import oOOO0O0O.o0OoooO0.C5476Wja3o2vx62;
import oOOO0O0O.o0o000OO.C4762BsUTWEAMAI;
import oOOO0O0O.oO000O.C7195DxDJysLV5r;
import oOOO0O0O.oO000O.C7196HISPj7KHQ7;
import oOOO0O0O.oO000O.C7197Wja3o2vx62;
import oOOO0O0O.oO000O.C7198eyd3OXAZgV;

public final class HISPj7KHQ7 implements LifecycleObserver {
    private static final String LOG_TAG = "InAppUpdateManager";
    private static HISPj7KHQ7 instance;
    private AppCompatActivity activity;
    private C5346Wja3o2vx62 appUpdateManager;
    private C7198eyd3OXAZgV handler;
    private final C7195DxDJysLV5r inAppUpdateStatus;
    private final C5475HISPj7KHQ7 installStateUpdatedListener;
    private InAppUpdateConstants.UpdateMode mode;
    private int requestCode = 64534;
    private boolean resumeUpdates;
    private String snackBarAction = "RESTART";
    private String snackBarMessage = "An update has just been downloaded.";
    private OooO0o snackbar;
    private boolean useCustomNotification;

    /* JADX WARNING: type inference failed for: r2v0, types: [oOOO0O0O.oO000O.DxDJysLV5r, java.lang.Object] */
    public HISPj7KHQ7(AppCompatActivity appCompatActivity, int i) {
        InAppUpdateConstants.UpdateMode updateMode = InAppUpdateConstants.UpdateMode.FLEXIBLE;
        this.mode = updateMode;
        this.resumeUpdates = true;
        this.useCustomNotification = false;
        this.inAppUpdateStatus = new Object();
        C7196HISPj7KHQ7 hISPj7KHQ7 = new C7196HISPj7KHQ7(this);
        this.installStateUpdatedListener = hISPj7KHQ7;
        this.activity = appCompatActivity;
        this.requestCode = i;
        OooO0OO();
        this.appUpdateManager = ((C5342OooOOOO) C5325BsUTWEAMAI.HISPj7KHQ7(this.activity)).HISPj7KHQ7();
        this.activity.getLifecycle().addObserver(this);
        if (this.mode == updateMode) {
            ((C5345SJowARcXwM) this.appUpdateManager).eyd3OXAZgV(hISPj7KHQ7);
        }
        R7N8DF4OVS(false);
    }

    public static HISPj7KHQ7 BsUTWEAMAI(AppCompatActivity appCompatActivity, int i) {
        if (instance == null) {
            instance = new HISPj7KHQ7(appCompatActivity, i);
        }
        return instance;
    }

    public static void DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7, C5476Wja3o2vx62 wja3o2vx62) {
        hISPj7KHQ7.inAppUpdateStatus.cWbN6pumKk(wja3o2vx62);
        C7198eyd3OXAZgV eyd3oxazgv = hISPj7KHQ7.handler;
        if (eyd3oxazgv != null) {
            ((HomeActivity) eyd3oxazgv).OooOooo(hISPj7KHQ7.inAppUpdateStatus);
        }
        if (wja3o2vx62.HISPj7KHQ7() == 11 && !hISPj7KHQ7.useCustomNotification) {
            OooO0o oooO0o = hISPj7KHQ7.snackbar;
            if (oooO0o != null && OooO.eyd3OXAZgV().BsUTWEAMAI(oooO0o.Wja3o2vx62)) {
                OooO0o oooO0o2 = hISPj7KHQ7.snackbar;
                oooO0o2.getClass();
                OooO.eyd3OXAZgV().Wja3o2vx62(3, oooO0o2.Wja3o2vx62);
            }
            OooO0o oooO0o3 = hISPj7KHQ7.snackbar;
            oooO0o3.getClass();
            OooO.eyd3OXAZgV().OooO0OO(oooO0o3.OooO0o(), oooO0o3.Wja3o2vx62);
        }
    }

    public static void Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, C5327HISPj7KHQ7 hISPj7KHQ72) {
        hISPj7KHQ7.inAppUpdateStatus.R7N8DF4OVS(hISPj7KHQ72);
        if (hISPj7KHQ72.Wja3o2vx62() == 11) {
            if (!hISPj7KHQ7.useCustomNotification) {
                OooO0o oooO0o = hISPj7KHQ7.snackbar;
                if (oooO0o != null && OooO.eyd3OXAZgV().BsUTWEAMAI(oooO0o.Wja3o2vx62)) {
                    OooO0o oooO0o2 = hISPj7KHQ7.snackbar;
                    oooO0o2.getClass();
                    OooO.eyd3OXAZgV().Wja3o2vx62(3, oooO0o2.Wja3o2vx62);
                }
                OooO0o oooO0o3 = hISPj7KHQ7.snackbar;
                oooO0o3.getClass();
                OooO.eyd3OXAZgV().OooO0OO(oooO0o3.OooO0o(), oooO0o3.Wja3o2vx62);
            }
            C7198eyd3OXAZgV eyd3oxazgv = hISPj7KHQ7.handler;
            if (eyd3oxazgv != null) {
                ((HomeActivity) eyd3oxazgv).OooOooo(hISPj7KHQ7.inAppUpdateStatus);
            }
            Log.d(LOG_TAG, "checkNewAppVersionState(): resuming flexible update. Code: " + hISPj7KHQ72.eyd3OXAZgV());
        }
        if (hISPj7KHQ72.eyd3OXAZgV() == 3) {
            hISPj7KHQ7.OooO0o(hISPj7KHQ72);
            Log.d(LOG_TAG, "checkNewAppVersionState(): resuming immediate update. Code: " + hISPj7KHQ72.eyd3OXAZgV());
        }
    }

    /* JADX WARNING: type inference failed for: r5v10, types: [java.lang.Object, oOOO0O0O.o0Ooo0O.OooOOO0] */
    /* JADX WARNING: type inference failed for: r5v13, types: [java.lang.Object, oOOO0O0O.o0Ooo0O.OooOOO0] */
    public static void eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7, boolean z, C5327HISPj7KHQ7 hISPj7KHQ72) {
        hISPj7KHQ7.inAppUpdateStatus.R7N8DF4OVS(hISPj7KHQ72);
        if (z) {
            if (hISPj7KHQ72.eyd3OXAZgV() == 2) {
                if (hISPj7KHQ7.mode == InAppUpdateConstants.UpdateMode.FLEXIBLE) {
                    ? obj = new Object();
                    obj.eyd3OXAZgV(0);
                    obj.Wja3o2vx62();
                    if (hISPj7KHQ72.DxDJysLV5r(obj.HISPj7KHQ7()) != null) {
                        try {
                            ((C5345SJowARcXwM) hISPj7KHQ7.appUpdateManager).DxDJysLV5r(hISPj7KHQ72, 0, hISPj7KHQ7.activity, hISPj7KHQ7.requestCode);
                        } catch (IntentSender.SendIntentException e) {
                            Log.e(LOG_TAG, "error in startAppUpdateFlexible", e);
                            hISPj7KHQ7.OooO00o(100, e);
                        }
                        Log.d(LOG_TAG, "checkForAppUpdate(): Update available. Version Code: " + hISPj7KHQ72.HISPj7KHQ7());
                    }
                }
                ? obj2 = new Object();
                obj2.eyd3OXAZgV(1);
                obj2.Wja3o2vx62();
                if (hISPj7KHQ72.DxDJysLV5r(obj2.HISPj7KHQ7()) != null) {
                    hISPj7KHQ7.OooO0o(hISPj7KHQ72);
                }
                Log.d(LOG_TAG, "checkForAppUpdate(): Update available. Version Code: " + hISPj7KHQ72.HISPj7KHQ7());
            } else if (hISPj7KHQ72.eyd3OXAZgV() == 1) {
                Log.d(LOG_TAG, "checkForAppUpdate(): No Update available. Code: " + hISPj7KHQ72.eyd3OXAZgV());
            }
        }
        C7198eyd3OXAZgV eyd3oxazgv = hISPj7KHQ7.handler;
        if (eyd3oxazgv != null) {
            ((HomeActivity) eyd3oxazgv).OooOooo(hISPj7KHQ7.inAppUpdateStatus);
        }
    }

    public final void OooO00o(int i, IntentSender.SendIntentException sendIntentException) {
        if (this.handler != null) {
            String message = sendIntentException.getMessage();
            Log.e("InAppUpdate", "onInAppUpdateError: " + i + " : " + message);
        }
    }

    public final void OooO0O0() {
        this.resumeUpdates = true;
    }

    public final void OooO0OO() {
        OooO0o OooOOOo = OooO0o.OooOOOo(this.activity.getWindow().getDecorView().findViewById(16908290), this.snackBarMessage, -2);
        this.snackbar = OooOOOo;
        OooOOOo.OooOOo0(this.snackBarAction, new cWbN6pumKk(this, 29));
    }

    public final void OooO0Oo(String str) {
        this.snackBarAction = str;
        OooO0OO();
    }

    public final void OooO0o(C5327HISPj7KHQ7 hISPj7KHQ7) {
        try {
            ((C5345SJowARcXwM) this.appUpdateManager).DxDJysLV5r(hISPj7KHQ7, 1, this.activity, this.requestCode);
        } catch (IntentSender.SendIntentException e) {
            Log.e(LOG_TAG, "error in startAppUpdateImmediate", e);
            OooO00o(101, e);
        }
    }

    public final void OooO0o0(String str) {
        this.snackBarMessage = str;
        OooO0OO();
    }

    public final void OooO0oO() {
        this.useCustomNotification = true;
    }

    public final void OyIbF7L6XB(InAppUpdateConstants.UpdateMode updateMode) {
        this.mode = updateMode;
    }

    public final void R7N8DF4OVS(boolean z) {
        ((C5345SJowARcXwM) this.appUpdateManager).Wja3o2vx62().addOnSuccessListener(new C7197Wja3o2vx62(this, z));
    }

    public final void SJowARcXwM(C7198eyd3OXAZgV eyd3oxazgv) {
        this.handler = eyd3oxazgv;
    }

    public final void cWbN6pumKk() {
        ((C5345SJowARcXwM) this.appUpdateManager).HISPj7KHQ7();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        C5475HISPj7KHQ7 hISPj7KHQ7;
        C5346Wja3o2vx62 wja3o2vx62 = this.appUpdateManager;
        if (wja3o2vx62 != null && (hISPj7KHQ7 = this.installStateUpdatedListener) != null) {
            ((C5345SJowARcXwM) wja3o2vx62).BsUTWEAMAI(hISPj7KHQ7);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        if (this.resumeUpdates) {
            ((C5345SJowARcXwM) this.appUpdateManager).Wja3o2vx62().addOnSuccessListener(new C4762BsUTWEAMAI(this, 21));
        }
    }
}
