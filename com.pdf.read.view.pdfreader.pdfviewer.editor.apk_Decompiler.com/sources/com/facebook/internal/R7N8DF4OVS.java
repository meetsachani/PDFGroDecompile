package com.facebook.internal;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.FacebookException;
import com.facebook.internal.FacebookDialogFragment;
import com.facebook.internal.WebDialog;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class R7N8DF4OVS implements WebDialog.OnCompleteListener {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ FacebookDialogFragment Wja3o2vx62;

    public /* synthetic */ R7N8DF4OVS(FacebookDialogFragment facebookDialogFragment, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = facebookDialogFragment;
    }

    public final void onComplete(Bundle bundle, FacebookException facebookException) {
        int i = -1;
        FacebookDialogFragment facebookDialogFragment = this.Wja3o2vx62;
        switch (this.HISPj7KHQ7) {
            case 0:
                FacebookDialogFragment.Companion companion = FacebookDialogFragment.Companion;
                C8255OooO0o0.OooOOO0(facebookDialogFragment, "this$0");
                FragmentActivity activity = facebookDialogFragment.getActivity();
                if (activity != null) {
                    Intent intent = activity.getIntent();
                    C8255OooO0o0.OooOO0o(intent, "fragmentActivity.intent");
                    Intent createProtocolResultIntent = NativeProtocol.createProtocolResultIntent(intent, bundle, facebookException);
                    if (facebookException != null) {
                        i = 0;
                    }
                    activity.setResult(i, createProtocolResultIntent);
                    activity.finish();
                    return;
                }
                return;
            default:
                FacebookDialogFragment.Companion companion2 = FacebookDialogFragment.Companion;
                C8255OooO0o0.OooOOO0(facebookDialogFragment, "this$0");
                FragmentActivity activity2 = facebookDialogFragment.getActivity();
                if (activity2 != null) {
                    Intent intent2 = new Intent();
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    intent2.putExtras(bundle);
                    activity2.setResult(-1, intent2);
                    activity2.finish();
                    return;
                }
                return;
        }
    }
}
