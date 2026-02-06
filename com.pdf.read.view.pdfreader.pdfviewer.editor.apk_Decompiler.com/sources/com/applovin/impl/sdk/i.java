package com.applovin.impl.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o000OOoO.OooO0OO;

public class i extends BroadcastReceiver implements AppLovinBroadcastManager.Receiver {
    public static int h = -1;
    private static final Float i = Float.valueOf(15.0f);
    private final AudioManager a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f3506b;
    private final k c;
    private final Set d = new HashSet();
    private final Object e = new Object();
    private boolean f;
    private int g;

    public interface a {
        void a(int i);
    }

    public i(k kVar) {
        this.c = kVar;
        Context o = k.o();
        this.f3506b = o;
        this.a = (AudioManager) o.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
    }

    public static boolean a(int i2) {
        return i2 == 0 || i2 == 1;
    }

    private void d() {
        this.c.O();
        if (o.a()) {
            this.c.O().a("AudioSessionManager", "Observing ringer mode...");
        }
        this.g = h;
        this.f3506b.registerReceiver(this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    private void e() {
        this.c.O();
        if (o.a()) {
            this.c.O().a("AudioSessionManager", "Stopping observation of mute switch state...");
        }
        this.f3506b.unregisterReceiver(this);
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    public Float b() {
        AudioManager audioManager = this.a;
        if (audioManager == null) {
            return null;
        }
        try {
            return Float.valueOf(((float) audioManager.getStreamVolume(3)) / a().floatValue());
        } catch (Throwable th) {
            this.c.O();
            if (o.a()) {
                this.c.O().a("AudioSessionManager", "Unable to collect device volume", th);
            }
            return null;
        }
    }

    public int c() {
        return this.a.getRingerMode();
    }

    public void onReceive(Context context, Intent intent) {
        if ("android.media.RINGER_MODE_CHANGED".equals(intent.getAction())) {
            b(this.a.getRingerMode());
        }
    }

    private Float a() {
        AudioManager audioManager = this.a;
        if (audioManager == null) {
            return i;
        }
        try {
            return Float.valueOf((float) audioManager.getStreamMaxVolume(3));
        } catch (Throwable th) {
            this.c.O();
            if (o.a()) {
                this.c.O().a("AudioSessionManager", "Unable to collect the maximum device volume", th);
            }
            return i;
        }
    }

    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f = true;
            this.g = this.a.getRingerMode();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            this.f = false;
            if (this.g != this.a.getRingerMode()) {
                this.g = h;
                b(this.a.getRingerMode());
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(com.applovin.impl.sdk.i.a r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.e
            monitor-enter(r0)
            java.util.Set r1 = r2.d     // Catch:{ all -> 0x000d }
            boolean r1 = r1.contains(r3)     // Catch:{ all -> 0x000d }
            if (r1 != 0) goto L_0x000f
            monitor-exit(r0)     // Catch:{ all -> 0x000d }
            return
        L_0x000d:
            r3 = move-exception
            goto L_0x0021
        L_0x000f:
            java.util.Set r1 = r2.d     // Catch:{ all -> 0x000d }
            r1.remove(r3)     // Catch:{ all -> 0x000d }
            java.util.Set r3 = r2.d     // Catch:{ all -> 0x000d }
            boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x000d }
            if (r3 == 0) goto L_0x001f
            r2.e()     // Catch:{ all -> 0x000d }
        L_0x001f:
            monitor-exit(r0)     // Catch:{ all -> 0x000d }
            return
        L_0x0021:
            monitor-exit(r0)     // Catch:{ all -> 0x000d }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.i.b(com.applovin.impl.sdk.i$a):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0021, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.applovin.impl.sdk.i.a r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.e
            monitor-enter(r0)
            java.util.Set r1 = r2.d     // Catch:{ all -> 0x000d }
            boolean r1 = r1.contains(r3)     // Catch:{ all -> 0x000d }
            if (r1 == 0) goto L_0x000f
            monitor-exit(r0)     // Catch:{ all -> 0x000d }
            return
        L_0x000d:
            r3 = move-exception
            goto L_0x0022
        L_0x000f:
            java.util.Set r1 = r2.d     // Catch:{ all -> 0x000d }
            r1.add(r3)     // Catch:{ all -> 0x000d }
            java.util.Set r3 = r2.d     // Catch:{ all -> 0x000d }
            int r3 = r3.size()     // Catch:{ all -> 0x000d }
            r1 = 1
            if (r3 != r1) goto L_0x0020
            r2.d()     // Catch:{ all -> 0x000d }
        L_0x0020:
            monitor-exit(r0)     // Catch:{ all -> 0x000d }
            return
        L_0x0022:
            monitor-exit(r0)     // Catch:{ all -> 0x000d }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.i.a(com.applovin.impl.sdk.i$a):void");
    }

    private void b(int i2) {
        if (!this.f) {
            this.c.O();
            if (o.a()) {
                o O = this.c.O();
                O.a("AudioSessionManager", "Ringer mode is " + i2);
            }
            synchronized (this.e) {
                try {
                    for (a oooO0OO : this.d) {
                        AppLovinSdkUtils.runOnUiThread(new OooO0OO(oooO0OO, i2, 4));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
