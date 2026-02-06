package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ExpandableListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ironsource.adqualitysdk.sdk.i.hk;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

public final class jg {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f2687 = 1;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f2688 = 0;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f2689 = 161;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static jg f2690;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private ig f2691 = new ig(-1, -1, -1, -1);

    /* renamed from: ｋ  reason: contains not printable characters */
    private Map<RelativeLayout, Object> f2692 = new WeakHashMap();

    /* renamed from: ﾒ  reason: contains not printable characters */
    private jn f2693;

    private jg() {
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ View.OnLayoutChangeListener m3639(jg jgVar, ViewGroup viewGroup) {
        int i = f2688 + 51;
        f2687 = i % 128;
        if (i % 2 != 0) {
            View.OnLayoutChangeListener r2 = jgVar.m3638(viewGroup);
            int i2 = f2688 + 41;
            f2687 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 93 / 0;
            }
            return r2;
        }
        jgVar.m3638(viewGroup);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ ViewGroup m3642(ViewGroup viewGroup, ViewGroup viewGroup2) {
        int i = f2687 + 61;
        f2688 = i % 128;
        if (i % 2 == 0) {
            ViewGroup r2 = m3653(viewGroup, viewGroup2);
            f2688 = (f2687 + 103) % 128;
            return r2;
        }
        m3653(viewGroup, viewGroup2);
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m3649(jg jgVar, MotionEvent motionEvent) {
        int i = f2687 + 109;
        f2688 = i % 128;
        int i2 = i % 2;
        jgVar.m3645(motionEvent);
        if (i2 != 0) {
            int i3 = 81 / 0;
        }
        f2687 = (f2688 + 3) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ void m3654(View view, hk.d dVar) {
        int i = f2687 + 67;
        f2688 = i % 128;
        int i2 = i % 2;
        m3640(view, dVar);
        if (i2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final synchronized void m3657() {
        int i = f2687 + 69;
        f2688 = i % 128;
        if (i % 2 != 0) {
            throw null;
        } else if (this.f2693 == null) {
            this.f2693 = new jn() {
                /* renamed from: ﻐ  reason: contains not printable characters */
                public final void m3662(View view) {
                }

                /* renamed from: ﻛ  reason: contains not printable characters */
                public final void m3663(View view) {
                    if (r.m4008().m4039()) {
                        jg.this.m3658();
                    } else if (view instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view;
                        if (viewGroup.getContext() instanceof Activity) {
                            viewGroup = jg.m3642(viewGroup, (ViewGroup) ((Activity) viewGroup.getContext()).findViewById(16908290));
                        }
                        jg jgVar = jg.this;
                        jg.m3641(jgVar, viewGroup, jg.m3639(jgVar, viewGroup));
                    }
                }
            };
            jj.m3689().m3695(this.f2693);
            f2687 = (f2688 + 57) % 128;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ void m3641(jg jgVar, ViewGroup viewGroup, View.OnLayoutChangeListener onLayoutChangeListener) {
        int i = f2687 + 49;
        f2688 = i % 128;
        int i2 = i % 2;
        jgVar.m3655(viewGroup, onLayoutChangeListener);
        if (i2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ void m3648(jg jgVar, ViewGroup viewGroup, View.OnLayoutChangeListener onLayoutChangeListener) {
        f2688 = (f2687 + 47) % 128;
        jgVar.m3651(viewGroup, onLayoutChangeListener);
        f2687 = (f2688 + 105) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m3650(jg jgVar, ig igVar) {
        int i = f2688 + 25;
        f2687 = i % 128;
        int i2 = i % 2;
        jgVar.m3647(igVar);
        if (i2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final synchronized void m3658() {
        try {
            if (this.f2693 != null) {
                Iterator<RelativeLayout> it2 = this.f2692.keySet().iterator();
                while (!(!it2.hasNext())) {
                    f2688 = (f2687 + 29) % 128;
                    ViewGroup next = it2.next();
                    ViewParent parent = next.getParent();
                    if (parent instanceof ViewGroup) {
                        f2687 = (f2688 + 41) % 128;
                        ((ViewGroup) parent).removeView(next);
                    }
                }
                this.f2692.clear();
                jj.m3689().m3696(this.f2693);
                this.f2693 = null;
            }
            int i = f2688 + 29;
            f2687 = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static synchronized jg m3643() {
        synchronized (jg.class) {
            try {
                if (f2690 == null) {
                    f2690 = new jg();
                    f2687 = (f2688 + 19) % 128;
                }
                jg jgVar = f2690;
                int i = f2687 + 87;
                f2688 = i % 128;
                if (i % 2 == 0) {
                    return jgVar;
                }
                int i2 = 46 / 0;
                return jgVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final synchronized ig m3656() {
        ig igVar;
        try {
            int i = f2688 + 81;
            f2687 = i % 128;
            if (i % 2 == 0) {
                igVar = this.f2691;
                int i2 = 75 / 0;
            } else {
                igVar = this.f2691;
            }
        } catch (Throwable th) {
            throw th;
        }
        return igVar;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private View.OnLayoutChangeListener m3638(final ViewGroup viewGroup) {
        AnonymousClass3 r0 = new View.OnLayoutChangeListener() {

            /* renamed from: ﻏ  reason: contains not printable characters */
            private static int f2698 = 1;

            /* renamed from: ﻛ  reason: contains not printable characters */
            private static int f2699 = 0;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static char f2700 = '\u0005';

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static char[] f2701 = {'G', 'l', 'o', 'b', 'a', 'T', 'u', 'c', 'h', 'L', 'i', 's', 't', 'e', 'n', 'r', 'S', 'v', 'E', ' ', 'y', 'C', 'g', 'H', 'I'};

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
            /* JADX WARNING: Failed to insert additional move for type inference */
            /* JADX WARNING: Multi-variable type inference failed */
            /* renamed from: ﾇ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String m3660(byte r8, java.lang.String r9, int r10) {
                /*
                    if (r9 == 0) goto L_0x0006
                    char[] r9 = r9.toCharArray()
                L_0x0006:
                    char[] r9 = (char[]) r9
                    java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
                    monitor-enter(r0)
                    char[] r1 = f2701     // Catch:{ all -> 0x001e }
                    char r2 = f2700     // Catch:{ all -> 0x001e }
                    char[] r3 = new char[r10]     // Catch:{ all -> 0x001e }
                    int r4 = r10 % 2
                    if (r4 == 0) goto L_0x0021
                    int r10 = r10 + -1
                    char r4 = r9[r10]     // Catch:{ all -> 0x001e }
                    int r4 = r4 - r8
                    char r4 = (char) r4     // Catch:{ all -> 0x001e }
                    r3[r10] = r4     // Catch:{ all -> 0x001e }
                    goto L_0x0021
                L_0x001e:
                    r8 = move-exception
                    goto L_0x00e8
                L_0x0021:
                    r4 = 1
                    if (r10 <= r4) goto L_0x00e1
                    r5 = 0
                    com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
                L_0x0027:
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    if (r5 >= r10) goto L_0x00e1
                    char r5 = r9[r5]     // Catch:{ all -> 0x001e }
                    com.ironsource.adqualitysdk.sdk.i.i.f2369 = r5     // Catch:{ all -> 0x001e }
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    int r5 = r5 + r4
                    char r5 = r9[r5]     // Catch:{ all -> 0x001e }
                    com.ironsource.adqualitysdk.sdk.i.i.f2367 = r5     // Catch:{ all -> 0x001e }
                    char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                    char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                    if (r5 != r6) goto L_0x004f
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                    int r6 = r6 - r8
                    char r6 = (char) r6     // Catch:{ all -> 0x001e }
                    r3[r5] = r6     // Catch:{ all -> 0x001e }
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    int r5 = r5 + r4
                    char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                    int r6 = r6 - r8
                    char r6 = (char) r6     // Catch:{ all -> 0x001e }
                    r3[r5] = r6     // Catch:{ all -> 0x001e }
                    goto L_0x00d9
                L_0x004f:
                    char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                    int r5 = r5 / r2
                    com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
                    char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                    int r5 = r5 % r2
                    com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
                    char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                    int r5 = r5 / r2
                    com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
                    char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                    int r5 = r5 % r2
                    com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                    if (r5 != r6) goto L_0x0092
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                    int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                    com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                    int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                    com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                    int r5 = r5 * r2
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                    int r5 = r5 + r6
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                    int r6 = r6 * r2
                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                    int r6 = r6 + r7
                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    char r5 = r1[r5]     // Catch:{ all -> 0x001e }
                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                    int r7 = r7 + 1
                    char r5 = r1[r6]     // Catch:{ all -> 0x001e }
                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                    goto L_0x00d9
                L_0x0092:
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                    if (r5 != r6) goto L_0x00c1
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                    int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                    com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                    int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                    com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                    int r5 = r5 * r2
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                    int r5 = r5 + r6
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                    int r6 = r6 * r2
                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                    int r6 = r6 + r7
                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    char r5 = r1[r5]     // Catch:{ all -> 0x001e }
                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                    int r7 = r7 + 1
                    char r5 = r1[r6]     // Catch:{ all -> 0x001e }
                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                    goto L_0x00d9
                L_0x00c1:
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                    int r5 = r5 * r2
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                    int r5 = r5 + r6
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                    int r6 = r6 * r2
                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                    int r6 = r6 + r7
                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    char r5 = r1[r5]     // Catch:{ all -> 0x001e }
                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                    int r7 = r7 + 1
                    char r5 = r1[r6]     // Catch:{ all -> 0x001e }
                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                L_0x00d9:
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    int r5 = r5 + 2
                    com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
                    goto L_0x0027
                L_0x00e1:
                    java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x001e }
                    r8.<init>(r3)     // Catch:{ all -> 0x001e }
                    monitor-exit(r0)     // Catch:{ all -> 0x001e }
                    return r8
                L_0x00e8:
                    monitor-exit(r0)
                    throw r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jg.AnonymousClass3.m3660(byte, java.lang.String, int):java.lang.String");
            }

            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = f2699 + 63;
                f2698 = i9 % 128;
                if (i9 % 2 == 0) {
                    r.m4008().m4039();
                    throw null;
                } else if (!r.m4008().m4039()) {
                    f2698 = (f2699 + 55) % 128;
                    try {
                        jg.m3641(jg.this, viewGroup, this);
                    } catch (Throwable th) {
                        kb.m3855(m3660((byte) (Process.getGidForName("") + 102), "\u0001\u0002\u0003\u0004\u0000\u0002\u0007\u0000\u0007\b\t\u0005\u000b\f\r\u000e\n\u000e\u0010\u0011\n\u0012\u000f\f\b\f", (ViewConfiguration.getTapTimeout() >> 16) + 26).intern(), m3660((byte) TextUtils.getOffsetBefore("", 0), "\u0013\u0010\u0011\u0000\u0010\u000f\u000b\n\u0011\u0004\u0013\u000e\u0000\u0018\u0001\u0007\u000b\u0016\t\u0003\f\u0018e", 22 - TextUtils.indexOf("", '0', 0)).intern(), th, false);
                    }
                }
            }
        };
        int i = f2687 + 49;
        f2688 = i % 128;
        if (i % 2 != 0) {
            int i2 = 6 / 0;
        }
        return r0;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static void m3640(View view, hk.d dVar) {
        f2687 = (f2688 + 95) % 128;
        jx.m3786(view, dVar);
        int i = f2687 + 95;
        f2688 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private synchronized void m3647(ig igVar) {
        int i = (f2688 + 23) % 128;
        f2687 = i;
        this.f2691 = igVar;
        int i2 = i + 45;
        f2688 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m3646(final ViewGroup viewGroup, final View.OnLayoutChangeListener onLayoutChangeListener) {
        final AnonymousClass2 r0 = new RelativeLayout(viewGroup.getContext()) {
            public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                jg.m3649(jg.this, motionEvent);
                return super.onInterceptTouchEvent(motionEvent);
            }
        };
        r0.setAlpha(0.0f);
        synchronized (this) {
            this.f2692.put(r0, new Object());
        }
        r0.setId(160766228);
        new Handler(Looper.getMainLooper()).post(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m3659() {
                viewGroup.addView(r0, new ViewGroup.LayoutParams(-1, -1));
                viewGroup.removeOnLayoutChangeListener(onLayoutChangeListener);
                viewGroup.addOnLayoutChangeListener(onLayoutChangeListener);
            }
        });
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private void m3651(final ViewGroup viewGroup, final View.OnLayoutChangeListener onLayoutChangeListener) {
        final AnonymousClass4 r0 = new hk.d() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final boolean m3661(hk hkVar, View view, MotionEvent motionEvent) {
                jg.m3649(jg.this, motionEvent);
                return true;
            }
        };
        new Handler(Looper.getMainLooper()).post(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m3664() {
                jg.m3654((View) viewGroup, r0);
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof ViewGroup) {
                        jg.m3648(jg.this, (ViewGroup) childAt, onLayoutChangeListener);
                    } else {
                        jg.m3654(childAt, r0);
                    }
                }
                viewGroup.removeOnLayoutChangeListener(onLayoutChangeListener);
                viewGroup.addOnLayoutChangeListener(onLayoutChangeListener);
            }
        });
        f2687 = (f2688 + 5) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static boolean m3652(ViewGroup viewGroup) {
        try {
            if (viewGroup.getChildCount() == 0) {
                int i = f2687 + 43;
                f2688 = i % 128;
                if (i % 2 != 0) {
                    return true;
                }
                return false;
            }
            int i2 = 0;
            while (i2 < viewGroup.getChildCount()) {
                int i3 = f2688 + 31;
                f2687 = i3 % 128;
                if (i3 % 2 == 0) {
                    boolean z = viewGroup.getChildAt(i2) instanceof TextView;
                    throw null;
                } else if (!(viewGroup.getChildAt(i2) instanceof TextView)) {
                    return false;
                } else {
                    i2++;
                }
            }
            return true;
        } catch (Throwable th) {
            n.m3958(m3644(26 - View.combineMeasuredStates(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0) + 26, View.MeasureSpec.getSize(0) + 263, "￡\u0006\t￼￻\u0006￮\t\u000f�\u0002￦\u0003\r\u000e￿\b￿\f￭￿\f\u0010\u0003�￿", false).intern(), m3644(15 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), 52 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getLongPressTimeout() >> 16) + 257, "\u0007\u000e\t\u000b\u0003\u0005\b\u0003￀\u0012\u000f\u0012\u0012￥\u0013\u0017\u0005\t￶\u0014\u0018\u0005￴￀\u0019\f\u000e\u000f￀\u0013\u000e\t\u0001\u0014\u000e\u000f\u0003￀\u0010\u0015\u000f\u0012￧\u0017\u0005\t￶￀\u0006\t￀", true).intern(), th);
            return false;
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.ViewParent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static android.view.ViewGroup m3653(android.view.ViewGroup r3, android.view.ViewGroup r4) {
        /*
            if (r4 != 0) goto L_0x0003
            return r3
        L_0x0003:
            r0 = r4
        L_0x0004:
            if (r4 == 0) goto L_0x002f
            android.view.ViewParent r1 = r4.getParent()
            if (r1 != r3) goto L_0x0024
            if (r0 != r4) goto L_0x0023
            int r3 = f2688
            int r3 = r3 + 87
            int r3 = r3 % 128
            f2687 = r3
            int r3 = r3 + 107
            int r0 = r3 % 128
            f2688 = r0
            int r3 = r3 % 2
            if (r3 != 0) goto L_0x0021
            return r4
        L_0x0021:
            r3 = 0
            throw r3
        L_0x0023:
            return r0
        L_0x0024:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L_0x002f
            r0 = r1
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r2 = r0
            r0 = r4
            r4 = r2
            goto L_0x0004
        L_0x002f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jg.m3653(android.view.ViewGroup, android.view.ViewGroup):android.view.ViewGroup");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m3645(MotionEvent motionEvent) {
        try {
            final MotionEvent obtain = MotionEvent.obtain(motionEvent);
            s.m4065(new it() {

                /* renamed from: ﻏ  reason: contains not printable characters */
                private static int f2710 = 1;

                /* renamed from: ﻐ  reason: contains not printable characters */
                private static int f2711 = 0;

                /* renamed from: ﻛ  reason: contains not printable characters */
                private static char[] f2712 = {'G', 'l', 'o', 'b', 'a', 'T', 'u', 'c', 'h', 'L', 'i', 's', 't', 'e', 'n', 'r', 'S', 'v', ' ', 'd', 'f', ':', '{', ',', '}', 'E', 'H', 'I', 'J', 'K', 'M', 'N', 'O', 'P', 'Q', 'R'};

                /* renamed from: ﾒ  reason: contains not printable characters */
                private static char f2713 = '\u0006';

                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
                /* JADX WARNING: Failed to insert additional move for type inference */
                /* JADX WARNING: Multi-variable type inference failed */
                /* renamed from: ﻛ  reason: contains not printable characters */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private static java.lang.String m3665(byte r8, java.lang.String r9, int r10) {
                    /*
                        if (r9 == 0) goto L_0x0006
                        char[] r9 = r9.toCharArray()
                    L_0x0006:
                        char[] r9 = (char[]) r9
                        java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
                        monitor-enter(r0)
                        char[] r1 = f2712     // Catch:{ all -> 0x001e }
                        char r2 = f2713     // Catch:{ all -> 0x001e }
                        char[] r3 = new char[r10]     // Catch:{ all -> 0x001e }
                        int r4 = r10 % 2
                        if (r4 == 0) goto L_0x0021
                        int r10 = r10 + -1
                        char r4 = r9[r10]     // Catch:{ all -> 0x001e }
                        int r4 = r4 - r8
                        char r4 = (char) r4     // Catch:{ all -> 0x001e }
                        r3[r10] = r4     // Catch:{ all -> 0x001e }
                        goto L_0x0021
                    L_0x001e:
                        r8 = move-exception
                        goto L_0x00e8
                    L_0x0021:
                        r4 = 1
                        if (r10 <= r4) goto L_0x00e1
                        r5 = 0
                        com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
                    L_0x0027:
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        if (r5 >= r10) goto L_0x00e1
                        char r5 = r9[r5]     // Catch:{ all -> 0x001e }
                        com.ironsource.adqualitysdk.sdk.i.i.f2369 = r5     // Catch:{ all -> 0x001e }
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        int r5 = r5 + r4
                        char r5 = r9[r5]     // Catch:{ all -> 0x001e }
                        com.ironsource.adqualitysdk.sdk.i.i.f2367 = r5     // Catch:{ all -> 0x001e }
                        char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                        char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                        if (r5 != r6) goto L_0x004f
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                        int r6 = r6 - r8
                        char r6 = (char) r6     // Catch:{ all -> 0x001e }
                        r3[r5] = r6     // Catch:{ all -> 0x001e }
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        int r5 = r5 + r4
                        char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                        int r6 = r6 - r8
                        char r6 = (char) r6     // Catch:{ all -> 0x001e }
                        r3[r5] = r6     // Catch:{ all -> 0x001e }
                        goto L_0x00d9
                    L_0x004f:
                        char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                        int r5 = r5 / r2
                        com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
                        char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                        int r5 = r5 % r2
                        com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
                        char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                        int r5 = r5 / r2
                        com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
                        char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                        int r5 = r5 % r2
                        com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                        if (r5 != r6) goto L_0x0092
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                        int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                        com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                        int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                        com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                        int r5 = r5 * r2
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                        int r5 = r5 + r6
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                        int r6 = r6 * r2
                        int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                        int r6 = r6 + r7
                        int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        char r5 = r1[r5]     // Catch:{ all -> 0x001e }
                        r3[r7] = r5     // Catch:{ all -> 0x001e }
                        int r7 = r7 + 1
                        char r5 = r1[r6]     // Catch:{ all -> 0x001e }
                        r3[r7] = r5     // Catch:{ all -> 0x001e }
                        goto L_0x00d9
                    L_0x0092:
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                        if (r5 != r6) goto L_0x00c1
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                        int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                        com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                        int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                        com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                        int r5 = r5 * r2
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                        int r5 = r5 + r6
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                        int r6 = r6 * r2
                        int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                        int r6 = r6 + r7
                        int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        char r5 = r1[r5]     // Catch:{ all -> 0x001e }
                        r3[r7] = r5     // Catch:{ all -> 0x001e }
                        int r7 = r7 + 1
                        char r5 = r1[r6]     // Catch:{ all -> 0x001e }
                        r3[r7] = r5     // Catch:{ all -> 0x001e }
                        goto L_0x00d9
                    L_0x00c1:
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                        int r5 = r5 * r2
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                        int r5 = r5 + r6
                        int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                        int r6 = r6 * r2
                        int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                        int r6 = r6 + r7
                        int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        char r5 = r1[r5]     // Catch:{ all -> 0x001e }
                        r3[r7] = r5     // Catch:{ all -> 0x001e }
                        int r7 = r7 + 1
                        char r5 = r1[r6]     // Catch:{ all -> 0x001e }
                        r3[r7] = r5     // Catch:{ all -> 0x001e }
                    L_0x00d9:
                        int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                        int r5 = r5 + 2
                        com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
                        goto L_0x0027
                    L_0x00e1:
                        java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x001e }
                        r8.<init>(r3)     // Catch:{ all -> 0x001e }
                        monitor-exit(r0)     // Catch:{ all -> 0x001e }
                        return r8
                    L_0x00e8:
                        monitor-exit(r0)
                        throw r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jg.AnonymousClass9.m3665(byte, java.lang.String, int):java.lang.String");
                }

                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m3666() {
                    try {
                        int round = Math.round(obtain.getRawX());
                        int round2 = Math.round(obtain.getRawY());
                        if (jy.m3808(round, round2)) {
                            jg.m3650(jg.this, new ig(round, round2, ju.m3768(), ju.m3767()));
                            int i = f2711 + 9;
                            f2710 = i % 128;
                            if (i % 2 == 0) {
                                throw null;
                            }
                            return;
                        }
                        String intern = m3665((byte) ((Process.myPid() >> 22) + 23), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u0003\u0007\b\t\n\u000b\u0006\r\u000e\u000f\u000e\u0010\u0011\u000e\u0010\u0010\u000b\r\u0013", 26 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern();
                        StringBuilder sb = new StringBuilder();
                        sb.append(m3665((byte) (Color.argb(0, 0, 0, 0) + 71), "\u0000\u0003\u0007\b\u0006\u0014\u000e\f\u000e\u000f\u0012\u0018\u0010\u000e\r\u0013\u000b\u0010\u0013\u0019\u0014\u0000\f\u0012\u0014\u0000\u0015\u0013\u0004\u0003\b\f\u0017\u0007\u0013\u0006¶¶\r\u0015\b\u0010\u0000\u0010\u0011\u0007\u0016\u0013Â", ExpandableListView.getPackedPositionChild(0) + 50).intern());
                        sb.append(round);
                        sb.append(m3665((byte) (View.resolveSizeAndState(0, 0, 0) + 60), "\u0012\u0013", 2 - TextUtils.indexOf("", "")).intern());
                        sb.append(round2);
                        sb.append(m3665((byte) (123 - TextUtils.getCapsMode("", 0, 0)), "ø", Color.alpha(0) + 1).intern());
                        n.m3961(intern, sb.toString());
                        f2710 = (f2711 + 35) % 128;
                    } catch (Throwable th) {
                        kb.m3855(m3665((byte) (24 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))), "\u0001\u0002\u0003\u0004\u0005\u0002\u0000\u0003\u0007\b\t\n\u000b\u0006\r\u000e\u000f\u000e\u0010\u0011\u000e\u0010\u0010\u000b\r\u0013", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 26).intern(), m3665((byte) (44 - View.combineMeasuredStates(0, 0)), "\u001b\r\u000e\u0003\f\u0015\b\u0010\u0014\u0000\u0011\u0002\u0000\b\b\t", 16 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern(), th, false);
                    }
                }
            });
            f2688 = (f2687 + 37) % 128;
        } catch (Throwable th) {
            kb.m3855(m3644((ViewConfiguration.getKeyRepeatDelay() >> 16) + 26, AndroidCharacter.getMirror('0') - 22, TextUtils.lastIndexOf("", '0') + 264, "￡\u0006\t￼￻\u0006￮\t\u000f�\u0002￦\u0003\r\u000e￿\b￿\f￭￿\f\u0010\u0003�￿", false).intern(), m3644(4 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 32 - (ViewConfiguration.getTapTimeout() >> 16), (ViewConfiguration.getJumpTapTimeout() >> 16) + 256, "\u0010\u0013\u0013￦￺\u0018\u0002\u0013￁\u0013\u0010￁￹\u0018\u0002\u0013￁\t\u0004\u0016\u0010\u0015￁\b\u000f\n\u0015\u0015\u0006\b￁\u0013", true).intern(), th, false);
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m3655(ViewGroup viewGroup, View.OnLayoutChangeListener onLayoutChangeListener) {
        int i = f2688 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
        f2687 = i % 128;
        if (i % 2 == 0) {
            int i2 = 57 / 0;
            if (viewGroup == null) {
                return;
            }
        } else if (viewGroup == null) {
            return;
        }
        if (!m3652(viewGroup)) {
            Activity r0 = ke.m3906(viewGroup);
            if (jl.m3707().m3708(r0)) {
                if (viewGroup.findViewById(160766228) == null) {
                    int i3 = f2688 + 25;
                    f2687 = i3 % 128;
                    if (i3 % 2 != 0) {
                        m3646(viewGroup, onLayoutChangeListener);
                        return;
                    } else {
                        m3646(viewGroup, onLayoutChangeListener);
                        throw null;
                    }
                }
            } else if (jl.m3707().m3710(r0)) {
                m3651(viewGroup, onLayoutChangeListener);
                f2688 = (f2687 + 59) % 128;
            }
            int i4 = f2687 + 49;
            f2688 = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3644(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.b.f694
            monitor-enter(r0)
            char[] r1 = new char[r7]     // Catch:{ all -> 0x002f }
            r2 = 0
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
        L_0x0010:
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            if (r3 >= r7) goto L_0x0031
            char r3 = r9[r3]     // Catch:{ all -> 0x002f }
            com.ironsource.adqualitysdk.sdk.i.b.f693 = r3     // Catch:{ all -> 0x002f }
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            int r4 = com.ironsource.adqualitysdk.sdk.i.b.f693     // Catch:{ all -> 0x002f }
            int r4 = r4 + r8
            char r4 = (char) r4     // Catch:{ all -> 0x002f }
            r1[r3] = r4     // Catch:{ all -> 0x002f }
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            char r4 = r1[r3]     // Catch:{ all -> 0x002f }
            int r5 = f2689     // Catch:{ all -> 0x002f }
            int r4 = r4 - r5
            char r4 = (char) r4     // Catch:{ all -> 0x002f }
            r1[r3] = r4     // Catch:{ all -> 0x002f }
            int r3 = r3 + 1
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r3     // Catch:{ all -> 0x002f }
            goto L_0x0010
        L_0x002f:
            r6 = move-exception
            goto L_0x0067
        L_0x0031:
            if (r6 <= 0) goto L_0x0048
            com.ironsource.adqualitysdk.sdk.i.b.f696 = r6     // Catch:{ all -> 0x002f }
            char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
            java.lang.System.arraycopy(r1, r2, r6, r2, r7)     // Catch:{ all -> 0x002f }
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
            int r9 = r7 - r8
            java.lang.System.arraycopy(r6, r2, r1, r9, r8)     // Catch:{ all -> 0x002f }
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
            int r9 = r7 - r8
            java.lang.System.arraycopy(r6, r8, r1, r2, r9)     // Catch:{ all -> 0x002f }
        L_0x0048:
            if (r10 == 0) goto L_0x0060
            char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
        L_0x004e:
            int r8 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            if (r8 >= r7) goto L_0x005f
            int r9 = r7 - r8
            int r9 = r9 + -1
            char r9 = r1[r9]     // Catch:{ all -> 0x002f }
            r6[r8] = r9     // Catch:{ all -> 0x002f }
            int r8 = r8 + 1
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r8     // Catch:{ all -> 0x002f }
            goto L_0x004e
        L_0x005f:
            r1 = r6
        L_0x0060:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002f }
            r6.<init>(r1)     // Catch:{ all -> 0x002f }
            monitor-exit(r0)     // Catch:{ all -> 0x002f }
            return r6
        L_0x0067:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jg.m3644(int, int, int, java.lang.String, boolean):java.lang.String");
    }
}
