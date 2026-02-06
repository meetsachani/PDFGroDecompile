package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.w;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public final class v extends w<Activity> implements jh {

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static char f2998 = '\u0000';

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static int f2999 = 1;

    /* renamed from: ﭸ  reason: contains not printable characters */
    private static char f3000;
    /* access modifiers changed from: private */

    /* renamed from: ﮉ  reason: contains not printable characters */
    public static int f3001;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static char f3002;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static char f3003;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String f3004 = m4123("悠⻄叕斌ᩬ捝⯉湾䈐힫풆┕뫂颼廥훀혛៲㧡ꃑ?躑놇栯鯓洌놇栯鯓洌总蔦뛓ﵷ蛾ꢚ藹", 39 - ExpandableListView.getPackedPositionType(0)).intern();

    /* renamed from: ﱟ  reason: contains not printable characters */
    private boolean f3005 = false;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private e f3006;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private boolean f3007 = false;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private boolean f3008 = false;

    /* renamed from: ｋ  reason: contains not printable characters */
    private Class f3009;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private boolean f3010 = false;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private jh f3011;

    public class e extends w.e {

        /* renamed from: ﮐ  reason: contains not printable characters */
        private static int f3040 = 1;

        /* renamed from: ﱟ  reason: contains not printable characters */
        private static int[] f3041 = {-94124944, 976727494, 1731474252, -1526525249, -1590939251, -1987077971, -1189439085, 446393717, 838473903, 830317635, 893789095, 2129519560, -379001805, 1226087563, 355878119, -1163777740, 509679782, -306611102};

        /* renamed from: ﱡ  reason: contains not printable characters */
        private static int f3042;

        /* renamed from: ﺙ  reason: contains not printable characters */
        private static long f3043 = 3681616240420167750L;

        /* renamed from: ﻏ  reason: contains not printable characters */
        private boolean f3044 = false;

        /* renamed from: ﻐ  reason: contains not printable characters */
        private String f3045;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private int f3046;

        /* renamed from: ｋ  reason: contains not printable characters */
        private boolean f3047;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private String f3048;

        public e(v vVar, JSONObject jSONObject) {
            m4163(jSONObject.optString(m4170(new int[]{456581925, 333010295, -800874963, 526911697, -1411356241, -2079777307, 140116442, 1300303633}, TextUtils.lastIndexOf("", '0', 0, 0) + 15).intern()));
            m4165(jSONObject.optString(m4167("⋪⊝簇?菒瀰쌼邴ꎛﴟ䈁ᆙ₶縳석鍁ꇬￋ䁫ᑏ⛚磰읛镤ꟻ梨", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern()));
            m4162(jSONObject.optInt(m4170(new int[]{-206103785, -256930901, -425967560, -49619672, -643147075, 1145594547}, 9 - Color.blue(0)).intern(), -1));
            m4161(jSONObject.optBoolean(m4170(new int[]{-760978804, 259606547, 1434341283, 565787366, 2028595829, -329778709, -1281314267, -1587787302, 852642138, -409340621}, 17 - TextUtils.getOffsetAfter("", 0)).intern()));
            m4160(jSONObject.optBoolean(m4167("꒣꓂⽢轇嚹㛸ᙁ황◚깵靱坰꛲ⵒᑮ행➥겦锩劇ꂯ⮀ሬ", 1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1))).intern()));
            m4204(jSONObject.optString(m4167("锚镰㓔铡䟺ﻩܢṔᑋ뗑蘴齦靉㛣", Process.myPid() >> 22).intern()));
            m4205((List<String>) TextUtils.isEmpty(jSONObject.optString(m4167("鶓鷦슇抳㎒䮁獲ꬃ᳹䎈⨂鿛", TextUtils.getCapsMode("", 0, 0)).intern())) ? null : Arrays.asList(jSONObject.optString(m4167("鶓鷦슇抳㎒䮁獲ꬃ᳹䎈⨂鿛", ViewConfiguration.getTapTimeout() >> 16).intern()).split(m4167("硆硪胜煻ḕ", ImageFormat.getBitsPerPixel(0) + 1).intern())));
            m4206(jSONObject.optBoolean(m4167("ꨀꩵ쁋恾◅੡攬⭽䅂毢ꡕ쉿朱⤻䎘", (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) - 1).intern()));
            m4208(jSONObject.optBoolean(m4167("썽쌈全䜁蚷ߨ是䈄큵蛄섮卙ה旅䁁", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern(), true));
            m4203(!TextUtils.isEmpty(jSONObject.optString(m4167("锚镰㓔铡䟺ﻩܢṔᑋ뗑蘴齦靉㛣", (Process.getThreadPriority(0) + 20) >> 6).intern())) || jSONObject.optBoolean(m4167("ꀑꁤ䝍曐几☹녥Ⅼ晱Ꜣっꉄ␯늎⌰撦ꕪ㖎", ViewConfiguration.getWindowTouchSlop() >> 8).intern()) || jSONObject.optBoolean(m4170(new int[]{-1385728159, 894828185, 1202365761, 1127767880, -1839593392, -1600191352, 953546408, -126578760, -1818870947, -2110693073}, 18 - KeyEvent.getDeadChar(0, 0)).intern()));
            m4201(jSONObject.optBoolean(m4167("ꀑꁤ䝍曐几☹녥Ⅼ晱Ꜣっꉄ␯늎⌰撦ꕪ㖎", KeyEvent.getMaxKeyCode() >> 16).intern()));
            m4199(jSONObject.optBoolean(m4170(new int[]{-1649939842, 731490116, -933750370, -1479160481, 163791369, -754909593}, 10 - TextUtils.getOffsetBefore("", 0)).intern()));
            m4207(jSONObject.optBoolean(m4167("옩왜绳?뻔Ꞔ︽䝛䝄￴缄왇쑩糜ﰍ䒑䔄ﴪ絖쎷숬稗碑", -1 - MotionEvent.axisFromString("")).intern()));
            m4198(jSONObject.optBoolean(m4167("龜便ᆇ놴딦끶僐硹邚瓮퇹ﭱᎬ匀稡鉔皑퐉ﴛ", ViewConfiguration.getTouchSlop() >> 8).intern()));
            m4200(jSONObject.optBoolean(m4167("忂徫ᓵ듞穥ታ㪙?闐뮮珪嶆", ViewConfiguration.getEdgeSlop() >> 16).intern()));
            m4202((List<String>) kc.m3872(jSONObject.optJSONArray(m4167("嵋崽௭ꯂ֔鲷䕽簒?諈쑟ﴔ弜৚䝇翇?", Process.getGidForName("") + 1).intern())));
        }

        /* renamed from: ﮐ  reason: contains not printable characters */
        private e m4160(boolean z) {
            int i = f3042;
            this.f3044 = z;
            int i2 = i + 73;
            f3040 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 60 / 0;
            }
            return this;
        }

        /* renamed from: ﻏ  reason: contains not printable characters */
        private e m4161(boolean z) {
            int i = (f3040 + 33) % 128;
            f3042 = i;
            this.f3047 = z;
            f3040 = (i + 77) % 128;
            return this;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        public static /* synthetic */ boolean m4164(e eVar) {
            int i = f3040;
            f3042 = (i + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            boolean z = eVar.f3044;
            f3042 = (i + 39) % 128;
            return z;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public static /* synthetic */ String m4166(e eVar) {
            int i = (f3042 + 51) % 128;
            f3040 = i;
            String str = eVar.f3048;
            int i2 = i + 111;
            f3042 = i2 % 128;
            if (i2 % 2 == 0) {
                return str;
            }
            throw null;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public static /* synthetic */ boolean m4168(e eVar) {
            int i = (f3042 + 87) % 128;
            f3040 = i;
            boolean z = eVar.f3047;
            int i2 = i + 73;
            f3042 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 22 / 0;
            }
            return z;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public static /* synthetic */ int m4169(e eVar) {
            int i = f3040;
            int i2 = i + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
            f3042 = i2 % 128;
            int i3 = i2 % 2;
            int i4 = eVar.f3046;
            if (i3 == 0) {
                int i5 = i + 87;
                f3042 = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 98 / 0;
                }
                return i4;
            }
            throw null;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public static /* synthetic */ String m4171(e eVar) {
            int i = f3040;
            f3042 = (i + 35) % 128;
            String str = eVar.f3045;
            int i2 = i + 73;
            f3042 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 49 / 0;
            }
            return str;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        private e m4163(String str) {
            int i = f3040 + 65;
            int i2 = i % 128;
            f3042 = i2;
            if (i % 2 == 0) {
                this.f3045 = str;
                int i3 = i2 + 41;
                f3040 = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 40 / 0;
                }
                return this;
            }
            this.f3045 = str;
            throw null;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        private e m4165(String str) {
            int i = (f3040 + 85) % 128;
            f3042 = i;
            this.f3048 = str;
            int i2 = i + 59;
            f3040 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 59 / 0;
            }
            return this;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ｋ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m4167(java.lang.String r9, int r10) {
            /*
                if (r9 == 0) goto L_0x0006
                char[] r9 = r9.toCharArray()
            L_0x0006:
                char[] r9 = (char[]) r9
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
                monitor-enter(r0)
                long r1 = f3043     // Catch:{ all -> 0x0034 }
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
                long r7 = f3043     // Catch:{ all -> 0x0034 }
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
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.v.e.m4167(java.lang.String, int):java.lang.String");
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static String m4170(int[] iArr, int i) {
            String str;
            synchronized (d.f1608) {
                try {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[(iArr.length << 1)];
                    int[] iArr2 = (int[]) f3041.clone();
                    d.f1606 = 0;
                    while (true) {
                        int i2 = d.f1606;
                        if (i2 < iArr.length) {
                            int i3 = iArr[i2];
                            char c = (char) (i3 >> 16);
                            cArr[0] = c;
                            char c2 = (char) i3;
                            cArr[1] = c2;
                            char c3 = (char) (iArr[i2 + 1] >> 16);
                            cArr[2] = c3;
                            char c4 = (char) iArr[i2 + 1];
                            cArr[3] = c4;
                            d.f1609 = (c << 16) + c2;
                            d.f1607 = (c3 << 16) + c4;
                            d.m2565(iArr2);
                            for (int i4 = 0; i4 < 16; i4++) {
                                int i5 = d.f1609 ^ iArr2[i4];
                                d.f1609 = i5;
                                int r7 = d.m2564(i5) ^ d.f1607;
                                int i6 = d.f1609;
                                d.f1609 = r7;
                                d.f1607 = i6;
                            }
                            int i7 = d.f1609;
                            int i8 = d.f1607;
                            d.f1609 = i8;
                            d.f1607 = i7;
                            int i9 = i7 ^ iArr2[16];
                            d.f1607 = i9;
                            int i10 = i8 ^ iArr2[17];
                            d.f1609 = i10;
                            cArr[0] = (char) (i10 >>> 16);
                            cArr[1] = (char) i10;
                            cArr[2] = (char) (i9 >>> 16);
                            cArr[3] = (char) i9;
                            d.m2565(iArr2);
                            int i11 = d.f1606;
                            cArr2[i11 << 1] = cArr[0];
                            cArr2[(i11 << 1) + 1] = cArr[1];
                            cArr2[(i11 << 1) + 2] = cArr[2];
                            cArr2[(i11 << 1) + 3] = cArr[3];
                            d.f1606 = i11 + 2;
                        } else {
                            str = new String(cArr2, 0, i);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        private e m4162(int i) {
            int i2 = f3040 + 53;
            int i3 = i2 % 128;
            f3042 = i3;
            if (i2 % 2 != 0) {
                this.f3046 = i;
                int i4 = 73 / 0;
            } else {
                this.f3046 = i;
            }
            f3040 = (i3 + 67) % 128;
            return this;
        }
    }

    static {
        m4112();
        int i = f3001 + 75;
        f2999 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public v(JSONObject jSONObject, iq iqVar) {
        super(iqVar);
        m4144(jSONObject);
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public static /* synthetic */ String m4108() {
        int i = f3001 + 97;
        f2999 = i % 128;
        if (i % 2 != 0) {
            return f3004;
        }
        int i2 = 82 / 0;
        return f3004;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public static /* synthetic */ boolean m4109(v vVar) {
        int i = (f3001 + 9) % 128;
        f2999 = i;
        boolean z = vVar.f3007;
        int i2 = i + 57;
        f3001 = i2 % 128;
        if (i2 % 2 == 0) {
            return z;
        }
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private jh m4110() {
        int i = (f3001 + 101) % 128;
        f2999 = i;
        jh jhVar = this.f3011;
        f3001 = (i + 109) % 128;
        return jhVar;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public static void m4112() {
        f3000 = 16736;
        f3002 = 10434;
        f2998 = 65313;
        f3003 = 1798;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ jh m4114(v vVar) {
        int i = f2999 + 3;
        f3001 = i % 128;
        if (i % 2 == 0) {
            return vVar.m4110();
        }
        vVar.m4110();
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ boolean m4116(v vVar) {
        int i = f3001 + 65;
        f2999 = i % 128;
        int i2 = i % 2;
        boolean z = vVar.f3010;
        if (i2 != 0) {
            return z;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ Class m4118(v vVar, Class cls) {
        int i = f2999 + 99;
        f3001 = i % 128;
        int i2 = i % 2;
        vVar.f3009 = cls;
        if (i2 == 0) {
            return cls;
        }
        throw null;
    }

    public final void onActivityCreated(final Activity activity, final Bundle bundle) {
        m4124((it) new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4153() {
                if (v.m4129(v.this, activity)) {
                    v.m4114(v.this).onActivityCreated(activity, bundle);
                    boolean unused = v.f3001 = (v.f2999 + 103) % 128;
                    v.m4115(v.this, false);
                    Bundle bundle = bundle;
                    if (bundle != null) {
                        v.m4120(v.this, bundle.getBoolean(v.m4108()));
                        if (v.m4128(v.this)) {
                            v.m4115(v.this, true);
                        }
                        v.m4117(v.this, true);
                        return;
                    }
                    v.m4120(v.this, false);
                }
            }
        });
        int i = f2999 + 105;
        f3001 = i % 128;
        if (i % 2 != 0) {
            int i2 = 98 / 0;
        }
    }

    public final void onActivityDestroyed(final Activity activity) {
        m4124((it) new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4151() {
                if (v.m4129(v.this, activity)) {
                    s.m4074(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m4152() {
                            v.m4114(v.this).onActivityDestroyed(activity);
                        }
                    });
                    if (v.m4116(v.this) && v.m4128(v.this) && activity.isFinishing()) {
                        v.this.m4132(activity);
                    }
                }
            }
        });
        f3001 = (f2999 + 19) % 128;
    }

    public final void onActivityPaused(final Activity activity) {
        s.m4074(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4158() {
                if (v.m4129(v.this, activity)) {
                    v.m4114(v.this).onActivityPaused(activity);
                }
            }
        });
        f3001 = (f2999 + 93) % 128;
    }

    public final void onActivityResumed(final Activity activity) {
        m4124((it) new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4148() {
                if (v.m4129(v.this, activity)) {
                    s.m4074(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m4149() {
                            v.m4114(v.this).onActivityResumed(activity);
                        }
                    });
                    v.m4130(v.this, false);
                    v.m4115(v.this, true);
                    if ((!v.m4128(v.this) || v.m4119(v.this)) && !activity.isFinishing()) {
                        v vVar = v.this;
                        Activity activity = activity;
                        vVar.m4141(activity, v.m4122(activity));
                    }
                    v.m4117(v.this, false);
                }
            }
        });
        int i = f2999 + 63;
        f3001 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public final void onActivitySaveInstanceState(final Activity activity, final Bundle bundle) {
        m4124((it) new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4159() {
                if (v.m4129(v.this, activity)) {
                    v.m4114(v.this).onActivitySaveInstanceState(activity, bundle);
                    Bundle bundle = bundle;
                    if (bundle != null) {
                        bundle.putBoolean(v.m4108(), v.m4128(v.this));
                    }
                    v.m4130(v.this, true);
                }
            }
        });
        int i = f2999 + 45;
        f3001 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public final void onActivityStarted(final Activity activity) {
        s.m4074(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4155() {
                if (v.m4129(v.this, activity)) {
                    v.m4114(v.this).onActivityStarted(activity);
                }
            }
        });
        int i = f3001 + 85;
        f2999 = i % 128;
        if (i % 2 == 0) {
            int i2 = 17 / 0;
        }
    }

    public final void onActivityStopped(final Activity activity) {
        m4124((it) new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4156() {
                if (v.m4129(v.this, activity)) {
                    s.m4074(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m4157() {
                            v.m4114(v.this).onActivityStopped(activity);
                        }
                    });
                    if (v.m4116(v.this) && !v.m4109(v.this) && activity.isFinishing()) {
                        v.this.m4132(activity);
                    }
                }
            }
        });
        int i = f3001 + 69;
        f2999 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final /* synthetic */ View m4140(Object obj) {
        f2999 = (f3001 + 39) % 128;
        View r2 = m4126((Activity) obj);
        f2999 = (f3001 + 33) % 128;
        return r2;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ void m4143(Object obj, List list) {
        int i = f3001 + 5;
        f2999 = i % 128;
        int i2 = i % 2;
        m4127((Activity) obj, (List<WebView>) list);
        if (i2 != 0) {
            f3001 = (f2999 + 9) % 128;
            return;
        }
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static String m4111(Activity activity) {
        int i = f2999 + 61;
        f3001 = i % 128;
        int i2 = i % 2;
        int hashCode = activity.hashCode();
        if (i2 == 0) {
            return Integer.toHexString(hashCode);
        }
        Integer.toHexString(hashCode);
        throw null;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private boolean m4113(Activity activity) {
        Class<?> cls = activity.getClass();
        if (this.f3009 == null) {
            return false;
        }
        if (e.m4168(this.f3006)) {
            boolean equals = this.f3009.equals(cls);
            int i = f3001 + 27;
            f2999 = i % 128;
            if (i % 2 != 0) {
                return equals;
            }
            throw null;
        }
        boolean isAssignableFrom = this.f3009.isAssignableFrom(cls);
        int i2 = f2999 + 71;
        f3001 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 23 / 0;
        }
        return isAssignableFrom;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ boolean m4117(v vVar, boolean z) {
        int i = f2999 + 21;
        int i2 = i % 128;
        f3001 = i2;
        int i3 = i % 2;
        vVar.f3005 = z;
        if (i3 != 0) {
            int i4 = 21 / 0;
        }
        int i5 = i2 + 93;
        f2999 = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ boolean m4119(v vVar) {
        int i = f3001;
        int i2 = i + 65;
        f2999 = i2 % 128;
        int i3 = i2 % 2;
        boolean z = vVar.f3005;
        if (i3 != 0) {
            int i4 = i + 93;
            f2999 = i4 % 128;
            if (i4 % 2 != 0) {
                return z;
            }
            throw null;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ e m4121(v vVar) {
        int i = f2999;
        f3001 = (i + 21) % 128;
        e eVar = vVar.f3006;
        int i2 = i + 99;
        f3001 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 29 / 0;
        }
        return eVar;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ boolean m4128(v vVar) {
        int i = (f3001 + 71) % 128;
        f2999 = i;
        boolean z = vVar.f3008;
        int i2 = i + 111;
        f3001 = i2 % 128;
        if (i2 % 2 == 0) {
            return z;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ void m4133(Object obj) {
        f2999 = (f3001 + 117) % 128;
        m4132((Activity) obj);
        f3001 = (f2999 + 81) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ boolean m4120(v vVar, boolean z) {
        int i = f3001;
        f2999 = (i + 59) % 128;
        vVar.f3008 = z;
        f2999 = (i + 45) % 128;
        return z;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ String m4122(Activity activity) {
        f2999 = (f3001 + 45) % 128;
        String r1 = m4111(activity);
        f2999 = (f3001 + 7) % 128;
        return r1;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ boolean m4129(v vVar, Activity activity) {
        int i = f3001 + 11;
        f2999 = i % 128;
        int i2 = i % 2;
        boolean r2 = vVar.m4113(activity);
        if (i2 == 0) {
            int i3 = 48 / 0;
        }
        int i4 = f2999 + 39;
        f3001 = i4 % 128;
        if (i4 % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final /* synthetic */ void m4134(Object obj, String str) {
        f3001 = (f2999 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        m4141((Activity) obj, str);
        f3001 = (f2999 + 49) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m4137(jh jhVar) {
        int i = f2999 + 83;
        f3001 = i % 128;
        int i2 = i % 2;
        this.f3011 = jhVar;
        if (i2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ boolean m4115(v vVar, boolean z) {
        int i = f3001;
        int i2 = i + 33;
        f2999 = i2 % 128;
        int i3 = i2 % 2;
        vVar.f3010 = z;
        if (i3 != 0) {
            int i4 = i + 77;
            f2999 = i4 % 128;
            if (i4 % 2 != 0) {
                return z;
            }
            throw null;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ boolean m4130(v vVar, boolean z) {
        int i = f2999;
        f3001 = (i + 21) % 128;
        vVar.f3007 = z;
        int i2 = i + 17;
        f3001 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 6 / 0;
        }
        return z;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final p<WebView, Activity> m4135() {
        f3001 = (f2999 + 51) % 128;
        return this;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m4138() {
        int i = f2999 + 79;
        f3001 = i % 128;
        if (i % 2 == 0) {
            ji.m3669().m3672(this);
            f3001 = (f2999 + 103) % 128;
            return;
        }
        ji.m3669().m3672(this);
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0016, code lost:
        if (com.ironsource.adqualitysdk.sdk.i.v.e.m4164(r2.f3006) != false) goto L_0x002e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0020, code lost:
        if (com.ironsource.adqualitysdk.sdk.i.v.e.m4164(r2.f3006) != true) goto L_0x0022;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002e, code lost:
        com.ironsource.adqualitysdk.sdk.i.s.m4070(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0031, code lost:
        return;
     */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void m4124(com.ironsource.adqualitysdk.sdk.i.it r3) {
        /*
            r2 = this;
            int r0 = f3001
            int r0 = r0 + 83
            int r1 = r0 % 128
            f2999 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0019
            com.ironsource.adqualitysdk.sdk.i.v$e r0 = r2.f3006
            boolean r0 = com.ironsource.adqualitysdk.sdk.i.v.e.m4164((com.ironsource.adqualitysdk.sdk.i.v.e) r0)
            r1 = 19
            int r1 = r1 / 0
            if (r0 == 0) goto L_0x0022
            goto L_0x002e
        L_0x0019:
            com.ironsource.adqualitysdk.sdk.i.v$e r0 = r2.f3006
            boolean r0 = com.ironsource.adqualitysdk.sdk.i.v.e.m4164((com.ironsource.adqualitysdk.sdk.i.v.e) r0)
            r1 = 1
            if (r0 == r1) goto L_0x002e
        L_0x0022:
            com.ironsource.adqualitysdk.sdk.i.s.m4072(r3)
            int r3 = f2999
            int r3 = r3 + 47
            int r3 = r3 % 128
            f3001 = r3
            return
        L_0x002e:
            com.ironsource.adqualitysdk.sdk.i.s.m4070(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.v.m4124(com.ironsource.adqualitysdk.sdk.i.it):void");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m4131() {
        f2999 = (f3001 + 31) % 128;
        m4219((p) null);
        m4137((jh) null);
        ji.m3669().m3671(this);
        int i = f2999 + 81;
        f3001 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m4136(final Activity activity) {
        s.m4074(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4150() {
                if (v.m4129(v.this, activity)) {
                    v.m4114(v.this).m3667(activity);
                }
            }
        });
        f3001 = (f2999 + 7) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m4139(final Activity activity) {
        s.m4074(new it() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4154() {
                if (v.m4129(v.this, activity)) {
                    v.m4114(v.this).m3668(activity);
                }
            }
        });
        int i = f3001 + 115;
        f2999 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m4144(JSONObject jSONObject) {
        e eVar = new e(this, jSONObject);
        m4180((w<T>.e) eVar);
        this.f3006 = eVar;
        s.m4065(new it() {

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static int f3012 = 0;

            /* renamed from: ｋ  reason: contains not printable characters */
            private static int f3013 = 1;

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static long f3014 = 4990807707552663920L;

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
            /* JADX WARNING: Failed to insert additional move for type inference */
            /* JADX WARNING: Multi-variable type inference failed */
            /* renamed from: ﻛ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String m4145(java.lang.String r9, int r10) {
                /*
                    if (r9 == 0) goto L_0x0006
                    char[] r9 = r9.toCharArray()
                L_0x0006:
                    char[] r9 = (char[]) r9
                    java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
                    monitor-enter(r0)
                    long r1 = f3014     // Catch:{ all -> 0x0034 }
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
                    long r7 = f3014     // Catch:{ all -> 0x0034 }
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
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.v.AnonymousClass1.m4145(java.lang.String, int):java.lang.String");
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m4146() {
                try {
                    v vVar = v.this;
                    v.m4118(vVar, (Class) Class.forName(e.m4171(v.m4121(vVar))));
                    s.m4070(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m4147() {
                            v.this.m4138();
                        }
                    });
                    f3013 = (f3012 + 31) % 128;
                } catch (ClassNotFoundException e) {
                    String intern = m4145("ᕷၵ塡臱ᔶ奦쫵巈チ缬莘庶蓡虉Ꙁ摙ꪡ尭찄舅", TextUtils.getOffsetAfter("", 0)).intern();
                    StringBuilder sb = new StringBuilder();
                    sb.append(m4145("呰ᔬ剿鿏吵尮샭䏰燂稼鶶ᾃ膨豺롱╙꿲嘸퉿쌄箿፹ᶱګ뚃㻼❰ⅹ尐", ViewConfiguration.getMaximumDrawingCacheSize() >> 24).intern());
                    sb.append(e.m4171(v.m4121(v.this)));
                    sb.append(m4145("蠒镛駙⎖蠨?", -1 - TextUtils.indexOf("", '0', 0)).intern());
                    sb.append(e.getLocalizedMessage());
                    n.m3961(intern, sb.toString());
                }
            }
        });
        int i = f2999 + 71;
        f3001 = i % 128;
        if (i % 2 != 0) {
            int i2 = 95 / 0;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static View m4126(Activity activity) {
        f3001 = (f2999 + 105) % 128;
        View findViewById = activity.findViewById(16908290);
        int i = f2999 + 7;
        f3001 = i % 128;
        if (i % 2 != 0) {
            int i2 = 92 / 0;
        }
        return findViewById;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m4132(Activity activity) {
        boolean z;
        int i = f3001 + 53;
        f2999 = i % 128;
        if (i % 2 == 0) {
            super.m4176(activity);
            z = true;
        } else {
            super.m4176(activity);
            z = false;
        }
        this.f3008 = z;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m4141(Activity activity, String str) {
        if (this.f3008) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(ik.f2442, true);
                f2999 = (f3001 + 105) % 128;
            } catch (JSONException e2) {
                String intern = m4123("칡饓ᛡ黇?躑总蔦?䦔旻줧뿦㱶鋌", (ViewConfiguration.getPressedStateDuration() >> 16) + 17).intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m4123("೴≳ꤙ㺛荋俊熘酋遛⑶櫆ᒺ㧂䕻Т뽾㾁藘䦔旻쟤附䁅萡쎎㑄捝⯉㶲", 33 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1))).intern());
                sb.append(e2.getLocalizedMessage());
                n.m3961(intern, sb.toString());
            }
            m4182(jSONObject, activity, str);
            return;
        }
        int i = f2999 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f3001 = i % 128;
        int i2 = i % 2;
        this.f3008 = true;
        super.m4177(activity, str);
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m4127(Activity activity, List<WebView> list) {
        f2999 = (f3001 + 69) % 128;
        Activity activity2 = activity;
        ke.m3894(activity2, WebView.class, e.m4169(this.f3006), e.m4166(this.f3006), false, false, (List<Integer>) null, this.f3006.f3072, list);
        int i = f3001 + 31;
        f2999 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final ab m4142() {
        ac acVar = new ac();
        int i = f2999 + 89;
        f3001 = i % 128;
        if (i % 2 == 0) {
            return acVar;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m4123(java.lang.String r12, int r13) {
        /*
            if (r12 == 0) goto L_0x0006
            char[] r12 = r12.toCharArray()
        L_0x0006:
            char[] r12 = (char[]) r12
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.m.f2892
            monitor-enter(r0)
            int r1 = r12.length     // Catch:{ all -> 0x005b }
            char[] r1 = new char[r1]     // Catch:{ all -> 0x005b }
            r2 = 0
            com.ironsource.adqualitysdk.sdk.i.m.f2891 = r2     // Catch:{ all -> 0x005b }
            r3 = 2
            char[] r3 = new char[r3]     // Catch:{ all -> 0x005b }
        L_0x0014:
            int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
            int r5 = r12.length     // Catch:{ all -> 0x005b }
            if (r4 >= r5) goto L_0x006e
            char r5 = r12[r4]     // Catch:{ all -> 0x005b }
            r3[r2] = r5     // Catch:{ all -> 0x005b }
            int r4 = r4 + 1
            char r4 = r12[r4]     // Catch:{ all -> 0x005b }
            r5 = 1
            r3[r5] = r4     // Catch:{ all -> 0x005b }
            r4 = 58224(0xe370, float:8.1589E-41)
            r6 = r2
        L_0x0028:
            r7 = 16
            if (r6 >= r7) goto L_0x005d
            char r7 = r3[r5]     // Catch:{ all -> 0x005b }
            char r8 = r3[r2]     // Catch:{ all -> 0x005b }
            int r9 = r8 + r4
            int r10 = r8 << 4
            char r11 = f3000     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = f2998     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x005b }
            r3[r5] = r7     // Catch:{ all -> 0x005b }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = f3003     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = f3002     // Catch:{ all -> 0x005b }
            int r7 = r7 + r10
            r7 = r7 ^ r9
            int r8 = r8 - r7
            char r7 = (char) r8     // Catch:{ all -> 0x005b }
            r3[r2] = r7     // Catch:{ all -> 0x005b }
            r7 = 40503(0x9e37, float:5.6757E-41)
            int r4 = r4 - r7
            int r6 = r6 + 1
            goto L_0x0028
        L_0x005b:
            r12 = move-exception
            goto L_0x0075
        L_0x005d:
            int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
            char r6 = r3[r2]     // Catch:{ all -> 0x005b }
            r1[r4] = r6     // Catch:{ all -> 0x005b }
            int r6 = r4 + 1
            char r5 = r3[r5]     // Catch:{ all -> 0x005b }
            r1[r6] = r5     // Catch:{ all -> 0x005b }
            int r4 = r4 + 2
            com.ironsource.adqualitysdk.sdk.i.m.f2891 = r4     // Catch:{ all -> 0x005b }
            goto L_0x0014
        L_0x006e:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x005b }
            r12.<init>(r1, r2, r13)     // Catch:{ all -> 0x005b }
            monitor-exit(r0)     // Catch:{ all -> 0x005b }
            return r12
        L_0x0075:
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.v.m4123(java.lang.String, int):java.lang.String");
    }
}
