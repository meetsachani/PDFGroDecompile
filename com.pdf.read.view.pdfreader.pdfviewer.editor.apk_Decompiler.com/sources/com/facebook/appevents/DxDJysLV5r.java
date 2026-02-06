package com.facebook.appevents;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.compose.ui.platform.eyd3OXAZgV;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.work.CoroutineWorker;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.facebook.bolts.CancellationTokenSource;
import com.facebook.bolts.TaskCompletionSource;
import com.facebook.internal.FacebookWebFallbackDialog;
import com.facebook.internal.FetchedAppGateKeepersManager;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.FileLruCache;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.login.DeviceAuthDialog;
import com.moloco.sdk.acm.eventprocessing.SJowARcXwM;
import com.moloco.sdk.acm.eventprocessing.m$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6915OooO0Oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0$c;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.Oooo000.C0587OooO0Oo;
import oOOO0O0O.Oooo000.C0590OooO0oo;
import oOOO0O0O.Oooo000.OooOOOO;
import oOOO0O0O.o000oo0o.C1779OooOo0;
import oOOO0O0O.o000ooo0.C1844OooOoO;
import oOOO0O0O.o00O00o.C1942OooO0Oo;
import oOOO0O0O.o00O00oO.C2048Oooo0oO;
import oOOO0O0O.o00O0O00.cWbN6pumKk;
import oOOO0O0O.o00oOoo0.C3194OooOOoo;
import oOOO0O0O.o00ooO00.C3320OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final /* synthetic */ class DxDJysLV5r implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ DxDJysLV5r(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void run() {
        Object obj = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                FlushReason flushReason = (FlushReason) obj;
                AppEventQueue appEventQueue = AppEventQueue.INSTANCE;
                Class<AppEventQueue> cls = AppEventQueue.class;
                if (!CrashShieldHandler.isObjectCrashing(cls)) {
                    try {
                        C8255OooO0o0.OooOOO0(flushReason, "$reason");
                        AppEventQueue.flushAndWait(flushReason);
                        return;
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, cls);
                        return;
                    }
                } else {
                    return;
                }
            case 1:
                UserDataStore.HISPj7KHQ7((Bundle) obj);
                return;
            case 2:
                CancellationTokenSource.Wja3o2vx62((CancellationTokenSource) obj);
                return;
            case 3:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                C8255OooO0o0.OooOOO0(taskCompletionSource, "$tcs");
                taskCompletionSource.trySetResult(null);
                return;
            case 4:
                FacebookWebFallbackDialog.OooO00o((FacebookWebFallbackDialog) obj);
                return;
            case 5:
                FetchedAppGateKeepersManager fetchedAppGateKeepersManager = FetchedAppGateKeepersManager.INSTANCE;
                ((FetchedAppGateKeepersManager.Callback) obj).onCompleted();
                return;
            case 6:
                FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.INSTANCE;
                ((FetchedAppSettingsManager.FetchedAppSettingsCallback) obj).onError();
                return;
            case 7:
                FileLruCache.Companion companion = FileLruCache.Companion;
                File[] fileArr = (File[]) obj;
                C8255OooO0o0.OooOO0o(fileArr, "filesToDelete");
                for (File delete : fileArr) {
                    delete.delete();
                }
                return;
            case 8:
                FileLruCache.HISPj7KHQ7((FileLruCache) obj);
                return;
            case 9:
                DeviceAuthDialog.Companion companion2 = DeviceAuthDialog.Companion;
                DeviceAuthDialog deviceAuthDialog = (DeviceAuthDialog) obj;
                C8255OooO0o0.OooOOO0(deviceAuthDialog, "this$0");
                deviceAuthDialog.OooO0o0();
                return;
            case 10:
                SJowARcXwM sJowARcXwM = (SJowARcXwM) obj;
                C8255OooO0o0.OooOOO0(sJowARcXwM, "this$0");
                HISPj7KHQ7.SJowARcXwM(sJowARcXwM.DxDJysLV5r, (C9869SJowARcXwM) null, (CoroutineStart) null, new m$b(sJowARcXwM, (C9872eyd3OXAZgV<? super m$b>) null), 3);
                return;
            case 11:
                d0$c.a.a((C6915OooO0Oo) obj);
                return;
            case 12:
                int i = ComponentActivity.o0000OO0;
                ((ComponentActivity) obj).invalidateMenu();
                return;
            case 13:
                C0587OooO0Oo.HISPj7KHQ7((C0587OooO0Oo) obj);
                return;
            case 14:
                C0590OooO0oo.HISPj7KHQ7((C0590OooO0oo) obj);
                return;
            case 15:
                OooOOOO.HISPj7KHQ7((OooOOOO) obj);
                return;
            case 16:
                ProcessLifecycleOwner.delayedPauseRunnable$lambda$0((ProcessLifecycleOwner) obj);
                return;
            case 17:
                eyd3OXAZgV.HISPj7KHQ7((eyd3OXAZgV) obj);
                return;
            case 18:
                androidx.compose.ui.platform.DxDJysLV5r.HISPj7KHQ7((androidx.compose.ui.platform.DxDJysLV5r) obj);
                return;
            case 19:
                ((C1779OooOo0) obj).eyd3OXAZgV();
                return;
            case 20:
                ArrayList arrayList = (ArrayList) obj;
                C8255OooO0o0.OooOOO0(arrayList, "$transitioningViews");
                C1844OooOoO.HISPj7KHQ7(4, arrayList);
                return;
            case 21:
                ((Fragment) obj).lambda$performCreateView$0();
                return;
            case 22:
                C1942OooO0Oo.OooOo((C1942OooO0Oo) obj);
                return;
            case 23:
                C2048Oooo0oO.Wja3o2vx62((C2048Oooo0oO) obj);
                return;
            case 24:
                cWbN6pumKk.HISPj7KHQ7((cWbN6pumKk) obj);
                return;
            case 25:
                CoroutineWorker.Wja3o2vx62((CoroutineWorker) obj);
                return;
            case 26:
                ConstraintTrackingWorker.Wja3o2vx62((ConstraintTrackingWorker) obj);
                return;
            case 27:
                C3320OooO0OO.Wja3o2vx62((InputStream) obj);
                return;
            default:
                ((C3194OooOOoo) obj).DxDJysLV5r();
                return;
        }
    }
}
