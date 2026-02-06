package com.facebook;

import com.facebook.internal.FeatureManager;
import com.google.firebase.inappmessaging.internal.InAppMessageStreamManager;
import oOOO0O0O.o0o00oO.C5556R7N8DF4OVS;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;

public final /* synthetic */ class SJowARcXwM implements FeatureManager.Callback, C7865OyIbF7L6XB {
    public final /* synthetic */ String o0000OO0;

    public /* synthetic */ SJowARcXwM(String str) {
        this.o0000OO0 = str;
    }

    public void onCompleted(boolean z) {
        FacebookException._init_$lambda$0(this.o0000OO0, z);
    }

    public boolean test(Object obj) {
        return InAppMessageStreamManager.containsTriggeringCondition(this.o0000OO0, (C5556R7N8DF4OVS) obj);
    }
}
