package oOOO0O0O.oO0oOO0O;

import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.util.Log;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.ZIndexModifierKt$zIndex$$inlined$debugInspectorInfo$1;
import androidx.compose.ui.eyd3OXAZgV;
import androidx.compose.ui.platform.C0348OooO0Oo;
import androidx.compose.ui.platform.OooO0O0;
import androidx.core.graphics.drawable.IconCompat;
import androidx.lifecycle.LifecycleOwner;
import com.five_corp.ad.internal.exception.a;
import com.five_corp.ad.internal.n;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.bidtoken.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.s$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.s$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.io.EOFException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000Oo.C1087DxDJysLV5r;
import oOOO0O0O.o00000Oo.C1095OooOOo;
import oOOO0O0O.o0000Oo0.C1270o0ooOO0;
import oOOO0O0O.o0000Oo0.o0ooOOo;
import oOOO0O0O.o000O.SJowARcXwM;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O0OO0.C2083OooOOOo;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0Oooo0o.C5461cWbN6pumKk;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0O0O.C7705OooOOo;
import oOOO0O0O.oO0O0O.C7706OooOOo0;
import oOOO0O0O.oO0O0O.OooOo00;
import oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oo00O.C8576OyIbF7L6XB;
import oOOO0O0O.oOO00Ooo.C8939OooO00o;
import oOOO0O0O.oOOO0oo0.C9236HISPj7KHQ7;
import oOOO0O0O.oOOO0oo0.C9237Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.json.JSONObject;

/* renamed from: oOOO0O0O.oO0oOO0O.OooO0Oo  reason: case insensitive filesystem */
public abstract class C8253OooO0Oo implements C5461cWbN6pumKk, C2083OooOOOo {
    public static void OooO(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static byte[] OooO00o(char[] cArr) {
        if (cArr == null || cArr.length <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[((cArr.length + 1) * 2)];
        for (int i = 0; i != cArr.length; i++) {
            int i2 = i * 2;
            char c = cArr[i];
            bArr[i2] = (byte) (c >>> 8);
            bArr[i2 + 1] = (byte) c;
        }
        return bArr;
    }

    public static SJowARcXwM OooO0O0(JSONObject jSONObject) {
        int i;
        int i2;
        int i3 = 1;
        Integer num = null;
        OyIbF7L6XB oyIbF7L6XB = new OyIbF7L6XB(1, (Object) null, (Object) null, 3);
        int i4 = 0;
        if (jSONObject.has("tr")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("tr");
            int i5 = jSONObject2.getInt("t");
            int[] eyd3OXAZgV = C3968OooO0oO.eyd3OXAZgV(5);
            int length = eyd3OXAZgV.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = eyd3OXAZgV[i6];
                if (i7 != 1) {
                    i2 = 2;
                    if (i7 != 2) {
                        if (i7 != 3) {
                            i2 = 4;
                            if (i7 != 4) {
                                if (i7 == 5) {
                                    i2 = 5;
                                } else {
                                    throw null;
                                }
                            }
                        } else {
                            i2 = 3;
                        }
                    }
                } else {
                    i2 = 1;
                }
                if (i2 == i5) {
                    Integer valueOf = jSONObject2.has("s") ? Integer.valueOf(jSONObject2.getInt("s")) : null;
                    if (jSONObject2.has("e")) {
                        num = Integer.valueOf(jSONObject2.getInt("e"));
                    }
                    oyIbF7L6XB = new OyIbF7L6XB(i7, (Object) valueOf, (Object) num, 3);
                } else {
                    i6++;
                }
            }
            throw new a(n.ENUM_UNKNOWN_TIME_RANGE_TYPE, i5);
        }
        if (jSONObject.has("sn")) {
            int i8 = jSONObject.getInt("sn");
            int[] eyd3OXAZgV2 = C3968OooO0oO.eyd3OXAZgV(3);
            int length2 = eyd3OXAZgV2.length;
            int i9 = 0;
            while (i9 < length2) {
                i = eyd3OXAZgV2[i9];
                if (C3968OooO0oO.HISPj7KHQ7(i) != i8) {
                    i9++;
                }
            }
            throw new a(n.ENUM_UNKNOWN_CUSTOM_LAYOUT_SOUND_CONDITION, i8);
        }
        i = 1;
        if (jSONObject.has("ps")) {
            int i10 = jSONObject.getInt("ps");
            int[] eyd3OXAZgV3 = C3968OooO0oO.eyd3OXAZgV(3);
            int length3 = eyd3OXAZgV3.length;
            while (i4 < length3) {
                int i11 = eyd3OXAZgV3[i4];
                if (C3968OooO0oO.HISPj7KHQ7(i11) == i10) {
                    i3 = i11;
                } else {
                    i4++;
                }
            }
            throw new a(n.ENUM_UNKNOWN_CUSTOM_LAYOUT_PLAYBACK_CONDITION, i10);
        }
        return new SJowARcXwM((Object) oyIbF7L6XB, i, i3);
    }

    public static final void OooO0OO(Activity activity, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(activity, "<this>");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-726701488);
        boolean HISPj7KHQ7 = ((o0ooOOo) ((C1270o0ooOO0) dxDJysLV5r.OooOOOO(OooO0O0.OooO0o()))).HISPj7KHQ7();
        C3017OooOo.BsUTWEAMAI(Boolean.valueOf(HISPj7KHQ7), new s$a(HISPj7KHQ7, activity, (C9872eyd3OXAZgV<? super s$a>) null), dxDJysLV5r);
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new s$b(activity, i));
        }
    }

    public static final boolean OooO0Oo(HISPj7KHQ7 hISPj7KHQ7, long j) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "<this>");
        long millis = TimeUnit.SECONDS.toMillis(hISPj7KHQ7.HISPj7KHQ7);
        long millis2 = TimeUnit.MINUTES.toMillis(2);
        boolean z = j >= millis - millis2;
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder OooOO0o = C0810OooO0o.OooOO0o("[sbt] currentTimeInMillis: ", ", expirationTimeMillis: ", j);
        OooOO0o.append(millis);
        OooOOO0.OooOOo(OooOO0o, ", expiredThresholdMillis: ", millis2, ", expired: ");
        OooOO0o.append(z);
        MolocoLogger.debugBuildLog$default(molocoLogger, "ServerBidTokenCache", OooOO0o.toString(), false, 4, (Object) null);
        return z;
    }

    public static final void OooO0o(int i, StringBuilder sb) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("?");
            if (i2 < i - 1) {
                sb.append(",");
            }
        }
    }

    public static final void OooO0o0(OooOo00 oooOo00, String str, int i, int i2, int i3, boolean z) {
        String str2;
        String str3;
        String str4;
        if (i2 == -1) {
            int Oooo0o = Oooo0o(i, i3, str);
            int Oooo0o0 = Oooo0o0(Oooo0o, i3, str);
            if (Oooo0o0 > Oooo0o) {
                if (z) {
                    str4 = io.ktor.http.HISPj7KHQ7.SJowARcXwM(str, Oooo0o, Oooo0o0, false, 12);
                } else {
                    str4 = str.substring(Oooo0o, Oooo0o0);
                    C8255OooO0o0.OooOO0o(str4, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                oooOo00.eyd3OXAZgV(EmptyList.INSTANCE, str4);
                return;
            }
            return;
        }
        int Oooo0o2 = Oooo0o(i, i2, str);
        int Oooo0o02 = Oooo0o0(Oooo0o2, i2, str);
        if (Oooo0o02 > Oooo0o2) {
            if (z) {
                str2 = io.ktor.http.HISPj7KHQ7.SJowARcXwM(str, Oooo0o2, Oooo0o02, false, 12);
            } else {
                str2 = str.substring(Oooo0o2, Oooo0o02);
                C8255OooO0o0.OooOO0o(str2, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            int Oooo0o3 = Oooo0o(i2 + 1, i3, str);
            int Oooo0o03 = Oooo0o0(Oooo0o3, i3, str);
            if (z) {
                str3 = io.ktor.http.HISPj7KHQ7.SJowARcXwM(str, Oooo0o3, Oooo0o03, true, 8);
            } else {
                str3 = str.substring(Oooo0o3, Oooo0o03);
                C8255OooO0o0.OooOO0o(str3, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            oooOo00.DxDJysLV5r(str2, str3);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v2, resolved type: oOOO0O0O.o000O.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v3, resolved type: oOOO0O0O.o000O.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v4, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v1, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v1, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v3, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v4, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v2, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v3, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v2, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r31v3, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v5, resolved type: oOOO0O0O.o000O.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v6, resolved type: oOOO0O0O.o000O.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v7, resolved type: oOOO0O0O.o000O.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v8, resolved type: oOOO0O0O.o000O.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v9, resolved type: oOOO0O0O.o000O.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v10, resolved type: oOOO0O0O.o000O.SJowARcXwM} */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0345, code lost:
        r5 = r5 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x034f, code lost:
        throw new com.five_corp.ad.internal.exception.a(com.five_corp.ad.internal.n.w1, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0350, code lost:
        r34 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0352, code lost:
        r6.add(new oOOO0O0O.o0OO0o0o.C3989BsUTWEAMAI(r27, r28, r29, r30, r31, r32, r33, r34));
        r8 = r25 + 1;
        r0 = r43;
        r5 = r17;
        r2 = r18;
        r4 = r19;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00a2, code lost:
        r27 = r0;
        r16 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00fd, code lost:
        r16 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x02f7, code lost:
        r27 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x02f9, code lost:
        r28 = r9.getInt("x");
        r29 = r9.getInt("y");
        r30 = r9.getInt("z");
        r31 = r9.getInt("w");
        r32 = r9.getInt("h");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0315, code lost:
        if (r9.has("cn") == false) goto L_0x0322;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0317, code lost:
        r33 = OooO0O0(r9.getJSONObject("cn"));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0322, code lost:
        r33 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x032a, code lost:
        if (r9.has("ob") == false) goto L_0x0350;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x032c, code lost:
        r0 = r9.getInt("ob");
        r2 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.eyd3OXAZgV(4);
        r4 = r2.length;
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0338, code lost:
        if (r5 >= r4) goto L_0x0348;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x033a, code lost:
        r7 = r2[r5];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0340, code lost:
        if (oOOO0O0O.o0OO0Ooo.C3968OooO0oO.HISPj7KHQ7(r7) != r0) goto L_0x0345;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0342, code lost:
        r34 = r7;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0OO0o0o.C3993Wja3o2vx62 OooO0oO(org.json.JSONObject r43) {
        /*
            r0 = r43
            java.lang.String r1 = "w"
            int r2 = r0.getInt(r1)
            java.lang.String r3 = "h"
            int r4 = r0.getInt(r3)
            java.lang.String r5 = "ls"
            org.json.JSONArray r5 = r0.getJSONArray(r5)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r8 = 0
        L_0x001a:
            int r9 = r5.length()
            java.lang.String r10 = "x"
            java.lang.String r11 = "cs"
            java.lang.String r12 = "t"
            r13 = 9
            java.lang.String r14 = "cn"
            if (r8 >= r9) goto L_0x037e
            org.json.JSONObject r9 = r5.getJSONObject(r8)
            java.lang.String r7 = "o"
            org.json.JSONObject r15 = r9.getJSONObject(r7)
            int r7 = r15.getInt(r7)
            r17 = r5
            int[] r5 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.eyd3OXAZgV(r13)
            int r13 = r5.length
            r18 = r2
            r2 = 0
        L_0x0042:
            if (r2 >= r13) goto L_0x0376
            r19 = r5[r2]
            r20 = 4
            r21 = r5
            switch(r19) {
                case 1: goto L_0x0068;
                case 2: goto L_0x0066;
                case 3: goto L_0x0064;
                case 4: goto L_0x0061;
                case 5: goto L_0x005e;
                case 6: goto L_0x005b;
                case 7: goto L_0x0058;
                case 8: goto L_0x0053;
                case 9: goto L_0x0050;
                default: goto L_0x004d;
            }
        L_0x004d:
            r16 = 0
            throw r16
        L_0x0050:
            r5 = 9
            goto L_0x0069
        L_0x0053:
            r24 = 8
        L_0x0055:
            r5 = r24
            goto L_0x0069
        L_0x0058:
            r24 = 7
            goto L_0x0055
        L_0x005b:
            r24 = 6
            goto L_0x0055
        L_0x005e:
            r24 = 5
            goto L_0x0055
        L_0x0061:
            r5 = r20
            goto L_0x0069
        L_0x0064:
            r5 = 3
            goto L_0x0069
        L_0x0066:
            r5 = 2
            goto L_0x0069
        L_0x0068:
            r5 = 1
        L_0x0069:
            if (r5 != r7) goto L_0x0368
            int r2 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.HISPj7KHQ7(r19)
            java.lang.String r5 = "c"
            java.lang.String r7 = "is"
            java.lang.String r13 = "s"
            r19 = r4
            java.lang.String r4 = "r"
            java.lang.String r0 = "f"
            r25 = r8
            java.lang.String r8 = "bg"
            switch(r2) {
                case 0: goto L_0x0252;
                case 1: goto L_0x0231;
                case 2: goto L_0x0213;
                case 3: goto L_0x01c1;
                case 4: goto L_0x0175;
                case 5: goto L_0x013d;
                case 6: goto L_0x0101;
                case 7: goto L_0x00a8;
                case 8: goto L_0x008b;
                default: goto L_0x0082;
            }
        L_0x0082:
            com.five_corp.ad.internal.exception.b r0 = new com.five_corp.ad.internal.exception.b
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.AD_RESPONSE_PARSER_UNKNOWN_CUSTOM_LAYOUT_OBJECT_TYPE
            r2 = 0
            r0.<init>(r1, r2)
            throw r0
        L_0x008b:
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r0 = new oOOO0O0O.o0OO0o0o.eyd3OXAZgV
            r33 = 0
            r34 = 0
            r27 = 9
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r26 = r0
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34)
        L_0x00a2:
            r27 = r0
            r16 = 0
            goto L_0x02f9
        L_0x00a8:
            org.json.JSONObject r0 = r15.getJSONObject(r11)
            org.json.JSONArray r2 = r0.getJSONArray(r7)
            if (r2 != 0) goto L_0x00b8
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            goto L_0x00d3
        L_0x00b8:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = 0
        L_0x00be:
            int r7 = r2.length()
            if (r5 >= r7) goto L_0x00d2
            org.json.JSONObject r7 = r2.getJSONObject(r5)
            oOOO0O0O.o0OO0o0.cWbN6pumKk r7 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.DxDJysLV5r(r7)
            r4.add(r7)
            int r5 = r5 + 1
            goto L_0x00be
        L_0x00d2:
            r2 = r4
        L_0x00d3:
            boolean r4 = r0.has(r8)
            if (r4 == 0) goto L_0x00de
            java.lang.String r0 = r0.getString(r8)
            goto L_0x00df
        L_0x00de:
            r0 = 0
        L_0x00df:
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r4 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62
            r5 = 21
            r4.<init>((int) r5, (java.lang.Object) r2, (java.lang.Object) r0)
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r0 = new oOOO0O0O.o0OO0o0o.eyd3OXAZgV
            r32 = 0
            r33 = 0
            r27 = 8
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r26 = r0
            r34 = r4
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34)
        L_0x00fd:
            r16 = 0
            goto L_0x02f7
        L_0x0101:
            org.json.JSONObject r0 = r15.getJSONObject(r5)
            java.lang.String r2 = "cc"
            java.lang.String r27 = r0.getString(r2)
            java.lang.String r2 = "pc"
            java.lang.String r29 = r0.getString(r2)
            java.lang.String r2 = "bc"
            java.lang.String r28 = r0.getString(r2)
            java.lang.String r2 = "fc"
            java.lang.String r30 = r0.getString(r2)
            com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI r38 = new com.moloco.sdk.internal.publisher.nativead.BsUTWEAMAI
            r31 = 7
            r26 = r38
            r26.<init>(r27, r28, r29, r30, r31)
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r0 = new oOOO0O0O.o0OO0o0o.eyd3OXAZgV
            r37 = 0
            r39 = 0
            r32 = 7
            r33 = 0
            r34 = 0
            r35 = 0
            r36 = 0
            r31 = r0
            r31.<init>(r32, r33, r34, r35, r36, r37, r38, r39)
            goto L_0x00a2
        L_0x013d:
            java.lang.String r2 = "p"
            org.json.JSONObject r2 = r15.getJSONObject(r2)
            org.json.JSONObject r0 = r2.getJSONObject(r0)
            oOOO0O0O.o0OO0o0.cWbN6pumKk r0 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.DxDJysLV5r(r0)
            java.lang.String r4 = "b"
            org.json.JSONObject r2 = r2.getJSONObject(r4)
            oOOO0O0O.o0OO0o0.cWbN6pumKk r2 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.DxDJysLV5r(r2)
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r4 = new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62
            r5 = 22
            r4.<init>((int) r5, (java.lang.Object) r0, (java.lang.Object) r2)
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r0 = new oOOO0O0O.o0OO0o0o.eyd3OXAZgV
            r33 = 0
            r34 = 0
            r27 = 6
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r26 = r0
            r32 = r4
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34)
            goto L_0x00a2
        L_0x0175:
            java.lang.String r0 = "a"
            org.json.JSONObject r0 = r15.getJSONObject(r0)
            boolean r2 = r0.getBoolean(r4)
            org.json.JSONArray r4 = r0.getJSONArray(r7)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r7 = 0
        L_0x0189:
            int r8 = r4.length()
            if (r7 >= r8) goto L_0x019d
            org.json.JSONObject r8 = r4.getJSONObject(r7)
            oOOO0O0O.o0OO0o0.cWbN6pumKk r8 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.DxDJysLV5r(r8)
            r5.add(r8)
            int r7 = r7 + 1
            goto L_0x0189
        L_0x019d:
            java.lang.String r4 = "ms"
            int r0 = r0.getInt(r4)
            oOOO0O0O.o0OO0o0o.DxDJysLV5r r4 = new oOOO0O0O.o0OO0o0o.DxDJysLV5r
            r4.<init>(r0, r5, r2)
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r0 = new oOOO0O0O.o0OO0o0o.eyd3OXAZgV
            r33 = 0
            r34 = 0
            r27 = 5
            r28 = 0
            r29 = 0
            r30 = 0
            r32 = 0
            r26 = r0
            r31 = r4
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34)
            goto L_0x00a2
        L_0x01c1:
            org.json.JSONObject r0 = r15.getJSONObject(r3)
            int r2 = r0.getInt(r1)
            r0.getInt(r3)
            boolean r5 = r0.has(r4)
            if (r5 == 0) goto L_0x01f0
            org.json.JSONArray r4 = r0.getJSONArray(r4)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r7 = 0
        L_0x01dc:
            int r8 = r4.length()
            if (r7 >= r8) goto L_0x01f1
            org.json.JSONObject r8 = r4.getJSONObject(r7)
            oOOO0O0O.o0OO0o0.cWbN6pumKk r8 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.DxDJysLV5r(r8)
            r5.add(r8)
            int r7 = r7 + 1
            goto L_0x01dc
        L_0x01f0:
            r5 = 0
        L_0x01f1:
            java.lang.String r0 = r0.getString(r13)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB r4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OyIbF7L6XB
            r4.<init>(r2, r5, r0)
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r0 = new oOOO0O0O.o0OO0o0o.eyd3OXAZgV
            r33 = 0
            r34 = 0
            r27 = 4
            r28 = 0
            r29 = 0
            r31 = 0
            r32 = 0
            r26 = r0
            r30 = r4
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34)
            goto L_0x00a2
        L_0x0213:
            java.lang.String r0 = "m"
            r15.getJSONObject(r0)
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r0 = new oOOO0O0O.o0OO0o0o.eyd3OXAZgV
            r33 = 0
            r34 = 0
            r27 = 3
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r26 = r0
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34)
            goto L_0x00a2
        L_0x0231:
            java.lang.String r0 = "i"
            org.json.JSONObject r0 = r15.getJSONObject(r0)
            oOOO0O0O.o0OO0o0.cWbN6pumKk r29 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.DxDJysLV5r(r0)
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r0 = new oOOO0O0O.o0OO0o0o.eyd3OXAZgV
            r33 = 0
            r34 = 0
            r27 = 2
            r28 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r26 = r0
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34)
            goto L_0x00fd
        L_0x0252:
            org.json.JSONObject r2 = r15.getJSONObject(r12)
            java.lang.String r27 = r2.getString(r12)
            java.lang.String r28 = r2.getString(r5)
            java.lang.String r29 = r2.getString(r8)
            java.lang.String r4 = "g"
            boolean r5 = r2.has(r4)
            if (r5 == 0) goto L_0x029c
            int r4 = r2.getInt(r4)
            r5 = 3
            int[] r7 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.eyd3OXAZgV(r5)
            int r8 = r7.length
            r11 = 0
        L_0x0275:
            if (r11 >= r8) goto L_0x0294
            r12 = r7[r11]
            r15 = 1
            if (r12 == r15) goto L_0x0287
            r15 = 2
            r16 = 0
            if (r12 == r15) goto L_0x0285
            if (r12 != r5) goto L_0x0284
            goto L_0x028b
        L_0x0284:
            throw r16
        L_0x0285:
            r5 = r15
            goto L_0x028b
        L_0x0287:
            r15 = 2
            r16 = 0
            r5 = 1
        L_0x028b:
            if (r5 != r4) goto L_0x0290
            r30 = r12
            goto L_0x02a0
        L_0x0290:
            int r11 = r11 + 1
            r5 = 3
            goto L_0x0275
        L_0x0294:
            com.five_corp.ad.internal.exception.a r0 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_TEXT_GRAVITY
            r0.<init>(r1, r4)
            throw r0
        L_0x029c:
            r16 = 0
            r30 = 0
        L_0x02a0:
            boolean r4 = r2.has(r0)
            if (r4 == 0) goto L_0x02b1
            boolean r0 = r2.getBoolean(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r31 = r0
            goto L_0x02b3
        L_0x02b1:
            r31 = r16
        L_0x02b3:
            java.lang.String r0 = "bf"
            boolean r4 = r2.has(r0)
            if (r4 == 0) goto L_0x02c6
            boolean r0 = r2.getBoolean(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r32 = r0
            goto L_0x02c8
        L_0x02c6:
            r32 = r16
        L_0x02c8:
            boolean r0 = r2.has(r13)
            if (r0 == 0) goto L_0x02d9
            int r0 = r2.getInt(r13)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r33 = r0
            goto L_0x02db
        L_0x02d9:
            r33 = r16
        L_0x02db:
            oOOO0O0O.o0OO0o0o.R7N8DF4OVS r36 = new oOOO0O0O.o0OO0o0o.R7N8DF4OVS
            r26 = r36
            r26.<init>(r27, r28, r29, r30, r31, r32, r33)
            oOOO0O0O.o0OO0o0o.eyd3OXAZgV r0 = new oOOO0O0O.o0OO0o0o.eyd3OXAZgV
            r41 = 0
            r42 = 0
            r35 = 1
            r37 = 0
            r38 = 0
            r39 = 0
            r40 = 0
            r34 = r0
            r34.<init>(r35, r36, r37, r38, r39, r40, r41, r42)
        L_0x02f7:
            r27 = r0
        L_0x02f9:
            int r28 = r9.getInt(r10)
            java.lang.String r0 = "y"
            int r29 = r9.getInt(r0)
            java.lang.String r0 = "z"
            int r30 = r9.getInt(r0)
            int r31 = r9.getInt(r1)
            int r32 = r9.getInt(r3)
            boolean r0 = r9.has(r14)
            if (r0 == 0) goto L_0x0322
            org.json.JSONObject r0 = r9.getJSONObject(r14)
            oOOO0O0O.o000O.SJowARcXwM r15 = OooO0O0(r0)
            r33 = r15
            goto L_0x0324
        L_0x0322:
            r33 = r16
        L_0x0324:
            java.lang.String r0 = "ob"
            boolean r0 = r9.has(r0)
            if (r0 == 0) goto L_0x0350
            java.lang.String r0 = "ob"
            int r0 = r9.getInt(r0)
            int[] r2 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.eyd3OXAZgV(r20)
            int r4 = r2.length
            r5 = 0
        L_0x0338:
            if (r5 >= r4) goto L_0x0348
            r7 = r2[r5]
            int r8 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.HISPj7KHQ7(r7)
            if (r8 != r0) goto L_0x0345
            r34 = r7
            goto L_0x0352
        L_0x0345:
            int r5 = r5 + 1
            goto L_0x0338
        L_0x0348:
            com.five_corp.ad.internal.exception.a r1 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r2 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_FRIENDLY_OBSTRUCTION_TYPE
            r1.<init>(r2, r0)
            throw r1
        L_0x0350:
            r34 = 0
        L_0x0352:
            oOOO0O0O.o0OO0o0o.BsUTWEAMAI r0 = new oOOO0O0O.o0OO0o0o.BsUTWEAMAI
            r26 = r0
            r26.<init>(r27, r28, r29, r30, r31, r32, r33, r34)
            r6.add(r0)
            int r8 = r25 + 1
            r0 = r43
            r5 = r17
            r2 = r18
            r4 = r19
            goto L_0x001a
        L_0x0368:
            r19 = r4
            r25 = r8
            r16 = 0
            int r2 = r2 + 1
            r0 = r43
            r5 = r21
            goto L_0x0042
        L_0x0376:
            com.five_corp.ad.internal.exception.a r0 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_CUSTOM_LAYOUT_OBJECT_TYPE
            r0.<init>(r1, r7)
            throw r0
        L_0x037e:
            r18 = r2
            r19 = r4
            r16 = 0
            org.json.JSONArray r0 = r0.getJSONArray(r11)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r4 = 0
        L_0x038e:
            int r5 = r0.length()
            if (r4 >= r5) goto L_0x0404
            org.json.JSONObject r5 = r0.getJSONObject(r4)
            int r7 = r5.getInt(r12)
            r8 = 9
            int[] r9 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.eyd3OXAZgV(r8)
            int r11 = r9.length
            r13 = 0
        L_0x03a4:
            if (r13 >= r11) goto L_0x03fc
            r21 = r9[r13]
            int r15 = oOOO0O0O.o0OO0Ooo.C3968OooO0oO.HISPj7KHQ7(r21)
            if (r15 != r7) goto L_0x03f9
            int r22 = r5.getInt(r10)
            java.lang.String r7 = "y"
            int r23 = r5.getInt(r7)
            java.lang.String r7 = "z"
            int r24 = r5.getInt(r7)
            int r25 = r5.getInt(r1)
            int r26 = r5.getInt(r3)
            boolean r7 = r5.has(r14)
            if (r7 == 0) goto L_0x03d7
            org.json.JSONObject r7 = r5.getJSONObject(r14)
            oOOO0O0O.o000O.SJowARcXwM r7 = OooO0O0(r7)
            r27 = r7
            goto L_0x03d9
        L_0x03d7:
            r27 = r16
        L_0x03d9:
            java.lang.String r7 = "url"
            boolean r7 = r5.has(r7)
            if (r7 == 0) goto L_0x03ea
            java.lang.String r7 = "url"
            java.lang.String r5 = r5.getString(r7)
            r28 = r5
            goto L_0x03ec
        L_0x03ea:
            r28 = r16
        L_0x03ec:
            oOOO0O0O.o0OO0o0o.HISPj7KHQ7 r5 = new oOOO0O0O.o0OO0o0o.HISPj7KHQ7
            r20 = r5
            r20.<init>(r21, r22, r23, r24, r25, r26, r27, r28)
            r2.add(r5)
            int r4 = r4 + 1
            goto L_0x038e
        L_0x03f9:
            int r13 = r13 + 1
            goto L_0x03a4
        L_0x03fc:
            com.five_corp.ad.internal.exception.a r0 = new com.five_corp.ad.internal.exception.a
            com.five_corp.ad.internal.n r1 = com.five_corp.ad.internal.n.ENUM_UNKNOWN_CUSTOM_LAYOUT_CLICK_TYPE
            r0.<init>(r1, r7)
            throw r0
        L_0x0404:
            oOOO0O0O.o0OO0o0o.Wja3o2vx62 r0 = new oOOO0O0O.o0OO0o0o.Wja3o2vx62
            r1 = r18
            r3 = r19
            r0.<init>(r1, r3, r6, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooO0oO(org.json.JSONObject):oOOO0O0O.o0OO0o0o.Wja3o2vx62");
    }

    public static void OooO0oo(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void OooOO0(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static void OooOO0O(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void OooOO0o(int i) {
        if (2 > i || i >= 37) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "radix ", " was not in valid range ");
            OooOO0.append(new C8301R7N8DF4OVS(2, 36, 1));
            throw new IllegalArgumentException(OooOO0.toString());
        }
    }

    public static void OooOOO(boolean z, String str) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static void OooOOO0(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static void OooOOOO(Object obj) {
        if (obj == null) {
            throw new IllegalStateException();
        }
    }

    public static final long OooOOOo(InputStream inputStream, FileOutputStream fileOutputStream, int i) {
        byte[] bArr = new byte[i];
        int read = inputStream.read(bArr);
        long j = 0;
        while (read >= 0) {
            fileOutputStream.write(bArr, 0, read);
            j += (long) read;
            read = inputStream.read(bArr);
        }
        return j;
    }

    public static final org.koin.core.scope.HISPj7KHQ7 OooOOo(ComponentCallbacks componentCallbacks, LifecycleOwner lifecycleOwner) {
        C8255OooO0o0.OooOOO0(componentCallbacks, "<this>");
        C8255OooO0o0.OooOOO0(lifecycleOwner, "owner");
        org.koin.core.scope.HISPj7KHQ7 Wja3o2vx62 = C8252OooO0OO.OooOO0o(componentCallbacks).Wja3o2vx62(C8255OooO0o0.Oooo0OO(componentCallbacks), C8255OooO0o0.Oooo0o0(componentCallbacks), componentCallbacks);
        Wja3o2vx62.OooO0OO(new C9236HISPj7KHQ7(lifecycleOwner));
        lifecycleOwner.getLifecycle().addObserver(new C9237Wja3o2vx62(Wja3o2vx62));
        return Wja3o2vx62;
    }

    public static IconCompat OooOOo0(Icon icon) {
        icon.getClass();
        int type = icon.getType();
        if (type == 2) {
            return IconCompat.HISPj7KHQ7(icon.getResId(), icon.getResPackage());
        } else if (type == 4) {
            Uri uri = icon.getUri();
            PorterDuff.Mode mode = IconCompat.OooO0O0;
            uri.getClass();
            String uri2 = uri.toString();
            uri2.getClass();
            IconCompat iconCompat = new IconCompat(4);
            iconCompat.Wja3o2vx62 = uri2;
            return iconCompat;
        } else if (type != 6) {
            IconCompat iconCompat2 = new IconCompat(-1);
            iconCompat2.Wja3o2vx62 = icon;
            return iconCompat2;
        } else {
            Uri uri3 = icon.getUri();
            PorterDuff.Mode mode2 = IconCompat.OooO0O0;
            uri3.getClass();
            String uri4 = uri3.toString();
            uri4.getClass();
            IconCompat iconCompat3 = new IconCompat(6);
            iconCompat3.Wja3o2vx62 = uri4;
            return iconCompat3;
        }
    }

    public static final boolean OooOOoo(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static boolean OooOo(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static String OooOo0(String str) {
        boolean z;
        String str2 = str;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= 8) {
                z = true;
                break;
            } else if ("gVaa3oPu".charAt(i2) != str2.charAt(i2)) {
                z = false;
                break;
            } else {
                i2++;
            }
        }
        String str3 = "";
        String str4 = str3;
        for (int i3 = 8; i3 < str.length(); i3++) {
            str4 = str4.concat(String.valueOf(str2.charAt(i3)));
        }
        int[] iArr = new int[2];
        iArr[1] = 8;
        iArr[0] = 11101;
        int[][] iArr2 = (int[][]) Array.newInstance(Integer.TYPE, iArr);
        int i4 = -1;
        int i5 = 0;
        for (int i6 = 0; i6 < str4.length(); i6++) {
            if (i6 % 7 == 0) {
                i4++;
                i5 = 0;
            }
            iArr2[i4][i5] = str4.charAt(i6) - '0';
            i5++;
        }
        int[] iArr3 = new int[11111];
        int i7 = 0;
        int i8 = 0;
        while (i7 <= i4) {
            int i9 = 6;
            int i10 = i;
            int i11 = i10;
            while (i9 >= 0) {
                i10 += iArr2[i7][i9] * ((int) Math.pow(2.0d, (double) i11));
                i11++;
                i9--;
                z = z;
            }
            boolean z2 = z;
            iArr3[i8] = i10;
            i7++;
            i8++;
            i = 0;
        }
        boolean z3 = z;
        for (int i12 = 0; i12 < i8; i12++) {
            str3 = str3.concat(String.valueOf((char) iArr3[i12]));
        }
        return (str4.length() % 7 != 0 || !z3) ? "Invalid Code" : str3;
    }

    public static final String OooOo00(Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        return (String) C7893HISPj7KHQ7.Wja3o2vx62("", C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_encoded_token, context));
    }

    public static boolean OooOo0O(EditText editText) {
        return editText.getInputType() != 0;
    }

    public static boolean OooOo0o(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static void OooOoO(String str) {
        if (Log.isLoggable("InstallReferrerClient", 2)) {
            Log.v("InstallReferrerClient", str);
        }
    }

    public static float OooOoO0(float f, float f2, float f3) {
        return (f3 * f2) + ((1.0f - f3) * f);
    }

    public static void OooOoOO(String str) {
        if (Log.isLoggable("InstallReferrerClient", 5)) {
            Log.w("InstallReferrerClient", str);
        }
    }

    public static C7705OooOOo OooOoo(String str) {
        int i;
        C8255OooO0o0.OooOOO0(str, "query");
        if (OooOO0.o00000(str) < 0) {
            C7705OooOOo.Wja3o2vx62.getClass();
            return C7706OooOOo0.HISPj7KHQ7();
        }
        C7706OooOOo0 oooOOo0 = C7705OooOOo.Wja3o2vx62;
        OooOo00 DxDJysLV5r = C8252OooO0OO.DxDJysLV5r();
        int o00000 = OooOO0.o00000(str);
        int i2 = 0;
        int i3 = 0;
        if (o00000 >= 0) {
            int i4 = 0;
            int i5 = 0;
            i = -1;
            while (true) {
                if (i4 == 1000) {
                    break;
                }
                char charAt = str.charAt(i5);
                if (charAt == '&') {
                    OooO0o0(DxDJysLV5r, str, i3, i, i5, false);
                    i3 = i5 + 1;
                    i4++;
                    i = -1;
                } else if (charAt == '=' && i == -1) {
                    i = i5;
                }
                if (i5 == o00000) {
                    i2 = i4;
                    break;
                }
                i5++;
            }
            return DxDJysLV5r.build();
        }
        i = -1;
        if (i2 != 1000) {
            OooO0o0(DxDJysLV5r, str, i3, i, str.length(), false);
        }
        return DxDJysLV5r.build();
    }

    public static void Oooo0(ImageView imageView, PorterDuff.Mode mode) {
        imageView.setImageTintMode(mode);
    }

    public static final void Oooo000(C7737BsUTWEAMAI bsUTWEAMAI, ByteBuffer byteBuffer) {
        C7750eyd3OXAZgV OoooOoO;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "<this>");
        while (true) {
            if (!byteBuffer.hasRemaining() || (OoooOoO = bsUTWEAMAI.OoooOoO()) == null) {
                break;
            }
            int remaining = byteBuffer.remaining();
            int OooO0O0 = OoooOoO.OooO0O0() - OoooOoO.OyIbF7L6XB();
            if (remaining < OooO0O0) {
                C6676OooO0o.o00000Oo(OoooOoO, byteBuffer, remaining);
                bsUTWEAMAI.o000000(OoooOoO.OyIbF7L6XB());
                break;
            }
            C6676OooO0o.o00000Oo(OoooOoO, byteBuffer, OooO0O0);
            bsUTWEAMAI.o0O0O00(OoooOoO);
        }
        if (byteBuffer.hasRemaining()) {
            throw new EOFException("Not enough data in packet to fill buffer: " + byteBuffer.remaining() + " more bytes required");
        }
    }

    public static final void Oooo00O(Context context, long j) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        int i = C7893HISPj7KHQ7.HISPj7KHQ7;
        C7893HISPj7KHQ7.eyd3OXAZgV(Long.valueOf(j), C3607eyd3OXAZgV.OooOo0o(R.string.pref_key_api_token_expire_time_in_millis, context));
    }

    public static void Oooo00o(ImageView imageView, ColorStateList colorStateList) {
        imageView.setImageTintList(colorStateList);
    }

    public static void Oooo0O0(Function2 function2, Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        try {
            C8576OyIbF7L6XB.Wja3o2vx62(Result.m4391constructorimpl(Unit.INSTANCE), C8275HISPj7KHQ7.Oooo0o0(C8275HISPj7KHQ7.OooOo00(function2, obj, eyd3oxazgv)), (Function1) null);
        } catch (Throwable th) {
            eyd3oxazgv.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th)));
            throw th;
        }
    }

    public static String Oooo0OO(char c) {
        String valueOf = String.valueOf(c);
        C8255OooO0o0.OooOO0O(valueOf, "null cannot be cast to non-null type java.lang.String");
        Locale locale = Locale.ROOT;
        String upperCase = valueOf.toUpperCase(locale);
        C8255OooO0o0.OooOO0o(upperCase, "toUpperCase(...)");
        if (upperCase.length() <= 1) {
            return String.valueOf(Character.toTitleCase(c));
        }
        if (c == 329) {
            return upperCase;
        }
        char charAt = upperCase.charAt(0);
        String substring = upperCase.substring(1);
        C8255OooO0o0.OooOO0o(substring, "substring(...)");
        String lowerCase = substring.toLowerCase(locale);
        C8255OooO0o0.OooOO0o(lowerCase, "toLowerCase(...)");
        return charAt + lowerCase;
    }

    public static final int Oooo0o(int i, int i2, CharSequence charSequence) {
        while (i < i2 && OooOo(charSequence.charAt(i))) {
            i++;
        }
        return i;
    }

    public static final int Oooo0o0(int i, int i2, CharSequence charSequence) {
        while (i2 > i && OooOo(charSequence.charAt(i2 - 1))) {
            i2--;
        }
        return i2;
    }

    public static void Oooo0oO(int i, C8939OooO00o oooO00o) {
        oooO00o.Wja3o2vx62((byte) (i >>> 24));
        oooO00o.Wja3o2vx62((byte) (i >>> 16));
        oooO00o.Wja3o2vx62((byte) (i >>> 8));
        oooO00o.Wja3o2vx62((byte) i);
    }

    public static final oOOO0O0O.o000000o.OooO0O0 Oooo0oo(float f) {
        return new eyd3OXAZgV(f, C0348OooO0Oo.eyd3OXAZgV() ? new ZIndexModifierKt$zIndex$$inlined$debugInspectorInfo$1(f) : C0348OooO0Oo.HISPj7KHQ7());
    }

    public static C1087DxDJysLV5r OyIbF7L6XB(int i, int i2, int i3, int i4) {
        if ((i4 & 4) != 0) {
            i3 = C1095OooOOo.Argb8888;
        }
        androidx.compose.ui.graphics.colorspace.Wja3o2vx62 OooOO0 = androidx.compose.ui.graphics.colorspace.HISPj7KHQ7.OooOO0();
        C8255OooO0o0.OooOOO0(OooOO0, "colorSpace");
        oOOO0O0O.o00oo000.OooO0O0.OooOooo(i3);
        return new C1087DxDJysLV5r(oOOO0O0O.o00000Oo.OyIbF7L6XB.eyd3OXAZgV(i, i2, i3, true, OooOO0));
    }

    public abstract void OooOoo0(C2091OooOoO0 oooOoO0, IOException iOException);

    /* renamed from: OooOooO */
    public C5461cWbN6pumKk eyd3OXAZgV(byte[] bArr) {
        return DxDJysLV5r(0, bArr.length, bArr);
    }

    public abstract C5461cWbN6pumKk OooOooo(char c);

    /* renamed from: SJowARcXwM */
    public C5461cWbN6pumKk R7N8DF4OVS(CharSequence charSequence, Charset charset) {
        return eyd3OXAZgV(charSequence.toString().getBytes(charset));
    }
}
