package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.ISAdQualityAdType;
import com.ironsource.adqualitysdk.sdk.i.kc;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class as extends AnonymousClass3 {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static as f367;

    public interface b {
        /* renamed from: ﻐ  reason: contains not printable characters */
        void m578();

        /* renamed from: ｋ  reason: contains not printable characters */
        void m579();
    }

    public static class c extends as {

        /* renamed from: く  reason: contains not printable characters */
        private static int f370 = 0;

        /* renamed from: っ  reason: contains not printable characters */
        private static int f371 = 1;

        /* renamed from: ト  reason: contains not printable characters */
        private static boolean f372 = true;

        /* renamed from: リ  reason: contains not printable characters */
        private static boolean f373 = true;

        /* renamed from: ヮ  reason: contains not printable characters */
        private static char[] f374 = {195, 203, 194, 193, 197, 202, 210, 209, 191, 192, 207, 208, 201, 140, 212, 205, 204, 196, 199, 198, 176, 161};

        /* renamed from: 丫  reason: contains not printable characters */
        private static int f375 = 94;

        /* renamed from: 乁  reason: contains not printable characters */
        private static int f376 = 58;

        /* renamed from: ヶ  reason: contains not printable characters */
        private boolean f377 = false;

        /* renamed from: 爫  reason: contains not printable characters */
        private boolean f378;

        /* renamed from: ﬤ  reason: contains not printable characters */
        private boolean f379;

        /* renamed from: טּ  reason: contains not printable characters */
        private int f380 = 0;

        /* renamed from: סּ  reason: contains not printable characters */
        private List f381 = null;

        /* renamed from: ףּ  reason: contains not printable characters */
        private aj f382;

        /* renamed from: ﭖ  reason: contains not printable characters */
        private List<at> f383;

        /* renamed from: ﭴ  reason: contains not printable characters */
        private List<at> f384;

        /* renamed from: ﭸ  reason: contains not printable characters */
        private b f385;

        /* renamed from: ﮉ  reason: contains not printable characters */
        private ap f386;

        /* renamed from: ﮌ  reason: contains not printable characters */
        private at f387;

        /* renamed from: ﮐ  reason: contains not printable characters */
        private iw f388;

        /* renamed from: ﱟ  reason: contains not printable characters */
        private Handler f389;

        /* renamed from: ﱡ  reason: contains not printable characters */
        private ar f390;

        /* renamed from: ﺙ  reason: contains not printable characters */
        private aq f391;

        /* renamed from: ﻏ  reason: contains not printable characters */
        private av f392;

        /* renamed from: ﻐ  reason: contains not printable characters */
        private je f393;

        /* renamed from: ﻛ  reason: contains not printable characters */
        private final int f394;

        /* renamed from: ｋ  reason: contains not printable characters */
        private final int f395;

        /* renamed from: ﾇ  reason: contains not printable characters */
        private final int f396;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private final int f397;

        public c() {
            super((byte) 0);
            m593((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 2, ImageFormat.getBitsPerPixel(0) + 4, ImageFormat.getBitsPerPixel(0) + 168, "\u0001￸\t", true).intern();
            m597((String) null, (int[]) null, 127 - View.MeasureSpec.getMode(0), "").intern();
            m597((String) null, (int[]) null, Color.green(0) + 127, "").intern();
            m597((String) null, (int[]) null, 128 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), "").intern();
            m593(3 - View.getDefaultSize(0, 0), 4 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 165 - TextUtils.indexOf("", "", 0), "￾￺\u0005\u0003", false).intern();
            m597((String) null, (int[]) null, ImageFormat.getBitsPerPixel(0) + 128, "").intern();
            m593(4 - (ViewConfiguration.getTapTimeout() >> 16), 4 - KeyEvent.getDeadChar(0, 0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 162, "￺\n\u0003￻", false).intern();
            m593(1 - TextUtils.lastIndexOf("", '0', 0), KeyEvent.keyCodeFromString("") + 3, 165 - ExpandableListView.getPackedPositionType(0), "\u0001\b￹", true).intern();
            m597((String) null, (int[]) null, ((byte) KeyEvent.getModifierMetaStateMask()) + 128, "").intern();
            TimeUnit timeUnit = TimeUnit.HOURS;
            timeUnit.toMillis(24);
            TimeUnit timeUnit2 = TimeUnit.SECONDS;
            this.f394 = (int) timeUnit2.toMillis(5);
            this.f395 = (int) timeUnit.toMillis(12);
            this.f396 = (int) timeUnit2.toMillis(3);
            this.f397 = (int) timeUnit2.toMillis(10);
        }

        /* renamed from: Ὺ  reason: contains not printable characters */
        private int m580() {
            f371 = (f370 + 107) % 128;
            int optInt = m575().optInt(m593(2 - (Process.myPid() >> 22), (Process.myTid() >> 22) + 4, 165 - (ViewConfiguration.getLongPressTimeout() >> 16), "\u0001\u0007\u0002￸", false).intern(), 3);
            f371 = (f370 + 33) % 128;
            return optInt;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:14:0x001b, code lost:
            if (r3.f389 != null) goto L_0x001d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:7:0x0012, code lost:
            if (r3.f389 != null) goto L_0x001d;
         */
        /* renamed from: Ⅽ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private synchronized void m581() {
            /*
                r3 = this;
                monitor-enter(r3)
                int r0 = f370     // Catch:{ all -> 0x0017 }
                int r0 = r0 + 71
                int r1 = r0 % 128
                f371 = r1     // Catch:{ all -> 0x0017 }
                int r0 = r0 % 2
                r1 = 3
                if (r0 != 0) goto L_0x0019
                android.os.Handler r0 = r3.f389     // Catch:{ all -> 0x0017 }
                int r2 = r1 / 0
                if (r0 == 0) goto L_0x0027
                goto L_0x001d
            L_0x0015:
                r0 = move-exception
                throw r0     // Catch:{ all -> 0x0017 }
            L_0x0017:
                r0 = move-exception
                goto L_0x0030
            L_0x0019:
                android.os.Handler r0 = r3.f389     // Catch:{ all -> 0x0017 }
                if (r0 == 0) goto L_0x0027
            L_0x001d:
                android.os.Handler r0 = r3.f389     // Catch:{ all -> 0x0017 }
                com.ironsource.adqualitysdk.sdk.i.as$c$1 r2 = new com.ironsource.adqualitysdk.sdk.i.as$c$1     // Catch:{ all -> 0x0017 }
                r2.<init>()     // Catch:{ all -> 0x0017 }
                r0.post(r2)     // Catch:{ all -> 0x0017 }
            L_0x0027:
                int r0 = f371     // Catch:{ all -> 0x0017 }
                int r0 = r0 + r1
                int r0 = r0 % 128
                f370 = r0     // Catch:{ all -> 0x0017 }
                monitor-exit(r3)
                return
            L_0x0030:
                monitor-exit(r3)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.as.c.m581():void");
        }

        /* renamed from: Ↄ  reason: contains not printable characters */
        private JSONObject m582() {
            String str;
            int i = f371 + 75;
            f370 = i % 128;
            if (i % 2 == 0 ? (str = this.f393.m3622(m597((String) null, (int[]) null, 127 - KeyEvent.normalizeMetaState(0), "").intern())) != null : (str = this.f393.m3622(m597((String) null, (int[]) null, 12 >> KeyEvent.normalizeMetaState(1), "").intern())) != null) {
                try {
                    return new JSONObject(str);
                } catch (JSONException unused) {
                }
            }
            JSONObject jSONObject = new JSONObject();
            f371 = (f370 + 83) % 128;
            return jSONObject;
        }

        /* renamed from: ﮐ  reason: contains not printable characters */
        public static /* synthetic */ int m583(c cVar) {
            int i = f371;
            f370 = (i + 79) % 128;
            int i2 = cVar.f380;
            cVar.f380 = i2 + 1;
            int i3 = i + 79;
            f370 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 73 / 0;
            }
            return i2;
        }

        /* renamed from: ﱟ  reason: contains not printable characters */
        public static /* synthetic */ Handler m584(c cVar) {
            int i = f370;
            f371 = (i + 7) % 128;
            Handler handler = cVar.f389;
            f371 = (i + 23) % 128;
            return handler;
        }

        /* renamed from: ﱡ  reason: contains not printable characters */
        public static /* synthetic */ at m585(c cVar) {
            int i = (f371 + 3) % 128;
            f370 = i;
            at atVar = cVar.f387;
            f371 = (i + 51) % 128;
            return atVar;
        }

        /* renamed from: ﻏ  reason: contains not printable characters */
        public static /* synthetic */ int m586(c cVar) {
            int i = f371 + 31;
            f370 = i % 128;
            int i2 = i % 2;
            int r2 = cVar.m580();
            if (i2 != 0) {
                int i3 = 14 / 0;
            }
            return r2;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        public static /* synthetic */ void m588(c cVar) {
            int i = f370 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
            f371 = i % 128;
            int i2 = i % 2;
            cVar.m581();
            if (i2 == 0) {
                int i3 = 80 / 0;
            }
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public static /* synthetic */ je m590(c cVar) {
            int i = f370 + 97;
            int i2 = i % 128;
            f371 = i2;
            int i3 = i % 2;
            je jeVar = cVar.f393;
            if (i3 != 0) {
                int i4 = i2 + 57;
                f370 = i4 % 128;
                if (i4 % 2 == 0) {
                    return jeVar;
                }
                throw null;
            }
            throw null;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public static /* synthetic */ b m591(c cVar) {
            int i = (f371 + 89) % 128;
            f370 = i;
            b bVar = cVar.f385;
            f371 = (i + 119) % 128;
            return bVar;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public static /* synthetic */ List m594(c cVar) {
            int i = f371;
            f370 = (i + 95) % 128;
            List<at> list = cVar.f383;
            f370 = (i + 51) % 128;
            return list;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public static /* synthetic */ List m598(c cVar) {
            int i = f371;
            f370 = (i + 105) % 128;
            List<at> list = cVar.f384;
            int i2 = i + 95;
            f370 = i2 % 128;
            if (i2 % 2 == 0) {
                return list;
            }
            throw null;
        }

        /* renamed from: っ  reason: contains not printable characters */
        public final int m600() {
            f371 = (f370 + 11) % 128;
            int optInt = m575().optInt(m593(1 - TextUtils.indexOf("", ""), 2 - MotionEvent.axisFromString(""), 162 - KeyEvent.getDeadChar(0, 0), "￻\f￹", true).intern(), this.f395);
            int i = f371 + 55;
            f370 = i % 128;
            if (i % 2 == 0) {
                return optInt;
            }
            throw null;
        }

        /* renamed from: へ  reason: contains not printable characters */
        public final synchronized iw m601() {
            iw iwVar;
            int i = (f370 + 55) % 128;
            f371 = i;
            iwVar = this.f388;
            f370 = (i + 85) % 128;
            return iwVar;
        }

        /* renamed from: ト  reason: contains not printable characters */
        public final int m602() {
            JSONObject r0;
            String r1;
            int i = f371 + 43;
            f370 = i % 128;
            if (i % 2 != 0) {
                r0 = m575();
                r1 = m597((String) null, (int[]) null, 27 % (ViewConfiguration.getJumpTapTimeout() >>> 7), "");
            } else {
                r0 = m575();
                r1 = m597((String) null, (int[]) null, (ViewConfiguration.getJumpTapTimeout() >> 16) + 127, "");
            }
            int optInt = r0.optInt(r1.intern(), this.f394);
            int i2 = f370 + 35;
            f371 = i2 % 128;
            if (i2 % 2 != 0) {
                return optInt;
            }
            throw null;
        }

        /* renamed from: リ  reason: contains not printable characters */
        public final int m603() {
            int optInt;
            synchronized (this) {
                optInt = m575().optInt(m593((SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 1, 3 - (Process.myPid() >> 22), 165 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), "\u0001\b￹", true).intern(), 100);
            }
            return optInt;
        }

        /* renamed from: ヮ  reason: contains not printable characters */
        public final boolean m604() {
            JSONObject r0;
            String r2;
            int i = f371 + 45;
            f370 = i % 128;
            if (i % 2 != 0) {
                r0 = m575();
                r2 = m593(2 >>> (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), 5 / (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)), 14552 / Color.argb(0, 0, 0, 1), "￺\n\u0003￻", false);
            } else {
                r0 = m575();
                r2 = m593(5 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 3, Color.argb(0, 0, 0, 0) + 163, "￺\n\u0003￻", false);
            }
            boolean optBoolean = r0.optBoolean(r2.intern());
            int i2 = f370 + 11;
            f371 = i2 % 128;
            if (i2 % 2 != 0) {
                return optBoolean;
            }
            throw null;
        }

        /* renamed from: ヶ  reason: contains not printable characters */
        public final boolean m605() {
            JSONObject r0;
            String r1;
            int i = f371 + 81;
            f370 = i % 128;
            if (i % 2 != 0) {
                r0 = m575();
                r1 = m597((String) null, (int[]) null, 28 % (ViewConfiguration.getWindowTouchSlop() + 65), "");
            } else {
                r0 = m575();
                r1 = m597((String) null, (int[]) null, (ViewConfiguration.getWindowTouchSlop() >> 8) + 127, "");
            }
            return r0.optBoolean(r1.intern());
        }

        /* renamed from: 丫  reason: contains not printable characters */
        public final List m606() {
            f371 = (f370 + 11) % 128;
            if (this.f381 == null) {
                this.f381 = kc.m3867(m575().optJSONArray(m597((String) null, (int[]) null, View.resolveSize(0, 0) + 127, "").intern()), new kc.b<ISAdQualityAdType>() {
                    /* renamed from: ｋ  reason: contains not printable characters */
                    public final /* synthetic */ Object m649(JSONArray jSONArray, int i) {
                        return ISAdQualityAdType.fromInt(jSONArray.optInt(i));
                    }
                });
            }
            List list = this.f381;
            int i = f371 + 83;
            f370 = i % 128;
            if (i % 2 == 0) {
                return list;
            }
            throw null;
        }

        /* renamed from: 乁  reason: contains not printable characters */
        public final long m607() {
            f371 = (f370 + 93) % 128;
            long j = 0;
            String r0 = this.f393.m3622(m593((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 24, View.resolveSizeAndState(0, 0, 0) + 37, (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 159, "￞\n\t\t\u0000￾\u000f\n\r￰\u000b￿￼\u000f\u0000￯\u0004\b\u0000\u000e\u000f￼\b\u000b\u0007\n\t\u0002￉￼￿\f￉\u0007￼\u000e\u000f", false).intern());
            if (!TextUtils.isEmpty(r0)) {
                j = Long.parseLong(r0);
            }
            int i = f370 + 57;
            f371 = i % 128;
            if (i % 2 != 0) {
                return j;
            }
            throw null;
        }

        /* renamed from: 爫  reason: contains not printable characters */
        public final int m608() {
            JSONObject r0;
            String r1;
            int i = f371 + 61;
            f370 = i % 128;
            if (i % 2 != 0) {
                r0 = m575();
                r1 = m597((String) null, (int[]) null, 112 % (ExpandableListView.getPackedPositionForGroup(1) > 1 ? 1 : (ExpandableListView.getPackedPositionForGroup(1) == 1 ? 0 : -1)), "");
            } else {
                r0 = m575();
                r1 = m597((String) null, (int[]) null, 127 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)), "");
            }
            int optInt = r0.optInt(r1.intern(), this.f397);
            f370 = (f371 + 117) % 128;
            return optInt;
        }

        /* renamed from: ﬤ  reason: contains not printable characters */
        public final String m609() {
            if (m575() == null) {
                return null;
            }
            f370 = (f371 + 73) % 128;
            String optString = m575().optString(m593(KeyEvent.getDeadChar(0, 0) + 2, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 4, 166 - View.resolveSizeAndState(0, 0, 0), "\b￸\b￸", true).intern());
            if (!TextUtils.isEmpty(optString)) {
                return optString;
            }
            f371 = (f370 + 37) % 128;
            String r0 = m574().m656();
            f370 = (f371 + 83) % 128;
            return r0;
        }

        /* renamed from: טּ  reason: contains not printable characters */
        public final int m610() {
            f371 = (f370 + 61) % 128;
            int optInt = m575().optInt(m597((String) null, (int[]) null, (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) + 126, "").intern(), this.f396);
            f371 = (f370 + 109) % 128;
            return optInt;
        }

        /* renamed from: סּ  reason: contains not printable characters */
        public final synchronized void m611() {
            this.f389.removeCallbacksAndMessages((Object) null);
            this.f389 = null;
            s.m4070(new it() {
                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m647() {
                    c.m594(c.this).clear();
                    c.m598(c.this).clear();
                    c.m592(c.this, (at) null);
                }
            });
            f370 = (f371 + 79) % 128;
        }

        /* renamed from: ףּ  reason: contains not printable characters */
        public final JSONObject m612() {
            int i = f371 + 95;
            f370 = i % 128;
            if (i % 2 != 0) {
                m574();
                throw null;
            } else if (m574() == null) {
                return null;
            } else {
                int i2 = f371 + 105;
                f370 = i2 % 128;
                if (i2 % 2 == 0) {
                    return m574().m658();
                }
                int i3 = 37 / 0;
                return m574().m658();
            }
        }

        /* renamed from: ﭖ  reason: contains not printable characters */
        public final aq m613() {
            int i = f370;
            aq aqVar = this.f391;
            f371 = (i + 79) % 128;
            return aqVar;
        }

        /* renamed from: ﭴ  reason: contains not printable characters */
        public final ap m614() {
            int i = (f371 + 81) % 128;
            f370 = i;
            ap apVar = this.f386;
            int i2 = i + 21;
            f371 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 23 / 0;
            }
            return apVar;
        }

        /* renamed from: ﭸ  reason: contains not printable characters */
        public final av m615() {
            int i = f371 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f370 = i % 128;
            if (i % 2 == 0) {
                return this.f392;
            }
            int i2 = 17 / 0;
            return this.f392;
        }

        /* renamed from: ﮉ  reason: contains not printable characters */
        public final ar m616() {
            int i = f371 + 7;
            int i2 = i % 128;
            f370 = i2;
            if (i % 2 == 0) {
                ar arVar = this.f390;
                f371 = (i2 + 103) % 128;
                return arVar;
            }
            throw null;
        }

        /* renamed from: ﮌ  reason: contains not printable characters */
        public final String m617() {
            f370 = (f371 + 25) % 128;
            String optString = m575().optString(m593(ImageFormat.getBitsPerPixel(0) + 3, 3 - (Process.myTid() >> 22), 167 - (ViewConfiguration.getFadingEdgeLength() >> 16), "\u0001￸\t", true).intern());
            f371 = (f370 + 35) % 128;
            return optString;
        }

        /* renamed from: ﺙ  reason: contains not printable characters */
        public final int m621() {
            int i;
            au r0 = m574();
            if (r0 != null) {
                f371 = (f370 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
                i = r0.m657();
            } else {
                i = IronSourceError.ERROR_CAPPING_VALIDATION_FAILED;
            }
            f370 = (f371 + 21) % 128;
            return i;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static boolean m589(JSONObject jSONObject) {
            int i = f371 + 101;
            f370 = i % 128;
            return jSONObject.has(m597((String) null, (int[]) null, i % 2 != 0 ? 62 >>> (ViewConfiguration.getMaximumFlingVelocity() >> 100) : (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 127, "").intern());
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public static /* synthetic */ at m592(c cVar, at atVar) {
            int i = f370;
            f371 = (i + 67) % 128;
            cVar.f387 = atVar;
            int i2 = i + 95;
            f371 = i2 % 128;
            if (i2 % 2 != 0) {
                return atVar;
            }
            throw null;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public static /* synthetic */ void m599(JSONObject jSONObject, long j) {
            f370 = (f371 + 85) % 128;
            m596(jSONObject, j);
            f370 = (f371 + 67) % 128;
        }

        /* renamed from: ﮐ  reason: contains not printable characters */
        public final boolean m618() {
            int i = f370 + 93;
            f371 = i % 128;
            if (i % 2 != 0) {
                return this.f379;
            }
            throw null;
        }

        /* renamed from: ﱟ  reason: contains not printable characters */
        public final double m619() {
            JSONObject r0;
            String r3;
            int i = f371 + 61;
            f370 = i % 128;
            if (i % 2 != 0) {
                r0 = m575();
                r3 = m593(TextUtils.indexOf("", 'O') * 3, 4 / TextUtils.indexOf("", ""), 2363 / ExpandableListView.getPackedPositionGroup(1), "￾￺\u0005\u0003", true);
            } else {
                r0 = m575();
                r3 = m593(2 - TextUtils.indexOf("", '0'), 4 - TextUtils.indexOf("", ""), ExpandableListView.getPackedPositionGroup(0) + 165, "￾￺\u0005\u0003", false);
            }
            return r0.optDouble(r3.intern(), 1.0d);
        }

        /* renamed from: ﱡ  reason: contains not printable characters */
        public final double m620() {
            JSONObject r0;
            String r1;
            int i = f370 + 51;
            f371 = i % 128;
            if (i % 2 == 0) {
                r0 = m575();
                r1 = m593(2 >>> (ViewConfiguration.getKeyRepeatDelay() % 41), 3 % TextUtils.indexOf("", ""), 5911 / (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), "￸\u0007\u0003", true);
            } else {
                r0 = m575();
                r1 = m593(2 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 3 - TextUtils.indexOf("", ""), (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 166, "￸\u0007\u0003", true);
            }
            return r0.optDouble(r1.intern(), 5.0d);
        }

        /* renamed from: ﻏ  reason: contains not printable characters */
        public final synchronized boolean m622() {
            boolean z;
            int i = f370;
            int i2 = i + 57;
            f371 = i2 % 128;
            if (i2 % 2 != 0) {
                z = this.f378;
                f371 = (i + 23) % 128;
            } else {
                throw null;
            }
            return z;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final synchronized void m625(boolean z) {
            int i = f370 + 91;
            f371 = i % 128;
            if (i % 2 != 0) {
                this.f378 = z;
            } else {
                this.f378 = z;
                throw null;
            }
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final void m634(ix ixVar) {
            f370 = (f371 + 99) % 128;
            m574().m661(ixVar);
            int i = f371 + 11;
            f370 = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        private aw m587(String str) {
            f371 = (f370 + 79) % 128;
            if (str == null) {
                return null;
            }
            aw awVar = m630().get(str);
            f370 = (f371 + 115) % 128;
            return awVar;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final void m624(JSONObject jSONObject) {
            int i = f370 + 11;
            f371 = i % 128;
            if (i % 2 != 0) {
                m628(jSONObject);
                m581();
                return;
            }
            m628(jSONObject);
            m581();
            throw null;
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final synchronized void m628(JSONObject jSONObject) {
            try {
                if (m589(jSONObject)) {
                    m595(jSONObject);
                    f370 = (f371 + 81) % 128;
                }
                super.m577(jSONObject);
                this.f392.m577(jSONObject);
                this.f390.m577(jSONObject);
                this.f391.m577(jSONObject);
                this.f386.m577(jSONObject);
                int i = f370 + 95;
                f371 = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final void m632(final Context context, final ao aoVar, boolean z) {
            f371 = (f370 + 41) % 128;
            if (z) {
                s.m4066(new it() {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m645() {
                        if (!c.this.m601().m3493().m3541()) {
                            c.m591(c.this).m579();
                        } else if (!c.this.m622()) {
                            c.m591(c.this).m578();
                        }
                    }
                }, (long) as.m541().m549());
            }
            m625(false);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject = new jr(context, aoVar, m607()).m3753(new JSONObject(), m601().m3493().m3541(), true, false);
            } catch (JSONException e) {
                n.m3958(m597((String) null, (int[]) null, 127 - (ViewConfiguration.getScrollDefaultDelay() >> 16), "").intern(), m593((ViewConfiguration.getLongPressTimeout() >> 16) + 4, KeyEvent.normalizeMetaState(0) + 25, 154 - TextUtils.getOffsetAfter("", 0), "\u0016\u0005\u000e\u0014￥\u0012\u0012\u000f\u0012￀\u0003\u0012\u0005\u0001\u0014\t\u000e\u0007￀\u0002\u0001\u0013\u0005￀\u0005", false).intern(), e);
            }
            m601().m3494(this.f382.m476(m593(-MotionEvent.axisFromString(""), Color.green(0) + 4, 168 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)), "￼\u0007￼\u0001", true).intern()), jSONObject, new iy() {

                /* renamed from: ﱡ  reason: contains not printable characters */
                private static int f399 = 1;

                /* renamed from: ﺙ  reason: contains not printable characters */
                private static int f400 = 0;

                /* renamed from: ﾇ  reason: contains not printable characters */
                private static int f401 = 154;

                /* renamed from: ﾒ  reason: contains not printable characters */
                private static char[] f402 = {'~', 252, 240, 239, 253, 258, 261, 256, 232, 237, 258, 254, 'n', 221, 221, '7', 'j', 'g', 'h', 'J', 'H', 'b', 'b', 'e', 'f', 'k', 'j', 'i', 'M', 153, '1', 'A', 'C', 'j', 'k', 'n', 't', 'l', 'f', 'C', 'I', 'p', 'p', 'r', '[', '2', '-', 'V', 'k', 'm', 't', 'k', 'l', 'I', 'F', 'n', 'p', 'l', 'C', 'C', 'h', 'g', 'j', 'n'};

                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
                /* JADX WARNING: Failed to insert additional move for type inference */
                /* JADX WARNING: Multi-variable type inference failed */
                /* renamed from: ﻐ  reason: contains not printable characters */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private static java.lang.String m639(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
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
                        int r5 = f401     // Catch:{ all -> 0x002f }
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
                    throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.as.c.AnonymousClass2.m639(int, int, int, java.lang.String, boolean):java.lang.String");
                }

                /* renamed from: ﾇ  reason: contains not printable characters */
                private void m641(int i) {
                    synchronized (c.this) {
                        try {
                            if (c.m584(c.this) != null) {
                                s.m4068(new it() {
                                    /* renamed from: ﾒ  reason: contains not printable characters */
                                    public final void m644() {
                                        AnonymousClass2 r0 = AnonymousClass2.this;
                                        c.this.m632(context, aoVar, false);
                                    }
                                }, (long) i);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }

                /* JADX WARNING: Code restructure failed: missing block: B:5:0x002c, code lost:
                    if (r2 >= 11037) goto L_0x0051;
                 */
                /* renamed from: ﻛ  reason: contains not printable characters */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final void m642(com.ironsource.adqualitysdk.sdk.i.iu r22) {
                    /*
                        r21 = this;
                        r1 = r21
                        java.lang.String r0 = "\u0000\u0001"
                        int r2 = f400
                        int r2 = r2 + 125
                        int r3 = r2 % 128
                        f399 = r3
                        r3 = 2
                        int r2 = r2 % r3
                        java.lang.String r5 = "\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000"
                        r6 = 148(0x94, float:2.07E-43)
                        r7 = 12
                        java.lang.String r8 = ""
                        r11 = 1
                        r12 = 0
                        if (r2 != 0) goto L_0x003d
                        com.ironsource.adqualitysdk.sdk.i.iu$b r2 = r22.m3471()     // Catch:{ Exception -> 0x0035 }
                        int r2 = r2.m3472()     // Catch:{ Exception -> 0x0035 }
                        com.ironsource.adqualitysdk.sdk.i.iu$b r13 = r22.m3471()     // Catch:{ Exception -> 0x0035 }
                        java.lang.String r13 = r13.m3473()     // Catch:{ Exception -> 0x0035 }
                        r14 = 11037(0x2b1d, float:1.5466E-41)
                        if (r2 < r14) goto L_0x002f
                        goto L_0x0051
                    L_0x002f:
                        r0 = r22
                        r20 = r8
                        goto L_0x018b
                    L_0x0035:
                        r0 = move-exception
                        r2 = r3
                        r3 = r6
                        r4 = r7
                        r20 = r8
                        goto L_0x018f
                    L_0x003d:
                        com.ironsource.adqualitysdk.sdk.i.iu$b r2 = r22.m3471()     // Catch:{ Exception -> 0x0183 }
                        int r2 = r2.m3472()     // Catch:{ Exception -> 0x0183 }
                        com.ironsource.adqualitysdk.sdk.i.iu$b r13 = r22.m3471()     // Catch:{ Exception -> 0x0183 }
                        java.lang.String r13 = r13.m3473()     // Catch:{ Exception -> 0x0183 }
                        r14 = 200(0xc8, float:2.8E-43)
                        if (r2 < r14) goto L_0x0187
                    L_0x0051:
                        r14 = 299(0x12b, float:4.19E-43)
                        if (r2 <= r14) goto L_0x0056
                        goto L_0x002f
                    L_0x0056:
                        org.json.JSONObject r2 = r22.m3468()     // Catch:{ Exception -> 0x0183 }
                        int r13 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ Exception -> 0x0183 }
                        int r13 = r13 >> 16
                        int r13 = r13 + r3
                        r14 = 48
                        int r15 = android.text.TextUtils.lastIndexOf(r8, r14)     // Catch:{ Exception -> 0x0183 }
                        int r15 = 2 - r15
                        long r16 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ Exception -> 0x0183 }
                        r18 = -1
                        int r4 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
                        int r4 = r4 + 260
                        java.lang.String r9 = "￹\b\u0001"
                        java.lang.String r4 = m639(r13, r15, r4, r9, r11)     // Catch:{ Exception -> 0x0183 }
                        java.lang.String r4 = r4.intern()     // Catch:{ Exception -> 0x0183 }
                        boolean r4 = r2.optBoolean(r4)     // Catch:{ Exception -> 0x0183 }
                        if (r4 == 0) goto L_0x009a
                        int r4 = f400
                        int r4 = r4 + 69
                        int r4 = r4 % 128
                        f399 = r4
                        com.ironsource.adqualitysdk.sdk.i.r r4 = com.ironsource.adqualitysdk.sdk.i.r.m4008()     // Catch:{ Exception -> 0x0035 }
                        r4.m4038()     // Catch:{ Exception -> 0x0035 }
                        int r4 = f400
                        int r4 = r4 + 35
                        int r4 = r4 % 128
                        f399 = r4
                    L_0x009a:
                        int[] r4 = new int[]{r12, r7, r6, r3}     // Catch:{ Exception -> 0x0183 }
                        java.lang.String r4 = m640(r12, r4, r5)     // Catch:{ Exception -> 0x0183 }
                        java.lang.String r4 = r4.intern()     // Catch:{ Exception -> 0x0183 }
                        int r9 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ Exception -> 0x0183 }
                        int r9 = r9 >> 16
                        int r9 = r9 + 17
                        int r10 = android.text.TextUtils.lastIndexOf(r8, r14, r12)     // Catch:{ Exception -> 0x0183 }
                        r13 = 28
                        int r10 = 28 - r10
                        r14 = 0
                        float r15 = android.graphics.PointF.length(r14, r14)     // Catch:{ Exception -> 0x0183 }
                        int r15 = (r15 > r14 ? 1 : (r15 == r14 ? 0 : -1))
                        int r15 = 253 - r15
                        java.lang.String r6 = "ﾽ\u000f\u0002\u0000\u0002\u0006\u0013\u0002\u0001ﾽ\u0000\f\u000b\u0003\u0006\u0004ￗ￰\u0012\u0000\u0000\u0002\u0010\u0010\u0003\u0012\t\t\u0016"
                        java.lang.String r6 = m639(r9, r10, r15, r6, r12)     // Catch:{ Exception -> 0x0183 }
                        java.lang.String r6 = r6.intern()     // Catch:{ Exception -> 0x0183 }
                        com.ironsource.adqualitysdk.sdk.i.n.m3971((java.lang.String) r4, (java.lang.String) r6, (java.lang.Object) r2)     // Catch:{ Exception -> 0x0183 }
                        org.json.JSONObject r4 = com.ironsource.adqualitysdk.sdk.i.kc.m3870(r2)     // Catch:{ Exception -> 0x0183 }
                        com.ironsource.adqualitysdk.sdk.i.as$c r6 = com.ironsource.adqualitysdk.sdk.i.as.c.this     // Catch:{ Exception -> 0x0183 }
                        int r9 = android.graphics.Color.argb(r12, r12, r12, r12)     // Catch:{ Exception -> 0x0183 }
                        int r9 = 2 - r9
                        float r10 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ Exception -> 0x0183 }
                        int r10 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
                        r14 = 3
                        int r10 = r10 + r14
                        int r15 = android.view.View.MeasureSpec.getMode(r12)     // Catch:{ Exception -> 0x0183 }
                        int r15 = 263 - r15
                        java.lang.String r3 = "\u0007\u0006￿￶"
                        java.lang.String r3 = m639(r9, r10, r15, r3, r12)     // Catch:{ Exception -> 0x0183 }
                        java.lang.String r3 = r3.intern()     // Catch:{ Exception -> 0x0183 }
                        r20 = r8
                        r9 = 0
                        long r7 = r4.optLong(r3, r9)     // Catch:{ Exception -> 0x017c }
                        r6.m631((long) r7)     // Catch:{ Exception -> 0x017c }
                        r3 = 106(0x6a, float:1.49E-43)
                        r6 = 12
                        int[] r3 = new int[]{r6, r14, r3, r12}     // Catch:{ Exception -> 0x017c }
                        java.lang.String r6 = "\u0001\u0001\u0001"
                        java.lang.String r3 = m640(r11, r3, r6)     // Catch:{ Exception -> 0x017c }
                        java.lang.String r3 = r3.intern()     // Catch:{ Exception -> 0x017c }
                        r4.remove(r3)     // Catch:{ Exception -> 0x017c }
                        com.ironsource.adqualitysdk.sdk.i.as$c r3 = com.ironsource.adqualitysdk.sdk.i.as.c.this     // Catch:{ Exception -> 0x017c }
                        com.ironsource.adqualitysdk.sdk.i.je r3 = com.ironsource.adqualitysdk.sdk.i.as.c.m590((com.ironsource.adqualitysdk.sdk.i.as.c) r3)     // Catch:{ Exception -> 0x017c }
                        r6 = 15
                        r7 = 13
                        r8 = 10
                        int[] r6 = new int[]{r6, r7, r12, r8}     // Catch:{ Exception -> 0x017c }
                        java.lang.String r7 = "\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000"
                        java.lang.String r6 = m640(r12, r6, r7)     // Catch:{ Exception -> 0x017c }
                        java.lang.String r6 = r6.intern()     // Catch:{ Exception -> 0x017c }
                        java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x017c }
                        r7 = 0
                        r3.m3620(r6, r4, r7)     // Catch:{ Exception -> 0x017c }
                        r3 = 38
                        r4 = 2
                        int[] r3 = new int[]{r13, r4, r3, r4}     // Catch:{ Exception -> 0x017c }
                        java.lang.String r3 = m640(r12, r3, r0)     // Catch:{ Exception -> 0x017c }
                        java.lang.String r3 = r3.intern()     // Catch:{ Exception -> 0x017c }
                        long r6 = com.ironsource.adqualitysdk.sdk.i.ju.m3768()     // Catch:{ Exception -> 0x017c }
                        r2.put(r3, r6)     // Catch:{ Exception -> 0x017c }
                        long r3 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ Exception -> 0x017c }
                        r6 = 0
                        int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
                        int r14 = r14 - r3
                        int r3 = android.graphics.Color.red(r12)     // Catch:{ Exception -> 0x017c }
                        r4 = 2
                        int r3 = 2 - r3
                        int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ Exception -> 0x017c }
                        int r4 = r4 >> 16
                        int r4 = r4 + 270
                        java.lang.String r0 = m639(r14, r3, r4, r0, r11)     // Catch:{ Exception -> 0x017c }
                        java.lang.String r0 = r0.intern()     // Catch:{ Exception -> 0x017c }
                        long r3 = com.ironsource.adqualitysdk.sdk.i.ju.m3767()     // Catch:{ Exception -> 0x017c }
                        r2.put(r0, r3)     // Catch:{ Exception -> 0x017c }
                        long r3 = r22.m3469()     // Catch:{ Exception -> 0x017c }
                        com.ironsource.adqualitysdk.sdk.i.as.c.m599(r2, r3)     // Catch:{ Exception -> 0x017c }
                        com.ironsource.adqualitysdk.sdk.i.as$c r0 = com.ironsource.adqualitysdk.sdk.i.as.c.this     // Catch:{ Exception -> 0x017c }
                        r0.m628((org.json.JSONObject) r2)     // Catch:{ Exception -> 0x017c }
                        goto L_0x01c3
                    L_0x017c:
                        r0 = move-exception
                    L_0x017d:
                        r2 = 2
                        r3 = 148(0x94, float:2.07E-43)
                        r4 = 12
                        goto L_0x018f
                    L_0x0183:
                        r0 = move-exception
                        r20 = r8
                        goto L_0x017d
                    L_0x0187:
                        r20 = r8
                        r0 = r22
                    L_0x018b:
                        r1.m643(r0, r13)     // Catch:{ Exception -> 0x017c }
                        return
                    L_0x018f:
                        int[] r2 = new int[]{r12, r4, r3, r2}
                        java.lang.String r2 = m640(r12, r2, r5)
                        java.lang.String r2 = r2.intern()
                        r3 = r20
                        int r3 = android.text.TextUtils.getOffsetAfter(r3, r12)
                        r4 = 10
                        int r4 = r4 - r3
                        long r5 = android.os.SystemClock.elapsedRealtime()
                        r7 = 0
                        int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                        int r3 = r3 + 31
                        long r5 = android.widget.ExpandableListView.getPackedPositionForChild(r12, r12)
                        int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                        int r5 = r5 + 252
                        java.lang.String r6 = "\u0012\u0011\u0000\u000f﾿\u0011\u000e\u0011\u0011￤\r\u000e\u0012\t﾿\u0006\b\u0005\r\u000e\u0002﾿\u0004\u0013\u000e\f\u0004\u0011﾿\u0006\r\b"
                        java.lang.String r3 = m639(r4, r3, r5, r6, r11)
                        java.lang.String r3 = r3.intern()
                        com.ironsource.adqualitysdk.sdk.i.kb.m3849(r2, r3, r0, r12, r11)
                    L_0x01c3:
                        com.ironsource.adqualitysdk.sdk.i.as$c r0 = com.ironsource.adqualitysdk.sdk.i.as.c.this
                        com.ironsource.adqualitysdk.sdk.i.as.c.m588((com.ironsource.adqualitysdk.sdk.i.as.c) r0)
                        com.ironsource.adqualitysdk.sdk.i.as$c r0 = com.ironsource.adqualitysdk.sdk.i.as.c.this
                        int r0 = r0.m600()
                        r1.m641(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.as.c.AnonymousClass2.m642(com.ironsource.adqualitysdk.sdk.i.iu):void");
                }

                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
                /* JADX WARNING: Failed to insert additional move for type inference */
                /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
                /* JADX WARNING: Multi-variable type inference failed */
                /* renamed from: ﾇ  reason: contains not printable characters */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private static java.lang.String m640(boolean r12, int[] r13, java.lang.String r14) {
                    /*
                        if (r14 == 0) goto L_0x0008
                        java.lang.String r0 = "ISO-8859-1"
                        byte[] r14 = r14.getBytes(r0)
                    L_0x0008:
                        byte[] r14 = (byte[]) r14
                        java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.h.f2208
                        monitor-enter(r0)
                        r1 = 0
                        r2 = r13[r1]     // Catch:{ all -> 0x0038 }
                        r3 = 1
                        r4 = r13[r3]     // Catch:{ all -> 0x0038 }
                        r5 = 2
                        r6 = r13[r5]     // Catch:{ all -> 0x0038 }
                        r7 = 3
                        r7 = r13[r7]     // Catch:{ all -> 0x0038 }
                        char[] r8 = f402     // Catch:{ all -> 0x0038 }
                        char[] r9 = new char[r4]     // Catch:{ all -> 0x0038 }
                        java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x0038 }
                        if (r14 == 0) goto L_0x0049
                        char[] r2 = new char[r4]     // Catch:{ all -> 0x0038 }
                        com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
                        r8 = r1
                    L_0x0027:
                        int r10 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                        if (r10 >= r4) goto L_0x0048
                        byte r11 = r14[r10]     // Catch:{ all -> 0x0038 }
                        if (r11 != r3) goto L_0x003a
                        char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                        int r11 = r11 << r3
                        int r11 = r11 + r3
                        int r11 = r11 - r8
                        char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                        r2[r10] = r8     // Catch:{ all -> 0x0038 }
                        goto L_0x0041
                    L_0x0038:
                        r12 = move-exception
                        goto L_0x008b
                    L_0x003a:
                        char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
                        int r11 = r11 << r3
                        int r11 = r11 - r8
                        char r8 = (char) r11     // Catch:{ all -> 0x0038 }
                        r2[r10] = r8     // Catch:{ all -> 0x0038 }
                    L_0x0041:
                        char r8 = r2[r10]     // Catch:{ all -> 0x0038 }
                        int r10 = r10 + 1
                        com.ironsource.adqualitysdk.sdk.i.h.f2207 = r10     // Catch:{ all -> 0x0038 }
                        goto L_0x0027
                    L_0x0048:
                        r9 = r2
                    L_0x0049:
                        if (r7 <= 0) goto L_0x0058
                        char[] r14 = new char[r4]     // Catch:{ all -> 0x0038 }
                        java.lang.System.arraycopy(r9, r1, r14, r1, r4)     // Catch:{ all -> 0x0038 }
                        int r2 = r4 - r7
                        java.lang.System.arraycopy(r14, r1, r9, r2, r7)     // Catch:{ all -> 0x0038 }
                        java.lang.System.arraycopy(r14, r7, r9, r1, r2)     // Catch:{ all -> 0x0038 }
                    L_0x0058:
                        if (r12 == 0) goto L_0x006f
                        char[] r12 = new char[r4]     // Catch:{ all -> 0x0038 }
                        com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
                    L_0x005e:
                        int r14 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                        if (r14 >= r4) goto L_0x006e
                        int r2 = r4 - r14
                        int r2 = r2 - r3
                        char r2 = r9[r2]     // Catch:{ all -> 0x0038 }
                        r12[r14] = r2     // Catch:{ all -> 0x0038 }
                        int r14 = r14 + 1
                        com.ironsource.adqualitysdk.sdk.i.h.f2207 = r14     // Catch:{ all -> 0x0038 }
                        goto L_0x005e
                    L_0x006e:
                        r9 = r12
                    L_0x006f:
                        if (r6 <= 0) goto L_0x0084
                        com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
                    L_0x0073:
                        int r12 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
                        if (r12 >= r4) goto L_0x0084
                        char r14 = r9[r12]     // Catch:{ all -> 0x0038 }
                        r1 = r13[r5]     // Catch:{ all -> 0x0038 }
                        int r14 = r14 - r1
                        char r14 = (char) r14     // Catch:{ all -> 0x0038 }
                        r9[r12] = r14     // Catch:{ all -> 0x0038 }
                        int r12 = r12 + 1
                        com.ironsource.adqualitysdk.sdk.i.h.f2207 = r12     // Catch:{ all -> 0x0038 }
                        goto L_0x0073
                    L_0x0084:
                        java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0038 }
                        r12.<init>(r9)     // Catch:{ all -> 0x0038 }
                        monitor-exit(r0)     // Catch:{ all -> 0x0038 }
                        return r12
                    L_0x008b:
                        monitor-exit(r0)
                        throw r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.as.c.AnonymousClass2.m640(boolean, int[], java.lang.String):java.lang.String");
                }

                /* renamed from: ﻛ  reason: contains not printable characters */
                public final void m643(iu iuVar, String str) {
                    int i;
                    if (iuVar != null) {
                        i = iuVar.m3471().m3472();
                        f399 = (f400 + 7) % 128;
                    } else {
                        f400 = (f399 + 3) % 128;
                        i = -1;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(m640(true, new int[]{30, 34, 0, 15}, "\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001").intern());
                    sb.append(i);
                    n.m3954(m640(false, new int[]{0, 12, 148, 2}, "\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000").intern(), sb.toString());
                    if (i != 403 && c.m583(c.this) < c.m586(c.this)) {
                        m641(c.this.m602());
                        f399 = (f400 + 13) % 128;
                    }
                }
            });
            f370 = (f371 + 73) % 128;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public final void m636(Context context, iw iwVar, aj ajVar, b bVar, boolean z) {
            this.f393 = new je(context, m597((String) null, (int[]) null, 126 - Process.getGidForName(""), "").intern(), m593(-16777202 - Color.rgb(0, 0, 0), -16777196 - Color.rgb(0, 0, 0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 155, "ￋ\u0011\u0003\u0001\u0010\u0003\u0012ￋￒ\u0010\u0001\r\f\u0004\u0011\r\r\u000b\n￿", false).intern());
            this.f388 = iwVar;
            this.f378 = false;
            this.f379 = z;
            this.f382 = ajVar;
            this.f389 = new Handler(Looper.getMainLooper());
            au auVar = new au();
            this.f392 = new av(auVar);
            this.f390 = new ar(auVar);
            this.f391 = new aq(auVar);
            this.f386 = new ap();
            m628(m582());
            m576(auVar);
            this.f385 = bVar;
            this.f383 = new ArrayList();
            this.f384 = new ArrayList();
            int i = f370 + 11;
            f371 = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final void m623(final at atVar) {
            f371 = (f370 + 111) % 128;
            Handler handler = this.f389;
            if (handler != null) {
                handler.post(new it() {
                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m650() {
                        c.m592(c.this, atVar);
                        if (c.this.m622()) {
                            atVar.m651();
                        }
                    }
                });
                f370 = (f371 + 17) % 128;
            }
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final boolean m626() {
            JSONObject r0;
            int windowTouchSlop;
            int i = f370 + 55;
            f371 = i % 128;
            if (i % 2 == 0) {
                r0 = m575();
                windowTouchSlop = 6 >>> (ViewConfiguration.getWindowTouchSlop() >> 74);
            } else {
                r0 = m575();
                windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 127;
            }
            return r0.optBoolean(m597((String) null, (int[]) null, windowTouchSlop, "").intern(), false);
        }

        /* renamed from: ｋ  reason: contains not printable characters */
        public final boolean m629() {
            int i = f370 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
            f371 = i % 128;
            boolean optBoolean = i % 2 == 0 ? m575().optBoolean(m597((String) null, (int[]) null, 11 / Color.red(0), "").intern(), false) : m575().optBoolean(m597((String) null, (int[]) null, 127 - Color.red(0), "").intern(), true);
            int i2 = f370 + 37;
            f371 = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 64 / 0;
            }
            return optBoolean;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final boolean m627(String str, String str2) {
            f371 = (f370 + 75) % 128;
            aw r2 = m587(str);
            if (r2 != null) {
                f370 = (f371 + 37) % 128;
                if (r2.m680(str2)) {
                    return false;
                }
            }
            int i = f370 + 105;
            f371 = i % 128;
            if (i % 2 != 0) {
                return true;
            }
            throw null;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final void m633(final at atVar) {
            int i = f370 + 105;
            f371 = i % 128;
            if (i % 2 != 0) {
                Handler handler = this.f389;
                if (handler != null) {
                    handler.post(new it() {
                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m646() {
                            c.m598(c.this).add(atVar);
                            if (c.this.m622()) {
                                atVar.m651();
                            }
                        }
                    });
                    f371 = (f370 + 93) % 128;
                    return;
                }
                return;
            }
            throw null;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final Map<String, aw> m630() {
            Map<String, aw> hashMap = new HashMap<>();
            try {
                String optString = m575().optString(m597((String) null, (int[]) null, 127 - (ViewConfiguration.getWindowTouchSlop() >> 8), "").intern());
                if (!TextUtils.isEmpty(optString)) {
                    hashMap = kc.m3868(new JSONObject(optString), new kc.c<aw>() {
                        /* renamed from: ﻛ  reason: contains not printable characters */
                        public final /* synthetic */ Object m648(JSONObject jSONObject, String str) {
                            return new aw(jSONObject.optJSONObject(str));
                        }
                    });
                }
            } catch (JSONException e) {
                kb.m3855(m597((String) null, (int[]) null, 128 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), "").intern(), m593(27 - (KeyEvent.getMaxKeyCode() >> 16), 31 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 155, "\u0011\u0007￢\r￲\u0011\u0010\r\u0012\u0001\u0003\f\f\r￡\u0012\u0003\u0005ﾾ\f\u0007ﾾ\u0010\r\u0010\u0010￣\u0003\n\u0000￿", true).intern(), (Throwable) e, false);
            }
            int i = f371 + 113;
            f370 = i % 128;
            if (i % 2 == 0) {
                return hashMap;
            }
            throw null;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public final boolean m637() {
            f370 = (f371 + 7) % 128;
            boolean optBoolean = m575().optBoolean(m593(ExpandableListView.getPackedPositionType(0) + 3, TextUtils.indexOf("", "") + 4, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 161, "￼￿\u000b￺", true).intern(), true);
            int i = f370 + 93;
            f371 = i % 128;
            if (i % 2 != 0) {
                return optBoolean;
            }
            throw null;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public final String m635(String str) {
            f370 = (f371 + 109) % 128;
            aw r4 = m587(str);
            if (r4 == null) {
                return null;
            }
            String r42 = r4.m679();
            int i = f370 + 41;
            f371 = i % 128;
            if (i % 2 != 0) {
                return r42;
            }
            throw null;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static void m596(JSONObject jSONObject, long j) {
            f370 = (f371 + 13) % 128;
            if (!(!jSONObject.has(m593(Process.getGidForName("") + 3, View.resolveSizeAndState(0, 0, 0) + 3, -16777043 - Color.rgb(0, 0, 0), "\u0001\u0000\u0000", false).intern()))) {
                try {
                    jSONObject.put(m593(1 - TextUtils.lastIndexOf("", '0', 0, 0), 3 - TextUtils.getOffsetAfter("", 0), ExpandableListView.getPackedPositionGroup(0) + 173, "\u0001\u0000\u0000", false).intern(), jSONObject.optLong(m593(1 - ImageFormat.getBitsPerPixel(0), (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 2, 173 - TextUtils.indexOf("", "", 0), "\u0001\u0000\u0000", false).intern()) + (j / 2));
                    return;
                } catch (JSONException unused) {
                }
            }
            f370 = (f371 + 23) % 128;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﾒ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m597(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
            /*
                if (r8 == 0) goto L_0x0008
                java.lang.String r0 = "ISO-8859-1"
                byte[] r8 = r8.getBytes(r0)
            L_0x0008:
                byte[] r8 = (byte[]) r8
                if (r5 == 0) goto L_0x0010
                char[] r5 = r5.toCharArray()
            L_0x0010:
                char[] r5 = (char[]) r5
                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.o.f2899
                monitor-enter(r0)
                char[] r1 = f374     // Catch:{ all -> 0x0042 }
                int r2 = f375     // Catch:{ all -> 0x0042 }
                boolean r3 = f372     // Catch:{ all -> 0x0042 }
                r4 = 0
                if (r3 == 0) goto L_0x004b
                int r5 = r8.length     // Catch:{ all -> 0x0042 }
                com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
                char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
                com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            L_0x0025:
                int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                if (r6 >= r3) goto L_0x0044
                int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                int r3 = r3 + -1
                int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r4
                byte r3 = r8[r3]     // Catch:{ all -> 0x0042 }
                int r3 = r3 + r7
                char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r2
                char r3 = (char) r3     // Catch:{ all -> 0x0042 }
                r5[r6] = r3     // Catch:{ all -> 0x0042 }
                int r4 = r4 + 1
                com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
                goto L_0x0025
            L_0x0042:
                r5 = move-exception
                goto L_0x00a5
            L_0x0044:
                java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
                r6.<init>(r5)     // Catch:{ all -> 0x0042 }
                monitor-exit(r0)     // Catch:{ all -> 0x0042 }
                return r6
            L_0x004b:
                boolean r8 = f373     // Catch:{ all -> 0x0042 }
                if (r8 == 0) goto L_0x007a
                int r6 = r5.length     // Catch:{ all -> 0x0042 }
                com.ironsource.adqualitysdk.sdk.i.o.f2900 = r6     // Catch:{ all -> 0x0042 }
                char[] r6 = new char[r6]     // Catch:{ all -> 0x0042 }
                com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            L_0x0056:
                int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                if (r8 >= r3) goto L_0x0073
                int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                int r3 = r3 + -1
                int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r4
                char r3 = r5[r3]     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r7
                char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r2
                char r3 = (char) r3     // Catch:{ all -> 0x0042 }
                r6[r8] = r3     // Catch:{ all -> 0x0042 }
                int r4 = r4 + 1
                com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
                goto L_0x0056
            L_0x0073:
                java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
                r5.<init>(r6)     // Catch:{ all -> 0x0042 }
                monitor-exit(r0)     // Catch:{ all -> 0x0042 }
                return r5
            L_0x007a:
                int r5 = r6.length     // Catch:{ all -> 0x0042 }
                com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
                char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
                com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            L_0x0081:
                int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                if (r8 >= r3) goto L_0x009e
                int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                int r3 = r3 + -1
                int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r4
                r3 = r6[r3]     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r7
                char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
                int r3 = r3 - r2
                char r3 = (char) r3     // Catch:{ all -> 0x0042 }
                r5[r8] = r3     // Catch:{ all -> 0x0042 }
                int r4 = r4 + 1
                com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
                goto L_0x0081
            L_0x009e:
                java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
                r6.<init>(r5)     // Catch:{ all -> 0x0042 }
                monitor-exit(r0)     // Catch:{ all -> 0x0042 }
                return r6
            L_0x00a5:
                monitor-exit(r0)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.as.c.m597(java.lang.String, int[], int, java.lang.String):java.lang.String");
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        public final void m631(long j) {
            if (!this.f377) {
                f370 = (f371 + 13) % 128;
                this.f393.m3624(m593((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 23, 37 - TextUtils.indexOf("", ""), 158 - TextUtils.lastIndexOf("", '0', 0, 0), "￞\n\t\t\u0000￾\u000f\n\r￰\u000b￿￼\u000f\u0000￯\u0004\b\u0000\u000e\u000f￼\b\u000b\u0007\n\t\u0002￉￼￿\f￉\u0007￼\u000e\u000f", false).intern(), String.valueOf(j));
                this.f377 = true;
                f371 = (f370 + 73) % 128;
            }
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static void m595(JSONObject jSONObject) {
            int i = f371 + 93;
            f370 = i % 128;
            kc.m3862(jSONObject, jSONObject.optJSONObject(m597((String) null, (int[]) null, i % 2 != 0 ? 118 - (ViewConfiguration.getDoubleTapTimeout() + 21) : 127 - (ViewConfiguration.getDoubleTapTimeout() >> 16), "").intern()));
            int i2 = f371 + 109;
            f370 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 1 / 0;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: ﾇ  reason: contains not printable characters */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String m593(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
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
                int r5 = f376     // Catch:{ all -> 0x002f }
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
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.as.c.m593(int, int, int, java.lang.String, boolean):java.lang.String");
        }
    }

    public /* synthetic */ as(byte b2) {
        this();
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static synchronized as m541() {
        as asVar;
        synchronized (as.class) {
            try {
                if (f367 == null) {
                    f367 = new c();
                }
                asVar = f367;
            } catch (Throwable th) {
                throw th;
            }
        }
        return asVar;
    }

    /* renamed from: リ  reason: contains not printable characters */
    public abstract int m542();

    /* renamed from: ヮ  reason: contains not printable characters */
    public abstract boolean m543();

    /* renamed from: ヶ  reason: contains not printable characters */
    public abstract boolean m544();

    /* renamed from: 丫  reason: contains not printable characters */
    public abstract List m545();

    /* renamed from: 乁  reason: contains not printable characters */
    public abstract long m546();

    /* renamed from: 爫  reason: contains not printable characters */
    public abstract int m547();

    /* renamed from: ﬤ  reason: contains not printable characters */
    public abstract String m548();

    /* renamed from: טּ  reason: contains not printable characters */
    public abstract int m549();

    /* renamed from: סּ  reason: contains not printable characters */
    public abstract void m550();

    /* renamed from: ףּ  reason: contains not printable characters */
    public abstract JSONObject m551();

    /* renamed from: ﭖ  reason: contains not printable characters */
    public abstract aq m552();

    /* renamed from: ﭴ  reason: contains not printable characters */
    public abstract ap m553();

    /* renamed from: ﭸ  reason: contains not printable characters */
    public abstract av m554();

    /* renamed from: ﮉ  reason: contains not printable characters */
    public abstract ar m555();

    /* renamed from: ﮌ  reason: contains not printable characters */
    public abstract String m556();

    /* renamed from: ﮐ  reason: contains not printable characters */
    public abstract boolean m557();

    /* renamed from: ﱟ  reason: contains not printable characters */
    public abstract double m558();

    /* renamed from: ﱡ  reason: contains not printable characters */
    public abstract double m559();

    /* renamed from: ﺙ  reason: contains not printable characters */
    public abstract int m560();

    /* renamed from: ﻏ  reason: contains not printable characters */
    public abstract boolean m561();

    /* renamed from: ﻛ  reason: contains not printable characters */
    public abstract void m562(at atVar);

    /* renamed from: ﻛ  reason: contains not printable characters */
    public abstract void m563(JSONObject jSONObject);

    /* renamed from: ﻛ  reason: contains not printable characters */
    public abstract boolean m564();

    /* renamed from: ﻛ  reason: contains not printable characters */
    public abstract boolean m565(String str, String str2);

    /* renamed from: ｋ  reason: contains not printable characters */
    public abstract boolean m566();

    /* renamed from: ﾇ  reason: contains not printable characters */
    public abstract Map<String, aw> m567();

    /* renamed from: ﾇ  reason: contains not printable characters */
    public abstract void m568(Context context, ao aoVar, boolean z);

    /* renamed from: ﾇ  reason: contains not printable characters */
    public abstract void m569(at atVar);

    /* renamed from: ﾇ  reason: contains not printable characters */
    public abstract void m570(ix ixVar);

    /* renamed from: ﾒ  reason: contains not printable characters */
    public abstract String m571(String str);

    /* renamed from: ﾒ  reason: contains not printable characters */
    public abstract void m572(Context context, iw iwVar, aj ajVar, b bVar, boolean z);

    /* renamed from: ﾒ  reason: contains not printable characters */
    public abstract boolean m573();

    private as() {
    }
}
