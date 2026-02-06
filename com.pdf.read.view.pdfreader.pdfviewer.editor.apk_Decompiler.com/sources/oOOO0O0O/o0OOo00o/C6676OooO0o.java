package oOOO0O0O.o0ooO00o;

import android.app.AppOpsManager;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.util.AttributeSet;
import android.widget.EdgeEffect;
import android.widget.ImageView;
import com.artifex.sonui.MainApp;
import com.artifex.sonui.editor.R;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.ironsource.dc;
import com.moloco.sdk.internal.publisher.w$a;
import com.moloco.sdk.internal.scheduling.Wja3o2vx62;
import com.moloco.sdk.internal.scheduling.d$a;
import com.moloco.sdk.publisher.MolocoInitStatus;
import com.moloco.sdk.publisher.MolocoInitializationListener;
import io.reactivex.internal.util.AtomicThrowable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Calendar;
import java.util.Date;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.Ooooo0o.C0902Wja3o2vx62;
import oOOO0O0O.o00000Oo.C1101OooOoO;
import oOOO0O0O.o00000Oo.C1106OooOooO;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00000Oo.OooOOO;
import oOOO0O0O.o00000Oo.cWbN6pumKk;
import oOOO0O0O.o00000o0.C1125DxDJysLV5r;
import oOOO0O0O.o00000o0.C1134eyd3OXAZgV;
import oOOO0O0O.o000OOO.R7N8DF4OVS;
import oOOO0O0O.o000OooO.C1506eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoOO0.C2465DxDJysLV5r;
import oOOO0O0O.o00o0Oo.C2807HISPj7KHQ7;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0OoOOoO.C5075OooOO0O;
import oOOO0O0O.oO0O0O.C7703OooOO0o;
import oOOO0O0O.oO0O0O.DxDJysLV5r;
import oOOO0O0O.oO0O0O.OooOO0;
import oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7;
import oOOO0O0O.oO0O0ooo.C7750eyd3OXAZgV;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0o0O00.C8090BsUTWEAMAI;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI;
import oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8830OooOOoo;
import oOOO0O0O.oO0oooOo.C8834OooOo0O;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.oOOO00oo.C9200eyd3OXAZgV;
import oOOO0O0O.oOOO0oO.C9233HISPj7KHQ7;
import oOOO0O0O.oOOOO00.C9240HISPj7KHQ7;
import oOOO0O0O.oOOOO000.C9241HISPj7KHQ7;
import oOOO0O0O.oOOOO000.C9242Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOooo0o.C3509OooOoO;
import oOOO0O0O.oOooo0o.C3510OooOoO0;
import okhttp3.internal.ws.WebSocketProtocol;
import org.json.JSONException;
import org.json.JSONObject;
import org.koin.androidx.scope.ScopeViewModel;

/* renamed from: oOOO0O0O.o0ooO00o.OooO0o  reason: case insensitive filesystem */
public abstract class C6676OooO0o implements Encoder, C8535Wja3o2vx62 {
    public static final long OooOo(float f, float f2, float f3, float f4, C1125DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "colorSpace");
        float BsUTWEAMAI = dxDJysLV5r.BsUTWEAMAI(0);
        if (f <= dxDJysLV5r.DxDJysLV5r(0) && BsUTWEAMAI <= f) {
            float BsUTWEAMAI2 = dxDJysLV5r.BsUTWEAMAI(1);
            if (f2 <= dxDJysLV5r.DxDJysLV5r(1) && BsUTWEAMAI2 <= f2) {
                float BsUTWEAMAI3 = dxDJysLV5r.BsUTWEAMAI(2);
                if (f3 <= dxDJysLV5r.DxDJysLV5r(2) && BsUTWEAMAI3 <= f3 && 0.0f <= f4 && f4 <= 1.0f) {
                    if (dxDJysLV5r.SJowARcXwM()) {
                        long j = (((long) ((((((int) ((f * 255.0f) + 0.5f)) << 16) | (((int) ((f4 * 255.0f) + 0.5f)) << 24)) | (((int) ((f2 * 255.0f) + 0.5f)) << 8)) | ((int) ((f3 * 255.0f) + 0.5f)))) & 4294967295L) << 32;
                        int i = OooOO0O.HISPj7KHQ7;
                        return j;
                    } else if (dxDJysLV5r.Wja3o2vx62() == 3) {
                        int eyd3OXAZgV = dxDJysLV5r.eyd3OXAZgV();
                        if (eyd3OXAZgV != -1) {
                            short HISPj7KHQ7 = OooOOO.HISPj7KHQ7(f);
                            short HISPj7KHQ72 = OooOOO.HISPj7KHQ7(f2);
                            short HISPj7KHQ73 = OooOOO.HISPj7KHQ7(f3);
                            long max = ((((long) HISPj7KHQ72) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 32) | ((((long) HISPj7KHQ7) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 48) | ((((long) HISPj7KHQ73) & WebSocketProtocol.PAYLOAD_SHORT_MAX) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f4, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) eyd3OXAZgV) & 63);
                            int i2 = OooOO0O.HISPj7KHQ7;
                            return max;
                        }
                        throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces".toString());
                    } else {
                        throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components".toString());
                    }
                }
            }
        }
        throw new IllegalArgumentException(("red = " + f + ", green = " + f2 + ", blue = " + f3 + ", alpha = " + f4 + " outside the range for " + dxDJysLV5r).toString());
    }

    public static final long OooOoO(long j) {
        long j2 = (j & 4294967295L) << 32;
        int i = OooOO0O.HISPj7KHQ7;
        return j2;
    }

    public static final long OooOoO0(int i) {
        long j = ((long) i) << 32;
        int i2 = OooOO0O.HISPj7KHQ7;
        return j;
    }

    public static SJowARcXwM OooOoOO(String str) {
        try {
            return new SJowARcXwM(C8258OooOO0.BsUTWEAMAI(new JSONObject(str).getJSONObject("mcfg")), 2);
        } catch (NullPointerException e) {
            throw new JSONException(e.getMessage());
        }
    }

    public static final void OooOoo(MolocoInitializationListener molocoInitializationListener, MolocoInitStatus molocoInitStatus) {
        C8255OooO0o0.OooOOO0(molocoInitializationListener, "<this>");
        C8255OooO0o0.OooOOO0(molocoInitStatus, "initStatus");
        w$a w_a = new w$a(molocoInitializationListener, molocoInitStatus);
        C8577R7N8DF4OVS r7n8df4ovs = Wja3o2vx62.HISPj7KHQ7;
        HISPj7KHQ7.SJowARcXwM(Wja3o2vx62.HISPj7KHQ7, (C9869SJowARcXwM) null, (CoroutineStart) null, new d$a(w_a, (C9872eyd3OXAZgV<? super d$a>) null), 3);
    }

    /* JADX WARNING: Removed duplicated region for block: B:160:0x041b  */
    /* JADX WARNING: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0087  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0118  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0123  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void OooOoo0(long r43, long r45, oOOO0O0O.o000000o.OooO0O0 r47, float r48, float r49, kotlin.jvm.functions.Function0 r50, androidx.lifecycle.LifecycleOwner r51, oOOO0O0O.oO0oOoO0.C8365OooOo0 r52, int r53, int r54, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r55, int r56, int r57) {
        /*
            r8 = r50
            r12 = r54
            r13 = r56
            r14 = r57
            java.lang.String r0 = "onTimerFinish"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r0)
            r6 = r55
            androidx.compose.runtime.DxDJysLV5r r6 = (androidx.compose.runtime.DxDJysLV5r) r6
            r0 = 806078257(0x300bc731, float:5.0850973E-10)
            r6.o0ooOOo(r0)
            r0 = r14 & 1
            if (r0 == 0) goto L_0x0020
            r0 = r13 | 6
            r9 = r43
            goto L_0x0032
        L_0x0020:
            r0 = r13 & 14
            r9 = r43
            if (r0 != 0) goto L_0x0031
            boolean r0 = r6.OooO0o(r9)
            if (r0 == 0) goto L_0x002e
            r0 = 4
            goto L_0x002f
        L_0x002e:
            r0 = 2
        L_0x002f:
            r0 = r0 | r13
            goto L_0x0032
        L_0x0031:
            r0 = r13
        L_0x0032:
            r1 = r14 & 2
            if (r1 == 0) goto L_0x003b
            r0 = r0 | 48
            r4 = r45
            goto L_0x004d
        L_0x003b:
            r1 = r13 & 112(0x70, float:1.57E-43)
            r4 = r45
            if (r1 != 0) goto L_0x004d
            boolean r1 = r6.OooO0o(r4)
            if (r1 == 0) goto L_0x004a
            r1 = 32
            goto L_0x004c
        L_0x004a:
            r1 = 16
        L_0x004c:
            r0 = r0 | r1
        L_0x004d:
            r1 = r14 & 4
            if (r1 == 0) goto L_0x0056
            r0 = r0 | 384(0x180, float:5.38E-43)
        L_0x0053:
            r2 = r47
            goto L_0x0068
        L_0x0056:
            r2 = r13 & 896(0x380, float:1.256E-42)
            if (r2 != 0) goto L_0x0053
            r2 = r47
            boolean r3 = r6.OooO0oO(r2)
            if (r3 == 0) goto L_0x0065
            r3 = 256(0x100, float:3.59E-43)
            goto L_0x0067
        L_0x0065:
            r3 = 128(0x80, float:1.794E-43)
        L_0x0067:
            r0 = r0 | r3
        L_0x0068:
            r3 = r14 & 8
            if (r3 == 0) goto L_0x0071
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L_0x006e:
            r7 = r48
            goto L_0x0083
        L_0x0071:
            r7 = r13 & 7168(0x1c00, float:1.0045E-41)
            if (r7 != 0) goto L_0x006e
            r7 = r48
            boolean r11 = r6.OooO0Oo(r7)
            if (r11 == 0) goto L_0x0080
            r11 = 2048(0x800, float:2.87E-42)
            goto L_0x0082
        L_0x0080:
            r11 = 1024(0x400, float:1.435E-42)
        L_0x0082:
            r0 = r0 | r11
        L_0x0083:
            r11 = r14 & 16
            if (r11 == 0) goto L_0x008c
            r0 = r0 | 24576(0x6000, float:3.4438E-41)
        L_0x0089:
            r15 = r49
            goto L_0x00a1
        L_0x008c:
            r15 = 57344(0xe000, float:8.0356E-41)
            r15 = r15 & r13
            if (r15 != 0) goto L_0x0089
            r15 = r49
            boolean r16 = r6.OooO0Oo(r15)
            if (r16 == 0) goto L_0x009d
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L_0x009f
        L_0x009d:
            r16 = 8192(0x2000, float:1.14794E-41)
        L_0x009f:
            r0 = r0 | r16
        L_0x00a1:
            r16 = r14 & 32
            if (r16 == 0) goto L_0x00aa
            r16 = 196608(0x30000, float:2.75506E-40)
        L_0x00a7:
            r0 = r0 | r16
            goto L_0x00bc
        L_0x00aa:
            r16 = 458752(0x70000, float:6.42848E-40)
            r16 = r13 & r16
            if (r16 != 0) goto L_0x00bc
            boolean r16 = r6.OooO0oO(r8)
            if (r16 == 0) goto L_0x00b9
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L_0x00a7
        L_0x00b9:
            r16 = 65536(0x10000, float:9.18355E-41)
            goto L_0x00a7
        L_0x00bc:
            r16 = r14 & 64
            if (r16 == 0) goto L_0x00c4
            r17 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 | r17
        L_0x00c4:
            r2 = r14 & 128(0x80, float:1.794E-43)
            if (r2 == 0) goto L_0x00cc
            r17 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 | r17
        L_0x00cc:
            r4 = r14 & 256(0x100, float:3.59E-43)
            if (r4 == 0) goto L_0x00d6
            r4 = 100663296(0x6000000, float:2.4074124E-35)
            r0 = r0 | r4
            r5 = r53
            goto L_0x00e9
        L_0x00d6:
            r4 = 234881024(0xe000000, float:1.5777218E-30)
            r4 = r4 & r13
            r5 = r53
            if (r4 != 0) goto L_0x00e9
            boolean r4 = r6.OooO0o0(r5)
            if (r4 == 0) goto L_0x00e6
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            goto L_0x00e8
        L_0x00e6:
            r4 = 33554432(0x2000000, float:9.403955E-38)
        L_0x00e8:
            r0 = r0 | r4
        L_0x00e9:
            r4 = r14 & 512(0x200, float:7.175E-43)
            if (r4 == 0) goto L_0x00f1
            r4 = 805306368(0x30000000, float:4.656613E-10)
        L_0x00ef:
            r0 = r0 | r4
            goto L_0x0102
        L_0x00f1:
            r4 = 1879048192(0x70000000, float:1.58456325E29)
            r4 = r4 & r13
            if (r4 != 0) goto L_0x0102
            boolean r4 = r6.OooO0o0(r12)
            if (r4 == 0) goto L_0x00ff
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            goto L_0x00ef
        L_0x00ff:
            r4 = 268435456(0x10000000, float:2.5243549E-29)
            goto L_0x00ef
        L_0x0102:
            r4 = r14 & 192(0xc0, float:2.69E-43)
            r5 = 192(0xc0, float:2.69E-43)
            if (r4 != r5) goto L_0x0123
            r4 = 1533916891(0x5b6db6db, float:6.6910621E16)
            r4 = r4 & r0
            r5 = 306783378(0x12492492, float:6.3469493E-28)
            if (r4 != r5) goto L_0x0123
            boolean r4 = r6.OoooO0()
            if (r4 != 0) goto L_0x0118
            goto L_0x0123
        L_0x0118:
            r6.o0OoOo0()
            r5 = r47
            r9 = r51
            r10 = r52
            goto L_0x0414
        L_0x0123:
            r6.o00O0O()
            r4 = r13 & 1
            oOOO0O0O.o000000o.OyIbF7L6XB r5 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            r17 = r5
            r5 = 0
            r18 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r19 = -3670017(0xffffffffffc7ffff, float:NaN)
            if (r4 == 0) goto L_0x0156
            boolean r4 = r6.Oooo0oO()
            if (r4 == 0) goto L_0x013c
            goto L_0x0156
        L_0x013c:
            r6.o0OoOo0()
            if (r16 == 0) goto L_0x0143
            r0 = r0 & r19
        L_0x0143:
            if (r2 == 0) goto L_0x0147
            r0 = r0 & r18
        L_0x0147:
            r4 = r51
            r3 = r52
            r22 = r0
            r39 = r7
            r11 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r7 = r47
            goto L_0x01ba
        L_0x0156:
            if (r1 == 0) goto L_0x015b
            r1 = r17
            goto L_0x015d
        L_0x015b:
            r1 = r47
        L_0x015d:
            if (r3 == 0) goto L_0x0162
            r3 = 7
            float r3 = (float) r3
            goto L_0x0163
        L_0x0162:
            r3 = r7
        L_0x0163:
            if (r11 == 0) goto L_0x0169
            r4 = 30
            float r4 = (float) r4
            goto L_0x016a
        L_0x0169:
            r4 = r15
        L_0x016a:
            if (r16 == 0) goto L_0x0179
            oOOO0O0O.o00oO0o.OoooOo0 r7 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalLifecycleOwner()
            java.lang.Object r7 = r6.OooOOOO(r7)
            androidx.lifecycle.LifecycleOwner r7 = (androidx.lifecycle.LifecycleOwner) r7
            r0 = r0 & r19
            goto L_0x017b
        L_0x0179:
            r7 = r51
        L_0x017b:
            if (r2 == 0) goto L_0x01ae
            r2 = 773894976(0x2e20b340, float:3.6538994E-11)
            r11 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            java.lang.Object r2 = oOOO0O0O.OoooOoo.C0810OooO0o.cWbN6pumKk(r6, r2, r11)
            java.lang.Object r15 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r15) goto L_0x0197
            kotlin.coroutines.EmptyCoroutineContext r2 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            oOOO0O0O.oO0oo00O.R7N8DF4OVS r2 = oOOO0O0O.o00oO0o.C3017OooOo.SJowARcXwM(r2, r6)
            androidx.compose.runtime.R7N8DF4OVS r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.DxDJysLV5r(r2, r6)
        L_0x0197:
            r6.OooOo(r5)
            androidx.compose.runtime.R7N8DF4OVS r2 = (androidx.compose.runtime.R7N8DF4OVS) r2
            oOOO0O0O.oO0oOoO0.OooOo0 r2 = r2.eyd3OXAZgV()
            r6.OooOo(r5)
            r0 = r0 & r18
            r22 = r0
            r39 = r3
            r15 = r4
            r4 = r7
            r7 = r1
            r3 = r2
            goto L_0x01ba
        L_0x01ae:
            r11 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r22 = r0
            r39 = r3
            r15 = r4
            r4 = r7
            r3 = r52
            r7 = r1
        L_0x01ba:
            r6.OooOoO0()
            r2 = 1157296644(0x44faf204, float:2007.563)
            r6.o0ooOO0(r2)
            boolean r0 = r6.OooO0oO(r4)
            java.lang.Object r1 = r6.OooooOo()
            if (r0 != 0) goto L_0x01d3
            java.lang.Object r0 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r0) goto L_0x01de
        L_0x01d3:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            oOOO0O0O.o00oO0o.Oooo00o r1 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r0, r1)
            r6.o000000(r1)
        L_0x01de:
            r6.OooOo(r5)
            oOOO0O0O.o00oO0o.Oooo0oO r1 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r1
            java.lang.Object[] r0 = new java.lang.Object[r5]
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$g r16 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$g.a
            r18 = 6
            r19 = 0
            r20 = 3080(0xc08, float:4.316E-42)
            r47 = r1
            r1 = r19
            r11 = r2
            r2 = r16
            r11 = r3
            r3 = r6
            r40 = r4
            r4 = r20
            r10 = r17
            r9 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r5 = r18
            java.lang.Object r0 = androidx.compose.runtime.saveable.Wja3o2vx62.Wja3o2vx62(r0, r1, r2, r3, r4, r5)
            oOOO0O0O.o00oO0o.Oooo0oO r0 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r0
            double r1 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OoooOoO(r54)
            float r1 = (float) r1
            double r2 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OoooOoO(r53)
            float r2 = (float) r2
            float r1 = r1 / r2
            java.lang.Object r2 = r0.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r2 = Oooo0o(r1, r2)
            r6.o0ooOO0(r9)
            java.lang.Object r1 = r6.OooooOo()
            java.lang.Object r3 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r3) goto L_0x0234
            androidx.compose.animation.core.HISPj7KHQ7 r1 = oOOO0O0O.o00O0O.SJowARcXwM.Wja3o2vx62(r2)
            r6.o000000(r1)
        L_0x0234:
            r9 = 0
            r6.OooOo(r9)
            r5 = r1
            androidx.compose.animation.core.HISPj7KHQ7 r5 = (androidx.compose.animation.core.HISPj7KHQ7) r5
            java.lang.Object r1 = r5.OooO00o()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0.setValue(r1)
            java.lang.Object r0 = r47.getValue()
            r4 = r0
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.booleanValue()
            oOOO0O0O.oO0oO00o.OooO0oO r3 = new oOOO0O0O.oO0oO00o.OooO0oO
            r3.<init>(r12)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$a r1 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$a
            r16 = 0
            r0 = r1
            r9 = r1
            r1 = r5
            r41 = r3
            r3 = r54
            r13 = r4
            r4 = r47
            r14 = r5
            r5 = r16
            r0.<init>(r1, r2, r3, r4, r5)
            r0 = r41
            oOOO0O0O.o00oO0o.C3017OooOo.DxDJysLV5r(r13, r0, r9, r6)
            oOOO0O0O.oO0oO00o.OooO0oO r0 = new oOOO0O0O.oO0oO00o.OooO0oO
            r0.<init>(r12)
            oOOO0O0O.oO0oO00o.OooO0oO r1 = new oOOO0O0O.oO0oO00o.OooO0oO
            r1.<init>(r12)
            r2 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r6.o0ooOO0(r2)
            boolean r1 = r6.OooO0oO(r1)
            boolean r2 = r6.OooO0oO(r8)
            r1 = r1 | r2
            java.lang.Object r2 = r6.OooooOo()
            r3 = 0
            if (r1 != 0) goto L_0x029d
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r2 != r1) goto L_0x029b
            goto L_0x029d
        L_0x029b:
            r1 = 0
            goto L_0x02a6
        L_0x029d:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$b r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$b
            r2.<init>(r12, r8, r3)
            r6.o000000(r2)
            goto L_0x029b
        L_0x02a6:
            r6.OooOo(r1)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            oOOO0O0O.o00oO0o.C3017OooOo.BsUTWEAMAI(r0, r2, r6)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$RewardedCountDownTimer$3 r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$RewardedCountDownTimer$3
            r2 = r47
            r1 = r40
            r0.<init>(r1, r11, r14, r2)
            oOOO0O0O.o00oO0o.C3017OooOo.Wja3o2vx62(r1, r0, r6)
            oOOO0O0O.o000000o.DxDJysLV5r r0 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.BsUTWEAMAI()
            oOOO0O0O.o000000o.OooO0O0 r2 = androidx.compose.foundation.layout.OooO.OooO0O0(r7, r15)
            r4 = 20
            float r4 = (float) r4
            oOOO0O0O.ooOO.R7N8DF4OVS r4 = oOOO0O0O.ooOO.C3551cWbN6pumKk.HISPj7KHQ7(r4)
            oOOO0O0O.o000000o.OooO0O0 r2 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOOoo(r2, r4)
            long r4 = oOOO0O0O.o00000Oo.OooOO0O.White
            r9 = 1063675494(0x3f666666, float:0.9)
            long r4 = oOOO0O0O.o00000Oo.OooOO0O.OyIbF7L6XB(r4, r9)
            oOOO0O0O.ooOO.R7N8DF4OVS r9 = oOOO0O0O.ooOO.C3551cWbN6pumKk.Wja3o2vx62()
            oOOO0O0O.o000000o.OooO0O0 r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0OO(r2, r4, r9)
            r4 = 1157296644(0x44faf204, float:2007.563)
            r6.o0ooOO0(r4)
            java.lang.String r4 = "timer_container"
            boolean r5 = r6.OooO0oO(r4)
            java.lang.Object r9 = r6.OooooOo()
            if (r5 != 0) goto L_0x02fb
            java.lang.Object r5 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r9 != r5) goto L_0x02f9
            goto L_0x02fb
        L_0x02f9:
            r4 = 0
            goto L_0x0304
        L_0x02fb:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$c r9 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$c
            r9.<init>(r4)
            r6.o000000(r9)
            goto L_0x02f9
        L_0x0304:
            r6.OooOo(r4)
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            oOOO0O0O.o000000o.OooO0O0 r2 = androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(r2, r4, r9)
            r5 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            r6.o0ooOO0(r5)
            oOOO0O0O.o0000OO.OooOOO0 r0 = androidx.compose.foundation.layout.BsUTWEAMAI.eyd3OXAZgV(r0, r4, r6)
            r4 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.Object r4 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.R7N8DF4OVS(r6, r4)
            oOOO0O0O.o000Ooo.Wja3o2vx62 r4 = (oOOO0O0O.o000Ooo.C1491Wja3o2vx62) r4
            oOOO0O0O.o00oO0o.OoooOo0 r5 = androidx.compose.ui.platform.OooO0O0.OooO00o()
            java.lang.Object r5 = r6.OooOOOO(r5)
            androidx.compose.ui.unit.LayoutDirection r5 = (androidx.compose.ui.unit.LayoutDirection) r5
            oOOO0O0O.o00oO0o.OoooOo0 r9 = androidx.compose.ui.platform.OooO0O0.OooO0o0()
            java.lang.Object r9 = r6.OooOOOO(r9)
            oOOO0O0O.o0000Oo0.o00O0O r9 = (oOOO0O0O.o0000Oo0.o00O0O) r9
            androidx.compose.ui.node.HISPj7KHQ7 r13 = oOOO0O0O.o0000OOo.C1197HISPj7KHQ7.cWbN6pumKk
            r13.getClass()
            kotlin.jvm.functions.Function0 r13 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7()
            androidx.compose.runtime.internal.HISPj7KHQ7 r2 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(r2)
            oOOO0O0O.o00oO0o.DxDJysLV5r r3 = r6.Oooo00O()
            boolean r3 = r3 instanceof oOOO0O0O.o00oO0o.C2996DxDJysLV5r
            if (r3 == 0) goto L_0x043a
            r6.o0OOO0o()
            boolean r3 = r6.Oooo()
            if (r3 == 0) goto L_0x0356
            r6.OooOOOo(r13)
            goto L_0x0359
        L_0x0356:
            r6.o00000()
        L_0x0359:
            kotlin.jvm.functions.Function2 r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO(r6, r6, r0, r6, r4)
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r5, r0, r6)
            kotlin.jvm.functions.Function2 r0 = androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS()
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(r9, r0, r6)
            r6.OooOo0o()
            oOOO0O0O.o00oO0o.o0OoOo0 r0 = new oOOO0O0O.o00oO0o.o0OoOo0
            r0.<init>(r6)
            r3 = 2058660585(0x7ab4aae9, float:4.6903995E35)
            r4 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOOo(r4, r2, r0, r6, r3)
            r0 = -2137368960(0xffffffff809a5680, float:-1.4173697E-38)
            r6.o0ooOO0(r0)
            oOOO0O0O.o000000o.OooO0O0 r0 = androidx.compose.foundation.layout.OooO.BsUTWEAMAI(r10)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$d r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$d
            r4 = r15
            r15 = r2
            r16 = r43
            r18 = r39
            r19 = r14
            r20 = r45
            r15.<init>(r16, r18, r19, r20)
            r3 = 6
            androidx.compose.foundation.eyd3OXAZgV.HISPj7KHQ7(r0, r2, r6, r3)
            java.lang.String r15 = java.lang.Integer.toUnsignedString(r54)
            oOOO0O0O.o00oO0o.OoooOo0 r0 = androidx.compose.material.C0345OooooOo.Wja3o2vx62()
            java.lang.Object r0 = r6.OooOOOO(r0)
            oOOO0O0O.o00Ooo.o00o0O r0 = (oOOO0O0O.o00Ooo.C2613o00o0O) r0
            oOOO0O0O.o0000o0O.OooOOO r34 = r0.eyd3OXAZgV()
            long r19 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.HISPj7KHQ7.Wja3o2vx62
            int r0 = oOOO0O0O.o000O0o.cWbN6pumKk.Center
            r2 = 1157296644(0x44faf204, float:2007.563)
            r6.o0ooOO0(r2)
            java.lang.String r2 = "countdown_timer_text"
            boolean r3 = r6.OooO0oO(r2)
            java.lang.Object r5 = r6.OooooOo()
            if (r3 != 0) goto L_0x03c6
            java.lang.Object r3 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r5 != r3) goto L_0x03c4
            goto L_0x03c6
        L_0x03c4:
            r2 = 0
            goto L_0x03cf
        L_0x03c6:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$e r5 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$e
            r5.<init>(r2)
            r6.o000000(r5)
            goto L_0x03c4
        L_0x03cf:
            r6.OooOo(r2)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            oOOO0O0O.o000000o.OooO0O0 r16 = androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(r10, r2, r5)
            oOOO0O0O.o000O0o.cWbN6pumKk r2 = new oOOO0O0O.o000O0o.cWbN6pumKk
            r2.<init>(r0)
            int r0 = r22 << 3
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r36 = r0
            r32 = 1
            r33 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r28 = 0
            r30 = 0
            r31 = 0
            r37 = 3072(0xc00, float:4.305E-42)
            r38 = 24048(0x5df0, float:3.3698E-41)
            r17 = r45
            r27 = r2
            r35 = r6
            androidx.compose.material.C0341Ooooo00.eyd3OXAZgV(r15, r16, r17, r19, r21, r22, r23, r24, r26, r27, r28, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            r0 = 1
            r2 = 0
            oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOoo(r6, r2, r2, r0, r2)
            r6.OooOo(r2)
            r9 = r1
            r15 = r4
            r5 = r7
            r10 = r11
            r7 = r39
        L_0x0414:
            androidx.compose.runtime.OooO0Oo r14 = r6.OooOoo0()
            if (r14 != 0) goto L_0x041b
            goto L_0x0439
        L_0x041b:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$f r13 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.RewardedCountDownTimerKt$f
            r0 = r13
            r1 = r43
            r3 = r45
            r6 = r7
            r7 = r15
            r8 = r50
            r11 = r53
            r12 = r54
            r15 = r13
            r13 = r56
            r42 = r14
            r14 = r57
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0 = r42
            r0.OooOoO0(r15)
        L_0x0439:
            return
        L_0x043a:
            oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO00o.C6676OooO0o.OooOoo0(long, long, oOOO0O0O.o000000o.OooO0O0, float, float, kotlin.jvm.functions.Function0, androidx.lifecycle.LifecycleOwner, oOOO0O0O.oO0oOoO0.OooOo0, int, int, oOOO0O0O.o00oO0o.cWbN6pumKk, int, int):void");
    }

    public static void OooOooO(StringBuffer stringBuffer, oOOO0O0O.oOO00OO0.Wja3o2vx62 wja3o2vx62, Hashtable hashtable) {
        if (wja3o2vx62.OooO0Oo()) {
            oOOO0O0O.oOO00OO0.HISPj7KHQ7[] OooO0OO = wja3o2vx62.OooO0OO();
            boolean z = true;
            for (int i = 0; i != OooO0OO.length; i++) {
                if (z) {
                    z = false;
                } else {
                    stringBuffer.append('+');
                }
                OooOooo(stringBuffer, OooO0OO[i], hashtable);
            }
        } else if (wja3o2vx62.OooO00o() != null) {
            OooOooo(stringBuffer, wja3o2vx62.OooO00o(), hashtable);
        }
    }

    public static void OooOooo(StringBuffer stringBuffer, oOOO0O0O.oOO00OO0.HISPj7KHQ7 hISPj7KHQ7, Hashtable hashtable) {
        String str = (String) hashtable.get(hISPj7KHQ7.OooO0O0());
        if (str == null) {
            str = hISPj7KHQ7.OooO0O0().OooOOO();
        }
        stringBuffer.append(str);
        stringBuffer.append(dc.T);
        stringBuffer.append(o0000oO(hISPj7KHQ7.OooO0OO()));
    }

    public static float Oooo(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static final String Oooo0(String str) {
        if (str.length() == 0) {
            return "";
        }
        if (Character.isUpperCase(str.charAt(0))) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(Character.toUpperCase(str.charAt(0)));
        String substring = str.substring(1);
        C8255OooO0o0.OooOO0o(substring, "substring(...)");
        sb.append(substring);
        return sb.toString();
    }

    public static final int Oooo000(int i, int[] iArr) {
        int length = iArr.length - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (i2 + length) >>> 1;
            int i4 = iArr[i3];
            if (i > i4) {
                i2 = i3 + 1;
            } else if (i >= i4) {
                return i3;
            } else {
                length = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0013, code lost:
        r1 = io.ktor.http.Wja3o2vx62.cWbN6pumKk(r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.List Oooo00O(oOOO0O0O.oO0O0O.OooOO0O r1) {
        /*
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            oOOO0O0O.oO0O0O.OooO0oO r1 = r1.HISPj7KHQ7()
            java.lang.String r0 = oOOO0O0O.oO0O0O.OooOO0.DxDJysLV5r()
            java.lang.String r1 = r1.eyd3OXAZgV(r0)
            if (r1 == 0) goto L_0x0019
            java.util.List r1 = io.ktor.http.Wja3o2vx62.cWbN6pumKk(r1)
            if (r1 != 0) goto L_0x001b
        L_0x0019:
            kotlin.collections.EmptyList r1 = kotlin.collections.EmptyList.INSTANCE
        L_0x001b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo00O(oOOO0O0O.oO0O0O.OooOO0O):java.util.List");
    }

    public static String Oooo00o(C8877cWbN6pumKk cwbn6pumkk) {
        String o0000oO = o0000oO(cwbn6pumkk);
        if (o0000oO.length() > 0 && o0000oO.charAt(0) == '#') {
            try {
                C8825OooOOO0 OooO0oo = C8825OooOOO0.OooO0oo(C9200eyd3OXAZgV.Wja3o2vx62(o0000oO.length() - 1, o0000oO));
                if (OooO0oo instanceof C8830OooOOoo) {
                    o0000oO = ((C8830OooOOoo) OooO0oo).R7N8DF4OVS();
                }
            } catch (IOException e) {
                throw new IllegalStateException("unknown encoding in name: " + e);
            }
        }
        String DxDJysLV5r = OooO00o.DxDJysLV5r(o0000oO);
        int length = DxDJysLV5r.length();
        if (length < 2) {
            return DxDJysLV5r;
        }
        int i = length - 1;
        int i2 = 0;
        while (i2 < i && DxDJysLV5r.charAt(i2) == '\\' && DxDJysLV5r.charAt(i2 + 1) == ' ') {
            i2 += 2;
        }
        int i3 = i2 + 1;
        int i4 = i;
        while (i4 > i3 && DxDJysLV5r.charAt(i4 - 1) == '\\' && DxDJysLV5r.charAt(i4) == ' ') {
            i4 -= 2;
        }
        if (i2 > 0 || i4 < i) {
            DxDJysLV5r = DxDJysLV5r.substring(i2, i4 + 1);
        }
        if (DxDJysLV5r.indexOf("  ") < 0) {
            return DxDJysLV5r;
        }
        StringBuffer stringBuffer = new StringBuffer();
        char charAt = DxDJysLV5r.charAt(0);
        stringBuffer.append(charAt);
        for (int i5 = 1; i5 < DxDJysLV5r.length(); i5++) {
            char charAt2 = DxDJysLV5r.charAt(i5);
            if (charAt != ' ' || charAt2 != ' ') {
                stringBuffer.append(charAt2);
                charAt = charAt2;
            }
        }
        return stringBuffer.toString();
    }

    public static final Charset Oooo0O0(oOOO0O0O.oO0O0O.OooOO0O oooOO0O) {
        DxDJysLV5r dxDJysLV5r;
        C8255OooO0o0.OooOOO0(oooOO0O, "<this>");
        String eyd3OXAZgV = oooOO0O.HISPj7KHQ7().eyd3OXAZgV(OooOO0.OyIbF7L6XB());
        if (eyd3OXAZgV != null) {
            int i = DxDJysLV5r.HISPj7KHQ7;
            dxDJysLV5r = C3595DxDJysLV5r.Oooo0o0(eyd3OXAZgV);
        } else {
            dxDJysLV5r = null;
        }
        if (dxDJysLV5r != null) {
            return C4651Wja3o2vx62.OooOO0(dxDJysLV5r);
        }
        return null;
    }

    public static int Oooo0OO(Context context, String str) {
        int i;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) == -1) {
            return -1;
        }
        String permissionToOp = AppOpsManager.permissionToOp(str);
        if (permissionToOp != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            int myUid2 = Process.myUid();
            String packageName2 = context.getPackageName();
            Class cls = AppOpsManager.class;
            if (myUid2 != myUid || !Objects.equals(packageName2, packageName)) {
                i = ((AppOpsManager) context.getSystemService(cls)).noteProxyOpNoThrow(permissionToOp, packageName);
            } else if (Build.VERSION.SDK_INT >= 29) {
                AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(cls);
                int i2 = 1;
                i = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(permissionToOp, Binder.getCallingUid(), packageName);
                if (i == 0) {
                    String cWbN6pumKk = R7N8DF4OVS.cWbN6pumKk(context);
                    if (appOpsManager != null) {
                        i2 = appOpsManager.checkOpNoThrow(permissionToOp, myUid, cWbN6pumKk);
                    }
                    i = i2;
                }
            } else {
                i = ((AppOpsManager) context.getSystemService(cls)).noteProxyOpNoThrow(permissionToOp, packageName);
            }
            if (i != 0) {
                return -2;
            }
        }
        return 0;
    }

    public static float Oooo0o(float f, float f2) {
        return f > f2 ? f2 : f;
    }

    public static float Oooo0o0(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    public static long Oooo0oO(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static double Oooo0oo(double d, double d2, double d3) {
        if (d2 <= d3) {
            return d < d2 ? d2 : d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static Comparable OoooO(Comparable comparable, C8295BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "range");
        C8296DxDJysLV5r dxDJysLV5r = (C8296DxDJysLV5r) bsUTWEAMAI;
        if (!dxDJysLV5r.DxDJysLV5r()) {
            return (!dxDJysLV5r.BsUTWEAMAI(comparable, dxDJysLV5r.eyd3OXAZgV()) || dxDJysLV5r.BsUTWEAMAI(dxDJysLV5r.eyd3OXAZgV(), comparable)) ? (!dxDJysLV5r.BsUTWEAMAI(dxDJysLV5r.Wja3o2vx62(), comparable) || dxDJysLV5r.BsUTWEAMAI(comparable, dxDJysLV5r.Wja3o2vx62())) ? comparable : dxDJysLV5r.Wja3o2vx62() : dxDJysLV5r.eyd3OXAZgV();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + bsUTWEAMAI + '.');
    }

    public static int OoooO0(int i, C8302SJowARcXwM sJowARcXwM) {
        if (sJowARcXwM instanceof C8295BsUTWEAMAI) {
            return ((Number) OoooO(Integer.valueOf(i), (C8295BsUTWEAMAI) sJowARcXwM)).intValue();
        }
        if (!sJowARcXwM.isEmpty()) {
            return i < sJowARcXwM.OooO0O0().intValue() ? sJowARcXwM.OooO0O0().intValue() : i > sJowARcXwM.OooO00o().intValue() ? sJowARcXwM.OooO00o().intValue() : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + sJowARcXwM + '.');
    }

    public static int OoooO00(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static long OoooO0O(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO(C0810OooO0o.OooOO0o("Cannot coerce value to an empty range: maximum ", " is less than minimum ", j3), j2, '.'));
    }

    public static final long OoooOO0(long j, long j2) {
        float f;
        float f2;
        long SJowARcXwM = OooOO0O.SJowARcXwM(j, OooOO0O.OooO0Oo(j2));
        float OooO0O0 = OooOO0O.OooO0O0(j2);
        float OooO0O02 = OooOO0O.OooO0O0(SJowARcXwM);
        float f3 = 1.0f - OooO0O02;
        float f4 = (OooO0O0 * f3) + OooO0O02;
        float OooO0o = OooOO0O.OooO0o(SJowARcXwM);
        float OooO0o2 = OooOO0O.OooO0o(j2);
        float f5 = 0.0f;
        int i = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
        if (i == 0) {
            f = 0.0f;
        } else {
            f = (((OooO0o2 * OooO0O0) * f3) + (OooO0o * OooO0O02)) / f4;
        }
        float OooO0o0 = OooOO0O.OooO0o0(SJowARcXwM);
        float OooO0o02 = OooOO0O.OooO0o0(j2);
        if (i == 0) {
            f2 = 0.0f;
        } else {
            f2 = (((OooO0o02 * OooO0O0) * f3) + (OooO0o0 * OooO0O02)) / f4;
        }
        float OooO0OO = OooOO0O.OooO0OO(SJowARcXwM);
        float OooO0OO2 = OooOO0O.OooO0OO(j2);
        if (i != 0) {
            f5 = (((OooO0OO2 * OooO0O0) * f3) + (OooO0OO * OooO0O02)) / f4;
        }
        return OooOo(f, f2, f5, f4, OooOO0O.OooO0Oo(j2));
    }

    public static final DxDJysLV5r OoooOOO(C7703OooOO0o oooOO0o) {
        C8255OooO0o0.OooOOO0(oooOO0o, "<this>");
        String SJowARcXwM = oooOO0o.HISPj7KHQ7().SJowARcXwM(OooOO0.OyIbF7L6XB());
        if (SJowARcXwM == null) {
            return null;
        }
        int i = DxDJysLV5r.HISPj7KHQ7;
        return C3595DxDJysLV5r.Oooo0o0(SJowARcXwM);
    }

    public static final void OoooOOo(io.ktor.client.request.Wja3o2vx62 wja3o2vx62, DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "type");
        wja3o2vx62.HISPj7KHQ7().OooO0O0(OooOO0.OyIbF7L6XB(), dxDJysLV5r.toString());
    }

    public static EdgeEffect OoooOo0(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        return Build.VERSION.SDK_INT >= 31 ? C0902Wja3o2vx62.HISPj7KHQ7.HISPj7KHQ7(context, (AttributeSet) null) : new EdgeEffect(context);
    }

    public static C1506eyd3OXAZgV Ooooo00(Long l, Long l2) {
        C1506eyd3OXAZgV eyd3oxazgv;
        if (l == null && l2 == null) {
            return new C1506eyd3OXAZgV((Object) null, (Object) null);
        }
        if (l == null) {
            eyd3oxazgv = new C1506eyd3OXAZgV((Object) null, Ooooo0o(l2.longValue()));
        } else if (l2 == null) {
            eyd3oxazgv = new C1506eyd3OXAZgV(Ooooo0o(l.longValue()), (Object) null);
        } else {
            Calendar R7N8DF4OVS = C5075OooOO0O.R7N8DF4OVS();
            Calendar cWbN6pumKk = C5075OooOO0O.cWbN6pumKk((Calendar) null);
            cWbN6pumKk.setTimeInMillis(l.longValue());
            Calendar cWbN6pumKk2 = C5075OooOO0O.cWbN6pumKk((Calendar) null);
            cWbN6pumKk2.setTimeInMillis(l2.longValue());
            return cWbN6pumKk.get(1) == cWbN6pumKk2.get(1) ? cWbN6pumKk.get(1) == R7N8DF4OVS.get(1) ? new C1506eyd3OXAZgV(oo000o(l.longValue(), Locale.getDefault()), oo000o(l2.longValue(), Locale.getDefault())) : new C1506eyd3OXAZgV(oo000o(l.longValue(), Locale.getDefault()), o0ooOO0(l2.longValue(), Locale.getDefault())) : new C1506eyd3OXAZgV(o0ooOO0(l.longValue(), Locale.getDefault()), o0ooOO0(l2.longValue(), Locale.getDefault()));
        }
        return eyd3oxazgv;
    }

    public static String Ooooo0o(long j) {
        Calendar R7N8DF4OVS = C5075OooOO0O.R7N8DF4OVS();
        Calendar cWbN6pumKk = C5075OooOO0O.cWbN6pumKk((Calendar) null);
        cWbN6pumKk.setTimeInMillis(j);
        return R7N8DF4OVS.get(1) == cWbN6pumKk.get(1) ? oo000o(j, Locale.getDefault()) : o0ooOO0(j, Locale.getDefault());
    }

    public static final String OooooO0() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        C8255OooO0o0.OooOO0(str2);
        C8255OooO0o0.OooOO0(str);
        if (C8337OooOOo0.o0ooOOo(str2, str, false)) {
            return Oooo0(str2);
        }
        return Oooo0(str) + ' ' + str2;
    }

    public static float OooooOO(EdgeEffect edgeEffect) {
        C8255OooO0o0.OooOOO0(edgeEffect, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            return C0902Wja3o2vx62.HISPj7KHQ7.Wja3o2vx62(edgeEffect);
        }
        return 0.0f;
    }

    public static int OooooOo(String str) {
        return MainApp.getAppContext().getResources().getIdentifier(str, "anim", MainApp.getAppContext().getPackageName());
    }

    public static int Oooooo(String str) {
        return MainApp.getAppContext().getResources().getIdentifier(str, "bool", MainApp.getAppContext().getPackageName());
    }

    public static int Oooooo0(String str) {
        return MainApp.getAppContext().getResources().getIdentifier(str, "attr", MainApp.getAppContext().getPackageName());
    }

    public static int OoooooO(String str) {
        return MainApp.getAppContext().getResources().getIdentifier(str, "color", MainApp.getAppContext().getPackageName());
    }

    public static int Ooooooo(String str) {
        return MainApp.getAppContext().getResources().getIdentifier(str, "dimen", MainApp.getAppContext().getPackageName());
    }

    public static int o0000(int i, Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(16973825, new int[]{i});
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static void o00000(C7781OooO oooO, Object obj, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            oooO.onNext(obj);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable terminate = atomicThrowable.terminate();
                if (terminate != null) {
                    oooO.onError(terminate);
                } else {
                    oooO.onComplete();
                }
            }
        }
    }

    public static void o000000(eyd3OXAZgV eyd3oxazgv, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable terminate = atomicThrowable.terminate();
            if (terminate != null) {
                eyd3oxazgv.onError(terminate);
            } else {
                eyd3oxazgv.onComplete();
            }
        }
    }

    public static void o000000O(C7781OooO oooO, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (!atomicThrowable.addThrowable(th)) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
        } else if (atomicInteger.getAndIncrement() == 0) {
            oooO.onError(atomicThrowable.terminate());
        }
    }

    public static void o000000o(eyd3OXAZgV eyd3oxazgv, Throwable th, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (!atomicThrowable.addThrowable(th)) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
        } else if (atomicInteger.getAndIncrement() == 0) {
            eyd3oxazgv.onError(atomicThrowable.terminate());
        }
    }

    public static void o00000O(EdgeEffect edgeEffect, float f) {
        C8255OooO0o0.OooOOO0(edgeEffect, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            C0902Wja3o2vx62.HISPj7KHQ7.eyd3OXAZgV(edgeEffect, f, 0.0f);
        } else {
            edgeEffect.onPull(f, 0.0f);
        }
    }

    public static void o00000O0(eyd3OXAZgV eyd3oxazgv, Object obj, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            eyd3oxazgv.onNext(obj);
            if (atomicInteger.decrementAndGet() != 0) {
                Throwable terminate = atomicThrowable.terminate();
                if (terminate != null) {
                    eyd3oxazgv.onError(terminate);
                } else {
                    eyd3oxazgv.onComplete();
                }
            }
        }
    }

    public static boolean o00000OO(long j, eyd3OXAZgV eyd3oxazgv, Queue queue, AtomicLong atomicLong, C8090BsUTWEAMAI bsUTWEAMAI) {
        boolean z;
        boolean z2;
        long j2 = j & Long.MIN_VALUE;
        while (true) {
            if (j2 != j) {
                try {
                    z2 = bsUTWEAMAI.getAsBoolean();
                } catch (Throwable th) {
                    C3607eyd3OXAZgV.Oooo0OO(th);
                    z2 = true;
                }
                if (z2) {
                    return true;
                }
                Object poll = queue.poll();
                if (poll == null) {
                    eyd3oxazgv.onComplete();
                    return true;
                }
                eyd3oxazgv.onNext(poll);
                j2++;
            } else {
                try {
                    z = bsUTWEAMAI.getAsBoolean();
                } catch (Throwable th2) {
                    C3607eyd3OXAZgV.Oooo0OO(th2);
                    z = true;
                }
                if (z) {
                    return true;
                }
                if (queue.isEmpty()) {
                    eyd3oxazgv.onComplete();
                    return true;
                }
                j = atomicLong.get();
                if (j == j2) {
                    long addAndGet = atomicLong.addAndGet(-(j2 & Long.MAX_VALUE));
                    if ((Long.MAX_VALUE & addAndGet) == 0) {
                        return false;
                    }
                    j = addAndGet;
                    j2 = addAndGet & Long.MIN_VALUE;
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public static final void o00000Oo(C7739HISPj7KHQ7 hISPj7KHQ7, ByteBuffer byteBuffer, int i) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "<this>");
        ByteBuffer SJowARcXwM = hISPj7KHQ7.SJowARcXwM();
        int OyIbF7L6XB = hISPj7KHQ7.OyIbF7L6XB();
        if (hISPj7KHQ7.OooO0O0() - OyIbF7L6XB >= i) {
            int limit = byteBuffer.limit();
            try {
                byteBuffer.limit(byteBuffer.position() + i);
                oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOOOo(SJowARcXwM, byteBuffer, OyIbF7L6XB);
                byteBuffer.limit(limit);
                Unit unit = Unit.INSTANCE;
                hISPj7KHQ7.eyd3OXAZgV(i);
            } catch (Throwable th) {
                byteBuffer.limit(limit);
                throw th;
            }
        } else {
            throw new EOFException(C0810OooO0o.OooO0Oo("Not enough bytes to read a buffer content of size ", i, '.'));
        }
    }

    public static final void o00000o0(C7750eyd3OXAZgV eyd3oxazgv, ByteBuffer byteBuffer) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "<this>");
        C8255OooO0o0.OooOOO0(byteBuffer, "child");
        eyd3oxazgv.OooOO0O(byteBuffer.limit());
        eyd3oxazgv.Wja3o2vx62(byteBuffer.position());
    }

    public static C8301R7N8DF4OVS o00000oO(int i, C8302SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "<this>");
        boolean z = i > 0;
        Integer valueOf = Integer.valueOf(i);
        if (z) {
            int HISPj7KHQ7 = sJowARcXwM.HISPj7KHQ7();
            int DxDJysLV5r = sJowARcXwM.DxDJysLV5r();
            if (sJowARcXwM.BsUTWEAMAI() <= 0) {
                i = -i;
            }
            return new C8301R7N8DF4OVS(HISPj7KHQ7, DxDJysLV5r, i);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + valueOf + '.');
    }

    public static void o00000oo(long j, byte[] bArr, int i) {
        bArr[i] = (byte) ((int) (j & 255));
        bArr[i + 1] = (byte) ((int) ((j >> 8) & 255));
        bArr[i + 2] = (byte) ((int) ((j >> 16) & 255));
        bArr[i + 3] = (byte) ((int) ((j >> 24) & 255));
        bArr[i + 4] = (byte) ((int) ((j >> 32) & 255));
        bArr[i + 5] = (byte) ((int) ((j >> 40) & 255));
        bArr[i + 6] = (byte) ((int) ((j >> 48) & 255));
        bArr[i + 7] = (byte) ((int) ((j >> 56) & 255));
    }

    public static final int o0000O00(long j) {
        C1125DxDJysLV5r OooO0Oo = OooOO0O.OooO0Oo(j);
        if (OooO0Oo.SJowARcXwM()) {
            return (int) (j >>> 32);
        }
        float[] fArr = {OooOO0O.OooO0o(j), OooOO0O.OooO0o0(j), OooOO0O.OooO0OO(j), OooOO0O.OooO0O0(j)};
        C8259OooOO0O.OooOO0O(OooO0Oo, (C1125DxDJysLV5r) null, 3).HISPj7KHQ7(fArr);
        return (((int) ((fArr[3] * 255.0f) + 0.5f)) << 24) | (((int) ((fArr[0] * 255.0f) + 0.5f)) << 16) | (((int) ((fArr[1] * 255.0f) + 0.5f)) << 8) | ((int) ((fArr[2] * 255.0f) + 0.5f));
    }

    public static final void o0000Ooo(ImageView imageView, int i) {
        imageView.setImageDrawable(oOOO0O0O.o000OOo0.Wja3o2vx62.getDrawable(imageView.getContext(), i));
    }

    public static String o0000oO(C8877cWbN6pumKk cwbn6pumkk) {
        int i;
        StringBuffer stringBuffer = new StringBuffer();
        int i2 = 0;
        if (!(cwbn6pumkk instanceof C8830OooOOoo) || (cwbn6pumkk instanceof C8834OooOo0O)) {
            try {
                stringBuffer.append('#');
                byte[] SJowARcXwM = cwbn6pumkk.BsUTWEAMAI().SJowARcXwM();
                int i3 = C9200eyd3OXAZgV.HISPj7KHQ7;
                stringBuffer.append(C9200eyd3OXAZgV.BsUTWEAMAI(0, SJowARcXwM.length, SJowARcXwM));
            } catch (IOException unused) {
                throw new IllegalArgumentException("Other value has no encoded form");
            }
        } else {
            String R7N8DF4OVS = ((C8830OooOOoo) cwbn6pumkk).R7N8DF4OVS();
            if (R7N8DF4OVS.length() > 0 && R7N8DF4OVS.charAt(0) == '#') {
                stringBuffer.append('\\');
            }
            stringBuffer.append(R7N8DF4OVS);
        }
        int length = stringBuffer.length();
        int i4 = (stringBuffer.length() >= 2 && stringBuffer.charAt(0) == '\\' && stringBuffer.charAt(1) == '#') ? 2 : 0;
        while (i4 != length) {
            char charAt = stringBuffer.charAt(i4);
            if (!(charAt == '\"' || charAt == '\\' || charAt == '+' || charAt == ',')) {
                switch (charAt) {
                    case R.styleable.AppCompatTheme_dialogCornerRadius:
                    case '<':
                    case R.styleable.AppCompatTheme_dialogTheme:
                    case '>':
                        break;
                    default:
                        i = i4 + 1;
                        continue;
                }
            }
            stringBuffer.insert(i4, "\\");
            i = i4 + 2;
            length++;
        }
        if (stringBuffer.length() > 0) {
            while (stringBuffer.length() > i2 && stringBuffer.charAt(i2) == ' ') {
                stringBuffer.insert(i2, "\\");
                i2 += 2;
            }
        }
        int length2 = stringBuffer.length() - 1;
        while (length2 >= i2 && stringBuffer.charAt(length2) == ' ') {
            stringBuffer.insert(length2, '\\');
            length2--;
        }
        return stringBuffer.toString();
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    public static C8302SJowARcXwM o0000oo(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new C8301R7N8DF4OVS(i, i2 - 1, 1);
        }
        int i3 = C8302SJowARcXwM.o0000OO0;
        return C8302SJowARcXwM.EMPTY;
    }

    public static void o000OOo(C7781OooO oooO, AtomicInteger atomicInteger, AtomicThrowable atomicThrowable) {
        if (atomicInteger.getAndIncrement() == 0) {
            Throwable terminate = atomicThrowable.terminate();
            if (terminate != null) {
                oooO.onError(terminate);
            } else {
                oooO.onComplete();
            }
        }
    }

    public static final Long o000oOoO(oOOO0O0O.oO0O0O.OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(oooOO0O, "<this>");
        String eyd3OXAZgV = oooOO0O.HISPj7KHQ7().eyd3OXAZgV(OooOO0.cWbN6pumKk());
        if (eyd3OXAZgV != null) {
            return Long.valueOf(Long.parseLong(eyd3OXAZgV));
        }
        return null;
    }

    public static int o00O0O(String str) {
        return MainApp.getAppContext().getResources().getIdentifier(str, "integer", MainApp.getAppContext().getPackageName());
    }

    public static int o00Oo0(String str) {
        return MainApp.getAppContext().getResources().getIdentifier(str, TtmlNode.TAG_LAYOUT, MainApp.getAppContext().getPackageName());
    }

    public static int o00Ooo(String str) {
        return MainApp.getAppContext().getResources().getIdentifier(str, "string", MainApp.getAppContext().getPackageName());
    }

    public static int o00o0O(String str) {
        return MainApp.getAppContext().getResources().getIdentifier(str, "style", MainApp.getAppContext().getPackageName());
    }

    public static InputStream o00oO0O(ClassLoader classLoader, String str) {
        InputStream inputStream;
        if (str.startsWith(RemoteSettings.FORWARD_SLASH_STRING)) {
            str = str.substring(1);
        }
        if (classLoader != null) {
            inputStream = classLoader.getResourceAsStream(str);
            if (inputStream != null) {
                return inputStream;
            }
        } else {
            inputStream = null;
        }
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader != null) {
                inputStream = contextClassLoader.getResourceAsStream(str);
            }
        } catch (Throwable unused) {
        }
        if (inputStream == null) {
            inputStream = C6676OooO0o.class.getResourceAsStream(RemoteSettings.FORWARD_SLASH_STRING + str);
        }
        return inputStream == null ? ClassLoader.getSystemResourceAsStream(str) : inputStream;
    }

    public static String o00oO0o(Class cls) {
        String str = (String) C3509OooOoO.annotationNames.get(cls);
        if (str == null) {
            C3510OooOoO0 oooOoO0 = (C3510OooOoO0) cls.getAnnotation(C3510OooOoO0.class);
            str = oooOoO0 != null ? oooOoO0.value() : null;
            if (str == null || str.length() <= 0) {
                throw new IllegalArgumentException("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()).toString());
            }
            C3509OooOoO.annotationNames.put(cls, str);
        }
        C8255OooO0o0.OooOO0(str);
        return str;
    }

    public static final org.koin.core.scope.HISPj7KHQ7 o00ooo(ComponentCallbacks componentCallbacks) {
        C8255OooO0o0.OooOOO0(componentCallbacks, "<this>");
        return componentCallbacks instanceof C9233HISPj7KHQ7 ? ((C9233HISPj7KHQ7) componentCallbacks).BsUTWEAMAI() : componentCallbacks instanceof C9242Wja3o2vx62 ? ((ScopeViewModel) ((C9242Wja3o2vx62) componentCallbacks)).Wja3o2vx62() : componentCallbacks instanceof C9241HISPj7KHQ7 ? ((C9241HISPj7KHQ7) componentCallbacks).HISPj7KHQ7().SJowARcXwM().DxDJysLV5r() : C9240HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7().SJowARcXwM().DxDJysLV5r();
    }

    public static final void o0O0O00(Context context) {
        Map map;
        String str;
        C8255OooO0o0.OooOOO0(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        C8255OooO0o0.OooOO0o(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        if (databasePath.exists()) {
            C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(oOOO0O0O.o00o0Oo.OooOO0.TAG, "Migrating WorkDatabase to the no-backup directory");
            File databasePath2 = context.getDatabasePath("androidx.work.workdb");
            C8255OooO0o0.OooOO0o(databasePath2, "context.getDatabasePath(WORK_DATABASE_NAME)");
            File file = new File(C2807HISPj7KHQ7.HISPj7KHQ7.HISPj7KHQ7(context), "androidx.work.workdb");
            String[] HISPj7KHQ7 = oOOO0O0O.o00o0Oo.OooOO0.DATABASE_EXTRA_FILES;
            int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(HISPj7KHQ7.length);
            if (Wja3o2vx62 < 16) {
                Wja3o2vx62 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62);
            for (String str2 : HISPj7KHQ7) {
                Pair pair = new Pair(new File(databasePath2.getPath() + str2), new File(file.getPath() + str2));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            Pair pair2 = new Pair(databasePath2, file);
            if (linkedHashMap.isEmpty()) {
                map = C8190OooOoO0.eyd3OXAZgV(pair2);
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
                map = linkedHashMap2;
            }
            for (Map.Entry entry : map.entrySet()) {
                File file2 = (File) entry.getKey();
                File file3 = (File) entry.getValue();
                if (file2.exists()) {
                    if (file3.exists()) {
                        C2830OooO0oo.BsUTWEAMAI().OooO0O0(oOOO0O0O.o00o0Oo.OooOO0.TAG, "Over-writing contents of " + file3);
                    }
                    if (file2.renameTo(file3)) {
                        str = "Migrated " + file2 + "to " + file3;
                    } else {
                        str = "Renaming " + file2 + " to " + file3 + " failed";
                    }
                    C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(oOOO0O0O.o00o0Oo.OooOO0.TAG, str);
                }
            }
        }
    }

    public static final long o0OO00O(long j, float f, long j2) {
        C1125DxDJysLV5r OooO0oO = androidx.compose.ui.graphics.colorspace.HISPj7KHQ7.OooO0oO();
        long SJowARcXwM = OooOO0O.SJowARcXwM(j, OooO0oO);
        long SJowARcXwM2 = OooOO0O.SJowARcXwM(j2, OooO0oO);
        float OooO0O0 = OooOO0O.OooO0O0(SJowARcXwM);
        float OooO0o = OooOO0O.OooO0o(SJowARcXwM);
        float OooO0o0 = OooOO0O.OooO0o0(SJowARcXwM);
        float OooO0OO = OooOO0O.OooO0OO(SJowARcXwM);
        float OooO0O02 = OooOO0O.OooO0O0(SJowARcXwM2);
        float OooO0o2 = OooOO0O.OooO0o(SJowARcXwM2);
        float OooO0o02 = OooOO0O.OooO0o0(SJowARcXwM2);
        float OooO0OO2 = OooOO0O.OooO0OO(SJowARcXwM2);
        return OooOO0O.SJowARcXwM(OooOo(C3595DxDJysLV5r.Oooo0(OooO0o, OooO0o2, f), C3595DxDJysLV5r.Oooo0(OooO0o0, OooO0o02, f), C3595DxDJysLV5r.Oooo0(OooO0OO, OooO0OO2, f), C3595DxDJysLV5r.Oooo0(OooO0O0, OooO0O02, f), OooO0oO), OooOO0O.OooO0Oo(j2));
    }

    public static final boolean o0OOO0o(float f, float f2, long j, float f3, float f4) {
        float f5 = f - f3;
        float f6 = f2 - f4;
        float eyd3OXAZgV = oOOO0O0O.o00000OO.HISPj7KHQ7.eyd3OXAZgV(j);
        float DxDJysLV5r = oOOO0O0O.o00000OO.HISPj7KHQ7.DxDJysLV5r(j);
        return ((f6 * f6) / (DxDJysLV5r * DxDJysLV5r)) + ((f5 * f5) / (eyd3OXAZgV * eyd3OXAZgV)) <= 1.0f;
    }

    public static String o0Oo0oo(String str, Object... objArr) {
        int indexOf;
        String str2;
        String valueOf = String.valueOf(str);
        int i = 0;
        for (int i2 = 0; i2 < objArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj == null) {
                str2 = "null";
            } else {
                try {
                    str2 = obj.toString();
                } catch (Exception e) {
                    String str3 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str3, e);
                    StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("<", str3, " threw ");
                    OooOOO0.append(e.getClass().getName());
                    OooOOO0.append(">");
                    str2 = OooOOO0.toString();
                }
            }
            objArr[i2] = str2;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + valueOf.length());
        int i3 = 0;
        while (i < objArr.length && (indexOf = valueOf.indexOf("%s", i3)) != -1) {
            sb.append(valueOf, i3, indexOf);
            sb.append(objArr[i]);
            i3 = indexOf + 2;
            i++;
        }
        sb.append(valueOf, i3, valueOf.length());
        if (i < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i]);
            for (int i4 = i + 1; i4 < objArr.length; i4++) {
                sb.append(", ");
                sb.append(objArr[i4]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static int o0OoOo0(String str) {
        return MainApp.getAppContext().getResources().getIdentifier(str, "drawable", MainApp.getAppContext().getPackageName());
    }

    public static String o0ooOO0(long j, Locale locale) {
        return C5075OooOO0O.Wja3o2vx62("yMMMd", locale).format(new Date(j));
    }

    public static final boolean o0ooOOo(C1101OooOoO oooOoO, float f, float f2, C1101OooOoO oooOoO2, C1101OooOoO oooOoO3) {
        oOOO0O0O.o00000OO.DxDJysLV5r dxDJysLV5r = new oOOO0O0O.o00000OO.DxDJysLV5r(f - 0.005f, f2 - 0.005f, f + 0.005f, f2 + 0.005f);
        if (oooOoO2 == null) {
            oooOoO2 = C3595DxDJysLV5r.HISPj7KHQ7();
        }
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) oooOoO2;
        cwbn6pumkk.eyd3OXAZgV(dxDJysLV5r);
        if (oooOoO3 == null) {
            oooOoO3 = C3595DxDJysLV5r.HISPj7KHQ7();
        }
        cWbN6pumKk cwbn6pumkk2 = (cWbN6pumKk) oooOoO3;
        cwbn6pumkk2.OooO0Oo(oooOoO, oooOoO2, C1106OooOooO.Intersect);
        boolean OooO00o = cwbn6pumkk2.OooO00o();
        cwbn6pumkk2.OooOO0();
        cwbn6pumkk.OooOO0();
        return !OooO00o;
    }

    public static final boolean o0ooOoO(C2465DxDJysLV5r dxDJysLV5r, int i, int i2) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "<this>");
        if (i > i2 && dxDJysLV5r.OooO0OO) {
            return false;
        }
        Set Wja3o2vx62 = dxDJysLV5r.Wja3o2vx62();
        if (dxDJysLV5r.OooO0O0) {
            return Wja3o2vx62 == null || !Wja3o2vx62.contains(Integer.valueOf(i));
        }
        return false;
    }

    public static String oo000o(long j, Locale locale) {
        return C5075OooOO0O.Wja3o2vx62("MMMd", locale).format(new Date(j));
    }

    public static final float oo0o0Oo(long j) {
        C1125DxDJysLV5r OooO0Oo = OooOO0O.OooO0Oo(j);
        long R7N8DF4OVS = OooO0Oo.R7N8DF4OVS();
        int i = C1134eyd3OXAZgV.HISPj7KHQ7;
        if (C1134eyd3OXAZgV.DxDJysLV5r(R7N8DF4OVS, C1134eyd3OXAZgV.Rgb)) {
            Function1 OooO0OO = ((androidx.compose.ui.graphics.colorspace.Wja3o2vx62) OooO0Oo).OooO0OO();
            double doubleValue = ((Number) OooO0OO.invoke(Double.valueOf((double) OooOO0O.OooO0o(j)))).doubleValue();
            double doubleValue2 = ((Number) OooO0OO.invoke(Double.valueOf((double) OooOO0O.OooO0OO(j)))).doubleValue() * 0.0722d;
            float doubleValue3 = (float) (doubleValue2 + (((Number) OooO0OO.invoke(Double.valueOf((double) OooOO0O.OooO0o0(j)))).doubleValue() * 0.7152d) + (doubleValue * 0.2126d));
            float f = 0.0f;
            if (doubleValue3 > 0.0f) {
                f = 1.0f;
                if (doubleValue3 < 1.0f) {
                    return doubleValue3;
                }
            }
            return f;
        }
        throw new IllegalArgumentException(("The specified color must be encoded in an RGB color space. The supplied color space is " + C1134eyd3OXAZgV.BsUTWEAMAI(OooO0Oo.R7N8DF4OVS())).toString());
    }

    public static int ooOO(String str) {
        return MainApp.getAppContext().getResources().getIdentifier(str, "id", MainApp.getAppContext().getPackageName());
    }

    public Encoder BsUTWEAMAI(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        OoooOoO(serialDescriptor, i);
        return OooO0OO(serialDescriptor.cWbN6pumKk(i));
    }

    public void OooO(SerialDescriptor serialDescriptor, int i, byte b2) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        OoooOoO(serialDescriptor, i);
        SJowARcXwM(b2);
    }

    public C8535Wja3o2vx62 OooO00o(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return Wja3o2vx62(serialDescriptor);
    }

    public void OooO0O0(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "enumDescriptor");
        OoooOoo(Integer.valueOf(i));
    }

    public Encoder OooO0OO(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return this;
    }

    public void OooO0Oo(KSerializer kSerializer, Object obj) {
        C8255OooO0o0.OooOOO0(kSerializer, "serializer");
        kSerializer.serialize(this, obj);
    }

    public boolean OooO0o(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return true;
    }

    public void OooO0o0(long j) {
        OoooOoo(Long.valueOf(j));
    }

    public void OooO0oO(SerialDescriptor serialDescriptor, int i, char c) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        OoooOoO(serialDescriptor, i);
        OooOOOO(c);
    }

    public void OooO0oo() {
        throw new SerializationException("'null' is not supported by default");
    }

    public void OooOO0(short s) {
        OoooOoo(Short.valueOf(s));
    }

    public void OooOO0O(boolean z) {
        OoooOoo(Boolean.valueOf(z));
    }

    public void OooOO0o(SerialDescriptor serialDescriptor, int i, float f) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        OoooOoO(serialDescriptor, i);
        OooOOO(f);
    }

    public void OooOOO(float f) {
        OoooOoo(Float.valueOf(f));
    }

    public void OooOOO0(int i, int i2, SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        OoooOoO(serialDescriptor, i);
        OooOOoo(i2);
    }

    public void OooOOOO(char c) {
        OoooOoo(Character.valueOf(c));
    }

    public void OooOOOo(SerialDescriptor serialDescriptor, int i, boolean z) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        OoooOoO(serialDescriptor, i);
        OooOO0O(z);
    }

    public void OooOOo0(SerialDescriptor serialDescriptor, int i, String str) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(str, "value");
        OoooOoO(serialDescriptor, i);
        OooOo0o(str);
    }

    public void OooOOoo(int i) {
        OoooOoo(Integer.valueOf(i));
    }

    public void OooOo0(SerialDescriptor serialDescriptor, int i, double d) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        OoooOoO(serialDescriptor, i);
        R7N8DF4OVS(d);
    }

    public void OooOo00(SerialDescriptor serialDescriptor, int i, short s) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        OoooOoO(serialDescriptor, i);
        OooOO0(s);
    }

    public void OooOo0O(SerialDescriptor serialDescriptor, int i, long j) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        OoooOoO(serialDescriptor, i);
        OooO0o0(j);
    }

    public void OooOo0o(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        OoooOoo(str);
    }

    public void OoooOoO(SerialDescriptor serialDescriptor, int i) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
    }

    public void OoooOoo(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "value");
        throw new SerializationException("Non-serializable " + C8256OooO0oO.Wja3o2vx62(obj.getClass()) + " is not supported by " + C8256OooO0oO.Wja3o2vx62(getClass()) + " encoder");
    }

    public void OyIbF7L6XB(SerialDescriptor serialDescriptor, int i, KSerializer kSerializer, Object obj) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(kSerializer, "serializer");
        OoooOoO(serialDescriptor, i);
        C8252OooO0OO.OooO(this, kSerializer, obj);
    }

    public void R7N8DF4OVS(double d) {
        OoooOoo(Double.valueOf(d));
    }

    public void SJowARcXwM(byte b2) {
        OoooOoo(Byte.valueOf(b2));
    }

    public C8535Wja3o2vx62 Wja3o2vx62(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return this;
    }

    public void cWbN6pumKk(SerialDescriptor serialDescriptor, int i, KSerializer kSerializer, Object obj) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(kSerializer, "serializer");
        OoooOoO(serialDescriptor, i);
        OooO0Oo(kSerializer, obj);
    }

    public void eyd3OXAZgV(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
    }
}
