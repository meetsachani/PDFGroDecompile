package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.hc;
import com.ironsource.adqualitysdk.sdk.i.hd;
import com.ironsource.adqualitysdk.sdk.i.he;
import com.ironsource.adqualitysdk.sdk.i.hf;
import com.ironsource.adqualitysdk.sdk.i.hk;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class jx {

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static int f2821 = 0;

    /* renamed from: ﭸ  reason: contains not printable characters */
    private static int f2822 = 1;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static int f2823 = 0;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static Field f2824;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static char f2825 = 0;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static int[] f2826 = {-1923904062, 1352515179, -760308427, -1709564255, 302879637, 476994724, -2117450483, -641312175, 1768947303, 1127123419, 447320613, 611676961, 1929253129, 339476148, 1424911335, 1654046350, 1448923684, -811017972};

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static long f2827 = 2420180939209451931L;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static Field f2828;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static Class f2829;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static Field f2830;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static Field f2831;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static Object f2832;

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static List<View> m3784() {
        f2822 = (f2821 + 19) % 128;
        int i = f2822 + 23;
        f2821 = i % 128;
        if (i % 2 == 0) {
            try {
                if (f2829 != null) {
                    if (f2832 == null) {
                    }
                    return m3791(f2829, f2832);
                }
                Class<?> cls = Class.forName(m3794(new int[]{555387842, -2013086787, -1425610566, -1386611521, 1237234858, 1950363136, -238519485, -102738963, 92223296, -2126077007, -243354794, 555987868, -1240001916, 1007430018, 291133235, 1930611849}, 'P' - AndroidCharacter.getMirror('0')).intern());
                f2829 = cls;
                f2832 = cls.getMethod(m3794(new int[]{1778691217, -1468407431, -233598046, -795076234, -1468552969, 412712052}, 11 - View.MeasureSpec.getMode(0)).intern(), (Class[]) null).invoke((Object) null, (Object[]) null);
                f2822 = (f2821 + 17) % 128;
                return m3791(f2829, f2832);
            } catch (Throwable th) {
                String intern = m3782(ViewConfiguration.getKeyRepeatDelay() >> 16, (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 1), "蕯圝ᩫ", "셶ୡ輗ߧ瑿ߟz键肮躁롯", "⦛헀㖽↖").intern();
                StringBuilder sb = new StringBuilder();
                sb.append(m3794(new int[]{-900831722, -1736110050, 1542342729, 609300590, -484840107, 786431277, 2131312034, 1493420663, 1574923121, -1608806561, -34301074, -1872324279, -368897939, 1818455703, 1237234858, 1950363136, 736630255, 1703946158}, 36 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern());
                sb.append(th.getLocalizedMessage());
                n.m3952(intern, sb.toString());
                return new ArrayList();
            }
        } else {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static View.OnClickListener m3787(View view) {
        try {
            Object r5 = m3781(view);
            if (r5 == null) {
                return null;
            }
            Class<?> cls = r5.getClass();
            synchronized (ju.class) {
                if (f2830 == null) {
                    f2830 = m3783((Class) cls, m3794(new int[]{1136170089, 226630617, -367168446, -1546278135, -1448747092, -351468026, 1094552337, -1411966917}, KeyEvent.keyCodeFromString("") + 16).intern());
                }
            }
            return (View.OnClickListener) f2830.get(r5);
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x005b, code lost:
        if ((r1 instanceof com.ironsource.adqualitysdk.sdk.i.hj) == false) goto L_0x005d;
     */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void m3792(android.media.MediaPlayer r6, com.ironsource.adqualitysdk.sdk.i.hj.a r7) {
        /*
            r0 = 12
            int r1 = f2822
            int r1 = r1 + 13
            int r2 = r1 % 128
            f2821 = r2
            int r1 = r1 % 2
            r2 = 0
            java.lang.Class<android.media.MediaPlayer> r3 = android.media.MediaPlayer.class
            r4 = 0
            if (r1 == 0) goto L_0x003a
            int[] r0 = new int[r0]     // Catch:{ Exception -> 0x0038 }
            r0 = {-1467473614, -1703507003, 1558417728, -1040949433, 1105852153, -567080721, -861949381, -1493733318, 1991901057, -832310979, -396467703, -432722303} // fill-array     // Catch:{ Exception -> 0x0038 }
            r1 = 1
            float r1 = android.util.TypedValue.complexToFloat(r1)     // Catch:{ Exception -> 0x0038 }
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r2 = 92
            int r2 = r2 % r1
            java.lang.String r0 = m3794(r0, r2)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r0 = r0.intern()     // Catch:{ Exception -> 0x0038 }
            java.lang.reflect.Field r0 = m3783((java.lang.Class) r3, (java.lang.String) r0)     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r1 = r0.get(r6)     // Catch:{ Exception -> 0x0038 }
            android.media.MediaPlayer$OnSeekCompleteListener r1 = (android.media.MediaPlayer.OnSeekCompleteListener) r1     // Catch:{ Exception -> 0x0038 }
            boolean r2 = r1 instanceof com.ironsource.adqualitysdk.sdk.i.hj     // Catch:{ Exception -> 0x0038 }
            if (r2 != 0) goto L_0x0065
            goto L_0x005d
        L_0x0038:
            r6 = move-exception
            goto L_0x006e
        L_0x003a:
            int[] r0 = new int[r0]     // Catch:{ Exception -> 0x0038 }
            r0 = {-1467473614, -1703507003, 1558417728, -1040949433, 1105852153, -567080721, -861949381, -1493733318, 1991901057, -832310979, -396467703, -432722303} // fill-array     // Catch:{ Exception -> 0x0038 }
            float r1 = android.util.TypedValue.complexToFloat(r4)     // Catch:{ Exception -> 0x0038 }
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            int r1 = r1 + 23
            java.lang.String r0 = m3794(r0, r1)     // Catch:{ Exception -> 0x0038 }
            java.lang.String r0 = r0.intern()     // Catch:{ Exception -> 0x0038 }
            java.lang.reflect.Field r0 = m3783((java.lang.Class) r3, (java.lang.String) r0)     // Catch:{ Exception -> 0x0038 }
            java.lang.Object r1 = r0.get(r6)     // Catch:{ Exception -> 0x0038 }
            android.media.MediaPlayer$OnSeekCompleteListener r1 = (android.media.MediaPlayer.OnSeekCompleteListener) r1     // Catch:{ Exception -> 0x0038 }
            boolean r2 = r1 instanceof com.ironsource.adqualitysdk.sdk.i.hj     // Catch:{ Exception -> 0x0038 }
            if (r2 != 0) goto L_0x0065
        L_0x005d:
            com.ironsource.adqualitysdk.sdk.i.hj r2 = new com.ironsource.adqualitysdk.sdk.i.hj     // Catch:{ Exception -> 0x0038 }
            r2.<init>(r1, r7)     // Catch:{ Exception -> 0x0038 }
            r0.set(r6, r2)     // Catch:{ Exception -> 0x0038 }
        L_0x0065:
            int r6 = f2821
            int r6 = r6 + 93
            int r6 = r6 % 128
            f2822 = r6
            return
        L_0x006e:
            int r7 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r7 = r7 >> 16
            int r0 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r0 = r0 >> 16
            char r0 = (char) r0
            java.lang.String r1 = "蕯圝ᩫ"
            java.lang.String r2 = "셶ୡ輗ߧ瑿ߟz键肮躁롯"
            java.lang.String r3 = "⦛헀㖽↖"
            java.lang.String r7 = m3782(r7, r0, r1, r2, r3)
            java.lang.String r7 = r7.intern()
            int r0 = android.os.Process.getThreadPriority(r4)
            int r0 = r0 + 20
            int r0 = r0 >> 6
            int r1 = android.graphics.Color.red(r4)
            char r1 = (char) r1
            java.lang.String r2 = "?임搳蝐"
            java.lang.String r5 = "ﻬ蚈Ꝗ磮들刿ԯⶢᄊ蘮삼㫲겒ꦾ聤膪ᓏ嬌ᡶ⸡㏶ꍖᾁ℻᲎⳺뤓涿◈㠮昊妏蟻먿枺⠡"
            java.lang.String r0 = m3782(r0, r1, r2, r5, r3)
            java.lang.String r0 = r0.intern()
            com.ironsource.adqualitysdk.sdk.i.kb.m3855((java.lang.String) r7, (java.lang.String) r0, (java.lang.Throwable) r6, (boolean) r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jx.m3792(android.media.MediaPlayer, com.ironsource.adqualitysdk.sdk.i.hj$a):void");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static View.OnTouchListener m3793(View view) {
        try {
            Object r5 = m3781(view);
            if (r5 == null) {
                return null;
            }
            Class<?> cls = r5.getClass();
            synchronized (ju.class) {
                if (f2824 == null) {
                    f2824 = m3783((Class) cls, m3794(new int[]{-1998069456, 1337773769, 1665038695, -1241914322, -1448747092, -351468026, 1094552337, -1411966917}, KeyEvent.getDeadChar(0, 0) + 16).intern());
                }
            }
            return (View.OnTouchListener) f2824.get(r5);
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3788(MediaPlayer mediaPlayer, hd.e eVar) {
        f2821 = (f2822 + 45) % 128;
        try {
            Field r2 = m3783(MediaPlayer.class, m3782((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 1690403865, (char) (Color.red(0) + 4883), "᪓솄፤묓", "쩣?洑᪽㚆緧Ḹ縵霚駁띪혥빥", "⦛헀㖽↖").intern());
            MediaPlayer.OnInfoListener onInfoListener = (MediaPlayer.OnInfoListener) r2.get(mediaPlayer);
            if (!(onInfoListener instanceof hd)) {
                r2.set(mediaPlayer, new hd(onInfoListener, eVar));
                f2821 = (f2822 + 5) % 128;
            }
        } catch (Exception e) {
            kb.m3855(m3782(KeyEvent.getMaxKeyCode() >> 16, (char) TextUtils.getOffsetAfter("", 0), "蕯圝ᩫ", "셶ୡ輗ߧ瑿ߟz键肮躁롯", "⦛헀㖽↖").intern(), m3794(new int[]{-338193475, -472757021, -1727675446, 111624720, 1630474755, 1614818785, -892682005, -678146655, 1953239672, 1934030154, -1803596905, -691560447, -253275399, -624747524, 1991901057, -832310979, -396467703, -432722303}, 35 - ((Process.getThreadPriority(0) + 20) >> 6)).intern(), (Throwable) e, false);
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m3794(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f2826.clone();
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
    public static void m3785(View view, hc.d dVar) {
        View.OnClickListener r0 = m3787(view);
        if (!(r0 instanceof hc)) {
            view.setOnClickListener(new hc(r0, dVar));
            f2822 = (f2821 + 83) % 128;
        }
        int i = f2821 + 95;
        f2822 = i % 128;
        if (i % 2 == 0) {
            int i2 = 17 / 0;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static List<View> m3791(Class cls, Object obj) throws Exception {
        if (f2828 == null) {
            f2821 = (f2822 + 35) % 128;
            Field declaredField = cls.getDeclaredField(m3782(TextUtils.indexOf("", '0') + 1, (char) (5438 - AndroidCharacter.getMirror('0')), "瘄ᗳๅ鬕", "⛍Ꜧ웥냷쵾斑", "⦛헀㖽↖").intern());
            f2828 = declaredField;
            declaredField.setAccessible(true);
        }
        Object obj2 = f2828.get(obj);
        if (!(!(obj2 instanceof List))) {
            return (List) f2828.get(obj);
        }
        if (obj2 instanceof View[]) {
            return Arrays.asList((View[]) f2828.get(obj));
        }
        ArrayList arrayList = new ArrayList();
        f2821 = (f2822 + 113) % 128;
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0047, code lost:
        if (r1 != null) goto L_0x0049;
     */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.media.MediaPlayer m3780(android.widget.VideoView r8) {
        /*
            r0 = 12
            r1 = 6
            int r2 = f2821
            int r2 = r2 + 115
            int r3 = r2 % 128
            f2822 = r3
            int r2 = r2 % 2
            r3 = 0
            java.lang.Class<android.widget.VideoView> r4 = android.widget.VideoView.class
            java.lang.String r5 = ""
            if (r2 != 0) goto L_0x0031
            int[] r1 = new int[r1]     // Catch:{ Exception -> 0x002f }
            r1 = {-19716437, 1466371404, -2146731544, 875908546, 520464034, 835968042} // fill-array     // Catch:{ Exception -> 0x002f }
            int r2 = android.text.TextUtils.indexOf(r5, r5)     // Catch:{ Exception -> 0x002f }
            r5 = 102(0x66, float:1.43E-43)
            int r5 = r5 % r2
            java.lang.String r1 = m3794(r1, r5)     // Catch:{ Exception -> 0x002f }
            java.lang.String r1 = r1.intern()     // Catch:{ Exception -> 0x002f }
            java.lang.reflect.Field r1 = m3783((java.lang.Class) r4, (java.lang.String) r1)     // Catch:{ Exception -> 0x002f }
            if (r1 == 0) goto L_0x008f
            goto L_0x0049
        L_0x002f:
            r8 = move-exception
            goto L_0x005d
        L_0x0031:
            int[] r1 = new int[r1]     // Catch:{ Exception -> 0x002f }
            r1 = {-19716437, 1466371404, -2146731544, 875908546, 520464034, 835968042} // fill-array     // Catch:{ Exception -> 0x002f }
            int r2 = android.text.TextUtils.indexOf(r5, r5)     // Catch:{ Exception -> 0x002f }
            int r2 = r2 + r0
            java.lang.String r1 = m3794(r1, r2)     // Catch:{ Exception -> 0x002f }
            java.lang.String r1 = r1.intern()     // Catch:{ Exception -> 0x002f }
            java.lang.reflect.Field r1 = m3783((java.lang.Class) r4, (java.lang.String) r1)     // Catch:{ Exception -> 0x002f }
            if (r1 == 0) goto L_0x008f
        L_0x0049:
            java.lang.Object r8 = r1.get(r8)     // Catch:{ Exception -> 0x002f }
            android.media.MediaPlayer r8 = (android.media.MediaPlayer) r8     // Catch:{ Exception -> 0x002f }
            int r0 = f2821
            int r0 = r0 + 25
            int r1 = r0 % 128
            f2822 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x005c
            return r8
        L_0x005c:
            throw r3
        L_0x005d:
            r1 = 0
            int r2 = android.view.View.combineMeasuredStates(r1, r1)
            int r4 = android.os.Process.myPid()
            int r4 = r4 >> 22
            char r4 = (char) r4
            java.lang.String r5 = "셶ୡ輗ߧ瑿ߟz键肮躁롯"
            java.lang.String r6 = "⦛헀㖽↖"
            java.lang.String r7 = "蕯圝ᩫ"
            java.lang.String r2 = m3782(r2, r4, r7, r5, r6)
            java.lang.String r2 = r2.intern()
            int[] r0 = new int[r0]
            r0 = {-338193475, -472757021, -1727675446, 111624720, -1071797832, -1740749983, -892639246, 1862697340, -778259287, 1026853203, 1919967807, 2040085846} // fill-array
            int r4 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r4 = r4 >> 16
            int r4 = r4 + 23
            java.lang.String r0 = m3794(r0, r4)
            java.lang.String r0 = r0.intern()
            com.ironsource.adqualitysdk.sdk.i.kb.m3855((java.lang.String) r2, (java.lang.String) r0, (java.lang.Throwable) r8, (boolean) r1)
        L_0x008f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jx.m3780(android.widget.VideoView):android.media.MediaPlayer");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3789(MediaPlayer mediaPlayer, he.a aVar) {
        f2822 = (f2821 + 23) % 128;
        try {
            Field r1 = m3783(MediaPlayer.class, m3794(new int[]{1136170089, 226630617, 1105852153, -567080721, -1440583948, 934742380, -1698051916, -496321564, 1867588837, 2111740736, 668844379, 1486729200}, Color.blue(0) + 21).intern());
            MediaPlayer.OnCompletionListener onCompletionListener = (MediaPlayer.OnCompletionListener) r1.get(mediaPlayer);
            if (!(onCompletionListener instanceof he)) {
                r1.set(mediaPlayer, new he(onCompletionListener, aVar));
                f2821 = (f2822 + 41) % 128;
            }
        } catch (Exception e) {
            kb.m3855(m3782(ViewConfiguration.getJumpTapTimeout() >> 16, (char) (ViewConfiguration.getLongPressTimeout() >> 16), "蕯圝ᩫ", "셶ୡ輗ߧ瑿ߟz键肮躁롯", "⦛헀㖽↖").intern(), m3782(472391825 - TextUtils.getOffsetBefore("", 0), (char) (((Process.getThreadPriority(0) + 20) >> 6) + 25909), "酖⠠㔜", "봄邢᳧池↚솧雜㧢?ꒂၸ蕩氀貏꽹볏놞帻璟﨨橨銘潱㇤׍흜Ὁ밄괅嘦喆뾴΋ᠦԌ∺踪", "⦛헀㖽↖").intern(), (Throwable) e, false);
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static Object m3781(View view) {
        try {
            synchronized (ju.class) {
                if (f2831 == null) {
                    f2831 = m3783(View.class, m3794(new int[]{-2038419368, -677480854, 1867588837, 2111740736, 1983353245, -577017425, 516020469, 1922639966}, (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 12).intern());
                }
            }
            return f2831.get(view);
        } catch (Exception unused) {
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static void m3790(MediaPlayer mediaPlayer, hf.c cVar) {
        f2822 = (f2821 + 37) % 128;
        try {
            Field r2 = m3783(MediaPlayer.class, m3782((SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)) - 199864813, (char) (42965 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), "ᐥᙎ헴膧", "鄰?팈祽쩘緝?䪟闏굊ᬶ뺔Ⅷ⺆툔?甸枿", "⦛헀㖽↖").intern());
            MediaPlayer.OnPreparedListener onPreparedListener = (MediaPlayer.OnPreparedListener) r2.get(mediaPlayer);
            if (!(onPreparedListener instanceof hf)) {
                r2.set(mediaPlayer, new hf(onPreparedListener, cVar));
            }
            f2821 = (f2822 + 41) % 128;
        } catch (Exception e) {
            kb.m3855(m3782(TextUtils.indexOf("", "", 0, 0), (char) TextUtils.indexOf("", "", 0), "蕯圝ᩫ", "셶ୡ輗ߧ瑿ߟz键肮躁롯", "⦛헀㖽↖").intern(), m3794(new int[]{-338193475, -472757021, -1727675446, 111624720, 1630474755, 1614818785, -892682005, -678146655, 1953239672, 1934030154, -310556463, -1551829289, -862212217, 1724229271, 1771150069, -1589732459, 1991901057, -832310979, -396467703, -432722303}, 39 - TextUtils.getOffsetBefore("", 0)).intern(), (Throwable) e, false);
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static Field m3783(Class cls, String str) {
        Field declaredField;
        int i = f2821 + 69;
        f2822 = i % 128;
        if (i % 2 == 0) {
            try {
                declaredField = cls.getDeclaredField(str);
            } catch (Exception e) {
                kb.m3855(m3782(View.MeasureSpec.getSize(0), (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), "蕯圝ᩫ", "셶ୡ輗ߧ瑿ߟz键肮躁롯", "⦛헀㖽↖").intern(), m3782(-2045575255 - Gravity.getAbsoluteGravity(0, 0), (char) ExpandableListView.getPackedPositionType(0), "ꤥዿ㖆䆪", "⥠?팔쌚簀톊┫䥅?ܐഥ㑅?펮芅?輜綰?꓅˹䆻젠賏", "⦛헀㖽↖").intern(), (Throwable) e, false);
                return null;
            }
        } else {
            declaredField = cls.getDeclaredField(str);
        }
        declaredField.setAccessible(true);
        int i2 = f2821 + 39;
        f2822 = i2 % 128;
        if (i2 % 2 != 0) {
            return declaredField;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static void m3786(View view, hk.d dVar) {
        View.OnTouchListener r0 = m3793(view);
        if (!(r0 instanceof hk)) {
            view.setOnTouchListener(new hk(r0, dVar));
            f2821 = (f2822 + 59) % 128;
        }
        int i = f2821 + 45;
        f2822 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m3782(int r7, char r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            if (r11 == 0) goto L_0x0006
            char[] r11 = r11.toCharArray()
        L_0x0006:
            char[] r11 = (char[]) r11
            if (r10 == 0) goto L_0x000e
            char[] r10 = r10.toCharArray()
        L_0x000e:
            char[] r10 = (char[]) r10
            if (r9 == 0) goto L_0x0016
            char[] r9 = r9.toCharArray()
        L_0x0016:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.j.f2591
            monitor-enter(r0)
            java.lang.Object r9 = r9.clone()     // Catch:{ all -> 0x007c }
            char[] r9 = (char[]) r9     // Catch:{ all -> 0x007c }
            java.lang.Object r11 = r11.clone()     // Catch:{ all -> 0x007c }
            char[] r11 = (char[]) r11     // Catch:{ all -> 0x007c }
            r1 = 0
            char r2 = r9[r1]     // Catch:{ all -> 0x007c }
            r8 = r8 ^ r2
            char r8 = (char) r8     // Catch:{ all -> 0x007c }
            r9[r1] = r8     // Catch:{ all -> 0x007c }
            r8 = 2
            char r2 = r11[r8]     // Catch:{ all -> 0x007c }
            char r7 = (char) r7     // Catch:{ all -> 0x007c }
            int r2 = r2 + r7
            char r7 = (char) r2     // Catch:{ all -> 0x007c }
            r11[r8] = r7     // Catch:{ all -> 0x007c }
            int r7 = r10.length     // Catch:{ all -> 0x007c }
            char[] r8 = new char[r7]     // Catch:{ all -> 0x007c }
            com.ironsource.adqualitysdk.sdk.i.j.f2589 = r1     // Catch:{ all -> 0x007c }
        L_0x003b:
            int r1 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
            if (r1 >= r7) goto L_0x007e
            int r2 = r1 + 2
            int r2 = r2 % 4
            int r3 = r1 + 3
            int r3 = r3 % 4
            int r1 = r1 % 4
            char r1 = r9[r1]     // Catch:{ all -> 0x007c }
            int r1 = r1 * 32718
            char r2 = r11[r2]     // Catch:{ all -> 0x007c }
            int r1 = r1 + r2
            r4 = 65535(0xffff, float:9.1834E-41)
            int r1 = r1 % r4
            char r1 = (char) r1     // Catch:{ all -> 0x007c }
            com.ironsource.adqualitysdk.sdk.i.j.f2590 = r1     // Catch:{ all -> 0x007c }
            char r5 = r9[r3]     // Catch:{ all -> 0x007c }
            int r5 = r5 * 32718
            int r5 = r5 + r2
            int r5 = r5 / r4
            char r2 = (char) r5     // Catch:{ all -> 0x007c }
            r11[r3] = r2     // Catch:{ all -> 0x007c }
            r9[r3] = r1     // Catch:{ all -> 0x007c }
            int r2 = com.ironsource.adqualitysdk.sdk.i.j.f2589     // Catch:{ all -> 0x007c }
            char r3 = r10[r2]     // Catch:{ all -> 0x007c }
            r1 = r1 ^ r3
            long r3 = (long) r1     // Catch:{ all -> 0x007c }
            long r5 = f2827     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = f2823     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            char r1 = f2825     // Catch:{ all -> 0x007c }
            long r5 = (long) r1     // Catch:{ all -> 0x007c }
            long r3 = r3 ^ r5
            int r1 = (int) r3     // Catch:{ all -> 0x007c }
            char r1 = (char) r1     // Catch:{ all -> 0x007c }
            r8[r2] = r1     // Catch:{ all -> 0x007c }
            int r2 = r2 + 1
            com.ironsource.adqualitysdk.sdk.i.j.f2589 = r2     // Catch:{ all -> 0x007c }
            goto L_0x003b
        L_0x007c:
            r7 = move-exception
            goto L_0x0085
        L_0x007e:
            java.lang.String r7 = new java.lang.String     // Catch:{ all -> 0x007c }
            r7.<init>(r8)     // Catch:{ all -> 0x007c }
            monitor-exit(r0)     // Catch:{ all -> 0x007c }
            return r7
        L_0x0085:
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.jx.m3782(int, char, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
