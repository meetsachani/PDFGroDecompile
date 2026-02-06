package oOOO0O0O.oO0O00o0;

import androidx.core.app.NotificationCompat;
import com.ironsource.dc;
import io.ktor.client.plugins.HISPj7KHQ7;
import io.ktor.client.request.Wja3o2vx62;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0O0O.DxDJysLV5r;
import oOOO0O0O.oO0O0O.OooOO0;
import oOOO0O0O.oO0O0O.eyd3OXAZgV;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oOo0oooO.C9932OooO00o;
import oOOO0O0O.ooOOO00O.C9944HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class OooO0o {
    public static final HISPj7KHQ7 HISPj7KHQ7 = new HISPj7KHQ7(3);
    /* access modifiers changed from: private */
    @NotNull
    public static final C7721HISPj7KHQ7 key = new C7721HISPj7KHQ7("HttpPlainText");
    @NotNull
    private final String acceptCharsetHeader;
    @NotNull
    private final Charset requestCharset;
    @NotNull
    private final Charset responseCharsetFallback;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: java.nio.charset.Charset} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public OooO0o(java.util.Set r9, java.util.Map r10, java.nio.charset.Charset r11, java.nio.charset.Charset r12) {
        /*
            r8 = this;
            java.lang.String r0 = "charsets"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            java.lang.String r0 = "charsetQuality"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            java.lang.String r0 = "responseCharsetFallback"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            r8.<init>()
            r8.responseCharsetFallback = r12
            java.util.List r12 = oOOO0O0O.oO0oO0.OooOo.OooO0oO(r10)
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB r0 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB
            r1 = 25
            r0.<init>(r1)
            java.util.List r12 = oOOO0O0O.oO0oO0.OooOO0.o0000o0o(r12, r0)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r9 = r9.iterator()
        L_0x0030:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L_0x0049
            java.lang.Object r1 = r9.next()
            r2 = r1
            java.nio.charset.Charset r2 = (java.nio.charset.Charset) r2
            boolean r2 = r10.containsKey(r2)
            r2 = r2 ^ 1
            if (r2 == 0) goto L_0x0030
            r0.add(r1)
            goto L_0x0030
        L_0x0049:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB r9 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB
            r10 = 24
            r9.<init>(r10)
            java.util.List r9 = oOOO0O0O.oO0oO0.OooOO0.o0000o0o(r0, r9)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r0 = r9
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0060:
            boolean r1 = r0.hasNext()
            java.lang.String r2 = ","
            if (r1 == 0) goto L_0x007f
            java.lang.Object r1 = r0.next()
            java.nio.charset.Charset r1 = (java.nio.charset.Charset) r1
            int r3 = r10.length()
            if (r3 <= 0) goto L_0x0077
            r10.append(r2)
        L_0x0077:
            java.lang.String r1 = oOOO0O0O.ooOOO00O.C9944HISPj7KHQ7.R7N8DF4OVS(r1)
            r10.append(r1)
            goto L_0x0060
        L_0x007f:
            r0 = r12
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0086:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00ec
            java.lang.Object r1 = r0.next()
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r3 = r1.component1()
            java.nio.charset.Charset r3 = (java.nio.charset.Charset) r3
            java.lang.Object r1 = r1.component2()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            int r4 = r10.length()
            if (r4 <= 0) goto L_0x00ab
            r10.append(r2)
        L_0x00ab:
            double r4 = (double) r1
            r6 = 0
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 > 0) goto L_0x00e0
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 > 0) goto L_0x00e0
            r4 = 100
            float r4 = (float) r4
            float r4 = r4 * r1
            int r1 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r4)
            double r4 = (double) r1
            r6 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r4 = r4 / r6
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = oOOO0O0O.ooOOO00O.C9944HISPj7KHQ7.R7N8DF4OVS(r3)
            r1.append(r3)
            java.lang.String r3 = ";q="
            r1.append(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r10.append(r1)
            goto L_0x0086
        L_0x00e0:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Check failed."
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L_0x00ec:
            int r0 = r10.length()
            if (r0 != 0) goto L_0x00fb
            java.nio.charset.Charset r0 = r8.responseCharsetFallback
            java.lang.String r0 = oOOO0O0O.ooOOO00O.C9944HISPj7KHQ7.R7N8DF4OVS(r0)
            r10.append(r0)
        L_0x00fb:
            java.lang.String r10 = r10.toString()
            java.lang.String r0 = "StringBuilder().apply(builderAction).toString()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r10, r0)
            r8.acceptCharsetHeader = r10
            if (r11 != 0) goto L_0x0127
            java.lang.Object r9 = oOOO0O0O.oO0oO0.OooOO0.o0000(r9)
            r11 = r9
            java.nio.charset.Charset r11 = (java.nio.charset.Charset) r11
            if (r11 != 0) goto L_0x0127
            java.lang.Object r9 = oOOO0O0O.oO0oO0.OooOO0.o0000(r12)
            kotlin.Pair r9 = (kotlin.Pair) r9
            if (r9 == 0) goto L_0x0121
            java.lang.Object r9 = r9.getFirst()
            java.nio.charset.Charset r9 = (java.nio.charset.Charset) r9
        L_0x011f:
            r11 = r9
            goto L_0x0123
        L_0x0121:
            r9 = 0
            goto L_0x011f
        L_0x0123:
            if (r11 != 0) goto L_0x0127
            java.nio.charset.Charset r11 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7
        L_0x0127:
            r8.requestCharset = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0O00o0.OooO0o.<init>(java.util.Set, java.util.Map, java.nio.charset.Charset, java.nio.charset.Charset):void");
    }

    public static final C9932OooO00o Wja3o2vx62(OooO0o oooO0o, Wja3o2vx62 wja3o2vx62, String str, DxDJysLV5r dxDJysLV5r) {
        Charset charset;
        oooO0o.getClass();
        DxDJysLV5r HISPj7KHQ72 = dxDJysLV5r == null ? eyd3OXAZgV.HISPj7KHQ7() : dxDJysLV5r;
        if (dxDJysLV5r == null || (charset = C4651Wja3o2vx62.OooOO0(dxDJysLV5r)) == null) {
            charset = oooO0o.requestCharset;
        }
        oOOO0O0O.oOOOOo00.HISPj7KHQ7 HISPj7KHQ73 = C7681OooO0oO.LOGGER;
        HISPj7KHQ73.trace("Sending request body to " + wja3o2vx62.OyIbF7L6XB() + " as text/plain with charset " + charset);
        C8255OooO0o0.OooOOO0(HISPj7KHQ72, "<this>");
        C8255OooO0o0.OooOOO0(charset, dc.M);
        return new C9932OooO00o(str, HISPj7KHQ72.R7N8DF4OVS(C9944HISPj7KHQ7.R7N8DF4OVS(charset)));
    }

    public final String DxDJysLV5r(io.ktor.client.call.HISPj7KHQ7 hISPj7KHQ7, C7737BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, NotificationCompat.CATEGORY_CALL);
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "body");
        Charset Oooo0O0 = C6676OooO0o.Oooo0O0(hISPj7KHQ7.R7N8DF4OVS());
        if (Oooo0O0 == null) {
            Oooo0O0 = this.responseCharsetFallback;
        }
        oOOO0O0O.oOOOOo00.HISPj7KHQ7 HISPj7KHQ72 = C7681OooO0oO.LOGGER;
        HISPj7KHQ72.trace("Reading response body for " + hISPj7KHQ7.BsUTWEAMAI().getUrl() + " as String with charset " + Oooo0O0);
        C8255OooO0o0.OooOOO0(Oooo0O0, dc.M);
        CharsetDecoder newDecoder = Oooo0O0.newDecoder();
        C8255OooO0o0.OooOO0o(newDecoder, "charset.newDecoder()");
        return C8258OooOO0.OooOOO0(newDecoder, bsUTWEAMAI, Integer.MAX_VALUE);
    }

    public final void eyd3OXAZgV(Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "context");
        if (wja3o2vx62.HISPj7KHQ7().SJowARcXwM(OooOO0.Wja3o2vx62()) == null) {
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 HISPj7KHQ72 = C7681OooO0oO.LOGGER;
            HISPj7KHQ72.trace("Adding Accept-Charset=" + this.acceptCharsetHeader + " to " + wja3o2vx62.OyIbF7L6XB());
            wja3o2vx62.HISPj7KHQ7().OooO0O0(OooOO0.Wja3o2vx62(), this.acceptCharsetHeader);
        }
    }
}
