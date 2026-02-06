package oOOO0O0O.o000ooo0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.OooOO0O;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o000OOo0.Wja3o2vx62;

public abstract class OooO extends C1834OooO0oO {
    private final Activity mActivity;
    private final Context mContext;
    private final Handler mHandler;
    private final int mWindowAnimations;
    public final C1841OooOo0 o0000OO0 = new OooOO0O();

    /* JADX WARNING: type inference failed for: r1v0, types: [androidx.fragment.app.OooOO0O, oOOO0O0O.o000ooo0.OooOo0] */
    public OooO(FragmentActivity fragmentActivity) {
        Handler handler = new Handler();
        this.mActivity = fragmentActivity;
        eyd3OXAZgV.OooO0Oo(fragmentActivity, "context == null");
        this.mContext = fragmentActivity;
        this.mHandler = handler;
        this.mWindowAnimations = 0;
    }

    public final Context BsUTWEAMAI() {
        return this.mContext;
    }

    public final Activity DxDJysLV5r() {
        return this.mActivity;
    }

    public final Handler R7N8DF4OVS() {
        return this.mHandler;
    }

    public final void SJowARcXwM(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        if (i == -1) {
            this.mActivity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
    }

    public final void cWbN6pumKk(Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            Wja3o2vx62.startActivity(this.mContext, intent, bundle);
            return;
        }
        throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
    }
}
