package com.facebook.login;

import android.app.Activity;
import android.content.Intent;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.FragmentWrapper;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooO0O0 implements StartActivityDelegate {
    @Nullable
    private final Activity activityContext;
    @NotNull
    private final FragmentWrapper fragment;

    public OooO0O0(FragmentWrapper fragmentWrapper) {
        C8255OooO0o0.OooOOO0(fragmentWrapper, "fragment");
        this.fragment = fragmentWrapper;
        this.activityContext = fragmentWrapper.getActivity();
    }

    public final Activity getActivityContext() {
        return this.activityContext;
    }

    public final void startActivityForResult(Intent intent, int i) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        this.fragment.startActivityForResult(intent, i);
    }
}
