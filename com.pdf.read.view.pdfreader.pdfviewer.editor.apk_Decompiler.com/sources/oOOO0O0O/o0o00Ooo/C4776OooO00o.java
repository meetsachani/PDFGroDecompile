package oOOO0O0O.o0o00OOO;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.HISPj7KHQ7;
import com.google.firebase.inappmessaging.internal.InAppMessageStreamManager;
import com.google.firebase.inappmessaging.internal.Logging;
import com.google.firebase.inappmessaging.internal.injection.modules.TransportClientModule;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.grow.common.utilities.ads.AdModuleApplication;
import com.grow.common.utilities.caller.activity.CallEndActivity;
import com.inmobi.media.C6063wa;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.AppScanningActivity;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1526OooOo0o;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o00ooO0O.C3336OooO0o0;
import oOOO0O0O.o00ooO0O.C3340OooOOOo;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOOo.C4048cWbN6pumKk;
import oOOO0O0O.o0OOo0O.C4142OooO00o;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0Oo0.C4552Ooooooo;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0o00oO.C5556R7N8DF4OVS;
import oOOO0O0O.o0o00oOO.C5567OooO0o;
import oOOO0O0O.o0o0OOO0.C6286Wja3o2vx62;
import oOOO0O0O.o0oOOo.BsUTWEAMAI;
import oOOO0O0O.o0oOoOoo.C5640OooOOOo;
import oOOO0O0O.o0oOoo00.C4856OyIbF7L6XB;
import oOOO0O0O.o0oOoo00.OooOOO0;
import oOOO0O0O.o0ooO0O0.C4868HISPj7KHQ7;
import oOOO0O0O.o0ooO0O0.C4869Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7869cWbN6pumKk;
import oOOO0O0O.oO0Oo0O.C7905Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o00OOO.OooO00o  reason: case insensitive filesystem */
public final /* synthetic */ class C4776OooO00o implements C7869cWbN6pumKk, C7865OyIbF7L6XB, C7867SJowARcXwM, C4048cWbN6pumKk, Continuation, SuccessContinuation, AppLovinSdk.SdkInitializationListener, OnUserEarnedRewardListener, C1526OooOo0o, BsUTWEAMAI, C5640OooOOOo, C4142OooO00o, C3340OooOOOo {
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4776OooO00o(int i) {
        this.o0000OO0 = i;
    }

    public void HISPj7KHQ7(C3336OooO0o0 oooO0o0, List list) {
        switch (this.o0000OO0) {
            case 25:
                C6063wa.a(oooO0o0, list);
                return;
            default:
                C6063wa.b(oooO0o0, list);
                return;
        }
    }

    public oo0o0Oo OooO0o(View view, oo0o0Oo oo0o0oo) {
        switch (this.o0000OO0) {
            case 20:
                int i = CallEndActivity.o0000OO;
                C8255OooO0o0.OooOOO0(view, "v");
                eyd3OXAZgV R7N8DF4OVS = oo0o0oo.R7N8DF4OVS(7);
                C8255OooO0o0.OooOO0o(R7N8DF4OVS, "getInsets(...)");
                view.setPadding(0, 0, 0, R7N8DF4OVS.DxDJysLV5r);
                return oo0o0Oo.HISPj7KHQ7;
            default:
                int i2 = AppScanningActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(view, "v");
                eyd3OXAZgV R7N8DF4OVS2 = oo0o0oo.R7N8DF4OVS(7);
                C8255OooO0o0.OooOO0o(R7N8DF4OVS2, "getInsets(...)");
                view.setPadding(R7N8DF4OVS2.HISPj7KHQ7, 0, R7N8DF4OVS2.eyd3OXAZgV, R7N8DF4OVS2.DxDJysLV5r);
                return oo0o0oo;
        }
    }

    public void accept(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                InAppMessageStreamManager.lambda$createFirebaseInAppMessageStream$17((C5567OooO0o) obj);
                return;
            case 2:
                Logging.logw("Service fetch error: " + ((Throwable) obj).getMessage());
                return;
            case 3:
                Logging.logd("Event Triggered: " + ((String) obj));
                return;
            case 4:
                Logging.logw("Cache write error: " + ((Throwable) obj).getMessage());
                return;
            case 6:
                Logging.logw("Impression store read fail: " + ((Throwable) obj).getMessage());
                return;
            case 8:
                Logging.logd("Fetched from cache");
                return;
            default:
                Logging.logw("Cache read error: " + ((Throwable) obj).getMessage());
                return;
        }
    }

    public Object apply(Object obj) {
        switch (this.o0000OO0) {
            case 5:
                return C7905Wja3o2vx62.o0000OO0;
            case 10:
                return InAppMessageStreamManager.lambda$createFirebaseInAppMessageStream$13((C5556R7N8DF4OVS) obj);
            case 11:
                return TransportClientModule.lambda$providesMetricsLoggerClient$0((byte[]) obj);
            default:
                return ((MessagingClientEventExtension) obj).toByteArray();
        }
    }

    public C4143OooO0O0 eyd3OXAZgV(Bundle bundle) {
        C4868HISPj7KHQ7[] hISPj7KHQ7Arr;
        switch (this.o0000OO0) {
            case 23:
                boolean z = false;
                int i = bundle.getInt(Integer.toString(0, 36), -1);
                int[] intArray = bundle.getIntArray(Integer.toString(1, 36));
                int i2 = bundle.getInt(Integer.toString(2, 36), -1);
                if (i >= 0 && i2 >= 0) {
                    z = true;
                }
                C3607eyd3OXAZgV.OooO00o(z);
                intArray.getClass();
                return new C4856OyIbF7L6XB(i, i2, intArray);
            case 24:
                Bundle bundle2 = bundle.getBundle(Integer.toString(0, 36));
                bundle2.getClass();
                ArrayList parcelableArrayList = bundle2.getParcelableArrayList(Integer.toString(0, 36));
                C4552Ooooooo ooooooo = new C4552Ooooooo(bundle2.getString(Integer.toString(1, 36), ""), (Oooo000[]) (parcelableArrayList == null ? ImmutableList.of() : C4651Wja3o2vx62.OooOoO0(Oooo000.o000O0oo, parcelableArrayList)).toArray(new Oooo000[0]));
                int[] intArray2 = bundle.getIntArray(Integer.toString(1, 36));
                intArray2.getClass();
                return new OooOOO0(ooooooo, HISPj7KHQ7.HISPj7KHQ7(intArray2));
            case 27:
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(Integer.toString(1, 36));
                if (parcelableArrayList2 == null) {
                    hISPj7KHQ7Arr = new C4868HISPj7KHQ7[0];
                } else {
                    C4868HISPj7KHQ7[] hISPj7KHQ7Arr2 = new C4868HISPj7KHQ7[parcelableArrayList2.size()];
                    for (int i3 = 0; i3 < parcelableArrayList2.size(); i3++) {
                        hISPj7KHQ7Arr2[i3] = (C4868HISPj7KHQ7) C4868HISPj7KHQ7.o0000o0O.eyd3OXAZgV((Bundle) parcelableArrayList2.get(i3));
                    }
                    hISPj7KHQ7Arr = hISPj7KHQ7Arr2;
                }
                return new C4869Wja3o2vx62((Object) null, hISPj7KHQ7Arr, bundle.getLong(Integer.toString(2, 36), 0), bundle.getLong(Integer.toString(3, 36), C.TIME_UNSET), bundle.getInt(Integer.toString(4, 36)));
            default:
                long j = bundle.getLong(Integer.toString(0, 36));
                int i4 = bundle.getInt(Integer.toString(1, 36), -1);
                int i5 = bundle.getInt(Integer.toString(7, 36), -1);
                ArrayList parcelableArrayList3 = bundle.getParcelableArrayList(Integer.toString(2, 36));
                int[] intArray3 = bundle.getIntArray(Integer.toString(3, 36));
                long[] longArray = bundle.getLongArray(Integer.toString(4, 36));
                return new C4868HISPj7KHQ7(j, i4, i5, intArray3 == null ? new int[0] : intArray3, parcelableArrayList3 == null ? new Uri[0] : (Uri[]) parcelableArrayList3.toArray(new Uri[0]), longArray == null ? new long[0] : longArray, bundle.getLong(Integer.toString(5, 36)), bundle.getBoolean(Integer.toString(6, 36)));
        }
    }

    public void onSdkInitialized(AppLovinSdkConfiguration appLovinSdkConfiguration) {
        int i = AdModuleApplication.o0000OO0;
    }

    public void onUserEarnedReward(RewardItem rewardItem) {
        C6286Wja3o2vx62.HISPj7KHQ7(rewardItem);
    }

    public boolean test(Object obj) {
        Boolean bool = (Boolean) obj;
        switch (this.o0000OO0) {
            case 1:
                return InAppMessageStreamManager.lambda$getContentIfNotRateLimited$23(bool);
            default:
                return InAppMessageStreamManager.lambda$createFirebaseInAppMessageStream$9(bool);
        }
    }

    public Task then(Object obj) {
        switch (this.o0000OO0) {
            case 15:
                return Tasks.forResult(null);
            case 16:
                return Tasks.forResult(null);
            default:
                return Tasks.forResult(null);
        }
    }

    public Object then(Task task) {
        switch (this.o0000OO0) {
            case 12:
                return FcmBroadcastProcessor.lambda$startMessagingService$1(task);
            default:
                return FcmBroadcastProcessor.lambda$bindToMessagingService$3(task);
        }
    }
}
