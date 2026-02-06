package com.mbridge.msdk.mbsignalcommon.mraid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.ref.WeakReference;

public class d {
    public static double f = -1.0d;
    private Context a;

    /* renamed from: b  reason: collision with root package name */
    private AudioManager f5747b;
    private boolean c = false;
    private b d;
    private a e;

    public static class a extends BroadcastReceiver {
        private WeakReference<d> a;

        public a(d dVar) {
            this.a = new WeakReference<>(dVar);
        }

        public void onReceive(Context context, Intent intent) {
            d dVar;
            b b2;
            if ("android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction()) && intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3 && (dVar = this.a.get()) != null && (b2 = dVar.b()) != null) {
                double a2 = dVar.a();
                if (a2 >= 0.0d) {
                    b2.a(a2);
                }
            }
        }
    }

    public interface b {
        void a(double d);
    }

    public d(Context context) {
        this.a = context;
        this.f5747b = (AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
    }

    public double a() {
        AudioManager audioManager = this.f5747b;
        int i = -1;
        int streamMaxVolume = audioManager != null ? audioManager.getStreamMaxVolume(3) : -1;
        AudioManager audioManager2 = this.f5747b;
        if (audioManager2 != null) {
            i = audioManager2.getStreamVolume(3);
        }
        double d2 = (((double) i) * 100.0d) / ((double) streamMaxVolume);
        f = d2;
        return d2;
    }

    public b b() {
        return this.d;
    }

    public void c() {
        if (this.a != null) {
            this.e = new a(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            this.a.registerReceiver(this.e, intentFilter);
            this.c = true;
        }
    }

    public void d() {
        Context context;
        if (this.c && (context = this.a) != null) {
            try {
                context.unregisterReceiver(this.e);
                this.d = null;
                this.c = false;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(b bVar) {
        this.d = bVar;
    }
}
