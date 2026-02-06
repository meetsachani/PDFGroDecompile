package com.inmobi.media;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.ProgressBar;
import androidx.core.app.NotificationCompat;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import oOOO0O0O.o0oo0OOO.C6522OooO0OO;
import oOOO0O0O.o0oo0OOO.C6523OooO0Oo;
import oOOO0O0O.o0oo0OOO.C6524OooO0o;
import oOOO0O0O.o0oo0OOO.C6525OooO0o0;
import oOOO0O0O.o0oo0OOO.C6526OooO0oO;
import oOOO0O0O.o0oo0OOO.C6527OooO0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class L8 extends TextureView implements MediaController.MediaPlayerControl {
    public static final String C = "L8";
    public final MediaPlayer.OnErrorListener A;
    public final K8 B;
    public Uri a;

    /* renamed from: b  reason: collision with root package name */
    public Surface f4378b;
    public C5828g8 c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h = Integer.MIN_VALUE;
    public H8 i;
    public G8 j;
    public F8 k;
    public boolean l;
    public I8 m;
    public E8 n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public Handler s;
    public boolean t;
    public final F7 u;
    public MediaPlayer.OnVideoSizeChangedListener v;
    public final J8 w;
    public final MediaPlayer.OnCompletionListener x;
    public final MediaPlayer.OnInfoListener y;
    public final MediaPlayer.OnBufferingUpdateListener z;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public L8(Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        Context context2 = getContext();
        C8255OooO0o0.OooOO0o(context2, "getContext(...)");
        this.u = new F7(context2, this);
        requestLayout();
        invalidate();
        this.v = new C6522OooO0OO(0, this);
        this.w = new J8(this);
        this.x = new C6523OooO0Oo(this);
        this.y = new C6525OooO0o0(this);
        this.z = new C6524OooO0o(this);
        this.A = new C6526OooO0oO(this);
        this.B = new K8(this);
    }

    public static final void a(L8 l8, MediaPlayer mediaPlayer) {
        C8255OooO0o0.OooOOO0(l8, "this$0");
        try {
            l8.d();
        } catch (Exception e2) {
            C8255OooO0o0.OooOO0o(C, "TAG");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public static final boolean b(L8 l8, MediaPlayer mediaPlayer, int i2, int i3) {
        C8255OooO0o0.OooOOO0(l8, "this$0");
        if (3 != i2) {
            return true;
        }
        l8.a(8, 8);
        return true;
    }

    public static final void c(L8 l8, MediaPlayer mediaPlayer, int i2, int i3) {
        C8255OooO0o0.OooOOO0(l8, "this$0");
        l8.e = mediaPlayer.getVideoWidth();
        int videoHeight = mediaPlayer.getVideoHeight();
        l8.f = videoHeight;
        if (l8.e != 0 && videoHeight != 0) {
            l8.requestLayout();
        }
    }

    private final void setVideoPath(String str) {
        setVideoURI(Uri.parse(str));
    }

    private final void setVideoURI(Uri uri) {
        this.a = uri;
        e();
        requestLayout();
        invalidate();
    }

    public final boolean canPause() {
        return this.p;
    }

    public final boolean canSeekBackward() {
        return this.q;
    }

    public final boolean canSeekForward() {
        return this.r;
    }

    public final void d() {
        C5828g8 g8Var = this.c;
        if (g8Var != null) {
            g8Var.a = 5;
        }
        if (g8Var != null) {
            g8Var.f4500b = 5;
        }
        E8 e8 = this.n;
        if (e8 != null) {
            e8.c();
        }
        I8 i8 = this.m;
        if (i8 != null) {
            i8.removeMessages(1);
        }
        Object tag = getTag();
        if (tag instanceof C8) {
            C8 c8 = (C8) tag;
            Object obj = c8.t.get("didCompleteQ4");
            C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (!((Boolean) obj).booleanValue()) {
                c8.t.put("didCompleteQ4", Boolean.TRUE);
                H8 h8 = this.i;
                if (h8 != null) {
                    ((Z7) h8).a((byte) 3);
                }
            }
            c8.t.put("didSignalVideoCompleted", Boolean.TRUE);
            HashMap hashMap = c8.t;
            if (hashMap != null) {
                Boolean bool = Boolean.FALSE;
                hashMap.put("didCompleteQ1", bool);
                hashMap.put("didCompleteQ2", bool);
                hashMap.put("didCompleteQ3", bool);
                hashMap.put("didPause", bool);
                hashMap.put("didStartPlaying", bool);
                hashMap.put("didQ4Fire", bool);
            }
            if (c8.B) {
                start();
                return;
            }
            this.u.a();
            Object obj2 = c8.t.get("isFullScreen");
            C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj2).booleanValue()) {
                a(8, 0);
            }
        }
    }

    public final void e() {
        E8 mediaController;
        byte b2;
        C5828g8 g8Var;
        if (this.a != null && this.f4378b != null) {
            if (this.c == null) {
                Object tag = getTag();
                C8 c8 = tag instanceof C8 ? (C8) tag : null;
                if (c8 != null) {
                    Object obj = c8.t.get("placementType");
                    C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.Byte");
                    b2 = ((Byte) obj).byteValue();
                } else {
                    b2 = 1;
                }
                if (1 == b2) {
                    g8Var = new C5828g8();
                } else {
                    Object obj2 = C5828g8.d;
                    g8Var = C5813f8.a();
                }
                this.c = g8Var;
                int i2 = this.d;
                if (i2 != 0) {
                    g8Var.setAudioSessionId(i2);
                } else {
                    this.d = g8Var.getAudioSessionId();
                }
                try {
                    C5828g8 g8Var2 = this.c;
                    if (g8Var2 != null) {
                        Context applicationContext = getContext().getApplicationContext();
                        Uri uri = this.a;
                        C8255OooO0o0.OooOO0(uri);
                        g8Var2.setDataSource(applicationContext, uri, (Map) null);
                    }
                } catch (IOException unused) {
                    C5828g8 g8Var3 = this.c;
                    if (g8Var3 != null) {
                        g8Var3.a = -1;
                    }
                    if (g8Var3 != null) {
                        g8Var3.f4500b = -1;
                        return;
                    }
                    return;
                }
            }
            try {
                C5828g8 g8Var4 = this.c;
                if (g8Var4 != null) {
                    g8Var4.setOnPreparedListener(this.w);
                    g8Var4.setOnVideoSizeChangedListener(this.v);
                    g8Var4.setOnCompletionListener(this.x);
                    g8Var4.setOnErrorListener(this.A);
                    g8Var4.setOnInfoListener(this.y);
                    g8Var4.setOnBufferingUpdateListener(this.z);
                    g8Var4.setSurface(this.f4378b);
                }
                C5828g8 g8Var5 = this.c;
                if (g8Var5 != null) {
                    g8Var5.setAudioAttributes(this.u.e);
                }
                C5828g8 g8Var6 = this.c;
                if (g8Var6 != null) {
                    g8Var6.prepareAsync();
                }
                this.o = 0;
                C5828g8 g8Var7 = this.c;
                if (g8Var7 != null) {
                    g8Var7.a = 1;
                }
                if (!(g8Var7 == null || (mediaController = getMediaController()) == null)) {
                    mediaController.setMediaPlayer(this);
                    mediaController.setEnabled(a());
                    mediaController.d();
                }
                Object tag2 = getTag();
                if (tag2 instanceof C8) {
                    Object obj3 = ((C8) tag2).t.get("shouldAutoPlay");
                    C8255OooO0o0.OooOO0O(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                    if (((Boolean) obj3).booleanValue()) {
                        C5828g8 g8Var8 = this.c;
                        if (g8Var8 != null) {
                            g8Var8.f4500b = 3;
                        }
                    }
                    Object obj4 = ((C8) tag2).t.get("didCompleteQ4");
                    C8255OooO0o0.OooOO0O(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                    if (((Boolean) obj4).booleanValue()) {
                        a(8, 0);
                        return;
                    }
                }
                a(0, 0);
            } catch (Exception e2) {
                C5828g8 g8Var9 = this.c;
                if (g8Var9 != null) {
                    g8Var9.a = -1;
                }
                if (g8Var9 != null) {
                    g8Var9.f4500b = -1;
                }
                this.A.onError(g8Var9, 1, 0);
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            }
        }
    }

    public final void f() {
        Surface surface = this.f4378b;
        if (surface != null) {
            surface.release();
        }
        this.f4378b = null;
        g();
    }

    public final void g() {
        C5828g8 g8Var;
        I8 i8 = this.m;
        if (i8 != null) {
            i8.removeMessages(1);
        }
        F7 f7 = this.u;
        f7.a();
        f7.f = null;
        f7.g = null;
        Object tag = getTag();
        boolean z2 = tag instanceof C8;
        if (z2) {
            ((C8) tag).t.put("seekPosition", Integer.valueOf(getCurrentPosition()));
        }
        C5828g8 g8Var2 = this.c;
        if (g8Var2 != null) {
            g8Var2.a = 0;
        }
        if (g8Var2 != null) {
            g8Var2.f4500b = 0;
        }
        if (g8Var2 != null) {
            try {
                g8Var2.reset();
            } catch (Exception e2) {
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            }
        }
        C5828g8 g8Var3 = this.c;
        if (g8Var3 != null) {
            g8Var3.setOnPreparedListener((MediaPlayer.OnPreparedListener) null);
            g8Var3.setOnVideoSizeChangedListener((MediaPlayer.OnVideoSizeChangedListener) null);
            g8Var3.setOnCompletionListener((MediaPlayer.OnCompletionListener) null);
            g8Var3.setOnErrorListener((MediaPlayer.OnErrorListener) null);
            g8Var3.setOnInfoListener((MediaPlayer.OnInfoListener) null);
            g8Var3.setOnBufferingUpdateListener((MediaPlayer.OnBufferingUpdateListener) null);
        }
        if (z2) {
            Object obj = ((C8) tag).t.get("placementType");
            C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.Byte");
            if (((Byte) obj).byteValue() == 0 && (g8Var = this.c) != null) {
                g8Var.a();
            }
        } else {
            C5828g8 g8Var4 = this.c;
            if (g8Var4 != null) {
                g8Var4.a();
            }
        }
        C8255OooO0o0.OooOO0o(C, "TAG");
        this.c = null;
    }

    @NotNull
    public final F7 getAudioFocusManager$media_release() {
        return this.u;
    }

    public int getAudioSessionId() {
        if (this.d == 0) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.d = mediaPlayer.getAudioSessionId();
            mediaPlayer.release();
        }
        return this.d;
    }

    public int getBufferPercentage() {
        if (this.c != null) {
            return this.o;
        }
        return 0;
    }

    public int getCurrentPosition() {
        C5828g8 g8Var = this.c;
        if (g8Var == null || !a()) {
            return 0;
        }
        return g8Var.getCurrentPosition();
    }

    public int getDuration() {
        C5828g8 g8Var = this.c;
        if (g8Var == null || !a()) {
            return -1;
        }
        return g8Var.getDuration();
    }

    public final int getLastVolume() {
        return this.h;
    }

    @NotNull
    public final MediaPlayer.OnVideoSizeChangedListener getMSizeChangedListener() {
        return this.v;
    }

    @Nullable
    public final E8 getMediaController() {
        return this.n;
    }

    @Nullable
    public final C5828g8 getMediaPlayer() {
        return this.c;
    }

    public final boolean getPauseScheduled() {
        return this.t;
    }

    @Nullable
    public final G8 getPlaybackEventListener() {
        return this.j;
    }

    @Nullable
    public final H8 getQuartileCompletedListener() {
        return this.i;
    }

    public final int getState() {
        C5828g8 g8Var = this.c;
        if (g8Var != null) {
            return g8Var.a;
        }
        return 0;
    }

    public final int getVideoVolume() {
        if (isPlaying()) {
            return this.g;
        }
        return -1;
    }

    public final int getVolume() {
        if (a()) {
            return this.g;
        }
        return -1;
    }

    public final void h() {
        C5828g8 g8Var = this.c;
        if (g8Var != null) {
            this.g = 0;
            g8Var.setVolume(0.0f, 0.0f);
            Object tag = getTag();
            if (tag instanceof C8) {
                ((C8) tag).t.put("currentMediaVolume", 0);
            }
        }
    }

    public final void i() {
        C5828g8 g8Var = this.c;
        if (g8Var != null) {
            this.g = 1;
            g8Var.setVolume(1.0f, 1.0f);
            Object tag = getTag();
            if (tag instanceof C8) {
                ((C8) tag).t.put("currentMediaVolume", 15);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r2.c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean isPlaying() {
        /*
            r2 = this;
            boolean r0 = r2.a()
            if (r0 == 0) goto L_0x0012
            com.inmobi.media.g8 r0 = r2.c
            if (r0 == 0) goto L_0x0012
            boolean r0 = r0.isPlaying()
            r1 = 1
            if (r0 != r1) goto L_0x0012
            goto L_0x0013
        L_0x0012:
            r1 = 0
        L_0x0013:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.L8.isPlaying():boolean");
    }

    public final void j() {
        C5828g8 g8Var;
        if (a() && (g8Var = this.c) != null && g8Var.isPlaying()) {
            C5828g8 g8Var2 = this.c;
            if (g8Var2 != null) {
                g8Var2.pause();
            }
            C5828g8 g8Var3 = this.c;
            if (g8Var3 != null) {
                g8Var3.seekTo(0);
            }
            this.u.a();
            Object tag = getTag();
            if (tag instanceof C8) {
                C8 c8 = (C8) tag;
                HashMap hashMap = c8.t;
                Boolean bool = Boolean.TRUE;
                hashMap.put("didPause", bool);
                c8.t.put("seekPosition", 0);
                c8.t.put("didCompleteQ4", bool);
            }
            C5828g8 g8Var4 = this.c;
            if (g8Var4 != null) {
                g8Var4.a = 4;
            }
            G8 g8 = this.j;
            if (g8 != null) {
                ((C5738a8) g8).a((byte) 4);
            }
        }
        C5828g8 g8Var5 = this.c;
        if (g8Var5 != null) {
            g8Var5.f4500b = 4;
        }
    }

    public final void k() {
        if (this.c == null) {
            return;
        }
        if (isPlaying()) {
            this.u.c();
        } else {
            i();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0058, code lost:
        if (r1 > r6) goto L_0x005a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r6, int r7) {
        /*
            r5 = this;
            int r0 = r5.e     // Catch:{ Exception -> 0x0079 }
            int r0 = android.view.View.getDefaultSize(r0, r6)     // Catch:{ Exception -> 0x0079 }
            int r1 = r5.f     // Catch:{ Exception -> 0x0079 }
            int r1 = android.view.View.getDefaultSize(r1, r7)     // Catch:{ Exception -> 0x0079 }
            int r2 = r5.e     // Catch:{ Exception -> 0x0079 }
            if (r2 <= 0) goto L_0x0075
            int r2 = r5.f     // Catch:{ Exception -> 0x0079 }
            if (r2 <= 0) goto L_0x0075
            int r0 = android.view.View.MeasureSpec.getMode(r6)     // Catch:{ Exception -> 0x0079 }
            int r6 = android.view.View.MeasureSpec.getSize(r6)     // Catch:{ Exception -> 0x0079 }
            int r1 = android.view.View.MeasureSpec.getMode(r7)     // Catch:{ Exception -> 0x0079 }
            int r7 = android.view.View.MeasureSpec.getSize(r7)     // Catch:{ Exception -> 0x0079 }
            r2 = 1073741824(0x40000000, float:2.0)
            if (r0 != r2) goto L_0x003c
            if (r1 != r2) goto L_0x003c
            int r0 = r5.e     // Catch:{ Exception -> 0x0079 }
            int r1 = r0 * r7
            int r2 = r5.f     // Catch:{ Exception -> 0x0079 }
            int r3 = r6 * r2
            if (r1 >= r3) goto L_0x0036
            int r3 = r3 / r0
            goto L_0x0073
        L_0x0036:
            if (r1 <= r3) goto L_0x005a
            int r0 = r1 / r2
        L_0x003a:
            r1 = r7
            goto L_0x0075
        L_0x003c:
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != r2) goto L_0x004e
            int r0 = r5.f     // Catch:{ Exception -> 0x0079 }
            int r0 = r0 * r6
            int r2 = r5.e     // Catch:{ Exception -> 0x0079 }
            int r0 = r0 / r2
            if (r1 != r3) goto L_0x004b
            if (r0 <= r7) goto L_0x004b
            goto L_0x005a
        L_0x004b:
            r1 = r0
        L_0x004c:
            r0 = r6
            goto L_0x0075
        L_0x004e:
            if (r1 != r2) goto L_0x005e
            int r1 = r5.e     // Catch:{ Exception -> 0x0079 }
            int r1 = r1 * r7
            int r2 = r5.f     // Catch:{ Exception -> 0x0079 }
            int r1 = r1 / r2
            if (r0 != r3) goto L_0x005c
            if (r1 <= r6) goto L_0x005c
        L_0x005a:
            r1 = r7
            goto L_0x004c
        L_0x005c:
            r0 = r1
            goto L_0x003a
        L_0x005e:
            int r2 = r5.e     // Catch:{ Exception -> 0x0079 }
            int r4 = r5.f     // Catch:{ Exception -> 0x0079 }
            if (r1 != r3) goto L_0x006a
            if (r4 <= r7) goto L_0x006a
            int r1 = r7 * r2
            int r1 = r1 / r4
            goto L_0x006c
        L_0x006a:
            r1 = r2
            r7 = r4
        L_0x006c:
            if (r0 != r3) goto L_0x005c
            if (r1 <= r6) goto L_0x005c
            int r4 = r4 * r6
            int r3 = r4 / r2
        L_0x0073:
            r1 = r3
            goto L_0x004c
        L_0x0075:
            r5.setMeasuredDimension(r0, r1)     // Catch:{ Exception -> 0x0079 }
            goto L_0x0080
        L_0x0079:
            java.lang.String r6 = C
            java.lang.String r7 = "TAG"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r6, r7)
        L_0x0080:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.L8.onMeasure(int, int):void");
    }

    public final void pause() {
        C5828g8 g8Var;
        if (a() && (g8Var = this.c) != null && g8Var.isPlaying()) {
            C5828g8 g8Var2 = this.c;
            if (g8Var2 != null) {
                g8Var2.pause();
            }
            C5828g8 g8Var3 = this.c;
            if (g8Var3 != null) {
                g8Var3.a = 4;
            }
            this.u.a();
            Object tag = getTag();
            if (tag instanceof C8) {
                C8 c8 = (C8) tag;
                c8.t.put("didPause", Boolean.TRUE);
                c8.t.put("seekPosition", Integer.valueOf(getCurrentPosition()));
            }
            G8 g8 = this.j;
            if (g8 != null) {
                ((C5738a8) g8).a((byte) 2);
            }
        }
        C5828g8 g8Var4 = this.c;
        if (g8Var4 != null) {
            g8Var4.f4500b = 4;
        }
        this.t = false;
    }

    public final void seekTo(int i2) {
    }

    public final void setIsLockScreen(boolean z2) {
        this.l = z2;
    }

    public final void setLastVolume(int i2) {
        this.h = i2;
    }

    public final void setMSizeChangedListener(@NotNull MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        C8255OooO0o0.OooOOO0(onVideoSizeChangedListener, "<set-?>");
        this.v = onVideoSizeChangedListener;
    }

    public final void setMediaController(@Nullable E8 e8) {
        E8 mediaController;
        if (e8 != null) {
            this.n = e8;
            if (this.c != null && (mediaController = getMediaController()) != null) {
                mediaController.setMediaPlayer(this);
                mediaController.setEnabled(a());
                mediaController.d();
            }
        }
    }

    public final void setMediaErrorListener(@Nullable F8 f8) {
        this.k = f8;
    }

    public final void setPlaybackEventListener(@Nullable G8 g8) {
        this.j = g8;
    }

    public final void setQuartileCompletedListener(@Nullable H8 h8) {
        this.i = h8;
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0126  */
    /* JADX WARNING: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void start() {
        /*
            r10 = this;
            android.content.Context r0 = r10.getContext()
            java.lang.String r1 = "power"
            java.lang.Object r0 = r0.getSystemService(r1)
            java.lang.String r1 = "null cannot be cast to non-null type android.os.PowerManager"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r1)
            android.os.PowerManager r0 = (android.os.PowerManager) r0
            android.content.Context r1 = r10.getContext()
            java.lang.String r2 = "keyguard"
            java.lang.Object r1 = r1.getSystemService(r2)
            java.lang.String r2 = "null cannot be cast to non-null type android.app.KeyguardManager"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r2)
            android.app.KeyguardManager r1 = (android.app.KeyguardManager) r1
            boolean r1 = r1.isKeyguardLocked()
            boolean r0 = r0.isInteractive()
            boolean r2 = r10.a()
            java.lang.Object r3 = r10.getTag()
            boolean r4 = r3 instanceof com.inmobi.media.C8
            if (r4 == 0) goto L_0x0039
            com.inmobi.media.C8 r3 = (com.inmobi.media.C8) r3
            goto L_0x003a
        L_0x0039:
            r3 = 0
        L_0x003a:
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Boolean"
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L_0x0056
            java.util.HashMap r7 = r3.t
            java.lang.String r8 = "shouldAutoPlay"
            java.lang.Object r7 = r7.get(r8)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r7, r4)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x0054
            goto L_0x0056
        L_0x0054:
            r7 = r6
            goto L_0x0057
        L_0x0056:
            r7 = r5
        L_0x0057:
            r8 = 8
            if (r2 == 0) goto L_0x0060
            if (r7 != 0) goto L_0x0060
            r10.a((int) r8, (int) r6)
        L_0x0060:
            r9 = 3
            if (r2 == 0) goto L_0x0121
            if (r0 == 0) goto L_0x0121
            com.inmobi.media.g8 r0 = r10.c
            if (r0 == 0) goto L_0x0121
            boolean r0 = r0.isPlaying()
            if (r0 != 0) goto L_0x0121
            if (r7 == 0) goto L_0x0121
            boolean r0 = r10.l
            if (r0 != 0) goto L_0x0077
            if (r1 != 0) goto L_0x0121
        L_0x0077:
            java.lang.String r0 = "didCompleteQ4"
            if (r3 == 0) goto L_0x00a0
            java.util.HashMap r1 = r3.t
            java.lang.Object r1 = r1.get(r0)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r4)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 != 0) goto L_0x00a0
            java.util.HashMap r1 = r3.t
            java.lang.String r2 = "seekPosition"
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Int"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            goto L_0x00a1
        L_0x00a0:
            r1 = r6
        L_0x00a1:
            if (r3 == 0) goto L_0x00a8
            boolean r2 = r3.c()
            goto L_0x00a9
        L_0x00a8:
            r2 = r6
        L_0x00a9:
            if (r2 == 0) goto L_0x00b1
            com.inmobi.media.F7 r2 = r10.u
            r2.c()
            goto L_0x00b4
        L_0x00b1:
            r10.c()
        L_0x00b4:
            boolean r2 = r10.a()
            if (r2 == 0) goto L_0x00c1
            com.inmobi.media.g8 r2 = r10.c
            if (r2 == 0) goto L_0x00c1
            r2.seekTo(r1)
        L_0x00c1:
            com.inmobi.media.g8 r1 = r10.c
            if (r1 == 0) goto L_0x00c8
            r1.start()
        L_0x00c8:
            com.inmobi.media.g8 r1 = r10.c
            if (r1 != 0) goto L_0x00cd
            goto L_0x00cf
        L_0x00cd:
            r1.a = r9
        L_0x00cf:
            r10.a((int) r8, (int) r8)
            if (r3 == 0) goto L_0x011a
            java.util.HashMap r1 = r3.t
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r1.put(r0, r2)
            java.util.HashMap r0 = r3.t
            java.lang.String r1 = "didPause"
            java.lang.Object r0 = r0.get(r1)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r0, r4)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x00fd
            com.inmobi.media.G8 r0 = r10.j
            if (r0 == 0) goto L_0x00f7
            com.inmobi.media.a8 r0 = (com.inmobi.media.C5738a8) r0
            r0.a(r9)
        L_0x00f7:
            java.util.HashMap r0 = r3.t
            r0.put(r1, r2)
            goto L_0x0106
        L_0x00fd:
            com.inmobi.media.G8 r0 = r10.j
            if (r0 == 0) goto L_0x0106
            com.inmobi.media.a8 r0 = (com.inmobi.media.C5738a8) r0
            r0.a(r5)
        L_0x0106:
            com.inmobi.media.I8 r0 = r10.m
            if (r0 == 0) goto L_0x0111
            boolean r0 = r0.hasMessages(r5)
            if (r0 != 0) goto L_0x0111
            r6 = r5
        L_0x0111:
            if (r6 == 0) goto L_0x011a
            com.inmobi.media.I8 r0 = r10.m
            if (r0 == 0) goto L_0x011a
            r0.sendEmptyMessage(r5)
        L_0x011a:
            com.inmobi.media.E8 r0 = r10.n
            if (r0 == 0) goto L_0x0121
            r0.d()
        L_0x0121:
            com.inmobi.media.g8 r0 = r10.c
            if (r0 != 0) goto L_0x0126
            goto L_0x0128
        L_0x0126:
            r0.f4500b = r9
        L_0x0128:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.L8.start():void");
    }

    public final void b() {
        try {
            if (this.a != null) {
                Kb.a((Runnable) new C6527OooO0oo(this, 1));
            }
        } catch (Exception unused) {
            C8255OooO0o0.OooOO0o(C, "TAG");
        }
    }

    public static final void b(L8 l8) {
        C8255OooO0o0.OooOOO0(l8, "this$0");
        l8.pause();
    }

    public final void c() {
        if (this.c != null) {
            this.u.a();
            h();
        }
    }

    public static final void a(L8 l8, MediaPlayer mediaPlayer, int i2) {
        C8255OooO0o0.OooOOO0(l8, "this$0");
        l8.o = i2;
    }

    public static final boolean a(L8 l8, MediaPlayer mediaPlayer, int i2, int i3) {
        C8255OooO0o0.OooOOO0(l8, "this$0");
        C8255OooO0o0.OooOO0o(C, "TAG");
        F8 f8 = l8.k;
        if (f8 != null) {
            C5753b8 b8Var = (C5753b8) f8;
            C6018t7 t7Var = b8Var.a.f4481b;
            if (!t7Var.t && (t7Var instanceof A8)) {
                try {
                    ((A8) t7Var).a(b8Var.f4465b, i2);
                } catch (Exception e2) {
                    C5783d8 d8Var = b8Var.a;
                    C5810f5 f5Var = d8Var.f;
                    if (f5Var != null) {
                        String str = d8Var.g;
                        ((C5825g5) f5Var).b(str, Ed.a(e2, C5871j6.a(str, "access$getTAG$p(...)", "SDK encountered unexpected error in handling the onVideoError event; ")));
                    }
                }
            }
        }
        C5828g8 g8Var = l8.c;
        if (g8Var != null) {
            g8Var.a = -1;
        }
        if (g8Var != null) {
            g8Var.f4500b = -1;
        }
        E8 e8 = l8.n;
        if (e8 != null) {
            e8.c();
        }
        l8.b();
        return true;
    }

    public static final void a(L8 l8) {
        C8255OooO0o0.OooOOO0(l8, "this$0");
        String valueOf = String.valueOf(l8.a);
        C5881k1 a2 = Db.a();
        a2.getClass();
        ArrayList a3 = R1.a(a2, "disk_uri=? ", new String[]{valueOf}, (String) null, (String) null, "created_ts DESC ", 1, 12);
        C5864j jVar = a3.isEmpty() ? null : (C5864j) a3.get(0);
        int nextInt = new Random().nextInt() & Integer.MAX_VALUE;
        long currentTimeMillis = System.currentTimeMillis();
        long currentTimeMillis2 = System.currentTimeMillis();
        if (jVar != null) {
            String str = jVar.f4515b;
            C8255OooO0o0.OooOOO0(str, "url");
            Db.a().a(new C5864j(nextInt, str, (String) null, 0, currentTimeMillis, currentTimeMillis2, System.currentTimeMillis(), 0));
        }
    }

    public final boolean a() {
        C5828g8 g8Var = this.c;
        if (g8Var == null) {
            return true;
        }
        int i2 = g8Var.a;
        if (i2 == -1 || i2 == 0 || i2 == 1) {
            return false;
        }
        return true;
    }

    public final void a(int i2) {
        if (!this.t && 4 != getState()) {
            if (this.s == null) {
                this.s = new Handler(Looper.getMainLooper());
            }
            if (i2 > 0) {
                this.t = true;
                c();
                Handler handler = this.s;
                if (handler != null) {
                    handler.postDelayed(new C6527OooO0oo(this, 0), (long) (i2 * 1000));
                    return;
                }
                return;
            }
            pause();
        }
    }

    public final void a(int i2, int i3) {
        if (this.c != null) {
            ViewParent parent = getParent();
            ImageView imageView = null;
            M8 m8 = parent instanceof M8 ? (M8) parent : null;
            ProgressBar progressBar = m8 != null ? m8.getProgressBar() : null;
            if (progressBar != null) {
                progressBar.setVisibility(i2);
            }
            ViewParent parent2 = getParent();
            M8 m82 = parent2 instanceof M8 ? (M8) parent2 : null;
            if (m82 != null) {
                imageView = m82.getPosterImage();
            }
            if (imageView != null) {
                imageView.setVisibility(i3);
            }
        }
    }
}
