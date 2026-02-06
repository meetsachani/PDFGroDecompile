package com.inmobi.media;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.squareup.picasso.Callback;
import com.squareup.picasso.RequestCreator;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;

/* renamed from: com.inmobi.media.d9  reason: case insensitive filesystem */
public final class C5784d9 {
    public static final HashMap c = HISPj7KHQ7.cWbN6pumKk(new Pair(C5873j8.class, (byte) 0), new Pair(Ib.class, (byte) 1), new Pair(Hb.class, (byte) 2), new Pair(J7.class, (byte) 3), new Pair(ImageView.class, (byte) 6), new Pair(M8.class, (byte) 7), new Pair(P8.class, (byte) 4), new Pair(Button.class, (byte) 5), new Pair(C6019t8.class, (byte) 8), new Pair(Ya.class, (byte) 9), new Pair(C6071x4.class, (byte) 10));
    public static volatile WeakReference d;
    public static WeakReference e = new WeakReference((Object) null);
    public static int f = 1;
    public static int g = 1;
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f4482b;

    public C5784d9(Context context) {
        e = new WeakReference(context);
        W8 w8 = new W8(this);
        S8 s8 = new S8(this);
        C5754b9 b9Var = new C5754b9(this);
        X8 x8 = new X8(this);
        V8 v8 = new V8(this);
        U8 u8 = new U8(this);
        C5739a9 a9Var = new C5739a9(this);
        Y8 y8 = new Y8(this);
        T8 t8 = new T8(this);
        Z8 z8 = new Z8(this);
        C5769c9 c9Var = new C5769c9(this);
        this.f4482b = HISPj7KHQ7.cWbN6pumKk(new Pair((byte) 0, w8), new Pair((byte) 3, s8), new Pair((byte) 1, b9Var), new Pair((byte) 2, x8), new Pair((byte) 6, v8), new Pair((byte) 10, u8), new Pair((byte) 7, a9Var), new Pair((byte) 4, y8), new Pair((byte) 5, t8), new Pair((byte) 8, z8), new Pair((byte) 9, c9Var));
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0066, code lost:
        if (r0.equals(com.facebook.share.internal.ShareConstants.IMAGE_URL) == false) goto L_0x0093;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x007a, code lost:
        if (r0.equals("ICON") == false) goto L_0x0093;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x007d, code lost:
        r0 = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0093, code lost:
        r0 = -1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View a(android.content.Context r6, com.inmobi.media.D7 r7, com.inmobi.commons.core.configs.AdConfig r8) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            java.lang.String r0 = "asset"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r0)
            java.lang.String r0 = "adConfig"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            boolean r0 = r7 instanceof com.inmobi.media.H7
            r1 = -1
            r2 = 1
            if (r0 == 0) goto L_0x0033
            r0 = r7
            com.inmobi.media.H7 r0 = (com.inmobi.media.H7) r0
            boolean r3 = r0.C
            if (r3 == 0) goto L_0x001f
            r0 = 0
            goto L_0x0096
        L_0x001f:
            boolean r3 = r0.D
            if (r3 == 0) goto L_0x0030
            byte r0 = r0.z
            if (r0 != 0) goto L_0x0028
            goto L_0x002d
        L_0x0028:
            if (r0 != r2) goto L_0x002d
            r0 = 2
            goto L_0x0096
        L_0x002d:
            r0 = r2
            goto L_0x0096
        L_0x0030:
            r0 = 3
            goto L_0x0096
        L_0x0033:
            java.lang.String r0 = r7.c
            int r3 = r0.hashCode()
            switch(r3) {
                case 67056: goto L_0x008b;
                case 70564: goto L_0x007f;
                case 2241657: goto L_0x0074;
                case 2571565: goto L_0x0069;
                case 69775675: goto L_0x0060;
                case 79826725: goto L_0x0054;
                case 81665115: goto L_0x0049;
                case 1942407129: goto L_0x003d;
                default: goto L_0x003c;
            }
        L_0x003c:
            goto L_0x0093
        L_0x003d:
            java.lang.String r3 = "WEBVIEW"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0046
            goto L_0x0093
        L_0x0046:
            r0 = 9
            goto L_0x0096
        L_0x0049:
            java.lang.String r3 = "VIDEO"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0052
            goto L_0x0093
        L_0x0052:
            r0 = 7
            goto L_0x0096
        L_0x0054:
            java.lang.String r3 = "TIMER"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x005d
            goto L_0x0093
        L_0x005d:
            r0 = 8
            goto L_0x0096
        L_0x0060:
            java.lang.String r3 = "IMAGE"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x007d
            goto L_0x0093
        L_0x0069:
            java.lang.String r3 = "TEXT"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0072
            goto L_0x0093
        L_0x0072:
            r0 = 4
            goto L_0x0096
        L_0x0074:
            java.lang.String r3 = "ICON"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x007d
            goto L_0x0093
        L_0x007d:
            r0 = 6
            goto L_0x0096
        L_0x007f:
            java.lang.String r3 = "GIF"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0088
            goto L_0x0093
        L_0x0088:
            r0 = 10
            goto L_0x0096
        L_0x008b:
            java.lang.String r3 = "CTA"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L_0x0095
        L_0x0093:
            r0 = r1
            goto L_0x0096
        L_0x0095:
            r0 = 5
        L_0x0096:
            r3 = 0
            if (r1 != r0) goto L_0x009a
            return r3
        L_0x009a:
            java.util.HashMap r4 = r5.f4482b
            java.lang.Byte r0 = java.lang.Byte.valueOf(r0)
            java.lang.Object r0 = r4.get(r0)
            com.inmobi.media.R8 r0 = (com.inmobi.media.R8) r0
            if (r0 == 0) goto L_0x00dc
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r6)
            e = r3
            java.util.LinkedList r3 = r0.a
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x00c2
            int r1 = r0.f4417b
            int r1 = r1 + r2
            r0.f4417b = r1
            android.view.View r6 = r0.a((android.content.Context) r6)
        L_0x00c0:
            r3 = r6
            goto L_0x00d7
        L_0x00c2:
            int r6 = r0.c
            int r6 = r6 + r2
            r0.c = r6
            java.util.LinkedList r6 = r0.a
            java.lang.Object r6 = oOOO0O0O.oO0oO0.C8182OooOOOo.o0O0O00(r6)
            android.view.View r6 = (android.view.View) r6
            com.inmobi.media.d9 r2 = r0.d
            int r3 = r2.a
            int r3 = r3 + r1
            r2.a = r3
            goto L_0x00c0
        L_0x00d7:
            if (r3 == 0) goto L_0x00dc
            r0.a(r3, r7, r8)
        L_0x00dc:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5784d9.a(android.content.Context, com.inmobi.media.D7, com.inmobi.commons.core.configs.AdConfig):android.view.View");
    }

    public final void b(View view) {
        Byte b2 = (Byte) c.get(view.getClass());
        byte byteValue = b2 != null ? b2.byteValue() : -1;
        if (-1 == byteValue) {
            view.toString();
            return;
        }
        R8 r8 = (R8) this.f4482b.get(Byte.valueOf(byteValue));
        if (r8 != null) {
            if (this.a >= 300) {
                int i = 0;
                R8 r82 = null;
                for (Map.Entry value : this.f4482b.entrySet()) {
                    R8 r83 = (R8) value.getValue();
                    if (r83.a.size() > i) {
                        i = r83.a.size();
                        r82 = r83;
                    }
                }
                if (r82 != null && r82.a.size() > 0) {
                    C8182OooOOOo.o0O0O00(r82.a);
                }
            }
            r8.a(view);
        }
    }

    public static final void a(C5784d9 d9Var, Button button, D7 d7) {
        d9Var.getClass();
        E7 e7 = d7.d;
        C8255OooO0o0.OooOO0O(e7, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeCtaAsset.NativeCtaAssetStyle");
        K7 k7 = (K7) e7;
        button.setLayoutParams(new ViewGroup.LayoutParams(N8.a(k7.a.x), N8.a(k7.a.y)));
        Object obj = d7.e;
        button.setText(obj instanceof CharSequence ? (CharSequence) obj : null);
        button.setTextSize(1, (float) N8.a(k7.l));
        int parseColor = Color.parseColor("#ff000000");
        try {
            String str = k7.n;
            Locale locale = Locale.US;
            C8255OooO0o0.OooOO0o(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            parseColor = Color.parseColor(lowerCase);
        } catch (IllegalArgumentException e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e2));
        }
        button.setTextColor(parseColor);
        int parseColor2 = Color.parseColor("#00000000");
        try {
            parseColor2 = Color.parseColor(k7.a());
        } catch (IllegalArgumentException e3) {
            C6058w5 w5Var2 = C6058w5.a;
            C6058w5.d.a(new C5777d2(e3));
        }
        button.setBackgroundColor(parseColor2);
        button.setTextAlignment(4);
        button.setGravity(17);
        N8.a((TextView) button, k7.o);
        N8.a((View) button, (E7) k7);
    }

    public static final void a(C5784d9 d9Var, ImageView imageView, D7 d7) {
        int i;
        int i2;
        int i3;
        String str;
        d9Var.getClass();
        Object obj = d7.e;
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 != null) {
            int a2 = N8.a(d7.d.a.x);
            int a3 = N8.a(d7.d.a.y);
            String str3 = d7.d.g;
            if (C8255OooO0o0.OooO0o(str3, "aspectFit")) {
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            } else if (C8255OooO0o0.OooO0o(str3, "aspectFill")) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } else {
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            Context context = (Context) e.get();
            int i4 = 0;
            if (context != null && a2 > 0 && a3 > 0) {
                int length = str2.length() - 1;
                int i5 = 0;
                boolean z = false;
                while (i5 <= length) {
                    boolean z2 = C8255OooO0o0.OooOOo(str2.charAt(!z ? i5 : length), 32) <= 0;
                    if (!z) {
                        if (!z2) {
                            z = true;
                        } else {
                            i5++;
                        }
                    } else if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                }
                if (str2.subSequence(i5, length + 1).toString().length() > 0) {
                    R9 r9 = R9.a;
                    RequestCreator load = r9.a(context).load(str2);
                    Object a4 = r9.a((InvocationHandler) new Q8(context, imageView, d7));
                    C8255OooO0o0.OooOO0O(a4, "null cannot be cast to non-null type com.squareup.picasso.Callback");
                    load.into(imageView, (Callback) a4);
                    if (C8337OooOOo0.o00Oo0("cross_button", d7.f4341b, true) && ((str = d7.p) == null || str.length() == 0)) {
                        new Handler(Looper.getMainLooper()).postDelayed(new O8(context, imageView), 2000);
                    }
                }
            }
            H7 h7 = d7.r;
            if (h7 == null || !C8255OooO0o0.OooO0o("line", h7.d.e)) {
                i = 0;
                i3 = 0;
                i2 = 0;
            } else {
                E7 e7 = h7.d;
                int i6 = e7.c.x == d7.d.c.x ? 1 : 0;
                i3 = N8.a(e7.a.x) == N8.a(d7.d.a.x) + d7.d.c.x ? 1 : 0;
                i2 = N8.a(h7.d.c.y) == N8.a(d7.d.c.y) ? 1 : 0;
                if (N8.a(h7.d.a.y) == N8.a(d7.d.c.y) + N8.a(d7.d.a.y)) {
                    i4 = 1;
                }
                if (N8.a(h7.d.a.x) == N8.a(d7.d.a.x)) {
                    i = i4;
                    i3 = 1;
                    i4 = 1;
                } else {
                    i = i4;
                    i4 = i6;
                }
            }
            imageView.setPaddingRelative(i4, i2, i3, i);
            N8.a((View) imageView, d7.d);
        }
    }

    public static final void a(C5784d9 d9Var, TextView textView, D7 d7) {
        d9Var.getClass();
        E7 e7 = d7.d;
        C8255OooO0o0.OooOO0O(e7, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeTextAsset.NativeTextAssetStyle");
        C5918m8 m8Var = (C5918m8) e7;
        textView.setLayoutParams(new ViewGroup.LayoutParams(N8.a(m8Var.a.x), N8.a(m8Var.a.y)));
        Object obj = d7.e;
        textView.setText(obj instanceof CharSequence ? (CharSequence) obj : null);
        textView.setTypeface(Typeface.DEFAULT);
        byte b2 = m8Var.m;
        if (b2 == 0) {
            textView.setGravity(8388627);
        } else if (b2 == 1) {
            textView.setGravity(8388629);
        } else if (b2 == 2) {
            textView.setGravity(17);
        } else {
            textView.setGravity(8388627);
        }
        textView.setTextSize(1, (float) N8.a(m8Var.l));
        int parseColor = Color.parseColor("#ff000000");
        try {
            String str = m8Var.n;
            Locale locale = Locale.US;
            C8255OooO0o0.OooOO0o(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            C8255OooO0o0.OooOO0o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            parseColor = Color.parseColor(lowerCase);
        } catch (IllegalArgumentException e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e2));
        }
        textView.setTextColor(parseColor);
        int parseColor2 = Color.parseColor("#00000000");
        try {
            parseColor2 = Color.parseColor(m8Var.a());
        } catch (IllegalArgumentException e3) {
            C6058w5 w5Var2 = C6058w5.a;
            C6058w5.d.a(new C5777d2(e3));
        }
        textView.setBackgroundColor(parseColor2);
        textView.setTextAlignment(1);
        N8.a(textView, m8Var.o);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setHorizontallyScrolling(true);
        textView.setFocusable(true);
        textView.setFocusableInTouchMode(true);
        N8.a((View) textView, (E7) m8Var);
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        if ((view instanceof C5873j8) || (view instanceof J7)) {
            J7 j7 = (J7) view;
            if (j7.getChildCount() == 0) {
                b(view);
                return;
            }
            Stack stack = new Stack();
            stack.push(j7);
            while (!stack.isEmpty()) {
                J7 j72 = (J7) stack.pop();
                int childCount = j72.getChildCount();
                while (true) {
                    childCount--;
                    if (-1 >= childCount) {
                        break;
                    }
                    View childAt = j72.getChildAt(childCount);
                    j72.removeViewAt(childCount);
                    if (childAt instanceof J7) {
                        stack.push(childAt);
                    } else {
                        C8255OooO0o0.OooOO0(childAt);
                        b(childAt);
                    }
                }
                b(j72);
            }
            return;
        }
        b(view);
    }

    public static void a(C6019t8 t8Var, D7 d7) {
        long j;
        t8Var.setVisibility(4);
        C8255OooO0o0.OooOO0O(d7, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeTimerAsset");
        C5978q8 q8Var = (C5978q8) d7;
        C5963p8 p8Var = q8Var.x;
        C5948o8 o8Var = p8Var.a;
        C5948o8 o8Var2 = p8Var.f4554b;
        if (o8Var != null) {
            try {
                j = o8Var.a();
            } catch (Exception e2) {
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
                return;
            }
        } else {
            j = 0;
        }
        long a2 = o8Var2 != null ? o8Var2.a() : 0;
        if (a2 >= 0) {
            t8Var.setTimerValue(a2);
            new Handler(Looper.getMainLooper()).postDelayed(new C6530OooOO0o(10, (Object) q8Var, (Object) t8Var), j * ((long) 1000));
        }
    }

    public static final void a(C5978q8 q8Var, C6019t8 t8Var) {
        C8255OooO0o0.OooOOO0(q8Var, "$timerAsset");
        C8255OooO0o0.OooOOO0(t8Var, "$timerView");
        if (e.get() != null) {
            if (q8Var.y) {
                t8Var.setVisibility(0);
            }
            t8Var.d();
        }
    }
}
