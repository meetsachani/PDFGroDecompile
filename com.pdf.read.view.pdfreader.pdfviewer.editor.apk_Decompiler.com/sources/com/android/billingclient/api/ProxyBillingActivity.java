package com.android.billingclient.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.google.android.gms.internal.play_billing.zzb;

public class ProxyBillingActivity extends Activity {
    private static final String KEY_SEND_CANCELLED_BROADCAST_IF_FINISHED = "send_cancelled_broadcast_if_finished";
    private static final int REQUEST_CODE_FIRST_PARTY_PURCHASE_FLOW = 110;
    private static final int REQUEST_CODE_IN_APP_MESSAGE_FLOW = 101;
    private static final int REQUEST_CODE_LAUNCH_ACTIVITY = 100;
    private static final String TAG = "ProxyBillingActivity";
    private ResultReceiver inAppMessageResultReceiver;
    private boolean isFlowFromFirstPartyClient;
    private ResultReceiver priceChangeResultReceiver;
    private boolean sendCancelledBroadcastIfFinished;

    public final Intent HISPj7KHQ7() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x007a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onActivityResult(int r8, int r9, android.content.Intent r10) {
        /*
            r7 = this;
            super.onActivityResult(r8, r9, r10)
            r0 = 100
            r1 = 0
            r2 = 0
            r3 = 110(0x6e, float:1.54E-43)
            java.lang.String r4 = "ProxyBillingActivity"
            if (r8 == r0) goto L_0x0040
            if (r8 != r3) goto L_0x0010
            goto L_0x0040
        L_0x0010:
            r9 = 101(0x65, float:1.42E-43)
            if (r8 != r9) goto L_0x0028
            int r8 = com.google.android.gms.internal.play_billing.zzb.zza(r10, r4)
            android.os.ResultReceiver r9 = r7.inAppMessageResultReceiver
            if (r9 == 0) goto L_0x0103
            if (r10 != 0) goto L_0x001f
            goto L_0x0023
        L_0x001f:
            android.os.Bundle r2 = r10.getExtras()
        L_0x0023:
            r9.send(r8, r2)
            goto L_0x0103
        L_0x0028:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Got onActivityResult with wrong requestCode: "
            r9.<init>(r10)
            r9.append(r8)
            java.lang.String r8 = "; skipping..."
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            com.google.android.gms.internal.play_billing.zzb.zzk(r4, r8)
            goto L_0x0103
        L_0x0040:
            oOOO0O0O.o00ooO0O.OooO0o0 r0 = com.google.android.gms.internal.play_billing.zzb.zze(r10, r4)
            int r0 = r0.Wja3o2vx62()
            r5 = -1
            if (r9 != r5) goto L_0x0051
            if (r0 == 0) goto L_0x004f
            r9 = r5
            goto L_0x0051
        L_0x004f:
            r0 = r1
            goto L_0x006a
        L_0x0051:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Activity finished with resultCode "
            r5.<init>(r6)
            r5.append(r9)
            java.lang.String r9 = " and billing's responseCode: "
            r5.append(r9)
            r5.append(r0)
            java.lang.String r9 = r5.toString()
            com.google.android.gms.internal.play_billing.zzb.zzk(r4, r9)
        L_0x006a:
            android.os.ResultReceiver r9 = r7.priceChangeResultReceiver
            if (r9 == 0) goto L_0x007a
            if (r10 != 0) goto L_0x0071
            goto L_0x0075
        L_0x0071:
            android.os.Bundle r2 = r10.getExtras()
        L_0x0075:
            r9.send(r0, r2)
            goto L_0x0103
        L_0x007a:
            if (r10 == 0) goto L_0x00f4
            android.os.Bundle r9 = r10.getExtras()
            java.lang.String r0 = "LAUNCH_BILLING_FLOW"
            java.lang.String r2 = "INTENT_SOURCE"
            if (r9 == 0) goto L_0x00bb
            android.os.Bundle r9 = r10.getExtras()
            java.lang.String r4 = "ALTERNATIVE_BILLING_USER_CHOICE_DATA"
            java.lang.String r9 = r9.getString(r4)
            if (r9 == 0) goto L_0x00ab
            android.content.Intent r10 = new android.content.Intent
            java.lang.String r5 = "com.android.vending.billing.ALTERNATIVE_BILLING"
            r10.<init>(r5)
            android.content.Context r5 = r7.getApplicationContext()
            java.lang.String r5 = r5.getPackageName()
            r10.setPackage(r5)
            r10.putExtra(r4, r9)
            r10.putExtra(r2, r0)
            goto L_0x00f8
        L_0x00ab:
            android.content.Intent r9 = r7.HISPj7KHQ7()
            android.os.Bundle r10 = r10.getExtras()
            r9.putExtras(r10)
            r9.putExtra(r2, r0)
            r10 = r9
            goto L_0x00f8
        L_0x00bb:
            android.content.Intent r10 = r7.HISPj7KHQ7()
            java.lang.String r9 = "Got null bundle!"
            com.google.android.gms.internal.play_billing.zzb.zzk(r4, r9)
            java.lang.String r9 = "RESPONSE_CODE"
            r4 = 6
            r10.putExtra(r9, r4)
            java.lang.String r9 = "DEBUG_MESSAGE"
            java.lang.String r5 = "An internal error occurred."
            r10.putExtra(r9, r5)
            oOOO0O0O.o00ooO0O.OooO0Oo r9 = new oOOO0O0O.o00ooO0O.OooO0Oo
            r9.<init>()
            r9.eyd3OXAZgV(r4)
            r9.Wja3o2vx62(r5)
            oOOO0O0O.o00ooO0O.OooO0o0 r9 = r9.HISPj7KHQ7()
            r4 = 22
            r5 = 2
            com.google.android.gms.internal.play_billing.zzga r9 = oOOO0O0O.o00ooO0O.C3350OooOoo.HISPj7KHQ7(r4, r5, r9)
            byte[] r9 = r9.zzc()
            java.lang.String r4 = "FAILURE_LOGGING_PAYLOAD"
            r10.putExtra(r4, r9)
            r10.putExtra(r2, r0)
            goto L_0x00f8
        L_0x00f4:
            android.content.Intent r10 = r7.HISPj7KHQ7()
        L_0x00f8:
            if (r8 != r3) goto L_0x0100
            java.lang.String r8 = "IS_FIRST_PARTY_PURCHASE"
            r9 = 1
            r10.putExtra(r8, r9)
        L_0x0100:
            r7.sendBroadcast(r10)
        L_0x0103:
            r7.sendCancelledBroadcastIfFinished = r1
            r7.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.ProxyBillingActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    public final void onCreate(Bundle bundle) {
        int i;
        PendingIntent pendingIntent;
        int i2;
        super.onCreate(bundle);
        if (bundle == null) {
            zzb.zzj(TAG, "Launching Play Store billing flow");
            if (getIntent().hasExtra("BUY_INTENT")) {
                pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
                if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                    this.isFlowFromFirstPartyClient = true;
                    i2 = 110;
                }
                i = 100;
                this.sendCancelledBroadcastIfFinished = true;
                startIntentSenderForResult(pendingIntent.getIntentSender(), i, new Intent(), 0, 0, 0);
            } else if (getIntent().hasExtra("SUBS_MANAGEMENT_INTENT")) {
                pendingIntent = (PendingIntent) getIntent().getParcelableExtra("SUBS_MANAGEMENT_INTENT");
                this.priceChangeResultReceiver = (ResultReceiver) getIntent().getParcelableExtra("result_receiver");
                i = 100;
                this.sendCancelledBroadcastIfFinished = true;
                startIntentSenderForResult(pendingIntent.getIntentSender(), i, new Intent(), 0, 0, 0);
            } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
                pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
                this.inAppMessageResultReceiver = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
                i2 = 101;
            } else {
                i = 100;
                pendingIntent = null;
                this.sendCancelledBroadcastIfFinished = true;
                startIntentSenderForResult(pendingIntent.getIntentSender(), i, new Intent(), 0, 0, 0);
            }
            i = i2;
            try {
                this.sendCancelledBroadcastIfFinished = true;
                startIntentSenderForResult(pendingIntent.getIntentSender(), i, new Intent(), 0, 0, 0);
            } catch (IntentSender.SendIntentException e) {
                zzb.zzl(TAG, "Got exception while trying to start a purchase flow.", e);
                ResultReceiver resultReceiver = this.priceChangeResultReceiver;
                if (resultReceiver != null) {
                    resultReceiver.send(6, (Bundle) null);
                } else {
                    ResultReceiver resultReceiver2 = this.inAppMessageResultReceiver;
                    if (resultReceiver2 != null) {
                        resultReceiver2.send(0, (Bundle) null);
                    } else {
                        Intent HISPj7KHQ7 = HISPj7KHQ7();
                        if (this.isFlowFromFirstPartyClient) {
                            HISPj7KHQ7.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                        }
                        HISPj7KHQ7.putExtra("RESPONSE_CODE", 6);
                        HISPj7KHQ7.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
                        sendBroadcast(HISPj7KHQ7);
                    }
                }
                this.sendCancelledBroadcastIfFinished = false;
                finish();
            }
        } else {
            zzb.zzj(TAG, "Launching Play Store billing flow from savedInstanceState");
            this.sendCancelledBroadcastIfFinished = bundle.getBoolean(KEY_SEND_CANCELLED_BROADCAST_IF_FINISHED, false);
            if (bundle.containsKey("result_receiver")) {
                this.priceChangeResultReceiver = (ResultReceiver) bundle.getParcelable("result_receiver");
            } else if (bundle.containsKey("in_app_message_result_receiver")) {
                this.inAppMessageResultReceiver = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.isFlowFromFirstPartyClient = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        if (isFinishing() && this.sendCancelledBroadcastIfFinished) {
            Intent HISPj7KHQ7 = HISPj7KHQ7();
            HISPj7KHQ7.putExtra("RESPONSE_CODE", 1);
            HISPj7KHQ7.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            sendBroadcast(HISPj7KHQ7);
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.priceChangeResultReceiver;
        if (resultReceiver != null) {
            bundle.putParcelable("result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.inAppMessageResultReceiver;
        if (resultReceiver2 != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver2);
        }
        bundle.putBoolean(KEY_SEND_CANCELLED_BROADCAST_IF_FINISHED, this.sendCancelledBroadcastIfFinished);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.isFlowFromFirstPartyClient);
    }
}
