package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.MediaController;
import android.widget.VideoView;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0oo0OOO.C6522OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class V6 extends VideoView implements MediaPlayer.OnCompletionListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, Application.ActivityLifecycleCallbacks {
    public final C5810f5 a;

    /* renamed from: b  reason: collision with root package name */
    public T6 f4430b;
    public ViewGroup c;
    public U6 d;
    public boolean e;
    public final WeakReference f;
    public int g = 100;
    public String h;
    public String i;
    public int j = -1;
    public int k = 0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public V6(Activity activity, C5810f5 f5Var) {
        super(activity);
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.a = f5Var;
        setZOrderOnTop(true);
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.f = new WeakReference(activity);
        Kb.a((Context) activity, (Application.ActivityLifecycleCallbacks) this);
    }

    public static final void a(V6 v6, MediaPlayer mediaPlayer, int i2, int i3) {
        C8255OooO0o0.OooOOO0(v6, "this$0");
        C5810f5 f5Var = v6.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("MediaRenderView", ">>> onVideoSizeChanged");
        }
        if (v6.f4430b == null) {
            T6 t6 = new T6(v6.getContext());
            v6.f4430b = t6;
            t6.setAnchorView(v6);
            v6.setMediaController(v6.f4430b);
            v6.requestLayout();
            v6.requestFocus();
        }
    }

    public final void b() {
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("MediaRenderView", "Release the media render view");
        }
        stopPlayback();
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            ViewParent parent = viewGroup.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.c);
            }
            ViewParent parent2 = getParent();
            ViewGroup viewGroup3 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup3 != null) {
                viewGroup3.removeView(this);
            }
            setBackgroundColor(0);
            this.c = null;
        }
        setMediaController((MediaController) null);
        this.f4430b = null;
        U6 u6 = this.d;
        if (u6 != null) {
            C5810f5 f5Var2 = ((C5797e7) u6).a.f4492b;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("MraidMediaProcessor", ">>> onPlayerCompleted");
            }
            ViewGroup viewContainer = getViewContainer();
            if (viewContainer != null) {
                ViewParent parent3 = viewContainer.getParent();
                ViewGroup viewGroup4 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
                if (viewGroup4 != null) {
                    viewGroup4.removeView(viewContainer);
                }
            }
            setViewContainer((ViewGroup) null);
        }
    }

    public final int getCurrentAudioVolume() {
        return this.g;
    }

    @Nullable
    public final String getId() {
        return this.h;
    }

    @Nullable
    public final U6 getListener() {
        return this.d;
    }

    public final int getMCurrentPosition() {
        return this.k;
    }

    @Nullable
    public final String getPlaybackUrl() {
        return this.i;
    }

    public final int getPreviousPosition() {
        return this.j;
    }

    @Nullable
    public final ViewGroup getViewContainer() {
        return this.c;
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivityDestroyed(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        activity.getApplication().unregisterActivityLifecycleCallbacks(this);
    }

    public final void onActivityPaused(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivityResumed(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(bundle, "bundle");
    }

    public final void onActivityStarted(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        if (this.f.get() != null && C8255OooO0o0.OooO0o(this.f.get(), activity)) {
            this.e = false;
            start();
        }
    }

    public final void onActivityStopped(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        Activity activity2 = (Activity) this.f.get();
        if (activity2 != null && activity2.equals(activity)) {
            this.e = true;
            if (getCurrentPosition() != 0) {
                this.k = getCurrentPosition();
            }
            pause();
        }
    }

    public final void onCompletion(MediaPlayer mediaPlayer) {
        C8255OooO0o0.OooOOO0(mediaPlayer, CampaignEx.JSON_KEY_AD_MP);
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("MediaRenderView", ">>> onCompletion");
        }
    }

    public final boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
        C8255OooO0o0.OooOOO0(mediaPlayer, CampaignEx.JSON_KEY_AD_MP);
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).b("MediaRenderView", ">>> onError (" + i2 + ", " + i3 + ')');
        }
        b();
        return false;
    }

    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        getHolder().setSizeFromLayout();
    }

    public final void onPrepared(MediaPlayer mediaPlayer) {
        C5810f5 f5Var;
        C8255OooO0o0.OooOOO0(mediaPlayer, CampaignEx.JSON_KEY_AD_MP);
        C5810f5 f5Var2 = this.a;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a("MediaRenderView", ">>> onPrepared");
        }
        mediaPlayer.setOnVideoSizeChangedListener(new C6522OooO0OO(1, this));
        int i2 = this.k;
        if (i2 < getDuration()) {
            this.k = i2;
            seekTo(i2);
        }
        U6 u6 = this.d;
        if (!(u6 == null || (f5Var = ((C5797e7) u6).a.f4492b) == null)) {
            ((C5825g5) f5Var).a("MraidMediaProcessor", ">>> onPlayerPrepared");
        }
        start();
    }

    public final void onVisibilityChanged(View view, int i2) {
        Context d2;
        C8255OooO0o0.OooOOO0(view, "view");
        super.onVisibilityChanged(view, i2);
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("MediaRenderView", C0810OooO0o.OooO0Oo(">>> onVisibilityChanged (", i2, ')'));
        }
        if (i2 == 0 && (d2 = Kb.d()) != null) {
            setBackground(new BitmapDrawable(d2.getResources(), (Bitmap) null));
        }
    }

    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("MediaRenderView", C0810OooO0o.OooO0Oo(">>> onWindowVisibilityChanged (", i2, ')'));
        }
    }

    public final void pause() {
        C5810f5 f5Var = this.a;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("MediaRenderView", "Pause media playback");
        }
        super.pause();
    }

    public final void setAudioMuted(boolean z) {
    }

    public final void setCurrentAudioVolume(int i2) {
        this.g = i2;
    }

    public final void setId(@Nullable String str) {
        this.h = str;
    }

    public final void setListener(@Nullable U6 u6) {
        this.d = u6;
    }

    public final void setMCurrentPosition(int i2) {
        this.k = i2;
    }

    public final void setPlaybackData(@NotNull String str) {
        String str2;
        C8255OooO0o0.OooOOO0(str, "url");
        byte[] bytes = str.getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bytes) {
            if (((byte) (b2 & Byte.MIN_VALUE)) > 0) {
                sb.append("%");
                char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
                sb.append(new String(new char[]{cArr[(b2 >> 4) & 15], cArr[(byte) (b2 & 15)]}));
            } else {
                sb.append((char) b2);
            }
        }
        try {
            String sb2 = sb.toString();
            C8255OooO0o0.OooOO0o(sb2, "toString(...)");
            byte[] bytes2 = sb2.getBytes(eyd3OXAZgV.HISPj7KHQ7);
            C8255OooO0o0.OooOO0o(bytes2, "this as java.lang.String).getBytes(charset)");
            str2 = new String(bytes2, eyd3OXAZgV.eyd3OXAZgV);
        } catch (UnsupportedEncodingException unused) {
            str2 = "";
        }
        this.i = str2;
        this.h = "anonymous";
    }

    public final void setPlaybackUrl(@Nullable String str) {
        this.i = str;
    }

    public final void setPlayerPrepared(boolean z) {
    }

    public final void setPreviousPosition(int i2) {
        this.j = i2;
    }

    public final void setViewContainer(@Nullable ViewGroup viewGroup) {
        this.c = viewGroup;
    }

    public final void start() {
        if (!this.e) {
            C5810f5 f5Var = this.a;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("MediaRenderView", "Start media playback");
            }
            super.start();
        }
    }

    public final void a() {
        setVideoPath(this.i);
        setOnCompletionListener(this);
        setOnPreparedListener(this);
        setOnErrorListener(this);
        if (this.f4430b == null) {
            T6 t6 = new T6(getContext());
            this.f4430b = t6;
            t6.setAnchorView(this);
            setMediaController(this.f4430b);
        }
    }
}
