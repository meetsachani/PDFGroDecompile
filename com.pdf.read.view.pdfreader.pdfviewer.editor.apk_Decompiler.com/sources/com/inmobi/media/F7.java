package com.inmobi.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import kotlin.Unit;
import oOOO0O0O.o0oo0OOO.C6516BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class F7 {
    public final Context a;

    /* renamed from: b  reason: collision with root package name */
    public final L8 f4352b;
    public boolean c;
    public final Object d = new Object();
    public final AudioAttributes e;
    public AudioFocusRequest f;
    public AudioManager.OnAudioFocusChangeListener g;

    public F7(Context context, L8 l8) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(l8, "audioFocusListener");
        this.a = context;
        this.f4352b = l8;
        AudioAttributes build = new AudioAttributes.Builder().setUsage(1).setContentType(2).setLegacyStreamType(3).build();
        C8255OooO0o0.OooOO0o(build, "build(...)");
        this.e = build;
    }

    public final void a() {
        AudioFocusRequest audioFocusRequest;
        synchronized (this.d) {
            try {
                Object systemService = this.a.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                if (!(audioManager == null || (audioFocusRequest = this.f) == null)) {
                    audioManager.abandonAudioFocusRequest(audioFocusRequest);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final AudioManager.OnAudioFocusChangeListener b() {
        return new C6516BsUTWEAMAI(this);
    }

    public final void c() {
        int i;
        synchronized (this.d) {
            try {
                Object systemService = this.a.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                if (audioManager != null) {
                    if (this.g == null) {
                        this.g = b();
                    }
                    if (this.f == null) {
                        AudioFocusRequest.Builder audioAttributes = new AudioFocusRequest.Builder(2).setAudioAttributes(this.e);
                        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.g;
                        C8255OooO0o0.OooOO0(onAudioFocusChangeListener);
                        AudioFocusRequest build = audioAttributes.setOnAudioFocusChangeListener(onAudioFocusChangeListener, new Handler(Looper.getMainLooper())).build();
                        C8255OooO0o0.OooOO0o(build, "build(...)");
                        this.f = build;
                    }
                    AudioFocusRequest audioFocusRequest = this.f;
                    C8255OooO0o0.OooOO0(audioFocusRequest);
                    i = audioManager.requestAudioFocus(audioFocusRequest);
                } else {
                    i = 0;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i == 1) {
            L8 l8 = this.f4352b;
            l8.i();
            E8 e8 = l8.n;
            if (e8 != null && e8.d != null) {
                e8.j = false;
                e8.i.removeView(e8.g);
                e8.i.removeView(e8.f);
                e8.a();
                return;
            }
            return;
        }
        L8 l82 = this.f4352b;
        l82.h();
        E8 e82 = l82.n;
        if (e82 != null && e82.d != null) {
            e82.j = true;
            e82.i.removeView(e82.f);
            e82.i.removeView(e82.g);
            e82.b();
        }
    }

    public static final void a(F7 f7, int i) {
        C8255OooO0o0.OooOOO0(f7, "this$0");
        if (i == -2) {
            synchronized (f7.d) {
                f7.c = true;
                Unit unit = Unit.INSTANCE;
            }
            L8 l8 = f7.f4352b;
            l8.h();
            E8 e8 = l8.n;
            if (e8 != null && e8.d != null) {
                e8.j = true;
                e8.i.removeView(e8.f);
                e8.i.removeView(e8.g);
                e8.b();
            }
        } else if (i == -1) {
            synchronized (f7.d) {
                f7.c = false;
                Unit unit2 = Unit.INSTANCE;
            }
            L8 l82 = f7.f4352b;
            l82.h();
            E8 e82 = l82.n;
            if (e82 != null && e82.d != null) {
                e82.j = true;
                e82.i.removeView(e82.f);
                e82.i.removeView(e82.g);
                e82.b();
            }
        } else if (i == 1) {
            synchronized (f7.d) {
                try {
                    if (f7.c) {
                        L8 l83 = f7.f4352b;
                        if (l83.isPlaying()) {
                            l83.i();
                            E8 e83 = l83.n;
                            if (!(e83 == null || e83.d == null)) {
                                e83.j = false;
                                e83.i.removeView(e83.g);
                                e83.i.removeView(e83.f);
                                e83.a();
                            }
                        }
                    }
                    f7.c = false;
                    Unit unit3 = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
