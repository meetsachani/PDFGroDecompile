package com.ironsource.sdk.service.Connectivity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.ironsource.a9;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.pf;
import com.ironsource.q9;
import com.ironsource.qf;
import org.json.JSONObject;

public class BroadcastReceiverStrategy implements pf {
    /* access modifiers changed from: private */
    public final qf a;

    /* renamed from: b  reason: collision with root package name */
    private BroadcastReceiver f5217b = new BroadcastReceiver() {
        public void onReceive(Context context, Intent intent) {
            String b2 = a9.b(context);
            if (b2.equals("none")) {
                BroadcastReceiverStrategy.this.a.a();
            } else {
                BroadcastReceiverStrategy.this.a.a(b2, new JSONObject());
            }
        }
    };

    public BroadcastReceiverStrategy(qf qfVar) {
        this.a = qfVar;
    }

    public void b(Context context) {
        try {
            context.registerReceiver(this.f5217b, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    public JSONObject c(Context context) {
        return new JSONObject();
    }

    public void a() {
        this.f5217b = null;
    }

    public void a(Context context) {
        try {
            context.unregisterReceiver(this.f5217b);
        } catch (IllegalArgumentException e) {
            q9.d().a((Throwable) e);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            Log.e("ContentValues", "unregisterConnectionReceiver - " + e2);
        }
    }
}
