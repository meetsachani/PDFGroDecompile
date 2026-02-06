package oOOO0O0O.Oooo000;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.activity.ComponentActivity;
import androidx.activity.result.HISPj7KHQ7;
import androidx.activity.result.IntentSenderRequest;
import oOOO0O0O.Oooo0O0.C0612HISPj7KHQ7;
import oOOO0O0O.Oooo0O0.C0613Wja3o2vx62;
import oOOO0O0O.o000OOO.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0o extends HISPj7KHQ7 {
    public final /* synthetic */ ComponentActivity HISPj7KHQ7;

    public OooO0o(ComponentActivity componentActivity) {
        this.HISPj7KHQ7 = componentActivity;
    }

    public final void R7N8DF4OVS(int i, C0613Wja3o2vx62 wja3o2vx62, Object obj) {
        Bundle bundle;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "contract");
        ComponentActivity componentActivity = this.HISPj7KHQ7;
        C0612HISPj7KHQ7 synchronousResult = wja3o2vx62.getSynchronousResult(componentActivity, obj);
        if (synchronousResult != null) {
            new Handler(Looper.getMainLooper()).post(new C0588OooO0o0((Object) this, i, (Object) synchronousResult, 0));
            return;
        }
        Intent createIntent = wja3o2vx62.createIntent(componentActivity, obj);
        if (createIntent.getExtras() != null) {
            Bundle extras = createIntent.getExtras();
            C8255OooO0o0.OooOO0(extras);
            if (extras.getClassLoader() == null) {
                createIntent.setExtrasClassLoader(componentActivity.getClassLoader());
            }
        }
        if (createIntent.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = createIntent.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            createIntent.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra;
        } else {
            bundle = null;
        }
        if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(createIntent.getAction())) {
            String[] stringArrayExtra = createIntent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            if (stringArrayExtra == null) {
                stringArrayExtra = new String[0];
            }
            eyd3OXAZgV.HISPj7KHQ7(componentActivity, stringArrayExtra, i);
        } else if ("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(createIntent.getAction())) {
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) createIntent.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                C8255OooO0o0.OooOO0(intentSenderRequest);
                componentActivity.startIntentSenderForResult(intentSenderRequest.R7N8DF4OVS(), i, intentSenderRequest.HISPj7KHQ7(), intentSenderRequest.eyd3OXAZgV(), intentSenderRequest.BsUTWEAMAI(), 0, bundle);
            } catch (IntentSender.SendIntentException e) {
                new Handler(Looper.getMainLooper()).post(new C0588OooO0o0((Object) this, i, (Object) e, 1));
            }
        } else {
            componentActivity.startActivityForResult(createIntent, i, bundle);
        }
    }
}
