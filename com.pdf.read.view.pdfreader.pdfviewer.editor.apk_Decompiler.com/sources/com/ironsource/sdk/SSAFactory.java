package com.ironsource.sdk;

import android.app.Activity;
import android.content.Context;
import com.ironsource.dk;
import com.ironsource.js;

@Deprecated
public class SSAFactory {
    public static js getPublisherInstance(Activity activity) throws Exception {
        return dk.b((Context) activity);
    }

    public static js getPublisherTestInstance(Activity activity, int i) throws Exception {
        return dk.a((Context) activity, i);
    }
}
