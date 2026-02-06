package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.facebook.internal.C3570OooOOo0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0oo0OOO.C6554Oooo0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.f7  reason: case insensitive filesystem */
public final class C5812f7 {
    public final Ya a;

    /* renamed from: b  reason: collision with root package name */
    public final C5810f5 f4492b;
    public V6 c;
    public S6 d;
    public S6 e;
    public S6 f;

    public C5812f7(Ya ya, C5810f5 f5Var) {
        this.a = ya;
        this.f4492b = f5Var;
    }

    public static final boolean a(View view, MotionEvent motionEvent) {
        return true;
    }

    public static boolean b() {
        Context d2 = Kb.d();
        if (d2 == null) {
            return false;
        }
        Object systemService = d2.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
        return audioManager != null && audioManager.isWiredHeadsetOn();
    }

    public final void a(String str, Activity activity) {
        C8255OooO0o0.OooOOO0(str, "url");
        C8255OooO0o0.OooOOO0(activity, "activity");
        C5810f5 f5Var = this.f4492b;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("MraidMediaProcessor", "doPlayMedia");
        }
        V6 v6 = new V6(activity, this.f4492b);
        this.c = v6;
        v6.setPlaybackData(str);
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
        RelativeLayout.LayoutParams BsUTWEAMAI = C3038OoooO.BsUTWEAMAI(-1, -1, 13);
        V6 v62 = this.c;
        if (v62 != null) {
            v62.setLayoutParams(BsUTWEAMAI);
        }
        W6 w6 = new W6(activity);
        w6.setOnTouchListener(new C3570OooOOo0(4));
        w6.setBackgroundColor(-16777216);
        w6.addView(this.c);
        C5810f5 f5Var2 = this.f4492b;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a("MraidMediaProcessor", "adding media view on top");
        }
        viewGroup.addView(w6, new ViewGroup.LayoutParams(-1, -1));
        V6 v63 = this.c;
        if (v63 != null) {
            v63.setViewContainer(w6);
        }
        V6 v64 = this.c;
        if (v64 != null) {
            v64.requestFocus();
        }
        V6 v65 = this.c;
        if (v65 != null) {
            v65.setOnKeyListener(new C6554Oooo0O0(this));
        }
        V6 v66 = this.c;
        if (v66 != null) {
            v66.setListener(new C5797e7(this));
        }
        V6 v67 = this.c;
        if (v67 != null) {
            v67.a();
        }
    }

    public static final boolean a(C5812f7 f7Var, View view, int i, KeyEvent keyEvent) {
        C8255OooO0o0.OooOOO0(f7Var, "this$0");
        if (4 != i || keyEvent.getAction() != 0) {
            return false;
        }
        V6 v6 = f7Var.c;
        if (v6 == null) {
            return true;
        }
        v6.b();
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001a, code lost:
        r2 = r2.getRenderingConfig();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int a() {
        /*
            r4 = this;
            com.inmobi.media.f5 r0 = r4.f4492b
            if (r0 == 0) goto L_0x000d
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r1 = "MraidMediaProcessor"
            java.lang.String r2 = "deviceVolume"
            r0.c(r1, r2)
        L_0x000d:
            android.content.Context r0 = com.inmobi.media.Kb.d()
            r1 = -1
            if (r0 != 0) goto L_0x0015
            return r1
        L_0x0015:
            com.inmobi.media.Ya r2 = r4.a
            r3 = 0
            if (r2 == 0) goto L_0x0025
            com.inmobi.commons.core.configs.AdConfig$RenderingConfig r2 = r2.getRenderingConfig()
            if (r2 == 0) goto L_0x0025
            boolean r2 = r2.getEnablePubMuteControl()
            goto L_0x0026
        L_0x0025:
            r2 = r3
        L_0x0026:
            if (r2 == 0) goto L_0x002f
            boolean r2 = com.inmobi.media.Kb.o()
            if (r2 == 0) goto L_0x002f
            return r3
        L_0x002f:
            java.lang.String r2 = "audio"
            java.lang.Object r0 = r0.getSystemService(r2)
            boolean r2 = r0 instanceof android.media.AudioManager
            if (r2 == 0) goto L_0x003c
            android.media.AudioManager r0 = (android.media.AudioManager) r0
            goto L_0x003d
        L_0x003c:
            r0 = 0
        L_0x003d:
            if (r0 == 0) goto L_0x0044
            r1 = 3
            int r1 = r0.getStreamVolume(r1)
        L_0x0044:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5812f7.a():int");
    }
}
