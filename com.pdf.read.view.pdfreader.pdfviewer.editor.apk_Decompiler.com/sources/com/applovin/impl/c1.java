package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.sdk.l;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import oOOO0O0O.Oooo0o0.OooO0OO;

public abstract class c1 {

    public class a implements OnSuccessListener {
        /* renamed from: a */
        public void onSuccess(AppSetIdInfo appSetIdInfo) {
            l.a(new l.b(appSetIdInfo.getId(), appSetIdInfo.getScope()));
        }
    }

    public static void a(Context context) {
        new Thread(new OooO0OO(context, 4)).start();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void b(Context context) {
        l.a(u.b(context));
        if (a7.a("com.google.android.gms.appset.AppSet")) {
            try {
                AppSet.getClient(context).getAppSetIdInfo().addOnSuccessListener(new a());
            } catch (Throwable unused) {
            }
        }
    }
}
