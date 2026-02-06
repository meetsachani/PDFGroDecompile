package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.bb;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONObject;

public final class z extends x<View, Activity> {

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static int f3104 = 1;

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static int f3105 = 0;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f3106 = 147;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private final Map<View, View.OnLayoutChangeListener> f3107 = new WeakHashMap();

    /* renamed from: ﱡ  reason: contains not printable characters */
    private final List<View> f3108 = new ArrayList();

    /* renamed from: ﺙ  reason: contains not printable characters */
    private e f3109 = new e();

    /* renamed from: ﻏ  reason: contains not printable characters */
    private Class f3110;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private final Map<WebView, ab> f3111 = new WeakHashMap();

    /* renamed from: ﻛ  reason: contains not printable characters */
    private is f3112;

    /* renamed from: ｋ  reason: contains not printable characters */
    private final Map<View, z> f3113 = new WeakHashMap();

    /* renamed from: ﾇ  reason: contains not printable characters */
    private jn f3114;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private View.OnLayoutChangeListener f3115;

    public class e {

        /* renamed from: 爫  reason: contains not printable characters */
        private static int f3127 = 0;

        /* renamed from: טּ  reason: contains not printable characters */
        private static long f3128 = 4658657169456397189L;

        /* renamed from: סּ  reason: contains not printable characters */
        private static int f3129 = 1;

        /* renamed from: ףּ  reason: contains not printable characters */
        private static int f3130 = 92;

        /* renamed from: ﭖ  reason: contains not printable characters */
        private List<String> f3131 = new ArrayList();

        /* renamed from: ﭴ  reason: contains not printable characters */
        private boolean f3132;

        /* renamed from: ﭸ  reason: contains not printable characters */
        private List<String> f3133 = new ArrayList();

        /* renamed from: ﮉ  reason: contains not printable characters */
        private List<String> f3134 = new ArrayList();

        /* renamed from: ﮌ  reason: contains not printable characters */
        private List<Integer> f3135 = new ArrayList();

        /* renamed from: ﮐ  reason: contains not printable characters */
        private boolean f3136;

        /* renamed from: ﱟ  reason: contains not printable characters */
        private boolean f3137;

        /* renamed from: ﱡ  reason: contains not printable characters */
        private boolean f3138;

        /* renamed from: ﺙ  reason: contains not printable characters */
        private boolean f3139;

        /* renamed from: ﻏ  reason: contains not printable characters */
        private boolean f3140;

        /* renamed from: ﻐ  reason: contains not printable characters */
        private boolean f3141;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private String f3142;

        /* renamed from: ｋ  reason: contains not printable characters */
        private String f3143;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private String f3144;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private String f3145;

        public e() {
        }

        /* renamed from: ﭖ  reason: contains not printable characters */
        public static /* synthetic */ boolean m4285(e eVar) {
            int i = f3127 + 71;
            f3129 = i % 128;
            int i2 = i % 2;
            boolean z = eVar.f3141;
            if (i2 != 0) {
                return z;
            }
            throw null;
        }

        /* renamed from: ﭴ  reason: contains not printable characters */
        public static /* synthetic */ String m4286(e eVar) {
            int i = f3129 + 7;
            f3127 = i % 128;
            int i2 = i % 2;
            String str = eVar.f3143;
            if (i2 == 0) {
                return str;
            }
            throw null;
        }

        /* renamed from: ﭸ  reason: contains not printable characters */
        public static /* synthetic */ boolean m4287(e eVar) {
            int i = (f3127 + 51) % 128;
            f3129 = i;
            boolean z = eVar.f3137;
            int i2 = i + 71;
            f3127 = i2 % 128;
            if (i2 % 2 == 0) {
                return z;
            }
            throw null;
        }

        /* renamed from: ﮉ  reason: contains not printable characters */
        public static /* synthetic */ boolean m4288(e eVar) {
            int i = f3129;
            f3127 = (i + 13) % 128;
            boolean z = eVar.f3140;
            f3127 = (i + 41) % 128;
            return z;
        }

        /* renamed from: ﮌ  reason: contains not printable characters */
        public static /* synthetic */ List m4289(e eVar) {
            int i = f3127;
            int i2 = i + 19;
            f3129 = i2 % 128;
            int i3 = i2 % 2;
            List<String> list = eVar.f3133;
            if (i3 != 0) {
                f3129 = (i + 29) % 128;
                return list;
            }
            throw null;
        }

        /* renamed from: ﮐ  reason: contains not printable characters */
        public static /* synthetic */ String m4290(e eVar) {
            int i = f3129 + 119;
            f3127 = i % 128;
            int i2 = i % 2;
            String str = eVar.f3142;
            if (i2 != 0) {
                int i3 = 82 / 0;
            }
            return str;
        }

        /* renamed from: ﱟ  reason: contains not printable characters */
        public static /* synthetic */ String m4291(e eVar) {
            int i = f3129 + 97;
            int i2 = i % 128;
            f3127 = i2;
            int i3 = i % 2;
            String str = eVar.f3145;
            if (i3 == 0) {
                f3129 = (i2 + 15) % 128;
                return str;
            }
            throw null;
        }

        /* renamed from: ﱡ  reason: contains not printable characters */
        public static /* synthetic */ boolean m4292(e eVar) {
            int i = f3129;
            f3127 = (i + 101) % 128;
            boolean z = eVar.f3138;
            f3127 = (i + 105) % 128;
            return z;
        }

        /* renamed from: ﺙ  reason: contains not printable characters */
        public static /* synthetic */ boolean m4294(e eVar) {
            int i = (f3127 + 39) % 128;
            f3129 = i;
            boolean z = eVar.f3136;
            f3127 = (i + 25) % 128;
            return z;
        }

        /* renamed from: ﻏ  reason: contains not printable characters */
        public static /* synthetic */ boolean m4296(e eVar) {
            int i = f3127;
            int i2 = i + 75;
            f3129 = i2 % 128;
            int i3 = i2 % 2;
            boolean z = eVar.f3132;
            if (i3 == 0) {
                int i4 = 99 / 0;
            }
            f3129 = (i + 95) % 128;
            return z;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        public static /* synthetic */ List m4300(e eVar) {
            int i = (f3127 + 75) % 128;
            f3129 = i;
            List<String> list = eVar.f3134;
            int i2 = i + 23;
            f3127 = i2 % 128;
            if (i2 % 2 == 0) {
                return list;
            }
            throw null;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public static /* synthetic */ String m4303(e eVar) {
            int i = f3129 + 113;
            f3127 = i % 128;
            int i2 = i % 2;
            String str = eVar.f3144;
            if (i2 == 0) {
                return str;
            }
            throw null;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public static /* synthetic */ boolean m4307(e eVar) {
            int i = (f3127 + 107) % 128;
            f3129 = i;
            boolean z = eVar.f3139;
            f3127 = (i + 99) % 128;
            return z;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public static /* synthetic */ List m4311(e eVar) {
            int i = f3129;
            f3127 = (i + 41) % 128;
            List<String> list = eVar.f3131;
            f3127 = (i + 101) % 128;
            return list;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public static /* synthetic */ List m4316(e eVar) {
            int i = f3127;
            f3129 = (i + 79) % 128;
            List<Integer> list = eVar.f3135;
            f3129 = (i + 35) % 128;
            return list;
        }

        /* renamed from: ﺙ  reason: contains not printable characters */
        private e m4293(boolean z) {
            int i = (f3127 + 45) % 128;
            f3129 = i;
            this.f3132 = z;
            int i2 = i + 7;
            f3127 = i2 % 128;
            if (i2 % 2 == 0) {
                return this;
            }
            throw null;
        }

        /* renamed from: ﻏ  reason: contains not printable characters */
        private e m4295(boolean z) {
            int i = f3127 + 19;
            f3129 = i % 128;
            if (i % 2 == 0) {
                this.f3137 = z;
                int i2 = 1 / 0;
            } else {
                this.f3137 = z;
            }
            return this;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        private e m4297(String str) {
            int i = (f3129 + 53) % 128;
            f3127 = i;
            this.f3145 = str;
            int i2 = i + 115;
            f3129 = i2 % 128;
            if (i2 % 2 != 0) {
                return this;
            }
            throw null;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        private e m4302(boolean z) {
            int i = f3129 + 35;
            int i2 = i % 128;
            f3127 = i2;
            if (i % 2 == 0) {
                this.f3138 = z;
                f3129 = (i2 + 105) % 128;
                return this;
            }
            this.f3138 = z;
            throw null;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        private e m4304(String str) {
            int i = f3129;
            this.f3143 = str;
            f3127 = (i + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
            return this;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private e m4308(String str) {
            int i = (f3129 + 107) % 128;
            f3127 = i;
            this.f3144 = str;
            f3129 = (i + 23) % 128;
            return this;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        private e m4312(String str) {
            int i = f3129 + 69;
            f3127 = i % 128;
            if (i % 2 != 0) {
                this.f3142 = str;
                int i2 = 30 / 0;
            } else {
                this.f3142 = str;
            }
            return this;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        private e m4298(boolean z) {
            int i = f3127 + 113;
            f3129 = i % 128;
            if (i % 2 != 0) {
                this.f3141 = z;
                return this;
            }
            this.f3141 = z;
            throw null;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        private e m4306(boolean z) {
            int i = f3127;
            int i2 = i + 105;
            f3129 = i2 % 128;
            if (i2 % 2 != 0) {
                this.f3139 = z;
                int i3 = i + 25;
                f3129 = i3 % 128;
                if (i3 % 2 != 0) {
                    return this;
                }
                throw null;
            }
            this.f3139 = z;
            throw null;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private e m4310(boolean z) {
            int i = f3129 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f3127 = i % 128;
            if (i % 2 != 0) {
                this.f3140 = z;
                int i2 = 44 / 0;
            } else {
                this.f3140 = z;
            }
            return this;
        }

        public e(JSONObject jSONObject) {
            m4308(jSONObject.optString(m4299("汗氶爵腿쥀若舦㸜讒鍰?뀞굀앫ꘊ뼲＿", 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern()));
            m4297(jSONObject.optString(m4299("h\t⡼厝䂽㍛럡䆽䆒劯ⅿ?羺撲཭쨱", 1 - View.combineMeasuredStates(0, 0)).intern()));
            m4312(jSONObject.optString(m4315("\b\u0004￿�\u000e\u0004\r￮\t￣", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 194, 10 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), false, 5 - TextUtils.getOffsetAfter("", 0)).intern()));
            m4298(jSONObject.optBoolean(m4299("ៃា魽Ⱂ츹零?볡㸵?쮎첧ࠌ??ᩕ聞", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1).intern()));
            jSONObject.optBoolean(m4299("쑦쐓둯쾙휱⨗⁞胕?씃ᠼ츇น뱻籘蟎", 1 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)).intern());
            m4304(jSONObject.optString(m4299("௽ஈꍙ?롂ꛁ伤퐞쪥꩜듔힭", TextUtils.getCapsMode("", 0, 0) + 1).intern()));
            m4302(jSONObject.optBoolean(m4315("\u0005\u0000￝\u0001\u0012\u0005\u0010�￪\u000f", 240 - AndroidCharacter.getMirror('0'), (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 9, true, 1 - View.resolveSize(0, 0)).intern()));
            m4314(jSONObject.optBoolean(m4315("\u0007\u0007￠\u0011\u0000\t\u000f\u000e\u0001\n\r￾\u0000￮\u0000\t￿ￜ", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + PsExtractor.AUDIO_STREAM, 18 - (ViewConfiguration.getFadingEdgeLength() >> 16), false, View.combineMeasuredStates(0, 0) + 8).intern()));
            m4306(jSONObject.optBoolean(m4299("㹡㸓뛍촭鵞鷡퀇樷?轀迎", -ImageFormat.getBitsPerPixel(0)).intern()));
            m4310(jSONObject.optBoolean(m4315("\n\u000b\t￻￠￷\f￷\t￹\b￿\u0006", 198 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 13 - View.MeasureSpec.makeMeasureSpec(0, 0), false, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1).intern(), true));
            m4295(jSONObject.optBoolean(m4315("\u000e\f￣￺\u000b\r\u0011￞￾\f", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 194, Color.rgb(0, 0, 0) + 16777226, true, (ViewConfiguration.getFadingEdgeLength() >> 16) + 1).intern()));
            m4293(jSONObject.optBoolean(m4315("\f\n￾￻￿\f\u0002￮\b\u0003￻￧\b￩\r\u0011￿\u0003￰\r\r￿�\t", 194 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 24 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), true, 2 - View.MeasureSpec.getMode(0)).intern(), true));
            m4305((List<Integer>) kc.m3872(jSONObject.optJSONArray(m4315("�\u0001\u000e\u000b￼￡\u000f", (ViewConfiguration.getTouchSlop() >> 8) + 196, 8 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), true, (ViewConfiguration.getJumpTapTimeout() >> 16) + 3).intern())));
            m4301((List<String>) kc.m3872(jSONObject.optJSONArray(m4299("梮棏謬담寣蛌䖊⤅ꃠ䧏듣?雬柝ꋛ캊蒢ᖡ킌뢜", 1 - (Process.myPid() >> 22)).intern())));
            m4313((List<String>) kc.m3872(jSONObject.optJSONArray(m4299("瓫璝郟雤伔验憋㷬苾蓺崆ꢤ볰닖猩뺲", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern())));
            m4309((List<String>) kc.m3872(jSONObject.optJSONArray(m4299("ꉇꈤꑬ?삜칕䰠㟷벩춐튚?縀栋", 1 - (ViewConfiguration.getTouchSlop() >> 8)).intern())));
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        private e m4314(boolean z) {
            int i = f3129 + 45;
            f3127 = i % 128;
            if (i % 2 != 0) {
                this.f3136 = z;
                int i2 = 14 / 0;
            } else {
                this.f3136 = z;
            }
            return this;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        private e m4301(List<String> list) {
            if (list != null) {
                int i = f3129 + 73;
                f3127 = i % 128;
                if (i % 2 == 0) {
                    this.f3134 = list;
                } else {
                    this.f3134 = list;
                    throw null;
                }
            }
            int i2 = f3127 + 1;
            f3129 = i2 % 128;
            if (i2 % 2 != 0) {
                return this;
            }
            throw null;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﻐ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m4299(java.lang.String r9, int r10) {
            /*
                if (r9 == 0) goto L_0x0006
                char[] r9 = r9.toCharArray()
            L_0x0006:
                char[] r9 = (char[]) r9
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
                monitor-enter(r0)
                long r1 = f3128     // Catch:{ all -> 0x0034 }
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
                long r7 = f3128     // Catch:{ all -> 0x0034 }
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
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.z.e.m4299(java.lang.String, int):java.lang.String");
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private e m4309(List<String> list) {
            if (list != null) {
                int i = f3127 + 67;
                f3129 = i % 128;
                if (i % 2 == 0) {
                    this.f3133 = list;
                    int i2 = 9 / 0;
                } else {
                    this.f3133 = list;
                }
            }
            int i3 = f3129 + 33;
            f3127 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 65 / 0;
            }
            return this;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        private e m4305(List<Integer> list) {
            int i = f3127;
            f3129 = (i + 7) % 128;
            if (list != null) {
                this.f3135 = list;
            }
            int i2 = i + 97;
            f3129 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 89 / 0;
            }
            return this;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        private e m4313(List<String> list) {
            int i = f3127 + 85;
            int i2 = i % 128;
            f3129 = i2;
            if (i % 2 != 0) {
                if (list != null) {
                    this.f3131 = list;
                }
                f3127 = (i2 + 105) % 128;
                return this;
            }
            throw null;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﾒ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m4315(java.lang.String r6, int r7, int r8, boolean r9, int r10) {
            /*
                if (r6 == 0) goto L_0x0006
                char[] r6 = r6.toCharArray()
            L_0x0006:
                char[] r6 = (char[]) r6
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.b.f694
                monitor-enter(r0)
                char[] r1 = new char[r8]     // Catch:{ all -> 0x002f }
                r2 = 0
                com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
            L_0x0010:
                int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                if (r3 >= r8) goto L_0x0031
                char r3 = r6[r3]     // Catch:{ all -> 0x002f }
                com.ironsource.adqualitysdk.sdk.i.b.f693 = r3     // Catch:{ all -> 0x002f }
                int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                int r4 = com.ironsource.adqualitysdk.sdk.i.b.f693     // Catch:{ all -> 0x002f }
                int r4 = r4 + r7
                char r4 = (char) r4     // Catch:{ all -> 0x002f }
                r1[r3] = r4     // Catch:{ all -> 0x002f }
                int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                char r4 = r1[r3]     // Catch:{ all -> 0x002f }
                int r5 = f3130     // Catch:{ all -> 0x002f }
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
                if (r10 <= 0) goto L_0x0048
                com.ironsource.adqualitysdk.sdk.i.b.f696 = r10     // Catch:{ all -> 0x002f }
                char[] r6 = new char[r8]     // Catch:{ all -> 0x002f }
                java.lang.System.arraycopy(r1, r2, r6, r2, r8)     // Catch:{ all -> 0x002f }
                int r7 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
                int r10 = r8 - r7
                java.lang.System.arraycopy(r6, r2, r1, r10, r7)     // Catch:{ all -> 0x002f }
                int r7 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
                int r10 = r8 - r7
                java.lang.System.arraycopy(r6, r7, r1, r2, r10)     // Catch:{ all -> 0x002f }
            L_0x0048:
                if (r9 == 0) goto L_0x0060
                char[] r6 = new char[r8]     // Catch:{ all -> 0x002f }
                com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
            L_0x004e:
                int r7 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                if (r7 >= r8) goto L_0x005f
                int r9 = r8 - r7
                int r9 = r9 + -1
                char r9 = r1[r9]     // Catch:{ all -> 0x002f }
                r6[r7] = r9     // Catch:{ all -> 0x002f }
                int r7 = r7 + 1
                com.ironsource.adqualitysdk.sdk.i.b.f695 = r7     // Catch:{ all -> 0x002f }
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
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.z.e.m4315(java.lang.String, int, int, boolean, int):java.lang.String");
        }
    }

    public z(JSONObject jSONObject, is isVar) {
        m4268(jSONObject, isVar);
        m4252();
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ e m4251(z zVar) {
        int i = f3105 + 47;
        f3104 = i % 128;
        int i2 = i % 2;
        e eVar = zVar.f3109;
        if (i2 != 0) {
            return eVar;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ Class m4255(z zVar) {
        int i = f3104 + 43;
        f3105 = i % 128;
        int i2 = i % 2;
        Class cls = zVar.f3110;
        if (i2 != 0) {
            int i3 = 6 / 0;
        }
        return cls;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ View.OnLayoutChangeListener m4260(z zVar) {
        int i = f3105;
        f3104 = (i + 99) % 128;
        View.OnLayoutChangeListener onLayoutChangeListener = zVar.f3115;
        f3104 = (i + 67) % 128;
        return onLayoutChangeListener;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ List m4266(z zVar) {
        int i = f3105;
        int i2 = i + 91;
        f3104 = i2 % 128;
        int i3 = i2 % 2;
        List<View> list = zVar.f3108;
        if (i3 != 0) {
            int i4 = i + 59;
            f3104 = i4 % 128;
            if (i4 % 2 != 0) {
                return list;
            }
            throw null;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final /* synthetic */ String m4269(Object obj) {
        f3104 = (f3105 + 5) % 128;
        String r2 = m4265();
        f3104 = (f3105 + 41) % 128;
        return r2;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m4256(List<View> list) {
        int i = (f3105 + 19) % 128;
        f3104 = i;
        f3105 = (i + 81) % 128;
        int i2 = 0;
        while (i2 < list.size()) {
            int i3 = f3105 + 89;
            f3104 = i3 % 128;
            if (i3 % 2 == 0) {
                m4253(list.get(i2), this.f3109);
                i2 += 78;
            } else {
                m4253(list.get(i2), this.f3109);
                i2++;
            }
        }
        int i4 = f3104 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f3105 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ Map m4257(z zVar) {
        int i = f3104;
        f3105 = (i + 103) % 128;
        Map<View, View.OnLayoutChangeListener> map = zVar.f3107;
        int i2 = i + 59;
        f3105 = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m4265() {
        int i = f3104 + 27;
        f3105 = i % 128;
        if (i % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m4268(JSONObject jSONObject, is isVar) {
        this.f3109 = new e(jSONObject);
        this.f3112 = isVar;
        int i = f3105 + 95;
        f3104 = i % 128;
        if (i % 2 == 0) {
            int i2 = 28 / 0;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m4271(final View view) {
        Activity r1;
        try {
            if (this.f3110 == null) {
                this.f3110 = Class.forName(e.m4303(this.f3109));
            }
            final Activity r0 = ji.m3669().m3675();
            if (r0 != null) {
                if ((!e.m4300(this.f3109).isEmpty()) && (r1 = ke.m3906(view)) != null) {
                    int i = f3104 + 33;
                    f3105 = i % 128;
                    if (i % 2 != 0) {
                        e.m4300(this.f3109).contains(r1.getClass().getName());
                        throw null;
                    } else if (e.m4300(this.f3109).contains(r1.getClass().getName())) {
                        return;
                    }
                }
                s.m4074(new it() {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m4280() {
                        z.m4266(z.this).clear();
                        z.m4258(r0, view, z.m4255(z.this), e.m4307(z.m4251(z.this)), e.m4316(z.m4251(z.this)), e.m4311(z.m4251(z.this)), z.m4266(z.this));
                        if (ke.m3905(view, z.m4255(z.this), (String) null, e.m4316(z.m4251(z.this)), e.m4311(z.m4251(z.this)))) {
                            z.m4266(z.this).add(view);
                        }
                        final ArrayList arrayList = new ArrayList(z.m4266(z.this));
                        if (e.m4296(z.m4251(z.this))) {
                            s.m4072(new it() {
                                /* renamed from: ﾒ  reason: contains not printable characters */
                                public final void m4281() {
                                    z.m4259(z.this, arrayList);
                                }
                            });
                        } else {
                            z.m4259(z.this, arrayList);
                        }
                    }
                });
                f3105 = (f3104 + 87) % 128;
            }
        } catch (Throwable th) {
            String intern = m4263("\u0002\u000f￳\u0006\u0002\u0014￞\u0001\u0010￥￾\u000b\u0001\t", AndroidCharacter.getMirror('0') + 198, 14 - KeyEvent.normalizeMetaState(0), false, 2 - Color.blue(0)).intern();
            StringBuilder sb = new StringBuilder();
            sb.append(m4263("￁\b\u0006\u0015\u0015\n\u000f\b￁\u0004\r\u0002\u0014\u0014￁￦\u0013\u0013\u0010\u0013", 242 - Color.alpha(0), Gravity.getAbsoluteGravity(0, 0) + 20, false, 16 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1))).intern());
            sb.append(e.m4303(this.f3109));
            sb.append(m4263("￼￼\t", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 183, 3 - (ViewConfiguration.getDoubleTapTimeout() >> 16), false, KeyEvent.keyCodeFromString("") + 1).intern());
            sb.append(th.getLocalizedMessage());
            n.m3961(intern, sb.toString());
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m4258(Activity activity, View view, Class cls, boolean z, List list, List list2, List list3) {
        f3105 = (f3104 + 45) % 128;
        m4264(activity, view, cls, z, list, list2, list3);
        int i = f3105 + 35;
        f3104 = i % 128;
        if (i % 2 == 0) {
            int i2 = 55 / 0;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0010, code lost:
        if (r5 != null) goto L_0x0015;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0013, code lost:
        if (r5 != null) goto L_0x0015;
     */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean m4267(android.view.View r4, java.util.List<java.lang.String> r5) {
        /*
            int r0 = f3104
            r1 = 1
            int r0 = r0 + r1
            int r2 = r0 % 128
            f3105 = r2
            int r0 = r0 % 2
            r2 = 0
            if (r0 == 0) goto L_0x0013
            r0 = 34
            int r0 = r0 / r2
            if (r5 == 0) goto L_0x0076
            goto L_0x0015
        L_0x0013:
            if (r5 == 0) goto L_0x0076
        L_0x0015:
            boolean r0 = r5.isEmpty()
            r0 = r0 ^ r1
            if (r0 == 0) goto L_0x0076
            int r0 = f3105
            int r0 = r0 + 55
            int r3 = r0 % 128
            f3104 = r3
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0066
            java.lang.Class r4 = r4.getClass()
            java.lang.Package r4 = r4.getPackage()
            java.lang.String r4 = r4.getName()
            java.util.Iterator r5 = r5.iterator()
        L_0x0038:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x0065
            int r0 = f3104
            int r0 = r0 + 29
            int r0 = r0 % 128
            f3105 = r0
            java.lang.Object r0 = r5.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = m4262((java.lang.String) r0)
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 != 0) goto L_0x0038
            boolean r0 = r4.startsWith(r0)
            if (r0 == 0) goto L_0x0038
            int r4 = f3104
            int r4 = r4 + 91
            int r4 = r4 % 128
            f3105 = r4
            return r1
        L_0x0065:
            return r2
        L_0x0066:
            java.lang.Class r4 = r4.getClass()
            java.lang.Package r4 = r4.getPackage()
            r4.getName()
            r5.iterator()
            r4 = 0
            throw r4
        L_0x0076:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.z.m4267(android.view.View, java.util.List):boolean");
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m4252() {
        this.f3115 = new View.OnLayoutChangeListener() {

            /* renamed from: ﻛ  reason: contains not printable characters */
            private static long f3122 = -6175835902017714688L;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static int f3123 = 1;

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static int f3124;

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
            /* JADX WARNING: Failed to insert additional move for type inference */
            /* JADX WARNING: Multi-variable type inference failed */
            /* renamed from: ﾇ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String m4282(java.lang.String r6, int r7) {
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
                    long r4 = f3122     // Catch:{ all -> 0x002d }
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
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.z.AnonymousClass3.m4282(java.lang.String, int):java.lang.String");
            }

            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                int i9 = f3123 + 53;
                f3124 = i9 % 128;
                if (i9 % 2 == 0) {
                    try {
                        z.this.m4271(view);
                        int i10 = f3124 + 117;
                        f3123 = i10 % 128;
                        if (i10 % 2 == 0) {
                            int i11 = 40 / 0;
                        }
                    } catch (Throwable th) {
                        kb.m3855(m4282("䙖斴ǟⷠ줵酝뵃墉ҫ⃆찓鑋", 9182 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1))).intern(), m4282("䙅ࠡ?겖缾솿鎛戫㒸蚄䥐ᯝ뱎໥킨ꍄ痀잾陈堒⪨﵇", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 20051).intern(), th, false);
                    }
                } else {
                    z.this.m4271(view);
                    throw null;
                }
            }
        };
        this.f3114 = new jn() {
            /* renamed from: ﻐ  reason: contains not printable characters */
            public final void m4283(View view) {
                view.removeOnLayoutChangeListener(z.m4260(z.this));
                z.m4257(z.this).remove(view);
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final void m4284(View view) {
                view.addOnLayoutChangeListener(z.m4260(z.this));
                z.m4257(z.this).put(view, z.m4260(z.this));
            }
        };
        jj.m3689().m3695(this.f3114);
        int i = f3104 + 101;
        f3105 = i % 128;
        if (i % 2 != 0) {
            int i2 = 89 / 0;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m4259(z zVar, List list) {
        int i = f3104 + 99;
        f3105 = i % 128;
        int i2 = i % 2;
        zVar.m4256((List<View>) list);
        if (i2 != 0) {
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m4270() {
        m4219((p) null);
        jj.m3689().m3696(this.f3114);
        HashSet hashSet = new HashSet(this.f3107.keySet());
        this.f3107.clear();
        Iterator it2 = hashSet.iterator();
        while (!(!it2.hasNext())) {
            f3104 = (f3105 + 33) % 128;
            ((View) it2.next()).removeOnLayoutChangeListener(this.f3115);
            f3104 = (f3105 + 29) % 128;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m4253(View view, e eVar) {
        List list;
        if (!m4254(view)) {
            return;
        }
        if (e.m4292(eVar)) {
            f3105 = (f3104 + 117) % 128;
            if (this.f3113.get(view) == null) {
                this.f3113.put(view, this);
                m4217(new JSONObject(), view, null);
            } else if (e.m4294(eVar)) {
                m4217(new JSONObject(), view, null);
                f3105 = (f3104 + 95) % 128;
            }
        } else {
            ArrayList arrayList = new ArrayList();
            ke.m3898(view, WebView.class, false, e.m4307(eVar), e.m4316(eVar), e.m4311(eVar), arrayList);
            if (view instanceof WebView) {
                f3105 = (f3104 + 43) % 128;
                arrayList.add((WebView) view);
                f3104 = (f3105 + 9) % 128;
            }
            Iterator it2 = arrayList.iterator();
            while (!(!it2.hasNext())) {
                WebView webView = (WebView) it2.next();
                if (this.f3113.get(webView) == null && webView.getClass().getName().startsWith(e.m4291(eVar))) {
                    ac acVar = new ac();
                    this.f3111.put(webView, acVar);
                    String r5 = e.m4290(eVar);
                    if (TextUtils.isEmpty(e.m4286(eVar))) {
                        f3105 = (f3104 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
                        list = null;
                    } else {
                        list = Arrays.asList(e.m4286(eVar).split(m4263("\u0000", Drawable.resolveOpacity(0, 0) + 191, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1, true, -(ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1))).intern()));
                    }
                    acVar.m313(r5, list, e.m4288(eVar), e.m4285(eVar), e.m4287(eVar));
                    acVar.m4219(m4261());
                    acVar.m312(webView);
                    acVar.m316(Integer.toHexString(webView.hashCode()));
                    this.f3113.put(webView, this);
                }
            }
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static <E extends View> void m4264(Activity activity, View view, Class<E> cls, boolean z, List<Integer> list, List<String> list2, List<E> list3) {
        int i = f3105 + 93;
        int i2 = i % 128;
        f3104 = i2;
        if (i % 2 == 0) {
            throw null;
        } else if (view != null) {
            f3105 = (i2 + 71) % 128;
            ke.m3898(view, cls, false, z, list, list2, list3);
        } else {
            ke.m3907(activity, cls, z, list, list2, list3);
            f3105 = (f3104 + 7) % 128;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private p<WebView, Activity> m4261() {
        AnonymousClass1 r0 = new bb.e() {
            /* renamed from: ﻐ  reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m4272(JSONObject jSONObject, Object obj, Object obj2) {
                z.this.m4214(jSONObject, (WebView) obj, (Activity) obj2);
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m4273(JSONObject jSONObject, Object obj, Object obj2) {
                z.this.m4215(jSONObject, (WebView) obj, (Activity) obj2);
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m4274(JSONObject jSONObject, Object obj, Object obj2) {
                z.this.m4217(jSONObject, (WebView) obj, (Activity) obj2);
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m4276(JSONObject jSONObject, Object obj, Object obj2) {
                z.this.m4220(jSONObject, (WebView) obj, (Activity) obj2);
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m4278(JSONObject jSONObject, Object obj, Object obj2) {
                z.this.m4222(jSONObject, (WebView) obj, (Activity) obj2);
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m4275(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                z.this.m4218(jSONObject, (WebView) obj, obj2, (Activity) obj3);
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m4277(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                z.this.m4221(jSONObject, (WebView) obj, obj2, (Activity) obj3);
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final /* bridge */ /* synthetic */ void m4279(JSONObject jSONObject, Object obj, Object obj2, Object obj3) {
                z.this.m4223(jSONObject, (WebView) obj, obj2, (Activity) obj3);
            }
        };
        f3104 = (f3105 + 21) % 128;
        return r0;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m4262(String str) {
        f3105 = (f3104 + 107) % 128;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        f3104 = (f3105 + 91) % 128;
        List asList = Arrays.asList(str.split(m4263("\u0011\u000f￢", 223 - (Process.myPid() >> 22), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 3, false, 1 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern()));
        if (asList.size() > 3) {
            return TextUtils.join(m4263("\u0000", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 193, 1 - View.MeasureSpec.makeMeasureSpec(0, 0), true, ExpandableListView.getPackedPositionGroup(0) + 1).intern(), asList.subList(0, 3));
        }
        f3105 = (f3104 + 117) % 128;
        return str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m4263(java.lang.String r6, int r7, int r8, boolean r9, int r10) {
        /*
            if (r6 == 0) goto L_0x0006
            char[] r6 = r6.toCharArray()
        L_0x0006:
            char[] r6 = (char[]) r6
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.b.f694
            monitor-enter(r0)
            char[] r1 = new char[r8]     // Catch:{ all -> 0x002f }
            r2 = 0
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
        L_0x0010:
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            if (r3 >= r8) goto L_0x0031
            char r3 = r6[r3]     // Catch:{ all -> 0x002f }
            com.ironsource.adqualitysdk.sdk.i.b.f693 = r3     // Catch:{ all -> 0x002f }
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            int r4 = com.ironsource.adqualitysdk.sdk.i.b.f693     // Catch:{ all -> 0x002f }
            int r4 = r4 + r7
            char r4 = (char) r4     // Catch:{ all -> 0x002f }
            r1[r3] = r4     // Catch:{ all -> 0x002f }
            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            char r4 = r1[r3]     // Catch:{ all -> 0x002f }
            int r5 = f3106     // Catch:{ all -> 0x002f }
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
            if (r10 <= 0) goto L_0x0048
            com.ironsource.adqualitysdk.sdk.i.b.f696 = r10     // Catch:{ all -> 0x002f }
            char[] r6 = new char[r8]     // Catch:{ all -> 0x002f }
            java.lang.System.arraycopy(r1, r2, r6, r2, r8)     // Catch:{ all -> 0x002f }
            int r7 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
            int r10 = r8 - r7
            java.lang.System.arraycopy(r6, r2, r1, r10, r7)     // Catch:{ all -> 0x002f }
            int r7 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
            int r10 = r8 - r7
            java.lang.System.arraycopy(r6, r7, r1, r2, r10)     // Catch:{ all -> 0x002f }
        L_0x0048:
            if (r9 == 0) goto L_0x0060
            char[] r6 = new char[r8]     // Catch:{ all -> 0x002f }
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
        L_0x004e:
            int r7 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
            if (r7 >= r8) goto L_0x005f
            int r9 = r8 - r7
            int r9 = r9 + -1
            char r9 = r1[r9]     // Catch:{ all -> 0x002f }
            r6[r7] = r9     // Catch:{ all -> 0x002f }
            int r7 = r7 + 1
            com.ironsource.adqualitysdk.sdk.i.b.f695 = r7     // Catch:{ all -> 0x002f }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.z.m4263(java.lang.String, int, int, boolean, int):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0033, code lost:
        if (r5.f3112.m3464(r6) == true) goto L_0x0036;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0036, code lost:
        return true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0037, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0013, code lost:
        if (r5.f3112 == null) goto L_0x001a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0018, code lost:
        if (r5.f3112 == null) goto L_0x001a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002b, code lost:
        if (m4267(r6, com.ironsource.adqualitysdk.sdk.i.z.e.m4289(r5.f3109)) == false) goto L_0x0037;
     */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean m4254(android.view.View r6) {
        /*
            r5 = this;
            int r0 = f3105
            int r1 = r0 + 3
            int r2 = r1 % 128
            f3104 = r2
            int r1 = r1 % 2
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L_0x0016
            com.ironsource.adqualitysdk.sdk.i.is r1 = r5.f3112
            r4 = 14
            int r4 = r4 / r2
            if (r1 != 0) goto L_0x0021
            goto L_0x001a
        L_0x0016:
            com.ironsource.adqualitysdk.sdk.i.is r1 = r5.f3112
            if (r1 != 0) goto L_0x0021
        L_0x001a:
            int r0 = r0 + 63
            int r0 = r0 % 128
            f3104 = r0
            return r3
        L_0x0021:
            com.ironsource.adqualitysdk.sdk.i.z$e r0 = r5.f3109
            java.util.List r0 = com.ironsource.adqualitysdk.sdk.i.z.e.m4289(r0)
            boolean r0 = m4267(r6, r0)
            if (r0 == 0) goto L_0x0037
            com.ironsource.adqualitysdk.sdk.i.is r0 = r5.f3112
            boolean r6 = r0.m3464(r6)
            if (r6 == r3) goto L_0x0036
            goto L_0x0037
        L_0x0036:
            return r3
        L_0x0037:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.z.m4254(android.view.View):boolean");
    }
}
