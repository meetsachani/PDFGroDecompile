package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.HashMap;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public final class ih {

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static int f2401 = ((f2402 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128);

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static int f2402 = 1;

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static long f2403;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static long f2404;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static ih f2405;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static char[] f2406;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static final Object f2407 = new Object();

    /* renamed from: ﱡ  reason: contains not printable characters */
    private final Handler f2408;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private final Context f2409;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private boolean f2410 = true;

    /* renamed from: ｋ  reason: contains not printable characters */
    private final HashMap<String, ArrayList<e>> f2411 = new HashMap<>();

    /* renamed from: ﾇ  reason: contains not printable characters */
    private final HashMap<BroadcastReceiver, ArrayList<IntentFilter>> f2412 = new HashMap<>();

    /* renamed from: ﾒ  reason: contains not printable characters */
    private final ArrayList<d> f2413 = new ArrayList<>();

    public static class d {

        /* renamed from: ﻛ  reason: contains not printable characters */
        final ArrayList<e> f2415;

        /* renamed from: ｋ  reason: contains not printable characters */
        final Intent f2416;

        public d(Intent intent, ArrayList<e> arrayList) {
            this.f2416 = intent;
            this.f2415 = arrayList;
        }
    }

    public static class e {

        /* renamed from: ﮐ  reason: contains not printable characters */
        private static int f2417 = 1;

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static long f2418 = -5058332882042908242L;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static int f2419;

        /* renamed from: ｋ  reason: contains not printable characters */
        boolean f2420;

        /* renamed from: ﾇ  reason: contains not printable characters */
        final IntentFilter f2421;

        /* renamed from: ﾒ  reason: contains not printable characters */
        final BroadcastReceiver f2422;

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﻐ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m3439(java.lang.String r6, int r7) {
            /*
                if (r6 == 0) goto L_0x0006
                char[] r6 = r6.toCharArray()
            L_0x0006:
                char[] r6 = (char[]) r6
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.g.f2077
                monitor-enter(r0)
                com.ironsource.adqualitysdk.sdk.i.g.f2078 = r7     // Catch:{ all -> 0x002d }
                int r7 = r6.length     // Catch:{ all -> 0x002d }
                char[] r7 = new char[r7]     // Catch:{ all -> 0x002d }
                r1 = 0
                com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
            L_0x0013:
                int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
                int r2 = r6.length     // Catch:{ all -> 0x002d }
                if (r1 >= r2) goto L_0x002f
                char r2 = r6[r1]     // Catch:{ all -> 0x002d }
                int r3 = com.ironsource.adqualitysdk.sdk.i.g.f2078     // Catch:{ all -> 0x002d }
                int r3 = r3 * r1
                r2 = r2 ^ r3
                long r2 = (long) r2     // Catch:{ all -> 0x002d }
                long r4 = f2418     // Catch:{ all -> 0x002d }
                long r2 = r2 ^ r4
                int r2 = (int) r2     // Catch:{ all -> 0x002d }
                char r2 = (char) r2     // Catch:{ all -> 0x002d }
                r7[r1] = r2     // Catch:{ all -> 0x002d }
                int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
                int r1 = r1 + 1
                com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
                goto L_0x0013
            L_0x002d:
                r6 = move-exception
                goto L_0x0036
            L_0x002f:
                java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002d }
                r6.<init>(r7)     // Catch:{ all -> 0x002d }
                monitor-exit(r0)     // Catch:{ all -> 0x002d }
                return r6
            L_0x0036:
                monitor-exit(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ih.e.m3439(java.lang.String, int):java.lang.String");
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append(m3439("釼磄䏓⫦㗻Დ캵?", 59663 - View.combineMeasuredStates(0, 0)).intern());
            sb.append(this.f2422);
            sb.append(m3439("醎?׽侕릮⵲靘", View.MeasureSpec.makeMeasureSpec(0, 0) + 18973).intern());
            sb.append(this.f2421);
            String OooOOOo = C5436HISPj7KHQ7.OooOOOo(sb, m3439("釓", Color.alpha(0) + 60737));
            f2417 = (f2419 + 35) % 128;
            return OooOOOo;
        }
    }

    static {
        m3432();
    }

    private ih(Context context) {
        this.f2409 = context;
        this.f2408 = new Handler(context.getMainLooper()) {
            public final void handleMessage(Message message) {
                if (message.what != 1) {
                    super.handleMessage(message);
                } else {
                    ih.m3429(ih.this);
                }
            }
        };
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ void m3429(ih ihVar) {
        int i = f2402 + 59;
        f2401 = i % 128;
        int i2 = i % 2;
        ihVar.m3434();
        if (i2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3432() {
        f2404 = 4406068861374965067L;
        f2406 = new char[]{6249, 17321, 44966, 2993, 30603, 54174, 16280, 39828, 51172, 9140, 36841, 60383, 22495, 46037, 8089, 48861, 58745, 2416, 44400, 53572, 30019, 39250, 15644, 'A', 23444, 47002, 5004, 28595, 52157, 10218, 33709, 57297, 15324, 38866, 62375, 20404, 42996, 64515, 4220, 46168, 51300, 27763, 32891, 9319, 30795, 39944, 12370, 21565, 59425, 3117, 41009, 50376, 6352, 48275, 53483, 29933, 35050, 11506, 16527, 58497, 14469, 23787, 61603, 5309, 43188, 52554, 24898, 47923, 57540, 3259, 43167, 54435, 28852, 40124, 14496, 25739, 32977, 11476, 18682, 62692, 4336, 48372, 55310, 1090, 41044, 52333, 26667, 37950, 12324, 23626, 63562, 9222, 16444, 60541, 58975, 48554, 20900, 62898, 35213, 11651, 'c', 23446, 47002, 4992, 28603, 52156, 10168, 33720, 't', 23438, 47006, 4992, 26344, 15620, 53528, 29974, 2350, 44345, 16697, 58748, 47447, 23895, 61786, 38259, 10598, 52600};
        f2403 = -1139156583847797769L;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001c, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001e, code lost:
        if (r3 >= r1) goto L_0x0000;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        r4 = r2[r3];
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0029, code lost:
        if (r5 >= r4.f2415.size()) goto L_0x003f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002b, code lost:
        r4.f2415.get(r5).f2422.onReceive(r9.f2409, r4.f2416);
        r5 = r5 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003f, code lost:
        r3 = r3 + 1;
     */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void m3434() {
        /*
            r9 = this;
        L_0x0000:
            java.util.HashMap<android.content.BroadcastReceiver, java.util.ArrayList<android.content.IntentFilter>> r0 = r9.f2412
            monitor-enter(r0)
            java.util.ArrayList<com.ironsource.adqualitysdk.sdk.i.ih$d> r1 = r9.f2413     // Catch:{ all -> 0x000d }
            int r1 = r1.size()     // Catch:{ all -> 0x000d }
            if (r1 > 0) goto L_0x000f
            monitor-exit(r0)     // Catch:{ all -> 0x000d }
            return
        L_0x000d:
            r1 = move-exception
            goto L_0x0042
        L_0x000f:
            com.ironsource.adqualitysdk.sdk.i.ih$d[] r2 = new com.ironsource.adqualitysdk.sdk.i.ih.d[r1]     // Catch:{ all -> 0x000d }
            java.util.ArrayList<com.ironsource.adqualitysdk.sdk.i.ih$d> r3 = r9.f2413     // Catch:{ all -> 0x000d }
            r3.toArray(r2)     // Catch:{ all -> 0x000d }
            java.util.ArrayList<com.ironsource.adqualitysdk.sdk.i.ih$d> r3 = r9.f2413     // Catch:{ all -> 0x000d }
            r3.clear()     // Catch:{ all -> 0x000d }
            monitor-exit(r0)     // Catch:{ all -> 0x000d }
            r0 = 0
            r3 = r0
        L_0x001e:
            if (r3 >= r1) goto L_0x0000
            r4 = r2[r3]
            r5 = r0
        L_0x0023:
            java.util.ArrayList<com.ironsource.adqualitysdk.sdk.i.ih$e> r6 = r4.f2415
            int r6 = r6.size()
            if (r5 >= r6) goto L_0x003f
            java.util.ArrayList<com.ironsource.adqualitysdk.sdk.i.ih$e> r6 = r4.f2415
            java.lang.Object r6 = r6.get(r5)
            com.ironsource.adqualitysdk.sdk.i.ih$e r6 = (com.ironsource.adqualitysdk.sdk.i.ih.e) r6
            android.content.BroadcastReceiver r6 = r6.f2422
            android.content.Context r7 = r9.f2409
            android.content.Intent r8 = r4.f2416
            r6.onReceive(r7, r8)
            int r5 = r5 + 1
            goto L_0x0023
        L_0x003f:
            int r3 = r3 + 1
            goto L_0x001e
        L_0x0042:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ih.m3434():void");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m3435() {
        synchronized (this.f2412) {
            try {
                for (BroadcastReceiver r2 : new HashMap(this.f2412).keySet()) {
                    m3428(r2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final synchronized void m3438() {
        try {
            int i = f2401 + 7;
            f2402 = i % 128;
            if (i % 2 == 0) {
                this.f2410 = false;
            } else {
                this.f2410 = false;
            }
            m3435();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static ih m3430(Context context) {
        ih ihVar;
        synchronized (f2407) {
            try {
                if (f2405 == null) {
                    f2405 = new ih(context.getApplicationContext());
                }
                ihVar = f2405;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ihVar;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final synchronized void m3436() {
        int i = f2402 + 35;
        f2401 = i % 128;
        int i2 = i % 2;
        this.f2410 = true;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m3428(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f2412) {
            try {
                ArrayList remove = this.f2412.remove(broadcastReceiver);
                if (remove != null) {
                    for (int i = 0; i < remove.size(); i++) {
                        IntentFilter intentFilter = (IntentFilter) remove.get(i);
                        for (int i2 = 0; i2 < intentFilter.countActions(); i2++) {
                            String action = intentFilter.getAction(i2);
                            ArrayList arrayList = this.f2411.get(action);
                            if (arrayList != null) {
                                int i3 = 0;
                                while (i3 < arrayList.size()) {
                                    if (((e) arrayList.get(i3)).f2422 == broadcastReceiver) {
                                        arrayList.remove(i3);
                                        i3--;
                                    }
                                    i3++;
                                }
                                if (arrayList.size() <= 0) {
                                    this.f2411.remove(action);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m3433(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f2406[i2 + i3]) ^ (((long) i3) * f2403)) ^ ((long) c)));
                        a.f91 = i3 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:67:0x02d2, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x02d4, code lost:
        return false;
     */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean m3437(android.content.Intent r25) {
        /*
            r24 = this;
            r1 = r24
            r0 = r25
            java.lang.String r2 = "┇쾉输끨ꔷ侟灂攺࿪ぅ┤쿶迵끗ꔆ俹炽"
            r3 = 48
            char r4 = android.text.AndroidCharacter.getMirror(r3)
            r5 = 60029(0xea7d, float:8.4119E-41)
            int r4 = r4 + r5
            java.lang.String r2 = m3431(r2, r4)
            java.lang.String r2 = r2.intern()
            boolean r4 = r1.f2410
            r11 = 0
            if (r4 != 0) goto L_0x001e
            return r11
        L_0x001e:
            java.util.HashMap<android.content.BroadcastReceiver, java.util.ArrayList<android.content.IntentFilter>> r12 = r1.f2412
            monitor-enter(r12)
            java.lang.String r13 = r25.getAction()     // Catch:{ all -> 0x00bb }
            android.content.Context r4 = r1.f2409     // Catch:{ all -> 0x00bb }
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch:{ all -> 0x00bb }
            java.lang.String r14 = r0.resolveTypeIfNeeded(r4)     // Catch:{ all -> 0x00bb }
            android.net.Uri r15 = r25.getData()     // Catch:{ all -> 0x00bb }
            java.lang.String r10 = r25.getScheme()     // Catch:{ all -> 0x00bb }
            java.util.Set r16 = r25.getCategories()     // Catch:{ all -> 0x00bb }
            int r4 = r25.getFlags()     // Catch:{ all -> 0x00bb }
            r4 = r4 & 8
            if (r4 == 0) goto L_0x0046
            r17 = 1
            goto L_0x0048
        L_0x0046:
            r17 = r11
        L_0x0048:
            r18 = 0
            if (r17 == 0) goto L_0x00be
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00bb }
            r4.<init>()     // Catch:{ all -> 0x00bb }
            int r5 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x00bb }
            int r5 = r5 >> 8
            int r5 = r5 + 15
            java.lang.String r6 = ""
            java.lang.String r7 = ""
            int r6 = android.text.TextUtils.indexOf(r6, r7, r11)     // Catch:{ all -> 0x00bb }
            int r7 = android.graphics.ImageFormat.getBitsPerPixel(r11)     // Catch:{ all -> 0x00bb }
            int r7 = r7 + 6204
            char r7 = (char) r7     // Catch:{ all -> 0x00bb }
            java.lang.String r5 = m3433(r5, r6, r7)     // Catch:{ all -> 0x00bb }
            java.lang.String r5 = r5.intern()     // Catch:{ all -> 0x00bb }
            r4.append(r5)     // Catch:{ all -> 0x00bb }
            r4.append(r14)     // Catch:{ all -> 0x00bb }
            int r5 = android.graphics.drawable.Drawable.resolveOpacity(r11, r11)     // Catch:{ all -> 0x00bb }
            int r5 = 8 - r5
            int r6 = android.graphics.Color.rgb(r11, r11, r11)     // Catch:{ all -> 0x00bb }
            r7 = -16777201(0xffffffffff00000f, float:-1.7014149E38)
            int r7 = r7 - r6
            long r20 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x00bb }
            int r6 = (r20 > r18 ? 1 : (r20 == r18 ? 0 : -1))
            r8 = 48894(0xbefe, float:6.8515E-41)
            int r8 = r8 - r6
            char r6 = (char) r8     // Catch:{ all -> 0x00bb }
            java.lang.String r5 = m3433(r5, r7, r6)     // Catch:{ all -> 0x00bb }
            java.lang.String r5 = r5.intern()     // Catch:{ all -> 0x00bb }
            r4.append(r5)     // Catch:{ all -> 0x00bb }
            r4.append(r10)     // Catch:{ all -> 0x00bb }
            java.lang.String r5 = "╫瞳考튮潾맖쪵朏놝쉰᲍"
            int r6 = android.graphics.ImageFormat.getBitsPerPixel(r11)     // Catch:{ all -> 0x00bb }
            int r6 = 21142 - r6
            java.lang.String r5 = m3431(r5, r6)     // Catch:{ all -> 0x00bb }
            java.lang.String r5 = r5.intern()     // Catch:{ all -> 0x00bb }
            r4.append(r5)     // Catch:{ all -> 0x00bb }
            r4.append(r0)     // Catch:{ all -> 0x00bb }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x00bb }
            android.util.Log.v(r2, r4)     // Catch:{ all -> 0x00bb }
            goto L_0x00be
        L_0x00bb:
            r0 = move-exception
            goto L_0x02d5
        L_0x00be:
            java.util.HashMap<java.lang.String, java.util.ArrayList<com.ironsource.adqualitysdk.sdk.i.ih$e>> r4 = r1.f2411     // Catch:{ all -> 0x00bb }
            java.lang.String r5 = r25.getAction()     // Catch:{ all -> 0x00bb }
            java.lang.Object r4 = r4.get(r5)     // Catch:{ all -> 0x00bb }
            r8 = r4
            java.util.ArrayList r8 = (java.util.ArrayList) r8     // Catch:{ all -> 0x00bb }
            if (r8 == 0) goto L_0x02d3
            if (r17 == 0) goto L_0x00fe
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00bb }
            r4.<init>()     // Catch:{ all -> 0x00bb }
            long r5 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x00bb }
            int r5 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            int r5 = r5 + 12
            java.lang.String r6 = ""
            int r6 = android.os.Process.getGidForName(r6)     // Catch:{ all -> 0x00bb }
            int r6 = r6 + 24
            int r7 = android.view.KeyEvent.getDeadChar(r11, r11)     // Catch:{ all -> 0x00bb }
            char r7 = (char) r7     // Catch:{ all -> 0x00bb }
            java.lang.String r5 = m3433(r5, r6, r7)     // Catch:{ all -> 0x00bb }
            java.lang.String r5 = r5.intern()     // Catch:{ all -> 0x00bb }
            r4.append(r5)     // Catch:{ all -> 0x00bb }
            r4.append(r8)     // Catch:{ all -> 0x00bb }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x00bb }
            android.util.Log.v(r2, r4)     // Catch:{ all -> 0x00bb }
        L_0x00fe:
            r4 = 0
            r7 = r4
            r6 = r11
        L_0x0101:
            int r4 = r8.size()     // Catch:{ all -> 0x00bb }
            if (r6 >= r4) goto L_0x02a4
            java.lang.Object r4 = r8.get(r6)     // Catch:{ all -> 0x00bb }
            r5 = r4
            com.ironsource.adqualitysdk.sdk.i.ih$e r5 = (com.ironsource.adqualitysdk.sdk.i.ih.e) r5     // Catch:{ all -> 0x00bb }
            if (r17 == 0) goto L_0x0136
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00bb }
            r4.<init>()     // Catch:{ all -> 0x00bb }
            java.lang.String r9 = "┆㼻ᄝ欛䵧ꝷ륃鍛쾳ↆ㮑ᷮ矸䧖ꏀ葻鸌쩤Ⱬًᡏ独"
            int r21 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x00bb }
            int r3 = r21 >> 16
            int r3 = 6673 - r3
            java.lang.String r3 = m3431(r9, r3)     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x00bb }
            r4.append(r3)     // Catch:{ all -> 0x00bb }
            android.content.IntentFilter r3 = r5.f2421     // Catch:{ all -> 0x00bb }
            r4.append(r3)     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = r4.toString()     // Catch:{ all -> 0x00bb }
            android.util.Log.v(r2, r3)     // Catch:{ all -> 0x00bb }
        L_0x0136:
            boolean r3 = r5.f2420     // Catch:{ all -> 0x00bb }
            if (r3 == 0) goto L_0x0168
            if (r17 == 0) goto L_0x015e
            int r3 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x00bb }
            int r3 = r3 >> 16
            int r3 = 31 - r3
            int r4 = android.view.KeyEvent.getDeadChar(r11, r11)     // Catch:{ all -> 0x00bb }
            int r4 = r4 + 36
            int r5 = android.widget.ExpandableListView.getPackedPositionType(r18)     // Catch:{ all -> 0x00bb }
            r9 = 42964(0xa7d4, float:6.0205E-41)
            int r5 = r5 + r9
            char r5 = (char) r5     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = m3433(r3, r4, r5)     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x00bb }
            android.util.Log.v(r2, r3)     // Catch:{ all -> 0x00bb }
        L_0x015e:
            r21 = r6
            r5 = r7
            r22 = r8
            r20 = r10
            r6 = 1
            goto L_0x01cc
        L_0x0168:
            android.content.IntentFilter r4 = r5.f2421     // Catch:{ all -> 0x00bb }
            r3 = r5
            r5 = r13
            r21 = r6
            r6 = r14
            r9 = r7
            r7 = r10
            r22 = r8
            r8 = r15
            r23 = r9
            r9 = r16
            r20 = r10
            r10 = r2
            int r4 = r4.match(r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x00bb }
            if (r4 < 0) goto L_0x01d0
            if (r17 == 0) goto L_0x01ba
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x00bb }
            r5.<init>()     // Catch:{ all -> 0x00bb }
            int r6 = android.os.Process.getThreadPriority(r11)     // Catch:{ all -> 0x00bb }
            int r6 = r6 + 20
            int r6 = r6 >> 6
            int r6 = 27 - r6
            int r7 = android.view.View.getDefaultSize(r11, r11)     // Catch:{ all -> 0x00bb }
            int r7 = 67 - r7
            int r8 = android.graphics.Color.blue(r11)     // Catch:{ all -> 0x00bb }
            r9 = 47891(0xbb13, float:6.711E-41)
            int r8 = r8 + r9
            char r8 = (char) r8     // Catch:{ all -> 0x00bb }
            java.lang.String r6 = m3433(r6, r7, r8)     // Catch:{ all -> 0x00bb }
            java.lang.String r6 = r6.intern()     // Catch:{ all -> 0x00bb }
            r5.append(r6)     // Catch:{ all -> 0x00bb }
            java.lang.String r4 = java.lang.Integer.toHexString(r4)     // Catch:{ all -> 0x00bb }
            r5.append(r4)     // Catch:{ all -> 0x00bb }
            java.lang.String r4 = r5.toString()     // Catch:{ all -> 0x00bb }
            android.util.Log.v(r2, r4)     // Catch:{ all -> 0x00bb }
        L_0x01ba:
            r5 = r23
            if (r5 != 0) goto L_0x01c4
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ all -> 0x00bb }
            r7.<init>()     // Catch:{ all -> 0x00bb }
            goto L_0x01c5
        L_0x01c4:
            r7 = r5
        L_0x01c5:
            r7.add(r3)     // Catch:{ all -> 0x00bb }
            r6 = 1
            r3.f2420 = r6     // Catch:{ all -> 0x00bb }
            r5 = r7
        L_0x01cc:
            r7 = 48
            goto L_0x0299
        L_0x01d0:
            r5 = r23
            r6 = 1
            if (r17 == 0) goto L_0x01cc
            r3 = -4
            if (r4 == r3) goto L_0x025a
            r3 = -3
            if (r4 == r3) goto L_0x0238
            r3 = -2
            if (r4 == r3) goto L_0x0221
            r3 = -1
            if (r4 == r3) goto L_0x0203
            int r3 = android.os.Process.myTid()     // Catch:{ all -> 0x00bb }
            int r3 = r3 >> 22
            int r3 = 14 - r3
            int r4 = android.widget.ExpandableListView.getPackedPositionType(r18)     // Catch:{ all -> 0x00bb }
            int r4 = 112 - r4
            java.lang.String r7 = ""
            int r7 = android.view.MotionEvent.axisFromString(r7)     // Catch:{ all -> 0x00bb }
            int r7 = 26268 - r7
            char r7 = (char) r7     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = m3433(r3, r4, r7)     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x00bb }
            r7 = 48
            goto L_0x0277
        L_0x0203:
            int r3 = android.graphics.Color.blue(r11)     // Catch:{ all -> 0x00bb }
            int r3 = 4 - r3
            int r4 = android.widget.ExpandableListView.getPackedPositionGroup(r18)     // Catch:{ all -> 0x00bb }
            int r4 = 108 - r4
            r7 = 48
            char r8 = android.text.AndroidCharacter.getMirror(r7)     // Catch:{ all -> 0x00bb }
            int r8 = r8 + -48
            char r8 = (char) r8     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = m3433(r3, r4, r8)     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x00bb }
            goto L_0x0277
        L_0x0221:
            r7 = 48
            java.lang.String r3 = "┯ᓿ䚕끕"
            int r4 = android.os.Process.getThreadPriority(r11)     // Catch:{ all -> 0x00bb }
            int r4 = r4 + 20
            int r4 = r4 >> 6
            int r4 = 12757 - r4
            java.lang.String r3 = m3431(r3, r4)     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x00bb }
            goto L_0x0277
        L_0x0238:
            r7 = 48
            int r3 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x00bb }
            int r3 = r3 >> 8
            int r3 = r3 + 6
            int r4 = android.view.Gravity.getAbsoluteGravity(r11, r11)     // Catch:{ all -> 0x00bb }
            int r4 = 94 - r4
            int r8 = android.widget.ExpandableListView.getPackedPositionGroup(r18)     // Catch:{ all -> 0x00bb }
            r9 = 58942(0xe63e, float:8.2595E-41)
            int r9 = r9 - r8
            char r8 = (char) r9     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = m3433(r3, r4, r8)     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x00bb }
            goto L_0x0277
        L_0x025a:
            r7 = 48
            int r3 = android.view.View.MeasureSpec.getMode(r11)     // Catch:{ all -> 0x00bb }
            int r3 = r3 + 8
            int r4 = android.widget.ExpandableListView.getPackedPositionGroup(r18)     // Catch:{ all -> 0x00bb }
            int r4 = r4 + 100
            int r8 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x00bb }
            int r8 = r8 >> 16
            char r8 = (char) r8     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = m3433(r3, r4, r8)     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x00bb }
        L_0x0277:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00bb }
            r4.<init>()     // Catch:{ all -> 0x00bb }
            java.lang.String r8 = "╫ᛊ䉏뿁✚შ䱞롣Ⅸዄ仧먈⍐ύ䢗葸ⶼᤖ䪧蘜"
            int r9 = android.view.View.combineMeasuredStates(r11, r11)     // Catch:{ all -> 0x00bb }
            int r9 = 13217 - r9
            java.lang.String r8 = m3431(r8, r9)     // Catch:{ all -> 0x00bb }
            java.lang.String r8 = r8.intern()     // Catch:{ all -> 0x00bb }
            r4.append(r8)     // Catch:{ all -> 0x00bb }
            r4.append(r3)     // Catch:{ all -> 0x00bb }
            java.lang.String r3 = r4.toString()     // Catch:{ all -> 0x00bb }
            android.util.Log.v(r2, r3)     // Catch:{ all -> 0x00bb }
        L_0x0299:
            int r3 = r21 + 1
            r6 = r3
            r3 = r7
            r10 = r20
            r8 = r22
            r7 = r5
            goto L_0x0101
        L_0x02a4:
            r5 = r7
            r6 = 1
            if (r5 == 0) goto L_0x02d3
            r2 = r11
        L_0x02a9:
            int r3 = r5.size()     // Catch:{ all -> 0x00bb }
            if (r2 >= r3) goto L_0x02ba
            java.lang.Object r3 = r5.get(r2)     // Catch:{ all -> 0x00bb }
            com.ironsource.adqualitysdk.sdk.i.ih$e r3 = (com.ironsource.adqualitysdk.sdk.i.ih.e) r3     // Catch:{ all -> 0x00bb }
            r3.f2420 = r11     // Catch:{ all -> 0x00bb }
            int r2 = r2 + 1
            goto L_0x02a9
        L_0x02ba:
            java.util.ArrayList<com.ironsource.adqualitysdk.sdk.i.ih$d> r2 = r1.f2413     // Catch:{ all -> 0x00bb }
            com.ironsource.adqualitysdk.sdk.i.ih$d r3 = new com.ironsource.adqualitysdk.sdk.i.ih$d     // Catch:{ all -> 0x00bb }
            r3.<init>(r0, r5)     // Catch:{ all -> 0x00bb }
            r2.add(r3)     // Catch:{ all -> 0x00bb }
            android.os.Handler r0 = r1.f2408     // Catch:{ all -> 0x00bb }
            boolean r0 = r0.hasMessages(r6)     // Catch:{ all -> 0x00bb }
            if (r0 != 0) goto L_0x02d1
            android.os.Handler r0 = r1.f2408     // Catch:{ all -> 0x00bb }
            r0.sendEmptyMessage(r6)     // Catch:{ all -> 0x00bb }
        L_0x02d1:
            monitor-exit(r12)     // Catch:{ all -> 0x00bb }
            return r6
        L_0x02d3:
            monitor-exit(r12)
            return r11
        L_0x02d5:
            monitor-exit(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ih.m3437(android.content.Intent):boolean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻛ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3431(java.lang.String r6, int r7) {
        /*
            if (r6 == 0) goto L_0x0006
            char[] r6 = r6.toCharArray()
        L_0x0006:
            char[] r6 = (char[]) r6
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.g.f2077
            monitor-enter(r0)
            com.ironsource.adqualitysdk.sdk.i.g.f2078 = r7     // Catch:{ all -> 0x002d }
            int r7 = r6.length     // Catch:{ all -> 0x002d }
            char[] r7 = new char[r7]     // Catch:{ all -> 0x002d }
            r1 = 0
            com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
        L_0x0013:
            int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
            int r2 = r6.length     // Catch:{ all -> 0x002d }
            if (r1 >= r2) goto L_0x002f
            char r2 = r6[r1]     // Catch:{ all -> 0x002d }
            int r3 = com.ironsource.adqualitysdk.sdk.i.g.f2078     // Catch:{ all -> 0x002d }
            int r3 = r3 * r1
            r2 = r2 ^ r3
            long r2 = (long) r2     // Catch:{ all -> 0x002d }
            long r4 = f2404     // Catch:{ all -> 0x002d }
            long r2 = r2 ^ r4
            int r2 = (int) r2     // Catch:{ all -> 0x002d }
            char r2 = (char) r2     // Catch:{ all -> 0x002d }
            r7[r1] = r2     // Catch:{ all -> 0x002d }
            int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
            int r1 = r1 + 1
            com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
            goto L_0x0013
        L_0x002d:
            r6 = move-exception
            goto L_0x0036
        L_0x002f:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002d }
            r6.<init>(r7)     // Catch:{ all -> 0x002d }
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
            return r6
        L_0x0036:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ih.m3431(java.lang.String, int):java.lang.String");
    }
}
