package oOOO0O0O.o0Oo0Oo;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Shader;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.util.Patterns;
import android.util.TypedValue;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt$backgroundbw27NRU$$inlined$debugInspectorInfo$1;
import androidx.compose.foundation.layout.BsUTWEAMAI;
import androidx.compose.material.OooO0OO;
import androidx.compose.material.OooOo00;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import androidx.compose.ui.platform.C0348OooO0Oo;
import androidx.compose.ui.unit.LayoutDirection;
import com.five_corp.ad.internal.exception.a;
import com.five_corp.ad.internal.n;
import com.google.common.collect.ImmutableList;
import com.inmobi.commons.core.configs.AdConfig;
import com.itextpdf.text.xml.xmp.LangAlt;
import com.itextpdf.xmp.XMPException;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.C6901OooO0oo;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.r$a;
import io.ktor.utils.io.core.InsufficientSpaceException;
import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.HISPj7KHQ7;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.Ooooo0o.C0904eyd3OXAZgV;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000.C1078OooOo0o;
import oOOO0O0O.o000000.Wja3o2vx62;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00000Oo.C1118OoooO0;
import oOOO0O0O.o00000Oo.C1119OoooO00;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00000Oo.Oooo000;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000o0.C1292BsUTWEAMAI;
import oOOO0O0O.o000OO.C1415OooO0oO;
import oOOO0O0O.o000OO.C1420OooOOo0;
import oOOO0O0O.o000Ooo.C1489R7N8DF4OVS;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o000oo0o.C1786OooOoo0;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2552OooOO0O;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o0.C3974DxDJysLV5r;
import oOOO0O0O.o0OO0oO.C3995HISPj7KHQ7;
import oOOO0O0O.o0OOo0O.C4142OooO00o;
import oOOO0O0O.o0OOo0O.C4143OooO0O0;
import oOOO0O0O.o0Ooo.o00O0O;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0ooo0o.C6831Wja3o2vx62;
import oOOO0O0O.o0ooo0oo.C6838OooO0OO;
import oOOO0O0O.o0ooo0oo.C6840OooO0o;
import oOOO0O0O.o0ooo0oo.C6845SJowARcXwM;
import oOOO0O0O.o0oooO0.C6851Wja3o2vx62;
import oOOO0O0O.o0oooO0.C6852eyd3OXAZgV;
import oOOO0O0O.o0oooO00.C6853HISPj7KHQ7;
import oOOO0O0O.o0oooO00.C6854Wja3o2vx62;
import oOOO0O0O.oO0O0O.C7699OooO0Oo;
import oOOO0O0O.oO0O0ooO.C7739HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;
import oOOO0O0O.oO0oOooo.C8516DxDJysLV5r;
import oOOO0O0O.oO0oOooo.C8520OooO0O0;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOO0OOo.C8981HISPj7KHQ7;
import oOOO0O0O.oOO0OOo.C8982OooO0Oo;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;
import oOOO0O0O.oOooo0o.C3507OooOo0O;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: oOOO0O0O.o0Oo0Oo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C4651Wja3o2vx62 {
    public static C3974DxDJysLV5r BsUTWEAMAI(String str) {
        int i;
        JSONObject jSONObject = new JSONObject(str);
        int i2 = jSONObject.getInt("t");
        int[] eyd3OXAZgV = C3968OooO0oO.eyd3OXAZgV(3);
        int length = eyd3OXAZgV.length;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = eyd3OXAZgV[i3];
            if (i4 == 1) {
                i = 3;
            } else if (i4 == 2) {
                i = 4;
            } else if (i4 == 3) {
                i = 5;
            } else {
                throw null;
            }
            if (i == i2) {
                int HISPj7KHQ7 = C3968OooO0oO.HISPj7KHQ7(i4);
                if (HISPj7KHQ7 == 0) {
                    return new C3974DxDJysLV5r(1, (ArrayList) null);
                }
                if (HISPj7KHQ7 == 1) {
                    return new C3974DxDJysLV5r(2, (ArrayList) null);
                }
                if (HISPj7KHQ7 == 2) {
                    JSONArray jSONArray = jSONObject.getJSONArray("lad");
                    ArrayList arrayList = new ArrayList();
                    for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                        arrayList.add(new C3995HISPj7KHQ7(C5505OooOOO0.OooOoOO(jSONArray.getJSONObject(i5).getJSONObject("ad"))));
                    }
                    return new C3974DxDJysLV5r(3, arrayList);
                }
                throw new RuntimeException("Unexpected AdCheckResponseType enum: ".concat(i4 != 1 ? i4 != 2 ? i4 != 3 ? "null" : "SHOW_ONE_OF_AD" : "SUPPRESSED" : "NOT_SHOW"));
            }
        }
        throw new a(n.ENUM_UNKNOWN_AD_CHECK_RESPONSE_TYPE, i2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object DxDJysLV5r(io.ktor.client.HISPj7KHQ7 r5, java.lang.String r6, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r7) {
        /*
            boolean r0 = r7 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$a r0 = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$a) r0
            int r1 = r0.f6811b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f6811b = r1
            goto L_0x0018
        L_0x0013:
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$a r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$a
            r0.<init>(r7)
        L_0x0018:
            java.lang.Object r7 = r0.a
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f6811b
            r3 = 1
            if (r2 == 0) goto L_0x002f
            if (r2 != r3) goto L_0x0027
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ Exception -> 0x004c }
            goto L_0x0045
        L_0x0027:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            kotlinx.coroutines.eyd3OXAZgV r7 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()     // Catch:{ Exception -> 0x004c }
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$b r2 = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$b     // Catch:{ Exception -> 0x004c }
            r4 = 0
            r2.<init>(r5, r6, r4)     // Catch:{ Exception -> 0x004c }
            r0.f6811b = r3     // Catch:{ Exception -> 0x004c }
            java.lang.Object r7 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r7, r2, r0)     // Catch:{ Exception -> 0x004c }
            if (r7 != r1) goto L_0x0045
            return r1
        L_0x0045:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch:{ Exception -> 0x004c }
            boolean r5 = r7.booleanValue()     // Catch:{ Exception -> 0x004c }
            goto L_0x004d
        L_0x004c:
            r5 = 0
        L_0x004d:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.DxDJysLV5r(io.ktor.client.HISPj7KHQ7, java.lang.String, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static HISPj7KHQ7 HISPj7KHQ7(int i, int i2, BufferOverflow bufferOverflow) {
        HISPj7KHQ7 oooO0O0;
        if ((i2 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 0) {
                    return i != Integer.MAX_VALUE ? bufferOverflow == BufferOverflow.SUSPEND ? new HISPj7KHQ7((Function1) null, i) : new C8520OooO0O0(i, bufferOverflow, (Function1) null) : new HISPj7KHQ7((Function1) null, Integer.MAX_VALUE);
                }
                oooO0O0 = bufferOverflow == BufferOverflow.SUSPEND ? new HISPj7KHQ7((Function1) null, 0) : new C8520OooO0O0(1, bufferOverflow, (Function1) null);
            } else if (bufferOverflow == BufferOverflow.SUSPEND) {
                return new C8520OooO0O0(1, BufferOverflow.DROP_OLDEST, (Function1) null);
            } else {
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
            }
        } else if (bufferOverflow == BufferOverflow.SUSPEND) {
            C8515BsUTWEAMAI.OooOo0o.getClass();
            oooO0O0 = new HISPj7KHQ7((Function1) null, C8516DxDJysLV5r.HISPj7KHQ7());
        } else {
            oooO0O0 = new C8520OooO0O0(1, bufferOverflow, (Function1) null);
        }
        return oooO0O0;
    }

    public static final boolean OooO(C1415OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(oooO0oO, "<this>");
        return oooO0oO.SJowARcXwM() && !oooO0oO.R7N8DF4OVS();
    }

    public static long OooO00o(long j, long j2) {
        long j3 = j + j2;
        if (j3 < 0) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    public static void OooO0O0(C6838OooO0OO oooO0OO, String str, String str2) {
        C6838OooO0OO oooO0OO2 = new C6838OooO0OO(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, str2, (C6852eyd3OXAZgV) null);
        C6838OooO0OO oooO0OO3 = new C6838OooO0OO("xml:lang", str, (C6852eyd3OXAZgV) null);
        oooO0OO2.eyd3OXAZgV(oooO0OO3);
        if (!LangAlt.DEFAULT.equals(oooO0OO3.OooO())) {
            oooO0OO.Wja3o2vx62(oooO0OO2);
        } else {
            oooO0OO.HISPj7KHQ7(1, oooO0OO2);
        }
    }

    public static final OooO0O0 OooO0OO(OooO0O0 oooO0O0, long j, C1113Oooo0o oooo0o) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$background");
        C8255OooO0o0.OooOOO0(oooo0o, "shape");
        return oooO0O0.OoooO0O(new C0904eyd3OXAZgV(new OooOO0O(j), oooo0o, C0348OooO0Oo.eyd3OXAZgV() ? new BackgroundKt$backgroundbw27NRU$$inlined$debugInspectorInfo$1(j, oooo0o) : C0348OooO0Oo.HISPj7KHQ7()));
    }

    public static int OooO0Oo(int i, byte[] bArr) {
        return (bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (bArr[i] << 24) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }

    public static final boolean OooO0o(C1415OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(oooO0oO, "<this>");
        return !oooO0oO.OooO0OO() && !oooO0oO.SJowARcXwM() && oooO0oO.R7N8DF4OVS();
    }

    public static long OooO0o0(int i, byte[] bArr) {
        int OooO0Oo = OooO0Oo(i, bArr);
        return (((long) OooO0Oo(i + 4, bArr)) & 4294967295L) | ((((long) OooO0Oo) & 4294967295L) << 32);
    }

    public static final boolean OooO0oO(C1415OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(oooO0oO, "<this>");
        return !oooO0oO.SJowARcXwM() && oooO0oO.R7N8DF4OVS();
    }

    public static final boolean OooO0oo(C1415OooO0oO oooO0oO) {
        C8255OooO0o0.OooOOO0(oooO0oO, "<this>");
        return !oooO0oO.OooO0OO() && oooO0oO.SJowARcXwM() && !oooO0oO.R7N8DF4OVS();
    }

    public static final Charset OooOO0(C7699OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "<this>");
        String eyd3OXAZgV = oooO0Oo.eyd3OXAZgV();
        if (eyd3OXAZgV == null) {
            return null;
        }
        try {
            return Charset.forName(eyd3OXAZgV);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static C3507OooOo0O OooOO0O(TypedValue typedValue, C3507OooOo0O oooOo0O, C3507OooOo0O oooOo0O2, String str, String str2) {
        if (oooOo0O == null || oooOo0O == oooOo0O2) {
            return oooOo0O == null ? oooOo0O2 : oooOo0O;
        }
        StringBuilder OooO0oo = OooOOO0.OooO0oo("Type is ", str, " but found ", str2, ": ");
        OooO0oo.append(typedValue.data);
        throw new XmlPullParserException(OooO0oo.toString());
    }

    public static IOException OooOO0o(Closeable closeable, String str, IOException iOException) {
        try {
            closeable.close();
        } catch (IOException e) {
            Log.w("PdfBox-Android", "Error closing ".concat(str), e);
            if (iOException == null) {
                return e;
            }
        }
        return iOException;
    }

    public static void OooOOO0(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void OooOOOO(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 != read) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    public static void OooOOOo(int i, long[] jArr, long[] jArr2) {
        jArr2[i] = jArr[0];
        jArr2[i + 1] = jArr[1];
        jArr2[i + 2] = jArr[2];
        jArr2[i + 3] = jArr[3];
        jArr2[i + 4] = jArr[4];
        jArr2[i + 5] = jArr[5];
        jArr2[i + 6] = jArr[6];
    }

    public static OooO OooOOo(SJowARcXwM sJowARcXwM, byte[] bArr) {
        C8982OooO0Oo oooO0Oo;
        C8982OooO0Oo SJowARcXwM = sJowARcXwM.SJowARcXwM(BigInteger.valueOf((long) (bArr[bArr.length - 1] & 1)));
        C8982OooO0Oo SJowARcXwM2 = sJowARcXwM.SJowARcXwM(new BigInteger(1, bArr));
        if (!Ooooo0o(SJowARcXwM2).equals(sJowARcXwM.Wja3o2vx62)) {
            SJowARcXwM2 = SJowARcXwM2.Wja3o2vx62();
        }
        if (SJowARcXwM2.OyIbF7L6XB()) {
            oooO0Oo = sJowARcXwM.eyd3OXAZgV.OooO0o0();
        } else {
            C8982OooO0Oo HISPj7KHQ7 = SJowARcXwM2.OooO0o().cWbN6pumKk().OooO00o(sJowARcXwM.eyd3OXAZgV).HISPj7KHQ7(sJowARcXwM.Wja3o2vx62).HISPj7KHQ7(SJowARcXwM2);
            if (!HISPj7KHQ7.OyIbF7L6XB()) {
                C8982OooO0Oo SJowARcXwM3 = sJowARcXwM.SJowARcXwM(C8981HISPj7KHQ7.HISPj7KHQ7);
                Random random = new Random();
                int R7N8DF4OVS = HISPj7KHQ7.R7N8DF4OVS();
                while (true) {
                    C8982OooO0Oo SJowARcXwM4 = sJowARcXwM.SJowARcXwM(new BigInteger(R7N8DF4OVS, random));
                    C8982OooO0Oo oooO0Oo2 = HISPj7KHQ7;
                    C8982OooO0Oo oooO0Oo3 = SJowARcXwM3;
                    for (int i = 1; i <= R7N8DF4OVS - 1; i++) {
                        C8982OooO0Oo OooO0o = oooO0Oo2.OooO0o();
                        oooO0Oo3 = oooO0Oo3.OooO0o().HISPj7KHQ7(OooO0o.OooO00o(SJowARcXwM4));
                        oooO0Oo2 = OooO0o.HISPj7KHQ7(HISPj7KHQ7);
                    }
                    if (oooO0Oo2.OyIbF7L6XB()) {
                        if (!oooO0Oo3.OooO0o().HISPj7KHQ7(oooO0Oo3).OyIbF7L6XB()) {
                            HISPj7KHQ7 = oooO0Oo3;
                            break;
                        }
                    } else {
                        HISPj7KHQ7 = null;
                        break;
                    }
                }
            }
            if (HISPj7KHQ7 != null) {
                if (!Ooooo0o(HISPj7KHQ7).equals(SJowARcXwM)) {
                    HISPj7KHQ7 = HISPj7KHQ7.Wja3o2vx62();
                }
                oooO0Oo = SJowARcXwM2.OooO00o(HISPj7KHQ7);
            } else {
                oooO0Oo = null;
            }
        }
        if (oooO0Oo != null) {
            return sJowARcXwM.OooO0oO(SJowARcXwM2.OooOO0O(), oooO0Oo.OooOO0O());
        }
        throw new IllegalArgumentException("Invalid point compression");
    }

    public static String OooOOo0(Object obj, String str) {
        C8255OooO0o0.OooOOO0(obj, "value");
        C8255OooO0o0.OooOOO0(str, "message");
        return str + " value: " + obj;
    }

    public static void OooOOoo(C6838OooO0OO oooO0OO) {
        C6838OooO0OO OooO0o0 = oooO0OO.OooO0o0();
        if (oooO0OO.OooO0Oo().DxDJysLV5r(32)) {
            OooO0o0.OooOOoo(oooO0OO);
        } else {
            OooO0o0.OooOOo0(oooO0OO);
        }
        if (!OooO0o0.OooOO0() && OooO0o0.OooO0Oo().DxDJysLV5r(Integer.MIN_VALUE)) {
            OooO0o0.OooO0o0().OooOOo0(OooO0o0);
        }
    }

    public static C6838OooO0OO OooOo(C6838OooO0OO oooO0OO, C6854Wja3o2vx62 wja3o2vx62, boolean z) {
        int i;
        int Wja3o2vx62 = wja3o2vx62.Wja3o2vx62();
        if (Wja3o2vx62 == 1) {
            return OooOo0(oooO0OO, wja3o2vx62.eyd3OXAZgV(), z);
        }
        if (Wja3o2vx62 == 2) {
            String substring = wja3o2vx62.eyd3OXAZgV().substring(1);
            C6838OooO0OO R7N8DF4OVS = oooO0OO.R7N8DF4OVS(substring);
            if (R7N8DF4OVS != null || !z) {
                return R7N8DF4OVS;
            }
            C6838OooO0OO oooO0OO2 = new C6838OooO0OO(substring, (String) null, (C6852eyd3OXAZgV) null);
            oooO0OO2.OooOoO0(true);
            oooO0OO.eyd3OXAZgV(oooO0OO2);
            return oooO0OO2;
        } else if (oooO0OO.OooO0Oo().DxDJysLV5r(512)) {
            if (Wja3o2vx62 == 3) {
                String eyd3OXAZgV = wja3o2vx62.eyd3OXAZgV();
                try {
                    i = Integer.parseInt(eyd3OXAZgV.substring(1, eyd3OXAZgV.length() - 1));
                    if (i < 1) {
                        throw new XMPException("Array index must be larger than zero", 102);
                    } else if (z && i == oooO0OO.OyIbF7L6XB() + 1) {
                        C6838OooO0OO oooO0OO3 = new C6838OooO0OO(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, (String) null, (C6852eyd3OXAZgV) null);
                        oooO0OO3.OooOoO0(true);
                        oooO0OO.Wja3o2vx62(oooO0OO3);
                    }
                } catch (NumberFormatException unused) {
                    throw new XMPException("Array index not digits.", 102);
                }
            } else if (Wja3o2vx62 == 4) {
                i = oooO0OO.OyIbF7L6XB();
            } else {
                int i2 = -1;
                if (Wja3o2vx62 == 6) {
                    String[] R7N8DF4OVS2 = C6845SJowARcXwM.R7N8DF4OVS(wja3o2vx62.eyd3OXAZgV());
                    String str = R7N8DF4OVS2[0];
                    String str2 = R7N8DF4OVS2[1];
                    int i3 = 1;
                    while (i3 <= oooO0OO.OyIbF7L6XB() && i2 < 0) {
                        C6838OooO0OO cWbN6pumKk = oooO0OO.cWbN6pumKk(i3);
                        if (cWbN6pumKk.OooO0Oo().DxDJysLV5r(256)) {
                            int i4 = 1;
                            while (true) {
                                if (i4 > cWbN6pumKk.OyIbF7L6XB()) {
                                    break;
                                }
                                C6838OooO0OO cWbN6pumKk2 = cWbN6pumKk.cWbN6pumKk(i4);
                                if (str.equals(cWbN6pumKk2.OooO0OO()) && str2.equals(cWbN6pumKk2.OooO())) {
                                    i2 = i3;
                                    break;
                                }
                                i4++;
                            }
                            i3++;
                        } else {
                            throw new XMPException("Field selector must be used on array of struct", 102);
                        }
                    }
                } else if (Wja3o2vx62 == 5) {
                    String[] R7N8DF4OVS3 = C6845SJowARcXwM.R7N8DF4OVS(wja3o2vx62.eyd3OXAZgV());
                    String str3 = R7N8DF4OVS3[0];
                    String str4 = R7N8DF4OVS3[1];
                    int HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7();
                    if (!"xml:lang".equals(str3)) {
                        i = 1;
                        loop2:
                        while (true) {
                            if (i >= oooO0OO.OyIbF7L6XB()) {
                                break;
                            }
                            Iterator OooOOOO = oooO0OO.cWbN6pumKk(i).OooOOOO();
                            while (OooOOOO.hasNext()) {
                                C6838OooO0OO oooO0OO4 = (C6838OooO0OO) OooOOOO.next();
                                if (str3.equals(oooO0OO4.OooO0OO()) && str4.equals(oooO0OO4.OooO())) {
                                    break loop2;
                                }
                            }
                            i++;
                        }
                    } else {
                        int Oooo0o = Oooo0o(oooO0OO, C6845SJowARcXwM.BsUTWEAMAI(str4));
                        if (Oooo0o >= 0 || (HISPj7KHQ7 & 4096) <= 0) {
                            i = Oooo0o;
                        } else {
                            C6838OooO0OO oooO0OO5 = new C6838OooO0OO(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, (String) null, (C6852eyd3OXAZgV) null);
                            oooO0OO5.eyd3OXAZgV(new C6838OooO0OO("xml:lang", LangAlt.DEFAULT, (C6852eyd3OXAZgV) null));
                            oooO0OO.HISPj7KHQ7(1, oooO0OO5);
                            i = 1;
                        }
                    }
                } else {
                    throw new XMPException("Unknown array indexing step in FollowXPathStep", 9);
                }
                i = i2;
            }
            if (1 > i || i > oooO0OO.OyIbF7L6XB()) {
                return null;
            }
            return oooO0OO.cWbN6pumKk(i);
        } else {
            throw new XMPException("Indexing applied to non-array", 102);
        }
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [oOOO0O0O.o0oooO0.eyd3OXAZgV, oOOO0O0O.o0oooO0.Wja3o2vx62] */
    public static C6838OooO0OO OooOo0(C6838OooO0OO oooO0OO, String str, boolean z) {
        if (!oooO0OO.OooO0Oo().DxDJysLV5r(Integer.MIN_VALUE) && !oooO0OO.OooO0Oo().DxDJysLV5r(256)) {
            if (!oooO0OO.OooOOO0()) {
                throw new XMPException("Named children only allowed for schemas and structs", 102);
            } else if (oooO0OO.OooO0Oo().DxDJysLV5r(512)) {
                throw new XMPException("Named children not allowed for arrays", 102);
            } else if (z) {
                oooO0OO.OooO0Oo().OooO0O0(true);
            }
        }
        C6838OooO0OO BsUTWEAMAI = C6838OooO0OO.BsUTWEAMAI(str, oooO0OO.SJowARcXwM());
        if (BsUTWEAMAI != null || !z) {
            return BsUTWEAMAI;
        }
        C6838OooO0OO oooO0OO2 = new C6838OooO0OO(str, (String) null, new C6851Wja3o2vx62());
        oooO0OO2.OooOoO0(true);
        oooO0OO.Wja3o2vx62(oooO0OO2);
        return oooO0OO2;
    }

    public static boolean OooOo00(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static C6838OooO0OO OooOo0O(C6838OooO0OO oooO0OO, C6853HISPj7KHQ7 hISPj7KHQ7, boolean z, C6852eyd3OXAZgV eyd3oxazgv) {
        C6838OooO0OO oooO0OO2;
        if (hISPj7KHQ7.eyd3OXAZgV() != 0) {
            C6838OooO0OO OooOo0o = OooOo0o(oooO0OO, hISPj7KHQ7.Wja3o2vx62(0).eyd3OXAZgV(), (String) null, z);
            if (OooOo0o == null) {
                return null;
            }
            if (OooOo0o.OooOOO0()) {
                OooOo0o.OooOoO0(false);
                oooO0OO2 = OooOo0o;
            } else {
                oooO0OO2 = null;
            }
            int i = 1;
            while (i < hISPj7KHQ7.eyd3OXAZgV()) {
                try {
                    OooOo0o = OooOo(OooOo0o, hISPj7KHQ7.Wja3o2vx62(i), z);
                    if (OooOo0o == null) {
                        if (z) {
                            OooOOoo(oooO0OO2);
                        }
                        return null;
                    }
                    if (OooOo0o.OooOOO0()) {
                        OooOo0o.OooOoO0(false);
                        if (i == 1 && hISPj7KHQ7.Wja3o2vx62(i).DxDJysLV5r() && hISPj7KHQ7.Wja3o2vx62(i).HISPj7KHQ7() != 0) {
                            OooOo0o.OooO0Oo().cWbN6pumKk(hISPj7KHQ7.Wja3o2vx62(i).HISPj7KHQ7(), true);
                        } else if (i < hISPj7KHQ7.eyd3OXAZgV() - 1 && hISPj7KHQ7.Wja3o2vx62(i).Wja3o2vx62() == 1 && !OooOo0o.OooO0Oo().OyIbF7L6XB()) {
                            OooOo0o.OooO0Oo().OooO0O0(true);
                        }
                        if (oooO0OO2 == null) {
                            oooO0OO2 = OooOo0o;
                        }
                    }
                    i++;
                } catch (XMPException e) {
                    if (oooO0OO2 != null) {
                        OooOOoo(oooO0OO2);
                    }
                    throw e;
                }
            }
            if (oooO0OO2 != null) {
                OooOo0o.OooO0Oo().OooO00o(eyd3oxazgv);
                OooOo0o.OooOoOO(OooOo0o.OooO0Oo());
            }
            return OooOo0o;
        }
        throw new XMPException("Empty XMPPath", 102);
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [oOOO0O0O.o0oooO0.eyd3OXAZgV, oOOO0O0O.o0oooO0.Wja3o2vx62] */
    public static C6838OooO0OO OooOo0o(C6838OooO0OO oooO0OO, String str, String str2, boolean z) {
        C6838OooO0OO BsUTWEAMAI = C6838OooO0OO.BsUTWEAMAI(str, oooO0OO.SJowARcXwM());
        if (BsUTWEAMAI == null && z) {
            ? wja3o2vx62 = new C6851Wja3o2vx62();
            wja3o2vx62.cWbN6pumKk(Integer.MIN_VALUE, true);
            BsUTWEAMAI = new C6838OooO0OO(str, (String) null, wja3o2vx62);
            BsUTWEAMAI.OooOoO0(true);
            String Wja3o2vx62 = ((C6840OooO0o) C6831Wja3o2vx62.HISPj7KHQ7()).Wja3o2vx62(str);
            if (Wja3o2vx62 == null) {
                if (str2 == null || str2.length() == 0) {
                    throw new XMPException("Unregistered schema namespace URI", 101);
                }
                Wja3o2vx62 = ((C6840OooO0o) C6831Wja3o2vx62.HISPj7KHQ7()).BsUTWEAMAI(str, str2);
            }
            BsUTWEAMAI.OooOoo0(Wja3o2vx62);
            oooO0OO.Wja3o2vx62(BsUTWEAMAI);
        }
        return BsUTWEAMAI;
    }

    public static String OooOoO(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            if (xmlPullParser.getAttributeName(i).equals(str)) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    public static ImmutableList OooOoO0(C4142OooO00o oooO00o, ArrayList arrayList) {
        o00O0O builder = ImmutableList.builder();
        for (int i = 0; i < arrayList.size(); i++) {
            Bundle bundle = (Bundle) arrayList.get(i);
            bundle.getClass();
            builder.Ooooo0o(oooO00o.eyd3OXAZgV(bundle));
        }
        return builder.OoooooO();
    }

    public static final int OooOoOO(Cursor cursor, String str) {
        String str2;
        C8255OooO0o0.OooOOO0(cursor, com.mbridge.msdk.foundation.controller.a.q);
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = cursor.getColumnIndex("`" + str + '`');
            if (columnIndex < 0) {
                columnIndex = -1;
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            C8255OooO0o0.OooOO0o(columnNames, "getColumnNames(...)");
            StringBuilder sb = new StringBuilder();
            C8179OooO0oO.o0ooOOo(columnNames, sb, ", ", "", "", -1, "...", (Function1) null);
            str2 = sb.toString();
        } catch (Exception e) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e);
            str2 = "unknown";
        }
        throw new IllegalArgumentException(OooOOO0.OooO0O0("column '", str, "' does not exist. Available columns: ", str2));
    }

    public static void OooOoo(int i, int i2, byte[] bArr) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 3] = (byte) (i >>> 24);
    }

    public static void OooOoo0(int i, int i2, byte[] bArr) {
        bArr[i2] = (byte) (i >>> 24);
        bArr[i2 + 1] = (byte) (i >>> 16);
        bArr[i2 + 2] = (byte) (i >>> 8);
        bArr[i2 + 3] = (byte) i;
    }

    public static final boolean OooOooO(float[] fArr, float[] fArr2) {
        float[] fArr3 = fArr;
        float[] fArr4 = fArr2;
        C8255OooO0o0.OooOOO0(fArr3, "$this$invertTo");
        C8255OooO0o0.OooOOO0(fArr4, "other");
        float f = fArr3[0];
        float f2 = fArr3[1];
        float f3 = fArr3[2];
        float f4 = fArr3[3];
        float f5 = fArr3[4];
        float f6 = fArr3[5];
        float f7 = fArr3[6];
        float f8 = fArr3[7];
        float f9 = fArr3[8];
        float f10 = fArr3[9];
        float f11 = fArr3[10];
        float f12 = fArr3[11];
        float f13 = fArr3[12];
        float f14 = fArr3[13];
        float f15 = fArr3[14];
        float f16 = fArr3[15];
        float f17 = (f * f6) - (f2 * f5);
        float f18 = (f * f7) - (f3 * f5);
        float f19 = (f * f8) - (f4 * f5);
        float f20 = (f2 * f7) - (f3 * f6);
        float f21 = (f2 * f8) - (f4 * f6);
        float f22 = (f3 * f8) - (f4 * f7);
        float f23 = (f9 * f14) - (f10 * f13);
        float f24 = (f9 * f15) - (f11 * f13);
        float f25 = (f9 * f16) - (f12 * f13);
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f11 * f16) - (f12 * f15);
        float f29 = (f22 * f23) + (((f20 * f25) + ((f19 * f26) + ((f17 * f28) - (f18 * f27)))) - (f21 * f24));
        if (f29 == 0.0f) {
            return false;
        }
        float f30 = 1.0f / f29;
        fArr4[0] = ((f8 * f26) + ((f6 * f28) - (f7 * f27))) * f30;
        fArr4[1] = (((f3 * f27) + ((-f2) * f28)) - (f4 * f26)) * f30;
        fArr4[2] = ((f16 * f20) + ((f14 * f22) - (f15 * f21))) * f30;
        fArr4[3] = (((f11 * f21) + ((-f10) * f22)) - (f12 * f20)) * f30;
        float f31 = -f5;
        fArr4[4] = (((f7 * f25) + (f31 * f28)) - (f8 * f24)) * f30;
        fArr4[5] = ((f4 * f24) + ((f28 * f) - (f3 * f25))) * f30;
        float f32 = -f13;
        fArr4[6] = (((f15 * f19) + (f32 * f22)) - (f16 * f18)) * f30;
        fArr4[7] = ((f12 * f18) + ((f22 * f9) - (f11 * f19))) * f30;
        fArr4[8] = ((f8 * f23) + ((f5 * f27) - (f6 * f25))) * f30;
        fArr4[9] = (((f25 * f2) + ((-f) * f27)) - (f4 * f23)) * f30;
        fArr4[10] = ((f16 * f17) + ((f13 * f21) - (f14 * f19))) * f30;
        fArr4[11] = (((f19 * f10) + ((-f9) * f21)) - (f12 * f17)) * f30;
        fArr4[12] = (((f6 * f24) + (f31 * f26)) - (f7 * f23)) * f30;
        fArr4[13] = ((f3 * f23) + ((f * f26) - (f2 * f24))) * f30;
        fArr4[14] = (((f14 * f18) + (f32 * f20)) - (f15 * f17)) * f30;
        fArr4[15] = ((f11 * f17) + ((f9 * f20) - (f10 * f18))) * f30;
        return true;
    }

    public static boolean OooOooo(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static Object Oooo(Function0 function0, Function1 function1) {
        oOOO0O0O.o000000.SJowARcXwM sJowARcXwM;
        oOOO0O0O.o000000.SJowARcXwM OooO0OO;
        if (function1 == null) {
            return function0.invoke();
        }
        oOOO0O0O.o000000.SJowARcXwM sJowARcXwM2 = (oOOO0O0O.o000000.SJowARcXwM) eyd3OXAZgV.threadSnapshot.HISPj7KHQ7();
        if (sJowARcXwM2 instanceof C1078OooOo0o) {
            C1078OooOo0o oooOo0o = (C1078OooOo0o) sJowARcXwM2;
            if (oooOo0o.Oooo00o() == Thread.currentThread().getId()) {
                Function1 OooOo = oooOo0o.OooOo();
                Function1 OooO0O0 = oooOo0o.OooO0O0();
                try {
                    ((C1078OooOo0o) sJowARcXwM2).Oooo0(eyd3OXAZgV.OooOOOO(function1, OooOo, true));
                    ((C1078OooOo0o) sJowARcXwM2).Oooo0O0(eyd3OXAZgV.OyIbF7L6XB((Function1) null, OooO0O0));
                    return function0.invoke();
                } finally {
                    oooOo0o.Oooo0(OooOo);
                    oooOo0o.Oooo0O0(OooO0O0);
                }
            }
        }
        if (sJowARcXwM2 == null || (sJowARcXwM2 instanceof Wja3o2vx62)) {
            sJowARcXwM = new C1078OooOo0o(sJowARcXwM2 instanceof Wja3o2vx62 ? (Wja3o2vx62) sJowARcXwM2 : null, function1, (Function1) null, true, false);
        } else if (function1 == null) {
            return function0.invoke();
        } else {
            sJowARcXwM = sJowARcXwM2.OooOOOO(function1);
        }
        try {
            OooO0OO = sJowARcXwM.OooO0OO();
            Object invoke = function0.invoke();
            oOOO0O0O.o000000.SJowARcXwM.OooOO0(OooO0OO);
            sJowARcXwM.DxDJysLV5r();
            return invoke;
        } catch (Throwable th) {
            sJowARcXwM.DxDJysLV5r();
            throw th;
        }
    }

    public static int Oooo0(int i, byte[] bArr) {
        return (bArr[i + 3] << 24) | (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
    }

    public static final boolean Oooo000(C1415OooO0oO oooO0oO, long j) {
        C8255OooO0o0.OooOOO0(oooO0oO, "$this$isOutOfBounds");
        long BsUTWEAMAI = oooO0oO.BsUTWEAMAI();
        float R7N8DF4OVS = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(BsUTWEAMAI);
        float cWbN6pumKk = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(BsUTWEAMAI);
        return R7N8DF4OVS < 0.0f || R7N8DF4OVS > ((float) ((int) (j >> 32))) || cWbN6pumKk < 0.0f || cWbN6pumKk > ((float) ((int) (j & 4294967295L)));
    }

    public static final boolean Oooo00O(C1415OooO0oO oooO0oO, long j, long j2) {
        C8255OooO0o0.OooOOO0(oooO0oO, "$this$isOutOfBounds");
        if (!C1420OooOOo0.R7N8DF4OVS(oooO0oO.OooO00o(), C1420OooOOo0.Touch)) {
            return Oooo000(oooO0oO, j);
        }
        long BsUTWEAMAI = oooO0oO.BsUTWEAMAI();
        float R7N8DF4OVS = oOOO0O0O.o00000OO.eyd3OXAZgV.R7N8DF4OVS(BsUTWEAMAI);
        float cWbN6pumKk = oOOO0O0O.o00000OO.eyd3OXAZgV.cWbN6pumKk(BsUTWEAMAI);
        return R7N8DF4OVS < (-R7N8DF4OVS.cWbN6pumKk(j2)) || R7N8DF4OVS > R7N8DF4OVS.cWbN6pumKk(j2) + ((float) ((int) (j >> 32))) || cWbN6pumKk < (-R7N8DF4OVS.BsUTWEAMAI(j2)) || cWbN6pumKk > R7N8DF4OVS.BsUTWEAMAI(j2) + ((float) ((int) (j & 4294967295L)));
    }

    public static boolean Oooo00o(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static void Oooo0O0(byte[] bArr, int[] iArr, int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            iArr[i3] = Oooo0(i2, bArr);
            i2 += 4;
        }
    }

    public static long Oooo0OO(int i, byte[] bArr) {
        return ((((long) Oooo0(i + 4, bArr)) & 4294967295L) << 32) | (((long) Oooo0(i, bArr)) & 4294967295L);
    }

    public static int Oooo0o(C6838OooO0OO oooO0OO, String str) {
        if (oooO0OO.OooO0Oo().DxDJysLV5r(512)) {
            for (int i = 1; i <= oooO0OO.OyIbF7L6XB(); i++) {
                C6838OooO0OO cWbN6pumKk = oooO0OO.cWbN6pumKk(i);
                if (cWbN6pumKk.OooOO0O() && "xml:lang".equals(cWbN6pumKk.OooO0oO(1).OooO0OO()) && str.equals(cWbN6pumKk.OooO0oO(1).OooO())) {
                    return i;
                }
            }
            return -1;
        }
        throw new XMPException("Language item must be used on array", 102);
    }

    public static void Oooo0o0(long j, byte[] bArr, int i) {
        OooOoo0((int) (j >>> 32), i, bArr);
        OooOoo0((int) (j & 4294967295L), i + 4, bArr);
    }

    public static long Oooo0oO(long j, long j2) {
        long j3 = j * j2;
        if (((j | j2) >>> 31) == 0 || j3 / j == j2) {
            return j3;
        }
        return Long.MAX_VALUE;
    }

    public static void Oooo0oo(C6838OooO0OO oooO0OO) {
        if (oooO0OO.OooO0Oo().DxDJysLV5r(4096)) {
            int i = 2;
            while (i <= oooO0OO.OyIbF7L6XB()) {
                C6838OooO0OO cWbN6pumKk = oooO0OO.cWbN6pumKk(i);
                if (!cWbN6pumKk.OooOO0O() || !LangAlt.DEFAULT.equals(cWbN6pumKk.OooO0oO(1).OooO())) {
                    i++;
                } else {
                    try {
                        oooO0OO.OooOOOo(i);
                        oooO0OO.HISPj7KHQ7(1, cWbN6pumKk);
                    } catch (XMPException unused) {
                    }
                    if (i == 2) {
                        oooO0OO.cWbN6pumKk(2).OooOoo0(cWbN6pumKk.OooO());
                        return;
                    }
                    return;
                }
            }
        }
    }

    public static void OoooO(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 != Long.MAX_VALUE) {
                j3 = j2 - j;
                if (j3 < 0) {
                    DxDJysLV5r.OooOOo(new IllegalStateException(OooOOO0.BsUTWEAMAI(j3, "More produced than requested: ")));
                    j3 = 0;
                }
            } else {
                return;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
    }

    public static final long OoooO0O(C1415OooO0oO oooO0oO, boolean z) {
        long SJowARcXwM = oOOO0O0O.o00000OO.eyd3OXAZgV.SJowARcXwM(oooO0oO.BsUTWEAMAI(), oooO0oO.cWbN6pumKk());
        return (z || !oooO0oO.OooO0OO()) ? SJowARcXwM : oOOO0O0O.o00000OO.eyd3OXAZgV.Zero;
    }

    public static long OoooOO0(AtomicLong atomicLong, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            j3 = j2 - j;
            if (j3 < 0) {
                DxDJysLV5r.OooOOo(new IllegalStateException(OooOOO0.BsUTWEAMAI(j3, "More produced than requested: ")));
                j3 = 0;
            }
        } while (!atomicLong.compareAndSet(j2, j3));
        return j3;
    }

    public static final void OoooOOO(int i, Context context) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        Toast.makeText(context, C3607eyd3OXAZgV.OooOo0o(i, context), 0).show();
    }

    public static final void OoooOOo(Context context, String str) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        C8255OooO0o0.OooOOO0(str, "message");
        Toast.makeText(context, str, 0).show();
    }

    public static final Shader.TileMode OoooOo0(int i) {
        return C1119OoooO00.BsUTWEAMAI(i, C1119OoooO00.Clamp) ? Shader.TileMode.CLAMP : C1119OoooO00.BsUTWEAMAI(i, C1119OoooO00.Repeated) ? Shader.TileMode.REPEAT : C1119OoooO00.BsUTWEAMAI(i, C1119OoooO00.Mirror) ? Shader.TileMode.MIRROR : C1119OoooO00.BsUTWEAMAI(i, C1119OoooO00.Decal) ? Build.VERSION.SDK_INT >= 31 ? C1118OoooO0.HISPj7KHQ7.Wja3o2vx62() : Shader.TileMode.CLAMP : Shader.TileMode.CLAMP;
    }

    public static ArrayList OoooOoO(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            arrayList.add(((C4143OooO0O0) it2.next()).toBundle());
        }
        return arrayList;
    }

    public static final List OoooOoo(List list) {
        int size = list.size();
        return size != 0 ? size != 1 ? Collections.unmodifiableList(new ArrayList(list)) : Collections.singletonList(OooOO0.o00000oO(list)) : EmptyList.INSTANCE;
    }

    public static final Map Ooooo00(Map map) {
        int size = map.size();
        if (size == 0) {
            return kotlin.collections.HISPj7KHQ7.BsUTWEAMAI();
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) OooOO0.o0000Ooo(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }

    public static C8982OooO0Oo Ooooo0o(C8982OooO0Oo oooO0Oo) {
        C8982OooO0Oo oooO0Oo2 = oooO0Oo;
        for (int i = 1; i < oooO0Oo.R7N8DF4OVS(); i++) {
            oooO0Oo2 = oooO0Oo2.OooO0o().HISPj7KHQ7(oooO0Oo);
        }
        return oooO0Oo2;
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [oOOO0O0O.o0oooO0.Wja3o2vx62] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0oooO0.C6852eyd3OXAZgV OooooO0(oOOO0O0O.o0oooO0.C6852eyd3OXAZgV r3, java.lang.Object r4) {
        /*
            if (r3 != 0) goto L_0x0007
            oOOO0O0O.o0oooO0.eyd3OXAZgV r3 = new oOOO0O0O.o0oooO0.eyd3OXAZgV
            r3.<init>()
        L_0x0007:
            r0 = 4096(0x1000, float:5.74E-42)
            boolean r0 = r3.DxDJysLV5r(r0)
            r1 = 2048(0x800, float:2.87E-42)
            r2 = 1
            if (r0 == 0) goto L_0x0015
            r3.cWbN6pumKk(r1, r2)
        L_0x0015:
            boolean r0 = r3.DxDJysLV5r(r1)
            r1 = 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0020
            r3.cWbN6pumKk(r1, r2)
        L_0x0020:
            boolean r0 = r3.DxDJysLV5r(r1)
            if (r0 == 0) goto L_0x002b
            r0 = 512(0x200, float:7.175E-43)
            r3.cWbN6pumKk(r0, r2)
        L_0x002b:
            boolean r0 = r3.OyIbF7L6XB()
            if (r0 == 0) goto L_0x0048
            if (r4 == 0) goto L_0x0048
            java.lang.String r4 = r4.toString()
            int r4 = r4.length()
            if (r4 > 0) goto L_0x003e
            goto L_0x0048
        L_0x003e:
            com.itextpdf.xmp.XMPException r3 = new com.itextpdf.xmp.XMPException
            java.lang.String r4 = "Structs and arrays can't have values"
            r0 = 103(0x67, float:1.44E-43)
            r3.<init>(r4, r0)
            throw r3
        L_0x0048:
            int r4 = r3.BsUTWEAMAI()
            r3.HISPj7KHQ7(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooooO0(oOOO0O0O.o0oooO0.eyd3OXAZgV, java.lang.Object):oOOO0O0O.o0oooO0.eyd3OXAZgV");
    }

    public static final void OooooOO(C7739HISPj7KHQ7 hISPj7KHQ7, ByteBuffer byteBuffer) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "<this>");
        int remaining = byteBuffer.remaining();
        ByteBuffer SJowARcXwM = hISPj7KHQ7.SJowARcXwM();
        int OooO0O0 = hISPj7KHQ7.OooO0O0();
        int cWbN6pumKk = hISPj7KHQ7.cWbN6pumKk() - OooO0O0;
        if (cWbN6pumKk >= remaining) {
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOOo0(byteBuffer, SJowARcXwM, OooO0O0);
            hISPj7KHQ7.HISPj7KHQ7(remaining);
            return;
        }
        throw new InsufficientSpaceException("buffer content", remaining, cWbN6pumKk);
    }

    public static long OyIbF7L6XB(AtomicLong atomicLong, long j) {
        long j2;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j2, OooO00o(j2, j)));
        return j2;
    }

    public static final void R7N8DF4OVS(androidx.compose.ui.graphics.painter.HISPj7KHQ7 hISPj7KHQ7, Function0 function0, OooO0O0 oooO0O0, boolean z, String str, long j, long j2, long j3, C1113Oooo0o oooo0o, long j4, C3061cWbN6pumKk cwbn6pumkk, int i, int i2) {
        int i3;
        long j5;
        long j6;
        String str2;
        long j7;
        int i4 = i2;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "painter");
        C8255OooO0o0.OooOOO0(function0, "onClick");
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-2002285559);
        int i5 = i4 & 4;
        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
        OyIbF7L6XB oyIbF7L6XB2 = i5 != 0 ? oyIbF7L6XB : oooO0O0;
        boolean z2 = (i4 & 8) != 0 ? true : z;
        String str3 = (i4 & 16) != 0 ? null : str;
        if ((i4 & 32) != 0) {
            j5 = ((C2552OooOO0O) dxDJysLV5r.OooOOOO(OooO0OO.eyd3OXAZgV())).SJowARcXwM();
            i3 = i & -458753;
        } else {
            j5 = j;
            i3 = i;
        }
        long j8 = (i4 & 64) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.HISPj7KHQ7.eyd3OXAZgV : j2;
        if ((i4 & 128) != 0) {
            i3 &= -29360129;
            j6 = j8;
        } else {
            j6 = j3;
        }
        C1113Oooo0o oooo0o2 = (i4 & 256) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.HISPj7KHQ7.BsUTWEAMAI : oooo0o;
        if ((i4 & 512) != 0) {
            str2 = str3;
            j7 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.HISPj7KHQ7.DxDJysLV5r;
        } else {
            str2 = str3;
            j7 = j4;
        }
        int i6 = androidx.compose.foundation.layout.OooO.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "$this$size");
        OooO0O0 OooO0OO = OooO0OO(C8368OooOo0o.OooOOoo(androidx.compose.foundation.layout.OooO.OooO0OO(oyIbF7L6XB2, C1489R7N8DF4OVS.DxDJysLV5r(j8), C1489R7N8DF4OVS.eyd3OXAZgV(j8)), oooo0o2), j7, Oooo000.HISPj7KHQ7());
        oOOO0O0O.oo000o.Wja3o2vx62 eyd3OXAZgV = oOOO0O0O.oo000o.OyIbF7L6XB.eyd3OXAZgV(true, 0.0f, 0, dxDJysLV5r, 6, 6);
        dxDJysLV5r.o0ooOO0(-492369756);
        Object OooooOo = dxDJysLV5r.OooooOo();
        long j9 = j7;
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = C0810OooO0o.OooOOOo(dxDJysLV5r);
        }
        dxDJysLV5r.OooOo(false);
        OooO0O0 DxDJysLV5r = androidx.compose.foundation.eyd3OXAZgV.DxDJysLV5r(OooO0OO, (C0933OooO0OO) OooooOo, eyd3OXAZgV, z2, str2, new C1292BsUTWEAMAI(C1292BsUTWEAMAI.Button), function0);
        oOOO0O0O.o000000o.DxDJysLV5r BsUTWEAMAI = C1079HISPj7KHQ7.BsUTWEAMAI();
        dxDJysLV5r.o0ooOO0(733328855);
        oOOO0O0O.o0000OO.OooOOO0 eyd3OXAZgV2 = BsUTWEAMAI.eyd3OXAZgV(BsUTWEAMAI, false, dxDJysLV5r);
        dxDJysLV5r.o0ooOO0(-1323940314);
        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
        LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
        oOOO0O0O.o0000Oo0.o00O0O o00o0o = (oOOO0O0O.o0000Oo0.o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
        Function0 HISPj7KHQ7 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV3 = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(DxDJysLV5r);
        C1113Oooo0o oooo0o3 = oooo0o2;
        if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
            dxDJysLV5r.o0OOO0o();
            if (dxDJysLV5r.Oooo()) {
                dxDJysLV5r.OooOOOo(HISPj7KHQ7);
            } else {
                dxDJysLV5r.o00000();
            }
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r, dxDJysLV5r, eyd3OXAZgV2, dxDJysLV5r, wja3o2vx62), dxDJysLV5r);
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
            dxDJysLV5r.OooOo0o();
            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV3, new o0OoOo0(dxDJysLV5r), dxDJysLV5r, 2058660585);
            dxDJysLV5r.o0ooOO0(-2137368960);
            OooOo00.HISPj7KHQ7(hISPj7KHQ7, str2, androidx.compose.foundation.layout.OooO.OooO0OO(oyIbF7L6XB, C1489R7N8DF4OVS.DxDJysLV5r(j6), C1489R7N8DF4OVS.eyd3OXAZgV(j6)), j5, dxDJysLV5r, ((i3 >> 9) & 112) | 8 | ((i3 >> 6) & 7168), 0);
            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r, false, false, true, false);
            dxDJysLV5r.OooOo(false);
            C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
            if (OooOoo0 != null) {
                r$a r_a = r0;
                r$a r_a2 = new r$a(hISPj7KHQ7, function0, oyIbF7L6XB2, z2, str2, j5, j8, j6, oooo0o3, j9, i, i2);
                OooOoo0.OooOoO0(r_a);
                return;
            }
            return;
        }
        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
        throw null;
    }

    public static long SJowARcXwM(AtomicLong atomicLong, long j) {
        long j2;
        do {
            j2 = atomicLong.get();
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLong.compareAndSet(j2, OooO00o(j2, j)));
        return j2;
    }

    /* JADX WARNING: type inference failed for: r7v0, types: [com.moloco.sdk.internal.publisher.OooOOO0, java.lang.Object] */
    public static final com.moloco.sdk.internal.publisher.SJowARcXwM Wja3o2vx62(C8577R7N8DF4OVS r7n8df4ovs, Function1 function1, String str, Function1 function12, AdFormatType adFormatType, C6901OooO0oo oooO0oo) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(adFormatType, "adFormatType");
        C8255OooO0o0.OooOOO0(oooO0oo, "webViewChecker");
        return new com.moloco.sdk.internal.publisher.SJowARcXwM(r7n8df4ovs, function1, str, function12, (com.moloco.sdk.internal.ortb.HISPj7KHQ7) com.moloco.sdk.internal.ortb.Wja3o2vx62.HISPj7KHQ7.getValue(), new Object(), adFormatType, oooO0oo);
    }

    public static final boolean cWbN6pumKk(String str) {
        C8255OooO0o0.OooOOO0(str, "<this>");
        boolean matches = Patterns.WEB_URL.matcher(str).matches();
        if (!matches) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "HttpRequestClient", "URL is invalid. ".concat(str), (Throwable) null, false, 12, (Object) null);
        }
        return matches;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object eyd3OXAZgV(io.ktor.client.HISPj7KHQ7 r12, java.lang.String r13, java.lang.String r14, byte[] r15, oOOO0O0O.oO0O0O.DxDJysLV5r r16, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r17) {
        /*
            r0 = r17
            boolean r1 = r0 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$c
            if (r1 == 0) goto L_0x0015
            r1 = r0
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$c r1 = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$c) r1
            int r2 = r1.f6813b
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0015
            int r2 = r2 - r3
            r1.f6813b = r2
            goto L_0x001a
        L_0x0015:
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$c r1 = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$c
            r1.<init>(r0)
        L_0x001a:
            java.lang.Object r0 = r1.a
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.f6813b
            r4 = 1
            if (r3 == 0) goto L_0x0031
            if (r3 != r4) goto L_0x0029
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)     // Catch:{ Exception -> 0x0055 }
            goto L_0x004e
        L_0x0029:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0031:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            kotlinx.coroutines.eyd3OXAZgV r0 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()     // Catch:{ Exception -> 0x0055 }
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$d r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e$d     // Catch:{ Exception -> 0x0055 }
            r11 = 0
            r5 = r3
            r6 = r12
            r7 = r13
            r8 = r14
            r9 = r15
            r10 = r16
            r5.<init>(r6, r7, r8, r9, r10, r11)     // Catch:{ Exception -> 0x0055 }
            r1.f6813b = r4     // Catch:{ Exception -> 0x0055 }
            java.lang.Object r0 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r0, r3, r1)     // Catch:{ Exception -> 0x0055 }
            if (r0 != r2) goto L_0x004e
            return r2
        L_0x004e:
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch:{ Exception -> 0x0055 }
            boolean r0 = r0.booleanValue()     // Catch:{ Exception -> 0x0055 }
            goto L_0x0056
        L_0x0055:
            r0 = 0
        L_0x0056:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.eyd3OXAZgV(io.ktor.client.HISPj7KHQ7, java.lang.String, java.lang.String, byte[], oOOO0O0O.oO0O0O.DxDJysLV5r, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public static void o000oOoO(Class cls) {
        String name = cls.getName();
        C8252OooO0OO.OooOo00(new ProtocolViolationException(C2371HISPj7KHQ7.OooO00o("It is not allowed to subscribe with a(n) ", name, " multiple times. Please create a fresh instance of ", name, " and subscribe that to the target source instead.")));
    }

    public abstract Object OooOOO();

    public abstract void OoooO0(C1786OooOoo0 oooOoo0);

    public abstract void OoooO00(Throwable th);
}
