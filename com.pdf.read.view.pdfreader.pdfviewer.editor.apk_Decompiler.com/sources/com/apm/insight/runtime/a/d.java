package com.apm.insight.runtime.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.apm.insight.c;
import com.apm.insight.runtime.j;
import com.apm.insight.runtime.m;

final class d {
    /* access modifiers changed from: private */
    public int a;

    public class a extends BroadcastReceiver {
        private a() {
        }

        public final void onReceive(Context context, Intent intent) {
            try {
                if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                    int unused = d.this.a = (int) ((((float) intent.getIntExtra("level", 0)) * 100.0f) / ((float) intent.getIntExtra("scale", 100)));
                }
            } catch (Throwable unused2) {
            }
        }

        public /* synthetic */ a(d dVar, byte b2) {
            this();
        }
    }

    public d(final Context context) {
        m.a().a((Runnable) new Runnable() {
            public final void run() {
                try {
                    context.registerReceiver(new a(d.this, (byte) 0), new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                } catch (Throwable th) {
                    c.a();
                    j.a(th, "NPTH_CATCH");
                }
            }
        });
    }

    public final int a() {
        return this.a;
    }
}
