package com.android.billingclient.api;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import com.google.android.gms.internal.play_billing.zzb;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.Oooo0.OooO0O0;
import oOOO0O0O.Oooo0O0.OyIbF7L6XB;
import oOOO0O0O.o00ooO0O.C3362Oooo0oo;

public class ProxyBillingActivityV2 extends ComponentActivity {
    private DxDJysLV5r zza;
    private DxDJysLV5r zzb;
    private ResultReceiver zzc;
    private ResultReceiver zzd;

    public final void OooO00o(ActivityResult activityResult) {
        Intent HISPj7KHQ7 = activityResult.HISPj7KHQ7();
        int Wja3o2vx62 = zzb.zze(HISPj7KHQ7, "ProxyBillingActivityV2").Wja3o2vx62();
        ResultReceiver resultReceiver = this.zzc;
        if (resultReceiver != null) {
            resultReceiver.send(Wja3o2vx62, HISPj7KHQ7 == null ? null : HISPj7KHQ7.getExtras());
        }
        if (!(activityResult.eyd3OXAZgV() == -1 && Wja3o2vx62 == 0)) {
            int eyd3OXAZgV = activityResult.eyd3OXAZgV();
            zzb.zzk("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + eyd3OXAZgV + " and billing's responseCode: " + Wja3o2vx62);
        }
        finish();
    }

    public final void OooO0O0(ActivityResult activityResult) {
        Intent HISPj7KHQ7 = activityResult.HISPj7KHQ7();
        int Wja3o2vx62 = zzb.zze(HISPj7KHQ7, "ProxyBillingActivityV2").Wja3o2vx62();
        ResultReceiver resultReceiver = this.zzd;
        if (resultReceiver != null) {
            resultReceiver.send(Wja3o2vx62, HISPj7KHQ7 == null ? null : HISPj7KHQ7.getExtras());
        }
        if (!(activityResult.eyd3OXAZgV() == -1 && Wja3o2vx62 == 0)) {
            int eyd3OXAZgV = activityResult.eyd3OXAZgV();
            zzb.zzk("ProxyBillingActivityV2", "External offer dialog finished with resultCode: " + eyd3OXAZgV + " and billing's responseCode: " + Wja3o2vx62);
        }
        finish();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.zza = registerForActivityResult(new OyIbF7L6XB(3), new C3362Oooo0oo(this, 0));
        this.zzb = registerForActivityResult(new OyIbF7L6XB(3), new C3362Oooo0oo(this, 1));
        if (bundle == null) {
            zzb.zzj("ProxyBillingActivityV2", "Launching Play Store billing dialog");
            if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
                this.zzc = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
                this.zza.Wja3o2vx62(new OooO0O0((PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")).HISPj7KHQ7());
            } else if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
                this.zzd = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
                this.zzb.Wja3o2vx62(new OooO0O0((PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent")).HISPj7KHQ7());
            }
        } else if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
            this.zzc = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
        } else if (bundle.containsKey("external_payment_dialog_result_receiver")) {
            this.zzd = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.zzc;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.zzd;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
    }
}
