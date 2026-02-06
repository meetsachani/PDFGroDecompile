package com.grow.common.utilities.caller.receiver;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.grow.common.utilities.caller.activity.CallEndActivity;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import java.util.LinkedHashMap;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o.eyd3OXAZgV;
import oOOO0O0O.o000OOO.C1427OooOO0o;
import oOOO0O0O.o000OOO.C1431OooOOoo;
import oOOO0O0O.o00OoOO0.Oooo000;
import oOOO0O0O.o0oOOoo0.C6330HISPj7KHQ7;
import oOOO0O0O.o0oOOoo0.C6332eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class CallerSetupCallerCardReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    @NotNull
    private static final String PHONE_STATE_ACTION = "android.intent.action.PHONE_STATE";
    @NotNull
    private final String[] allPermissionRequests = {"android.permission.CALL_PHONE", "android.permission.READ_PHONE_STATE"};

    public static boolean HISPj7KHQ7(Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        return DeviceExtKt.OooO0Oo() && eyd3OXAZgV.DxDJysLV5r(context);
    }

    public final void onReceive(Context context, Intent intent) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        if (HISPj7KHQ7.OyIbF7L6XB(context) && DeviceExtKt.OyIbF7L6XB(context) && Wja3o2vx62.OooOoo0(context) && !PreferenceHolder.INSTANCE.isSubscribed(context) && C8255OooO0o0.OooO0o(intent.getAction(), PHONE_STATE_ACTION) && eyd3OXAZgV.Wja3o2vx62().isCallEndScreenVisible()) {
            String stringExtra = intent.getStringExtra("state");
            if (C8255OooO0o0.OooO0o(stringExtra, TelephonyManager.EXTRA_STATE_IDLE)) {
                C6330HISPj7KHQ7.callEndTime = System.currentTimeMillis();
                if (HISPj7KHQ7.DxDJysLV5r()) {
                    if ((Settings.canDrawOverlays(context) || HISPj7KHQ7(context)) && !C6332eyd3OXAZgV.HISPj7KHQ7()) {
                        C6332eyd3OXAZgV.BsUTWEAMAI(true);
                        Bundle bundle = new Bundle();
                        bundle.putString("callerMain", "callEndScreen");
                        HISPj7KHQ7.OooO0o(bundle, "caller_main");
                        Oooo000 oooo000 = new Oooo000(context, 3);
                        if (HISPj7KHQ7.eyd3OXAZgV() != null) {
                            if (eyd3OXAZgV.Wja3o2vx62().getOpenCallEndScreenOn3Second()) {
                                kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62()), (C9869SJowARcXwM) null, (CoroutineStart) null, new CallerSetupCallerCardReceiver$onReceive$1(this, context, oooo000, (C9872eyd3OXAZgV<? super CallerSetupCallerCardReceiver$onReceive$1>) null), 3);
                            } else {
                                oooo000.invoke();
                            }
                        }
                    } else if (HISPj7KHQ7(context) && !C6332eyd3OXAZgV.HISPj7KHQ7() && (!DeviceExtKt.cWbN6pumKk() || oOOO0O0O.o000OOo0.Wja3o2vx62.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") == 0)) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("callerMain", "callNotification");
                        HISPj7KHQ7.OooO0o(bundle2, "caller_main");
                        Intent intent2 = new Intent(context, CallEndActivity.class);
                        intent2.addFlags(268435456);
                        PendingIntent activity = PendingIntent.getActivity(context, 0, intent2, 201326592);
                        int i = Build.VERSION.SDK_INT;
                        NotificationChannel notificationChannel = new NotificationChannel("CALLER_CARD_CHANNEL_ID", "Caller Card Channel", 4);
                        notificationChannel.setDescription("Notifications for call information");
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                        if (notificationManager != null) {
                            notificationManager.createNotificationChannel(notificationChannel);
                        }
                        C1427OooOO0o oooOO0o = new C1427OooOO0o(context, "CALLER_CARD_CHANNEL_ID");
                        oooOO0o.OooOOO0.icon = R.drawable.ic_app_icon;
                        oooOO0o.BsUTWEAMAI = C1427OooOO0o.eyd3OXAZgV("Call Ended");
                        oooOO0o.R7N8DF4OVS = C1427OooOO0o.eyd3OXAZgV("See call information");
                        oooOO0o.OooO00o = 1;
                        oooOO0o.BsUTWEAMAI(RingtoneManager.getDefaultUri(2));
                        oooOO0o.cWbN6pumKk = activity;
                        oooOO0o.DxDJysLV5r(16, true);
                        if (i < 33 || oOOO0O0O.o000OOo0.Wja3o2vx62.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") == oOOO0O0O.o000OOo0.Wja3o2vx62.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS")) {
                            new C1431OooOOoo(context).eyd3OXAZgV(oooOO0o.Wja3o2vx62());
                        }
                    }
                }
            } else if (C8255OooO0o0.OooO0o(stringExtra, TelephonyManager.EXTRA_STATE_RINGING)) {
                C6330HISPj7KHQ7.callReceivedTime = System.currentTimeMillis();
                C6330HISPj7KHQ7.callEndTime = 0;
                if (!HISPj7KHQ7.DxDJysLV5r() && (Settings.canDrawOverlays(context) || HISPj7KHQ7(context))) {
                    HISPj7KHQ7.HISPj7KHQ7(context);
                }
            } else if (C8255OooO0o0.OooO0o(stringExtra, TelephonyManager.EXTRA_STATE_OFFHOOK)) {
                C6330HISPj7KHQ7.callReceivedTime = System.currentTimeMillis();
                if (!HISPj7KHQ7.DxDJysLV5r() && (Settings.canDrawOverlays(context) || HISPj7KHQ7(context))) {
                    HISPj7KHQ7.HISPj7KHQ7(context);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : this.allPermissionRequests) {
                linkedHashMap.put(str, Boolean.valueOf(oOOO0O0O.o000OOo0.Wja3o2vx62.checkSelfPermission(context, str) == 0));
            }
            if (linkedHashMap.size() == 0) {
                Object systemService = context.getSystemService("phone");
                C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                ((TelephonyManager) systemService).listen(new PhoneStateListener(), 32);
            }
        }
    }
}
