package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.media3.common.PlaybackException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.ironsource.adqualitysdk.sdk.i.ae;
import com.ironsource.adqualitysdk.sdk.i.ja;
import com.ironsource.adqualitysdk.sdk.i.je;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

public final class ai {

    /* renamed from: リ  reason: contains not printable characters */
    private static short[] f194 = null;

    /* renamed from: ヮ  reason: contains not printable characters */
    private static int f195 = 0;

    /* renamed from: ヶ  reason: contains not printable characters */
    private static byte[] f196 = null;

    /* renamed from: 丫  reason: contains not printable characters */
    private static int f197 = 150247227;

    /* renamed from: 乁  reason: contains not printable characters */
    private static int f198 = 1;

    /* renamed from: 爫  reason: contains not printable characters */
    private static long f199 = -3754559011066112028L;

    /* renamed from: טּ  reason: contains not printable characters */
    private static int f200 = 10;

    /* renamed from: ףּ  reason: contains not printable characters */
    private static int f201 = -358631162;

    /* renamed from: ﬤ  reason: contains not printable characters */
    private String f202;

    /* renamed from: סּ  reason: contains not printable characters */
    private q f203;

    /* renamed from: ﭖ  reason: contains not printable characters */
    private Context f204;

    /* renamed from: ﭴ  reason: contains not printable characters */
    private jm f205;

    /* renamed from: ﭸ  reason: contains not printable characters */
    private ah f206;

    /* renamed from: ﮉ  reason: contains not printable characters */
    private ir f207;

    /* renamed from: ﮌ  reason: contains not printable characters */
    private Thread.UncaughtExceptionHandler f208;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private boolean f209;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private Handler f210;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private List<ag> f211 = new ArrayList();

    /* renamed from: ﺙ  reason: contains not printable characters */
    private boolean f212;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private List<je.e> f213 = new ArrayList();

    /* renamed from: ﻐ  reason: contains not printable characters */
    private ja f214;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private ae f215;

    /* renamed from: ｋ  reason: contains not printable characters */
    private boolean f216;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private aj f217;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private iw f218;

    static {
        byte[] bArr = new byte[ModuleDescriptor.MODULE_VERSION];
        // fill-array-data instruction
        bArr[0] = -67;
        bArr[1] = 36;
        bArr[2] = 47;
        bArr[3] = -51;
        bArr[4] = -9;
        bArr[5] = -52;
        bArr[6] = 45;
        bArr[7] = 45;
        bArr[8] = 34;
        bArr[9] = -35;
        bArr[10] = 38;
        bArr[11] = -48;
        bArr[12] = 39;
        bArr[13] = -45;
        bArr[14] = -39;
        bArr[15] = -60;
        bArr[16] = 8;
        bArr[17] = -64;
        bArr[18] = 63;
        bArr[19] = -37;
        bArr[20] = -12;
        bArr[21] = 8;
        bArr[22] = 36;
        bArr[23] = -108;
        bArr[24] = 105;
        bArr[25] = -34;
        bArr[26] = -110;
        bArr[27] = 117;
        bArr[28] = -40;
        bArr[29] = 38;
        bArr[30] = -37;
        bArr[31] = -10;
        bArr[32] = 7;
        bArr[33] = -43;
        bArr[34] = -43;
        bArr[35] = -47;
        bArr[36] = -48;
        bArr[37] = -16;
        bArr[38] = 48;
        bArr[39] = 63;
        bArr[40] = -39;
        bArr[41] = 71;
        bArr[42] = 115;
        bArr[43] = -86;
        bArr[44] = -32;
        bArr[45] = 63;
        bArr[46] = -28;
        bArr[47] = -123;
        bArr[48] = -89;
        bArr[49] = -19;
        bArr[50] = -126;
        bArr[51] = -81;
        bArr[52] = -17;
        bArr[53] = 51;
        bArr[54] = -26;
        bArr[55] = 49;
        bArr[56] = 72;
        bArr[57] = 125;
        bArr[58] = 39;
        bArr[59] = 69;
        bArr[60] = 48;
        bArr[61] = 39;
        bArr[62] = 58;
        bArr[63] = -39;
        bArr[64] = -115;
        bArr[65] = 29;
        bArr[66] = -22;
        bArr[67] = 120;
        bArr[68] = 53;
        bArr[69] = 43;
        bArr[70] = 69;
        bArr[71] = 35;
        bArr[72] = 35;
        bArr[73] = 65;
        bArr[74] = 25;
        bArr[75] = -9;
        bArr[76] = 36;
        bArr[77] = -58;
        bArr[78] = -49;
        bArr[79] = 45;
        bArr[80] = -41;
        bArr[81] = 39;
        bArr[82] = 22;
        bArr[83] = -49;
        bArr[84] = 26;
        bArr[85] = 121;
        bArr[86] = 90;
        bArr[87] = -61;
        bArr[88] = -113;
        bArr[89] = 110;
        bArr[90] = -55;
        bArr[91] = 27;
        bArr[92] = -56;
        bArr[93] = -21;
        bArr[94] = -109;
        bArr[95] = -68;
        bArr[96] = -100;
        bArr[97] = -99;
        bArr[98] = -105;
        bArr[99] = -106;
        bArr[100] = -56;
        bArr[101] = -108;
        bArr[102] = 13;
        bArr[103] = -113;
        bArr[104] = -111;
        bArr[105] = -51;
        bArr[106] = -97;
        bArr[107] = -106;
        bArr[108] = -55;
        bArr[109] = -65;
        bArr[110] = -105;
        bArr[111] = -110;
        bArr[112] = -66;
        bArr[113] = 81;
        bArr[114] = 1;
        bArr[115] = -66;
        bArr[116] = -65;
        bArr[117] = -112;
        bArr[118] = 86;
        bArr[119] = -17;
        bArr[120] = -67;
        bArr[121] = -106;
        bArr[122] = -117;
        bArr[123] = -83;
        bArr[124] = -93;
        bArr[125] = 87;
        bArr[126] = -5;
        bArr[127] = -69;
        bArr[128] = -105;
        bArr[129] = -105;
        bArr[130] = -58;
        bArr[131] = -117;
        bArr[132] = -94;
        bArr[133] = 0;
        bArr[134] = 0;
        bArr[135] = 0;
        bArr[136] = 0;
        bArr[137] = 0;
        bArr[138] = 0;
        bArr[139] = 0;
        bArr[140] = 0;
        f196 = bArr;
    }

    public ai(Context context, ao aoVar, aj ajVar, boolean z, String str, q qVar) {
        this.f203 = qVar;
        this.f208 = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static int f229 = 0;

            /* renamed from: ﻛ  reason: contains not printable characters */
            private static char[] f230 = {'A', 'n', 'a', 'l', 'y', 't', 'i', 'c', 's', 'U', 'u', 'g', 'h', ' ', 'e', 'x', 'p', 'o', 'T', 'r', 'b', 'k', 'B', 'C', 'D'};

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static int f231 = 1;

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static char f232 = '\u0005';

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: char[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: java.lang.String} */
            /* JADX WARNING: Failed to insert additional move for type inference */
            /* JADX WARNING: Multi-variable type inference failed */
            /* renamed from: ﾇ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String m440(byte r8, int r9, java.lang.String r10) {
                /*
                    if (r10 == 0) goto L_0x0006
                    char[] r10 = r10.toCharArray()
                L_0x0006:
                    char[] r10 = (char[]) r10
                    java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
                    monitor-enter(r0)
                    char[] r1 = f230     // Catch:{ all -> 0x001e }
                    char r2 = f232     // Catch:{ all -> 0x001e }
                    char[] r3 = new char[r9]     // Catch:{ all -> 0x001e }
                    int r4 = r9 % 2
                    if (r4 == 0) goto L_0x0021
                    int r9 = r9 + -1
                    char r4 = r10[r9]     // Catch:{ all -> 0x001e }
                    int r4 = r4 - r8
                    char r4 = (char) r4     // Catch:{ all -> 0x001e }
                    r3[r9] = r4     // Catch:{ all -> 0x001e }
                    goto L_0x0021
                L_0x001e:
                    r8 = move-exception
                    goto L_0x00e8
                L_0x0021:
                    r4 = 1
                    if (r9 <= r4) goto L_0x00e1
                    r5 = 0
                    com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
                L_0x0027:
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    if (r5 >= r9) goto L_0x00e1
                    char r5 = r10[r5]     // Catch:{ all -> 0x001e }
                    com.ironsource.adqualitysdk.sdk.i.i.f2369 = r5     // Catch:{ all -> 0x001e }
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    int r5 = r5 + r4
                    char r5 = r10[r5]     // Catch:{ all -> 0x001e }
                    com.ironsource.adqualitysdk.sdk.i.i.f2367 = r5     // Catch:{ all -> 0x001e }
                    char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                    char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                    if (r5 != r6) goto L_0x004f
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                    int r6 = r6 - r8
                    char r6 = (char) r6     // Catch:{ all -> 0x001e }
                    r3[r5] = r6     // Catch:{ all -> 0x001e }
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    int r5 = r5 + r4
                    char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                    int r6 = r6 - r8
                    char r6 = (char) r6     // Catch:{ all -> 0x001e }
                    r3[r5] = r6     // Catch:{ all -> 0x001e }
                    goto L_0x00d9
                L_0x004f:
                    char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                    int r5 = r5 / r2
                    com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
                    char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
                    int r5 = r5 % r2
                    com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
                    char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                    int r5 = r5 / r2
                    com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
                    char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
                    int r5 = r5 % r2
                    com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                    if (r5 != r6) goto L_0x0092
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                    int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                    com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                    int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                    com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                    int r5 = r5 * r2
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                    int r5 = r5 + r6
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                    int r6 = r6 * r2
                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                    int r6 = r6 + r7
                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    char r5 = r1[r5]     // Catch:{ all -> 0x001e }
                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                    int r7 = r7 + 1
                    char r5 = r1[r6]     // Catch:{ all -> 0x001e }
                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                    goto L_0x00d9
                L_0x0092:
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                    if (r5 != r6) goto L_0x00c1
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                    int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                    com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                    int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
                    com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                    int r5 = r5 * r2
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                    int r5 = r5 + r6
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                    int r6 = r6 * r2
                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                    int r6 = r6 + r7
                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    char r5 = r1[r5]     // Catch:{ all -> 0x001e }
                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                    int r7 = r7 + 1
                    char r5 = r1[r6]     // Catch:{ all -> 0x001e }
                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                    goto L_0x00d9
                L_0x00c1:
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
                    int r5 = r5 * r2
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
                    int r5 = r5 + r6
                    int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
                    int r6 = r6 * r2
                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
                    int r6 = r6 + r7
                    int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    char r5 = r1[r5]     // Catch:{ all -> 0x001e }
                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                    int r7 = r7 + 1
                    char r5 = r1[r6]     // Catch:{ all -> 0x001e }
                    r3[r7] = r5     // Catch:{ all -> 0x001e }
                L_0x00d9:
                    int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
                    int r5 = r5 + 2
                    com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
                    goto L_0x0027
                L_0x00e1:
                    java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x001e }
                    r8.<init>(r3)     // Catch:{ all -> 0x001e }
                    monitor-exit(r0)     // Catch:{ all -> 0x001e }
                    return r8
                L_0x00e8:
                    monitor-exit(r0)
                    throw r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ai.AnonymousClass2.m440(byte, int, java.lang.String):java.lang.String");
            }

            public final void uncaughtException(Thread thread, Throwable th) {
                f231 = (f229 + 21) % 128;
                kb.m3851(m440((byte) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 67), 10 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), "\u0001\u0002\u0003\u0004\u0000\t\u0007\b¶").intern(), m440((byte) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 3), KeyEvent.keyCodeFromString("") + 18, "\u0006\u0004\f\u0007\u000b\f\n\u0007\u000e\n\u0011\u0005\u000b\u0013\u0006\u0007\u0010\u0002").intern(), m440((byte) (TextUtils.getCapsMode("", 0, 0) + 80), (ViewConfiguration.getScrollBarSize() >> 8) + 9, "\u0013\u000f\u0007\f\n\u0018\u0007\f»").intern(), th);
                ai.this.m426();
                ai.m416(ai.this).uncaughtException(thread, th);
                f229 = (f231 + 51) % 128;
            }
        });
        this.f217 = ajVar;
        this.f204 = context;
        je jeVar = new je(context, m401("鞐?ۇ乤딅ﲣ⑃毠튇ᩣ䇅襹➭潈횥ᶕ䔻賗㬉报꩛ᇰ墏", 18593 - (Process.myTid() >> 22)).intern(), m401("鞗屖1룼泔僧Ҝ쥩뵂愴嗾᧌췰뇆晶⩚Ḩ숂뛺竔⺬፹음", (ViewConfiguration.getScrollBarSize() >> 8) + 52189).intern());
        this.f214 = new ja(m402((ViewConfiguration.getWindowTouchSlop() >> 8) + 358631162, (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) - 150247156, (short) (ImageFormat.getBitsPerPixel(0) + 15), -2 - ((Process.getThreadPriority(0) + 20) >> 6), (byte) (52 - TextUtils.getOffsetBefore("", 0))).intern(), m401("鞁鉛鰓蛑肴謧", 1481 - TextUtils.getOffsetBefore("", 0)).intern(), jeVar);
        int r10 = m409(jeVar);
        this.f215 = new ae(context, aoVar, r10, m403(jeVar), as.m541().m546());
        this.f218 = new iw(context);
        this.f216 = false;
        HandlerThread handlerThread = new HandlerThread(m401("鞧깘㨛烵뛥첸ʀ奯齄픵⇗枯", 14813 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern());
        handlerThread.start();
        this.f210 = new Handler(handlerThread.getLooper());
        this.f206 = new ah(r10);
        this.f209 = !z;
        this.f202 = str;
        m418(true);
        m392();
    }

    /* renamed from: ﬤ  reason: contains not printable characters */
    public static /* synthetic */ List m378(ai aiVar) {
        int i = (f195 + 39) % 128;
        f198 = i;
        List<je.e> list = aiVar.f213;
        f195 = (i + 103) % 128;
        return list;
    }

    /* renamed from: טּ  reason: contains not printable characters */
    private String m379() {
        f195 = (f198 + 57) % 128;
        if (!as.m541().m557()) {
            return m384().m535();
        }
        String r0 = m384().m533();
        int i = f195 + 75;
        f198 = i % 128;
        if (i % 2 == 0) {
            int i2 = 98 / 0;
        }
        return r0;
    }

    /* renamed from: סּ  reason: contains not printable characters */
    public static /* synthetic */ iw m380(ai aiVar) {
        int i = (f195 + 63) % 128;
        f198 = i;
        iw iwVar = aiVar.f218;
        int i2 = i + 83;
        f195 = i2 % 128;
        if (i2 % 2 == 0) {
            return iwVar;
        }
        throw null;
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    public static /* synthetic */ ja m381(ai aiVar) {
        int i = f195;
        f198 = (i + 65) % 128;
        ja jaVar = aiVar.f214;
        f198 = (i + 73) % 128;
        return jaVar;
    }

    /* renamed from: ﭴ  reason: contains not printable characters */
    public static /* synthetic */ ae m383(ai aiVar) {
        int i = (f195 + 29) % 128;
        f198 = i;
        ae aeVar = aiVar.f215;
        int i2 = i + 29;
        f195 = i2 % 128;
        if (i2 % 2 == 0) {
            return aeVar;
        }
        throw null;
    }

    /* renamed from: ﭸ  reason: contains not printable characters */
    public static /* synthetic */ int m385(ai aiVar) {
        int i = f195 + 33;
        f198 = i % 128;
        if (i % 2 != 0) {
            int r2 = aiVar.m387();
            int i2 = f198 + 1;
            f195 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 92 / 0;
            }
            return r2;
        }
        aiVar.m387();
        throw null;
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    public static /* synthetic */ String m388(ai aiVar) {
        int i = f198 + 41;
        f195 = i % 128;
        if (i % 2 == 0) {
            String r2 = aiVar.m379();
            f195 = (f198 + 5) % 128;
            return r2;
        }
        aiVar.m379();
        throw null;
    }

    /* renamed from: ﮌ  reason: contains not printable characters */
    public static /* synthetic */ aj m389(ai aiVar) {
        int i = f198;
        f195 = (i + 59) % 128;
        aj ajVar = aiVar.f217;
        int i2 = i + 23;
        f195 = i2 % 128;
        if (i2 % 2 == 0) {
            return ajVar;
        }
        throw null;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public static /* synthetic */ Handler m391(ai aiVar) {
        int i = f198;
        f195 = (i + 63) % 128;
        Handler handler = aiVar.f210;
        f195 = (i + 71) % 128;
        return handler;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public static /* synthetic */ void m394(ai aiVar) {
        int i = f198 + 67;
        f195 = i % 128;
        int i2 = i % 2;
        aiVar.m395();
        if (i2 == 0) {
            f195 = (f198 + 119) % 128;
            return;
        }
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static /* synthetic */ void m396(ai aiVar) {
        int i = f195 + 35;
        f198 = i % 128;
        if (i % 2 == 0) {
            aiVar.m408(false);
        } else {
            aiVar.m408(true);
        }
        int i2 = f198 + 11;
        f195 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 81 / 0;
        }
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public static /* synthetic */ void m398(ai aiVar) {
        int i = f195 + 91;
        f198 = i % 128;
        int i2 = i % 2;
        aiVar.m382();
        if (i2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public static /* synthetic */ void m399(ai aiVar) {
        int i = f198 + 7;
        f195 = i % 128;
        int i2 = i % 2;
        aiVar.m414(false);
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ q m400(ai aiVar) {
        int i = f195 + 119;
        f198 = i % 128;
        int i2 = i % 2;
        q qVar = aiVar.f203;
        if (i2 != 0) {
            return qVar;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ void m404(ai aiVar) {
        f198 = (f195 + 17) % 128;
        aiVar.m393();
        f198 = (f195 + 61) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ ah m410(ai aiVar) {
        int i = f195;
        f198 = (i + 79) % 128;
        ah ahVar = aiVar.f206;
        int i2 = i + 55;
        f198 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 33 / 0;
        }
        return ahVar;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ Thread.UncaughtExceptionHandler m416(ai aiVar) {
        int i = f198 + 61;
        int i2 = i % 128;
        f195 = i2;
        int i3 = i % 2;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = aiVar.f208;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        f198 = (i2 + 3) % 128;
        return uncaughtExceptionHandler;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ void m419(ai aiVar) {
        f195 = (f198 + 89) % 128;
        aiVar.m418(false);
        f198 = (f195 + 17) % 128;
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    private synchronized void m382() {
        try {
            if (m386()) {
                f198 = (f195 + 109) % 128;
                if (!TextUtils.isEmpty(this.f215.m3754().m514())) {
                    if (!m390()) {
                        m414(true);
                        n.m3970(m401("鞥?ß璏뤩冃蘼쫿", 19374 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1))).intern(), m402(358631271 - (ViewConfiguration.getDoubleTapTimeout() >> 16), View.resolveSize(0, 0) - 150247144, (short) (-41 - (ViewConfiguration.getEdgeSlop() >> 16)), 15 - (ViewConfiguration.getLongPressTimeout() >> 16), (byte) (107 - Color.argb(0, 0, 0, 0))).intern());
                        this.f214.m3557(m384().m540(), (ja.d) new Object() {
                            /* renamed from: ﻐ  reason: contains not printable characters */
                            public final void m441(List<jd> list) {
                                if (list != null) {
                                    try {
                                        if (!list.isEmpty()) {
                                            PriorityQueue priorityQueue = new PriorityQueue();
                                            for (jd afVar : list) {
                                                priorityQueue.add(new af(afVar));
                                            }
                                            ArrayList arrayList = new ArrayList();
                                            for (af afVar2 = (af) priorityQueue.poll(); afVar2 != null; afVar2 = (af) priorityQueue.poll()) {
                                                if (ai.m423(ai.this, afVar2)) {
                                                    if (TextUtils.isEmpty(afVar2.m360())) {
                                                        afVar2.m359(ai.m383(ai.this).m3754().m514());
                                                    }
                                                    arrayList.add(afVar2);
                                                } else {
                                                    ai.m381(ai.this).m3560(afVar2.m357());
                                                }
                                            }
                                            if (!arrayList.isEmpty()) {
                                                ai.m405(ai.this, (List) arrayList, (iy) this);
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Exception unused) {
                                        ai.m399(ai.this);
                                        return;
                                    }
                                }
                                ai.m399(ai.this);
                            }

                            /* renamed from: ﻛ  reason: contains not printable characters */
                            public final void m442(iu iuVar) {
                                ai.m399(ai.this);
                                ai.m419(ai.this);
                            }

                            /* renamed from: ﻛ  reason: contains not printable characters */
                            public final void m443(iu iuVar, String str) {
                                ai.m399(ai.this);
                            }
                        });
                        f195 = (f198 + 5) % 128;
                    }
                }
            }
            f198 = (f195 + 21) % 128;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: ﭴ  reason: contains not printable characters */
    private synchronized ar m384() {
        int i = f195 + 31;
        f198 = i % 128;
        if (i % 2 != 0) {
        } else {
            as.m541().m555();
            throw null;
        }
        return as.m541().m555();
    }

    /* renamed from: ﭸ  reason: contains not printable characters */
    private synchronized boolean m386() {
        boolean z;
        try {
            int i = f195 + 99;
            int i2 = i % 128;
            f198 = i2;
            if (i % 2 == 0) {
                z = this.f216;
                int i3 = 41 / 0;
            } else {
                z = this.f216;
            }
            f195 = (i2 + 83) % 128;
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    private int m387() {
        int i = f195 + 55;
        f198 = i % 128;
        if (i % 2 == 0) {
            int i2 = 28 / 0;
            if (m384() == null) {
                return 100;
            }
        } else if (m384() == null) {
            return 100;
        }
        if (as.m541().m557()) {
            return 100;
        }
        int i3 = f198 + 107;
        f195 = i3 % 128;
        if (i3 % 2 == 0) {
            return m384().m539();
        }
        m384().m539();
        throw null;
    }

    /* renamed from: ﮌ  reason: contains not printable characters */
    private synchronized boolean m390() {
        int i = f195 + 15;
        f198 = i % 128;
        if (i % 2 != 0) {
        } else {
            throw null;
        }
        return this.f212;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private void m392() {
        this.f207 = new ir() {
            /* renamed from: ｋ  reason: contains not printable characters */
            public final void m435() {
                ai.m404(ai.this);
            }
        };
        this.f218.m3493().m3537(this.f207);
        this.f205 = new jm(new jo() {

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static int f269 = 0;

            /* renamed from: ﻛ  reason: contains not printable characters */
            private static long f270 = 799436707019204526L;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static int f271 = 1;

            /* renamed from: ﻐ  reason: contains not printable characters */
            public static /* synthetic */ JSONObject m457(Activity activity) {
                int i = f271 + 23;
                f269 = i % 128;
                if (i % 2 == 0) {
                    return m458(activity);
                }
                m458(activity);
                throw null;
            }

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static JSONObject m458(Activity activity) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(m456("彋屖덹፾笀뺍ﴏ䐽", -1 - ImageFormat.getBitsPerPixel(0)).intern(), activity.getClass().getName());
                    f271 = (f269 + 111) % 128;
                } catch (JSONException unused) {
                    n.m3961(m456("韵鞴ȣ蕋ꗣࢄ쩶ऴ␋橃￢꫶", 1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1))).intern(), m456("鱁鰄䫺忍獫უʋꭠﺖᆨ萎ꅕࡑ鱁뀓䁉溑㬄坈쿞?薠ⱀ硹铍⑼늽", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1).intern());
                }
                return jSONObject;
            }

            /* renamed from: ﻛ  reason: contains not printable characters */
            public final void m459(final Activity activity) {
                s.m4065(new it() {

                    /* renamed from: ﱟ  reason: contains not printable characters */
                    private static char f278 = 'ꀔ';

                    /* renamed from: ﱡ  reason: contains not printable characters */
                    private static int f279 = 1;

                    /* renamed from: ﻏ  reason: contains not printable characters */
                    private static int f280 = 0;

                    /* renamed from: ﻐ  reason: contains not printable characters */
                    private static char f281 = 'ন';

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private static char f282 = '姟';

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private static char f283 = '';

                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
                    /* JADX WARNING: Failed to insert additional move for type inference */
                    /* JADX WARNING: Multi-variable type inference failed */
                    /* renamed from: ｋ  reason: contains not printable characters */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    private static java.lang.String m463(java.lang.String r12, int r13) {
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
                            char r11 = f283     // Catch:{ all -> 0x005b }
                            int r10 = r10 + r11
                            r9 = r9 ^ r10
                            int r10 = r8 >>> 5
                            char r11 = f278     // Catch:{ all -> 0x005b }
                            int r10 = r10 + r11
                            r9 = r9 ^ r10
                            int r7 = r7 - r9
                            char r7 = (char) r7     // Catch:{ all -> 0x005b }
                            r3[r5] = r7     // Catch:{ all -> 0x005b }
                            int r9 = r7 + r4
                            int r10 = r7 << 4
                            char r11 = f282     // Catch:{ all -> 0x005b }
                            int r10 = r10 + r11
                            r9 = r9 ^ r10
                            int r7 = r7 >>> 5
                            char r10 = f281     // Catch:{ all -> 0x005b }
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
                        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ai.AnonymousClass7.AnonymousClass4.m463(java.lang.String, int):java.lang.String");
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m464() {
                        f280 = (f279 + 95) % 128;
                        ai.m400(ai.this).onEvent(m463("১⤆췧澙鳛ᝦ涗꛺?", 10 - View.resolveSize(0, 0)).intern());
                        ai.this.m432(m463("১⤆췧澙鳛ᝦ涗꛺?", TextUtils.getTrimmedLength("") + 10).intern(), AnonymousClass7.m457(activity));
                        int i = f279 + 43;
                        f280 = i % 128;
                        if (i % 2 != 0) {
                            throw null;
                        }
                    }
                });
                f271 = (f269 + 29) % 128;
            }

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m460(final Activity activity) {
                s.m4065(new it() {

                    /* renamed from: ﻛ  reason: contains not printable characters */
                    private static int f273 = 0;

                    /* renamed from: ﾇ  reason: contains not printable characters */
                    private static int f274 = 1;

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    private static int f275 = 138;

                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: char[]} */
                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: java.lang.String} */
                    /* JADX WARNING: Failed to insert additional move for type inference */
                    /* JADX WARNING: Multi-variable type inference failed */
                    /* renamed from: ｋ  reason: contains not printable characters */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    private static java.lang.String m461(java.lang.String r6, boolean r7, int r8, int r9, int r10) {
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
                            int r4 = r4 + r9
                            char r4 = (char) r4     // Catch:{ all -> 0x002f }
                            r1[r3] = r4     // Catch:{ all -> 0x002f }
                            int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                            char r4 = r1[r3]     // Catch:{ all -> 0x002f }
                            int r5 = f275     // Catch:{ all -> 0x002f }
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
                            int r9 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
                            int r10 = r8 - r9
                            java.lang.System.arraycopy(r6, r2, r1, r10, r9)     // Catch:{ all -> 0x002f }
                            int r9 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
                            int r10 = r8 - r9
                            java.lang.System.arraycopy(r6, r9, r1, r2, r10)     // Catch:{ all -> 0x002f }
                        L_0x0048:
                            if (r7 == 0) goto L_0x0060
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
                        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ai.AnonymousClass7.AnonymousClass1.m461(java.lang.String, boolean, int, int, int):java.lang.String");
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m462() {
                        f274 = (f273 + 79) % 128;
                        ai.m400(ai.this).onEvent(m461("\b￴\u0007￺\b\t\u0004\u0007￺￹￻\u0004￸\n", false, 14 - ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 244, View.resolveSize(0, 0) + 10).intern());
                        ai.this.m432(m461("\b￴\u0007￺\b\t\u0004\u0007￺￹￻\u0004￸\n", false, 14 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 245, TextUtils.getOffsetAfter("", 0) + 10).intern(), AnonymousClass7.m457(activity));
                        f273 = (f274 + 21) % 128;
                    }
                });
                f271 = (f269 + 63) % 128;
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
            /* JADX WARNING: Failed to insert additional move for type inference */
            /* JADX WARNING: Multi-variable type inference failed */
            /* renamed from: ﻐ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String m456(java.lang.String r9, int r10) {
                /*
                    if (r9 == 0) goto L_0x0006
                    char[] r9 = r9.toCharArray()
                L_0x0006:
                    char[] r9 = (char[]) r9
                    java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
                    monitor-enter(r0)
                    long r1 = f270     // Catch:{ all -> 0x0034 }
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
                    long r7 = f270     // Catch:{ all -> 0x0034 }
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
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ai.AnonymousClass7.m456(java.lang.String, int):java.lang.String");
            }
        });
        ji.m3669().m3672(new jf() {
            /* renamed from: ﻛ  reason: contains not printable characters */
            public final void m465(Activity activity) {
                ai.m394(ai.this);
            }

            /* renamed from: ｋ  reason: contains not printable characters */
            public final void m466(Activity activity) {
                ai.this.m426();
            }
        });
        as.m541().m569((at) new at() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m439() {
                ai.m396(ai.this);
            }
        });
        int i = f198 + 105;
        f195 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    private void m393() {
        int i = f198 + 43;
        f195 = i % 128;
        m418(i % 2 != 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0013, code lost:
        if (r3.f209 != true) goto L_0x0025;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0018, code lost:
        if (r3.f209 != false) goto L_0x001a;
     */
    /* renamed from: ﱡ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void m395() {
        /*
            r3 = this;
            int r0 = f195
            int r0 = r0 + 75
            int r1 = r0 % 128
            f198 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L_0x0016
            boolean r0 = r3.f209
            r2 = 38
            int r2 = r2 / r1
            r2 = 1
            if (r0 == r2) goto L_0x001a
            goto L_0x0025
        L_0x0016:
            boolean r0 = r3.f209
            if (r0 == 0) goto L_0x0025
        L_0x001a:
            r3.m431()
            int r0 = f198
            int r0 = r0 + 97
            int r0 = r0 % 128
            f195 = r0
        L_0x0025:
            r3.f209 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ai.m395():void");
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    private void m397() {
        f198 = (f195 + 27) % 128;
        if (this.f207 != null) {
            this.f218.m3493().m3540(this.f207);
        }
        this.f205.m3721();
        this.f205 = null;
        f198 = (f195 + 79) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ void m405(ai aiVar, List list, iy iyVar) {
        int i = f198 + 105;
        f195 = i % 128;
        int i2 = i % 2;
        aiVar.m420((List<af>) list, iyVar);
        if (i2 != 0) {
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ void m412(ai aiVar, JSONObject jSONObject, it itVar) {
        int i = f195 + 17;
        f198 = i % 128;
        int i2 = i % 2;
        aiVar.m407(jSONObject, itVar);
        if (i2 == 0) {
            int i3 = 5 / 0;
        }
        f195 = (f198 + 17) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ boolean m423(ai aiVar, af afVar) {
        f198 = (f195 + 23) % 128;
        boolean r1 = aiVar.m422(afVar);
        f198 = (f195 + 71) % 128;
        return r1;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public final String m424() {
        String r0 = m403(new je(this.f204, m401("鞐?ۇ乤딅ﲣ⑃毠튇ᩣ䇅襹➭潈횥ᶕ䔻賗㬉报꩛ᇰ墏", 18592 - TextUtils.indexOf("", '0', 0)).intern(), m401("鞗屖1룼泔僧Ҝ쥩뵂愴嗾᧌췰뇆晶⩚Ḩ숂뛺竔⺬፹음", 52189 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern()));
        f198 = (f195 + 119) % 128;
        return r0;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m425() {
        synchronized (this) {
            try {
                Handler handler = this.f210;
                if (handler != null) {
                    handler.removeCallbacksAndMessages((Object) null);
                }
                m418(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m431() {
        s.m4065(new it() {

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static int[] f265 = {1474598743, 1914610265, 1634236885, 1574818424, 947208223, -2080604357, 1174119990, 1367281495, -641165346, 157301556, -1596801094, 101247352, -1717506258, 1114522566, -839232188, -1927796726, -473849871, -272674303};

            /* renamed from: ｋ  reason: contains not printable characters */
            private static int f266 = 0;

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static int f267 = 1;

            /* renamed from: ﻐ  reason: contains not printable characters */
            private static String m454(int[] iArr, int i) {
                String str;
                synchronized (d.f1608) {
                    try {
                        char[] cArr = new char[4];
                        char[] cArr2 = new char[(iArr.length << 1)];
                        int[] iArr2 = (int[]) f265.clone();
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

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m455() {
                ai.m400(ai.this).onEvent(m454(new int[]{-1125590518, 1805723236, 460382547, 1536734548, -769832624, 1604549817, 778288372, 1590502897}, 13 - ((Process.getThreadPriority(0) + 20) >> 6)).intern());
                ai.this.m432(m454(new int[]{-1125590518, 1805723236, 460382547, 1536734548, -769832624, 1604549817, 778288372, 1590502897}, Color.red(0) + 13).intern(), new JSONObject());
                f266 = (f267 + 65) % 128;
            }
        });
        f198 = (f195 + 5) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private synchronized void m408(boolean z) {
        try {
            int i = f198 + 19;
            f195 = i % 128;
            if (i % 2 != 0) {
                this.f216 = true;
                m418(false);
            } else {
                this.f216 = true;
                m418(true);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ boolean m415(ai aiVar, int i) {
        f198 = (f195 + 9) % 128;
        boolean r1 = aiVar.m421(i);
        f198 = (f195 + 1) % 128;
        return r1;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m432(String str, JSONObject jSONObject) {
        int i = f198 + 101;
        f195 = i % 128;
        int i2 = i % 2;
        m406(str, jSONObject, (JSONObject) null);
        if (i2 != 0) {
            int i3 = 42 / 0;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m433() {
        s.m4065(new it() {

            /* renamed from: ﻛ  reason: contains not printable characters */
            private static int f261 = 0;

            /* renamed from: ﾇ  reason: contains not printable characters */
            private static int f262 = 1;

            /* renamed from: ﾒ  reason: contains not printable characters */
            private static long f263 = -452148896423034100L;

            /* renamed from: ﾒ  reason: contains not printable characters */
            public final void m453() {
                ai.m400(ai.this).onEvent(m452("瞑ᮗ知?졐燐丗낹範퓘婫곥澔삕噌", (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) - 1).intern());
                ai.this.m432(m452("瞑ᮗ知?졐燐丗낹範퓘婫곥澔삕噌", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))).intern(), new JSONObject());
                f261 = (f262 + 85) % 128;
            }

            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
            /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
            /* JADX WARNING: Failed to insert additional move for type inference */
            /* JADX WARNING: Multi-variable type inference failed */
            /* renamed from: ﾒ  reason: contains not printable characters */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.lang.String m452(java.lang.String r9, int r10) {
                /*
                    if (r9 == 0) goto L_0x0006
                    char[] r9 = r9.toCharArray()
                L_0x0006:
                    char[] r9 = (char[]) r9
                    java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
                    monitor-enter(r0)
                    long r1 = f263     // Catch:{ all -> 0x0034 }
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
                    long r7 = f263     // Catch:{ all -> 0x0034 }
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
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ai.AnonymousClass5.m452(java.lang.String, int):java.lang.String");
            }
        });
        f198 = (f195 + 67) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private synchronized void m418(final boolean z) {
        this.f214.m3558((ja.e) new ja.e() {
            /* renamed from: ﾇ  reason: contains not printable characters */
            public final void m436(int i) {
                ai.m391(ai.this).removeCallbacksAndMessages((Object) null);
                ai.m391(ai.this).postDelayed(new it() {

                    /* renamed from: ﻛ  reason: contains not printable characters */
                    private static int f224 = 0;

                    /* renamed from: ｋ  reason: contains not printable characters */
                    private static long f225 = 3457255484627974385L;

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    private static int f226 = 1;

                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: char[]} */
                    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
                    /* JADX WARNING: Failed to insert additional move for type inference */
                    /* JADX WARNING: Multi-variable type inference failed */
                    /* renamed from: ﾇ  reason: contains not printable characters */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    private static java.lang.String m437(java.lang.String r9, int r10) {
                        /*
                            if (r9 == 0) goto L_0x0006
                            char[] r9 = r9.toCharArray()
                        L_0x0006:
                            char[] r9 = (char[]) r9
                            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.f.f1977
                            monitor-enter(r0)
                            long r1 = f225     // Catch:{ all -> 0x0034 }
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
                            long r7 = f225     // Catch:{ all -> 0x0034 }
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
                        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ai.AnonymousClass13.AnonymousClass3.m437(java.lang.String, int):java.lang.String");
                    }

                    /* renamed from: ﾒ  reason: contains not printable characters */
                    public final void m438() {
                        int i = f226 + 93;
                        f224 = i % 128;
                        if (i % 2 == 0) {
                            try {
                                ai.m398(ai.this);
                                f224 = (f226 + 33) % 128;
                            } catch (Throwable th) {
                                n.m3973(m437("혜홝뉬ゔ쫳섗⧟䍠㖡防ᓘ末ᇧ", (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))).intern(), m437("惴悱翴偍ݷꇝʀ格荂寢琈䱲꜒䝪ᣞサ쯟⍪㲖ᓩ༘⅛﬐ሀ씙?㘁죞쎊嫋둒趆", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1).intern(), th);
                                ai.m399(ai.this);
                            }
                        } else {
                            ai.m398(ai.this);
                            throw null;
                        }
                    }
                }, (ai.m415(ai.this, i) || z) ? 0 : (long) ai.m385(ai.this));
            }
        });
        f195 = (f198 + 71) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private boolean m421(int i) {
        int i2 = f195 + 13;
        f198 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 87 / 0;
            if (i >= m384().m540()) {
                return true;
            }
        } else if (i >= m384().m540()) {
            return true;
        }
        f198 = (f195 + 119) % 128;
        return false;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final synchronized void m429() {
        try {
            this.f216 = false;
            Handler handler = this.f210;
            if (handler != null) {
                int i = f195 + 31;
                f198 = i % 128;
                if (i % 2 != 0) {
                    handler.removeCallbacksAndMessages((Object) null);
                } else {
                    handler.removeCallbacksAndMessages((Object) null);
                    throw null;
                }
            }
            this.f218.m3492();
            m397();
            int i2 = f198 + 51;
            f195 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 63 / 0;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private void m417(JSONObject jSONObject) {
        f198 = (f195 + 11) % 128;
        Iterator<String> it2 = m384().m537().iterator();
        while (it2.hasNext()) {
            int i = f198 + 73;
            f195 = i % 128;
            if (i % 2 == 0) {
                jSONObject.remove(it2.next());
            } else {
                jSONObject.remove(it2.next());
                throw null;
            }
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private boolean m422(af afVar) {
        f198 = (f195 + 85) % 128;
        boolean r3 = as.m541().m565(afVar.m356(), this.f202);
        f195 = (f198 + 101) % 128;
        return r3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x003c, code lost:
        if (r6.has(m401("鞀绵", 2082 >>> android.view.KeyEvent.getDeadChar(1, 1)).intern()) == false) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x005b, code lost:
        if (r6.has(m401("鞀绵", android.view.KeyEvent.getDeadChar(0, 0) + 29873).intern()) == false) goto L_0x005d;
     */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void m420(final java.util.List<com.ironsource.adqualitysdk.sdk.i.af> r10, final com.ironsource.adqualitysdk.sdk.i.iy r11) {
        /*
            r9 = this;
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            java.util.Iterator r1 = r10.iterator()
        L_0x0009:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0094
            int r2 = f198
            int r2 = r2 + 57
            int r3 = r2 % 128
            f195 = r3
            int r2 = r2 % 2
            r3 = 1
            java.lang.String r4 = "鞀绵"
            r5 = 0
            if (r2 == 0) goto L_0x003f
            java.lang.Object r2 = r1.next()
            com.ironsource.adqualitysdk.sdk.i.af r2 = (com.ironsource.adqualitysdk.sdk.i.af) r2
            org.json.JSONObject r6 = r2.m355()
            r7 = 2082(0x822, float:2.918E-42)
            int r8 = android.view.KeyEvent.getDeadChar(r3, r3)
            int r7 = r7 >>> r8
            java.lang.String r7 = m401(r4, r7)
            java.lang.String r7 = r7.intern()
            boolean r7 = r6.has(r7)
            if (r7 != 0) goto L_0x0074
            goto L_0x005d
        L_0x003f:
            java.lang.Object r2 = r1.next()
            com.ironsource.adqualitysdk.sdk.i.af r2 = (com.ironsource.adqualitysdk.sdk.i.af) r2
            org.json.JSONObject r6 = r2.m355()
            int r7 = android.view.KeyEvent.getDeadChar(r5, r5)
            int r7 = r7 + 29873
            java.lang.String r7 = m401(r4, r7)
            java.lang.String r7 = r7.intern()
            boolean r7 = r6.has(r7)
            if (r7 != 0) goto L_0x0074
        L_0x005d:
            int r5 = android.view.View.combineMeasuredStates(r5, r5)     // Catch:{ JSONException -> 0x0074 }
            int r5 = r5 + 29873
            java.lang.String r4 = m401(r4, r5)     // Catch:{ JSONException -> 0x0074 }
            java.lang.String r4 = r4.intern()     // Catch:{ JSONException -> 0x0074 }
            java.lang.String r5 = com.ironsource.adqualitysdk.sdk.i.ik.f2487     // Catch:{ JSONException -> 0x0074 }
            long r7 = r6.optLong(r5)     // Catch:{ JSONException -> 0x0074 }
            r6.put(r4, r7)     // Catch:{ JSONException -> 0x0074 }
        L_0x0074:
            com.ironsource.adqualitysdk.sdk.i.ah r4 = r9.f206
            boolean r4 = r4.m375((org.json.JSONObject) r6)
            if (r4 == r3) goto L_0x007d
            goto L_0x008f
        L_0x007d:
            int r3 = f195
            int r3 = r3 + 7
            int r3 = r3 % 128
            f198 = r3
            com.ironsource.adqualitysdk.sdk.i.ja r3 = r9.f214
            com.ironsource.adqualitysdk.sdk.i.jd r2 = r2.m357()
            r4 = 0
            r3.m3559(r2, r4)
        L_0x008f:
            r0.put(r6)
            goto L_0x0009
        L_0x0094:
            com.ironsource.adqualitysdk.sdk.i.ae r1 = r9.f215
            com.ironsource.adqualitysdk.sdk.i.iw r2 = r9.f218
            com.ironsource.adqualitysdk.sdk.i.iz r2 = r2.m3493()
            boolean r2 = r2.m3541()
            com.ironsource.adqualitysdk.sdk.i.ai$4 r3 = new com.ironsource.adqualitysdk.sdk.i.ai$4
            r3.<init>(r0, r10, r11)
            r1.m340((org.json.JSONArray) r0, (boolean) r2, (com.ironsource.adqualitysdk.sdk.i.ae.b) r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ai.m420(java.util.List, com.ironsource.adqualitysdk.sdk.i.iy):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m401(java.lang.String r6, int r7) {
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
            long r4 = f199     // Catch:{ all -> 0x002d }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ai.m401(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final synchronized void m427(ag agVar) {
        int i = f195 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f198 = i % 128;
        if (i % 2 != 0) {
            this.f211.add(agVar);
            f198 = (f195 + 35) % 128;
        } else {
            this.f211.add(agVar);
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m426() {
        f198 = (f195 + 13) % 128;
        try {
            this.f209 = true;
            m433();
            m425();
            int i = f195 + 101;
            f198 = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        } catch (Exception e) {
            kb.m3855(m401("鞥?ß璏뤩冃蘼쫿", 19373 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), m402((ViewConfiguration.getKeyRepeatDelay() >> 16) + 358631169, View.MeasureSpec.makeMeasureSpec(0, 0) - 150247158, (short) (-128 - (ViewConfiguration.getEdgeSlop() >> 16)), 15 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), (byte) (Gravity.getAbsoluteGravity(0, 0) + 91)).intern(), (Throwable) e, false);
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final synchronized void m430(je.e eVar) {
        f195 = (f198 + 75) % 128;
        this.f213.add(eVar);
        f195 = (f198 + 51) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static JSONObject m411(String str, String str2, String str3, String str4, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(m401("鞁̣뻺⦚앗", (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)) + 38068).intern(), str);
            jSONObject2.put(m401("鞁㨷쳋齴ℇ", 44449 - TextUtils.indexOf("", "", 0, 0)).intern(), str2);
            jSONObject2.put(m401("鞁쇧㭥铘칄➴", 22129 - View.MeasureSpec.getSize(0)).intern(), str3);
            if (!TextUtils.isEmpty(str4)) {
                f195 = (f198 + 103) % 128;
                jSONObject2.put(m402((ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 358631193, -150247126 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (short) (-106 - ExpandableListView.getPackedPositionGroup(0)), TextUtils.indexOf("", '0') - 4, (byte) (105 - ExpandableListView.getPackedPositionChild(0))).intern(), str4);
                f198 = (f195 + 77) % 128;
            }
            if (jSONObject != null) {
                f198 = (f195 + 45) % 128;
                kc.m3862(jSONObject2, jSONObject);
                f198 = (f195 + 103) % 128;
            }
        } catch (JSONException e) {
            n.m3958(m401("鞥?ß璏뤩冃蘼쫿", (ViewConfiguration.getWindowTouchSlop() >> 8) + 19373).intern(), m401("鞡⛯菠割뽓䷏᱈꫌礰㞰왨钤⌈耛废뱲䫵᥺ퟱ晚㓛썐", 45433 - TextUtils.getOffsetBefore("", 0)).intern(), e);
        }
        f198 = (f195 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return jSONObject2;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m406(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        f198 = (f195 + 89) % 128;
        m428(str, jSONObject, jSONObject2, (it) null);
        f195 = (f198 + 117) % 128;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final void m428(String str, JSONObject jSONObject, JSONObject jSONObject2, it itVar) {
        String str2 = str;
        String intern = m401("鞥?ß璏뤩冃蘼쫿", 19373 - View.MeasureSpec.getMode(0)).intern();
        StringBuilder sb = new StringBuilder();
        sb.append(m402(TextUtils.indexOf("", '0', 0, 0) + 358631199, (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1)) - 150247144, (short) (ExpandableListView.getPackedPositionGroup(0) + 112), 13 - (SystemClock.currentThreadTimeMillis() > -1 ? 1 : (SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), (byte) (TextUtils.indexOf("", '0', 0) - 89)).intern());
        sb.append(str2);
        sb.append(m401("韄渧擘筿﹏焸矗쫣乱셛䐤쟰媎", ExpandableListView.getPackedPositionType(0) + 31957).intern());
        n.m3971(intern, sb.toString(), (Object) jSONObject);
        try {
            if (m384().m536().contains(str2)) {
                String intern2 = m401("鞥?ß璏뤩冃蘼쫿", 19373 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m401("鞪歠湆愅搻朖稈緭烕珉皭䧝䲅䁽䍛䙏夠屟引勼嗌⣋⯶⺗↍╺㡟㬗㹰", View.resolveSizeAndState(0, 0, 0) + 64747).intern());
                sb2.append(str2);
                sb2.append(m402(358631219 - View.getDefaultSize(0, 0), -150247196 - ((byte) KeyEvent.getModifierMetaStateMask()), (short) (-49 - Color.red(0)), 11 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (byte) (-6 - MotionEvent.axisFromString(""))).intern());
                n.m3970(intern2, sb2.toString());
                return;
            }
            String intern3 = m401("鞥?ß璏뤩冃蘼쫿", (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 19372).intern();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m401("鞰⤛갪涾⽂ꉋ揣┱ꞎ礖㪩ﱲ뷂罂ボ돧瓀㘂褻䪴ఁ췘轚䃥ɸ썘蓗", 48781 - KeyEvent.keyCodeFromString("")).intern());
            sb3.append(str2);
            n.m3970(intern3, sb3.toString());
            final it itVar2 = itVar;
            this.f215.m341(str, jSONObject, jSONObject2, this.f218.m3493().m3541(), new ae.b() {
                public void onEventGenerated(JSONObject jSONObject) {
                    ai.m410(ai.this).m375(jSONObject);
                    ai.m412(ai.this, jSONObject, new it() {

                        /* renamed from: ﱡ  reason: contains not printable characters */
                        private static int f289 = 1;

                        /* renamed from: ﻏ  reason: contains not printable characters */
                        private static int f290 = 0;

                        /* renamed from: ﻐ  reason: contains not printable characters */
                        private static boolean f291 = true;

                        /* renamed from: ﻛ  reason: contains not printable characters */
                        private static int f292 = 229;

                        /* renamed from: ｋ  reason: contains not printable characters */
                        private static char[] f293 = {294, 339, 326, 337, 350, 345, 334, 328, 344, 298, 343, 340, 261, 330, 329, 347, 287, 296, 338, 341};

                        /* renamed from: ﾇ  reason: contains not printable characters */
                        private static boolean f294 = true;

                        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
                        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: java.lang.String} */
                        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: char[]} */
                        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte[]} */
                        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v8, resolved type: java.lang.String} */
                        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v9, resolved type: java.lang.String} */
                        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
                        /* JADX WARNING: Failed to insert additional move for type inference */
                        /* JADX WARNING: Multi-variable type inference failed */
                        /* renamed from: ﻐ  reason: contains not printable characters */
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        private static java.lang.String m467(int r5, int[] r6, java.lang.String r7, java.lang.String r8) {
                            /*
                                if (r8 == 0) goto L_0x0008
                                java.lang.String r0 = "ISO-8859-1"
                                byte[] r8 = r8.getBytes(r0)
                            L_0x0008:
                                byte[] r8 = (byte[]) r8
                                if (r7 == 0) goto L_0x0010
                                char[] r7 = r7.toCharArray()
                            L_0x0010:
                                char[] r7 = (char[]) r7
                                java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.o.f2899
                                monitor-enter(r0)
                                char[] r1 = f293     // Catch:{ all -> 0x0042 }
                                int r2 = f292     // Catch:{ all -> 0x0042 }
                                boolean r3 = f291     // Catch:{ all -> 0x0042 }
                                r4 = 0
                                if (r3 == 0) goto L_0x004b
                                int r6 = r8.length     // Catch:{ all -> 0x0042 }
                                com.ironsource.adqualitysdk.sdk.i.o.f2900 = r6     // Catch:{ all -> 0x0042 }
                                char[] r6 = new char[r6]     // Catch:{ all -> 0x0042 }
                                com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
                            L_0x0025:
                                int r7 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                                int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                                if (r7 >= r3) goto L_0x0044
                                int r7 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                                int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
                                int r3 = r3 + -1
                                int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
                                int r3 = r3 - r4
                                byte r3 = r8[r3]     // Catch:{ all -> 0x0042 }
                                int r3 = r3 + r5
                                char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
                                int r3 = r3 - r2
                                char r3 = (char) r3     // Catch:{ all -> 0x0042 }
                                r6[r7] = r3     // Catch:{ all -> 0x0042 }
                                int r4 = r4 + 1
                                com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
                                goto L_0x0025
                            L_0x0042:
                                r5 = move-exception
                                goto L_0x00a5
                            L_0x0044:
                                java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
                                r5.<init>(r6)     // Catch:{ all -> 0x0042 }
                                monitor-exit(r0)     // Catch:{ all -> 0x0042 }
                                return r5
                            L_0x004b:
                                boolean r8 = f294     // Catch:{ all -> 0x0042 }
                                if (r8 == 0) goto L_0x007a
                                int r6 = r7.length     // Catch:{ all -> 0x0042 }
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
                                char r3 = r7[r3]     // Catch:{ all -> 0x0042 }
                                int r3 = r3 - r5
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
                                int r7 = r6.length     // Catch:{ all -> 0x0042 }
                                com.ironsource.adqualitysdk.sdk.i.o.f2900 = r7     // Catch:{ all -> 0x0042 }
                                char[] r7 = new char[r7]     // Catch:{ all -> 0x0042 }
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
                                int r3 = r3 - r5
                                char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
                                int r3 = r3 - r2
                                char r3 = (char) r3     // Catch:{ all -> 0x0042 }
                                r7[r8] = r3     // Catch:{ all -> 0x0042 }
                                int r4 = r4 + 1
                                com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
                                goto L_0x0081
                            L_0x009e:
                                java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
                                r5.<init>(r7)     // Catch:{ all -> 0x0042 }
                                monitor-exit(r0)     // Catch:{ all -> 0x0042 }
                                return r5
                            L_0x00a5:
                                monitor-exit(r0)
                                throw r5
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ai.AnonymousClass9.AnonymousClass3.m467(int, int[], java.lang.String, java.lang.String):java.lang.String");
                        }

                        /* renamed from: ﾒ  reason: contains not printable characters */
                        public final void m468() {
                            ai.m419(ai.this);
                            it itVar = itVar2;
                            if (itVar != null) {
                                int i = f290 + 13;
                                f289 = i % 128;
                                if (i % 2 == 0) {
                                    try {
                                        itVar.m3467();
                                        int i2 = 57 / 0;
                                        return;
                                    } catch (Exception e) {
                                        Exception exc = e;
                                        kb.m3858(m467(127 - (ViewConfiguration.getPressedStateDuration() >> 16), (int[]) null, (String) null, "").intern(), m467(127 - Gravity.getAbsoluteGravity(0, 0), (int[]) null, (String) null, "").intern(), exc, false, false, true);
                                    }
                                } else {
                                    itVar.m3467();
                                    return;
                                }
                            }
                            f289 = (f290 + 19) % 128;
                        }
                    });
                }
            });
            int i = f195 + 59;
            f198 = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        } catch (Exception e) {
            kb.m3858(m401("鞥?ß璏뤩冃蘼쫿", 19374 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1))).intern(), m402(358631239 - View.MeasureSpec.getMode(0), (ViewConfiguration.getMaximumFlingVelocity() >> 16) - 150247158, (short) (14 - (Process.getElapsedCpuTime() > 0 ? 1 : (Process.getElapsedCpuTime() == 0 ? 0 : -1))), 8 - (ViewConfiguration.getLongPressTimeout() >> 16), (byte) ((ViewConfiguration.getEdgeSlop() >> 16) - 43)).intern(), e, false, false, true);
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m403(je jeVar) {
        f195 = (f198 + 103) % 128;
        String r0 = jeVar.m3622(m402(358631257 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 150247112, (short) ((ViewConfiguration.getPressedStateDuration() >> 16) - 48), (ViewConfiguration.getScrollBarSize() >> 8) + 6, (byte) (-105 - ((byte) KeyEvent.getModifierMetaStateMask()))).intern());
        if (!TextUtils.isEmpty(r0)) {
            return r0;
        }
        f195 = (f198 + 53) % 128;
        String obj = UUID.randomUUID().toString();
        jeVar.m3628(m402(358631255 - TextUtils.indexOf("", '0', 0, 0), -150247112 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (short) (-49 - TextUtils.lastIndexOf("", '0')), 6 - (ViewConfiguration.getEdgeSlop() >> 16), (byte) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + PlaybackException.ERROR_CODE_CONCURRENT_STREAM_LIMIT)).intern(), obj);
        return obj;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int m409(je jeVar) {
        String r0 = jeVar.m3622(m401("鞍ꤳ⯡浳긜ₘ扥ꌁ", (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1)) + 16057).intern());
        int i = 1;
        if (!TextUtils.isEmpty(r0)) {
            int i2 = f195 + 107;
            f198 = i2 % 128;
            i = i2 % 2 == 0 ? Integer.parseInt(r0) : 1 + Integer.parseInt(r0);
        }
        jeVar.m3628(m401("鞍ꤳ⯡浳긜ₘ扥ꌁ", 16057 - TextUtils.getTrimmedLength("")).intern(), String.valueOf(i));
        f195 = (f198 + 119) % 128;
        return i;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m407(JSONObject jSONObject, it itVar) {
        m417(jSONObject);
        af afVar = new af(ja.m3554(jSONObject));
        afVar.m358(m384().m538());
        this.f214.m3559(afVar.m357(), itVar);
        m413(afVar.m355());
        s.m4070(itVar);
        f195 = (f198 + 13) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private synchronized void m414(boolean z) {
        int i = f198 + 31;
        f195 = i % 128;
        if (i % 2 == 0) {
            this.f212 = z;
        } else {
            this.f212 = z;
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private void m413(final JSONObject jSONObject) {
        final ArrayList arrayList;
        if (r.m4008().m4041()) {
            synchronized (this) {
                arrayList = new ArrayList(this.f211);
            }
            s.m4070(new it() {
                /* renamed from: ﾒ  reason: contains not printable characters */
                public final void m434() {
                    for (ag onEventReceived : arrayList) {
                        onEventReceived.onEventReceived(jSONObject);
                    }
                }
            });
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m402(int i, int i2, short s, int i3, byte b2) {
        String obj;
        synchronized (k.f2855) {
            try {
                StringBuilder sb = new StringBuilder();
                int i4 = f200;
                int i5 = i3 + i4;
                int i6 = 0;
                if (i5 == -1) {
                    i6 = 1;
                }
                if (i6 != 0) {
                    byte[] bArr = f196;
                    if (bArr != null) {
                        i5 = (byte) (bArr[f201 + i] + i4);
                    } else {
                        i5 = (short) (f194[f201 + i] + i4);
                    }
                }
                if (i5 > 0) {
                    k.f2858 = ((i + i5) - 2) + f201 + i6;
                    k.f2856 = b2;
                    char c = (char) (i2 + f197);
                    k.f2859 = c;
                    sb.append(c);
                    k.f2857 = k.f2859;
                    k.f2860 = 1;
                    while (k.f2860 < i5) {
                        byte[] bArr2 = f196;
                        if (bArr2 != null) {
                            int i7 = k.f2858;
                            k.f2858 = i7 - 1;
                            k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                        } else {
                            short[] sArr = f194;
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
