package com.ironsource.sdk.controller;

import android.app.Activity;
import android.media.AudioManager;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.pg;
import com.ironsource.q9;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

class t {

    public class a implements Runnable {
        final /* synthetic */ AudioManager a;

        public a(AudioManager audioManager) {
            this.a = audioManager;
        }

        public void run() {
            t.a(this.a);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ AudioManager a;

        public b(AudioManager audioManager) {
            this.a = audioManager;
        }

        public void run() {
            t.d(this.a);
        }
    }

    public static void a(Activity activity) {
        pg.a.b(new a((AudioManager) activity.getSystemService(MimeTypes.BASE_TYPE_AUDIO)));
    }

    public static void b(Activity activity) {
        pg.a.b(new b((AudioManager) activity.getSystemService(MimeTypes.BASE_TYPE_AUDIO)));
    }

    /* access modifiers changed from: private */
    public static void d(AudioManager audioManager) {
        try {
            audioManager.requestAudioFocus((AudioManager.OnAudioFocusChangeListener) null, 3, 2);
        } catch (Throwable th) {
            q9.d().a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    /* access modifiers changed from: private */
    public static void a(AudioManager audioManager) {
        try {
            audioManager.abandonAudioFocus((AudioManager.OnAudioFocusChangeListener) null);
        } catch (Throwable th) {
            q9.d().a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }
}
