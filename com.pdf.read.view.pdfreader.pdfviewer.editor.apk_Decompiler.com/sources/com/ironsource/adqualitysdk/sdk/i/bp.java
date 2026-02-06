package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.five_corp.ad.CreativeType;
import com.five_corp.ad.FiveAdInterface;
import com.five_corp.ad.FiveAdListener;
import com.five_corp.ad.FiveAdLoadListener;
import com.five_corp.ad.FiveAdViewEventListener;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0OO0Ooo.OooOO0O;
import oOOO0O0O.o0OO0Ooo.OyIbF7L6XB;
import oOOO0O0O.o0OO0Ooo.SJowARcXwM;
import oOOO0O0O.o0OO0Ooo.cWbN6pumKk;

public final class bp extends bg {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char[] f939 = {'s', 229, 225, 222, 223, 205, 206, 230, 228, 202, 201, 202, 132, 282, 306, 304, 278, 277, 278, 287, 311, 310, 308, 305, 287, 281, 304, 311, 309, 311, '2', 'm', 'o', 'W', ']', 'j', 'g', 'o', 'p', 'Z', 'U', 'R', 'd', 218, 242, 240, 214, 213, 224, 226, 234, 241, 225, 224, 240, 236, 244, 227, 221, 241, 246, 239, 236, 236, 238, '8', 'q', 'p', 'i', 'a', 'b', 'm', 'o', 'g', 'J', 'M', 'n', 'i', 'n', 'v', 'n', 'o', 'o', 'n', 'k', 'R', 'R', 'R', '7', 'I', 'b', 'G', '#', 'W', 'o', 'm', 'S', 'R', 'V', '[', 'q', 'l', 'k', 'r', 's', 'n', 'n', 'n', 'e', 'f', 'X', ']', 'm', 'i', 'q', '`', 'Z', 'n', 's', 'l', 'i', 'i', 'k', 'w', 238, 233, 213, 219, 236, 228, 232, 216, 207, 230, 228, 231, 233, 214, 219, 229, 223, 225, 218, 216, 205, 206, 232, 234, 210, 215, 230, 228, 228, 131, 274, 288, 292, 273, 265, 280, 281, 287, 272, 266, 290, 288, 262, 261, 265, 270, 292, 287, 286, 287, 278, 277, 279, '2', 'V', '[', 'q', 'l', 'k', 'l', 'c', 'b', 'd', '\\', 'Z', 'd', 'g', 'f', 'l', ']', 'W', 'o', 'm', 'S', 'e', 220, 244, 242, 216, 215, 216, 225, 249, 248, 246, 243, 225, 219, 242, 249, 247, 249, 223, 215, 242, 242, 240, 248, 243, 243, 241, 240, 229, 220, 236, 238, 235, 235, 241};

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f940 = 0;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static long f941 = 8902081363505538107L;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char[] f942 = {30819, 7287, 45093, 21745, 59528, 36198, 21653, 12447, 40133, 30726, 50254, 41368, 3522, 59694, 30042, 53948, 48872, 6714, 3565, 27098, 50581, 8465, 40196, 63680, 21658, 45174, 11273, 35838, 59311, 17269, 48954, 7007, 30421, 53919, 19984, 43555, 449, 32153, 55671, 13592, 37112, 3200, 26739, 50238, 8196, 40920, 64407, 22381, 45829, 11986, 35457, 58976, 16940, 'F', 25682, 51200, 11476, 37037, 62787, 22827, 48627, 8620, 34422, 59964, 20207, 45733, 5788, 31583, 'F', 25682, 51200, 11476, 37037, 62787, 22827, 48627, 8620, 34422, 59964, 20218, 45744, 5782, 31566, 57116, 17361, 42887, 50937, 41709, 3775, 60011, 22034, 13308, 40849, 31563, 59156, 16600, 11412, 34904, 29726, 53298, 36786, 60326, 18420, 41760, 8025, 31415, 54976, 12800, 44616, 2434, 26069, 49455, 15701, 39292, 62639, 20723, 52256, 28381, 2761, 42651, 16975, 65078, 39896, 14250, 54130, 20258, 59644, 33968, 'F', 25682, 51200, 11476, 37037, 62787, 22830, 48626, 8633, 34423, 59906, 20192, 45751, 5771, 31583, 57115, 17365, 42905, 9114, 18308, 60396, 3849, 45891, 54933, 31439, 40495, 631, 42417, 39045, 64700, 20704, 46098, 2174, 28085, 49609, 9499, 47484, 7811, 29379, 54790, 10855, 36473, 58267, 18424, 56124, 16239, 38061, 59620, 33498, 59107, 19135, 44618, 4664, 30700, 56250, 16225, 41729, 1255, 26781, 52288, 12316, 37936, 63969, 23977, 49518, 9523, 36568, 62126, 22084, 47627, 8155, 33689, 59203, 19227, 44823, 4349, 29881, 55415, 'g', 25694, 51202, 11511, 36997, 62801, 22791, 48604, 8636, 34394, 59936, 20221, 45729, 5773, 31580, 57108, 17363, 42894, 3175, 28677, 54476, 14518, 40288, 300, 26085, 51622, 11658, 37468, 62982, 'g', 25694, 51202, 11511, 36997, 62801, 22791, 48604, 8636, 34394, 59936, 20221, 45729, 5773, 31580, 57108, 17363, 42894, 3178, 28680, 54511, 14499, 40311, 291, 26093, 51633, 58720, 33101, 11537, 51684, 30102, 4162, 48148, 22735, 50351, 25417, 3891, 44014, 22450, 62366, 40527, 14855, 42688, 17053, 59769, 38171, 12796, 56752, 30820, 58416, 33022, 11426, 54865, 45672, 7732, 64193, 18099, 9063, 36657, 27626, 63370, 20598, 15377, 39121, 25749, 49317, 44393, 2359, 38377, 29107, 37657, 63284, 23400, 49047, 1001, 26156, 51820, 11963, 45787, 5386, 31056, 56710, 8640, 34288, 59426, 37800, 63365, 23513, 48956, 862, 26265, 51918, 11779, 45685, 5549, 31227, 56614, 8531, 34125, 59538, 19674, 53262, 13406, 40856, 58312};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f943 = 1;

    public bp(String str) {
        super(str);
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public static /* synthetic */ cWbN6pumKk m1370() {
        int i = f943 + 105;
        f940 = i % 128;
        if (i % 2 == 0) {
            return m1373();
        }
        int i2 = 50 / 0;
        return m1373();
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static String m1371(FiveAdInterface fiveAdInterface) {
        int i = f940 + 85;
        f943 = i % 128;
        int i2 = i % 2;
        String adParameter = fiveAdInterface.getAdParameter();
        if (i2 == 0) {
            int i3 = 22 / 0;
        }
        return adParameter;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static String m1372(FiveAdInterface fiveAdInterface) {
        f940 = (f943 + 7) % 128;
        String fiveAdTag = fiveAdInterface.getFiveAdTag();
        int i = f940 + 27;
        f943 = i % 128;
        if (i % 2 == 0) {
            int i2 = 68 / 0;
        }
        return fiveAdTag;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static FiveAdListener m1374(FiveAdInterface fiveAdInterface) {
        f943 = (f940 + 57) % 128;
        FiveAdListener listener = fiveAdInterface.getListener();
        f940 = (f943 + 93) % 128;
        return listener;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static String m1375(FiveAdInterface fiveAdInterface) {
        int i = f940 + 61;
        f943 = i % 128;
        int i2 = i % 2;
        String slotId = fiveAdInterface.getSlotId();
        if (i2 == 0) {
            int i3 = 1 / 0;
        }
        return slotId;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ FiveAdListener m1376(FiveAdInterface fiveAdInterface) {
        int i = f943 + 49;
        f940 = i % 128;
        int i2 = i % 2;
        FiveAdListener r2 = m1374(fiveAdInterface);
        if (i2 != 0) {
            int i3 = 75 / 0;
        }
        int i4 = f943 + 9;
        f940 = i4 % 128;
        if (i4 % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ String m1378(FiveAdInterface fiveAdInterface) {
        int i = f943 + 39;
        f940 = i % 128;
        if (i % 2 == 0) {
            return m1372(fiveAdInterface);
        }
        m1372(fiveAdInterface);
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ String m1380(FiveAdInterface fiveAdInterface) {
        f943 = (f940 + 53) % 128;
        String r3 = m1375(fiveAdInterface);
        int i = f943 + 77;
        f940 = i % 128;
        if (i % 2 != 0) {
            int i2 = 53 / 0;
        }
        return r3;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ CreativeType m1384(FiveAdInterface fiveAdInterface) {
        f940 = (f943 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        CreativeType r1 = m1369(fiveAdInterface);
        f940 = (f943 + 61) % 128;
        return r1;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ String m1388(FiveAdInterface fiveAdInterface) {
        f940 = (f943 + 73) % 128;
        String r1 = m1371(fiveAdInterface);
        f943 = (f940 + 1) % 128;
        return r1;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static CreativeType m1369(FiveAdInterface fiveAdInterface) {
        f943 = (f940 + 99) % 128;
        CreativeType creativeType = fiveAdInterface.getCreativeType();
        int i = f943 + 45;
        f940 = i % 128;
        if (i % 2 == 0) {
            return creativeType;
        }
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static cWbN6pumKk m1373() {
        OooOO0O oooOO0O = OooOO0O.HISPj7KHQ7;
        int i = f943 + 65;
        int i2 = i % 128;
        f940 = i2;
        if (i % 2 == 0) {
            f943 = (i2 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
            return oooOO0O;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ void m1377(FiveAdInterface fiveAdInterface, FiveAdLoadListener fiveAdLoadListener) {
        f940 = (f943 + 85) % 128;
        m1391(fiveAdInterface, fiveAdLoadListener);
        f943 = (f940 + 89) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ String m1382(SJowARcXwM sJowARcXwM) {
        int i = f943 + 37;
        f940 = i % 128;
        int i2 = i % 2;
        String r2 = m1385(sJowARcXwM);
        if (i2 != 0) {
            int i3 = 80 / 0;
        }
        int i4 = f943 + 99;
        f940 = i4 % 128;
        if (i4 % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ void m1387(FiveAdInterface fiveAdInterface, FiveAdViewEventListener fiveAdViewEventListener) {
        int i = f943 + 83;
        f940 = i % 128;
        int i2 = i % 2;
        m1392(fiveAdInterface, fiveAdViewEventListener);
        if (i2 == 0) {
            int i3 = f940 + 73;
            f943 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            return;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ String m1389(OyIbF7L6XB oyIbF7L6XB) {
        int i = f943 + 71;
        f940 = i % 128;
        if (i % 2 == 0) {
            return m1381(oyIbF7L6XB);
        }
        m1381(oyIbF7L6XB);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m1393() {
        HashMap hashMap = new HashMap();
        hashMap.put(m1379(20 - (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getScrollBarSize() >> 8) + 156, (char) (39138 - KeyEvent.normalizeMetaState(0))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1399(List<Object> list, ch chVar) {
                return bp.m1382((SJowARcXwM) list.get(0));
            }
        });
        hashMap.put(m1383(false, new int[]{153, 24, 179, 6}, "\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1401(List<Object> list, ch chVar) {
                return bp.m1380((FiveAdInterface) list.get(0));
            }
        });
        hashMap.put(m1383(false, new int[]{177, 21, 0, 13}, "\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1396(List<Object> list, ch chVar) {
                return bp.m1378((FiveAdInterface) list.get(0));
            }
        });
        hashMap.put(m1379(30 - ((Process.getThreadPriority(0) + 20) >> 6), 176 - (KeyEvent.getMaxKeyCode() >> 16), (char) (33469 - (KeyEvent.getMaxKeyCode() >> 16))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1403(List<Object> list, ch chVar) {
                return bp.m1384((FiveAdInterface) list.get(0));
            }
        });
        hashMap.put(m1379(29 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), TextUtils.indexOf("", "") + 206, (char) TextUtils.indexOf("", "", 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1404(List<Object> list, ch chVar) {
                return bp.m1388((FiveAdInterface) list.get(0));
            }
        });
        hashMap.put(m1379(27 - (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 235, (char) (-1 - TextUtils.indexOf("", '0'))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1405(List<Object> list, ch chVar) {
                return bp.m1376((FiveAdInterface) list.get(0));
            }
        });
        hashMap.put(m1379(26 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 261 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (58642 - MotionEvent.axisFromString(""))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1406(List<Object> list, ch chVar) {
                bp.m1390((FiveAdInterface) list.get(0), (FiveAdListener) list.get(1));
                return null;
            }
        });
        hashMap.put(m1379(17 - TextUtils.indexOf("", '0'), 287 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 54838)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1397(List<Object> list, ch chVar) {
                return bp.m1370();
            }
        });
        hashMap.put(m1383(false, new int[]{198, 35, Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 32}, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001").intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1398(List<Object> list, ch chVar) {
                return bp.m1389((OyIbF7L6XB) list.get(0));
            }
        });
        hashMap.put(m1379(15 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), KeyEvent.normalizeMetaState(0) + Sdk$SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, (char) (37738 - Drawable.resolveOpacity(0, 0))).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1402(List<Object> list, ch chVar) {
                bp.m1377((FiveAdInterface) list.get(0), (FiveAdLoadListener) list.get(1));
                return null;
            }
        });
        hashMap.put(m1379(21 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, (char) (TextUtils.indexOf("", "", 0) + 37851)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1400(List<Object> list, ch chVar) {
                bp.m1387((FiveAdInterface) list.get(0), (FiveAdViewEventListener) list.get(1));
                return null;
            }
        });
        f940 = (f943 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        return hashMap;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m1385(SJowARcXwM sJowARcXwM) {
        int i = f943;
        f940 = (i + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        String str = sJowARcXwM.HISPj7KHQ7;
        f940 = (i + 7) % 128;
        return str;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ void m1390(FiveAdInterface fiveAdInterface, FiveAdListener fiveAdListener) {
        f943 = (f940 + 59) % 128;
        m1386(fiveAdInterface, fiveAdListener);
        f940 = (f943 + 55) % 128;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x01e9, code lost:
        r2 = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0209, code lost:
        if (r0.equals(m1383(true, new int[]{65, 27, 0, 13}, "\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001").intern()) != false) goto L_0x02a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0222, code lost:
        if (r0.equals(m1383(true, new int[]{30, 12, 0, 4}, "\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001").intern()) != false) goto L_0x01e9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0237, code lost:
        if (r0.equals(m1383(false, new int[]{0, 12, 119, 5}, "\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001").intern()) != false) goto L_0x02a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x02a0, code lost:
        switch(r2) {
            case 0: goto L_0x02d6;
            case 1: goto L_0x02d3;
            case 2: goto L_0x02d0;
            case 3: goto L_0x02cd;
            case 4: goto L_0x02cd;
            case 5: goto L_0x02c3;
            case 6: goto L_0x02c0;
            case 7: goto L_0x02bd;
            case 8: goto L_0x02ba;
            case 9: goto L_0x02b7;
            case 10: goto L_0x02b4;
            case 11: goto L_0x02b1;
            case 12: goto L_0x02ae;
            case 13: goto L_0x02ab;
            case 14: goto L_0x02ab;
            case 15: goto L_0x02a8;
            case 16: goto L_0x02a5;
            default: goto L_0x02a3;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x02a3, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x02a5, code lost:
        return com.five_corp.ad.FiveAdVideoRewardEventListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x02a8, code lost:
        return com.five_corp.ad.FiveAdInterstitialEventListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x02ab, code lost:
        return com.five_corp.ad.AdActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x02ae, code lost:
        return com.five_corp.ad.FiveAdViewEventListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x02b1, code lost:
        return com.five_corp.ad.FiveAdLoadListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x02b4, code lost:
        return com.five_corp.ad.FiveAdState.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0053, code lost:
        if (r0.equals(m1379(7 - (android.os.SystemClock.currentThreadTimeMillis() > -1 ? 1 : (android.os.SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), android.view.ViewConfiguration.getLongPressTimeout() >> 16, (char) (30758 - (android.media.AudioTrack.getMaxVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)))).intern()) != false) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x02b7, code lost:
        return oOOO0O0O.o0OO0Ooo.C3966OooO0Oo.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x02ba, code lost:
        return com.five_corp.ad.FiveAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x02bd, code lost:
        return oOOO0O0O.o0OO0Ooo.OooO00o.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x02c0, code lost:
        return com.five_corp.ad.FiveAdInterface.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x02c3, code lost:
        f940 = (f943 + 119) % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x02cc, code lost:
        return com.five_corp.ad.FiveAdFormat.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x02cd, code lost:
        return oOOO0O0O.o0OO0Ooo.OyIbF7L6XB.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x02d0, code lost:
        return oOOO0O0O.o0OO0Ooo.SJowARcXwM.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x02d3, code lost:
        return com.five_corp.ad.CreativeType.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x02d6, code lost:
        return oOOO0O0O.o0OO0Ooo.cWbN6pumKk.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0055, code lost:
        r2 = 0;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m1394(java.lang.String r19) {
        /*
            r18 = this;
            r0 = r19
            int r1 = f940
            int r1 = r1 + 99
            int r2 = r1 % 128
            f943 = r2
            r2 = 2
            int r1 = r1 % r2
            if (r1 == 0) goto L_0x02d9
            int r1 = r19.hashCode()
            r7 = 11
            r8 = 48
            r9 = 6
            r10 = 7
            r11 = 0
            r13 = 119(0x77, float:1.67E-43)
            r15 = 5
            java.lang.String r3 = ""
            r6 = 12
            r5 = 1
            r16 = 16
            r4 = 0
            r17 = -1
            r14 = 0
            switch(r1) {
                case -1836618638: goto L_0x0275;
                case -1782131271: goto L_0x0256;
                case -962125644: goto L_0x023a;
                case -939888073: goto L_0x0225;
                case -853874964: goto L_0x020d;
                case -735613671: goto L_0x01ef;
                case -624329424: goto L_0x01c6;
                case -295916403: goto L_0x01aa;
                case -189625759: goto L_0x0186;
                case -6611420: goto L_0x0162;
                case 636996201: goto L_0x0135;
                case 890103511: goto L_0x010e;
                case 1252059573: goto L_0x00d5;
                case 1508614908: goto L_0x00ae;
                case 1835584239: goto L_0x0087;
                case 1942443945: goto L_0x0058;
                case 2104624789: goto L_0x002f;
                default: goto L_0x002b;
            }
        L_0x002b:
            r2 = r17
            goto L_0x02a0
        L_0x002f:
            long r1 = android.os.SystemClock.currentThreadTimeMillis()
            r5 = -1
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            int r10 = r10 - r1
            int r1 = android.view.ViewConfiguration.getLongPressTimeout()
            int r1 = r1 >> 16
            float r2 = android.media.AudioTrack.getMaxVolume()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            int r2 = 30758 - r2
            char r2 = (char) r2
            java.lang.String r1 = m1379((int) r10, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002b
        L_0x0055:
            r2 = r14
            goto L_0x02a0
        L_0x0058:
            int r1 = android.view.View.MeasureSpec.getSize(r14)
            int r1 = r1 + r6
            float r6 = android.util.TypedValue.complexToFraction(r14, r4, r4)
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            int r9 = r9 - r4
            int r3 = android.text.TextUtils.getOffsetBefore(r3, r14)
            int r3 = r3 + 21718
            char r3 = (char) r3
            java.lang.String r1 = m1379((int) r1, (int) r9, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002b
            int r0 = f940
            int r0 = r0 + r13
            int r1 = r0 % 128
            f943 = r1
            int r0 = r0 % r2
            if (r0 != 0) goto L_0x0084
            goto L_0x0055
        L_0x0084:
            r2 = r5
            goto L_0x02a0
        L_0x0087:
            int r1 = android.text.TextUtils.lastIndexOf(r3, r8, r14, r14)
            int r1 = 17 - r1
            int r2 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r2 = (byte) r2
            int r2 = 127 - r2
            float r3 = android.media.AudioTrack.getMaxVolume()
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            int r3 = r3 + -1
            char r3 = (char) r3
            java.lang.String r1 = m1379((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002b
            r2 = r7
            goto L_0x02a0
        L_0x00ae:
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r11)
            int r1 = r1 + r7
            int r2 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r2 = r2 >> 16
            int r2 = r2 + 117
            int r3 = android.view.Gravity.getAbsoluteGravity(r14, r14)
            int r3 = r3 + 28315
            char r3 = (char) r3
            java.lang.String r1 = m1379((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r5
            if (r0 == r5) goto L_0x002b
            r2 = 10
            goto L_0x02a0
        L_0x00d5:
            int r1 = android.graphics.Color.green(r14)
            int r1 = 17 - r1
            float r3 = android.util.TypedValue.complexToFraction(r14, r4, r4)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            int r3 = r3 + 100
            int r4 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r4 = r4 >> 16
            r5 = 36852(0x8ff4, float:5.164E-41)
            int r5 = r5 - r4
            char r4 = (char) r5
            java.lang.String r1 = m1379((int) r1, (int) r3, (char) r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002b
            int r0 = f943
            int r0 = r0 + r15
            int r1 = r0 % 128
            f940 = r1
            int r0 = r0 % r2
            if (r0 == 0) goto L_0x010b
            r0 = 89
        L_0x0108:
            r2 = r0
            goto L_0x02a0
        L_0x010b:
            r0 = 9
            goto L_0x0108
        L_0x010e:
            long r1 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            int r1 = r1 + 34
            int r2 = android.view.KeyEvent.getDeadChar(r14, r14)
            r3 = 18
            int r2 = r2 + r3
            int r3 = android.graphics.Color.argb(r14, r14, r14, r14)
            int r3 = r3 + 3470
            char r3 = (char) r3
            java.lang.String r1 = m1379((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002b
            r2 = 4
            goto L_0x02a0
        L_0x0135:
            int r1 = android.view.ViewConfiguration.getScrollBarSize()
            int r1 = r1 >> 8
            r2 = 14
            int r4 = 14 - r1
            int r1 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r1 = r1 >> 16
            int r1 = 86 - r1
            r2 = 50879(0xc6bf, float:7.1297E-41)
            int r3 = android.text.TextUtils.indexOf(r3, r3, r14, r14)
            int r2 = r2 - r3
            char r2 = (char) r2
            java.lang.String r1 = m1379((int) r4, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002b
            r2 = 8
            goto L_0x02a0
        L_0x0162:
            int r1 = android.graphics.Color.green(r14)
            int r1 = 15 - r1
            int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r2 = r2 >> 16
            int r2 = 53 - r2
            int r3 = android.graphics.Color.blue(r14)
            char r3 = (char) r3
            java.lang.String r1 = m1379((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002b
            r2 = r9
            goto L_0x02a0
        L_0x0186:
            int r1 = android.view.View.MeasureSpec.getMode(r14)
            r2 = 18
            int r1 = 18 - r1
            char r2 = android.text.AndroidCharacter.getMirror(r8)
            int r2 = 116 - r2
            int r3 = android.graphics.Color.red(r14)
            char r3 = (char) r3
            java.lang.String r1 = m1379((int) r1, (int) r2, (char) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002b
            r2 = r10
            goto L_0x02a0
        L_0x01aa:
            r1 = 92
            r2 = 31
            int[] r1 = new int[]{r1, r2, r14, r14}
            java.lang.String r2 = "\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001"
            java.lang.String r1 = m1383((boolean) r14, (int[]) r1, (java.lang.String) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002b
            r2 = 15
            goto L_0x02a0
        L_0x01c6:
            r1 = 195(0xc3, float:2.73E-43)
            r3 = 18
            int[] r1 = new int[]{r6, r3, r1, r3}
            java.lang.String r3 = "\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001"
            java.lang.String r1 = m1383((boolean) r14, (int[]) r1, (java.lang.String) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002b
            int r0 = f940
            int r0 = r0 + 49
            int r1 = r0 % 128
            f943 = r1
            int r0 = r0 % r2
            if (r0 != 0) goto L_0x01ec
        L_0x01e9:
            r2 = r15
            goto L_0x02a0
        L_0x01ec:
            r2 = 3
            goto L_0x02a0
        L_0x01ef:
            r2 = 14
            r1 = 27
            r3 = 13
            r4 = 65
            int[] r1 = new int[]{r4, r1, r14, r3}
            java.lang.String r3 = "\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001"
            java.lang.String r1 = m1383((boolean) r5, (int[]) r1, (java.lang.String) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002b
            goto L_0x02a0
        L_0x020d:
            r1 = 30
            r2 = 4
            int[] r1 = new int[]{r1, r6, r14, r2}
            java.lang.String r2 = "\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001"
            java.lang.String r1 = m1383((boolean) r5, (int[]) r1, (java.lang.String) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002b
            goto L_0x01e9
        L_0x0225:
            int[] r1 = new int[]{r14, r6, r13, r15}
            java.lang.String r3 = "\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001"
            java.lang.String r1 = m1383((boolean) r14, (int[]) r1, (java.lang.String) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002b
            goto L_0x02a0
        L_0x023a:
            r1 = 23
            r2 = 131(0x83, float:1.84E-43)
            r3 = 42
            int[] r1 = new int[]{r3, r1, r2, r14}
            java.lang.String r2 = "\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001"
            java.lang.String r1 = m1383((boolean) r14, (int[]) r1, (java.lang.String) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002b
            r2 = r6
            goto L_0x02a0
        L_0x0256:
            r1 = 123(0x7b, float:1.72E-43)
            r2 = 26
            r3 = 123(0x7b, float:1.72E-43)
            r4 = 30
            int[] r1 = new int[]{r3, r4, r1, r2}
            java.lang.String r2 = "\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001"
            java.lang.String r1 = m1383((boolean) r5, (int[]) r1, (java.lang.String) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x002b
            r2 = r16
            goto L_0x02a0
        L_0x0275:
            int r1 = android.view.ViewConfiguration.getEdgeSlop()
            int r1 = r1 >> 16
            r2 = 10
            int r6 = 10 - r1
            float r1 = android.util.TypedValue.complexToFloat(r14)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            int r1 = 146 - r1
            int r2 = android.widget.ExpandableListView.getPackedPositionType(r11)
            int r2 = r2 + 9179
            char r2 = (char) r2
            java.lang.String r1 = m1379((int) r6, (int) r1, (char) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == r5) goto L_0x029e
            goto L_0x002b
        L_0x029e:
            r2 = 13
        L_0x02a0:
            switch(r2) {
                case 0: goto L_0x02d6;
                case 1: goto L_0x02d3;
                case 2: goto L_0x02d0;
                case 3: goto L_0x02cd;
                case 4: goto L_0x02cd;
                case 5: goto L_0x02c3;
                case 6: goto L_0x02c0;
                case 7: goto L_0x02bd;
                case 8: goto L_0x02ba;
                case 9: goto L_0x02b7;
                case 10: goto L_0x02b4;
                case 11: goto L_0x02b1;
                case 12: goto L_0x02ae;
                case 13: goto L_0x02ab;
                case 14: goto L_0x02ab;
                case 15: goto L_0x02a8;
                case 16: goto L_0x02a5;
                default: goto L_0x02a3;
            }
        L_0x02a3:
            r0 = 0
            return r0
        L_0x02a5:
            java.lang.Class<com.five_corp.ad.FiveAdVideoRewardEventListener> r0 = com.five_corp.ad.FiveAdVideoRewardEventListener.class
            return r0
        L_0x02a8:
            java.lang.Class<com.five_corp.ad.FiveAdInterstitialEventListener> r0 = com.five_corp.ad.FiveAdInterstitialEventListener.class
            return r0
        L_0x02ab:
            java.lang.Class<com.five_corp.ad.AdActivity> r0 = com.five_corp.ad.AdActivity.class
            return r0
        L_0x02ae:
            java.lang.Class<com.five_corp.ad.FiveAdViewEventListener> r0 = com.five_corp.ad.FiveAdViewEventListener.class
            return r0
        L_0x02b1:
            java.lang.Class<com.five_corp.ad.FiveAdLoadListener> r0 = com.five_corp.ad.FiveAdLoadListener.class
            return r0
        L_0x02b4:
            java.lang.Class<com.five_corp.ad.FiveAdState> r0 = com.five_corp.ad.FiveAdState.class
            return r0
        L_0x02b7:
            java.lang.Class<oOOO0O0O.o0OO0Ooo.OooO0Oo> r0 = oOOO0O0O.o0OO0Ooo.C3966OooO0Oo.class
            return r0
        L_0x02ba:
            java.lang.Class<com.five_corp.ad.FiveAdListener> r0 = com.five_corp.ad.FiveAdListener.class
            return r0
        L_0x02bd:
            java.lang.Class<oOOO0O0O.o0OO0Ooo.OooO00o> r0 = oOOO0O0O.o0OO0Ooo.OooO00o.class
            return r0
        L_0x02c0:
            java.lang.Class<com.five_corp.ad.FiveAdInterface> r0 = com.five_corp.ad.FiveAdInterface.class
            return r0
        L_0x02c3:
            int r0 = f943
            int r0 = r0 + r13
            int r0 = r0 % 128
            f940 = r0
            java.lang.Class<com.five_corp.ad.FiveAdFormat> r0 = com.five_corp.ad.FiveAdFormat.class
            return r0
        L_0x02cd:
            java.lang.Class<oOOO0O0O.o0OO0Ooo.OyIbF7L6XB> r0 = oOOO0O0O.o0OO0Ooo.OyIbF7L6XB.class
            return r0
        L_0x02d0:
            java.lang.Class<oOOO0O0O.o0OO0Ooo.SJowARcXwM> r0 = oOOO0O0O.o0OO0Ooo.SJowARcXwM.class
            return r0
        L_0x02d3:
            java.lang.Class<com.five_corp.ad.CreativeType> r0 = com.five_corp.ad.CreativeType.class
            return r0
        L_0x02d6:
            java.lang.Class<oOOO0O0O.o0OO0Ooo.cWbN6pumKk> r0 = oOOO0O0O.o0OO0Ooo.cWbN6pumKk.class
            return r0
        L_0x02d9:
            r19.hashCode()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bp.m1394(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static void m1386(FiveAdInterface fiveAdInterface, FiveAdListener fiveAdListener) {
        f940 = (f943 + 77) % 128;
        fiveAdInterface.setListener(fiveAdListener);
        int i = f940 + 1;
        f943 = i % 128;
        if (i % 2 == 0) {
            int i2 = 20 / 0;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m1395() {
        int i = f940;
        int i2 = i + 73;
        f943 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 5 / 0;
        }
        f943 = (i + 119) % 128;
        return "2.9.20250718";
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static void m1392(FiveAdInterface fiveAdInterface, FiveAdViewEventListener fiveAdViewEventListener) {
        int i = f943 + 47;
        f940 = i % 128;
        int i2 = i % 2;
        fiveAdInterface.setViewEventListener(fiveAdViewEventListener);
        if (i2 != 0) {
            int i3 = 13 / 0;
        }
        f943 = (f940 + 117) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static void m1391(FiveAdInterface fiveAdInterface, FiveAdLoadListener fiveAdLoadListener) {
        f940 = (f943 + 41) % 128;
        fiveAdInterface.setLoadListener(fiveAdLoadListener);
        f943 = (f940 + 55) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m1381(OyIbF7L6XB oyIbF7L6XB) {
        f943 = (f940 + 91) % 128;
        String advertiserName = oyIbF7L6XB.getAdvertiserName();
        f943 = (f940 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        return advertiserName;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m1379(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f942[i2 + i3]) ^ (((long) i3) * f941)) ^ ((long) c)));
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

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m1383(boolean r12, int[] r13, java.lang.String r14) {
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
            char[] r8 = f939     // Catch:{ all -> 0x0038 }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bp.m1383(boolean, int[], java.lang.String):java.lang.String");
    }
}
