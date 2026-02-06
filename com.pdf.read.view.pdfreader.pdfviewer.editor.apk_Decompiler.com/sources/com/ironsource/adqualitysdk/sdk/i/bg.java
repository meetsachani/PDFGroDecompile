package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public abstract class bg extends cz implements ck {

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static int f768 = 1;

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static int f769 = 0;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f770 = 20;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static byte[] f771 = {70, -65, 79, -72, -76, -74, 82, -66, -88, 94, -71, 78, -106, 107, -74, 75, -102, -121, 112, 106, -109, 99, -108, -104, -102, 126, -110, -124, 114, -107, 98, -70, 70, -97, -123, -105, 112, -84, 74, -118, 123, -2, -8, 11, 0, -14, 8, 22, 24, -21, -22, 22, -23, 18, -21, -70, 69, -20, -24, -89, 85, 28, -18, 29, -26, 17, -92, 15, -6, -31, 28, 17, 93, 87, -69, 125, 124, 120, -118, 56, 55, -56, -57, -120, 98, -53, -49, Byte.MIN_VALUE, 2, -75, -7, 30, -77, 77, -80, -99, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static short[] f772 = null;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int f773 = 1685001878;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static long f774 = 6197488243105965917L;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f775 = 1237197900;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private Map<String, b> f776;

    /* renamed from: ｋ  reason: contains not printable characters */
    private String f777;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private String f778;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private String f779;

    public interface b {
        /* renamed from: ﾒ  reason: contains not printable characters */
        Object m1027(List<Object> list, ch chVar);
    }

    public bg(String str) {
        this.f777 = str;
    }

    /* renamed from: Ꮭ  reason: contains not printable characters */
    public static /* synthetic */ Object m1004(List list, Class cls) {
        int i = f768 + 71;
        f769 = i % 128;
        int i2 = i % 2;
        Object r2 = cz.m2562(list, 0, cls);
        int i3 = f768 + 23;
        f769 = i3 % 128;
        if (i3 % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ String m1006(bg bgVar) {
        int i = (f769 + 5) % 128;
        f768 = i;
        String str = bgVar.f779;
        int i2 = i + 81;
        f769 = i2 % 128;
        if (i2 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ Class m1007(bg bgVar, String str) {
        int i = f769 + 27;
        f768 = i % 128;
        int i2 = i % 2;
        return bgVar.m1005(str, false);
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public boolean m1010() {
        f769 = (f768 + 29) % 128;
        return false;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final boolean m1011() {
        if (this.f779 != null) {
            f769 = (f768 + 17) % 128;
            return true;
        }
        int i = f769 + 65;
        f768 = i % 128;
        if (i % 2 == 0) {
            int i2 = 23 / 0;
        }
        return false;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public boolean m1012() {
        int i = f769 + 7;
        f768 = i % 128;
        return i % 2 == 0;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Class m1015(String str) {
        try {
            if (!Prode.m270()) {
                f769 = (f768 + 55) % 128;
                return m1005(str, false);
            }
            Class r2 = m1018(str);
            f769 = (f768 + 15) % 128;
            return r2;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public abstract Map<String, b> m1016();

    /* renamed from: ｋ  reason: contains not printable characters */
    public abstract Class m1018(String str);

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m1019() {
        Map<String, b> r0 = m1016();
        this.f776 = r0;
        r0.put(m1008((byte) (-70 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (short) TextUtils.getTrimmedLength(""), (ViewConfiguration.getWindowTouchSlop() >> 8) - 3, View.getDefaultSize(0, 0) - 1237197900, Drawable.resolveOpacity(0, 0) - 1685001763).intern(), new b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1024(List<Object> list, ch chVar) {
                bg.this.m1014((String) bg.m1004(list, String.class));
                return bg.m1006(bg.this);
            }
        });
        this.f776.put(m1008((byte) (-106 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))), (short) View.getDefaultSize(0, 0), -(ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), -1237197884 - View.MeasureSpec.getSize(0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) - 1685001773).intern(), new b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1026(List<Object> list, ch chVar) {
                return Boolean.valueOf(bg.this.m1011());
            }
        });
        this.f776.put(m1008((byte) (-123 - Color.green(0)), (short) View.combineMeasuredStates(0, 0), -13 - ImageFormat.getBitsPerPixel(0), -1237197866 - TextUtils.indexOf("", ""), Color.red(0) - 1685001775).intern(), new b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1025(List<Object> list, ch chVar) {
                return bg.m1007(bg.this, (String) list.get(0));
            }
        });
        f768 = (f769 + 69) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final Class m1022(String str) {
        f768 = (f769 + 47) % 128;
        Class r2 = m1005(str, true);
        f769 = (f768 + 35) % 128;
        return r2;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public abstract String m1023();

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m1009(java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
            monitor-enter(r0)
            long r1 = f774     // Catch:{ all -> 0x0034 }
            char[] r9 = com.ironsource.adqualitysdk.sdk.i.f.m2954(r1, r9, r10)     // Catch:{ all -> 0x0034 }
            r10 = 4
            com.ironsource.adqualitysdk.sdk.i.f.f1976 = r10     // Catch:{ all -> 0x0034 }
        L_0x0014:
            int r1 = com.ironsource.adqualitysdk.sdk.i.f.f1976     // Catch:{ all -> 0x0034 }
            int r2 = r9.length     // Catch:{ all -> 0x0034 }
            if (r1 >= r2) goto L_0x0036
            int r2 = r1 + -4
            com.ironsource.adqualitysdk.sdk.i.f.f1975 = r2     // Catch:{ all -> 0x0034 }
            char r3 = r9[r1]     // Catch:{ all -> 0x0034 }
            int r4 = r1 % 4
            char r4 = r9[r4]     // Catch:{ all -> 0x0034 }
            r3 = r3 ^ r4
            long r3 = (long) r3     // Catch:{ all -> 0x0034 }
            long r5 = (long) r2     // Catch:{ all -> 0x0034 }
            long r7 = f774     // Catch:{ all -> 0x0034 }
            long r5 = r5 * r7
            long r2 = r3 ^ r5
            int r2 = (int) r2     // Catch:{ all -> 0x0034 }
            char r2 = (char) r2     // Catch:{ all -> 0x0034 }
            r9[r1] = r2     // Catch:{ all -> 0x0034 }
            int r1 = r1 + 1
            com.ironsource.adqualitysdk.sdk.i.f.f1976 = r1     // Catch:{ all -> 0x0034 }
            goto L_0x0014
        L_0x0034:
            r9 = move-exception
            goto L_0x003f
        L_0x0036:
            java.lang.String r1 = new java.lang.String     // Catch:{ all -> 0x0034 }
            int r2 = r9.length     // Catch:{ all -> 0x0034 }
            int r2 = r2 - r10
            r1.<init>(r9, r10, r2)     // Catch:{ all -> 0x0034 }
            monitor-exit(r0)     // Catch:{ all -> 0x0034 }
            return r1
        L_0x003f:
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bg.m1009(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final synchronized String m1013() {
        try {
            if (!TextUtils.isEmpty(this.f778)) {
                f768 = (f769 + 33) % 128;
                if (this.f778.equals(m1008((byte) (1 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), (short) TextUtils.indexOf("", "", 0), -13 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), -1237197859 - KeyEvent.getDeadChar(0, 0), -1685001809 - Drawable.resolveOpacity(0, 0)).intern())) {
                }
            }
            this.f778 = m1023();
            f769 = (f768 + 33) % 128;
        } catch (Throwable th) {
            throw th;
        }
        return this.f778;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public String m1021() {
        int i = f768 + 21;
        int i2 = i % 128;
        f769 = i2;
        if (i % 2 == 0) {
            String str = this.f779;
            if (str == null) {
                return m1013();
            }
            int i3 = i2 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
            f768 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 22 / 0;
            }
            return str;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m1017(hg hgVar, ch chVar, String str, Object... objArr) {
        try {
            ArrayList arrayList = new ArrayList(Arrays.asList(objArr));
            arrayList.add(0, hgVar);
            chVar.m2121(str, arrayList);
            int i = f768 + 49;
            f769 = i % 128;
            if (i % 2 != 0) {
                int i2 = 56 / 0;
            }
        } catch (Throwable th) {
            String str2 = this.f777;
            StringBuilder sb = new StringBuilder();
            sb.append(m1008((byte) (TextUtils.getTrimmedLength("") - 80), (short) Gravity.getAbsoluteGravity(0, 0), -11 - Color.red(0), -1237197812 - TextUtils.indexOf("", ""), (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) - 1685001810).intern());
            sb.append(this);
            cq.m2437(str2, sb.toString(), th);
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final Object m1020(String str, List<Object> list, ch chVar) {
        f769 = (f768 + 19) % 128;
        b bVar = this.f776.get(str);
        if (bVar != null) {
            f769 = (f768 + 77) % 128;
            try {
                return bVar.m1027(list, chVar);
            } catch (Exception e) {
                String str2 = this.f777;
                StringBuilder sb = new StringBuilder();
                sb.append(m1009("妉姌紏?䙖?阊뀮쒏㧾㒉향挄鼩儕盝膼˘ﾳ蠅ⰷ恃᰼ⷘ䪻쟋뤜你╮⟘េ袦䐃", 1 - TextUtils.indexOf("", "", 0, 0)).intern());
                sb.append(str);
                sb.append(m1009("竒竵䣁䦥¶", (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))).intern());
                cq.m2437(str2, sb.toString(), e);
            }
        } else {
            String str3 = this.f777;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m1009("妉姌紏?䙖?阊뀮쒏㧾㒉향挄鼩儕盝膼˘ﾳ蠅ⰷ恃᰼ⷘ䪻쟋뤜你╮⟘េ袦䐃", 1 - (ViewConfiguration.getTouchSlop() >> 8)).intern());
            sb2.append(str);
            sb2.append(m1008((byte) (TextUtils.indexOf("", "") - 23), (short) KeyEvent.getDeadChar(0, 0), -16777213 - Color.rgb(0, 0, 0), -1237197854 - Process.getGidForName(""), View.MeasureSpec.makeMeasureSpec(0, 0) - 1685001839).intern());
            cq.m2437(str3, sb2.toString(), (Throwable) null);
            f769 = (f768 + 79) % 128;
            return null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m1014(String str) {
        int i = (f769 + 67) % 128;
        f768 = i;
        this.f779 = str;
        f769 = (i + 33) % 128;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0099, code lost:
        r0 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0195, code lost:
        if (r1.equals(m1009("ཁ༥ڍ좪ꆿꑚ㻟鉙䈹", (android.os.Process.getElapsedCpuTime() > 0 ? 1 : (android.os.Process.getElapsedCpuTime() == 0 ? 0 : -1))).intern()) != true) goto L_0x0197;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0198, code lost:
        switch(r0) {
            case 0: goto L_0x01cc;
            case 1: goto L_0x01c9;
            case 2: goto L_0x01c6;
            case 3: goto L_0x01c3;
            case 4: goto L_0x01b4;
            case 5: goto L_0x01b1;
            case 6: goto L_0x01ae;
            case 7: goto L_0x01a3;
            case 8: goto L_0x01a0;
            default: goto L_0x019b;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x019f, code lost:
        return m1018(r19);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x01a2, code lost:
        return java.lang.Short.TYPE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01a3, code lost:
        r0 = java.lang.Void.TYPE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01a5, code lost:
        f769 = (f768 + 77) % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x01ad, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x01b0, code lost:
        return java.lang.Byte.TYPE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x01b3, code lost:
        return java.lang.Character.TYPE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x01b4, code lost:
        r0 = java.lang.Boolean.TYPE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x01b6, code lost:
        r1 = f768 + 93;
        f769 = r1 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x01bf, code lost:
        if ((r1 % 2) != 0) goto L_0x01c2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x01c1, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x01c2, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x01c5, code lost:
        return java.lang.Float.TYPE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x01c8, code lost:
        return java.lang.Double.TYPE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x01cb, code lost:
        return java.lang.Long.TYPE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x01ce, code lost:
        return java.lang.Integer.TYPE;
     */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.Class m1005(java.lang.String r19, boolean r20) {
        /*
            r18 = this;
            r1 = r19
            java.lang.String r2 = ""
            r3 = 8
            r4 = 0
            r5 = 0
            r6 = 0
            r8 = 1
            r9 = 0
            java.lang.String r0 = "쀔쀺䅚쵡喿"
            int r10 = android.os.Process.myTid()     // Catch:{ all -> 0x0035 }
            int r10 = r10 >> 22
            int r10 = r10 + r8
            java.lang.String r0 = m1009(r0, r10)     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x0035 }
            boolean r0 = r1.contains(r0)     // Catch:{ all -> 0x0035 }
            r10 = 2
            if (r0 == 0) goto L_0x0038
            java.lang.Class r0 = com.ironsource.adqualitysdk.sdk.i.jz.m3826((java.lang.String) r19, (boolean) r20)     // Catch:{ all -> 0x0035 }
            int r1 = f768
            int r1 = r1 + 103
            int r2 = r1 % 128
            f769 = r2
            int r1 = r1 % r10
            if (r1 != 0) goto L_0x0034
            return r0
        L_0x0034:
            throw r4
        L_0x0035:
            r0 = move-exception
            goto L_0x01cf
        L_0x0038:
            int r0 = r19.hashCode()     // Catch:{ all -> 0x0035 }
            r11 = 6
            switch(r0) {
                case -1325958191: goto L_0x0181;
                case 104431: goto L_0x016a;
                case 3029738: goto L_0x0132;
                case 3039496: goto L_0x00ed;
                case 3052374: goto L_0x00d1;
                case 3327612: goto L_0x00b9;
                case 3625364: goto L_0x009f;
                case 97526364: goto L_0x0079;
                case 109413500: goto L_0x0042;
                default: goto L_0x0040;
            }     // Catch:{ all -> 0x0035 }
        L_0x0040:
            goto L_0x0197
        L_0x0042:
            int r0 = android.text.TextUtils.getOffsetBefore(r2, r9)     // Catch:{ all -> 0x0035 }
            int r0 = r0 + 127
            byte r0 = (byte) r0     // Catch:{ all -> 0x0035 }
            int r11 = android.text.TextUtils.getTrimmedLength(r2)     // Catch:{ all -> 0x0035 }
            short r11 = (short) r11     // Catch:{ all -> 0x0035 }
            int r12 = android.graphics.Color.alpha(r9)     // Catch:{ all -> 0x0035 }
            int r12 = -15 - r12
            int r13 = android.graphics.drawable.Drawable.resolveOpacity(r9, r9)     // Catch:{ all -> 0x0035 }
            r14 = -1237197825(0xffffffffb641dbff, float:-2.8887296E-6)
            int r13 = r13 + r14
            long r14 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0035 }
            r16 = -1
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            r15 = -1685001764(0xffffffff9b90e9dc, float:-2.397393E-22)
            int r14 = r14 + r15
            java.lang.String r0 = m1008(r0, r11, r12, r13, r14)     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x0035 }
            boolean r0 = r1.equals(r0)     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x0197
            r0 = r3
            goto L_0x0198
        L_0x0079:
            java.lang.String r0 = "Œ䣯儺ꙣغꝌ桋"
            int r11 = android.text.TextUtils.getCapsMode(r2, r9, r9)     // Catch:{ all -> 0x0035 }
            int r11 = r11 + r8
            java.lang.String r0 = m1009(r0, r11)     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x0035 }
            boolean r0 = r1.equals(r0)     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x0197
            int r0 = f768
            int r0 = r0 + 25
            int r11 = r0 % 128
            f769 = r11
            int r0 = r0 % r10
            if (r0 == 0) goto L_0x009c
        L_0x0099:
            r0 = r10
            goto L_0x0198
        L_0x009c:
            r0 = 3
            goto L_0x0198
        L_0x009f:
            java.lang.String r0 = "嵉崿桗胮콥뢵皝"
            long r11 = android.widget.ExpandableListView.getPackedPositionForChild(r9, r9)     // Catch:{ all -> 0x0035 }
            int r11 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            int r11 = -r11
            java.lang.String r0 = m1009(r0, r11)     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x0035 }
            boolean r0 = r1.equals(r0)     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x0197
            r0 = 7
            goto L_0x0198
        L_0x00b9:
            java.lang.String r0 = "㴀㵬㾓艱颡첥ᚑ"
            int r11 = android.view.KeyEvent.keyCodeFromString(r2)     // Catch:{ all -> 0x0035 }
            int r11 = r11 + r8
            java.lang.String r0 = m1009(r0, r11)     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x0035 }
            boolean r0 = r1.equals(r0)     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x0197
            r0 = r8
            goto L_0x0198
        L_0x00d1:
            java.lang.String r0 = "跁訡컏⫴쓺㢪"
            int r12 = android.os.Process.getThreadPriority(r9)     // Catch:{ all -> 0x0035 }
            int r12 = r12 + 20
            int r11 = r12 >> 6
            int r11 = r11 + r8
            java.lang.String r0 = m1009(r0, r11)     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x0035 }
            boolean r0 = r1.equals(r0)     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x0197
            r0 = 5
            goto L_0x0198
        L_0x00ed:
            int r0 = android.text.TextUtils.indexOf(r2, r2)     // Catch:{ all -> 0x0035 }
            int r0 = -84 - r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x0035 }
            int r12 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0035 }
            int r12 = r12 >> 16
            short r12 = (short) r12     // Catch:{ all -> 0x0035 }
            float r13 = android.graphics.PointF.length(r5, r5)     // Catch:{ all -> 0x0035 }
            int r13 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
            int r13 = r13 + -16
            int r14 = android.widget.ExpandableListView.getPackedPositionGroup(r6)     // Catch:{ all -> 0x0035 }
            r15 = -1237197828(0xffffffffb641dbfc, float:-2.888729E-6)
            int r15 = r15 - r14
            int r14 = android.view.KeyEvent.keyCodeFromString(r2)     // Catch:{ all -> 0x0035 }
            r16 = -1685001780(0xffffffff9b90e9cc, float:-2.397389E-22)
            int r14 = r16 - r14
            java.lang.String r0 = m1008(r0, r12, r13, r15, r14)     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x0035 }
            boolean r0 = r1.equals(r0)     // Catch:{ all -> 0x0035 }
            r0 = r0 ^ r8
            if (r0 == r8) goto L_0x0197
            int r0 = f768
            int r0 = r0 + 75
            int r12 = r0 % 128
            f769 = r12
            int r0 = r0 % r10
            if (r0 == 0) goto L_0x0130
            r11 = 86
        L_0x0130:
            r0 = r11
            goto L_0x0198
        L_0x0132:
            int r0 = android.view.View.MeasureSpec.getSize(r9)     // Catch:{ all -> 0x0035 }
            int r0 = 28 - r0
            byte r0 = (byte) r0     // Catch:{ all -> 0x0035 }
            int r11 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x0035 }
            int r11 = r11 >> 16
            short r11 = (short) r11     // Catch:{ all -> 0x0035 }
            int r12 = android.text.TextUtils.getTrimmedLength(r2)     // Catch:{ all -> 0x0035 }
            int r12 = r12 + -16
            long r13 = android.widget.ExpandableListView.getPackedPositionForChild(r9, r9)     // Catch:{ all -> 0x0035 }
            int r13 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            r14 = -1237197830(0xffffffffb641dbfa, float:-2.8887284E-6)
            int r13 = r13 + r14
            r14 = 48
            int r14 = android.text.TextUtils.lastIndexOf(r2, r14, r9)     // Catch:{ all -> 0x0035 }
            r15 = -1685001779(0xffffffff9b90e9cd, float:-2.3973892E-22)
            int r14 = r14 + r15
            java.lang.String r0 = m1008(r0, r11, r12, r13, r14)     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x0035 }
            boolean r0 = r1.equals(r0)     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x0197
            r0 = 4
            goto L_0x0198
        L_0x016a:
            java.lang.String r0 = "ໜີ鯿焽ꏃ㳌㿳"
            int r11 = android.os.Process.getGidForName(r2)     // Catch:{ all -> 0x0035 }
            int r11 = -r11
            java.lang.String r0 = m1009(r0, r11)     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x0035 }
            boolean r0 = r1.equals(r0)     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x0197
            r0 = r9
            goto L_0x0198
        L_0x0181:
            java.lang.String r0 = "ཁ༥ڍ좪ꆿꑚ㻟鉙䈹"
            long r11 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x0035 }
            int r11 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            java.lang.String r0 = m1009(r0, r11)     // Catch:{ all -> 0x0035 }
            java.lang.String r0 = r0.intern()     // Catch:{ all -> 0x0035 }
            boolean r0 = r1.equals(r0)     // Catch:{ all -> 0x0035 }
            if (r0 == r8) goto L_0x0099
        L_0x0197:
            r0 = -1
        L_0x0198:
            switch(r0) {
                case 0: goto L_0x01cc;
                case 1: goto L_0x01c9;
                case 2: goto L_0x01c6;
                case 3: goto L_0x01c3;
                case 4: goto L_0x01b4;
                case 5: goto L_0x01b1;
                case 6: goto L_0x01ae;
                case 7: goto L_0x01a3;
                case 8: goto L_0x01a0;
                default: goto L_0x019b;
            }     // Catch:{ all -> 0x0035 }
        L_0x019b:
            java.lang.Class r0 = r18.m1018(r19)     // Catch:{ all -> 0x0035 }
            return r0
        L_0x01a0:
            java.lang.Class r0 = java.lang.Short.TYPE     // Catch:{ all -> 0x0035 }
            return r0
        L_0x01a3:
            java.lang.Class r0 = java.lang.Void.TYPE     // Catch:{ all -> 0x0035 }
            int r1 = f768
            int r1 = r1 + 77
            int r1 = r1 % 128
            f769 = r1
            return r0
        L_0x01ae:
            java.lang.Class r0 = java.lang.Byte.TYPE     // Catch:{ all -> 0x0035 }
            return r0
        L_0x01b1:
            java.lang.Class r0 = java.lang.Character.TYPE     // Catch:{ all -> 0x0035 }
            return r0
        L_0x01b4:
            java.lang.Class r0 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0035 }
            int r1 = f768
            int r1 = r1 + 93
            int r2 = r1 % 128
            f769 = r2
            int r1 = r1 % r10
            if (r1 != 0) goto L_0x01c2
            return r0
        L_0x01c2:
            throw r4
        L_0x01c3:
            java.lang.Class r0 = java.lang.Float.TYPE     // Catch:{ all -> 0x0035 }
            return r0
        L_0x01c6:
            java.lang.Class r0 = java.lang.Double.TYPE     // Catch:{ all -> 0x0035 }
            return r0
        L_0x01c9:
            java.lang.Class r0 = java.lang.Long.TYPE     // Catch:{ all -> 0x0035 }
            return r0
        L_0x01cc:
            java.lang.Class r0 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0035 }
            return r0
        L_0x01cf:
            r10 = r18
            if (r20 == 0) goto L_0x0229
            java.lang.String r11 = r10.f777
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            int r13 = android.view.ViewConfiguration.getScrollBarSize()
            int r3 = r13 >> 8
            int r3 = r3 + r8
            java.lang.String r8 = "價傺暮ꗈ冓솟ꟷ췾≟"
            java.lang.String r3 = m1009(r8, r3)
            java.lang.String r3 = r3.intern()
            r12.append(r3)
            r12.append(r1)
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r6)
            int r1 = r1 + -49
            byte r1 = (byte) r1
            int r2 = android.text.TextUtils.indexOf(r2, r2)
            short r2 = (short) r2
            int r3 = android.graphics.drawable.Drawable.resolveOpacity(r9, r9)
            int r3 = -10 - r3
            float r6 = android.media.AudioTrack.getMinVolume()
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            r6 = -1237197821(0xffffffffb641dc03, float:-2.8887305E-6)
            int r5 = r5 + r6
            int r6 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r6 = r6 >> 16
            r7 = -1685001846(0xffffffff9b90e98a, float:-2.3973723E-22)
            int r6 = r6 + r7
            java.lang.String r1 = m1008(r1, r2, r3, r5, r6)
            java.lang.String r1 = r1.intern()
            r12.append(r1)
            java.lang.String r1 = r12.toString()
            com.ironsource.adqualitysdk.sdk.i.cq.m2437(r11, r1, r0)
        L_0x0229:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bg.m1005(java.lang.String, boolean):java.lang.Class");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m1008(byte b2, short s, int i, int i2, int i3) {
        String obj;
        synchronized (k.f2855) {
            try {
                StringBuilder sb = new StringBuilder();
                int i4 = f770;
                int i5 = i + i4;
                int i6 = 0;
                if (i5 == -1) {
                    i6 = 1;
                }
                if (i6 != 0) {
                    byte[] bArr = f771;
                    if (bArr != null) {
                        i5 = (byte) (bArr[f775 + i2] + i4);
                    } else {
                        i5 = (short) (f772[f775 + i2] + i4);
                    }
                }
                if (i5 > 0) {
                    k.f2858 = ((i2 + i5) - 2) + f775 + i6;
                    k.f2856 = b2;
                    char c = (char) (i3 + f773);
                    k.f2859 = c;
                    sb.append(c);
                    k.f2857 = k.f2859;
                    k.f2860 = 1;
                    while (k.f2860 < i5) {
                        byte[] bArr2 = f771;
                        if (bArr2 != null) {
                            int i7 = k.f2858;
                            k.f2858 = i7 - 1;
                            k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                        } else {
                            short[] sArr = f772;
                            int i8 = k.f2858;
                            k.f2858 = i8 - 1;
                            k.f2859 = (char) (k.f2857 + (((short) (sArr[i8] + s)) ^ k.f2856));
                        }
                        sb.append(k.f2859);
                        k.f2857 = k.f2859;
                        k.f2860++;
                    }
                }
                obj = sb.toString();
            } finally {
            }
        }
        return obj;
    }
}
