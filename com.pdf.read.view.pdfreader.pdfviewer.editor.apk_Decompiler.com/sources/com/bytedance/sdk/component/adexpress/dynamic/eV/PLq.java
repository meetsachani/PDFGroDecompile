package com.bytedance.sdk.component.adexpress.dynamic.eV;

import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.eV.vDE;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

public class PLq {
    private static final Set<String> Is = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"dislike", "close", "close-fill", "webview-close"})));
    private static String vDE;

    /* JADX WARNING: Can't wrap try/catch for region: R(6:214|215|(5:223|224|225|(3:227|(1:231)(1:230)|232)|233)|234|235|236) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:234:0x045a */
    /* JADX WARNING: Removed duplicated region for block: B:227:0x0449 A[Catch:{ Exception -> 0x045a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.bytedance.sdk.component.adexpress.dynamic.eV.vDE.Eq Is(java.lang.String r23, java.lang.String r24, java.lang.String r25, boolean r26, boolean r27, int r28, com.bytedance.sdk.component.adexpress.dynamic.EM.Da r29, double r30, int r32, double r33, java.lang.String r35, com.bytedance.sdk.component.adexpress.vDE.vZ r36) {
        /*
            r0 = r23
            r1 = r24
            r2 = r25
            r3 = r28
            r4 = r32
            java.lang.String r5 = r36.EM()
            int r6 = r36.bTR()
            boolean r7 = com.bytedance.sdk.component.adexpress.EM.vDE()
            java.lang.String r8 = "score-count-type-2"
            java.lang.String r9 = "score-count"
            java.lang.String r10 = "text_star"
            r11 = 4
            r12 = 0
            if (r7 == 0) goto L_0x0042
            if (r4 == r11) goto L_0x0042
            boolean r7 = android.text.TextUtils.equals(r1, r10)
            if (r7 != 0) goto L_0x003c
            boolean r7 = android.text.TextUtils.equals(r1, r9)
            if (r7 != 0) goto L_0x003c
            java.lang.String r7 = "score-count-type-1"
            boolean r7 = android.text.TextUtils.equals(r1, r7)
            if (r7 != 0) goto L_0x003c
            boolean r7 = android.text.TextUtils.equals(r1, r8)
            if (r7 == 0) goto L_0x0042
        L_0x003c:
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = new com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq
            r0.<init>(r12, r12)
            return r0
        L_0x0042:
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r7 = new com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq
            r7.<init>()
            java.lang.String r13 = "<svg"
            boolean r13 = r0.startsWith(r13)
            r14 = 1092616192(0x41200000, float:10.0)
            if (r13 != 0) goto L_0x04d8
            java.util.Set<java.lang.String> r13 = Is
            boolean r13 = r13.contains(r1)
            if (r13 == 0) goto L_0x005b
            goto L_0x04d8
        L_0x005b:
            java.lang.String r13 = "logo"
            boolean r13 = r13.equals(r1)
            java.lang.String r15 = ""
            if (r13 == 0) goto L_0x00e0
            boolean r3 = com.bytedance.sdk.component.adexpress.EM.vDE()
            if (r3 != 0) goto L_0x0091
            boolean r3 = android.text.TextUtils.isEmpty(r23)
            if (r3 != 0) goto L_0x0079
            java.lang.String r3 = "adx:"
            boolean r3 = r0.contains(r3)
            if (r3 != 0) goto L_0x007f
        L_0x0079:
            boolean r3 = vDE()
            if (r3 == 0) goto L_0x0091
        L_0x007f:
            boolean r1 = vDE()
            if (r1 == 0) goto L_0x008c
            java.lang.String r1 = vDE
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r7, r0, r2, r1)
            return r0
        L_0x008c:
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r7, r0, r2, r15)
            return r0
        L_0x0091:
            java.lang.String r3 = "union"
            boolean r4 = r3.equals(r0)
            if (r4 == 0) goto L_0x009c
            r4 = 1096810496(0x41600000, float:14.0)
            goto L_0x009e
        L_0x009c:
            r4 = 1101004800(0x41a00000, float:20.0)
        L_0x009e:
            r7.Is = r4
            r7.vDE = r14
            boolean r4 = com.bytedance.sdk.component.adexpress.EM.vDE()
            if (r4 == 0) goto L_0x00df
            java.lang.String r4 = r36.hi()
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x00ba
            boolean r3 = android.text.TextUtils.isEmpty(r4)
            if (r3 == 0) goto L_0x00ba
            r7.Is = r12
        L_0x00ba:
            java.lang.String r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OyIbF7L6XB(r1, r0)
            double r3 = vDE(r25)
            float r1 = (float) r3
            java.lang.String r3 = "logoad"
            boolean r0 = r0.contains(r3)
            if (r0 == 0) goto L_0x00dd
            java.lang.String r0 = r36.zN()
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 == 0) goto L_0x00d8
            r7.Is = r12
            goto L_0x00dd
        L_0x00d8:
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x00dd:
            r7.vDE = r1
        L_0x00df:
            return r7
        L_0x00e0:
            java.lang.String r13 = "development-name"
            boolean r14 = r13.equals(r1)
            if (r14 == 0) goto L_0x0101
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            android.content.Context r11 = com.bytedance.sdk.component.adexpress.EM.Is()
            java.lang.String r12 = "tt_text_privacy_development"
            java.lang.String r11 = com.bytedance.sdk.component.utils.iEF.Is((android.content.Context) r11, (java.lang.String) r12)
            r14.append(r11)
            r14.append(r0)
            java.lang.String r0 = r14.toString()
        L_0x0101:
            java.lang.String r11 = "app-version"
            boolean r12 = r11.equals(r1)
            if (r12 == 0) goto L_0x0125
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            android.content.Context r14 = com.bytedance.sdk.component.adexpress.EM.Is()
            r16 = r15
            java.lang.String r15 = "tt_text_privacy_app_version"
            java.lang.String r14 = com.bytedance.sdk.component.utils.iEF.Is((android.content.Context) r14, (java.lang.String) r15)
            r12.append(r14)
            r12.append(r0)
            java.lang.String r0 = r12.toString()
            goto L_0x0127
        L_0x0125:
            r16 = r15
        L_0x0127:
            boolean r9 = r9.equals(r1)
            java.lang.String r12 = ")"
            java.lang.String r14 = "("
            r15 = 0
            if (r9 == 0) goto L_0x016f
            int r15 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x0136 }
        L_0x0136:
            boolean r0 = com.bytedance.sdk.component.adexpress.EM.vDE()
            if (r0 == 0) goto L_0x0145
            if (r15 >= 0) goto L_0x0145
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = new com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq
            r1 = 0
            r0.<init>(r1, r1)
            return r0
        L_0x0145:
            android.content.Context r0 = com.bytedance.sdk.component.adexpress.EM.Is()
            java.lang.String r1 = "tt_comment_num"
            java.lang.String r0 = com.bytedance.sdk.component.utils.iEF.Is((android.content.Context) r0, (java.lang.String) r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r15)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r0 = java.lang.String.format(r0, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r14)
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = r1.toString()
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x016f:
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto L_0x01b4
            int r15 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x0179 }
        L_0x0179:
            boolean r0 = com.bytedance.sdk.component.adexpress.EM.vDE()
            if (r0 == 0) goto L_0x0188
            if (r15 >= 0) goto L_0x0188
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = new com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq
            r1 = 0
            r0.<init>(r1, r1)
            return r0
        L_0x0188:
            java.text.DecimalFormat r0 = new java.text.DecimalFormat
            java.lang.String r1 = "###,###,###"
            r0.<init>(r1)
            long r3 = (long) r15
            java.lang.String r0 = r0.format(r3)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r15)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r0 = java.lang.String.format(r0, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r14)
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = r1.toString()
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x01b4:
            java.lang.String r8 = "feedback-dislike"
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto L_0x01e0
            boolean r0 = com.bytedance.sdk.component.adexpress.EM.vDE()
            if (r0 == 0) goto L_0x01d1
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = new com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq
            r0.<init>()
            double r1 = vDE(r25)
            float r1 = (float) r1
            r0.Is = r1
            r0.vDE = r1
            return r0
        L_0x01d1:
            android.content.Context r0 = com.bytedance.sdk.component.adexpress.EM.Is()
            java.lang.String r1 = "tt_reward_feedback"
            java.lang.String r0 = com.bytedance.sdk.component.utils.iEF.Is((android.content.Context) r0, (java.lang.String) r1)
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x01e0:
            java.lang.String r8 = "skip-with-time-countdown"
            boolean r8 = r8.equals(r1)
            java.lang.String r9 = "00"
            if (r8 != 0) goto L_0x0464
            java.lang.String r8 = "skip-with-countdowns-video-countdown"
            boolean r8 = android.text.TextUtils.equals(r8, r1)
            if (r8 == 0) goto L_0x01f4
            goto L_0x0464
        L_0x01f4:
            java.lang.String r6 = "skip-with-countdowns-skip-btn"
            boolean r6 = android.text.TextUtils.equals(r6, r1)
            java.lang.String r8 = "tt_reward_screen_skip_tx"
            java.lang.String r12 = "| "
            if (r6 == 0) goto L_0x0219
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r12)
            android.content.Context r1 = com.bytedance.sdk.component.adexpress.EM.Is()
            java.lang.String r1 = com.bytedance.sdk.component.utils.iEF.Is((android.content.Context) r1, (java.lang.String) r8)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x0219:
            java.lang.String r6 = "skip-with-countdowns-skip-countdown"
            boolean r6 = android.text.TextUtils.equals(r6, r1)
            if (r6 == 0) goto L_0x023c
            android.content.Context r0 = com.bytedance.sdk.component.adexpress.EM.Is()
            java.lang.String r1 = "tt_reward_full_skip_count_down"
            java.lang.String r0 = com.bytedance.sdk.component.utils.iEF.Is((android.content.Context) r0, (java.lang.String) r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r9}
            java.lang.String r0 = java.lang.String.format(r0, r1)
            java.lang.String r0 = r12.concat(r0)
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x023c:
            java.lang.String r6 = "skip-with-time-skip-btn"
            boolean r6 = r6.equals(r1)
            java.lang.String r9 = "lineHeight"
            r17 = 4608083138725491507(0x3ff3333333333333, double:1.2)
            if (r6 == 0) goto L_0x0280
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r12)
            android.content.Context r1 = com.bytedance.sdk.component.adexpress.EM.Is()
            java.lang.String r1 = com.bytedance.sdk.component.utils.iEF.Is((android.content.Context) r1, (java.lang.String) r8)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            boolean r1 = com.bytedance.sdk.component.adexpress.EM.vDE()
            if (r1 == 0) goto L_0x027f
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ all -> 0x027b }
            r1.<init>(r2)     // Catch:{ all -> 0x027b }
            double r1 = r1.optDouble(r9)     // Catch:{ all -> 0x027b }
            float r3 = r0.vDE     // Catch:{ all -> 0x027b }
            double r3 = (double) r3     // Catch:{ all -> 0x027b }
            double r3 = r3 * r1
            double r3 = r3 / r17
            float r1 = (float) r3     // Catch:{ all -> 0x027b }
            r0.vDE = r1     // Catch:{ all -> 0x027b }
        L_0x027b:
            float r1 = r0.vDE
            r0.Is = r1
        L_0x027f:
            return r0
        L_0x0280:
            java.lang.String r6 = "skip"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x0295
            android.content.Context r0 = com.bytedance.sdk.component.adexpress.EM.Is()
            java.lang.String r0 = com.bytedance.sdk.component.utils.iEF.Is((android.content.Context) r0, (java.lang.String) r8)
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x0295:
            java.lang.String r6 = "timedown"
            boolean r6 = r6.equals(r1)
            java.lang.String r8 = "0.0"
            if (r6 == 0) goto L_0x02a4
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r8, r2)
            return r0
        L_0x02a4:
            boolean r6 = r10.equals(r1)
            r19 = 4617315517961601024(0x4014000000000000, double:5.0)
            r21 = 0
            if (r6 == 0) goto L_0x02c8
            boolean r0 = com.bytedance.sdk.component.adexpress.EM.vDE()
            if (r0 == 0) goto L_0x02c3
            int r0 = (r33 > r21 ? 1 : (r33 == r21 ? 0 : -1))
            if (r0 < 0) goto L_0x02bc
            int r0 = (r33 > r19 ? 1 : (r33 == r19 ? 0 : -1))
            if (r0 <= 0) goto L_0x02c3
        L_0x02bc:
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = new com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq
            r1 = 0
            r0.<init>(r1, r1)
            return r0
        L_0x02c3:
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r8, r2)
            return r0
        L_0x02c8:
            java.lang.String r6 = "privacy-detail"
            boolean r6 = android.text.TextUtils.equals(r6, r1)
            if (r6 == 0) goto L_0x02d7
            java.lang.String r0 = "Permission list | Privacy policy"
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x02d7:
            java.lang.String r6 = "arrowButton"
            boolean r8 = r6.equals(r1)
            if (r8 == 0) goto L_0x02e6
            java.lang.String r0 = "Download"
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x02e6:
            java.lang.String r8 = "text"
            boolean r8 = r8.equals(r1)
            if (r8 == 0) goto L_0x0325
            boolean r8 = com.bytedance.sdk.component.adexpress.EM.vDE()
            if (r8 == 0) goto L_0x0325
            boolean r8 = android.text.TextUtils.isEmpty(r0)
            if (r8 == 0) goto L_0x0325
            com.bytedance.sdk.component.adexpress.dynamic.EM.eV r8 = r29.nO()
            com.bytedance.sdk.component.adexpress.dynamic.EM.rJU r8 = r8.eV()
            if (r8 == 0) goto L_0x0325
            org.json.JSONObject r0 = r8.zcA()
            if (r0 == 0) goto L_0x0323
            com.bytedance.sdk.component.adexpress.dynamic.EM.eV r0 = r29.nO()
            com.bytedance.sdk.component.adexpress.dynamic.EM.rJU r0 = r0.eV()
            org.json.JSONObject r0 = r0.zcA()
            android.content.Context r8 = com.bytedance.sdk.component.adexpress.EM.Is()
            java.lang.String r8 = com.bytedance.sdk.component.adexpress.EM.bTR.Eq(r8)
            java.lang.String r0 = r0.optString(r8)
            goto L_0x0325
        L_0x0323:
            r0 = r16
        L_0x0325:
            java.lang.String r8 = "fillButton"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L_0x045f
            java.lang.String r8 = "text"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L_0x045f
            java.lang.String r8 = "button"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L_0x045f
            java.lang.String r8 = "downloadWithIcon"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L_0x045f
            java.lang.String r8 = "downloadButton"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L_0x045f
            java.lang.String r8 = "laceButton"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L_0x045f
            java.lang.String r8 = "cardButton"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L_0x045f
            java.lang.String r8 = "colourMixtureButton"
            boolean r8 = r8.equals(r1)
            if (r8 != 0) goto L_0x045f
            boolean r6 = r6.equals(r1)
            if (r6 != 0) goto L_0x045f
            java.lang.String r6 = "source"
            boolean r6 = r6.equals(r1)
            if (r6 == 0) goto L_0x0381
            boolean r6 = com.bytedance.sdk.component.adexpress.EM.vDE()
            if (r6 == 0) goto L_0x045f
            java.lang.String r6 = "open_ad"
            boolean r6 = r6.equals(r5)
            if (r6 == 0) goto L_0x045f
        L_0x0381:
            boolean r6 = android.text.TextUtils.equals(r11, r1)
            if (r6 != 0) goto L_0x045f
            boolean r6 = android.text.TextUtils.equals(r13, r1)
            if (r6 == 0) goto L_0x038f
            goto L_0x045f
        L_0x038f:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ JSONException -> 0x045e }
            r6.<init>(r2)     // Catch:{ JSONException -> 0x045e }
            int r8 = r0.length()     // Catch:{ JSONException -> 0x045e }
            java.lang.String r10 = "fontSize"
            double r10 = r6.optDouble(r10)     // Catch:{ JSONException -> 0x045e }
            float r10 = (float) r10     // Catch:{ JSONException -> 0x045e }
            java.lang.String r11 = "letterSpacing"
            double r11 = r6.optDouble(r11)     // Catch:{ JSONException -> 0x045e }
            float r11 = (float) r11     // Catch:{ JSONException -> 0x045e }
            double r12 = r6.optDouble(r9)     // Catch:{ JSONException -> 0x045e }
            float r9 = (float) r12     // Catch:{ JSONException -> 0x045e }
            java.lang.String r12 = "maxWidth"
            double r12 = r6.optDouble(r12)     // Catch:{ JSONException -> 0x045e }
            float r6 = (float) r12     // Catch:{ JSONException -> 0x045e }
            float r8 = (float) r8     // Catch:{ JSONException -> 0x045e }
            float r12 = r10 + r11
            float r12 = r12 * r8
            float r12 = r12 - r11
            java.lang.String r8 = "muted"
            boolean r8 = r8.equals(r1)     // Catch:{ JSONException -> 0x045e }
            if (r8 == 0) goto L_0x03c4
            r7.Is = r10     // Catch:{ JSONException -> 0x045e }
            r7.vDE = r10     // Catch:{ JSONException -> 0x045e }
            return r7
        L_0x03c4:
            java.lang.String r8 = "star"
            boolean r8 = r8.equals(r1)     // Catch:{ JSONException -> 0x045e }
            if (r8 == 0) goto L_0x03f0
            boolean r0 = com.bytedance.sdk.component.adexpress.EM.vDE()     // Catch:{ JSONException -> 0x045e }
            if (r0 == 0) goto L_0x03e4
            int r0 = (r33 > r21 ? 1 : (r33 == r21 ? 0 : -1))
            if (r0 < 0) goto L_0x03dd
            int r0 = (r33 > r19 ? 1 : (r33 == r19 ? 0 : -1))
            if (r0 > 0) goto L_0x03dd
            r0 = 4
            if (r4 == r0) goto L_0x03e4
        L_0x03dd:
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = new com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq     // Catch:{ JSONException -> 0x045e }
            r1 = 0
            r0.<init>(r1, r1)     // Catch:{ JSONException -> 0x045e }
            return r0
        L_0x03e4:
            java.lang.String r0 = "str"
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)     // Catch:{ JSONException -> 0x045e }
            r1 = 1084227584(0x40a00000, float:5.0)
            float r10 = r10 * r1
            r0.Is = r10     // Catch:{ JSONException -> 0x045e }
            return r0
        L_0x03f0:
            java.lang.String r4 = "icon"
            boolean r4 = r4.equals(r1)     // Catch:{ JSONException -> 0x045e }
            if (r4 == 0) goto L_0x03fd
            r7.Is = r10     // Catch:{ JSONException -> 0x045e }
            r7.vDE = r10     // Catch:{ JSONException -> 0x045e }
            return r7
        L_0x03fd:
            if (r26 == 0) goto L_0x0412
            float r4 = r12 / r6
            int r4 = (int) r4     // Catch:{ JSONException -> 0x045e }
            int r4 = r4 + 1
            if (r27 == 0) goto L_0x0409
            if (r4 < r3) goto L_0x0409
            r4 = r3
        L_0x0409:
            float r9 = r9 * r10
            float r4 = (float) r4     // Catch:{ JSONException -> 0x045e }
            float r9 = r9 * r4
            double r8 = (double) r9     // Catch:{ JSONException -> 0x045e }
            double r8 = r8 * r17
            float r4 = (float) r8     // Catch:{ JSONException -> 0x045e }
        L_0x0410:
            r8 = r6
            goto L_0x041d
        L_0x0412:
            float r9 = r9 * r10
            double r8 = (double) r9     // Catch:{ JSONException -> 0x045e }
            double r8 = r8 * r17
            float r4 = (float) r8     // Catch:{ JSONException -> 0x045e }
            int r8 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r8 <= 0) goto L_0x041c
            goto L_0x0410
        L_0x041c:
            r8 = r12
        L_0x041d:
            java.lang.String r9 = "title"
            boolean r9 = r9.equals(r1)     // Catch:{ JSONException -> 0x045e }
            if (r9 != 0) goto L_0x043b
            boolean r9 = com.bytedance.sdk.component.adexpress.EM.vDE()     // Catch:{ JSONException -> 0x045e }
            if (r9 == 0) goto L_0x045a
            java.lang.String r9 = "open_ad"
            boolean r5 = r9.equals(r5)     // Catch:{ JSONException -> 0x045e }
            if (r5 == 0) goto L_0x045a
            java.lang.String r5 = "source"
            boolean r1 = r5.equals(r1)     // Catch:{ JSONException -> 0x045e }
            if (r1 == 0) goto L_0x045a
        L_0x043b:
            r1 = 10
            r5 = 32
            java.lang.String r0 = r0.replace(r1, r5)     // Catch:{ Exception -> 0x045a }
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is((java.lang.String) r0, (java.lang.String) r2, (boolean) r15)     // Catch:{ Exception -> 0x045a }
            if (r26 == 0) goto L_0x0459
            float r12 = r12 / r6
            int r1 = (int) r12     // Catch:{ Exception -> 0x045a }
            int r1 = r1 + 1
            if (r27 == 0) goto L_0x0452
            if (r1 < r3) goto L_0x0452
            goto L_0x0453
        L_0x0452:
            r3 = r1
        L_0x0453:
            float r1 = r0.vDE     // Catch:{ Exception -> 0x045a }
            float r2 = (float) r3     // Catch:{ Exception -> 0x045a }
            float r1 = r1 * r2
            r0.vDE = r1     // Catch:{ Exception -> 0x045a }
        L_0x0459:
            return r0
        L_0x045a:
            r7.Is = r8     // Catch:{ JSONException -> 0x045e }
            r7.vDE = r4     // Catch:{ JSONException -> 0x045e }
        L_0x045e:
            return r7
        L_0x045f:
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x0464:
            boolean r0 = r36.Is()
            if (r0 == 0) goto L_0x04c4
            boolean r0 = com.bytedance.sdk.component.adexpress.EM.rJU.vDE(r5)
            if (r0 == 0) goto L_0x04c4
            r0 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r0 = r30 + r0
            int r0 = (int) r0
            int r0 = r0 - r6
            r1 = 10
            if (r0 >= r1) goto L_0x04a0
            boolean r0 = com.bytedance.sdk.component.adexpress.EM.vDE()
            if (r0 == 0) goto L_0x0487
            java.lang.String r0 = "0s"
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x0487:
            android.content.Context r0 = com.bytedance.sdk.component.adexpress.EM.Is()
            java.lang.String r1 = "tt_reward_full_skip"
            java.lang.String r0 = com.bytedance.sdk.component.utils.iEF.Is((android.content.Context) r0, (java.lang.String) r1)
            java.lang.String r1 = "0"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r0 = java.lang.String.format(r0, r1)
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x04a0:
            boolean r0 = com.bytedance.sdk.component.adexpress.EM.vDE()
            if (r0 == 0) goto L_0x04ad
            java.lang.String r0 = "00s"
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x04ad:
            android.content.Context r0 = com.bytedance.sdk.component.adexpress.EM.Is()
            java.lang.String r1 = "tt_reward_full_skip"
            java.lang.String r0 = com.bytedance.sdk.component.utils.iEF.Is((android.content.Context) r0, (java.lang.String) r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r9}
            java.lang.String r0 = java.lang.String.format(r0, r1)
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x04c4:
            r0 = 4621819117588971520(0x4024000000000000, double:10.0)
            int r0 = (r30 > r0 ? 1 : (r30 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x04d1
            java.lang.String r0 = "0S"
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x04d1:
            java.lang.String r0 = "00S"
            com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq r0 = Is(r0, r2)
            return r0
        L_0x04d8:
            java.lang.String r0 = "close"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x04ff }
            if (r0 != 0) goto L_0x04ee
            boolean r0 = com.bytedance.sdk.component.adexpress.EM.vDE()     // Catch:{ Exception -> 0x04ff }
            if (r0 == 0) goto L_0x04ff
            java.lang.String r0 = "close-fill"
            boolean r0 = r0.equals(r1)     // Catch:{ Exception -> 0x04ff }
            if (r0 == 0) goto L_0x04ff
        L_0x04ee:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x04ff }
            r0.<init>(r2)     // Catch:{ Exception -> 0x04ff }
            java.lang.String r1 = "fontSize"
            double r0 = r0.optDouble(r1)     // Catch:{ Exception -> 0x04ff }
            float r0 = (float) r0     // Catch:{ Exception -> 0x04ff }
            r7.Is = r0     // Catch:{ Exception -> 0x04ff }
            r7.vDE = r0     // Catch:{ Exception -> 0x04ff }
            return r7
        L_0x04ff:
            r7.Is = r14
            r7.vDE = r14
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.eV.PLq.Is(java.lang.String, java.lang.String, java.lang.String, boolean, boolean, int, com.bytedance.sdk.component.adexpress.dynamic.EM.Da, double, int, double, java.lang.String, com.bytedance.sdk.component.adexpress.vDE.vZ):com.bytedance.sdk.component.adexpress.dynamic.eV.vDE$Eq");
    }

    public static double vDE(String str) {
        try {
            return Double.parseDouble(new JSONObject(str).optString(TtmlNode.ATTR_TTS_FONT_SIZE));
        } catch (Throwable unused) {
            return 0.0d;
        }
    }

    public static int[] vDE(String str, float f, boolean z) {
        try {
            TextView textView = new TextView(EM.Is());
            textView.setTextSize(f);
            textView.setText(str);
            textView.setIncludeFontPadding(false);
            if (z) {
                textView.setSingleLine();
            }
            textView.measure(-2, -2);
            return new int[]{textView.getMeasuredWidth() + 2, textView.getMeasuredHeight() + 2};
        } catch (Exception unused) {
            return new int[]{0, 0};
        }
    }

    public static boolean vDE() {
        return !TextUtils.isEmpty(vDE);
    }

    public static String Is(String str) {
        String[] split;
        if (!TextUtils.isEmpty(str) && (split = str.split("adx:")) != null && split.length >= 2) {
            return split[1];
        }
        return "";
    }

    private static vDE.Eq Is(vDE.Eq eq, String str, String str2, String str3) {
        if (str.contains("union")) {
            eq.Is = 0.0f;
            eq.vDE = 0.0f;
        } else {
            if (TextUtils.isEmpty(str3)) {
                str3 = Is(str);
            }
            if (!TextUtils.isEmpty(str3)) {
                return Is(str3, str2);
            }
            eq.Is = 0.0f;
            eq.vDE = 0.0f;
        }
        return eq;
    }

    public static vDE.Eq Is(String str, String str2) {
        return Is(str, str2, false);
    }

    public static vDE.Eq Is(String str, String str2, boolean z) {
        vDE.Eq eq = new vDE.Eq();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            int[] Is2 = Is(str, (float) vDE(str2), z);
            eq.Is = (float) Is2[0];
            eq.vDE = (float) Is2[1];
            if (jSONObject.optDouble("lineHeight", 1.0d) == 0.0d) {
                eq.vDE = 0.0f;
            }
        } catch (Exception unused) {
        }
        return eq;
    }

    public static int[] Is(String str, float f, boolean z) {
        int[] vDE2 = vDE(str, f, z);
        return new int[]{bTR.vDE(EM.Is(), (float) vDE2[0]), bTR.vDE(EM.Is(), (float) vDE2[1])};
    }

    public static String Is() {
        return vDE;
    }
}
