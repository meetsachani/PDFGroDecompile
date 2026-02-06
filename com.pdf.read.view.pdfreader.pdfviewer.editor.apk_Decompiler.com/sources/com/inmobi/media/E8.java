package com.inmobi.media;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class E8 extends FrameLayout {
    public final String a = "E8";

    /* renamed from: b  reason: collision with root package name */
    public A8 f4347b;
    public final D8 c;
    public L8 d;
    public boolean e;
    public final C6014t3 f;
    public final C6014t3 g;
    public final ProgressBar h;
    public final RelativeLayout i;
    public boolean j;
    public final float k = N3.d().c;
    public final View.OnClickListener l;

    /* JADX WARNING: type inference failed for: r3v5, types: [android.graphics.drawable.Drawable] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public E8(android.content.Context r7, android.util.AttributeSet r8, int r9) {
        /*
            r6 = this;
            java.lang.String r0 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            r6.<init>(r7, r8, r9)
            java.lang.String r8 = "E8"
            r6.a = r8
            com.inmobi.media.O3 r8 = com.inmobi.media.N3.d()
            float r8 = r8.c
            r6.k = r8
            android.widget.RelativeLayout r8 = new android.widget.RelativeLayout
            r8.<init>(r7)
            r6.i = r8
            com.inmobi.media.t3 r9 = new com.inmobi.media.t3
            r0 = 9
            r1 = 0
            r9.<init>(r7, r0, r1)
            r6.f = r9
            com.inmobi.media.t3 r9 = new com.inmobi.media.t3
            r0 = 10
            r9.<init>(r7, r0, r1)
            r6.g = r9
            android.widget.ProgressBar r9 = new android.widget.ProgressBar
            r0 = 16842872(0x1010078, float:2.3693894E-38)
            r9.<init>(r7, r1, r0)
            r6.h = r9
            r7 = 1061997773(0x3f4ccccd, float:0.8)
            r9.setScaleY(r7)
            android.widget.RelativeLayout$LayoutParams r7 = new android.widget.RelativeLayout$LayoutParams
            r0 = -1
            r7.<init>(r0, r0)
            r6.addView(r8, r7)
            r7 = 0
            r8.setPadding(r7, r7, r7, r7)
            r6.a()
            android.widget.RelativeLayout$LayoutParams r2 = new android.widget.RelativeLayout$LayoutParams
            r3 = -2
            r2.<init>(r0, r3)
            r3 = 12
            r2.addRule(r3, r0)
            com.inmobi.media.O3 r3 = com.inmobi.media.N3.d()
            float r3 = r3.c
            r4 = -6
            float r4 = (float) r4
            float r4 = r4 * r3
            int r4 = (int) r4
            r5 = -8
            float r5 = (float) r5
            float r5 = r5 * r3
            int r3 = (int) r5
            r2.setMargins(r7, r4, r7, r3)
            android.graphics.drawable.Drawable r3 = r9.getProgressDrawable()
            boolean r4 = r3 instanceof android.graphics.drawable.LayerDrawable
            if (r4 == 0) goto L_0x0075
            r1 = r3
            android.graphics.drawable.LayerDrawable r1 = (android.graphics.drawable.LayerDrawable) r1
        L_0x0075:
            if (r1 == 0) goto L_0x0095
            android.graphics.drawable.Drawable r7 = r1.getDrawable(r7)
            android.graphics.PorterDuffColorFilter r3 = new android.graphics.PorterDuffColorFilter
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.SRC_IN
            r3.<init>(r0, r4)
            r7.setColorFilter(r3)
            r7 = 2
            android.graphics.drawable.Drawable r7 = r1.getDrawable(r7)
            android.graphics.PorterDuffColorFilter r0 = new android.graphics.PorterDuffColorFilter
            r1 = -327674(0xfffffffffffb0006, float:NaN)
            r0.<init>(r1, r4)
            r7.setColorFilter(r0)
        L_0x0095:
            r8.addView(r9, r2)
            com.inmobi.media.D8 r7 = new com.inmobi.media.D8
            r7.<init>(r6)
            r6.c = r7
            com.facebook.cWbN6pumKk r7 = new com.facebook.cWbN6pumKk
            r8 = 25
            r7.<init>(r6, r8)
            r6.l = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.E8.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public final void a() {
        int i2 = (int) (((float) 30) * this.k);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
        layoutParams.addRule(9, -1);
        layoutParams.addRule(12, -1);
        this.i.addView(this.f, layoutParams);
        this.f.setOnClickListener(this.l);
    }

    public final void b() {
        int i2 = (int) (((float) 30) * this.k);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
        layoutParams.addRule(9, -1);
        layoutParams.addRule(12, -1);
        this.i.addView(this.g, layoutParams);
        this.g.setOnClickListener(this.l);
    }

    public final void c() {
        if (this.e) {
            try {
                D8 d8 = this.c;
                if (d8 != null) {
                    d8.removeMessages(2);
                }
                setVisibility(8);
            } catch (IllegalArgumentException e2) {
                C8255OooO0o0.OooOO0o(this.a, "TAG");
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(new C5777d2(e2));
            }
            this.e = false;
        }
    }

    public final void d() {
        if (!this.e) {
            L8 l8 = this.d;
            if (l8 != null) {
                int currentPosition = l8.getCurrentPosition();
                int duration = l8.getDuration();
                if (duration != 0) {
                    this.h.setProgress((currentPosition * 100) / duration);
                }
            }
            this.e = true;
            L8 l82 = this.d;
            C8 c8 = null;
            Object tag = l82 != null ? l82.getTag() : null;
            if (tag instanceof C8) {
                c8 = (C8) tag;
            }
            if (c8 != null) {
                int i2 = 4;
                this.f.setVisibility(c8.A ? 0 : 4);
                ProgressBar progressBar = this.h;
                if (c8.C) {
                    i2 = 0;
                }
                progressBar.setVisibility(i2);
            }
            setVisibility(0);
        }
        D8 d8 = this.c;
        if (d8 != null) {
            d8.sendEmptyMessage(2);
        }
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        L8 l8;
        L8 l82;
        C8255OooO0o0.OooOOO0(keyEvent, NotificationCompat.CATEGORY_EVENT);
        int keyCode = keyEvent.getKeyCode();
        boolean z = keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 0;
        if (!(keyCode == 24 || keyCode == 25 || keyCode == 27)) {
            if (!(keyCode == 62 || keyCode == 79)) {
                if (keyCode != 164) {
                    if (keyCode != 85) {
                        if (keyCode != 86) {
                            if (keyCode == 126) {
                                if (z && (l82 = this.d) != null && !l82.isPlaying()) {
                                    L8 l83 = this.d;
                                    if (l83 != null) {
                                        l83.start();
                                    }
                                    d();
                                }
                                return true;
                            } else if (keyCode != 127) {
                                d();
                                return super.dispatchKeyEvent(keyEvent);
                            }
                        }
                        if (z && (l8 = this.d) != null && l8.isPlaying()) {
                            L8 l84 = this.d;
                            if (l84 != null) {
                                l84.pause();
                            }
                            d();
                        }
                        return true;
                    }
                }
            }
            if (z) {
                L8 l85 = this.d;
                if (l85 != null) {
                    if (l85.isPlaying()) {
                        l85.pause();
                    } else {
                        l85.start();
                    }
                }
                d();
            }
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @NotNull
    public final Map<View, FriendlyObstructionPurpose> getFriendlyViews() {
        ProgressBar progressBar = this.h;
        FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.VIDEO_CONTROLS;
        return HISPj7KHQ7.cWbN6pumKk(new Pair(progressBar, friendlyObstructionPurpose), new Pair(this.f, friendlyObstructionPurpose), new Pair(this.g, friendlyObstructionPurpose));
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C8255OooO0o0.OooOOO0(accessibilityEvent, NotificationCompat.CATEGORY_EVENT);
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(E8.class.getName());
    }

    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        C8255OooO0o0.OooOOO0(accessibilityNodeInfo, "info");
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(E8.class.getName());
    }

    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, "ev");
        L8 l8 = this.d;
        if (l8 == null || !l8.a()) {
            return false;
        }
        if (this.e) {
            c();
            return false;
        }
        d();
        return false;
    }

    public final void setMediaPlayer(@NotNull L8 l8) {
        C8255OooO0o0.OooOOO0(l8, "videoView");
        this.d = l8;
        Object tag = l8.getTag();
        C8 c8 = tag instanceof C8 ? (C8) tag : null;
        if (c8 != null && c8.A && !c8.c()) {
            this.j = true;
            this.i.removeView(this.g);
            this.i.removeView(this.f);
            b();
        }
    }

    public final void setVideoAd(@Nullable A8 a8) {
        this.f4347b = a8;
    }

    public static final void a(E8 e8, View view) {
        A8 a8;
        A8 a82;
        C8255OooO0o0.OooOOO0(e8, "this$0");
        L8 l8 = e8.d;
        if (l8 != null) {
            Object tag = l8.getTag();
            C8 c8 = tag instanceof C8 ? (C8) tag : null;
            if (e8.j) {
                L8 l82 = e8.d;
                if (l82 != null) {
                    l82.k();
                }
                e8.j = false;
                e8.i.removeView(e8.g);
                e8.i.removeView(e8.f);
                e8.a();
                if (c8 != null && (a82 = e8.f4347b) != null) {
                    try {
                        a82.i(c8);
                        c8.z = true;
                    } catch (Exception e2) {
                        C8255OooO0o0.OooOO0o(e8.a, "TAG");
                        C6058w5 w5Var = C6058w5.a;
                        C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
                    }
                }
            } else {
                L8 l83 = e8.d;
                if (l83 != null) {
                    l83.c();
                }
                e8.j = true;
                e8.i.removeView(e8.f);
                e8.i.removeView(e8.g);
                e8.b();
                if (c8 != null && (a8 = e8.f4347b) != null) {
                    try {
                        a8.e(c8);
                        c8.z = false;
                    } catch (Exception e3) {
                        C8255OooO0o0.OooOO0o(e8.a, "TAG");
                        C6058w5 w5Var2 = C6058w5.a;
                        C6058w5.d.a(C5765c5.a(e3, NotificationCompat.CATEGORY_EVENT));
                    }
                }
            }
        }
    }
}
