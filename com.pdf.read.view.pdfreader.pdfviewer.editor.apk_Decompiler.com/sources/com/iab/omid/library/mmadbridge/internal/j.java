package com.iab.omid.library.mmadbridge.internal;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.lang.ref.WeakReference;

public class j {
    private static j d = new j();
    private WeakReference<Context> a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f4274b = false;
    /* access modifiers changed from: private */
    public boolean c = false;

    public class a extends BroadcastReceiver {
        public a() {
        }

        public void onReceive(Context context, Intent intent) {
            j jVar;
            boolean a2;
            boolean z;
            if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                jVar = j.this;
                a2 = jVar.c;
                z = true;
            } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                jVar = j.this;
                a2 = jVar.c;
                z = false;
            } else {
                return;
            }
            jVar.a(z, a2);
            boolean unused = j.this.f4274b = z;
        }
    }

    public static j b() {
        return d;
    }

    public void a() {
        Context context = this.a.get();
        if (context != null) {
            boolean isDeviceLocked = ((KeyguardManager) context.getSystemService("keyguard")).isDeviceLocked();
            a(this.f4274b, isDeviceLocked);
            this.c = isDeviceLocked;
        }
    }

    public void a(Context context) {
        if (context != null) {
            this.a = new WeakReference<>(context);
            IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            context.registerReceiver(new a(), intentFilter);
        }
    }

    public void a(boolean z, boolean z2) {
        if ((z2 || z) != (this.c || this.f4274b)) {
            for (com.iab.omid.library.mmadbridge.adsession.a adSessionStatePublisher : c.c().b()) {
                adSessionStatePublisher.getAdSessionStatePublisher().b(z2 || z);
            }
        }
    }
}
