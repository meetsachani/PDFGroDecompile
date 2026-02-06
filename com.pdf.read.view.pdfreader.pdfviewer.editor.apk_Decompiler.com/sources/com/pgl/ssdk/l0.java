package com.pgl.ssdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.ironsource.x4;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

public class l0 {
    private static volatile l0 a;

    /* renamed from: b  reason: collision with root package name */
    private Context f6834b = null;
    private List<Integer> c = new ArrayList();

    private l0(Context context) {
        this.f6834b = context;
    }

    public static l0 a(Context context) {
        if (a == null) {
            synchronized (l0.class) {
                try {
                    if (a == null) {
                        a = new l0(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public int b() {
        Intent registerReceiver = this.f6834b.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return 0;
        }
        return registerReceiver.getIntExtra("plugged", 0);
    }

    public int c() {
        Intent registerReceiver = this.f6834b.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            return 0;
        }
        return Math.round(((((float) registerReceiver.getIntExtra("level", 0)) / ((float) registerReceiver.getIntExtra("scale", 0))) * 100.0f) * 10.0f) / 10;
    }

    public synchronized String d() {
        if (this.c.size() <= 0) {
            return x4.f;
        }
        List<Integer> list = this.c;
        return String.valueOf(list.get(list.size() - 1).intValue() % 10000);
    }

    public synchronized String e() {
        return new JSONArray(this.c).toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0016, code lost:
        return 0 * 10000;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int f() {
        /*
            r2 = this;
            r0 = 0
            monitor-enter(r2)     // Catch:{ Exception -> 0x0014, all -> 0x0012 }
            int r0 = r2.b()     // Catch:{ all -> 0x000f }
            int r1 = r2.c()     // Catch:{ all -> 0x000f }
            monitor-exit(r2)
            int r0 = r0 * 10000
            int r0 = r0 + r1
            return r0
        L_0x000f:
            r1 = move-exception
            monitor-exit(r2)
            throw r1     // Catch:{ Exception -> 0x0014, all -> 0x0012 }
        L_0x0012:
            r0 = move-exception
            throw r0
        L_0x0014:
            int r0 = r0 * 10000
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.l0.f():int");
    }

    public void a() {
        int f = f();
        if (f != -1) {
            this.c.add(Integer.valueOf(f));
            try {
                int size = this.c.size();
                if (size > 20) {
                    ArrayList arrayList = new ArrayList(this.c.subList(size - 10, size));
                    this.c.clear();
                    this.c = arrayList;
                }
            } catch (Throwable unused) {
            }
        }
    }
}
