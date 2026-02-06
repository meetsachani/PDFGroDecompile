package oOOO0O0O.o0O0o;

import android.graphics.Rect;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.parser.moshi.Wja3o2vx62;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.HashMap;
import oOOO0O0O.OoooOo0.C0789OooOOoo;
import oOOO0O0O.OoooOo0.C0795SJowARcXwM;
import oOOO0O0O.o00oOoo0.C3189OooOOO0;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oo.C3214HISPj7KHQ7;
import oOOO0O0O.o00oo0O.C3255DxDJysLV5r;
import oOOO0O0O.o00oo0O.C3259SJowARcXwM;
import oOOO0O0O.o00oo0O.C3262eyd3OXAZgV;
import oOOO0O0O.o00oo0o.C3291cWbN6pumKk;
import oOOO0O0O.o00ooO00.C3316DxDJysLV5r;
import oOOO0O0O.o00ooO00.C3320OooO0OO;

public abstract class OooOOO0 {
    private static final C3214HISPj7KHQ7 FONT_NAMES = C3214HISPj7KHQ7.HISPj7KHQ7("list");
    public static final C3214HISPj7KHQ7 HISPj7KHQ7 = C3214HISPj7KHQ7.HISPj7KHQ7("id", "layers", "w", "h", TtmlNode.TAG_P, "u");
    private static final C3214HISPj7KHQ7 MARKER_NAMES = C3214HISPj7KHQ7.HISPj7KHQ7("cm", "tm", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RATE);
    private static final C3214HISPj7KHQ7 NAMES = C3214HISPj7KHQ7.HISPj7KHQ7("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    public static C3203cWbN6pumKk HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        ArrayList arrayList;
        HashMap hashMap;
        float f;
        float f2;
        float f3;
        ArrayList arrayList2;
        HashMap hashMap2;
        Wja3o2vx62 wja3o2vx622 = wja3o2vx62;
        float eyd3OXAZgV = C3320OooO0OO.eyd3OXAZgV();
        C0795SJowARcXwM sJowARcXwM = new C0795SJowARcXwM();
        ArrayList arrayList3 = new ArrayList();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        HashMap hashMap5 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        C0789OooOOoo oooOOoo = new C0789OooOOoo(0);
        C3203cWbN6pumKk cwbn6pumkk = new C3203cWbN6pumKk();
        wja3o2vx62.DxDJysLV5r();
        int i = 0;
        int i2 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        while (wja3o2vx62.OooO0oo()) {
            switch (wja3o2vx622.Oooo00O(NAMES)) {
                case 0:
                    float f7 = f4;
                    float f8 = f5;
                    float f9 = f6;
                    HashMap hashMap6 = hashMap5;
                    ArrayList arrayList5 = arrayList4;
                    i = (int) wja3o2vx62.OooOOOo();
                    continue;
                case 1:
                    float f10 = f4;
                    float f11 = f5;
                    float f12 = f6;
                    HashMap hashMap7 = hashMap5;
                    ArrayList arrayList6 = arrayList4;
                    i2 = (int) wja3o2vx62.OooOOOo();
                    continue;
                case 2:
                    float f13 = f5;
                    float f14 = f6;
                    HashMap hashMap8 = hashMap5;
                    ArrayList arrayList7 = arrayList4;
                    f4 = (float) wja3o2vx62.OooOOOo();
                    continue;
                case 3:
                    float f15 = f4;
                    float f16 = f6;
                    HashMap hashMap9 = hashMap5;
                    ArrayList arrayList8 = arrayList4;
                    f5 = ((float) wja3o2vx62.OooOOOo()) - 0.01f;
                    continue;
                case 4:
                    float f17 = f4;
                    float f18 = f5;
                    HashMap hashMap10 = hashMap5;
                    ArrayList arrayList9 = arrayList4;
                    f6 = (float) wja3o2vx62.OooOOOo();
                    continue;
                case 5:
                    f = f4;
                    f2 = f5;
                    f3 = f6;
                    hashMap = hashMap5;
                    arrayList = arrayList4;
                    String[] split = wja3o2vx62.OooOo0o().split("\\.");
                    int parseInt = Integer.parseInt(split[0]);
                    int parseInt2 = Integer.parseInt(split[1]);
                    int parseInt3 = Integer.parseInt(split[2]);
                    if (parseInt < 4 || (parseInt <= 4 && (parseInt2 < 4 || (parseInt2 <= 4 && parseInt3 < 0)))) {
                        cwbn6pumkk.HISPj7KHQ7("Lottie only supports bodymovin >= 4.4.0");
                        break;
                    }
                case 6:
                    f = f4;
                    f2 = f5;
                    f3 = f6;
                    hashMap = hashMap5;
                    arrayList = arrayList4;
                    wja3o2vx62.eyd3OXAZgV();
                    int i3 = 0;
                    while (wja3o2vx62.OooO0oo()) {
                        C3291cWbN6pumKk HISPj7KHQ72 = C3445OooOO0o.HISPj7KHQ7(wja3o2vx622, cwbn6pumkk);
                        if (HISPj7KHQ72.cWbN6pumKk() == Layer$LayerType.IMAGE) {
                            i3++;
                        }
                        arrayList3.add(HISPj7KHQ72);
                        sJowARcXwM.cWbN6pumKk(HISPj7KHQ72.BsUTWEAMAI(), HISPj7KHQ72);
                        if (i3 > 4) {
                            C3316DxDJysLV5r.eyd3OXAZgV("You have " + i3 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
                        }
                    }
                    wja3o2vx62.OyIbF7L6XB();
                    break;
                case 7:
                    f = f4;
                    f2 = f5;
                    f3 = f6;
                    wja3o2vx62.eyd3OXAZgV();
                    while (wja3o2vx62.OooO0oo()) {
                        ArrayList arrayList10 = new ArrayList();
                        C0795SJowARcXwM sJowARcXwM2 = new C0795SJowARcXwM();
                        wja3o2vx62.DxDJysLV5r();
                        String str = null;
                        String str2 = null;
                        String str3 = null;
                        int i4 = 0;
                        int i5 = 0;
                        while (wja3o2vx62.OooO0oo()) {
                            int Oooo00O = wja3o2vx622.Oooo00O(HISPj7KHQ7);
                            if (Oooo00O != 0) {
                                if (Oooo00O == 1) {
                                    wja3o2vx62.eyd3OXAZgV();
                                    while (wja3o2vx62.OooO0oo()) {
                                        C3291cWbN6pumKk HISPj7KHQ73 = C3445OooOO0o.HISPj7KHQ7(wja3o2vx622, cwbn6pumkk);
                                        sJowARcXwM2.cWbN6pumKk(HISPj7KHQ73.BsUTWEAMAI(), HISPj7KHQ73);
                                        arrayList10.add(HISPj7KHQ73);
                                        hashMap5 = hashMap5;
                                        arrayList4 = arrayList4;
                                    }
                                    hashMap2 = hashMap5;
                                    arrayList2 = arrayList4;
                                    wja3o2vx62.OyIbF7L6XB();
                                } else if (Oooo00O == 2) {
                                    i4 = wja3o2vx62.OooOOoo();
                                } else if (Oooo00O == 3) {
                                    i5 = wja3o2vx62.OooOOoo();
                                } else if (Oooo00O == 4) {
                                    str2 = wja3o2vx62.OooOo0o();
                                } else if (Oooo00O != 5) {
                                    wja3o2vx62.Oooo0o0();
                                    wja3o2vx62.Oooo0o();
                                    hashMap2 = hashMap5;
                                    arrayList2 = arrayList4;
                                } else {
                                    str3 = wja3o2vx62.OooOo0o();
                                }
                                hashMap5 = hashMap2;
                                arrayList4 = arrayList2;
                            } else {
                                HashMap hashMap11 = hashMap5;
                                ArrayList arrayList11 = arrayList4;
                                str = wja3o2vx62.OooOo0o();
                            }
                        }
                        HashMap hashMap12 = hashMap5;
                        ArrayList arrayList12 = arrayList4;
                        wja3o2vx62.OooO0O0();
                        if (str2 != null) {
                            C3189OooOOO0 oooOOO0 = new C3189OooOOO0(i4, i5, str, str2, str3);
                            hashMap4.put(oooOOO0.BsUTWEAMAI(), oooOOO0);
                        } else {
                            hashMap3.put(str, arrayList10);
                        }
                        hashMap5 = hashMap12;
                        arrayList4 = arrayList12;
                    }
                    hashMap = hashMap5;
                    arrayList = arrayList4;
                    wja3o2vx62.OyIbF7L6XB();
                    break;
                case 8:
                    f = f4;
                    f2 = f5;
                    f3 = f6;
                    wja3o2vx62.DxDJysLV5r();
                    while (wja3o2vx62.OooO0oo()) {
                        if (wja3o2vx622.Oooo00O(FONT_NAMES) != 0) {
                            wja3o2vx62.Oooo0o0();
                            wja3o2vx62.Oooo0o();
                        } else {
                            wja3o2vx62.eyd3OXAZgV();
                            while (wja3o2vx62.OooO0oo()) {
                                C3262eyd3OXAZgV HISPj7KHQ74 = OooO0OO.HISPj7KHQ7(wja3o2vx62);
                                hashMap5.put(HISPj7KHQ74.Wja3o2vx62(), HISPj7KHQ74);
                            }
                            wja3o2vx62.OyIbF7L6XB();
                        }
                    }
                    wja3o2vx62.OooO0O0();
                    break;
                case 9:
                    f = f4;
                    f2 = f5;
                    f3 = f6;
                    wja3o2vx62.eyd3OXAZgV();
                    while (wja3o2vx62.OooO0oo()) {
                        C3255DxDJysLV5r HISPj7KHQ75 = OooO0O0.HISPj7KHQ7(wja3o2vx622, cwbn6pumkk);
                        oooOOoo.BsUTWEAMAI(HISPj7KHQ75.hashCode(), HISPj7KHQ75);
                    }
                    wja3o2vx62.OyIbF7L6XB();
                    break;
                case 10:
                    wja3o2vx62.eyd3OXAZgV();
                    while (wja3o2vx62.OooO0oo()) {
                        wja3o2vx62.DxDJysLV5r();
                        float f19 = f6;
                        String str4 = null;
                        float f20 = 0.0f;
                        float f21 = 0.0f;
                        while (wja3o2vx62.OooO0oo()) {
                            float f22 = f5;
                            int Oooo00O2 = wja3o2vx622.Oooo00O(MARKER_NAMES);
                            if (Oooo00O2 != 0) {
                                float f23 = f4;
                                if (Oooo00O2 == 1) {
                                    f20 = (float) wja3o2vx62.OooOOOo();
                                } else if (Oooo00O2 != 2) {
                                    wja3o2vx62.Oooo0o0();
                                    wja3o2vx62.Oooo0o();
                                } else {
                                    f21 = (float) wja3o2vx62.OooOOOo();
                                }
                                f5 = f22;
                                f4 = f23;
                            } else {
                                float f24 = f4;
                                str4 = wja3o2vx62.OooOo0o();
                                f5 = f22;
                            }
                        }
                        float f25 = f5;
                        wja3o2vx62.OooO0O0();
                        arrayList4.add(new C3259SJowARcXwM(str4, f20, f21));
                        f6 = f19;
                        f4 = f4;
                    }
                    f = f4;
                    f2 = f5;
                    f3 = f6;
                    wja3o2vx62.OyIbF7L6XB();
                    break;
                default:
                    wja3o2vx62.Oooo0o0();
                    wja3o2vx62.Oooo0o();
                    f = f4;
                    f2 = f5;
                    f3 = f6;
                    break;
            }
            hashMap = hashMap5;
            arrayList = arrayList4;
            f6 = f3;
            f5 = f2;
            f4 = f;
            hashMap5 = hashMap;
            arrayList4 = arrayList;
        }
        float f26 = f4;
        float f27 = f5;
        float f28 = f6;
        HashMap hashMap13 = hashMap5;
        C3203cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        cwbn6pumkk.OooOO0(new Rect(0, 0, (int) (((float) i) * eyd3OXAZgV), (int) (((float) i2) * eyd3OXAZgV)), f4, f5, f6, arrayList3, sJowARcXwM, hashMap3, hashMap4, C3320OooO0OO.eyd3OXAZgV(), oooOOoo, hashMap5, arrayList4, i, i2);
        return cwbn6pumkk2;
    }
}
