package com.ironsource.sdk.controller;

import android.os.Bundle;
import com.ironsource.d9;
import com.ironsource.sdk.utils.Logger;

public class InterstitialActivity extends ControllerActivity {
    private static final String r = "InterstitialActivity";

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logger.i(r, "onCreate");
    }

    public void onPause() {
        super.onPause();
        Logger.i(r, d9.h.t0);
    }

    public void onResume() {
        super.onResume();
        Logger.i(r, d9.h.u0);
    }
}
