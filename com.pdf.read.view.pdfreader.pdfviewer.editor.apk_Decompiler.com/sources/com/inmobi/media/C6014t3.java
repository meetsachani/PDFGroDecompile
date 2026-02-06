package com.inmobi.media;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.widget.ImageView;
import com.inmobi.ads.R;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0oo0OOO.C6561OoooO0;
import oOOO0O0O.o0oo0OOO.C6562OoooO00;
import oOOO0O0O.o0oo0OOO.C6563OoooO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.t3  reason: case insensitive filesystem */
public final class C6014t3 extends ImageView {
    public final byte a;

    /* renamed from: b  reason: collision with root package name */
    public final C5810f5 f4566b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0040, code lost:
        if (r11 == 8) goto L_0x0042;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x004d A[Catch:{ Exception -> 0x0071 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0073 A[Catch:{ Exception -> 0x0071 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C6014t3(android.content.Context r10, byte r11, com.inmobi.media.C5810f5 r12) {
        /*
            r9 = this;
            java.lang.String r0 = "CustomView"
            java.lang.String r1 = "null drawable id while creating button - "
            java.lang.String r2 = "new customView - "
            java.lang.String r3 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r3)
            r9.<init>(r10)
            r9.a = r11
            r9.f4566b = r12
            if (r11 != 0) goto L_0x0015
            goto L_0x0042
        L_0x0015:
            r10 = 1
            if (r11 != r10) goto L_0x0019
            goto L_0x0045
        L_0x0019:
            r10 = 2
            if (r11 != r10) goto L_0x001d
            goto L_0x002c
        L_0x001d:
            r10 = 3
            if (r11 != r10) goto L_0x0021
            goto L_0x002c
        L_0x0021:
            r10 = 4
            if (r11 != r10) goto L_0x0025
            goto L_0x002c
        L_0x0025:
            r10 = 5
            if (r11 != r10) goto L_0x0029
            goto L_0x002c
        L_0x0029:
            r10 = 6
            if (r11 != r10) goto L_0x0030
        L_0x002c:
            r10 = 30
        L_0x002e:
            r8 = r10
            goto L_0x0047
        L_0x0030:
            r10 = 9
            if (r11 != r10) goto L_0x0035
            goto L_0x0042
        L_0x0035:
            r10 = 10
            if (r11 != r10) goto L_0x003a
            goto L_0x0042
        L_0x003a:
            r10 = 7
            if (r11 != r10) goto L_0x003e
            goto L_0x0042
        L_0x003e:
            r10 = 8
            if (r11 != r10) goto L_0x0045
        L_0x0042:
            r10 = 15
            goto L_0x002e
        L_0x0045:
            r10 = 0
            goto L_0x002e
        L_0x0047:
            java.lang.Integer r10 = a(r11)     // Catch:{ Exception -> 0x0071 }
            if (r10 == 0) goto L_0x0073
            int r4 = r10.intValue()     // Catch:{ Exception -> 0x0071 }
            r3 = r9
            r5 = r8
            r6 = r8
            r7 = r8
            r3.a((int) r4, (int) r5, (int) r6, (int) r7, (int) r8)     // Catch:{ Exception -> 0x0071 }
            if (r12 == 0) goto L_0x009f
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0071 }
            r10.<init>(r2)     // Catch:{ Exception -> 0x0071 }
            r10.append(r11)     // Catch:{ Exception -> 0x0071 }
            java.lang.String r11 = " created"
            r10.append(r11)     // Catch:{ Exception -> 0x0071 }
            java.lang.String r10 = r10.toString()     // Catch:{ Exception -> 0x0071 }
            com.inmobi.media.g5 r12 = (com.inmobi.media.C5825g5) r12     // Catch:{ Exception -> 0x0071 }
            r12.c(r0, r10)     // Catch:{ Exception -> 0x0071 }
            goto L_0x009f
        L_0x0071:
            r10 = move-exception
            goto L_0x0087
        L_0x0073:
            if (r12 == 0) goto L_0x009f
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0071 }
            r10.<init>(r1)     // Catch:{ Exception -> 0x0071 }
            r10.append(r11)     // Catch:{ Exception -> 0x0071 }
            java.lang.String r10 = r10.toString()     // Catch:{ Exception -> 0x0071 }
            com.inmobi.media.g5 r12 = (com.inmobi.media.C5825g5) r12     // Catch:{ Exception -> 0x0071 }
            r12.b(r0, r10)     // Catch:{ Exception -> 0x0071 }
            goto L_0x009f
        L_0x0087:
            com.inmobi.media.f5 r11 = r9.f4566b
            if (r11 == 0) goto L_0x0092
            com.inmobi.media.g5 r11 = (com.inmobi.media.C5825g5) r11
            java.lang.String r12 = "exception while building customView"
            r11.a(r0, r12, r10)
        L_0x0092:
            com.inmobi.media.w5 r11 = com.inmobi.media.C6058w5.a
            java.lang.String r11 = "event"
            com.inmobi.media.d2 r10 = com.inmobi.media.C5765c5.a(r10, r11)
            com.inmobi.media.g6 r11 = com.inmobi.media.C6058w5.d
            r11.a((com.inmobi.media.C5777d2) r10)
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C6014t3.<init>(android.content.Context, byte, com.inmobi.media.f5):void");
    }

    public static Integer a(byte b2) {
        if (b2 == 0) {
            return Integer.valueOf(R.drawable.im_close_button);
        }
        if (b2 == 1) {
            return Integer.valueOf(R.drawable.im_close_transparent);
        }
        if (b2 == 2) {
            return Integer.valueOf(R.drawable.im_close_icon);
        }
        if (b2 == 3) {
            return Integer.valueOf(R.drawable.im_refresh);
        }
        if (b2 == 4) {
            return Integer.valueOf(R.drawable.im_back);
        }
        if (b2 == 5) {
            return Integer.valueOf(R.drawable.im_forward_active);
        }
        if (b2 == 6) {
            return Integer.valueOf(R.drawable.im_forward_inactive);
        }
        if (b2 == 9) {
            return Integer.valueOf(R.drawable.im_mute);
        }
        if (b2 == 10) {
            return Integer.valueOf(R.drawable.im_unmute);
        }
        if (b2 == 7) {
            return Integer.valueOf(R.drawable.im_play);
        }
        if (b2 == 8) {
            return Integer.valueOf(R.drawable.im_pause);
        }
        return null;
    }

    public final void a(int i, int i2, int i3, int i4, int i5) {
        if (E3.a.H()) {
            Icon.createWithResource(getContext(), i).loadDrawableAsync(getContext(), new C6561OoooO0(this, i2, i3, i4, i5), ((P6) C5914m4.d.getValue()).a);
        } else {
            ((ScheduledThreadPoolExecutor) C5914m4.c.getValue()).execute(new C6563OoooO0O(this, i, i2, i3, i4, i5));
        }
    }

    public static final void a(C6014t3 t3Var, int i, int i2, int i3, int i4, Drawable drawable) {
        C8255OooO0o0.OooOOO0(t3Var, "this$0");
        if (drawable == null) {
            C5810f5 f5Var = t3Var.f4566b;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("CustomView", C2371HISPj7KHQ7.OooO0o0(new StringBuilder("drawable for "), t3Var.a, " is null"));
                return;
            }
            return;
        }
        t3Var.setImageDrawable(drawable);
        t3Var.setPadding(i, i2, i3, i4);
    }

    public static final void a(C6014t3 t3Var, int i, int i2, int i3, int i4, int i5) {
        C8255OooO0o0.OooOOO0(t3Var, "this$0");
        Drawable drawable = Wja3o2vx62.getDrawable(t3Var.getContext(), i);
        if (drawable == null) {
            C5810f5 f5Var = t3Var.f4566b;
            if (f5Var != null) {
                ((C5825g5) f5Var).b("CustomView", C2371HISPj7KHQ7.OooO0o0(new StringBuilder("CustomView drawable for "), t3Var.a, " cannot be created"));
                return;
            }
            return;
        }
        t3Var.a(drawable, i2, i3, i4, i5);
    }

    public final void a(Drawable drawable, int i, int i2, int i3, int i4) {
        post(new C6562OoooO00(this, drawable, i, i2, i3, i4));
    }

    public static final void a(C6014t3 t3Var, Drawable drawable, int i, int i2, int i3, int i4) {
        C8255OooO0o0.OooOOO0(t3Var, "this$0");
        C8255OooO0o0.OooOOO0(drawable, "$drawable");
        t3Var.setImageDrawable(drawable);
        t3Var.setPadding(i, i2, i3, i4);
    }
}
