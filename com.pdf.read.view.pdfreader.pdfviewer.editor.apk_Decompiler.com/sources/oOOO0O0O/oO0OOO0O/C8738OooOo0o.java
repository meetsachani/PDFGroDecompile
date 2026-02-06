package oOOO0O0O.oO0ooO0O;

import com.ironsource.d9;
import java.util.List;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.json.internal.Wja3o2vx62;
import kotlinx.serialization.json.internal.WriteMode;
import kotlinx.serialization.json.internal.eyd3OXAZgV;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oo.C8534HISPj7KHQ7;
import oOOO0O0O.oO0oo0o0.C8600HISPj7KHQ7;
import oOOO0O0O.oO0ooO0.C8638SJowARcXwM;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import oOOO0O0O.oO0ooO0.C8640cWbN6pumKk;
import oOOO0O0O.oO0ooO00.C8705Wja3o2vx62;
import oOOO0O0O.oO0ooO0o.C8752eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0ooO0O.OooOo0o  reason: case insensitive filesystem */
public final class C8738OooOo0o extends C5505OooOOO0 implements C8638SJowARcXwM {
    public final C8716HISPj7KHQ7 HISPj7KHQ7;
    @NotNull
    private final C8640cWbN6pumKk configuration;
    private int currentIndex = -1;
    @Nullable
    private C8736OooOo0 discriminatorHolder;
    @Nullable
    private final Wja3o2vx62 elementMarker;
    @NotNull
    private final C8639Wja3o2vx62 json;
    @NotNull
    private final WriteMode mode;
    @NotNull
    private final C8752eyd3OXAZgV serializersModule;

    public C8738OooOo0o(C8639Wja3o2vx62 wja3o2vx62, WriteMode writeMode, C8716HISPj7KHQ7 hISPj7KHQ7, SerialDescriptor serialDescriptor, C8736OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "json");
        C8255OooO0o0.OooOOO0(writeMode, d9.a.t);
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "lexer");
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        this.json = wja3o2vx62;
        this.mode = writeMode;
        this.HISPj7KHQ7 = hISPj7KHQ7;
        this.serializersModule = wja3o2vx62.DxDJysLV5r();
        this.discriminatorHolder = oooOo0;
        C8640cWbN6pumKk eyd3OXAZgV = wja3o2vx62.eyd3OXAZgV();
        this.configuration = eyd3OXAZgV;
        this.elementMarker = eyd3OXAZgV.OyIbF7L6XB() ? null : new Wja3o2vx62(serialDescriptor);
    }

    public final int BsUTWEAMAI(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "enumDescriptor");
        return eyd3OXAZgV.BsUTWEAMAI(serialDescriptor, this.json, OooOOOO(), " at path ".concat(this.HISPj7KHQ7.Wja3o2vx62.HISPj7KHQ7()));
    }

    public final C8639Wja3o2vx62 DxDJysLV5r() {
        return this.json;
    }

    public final C8752eyd3OXAZgV HISPj7KHQ7() {
        return this.serializersModule;
    }

    public final long OooO0O0() {
        return this.HISPj7KHQ7.SJowARcXwM();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00d5, code lost:
        r1 = r0.elementMarker;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00d7, code lost:
        if (r1 == null) goto L_0x00dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00d9, code lost:
        r1.eyd3OXAZgV(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00dc, code lost:
        r11 = r6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int OooO0Oo(kotlinx.serialization.descriptors.SerialDescriptor r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            java.lang.String r2 = "descriptor"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r2)
            kotlinx.serialization.json.internal.WriteMode r2 = r0.mode
            int[] r3 = oOOO0O0O.oO0ooO0O.C8737OooOo0O.HISPj7KHQ7
            int r2 = r2.ordinal()
            r2 = r3[r2]
            java.lang.String r3 = "object"
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r4 = r0.HISPj7KHQ7
            r5 = 2
            r6 = 4
            r7 = 0
            r8 = 0
            r9 = 58
            r10 = 1
            r11 = -1
            if (r2 == r5) goto L_0x01e5
            r5 = 6
            if (r2 == r6) goto L_0x0057
            boolean r1 = r4.OooOOOo()
            boolean r2 = r4.Wja3o2vx62()
            if (r2 == 0) goto L_0x0041
            int r2 = r0.currentIndex
            if (r2 == r11) goto L_0x003b
            if (r1 == 0) goto L_0x0035
            goto L_0x003b
        L_0x0035:
            java.lang.String r1 = "Expected end of the array or comma"
            oOOO0O0O.oO0ooO0O.C8716HISPj7KHQ7.OooO0oO(r4, r1, r7, r8, r5)
            throw r8
        L_0x003b:
            int r11 = r2 + 1
            r0.currentIndex = r11
            goto L_0x023a
        L_0x0041:
            if (r1 == 0) goto L_0x023a
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r1 = r0.json
            oOOO0O0O.oO0ooO0.cWbN6pumKk r1 = r1.eyd3OXAZgV()
            boolean r1 = r1.eyd3OXAZgV()
            if (r1 == 0) goto L_0x0051
            goto L_0x023a
        L_0x0051:
            java.lang.String r1 = "array"
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo00O(r4, r1)
            throw r8
        L_0x0057:
            boolean r2 = r4.OooOOOo()
        L_0x005b:
            boolean r6 = r4.Wja3o2vx62()
            if (r6 == 0) goto L_0x01c9
            oOOO0O0O.oO0ooO0.cWbN6pumKk r2 = r0.configuration
            boolean r2 = r2.OooO0o()
            if (r2 == 0) goto L_0x006e
            java.lang.String r2 = r4.OooO0OO()
            goto L_0x0072
        L_0x006e:
            java.lang.String r2 = r4.DxDJysLV5r()
        L_0x0072:
            r4.cWbN6pumKk(r9)
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r6 = r0.json
            int r6 = kotlinx.serialization.json.internal.eyd3OXAZgV.DxDJysLV5r(r1, r6, r2)
            r12 = -3
            if (r6 == r12) goto L_0x00df
            oOOO0O0O.oO0ooO0.cWbN6pumKk r13 = r0.configuration
            boolean r13 = r13.R7N8DF4OVS()
            if (r13 == 0) goto L_0x00d5
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r13 = r0.json
            boolean r14 = r1.OyIbF7L6XB(r6)
            if (r14 != 0) goto L_0x008f
            goto L_0x00d5
        L_0x008f:
            kotlinx.serialization.descriptors.SerialDescriptor r14 = r1.cWbN6pumKk(r6)
            boolean r15 = r14.Wja3o2vx62()
            if (r15 != 0) goto L_0x00a0
            boolean r15 = r4.OooOOo0(r10)
            if (r15 == 0) goto L_0x00a0
            goto L_0x00cf
        L_0x00a0:
            oOOO0O0O.oO0oo0oo.OooO0O0 r15 = r14.getKind()
            oOOO0O0O.oO0oo0oo.OooO00o r9 = oOOO0O0O.oO0oo0oo.C8606OooO00o.HISPj7KHQ7
            boolean r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r15, r9)
            if (r9 == 0) goto L_0x00d5
            boolean r9 = r14.Wja3o2vx62()
            if (r9 == 0) goto L_0x00b9
            boolean r9 = r4.OooOOo0(r7)
            if (r9 == 0) goto L_0x00b9
            goto L_0x00d5
        L_0x00b9:
            oOOO0O0O.oO0ooO0.cWbN6pumKk r9 = r0.configuration
            boolean r9 = r9.OooO0o()
            java.lang.String r9 = r4.OooOOO0(r9)
            if (r9 != 0) goto L_0x00c6
            goto L_0x00d5
        L_0x00c6:
            int r9 = kotlinx.serialization.json.internal.eyd3OXAZgV.DxDJysLV5r(r14, r13, r9)
            if (r9 != r12) goto L_0x00d5
            r4.OyIbF7L6XB()
        L_0x00cf:
            boolean r6 = r4.OooOOOo()
            r9 = r7
            goto L_0x00e1
        L_0x00d5:
            kotlinx.serialization.json.internal.Wja3o2vx62 r1 = r0.elementMarker
            if (r1 == 0) goto L_0x00dc
            r1.eyd3OXAZgV(r6)
        L_0x00dc:
            r11 = r6
            goto L_0x023a
        L_0x00df:
            r6 = r7
            r9 = r10
        L_0x00e1:
            if (r9 == 0) goto L_0x01c7
            oOOO0O0O.oO0ooO0.cWbN6pumKk r6 = r0.configuration
            boolean r6 = r6.OooO00o()
            if (r6 != 0) goto L_0x011a
            oOOO0O0O.oO0ooO0O.OooOo0 r6 = r0.discriminatorHolder
            if (r6 == 0) goto L_0x00fa
            java.lang.String r9 = r6.HISPj7KHQ7
            boolean r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r9, r2)
            if (r9 == 0) goto L_0x00fa
            r6.HISPj7KHQ7 = r8
            goto L_0x011a
        L_0x00fa:
            int r1 = r4.HISPj7KHQ7
            java.lang.String r3 = r4.OooOO0()
            java.lang.CharSequence r1 = r3.subSequence(r7, r1)
            java.lang.String r1 = r1.toString()
            int r1 = oOOO0O0O.oO0oOo00.OooOO0.o0000(r1, r2, r5)
            java.lang.String r3 = "Encountered an unknown key '"
            r5 = 39
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.eyd3OXAZgV(r5, r3, r2)
            java.lang.String r3 = "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys."
            r4.OooO0o(r1, r2, r3)
            throw r8
        L_0x011a:
            oOOO0O0O.oO0ooO0.cWbN6pumKk r2 = r0.configuration
            boolean r2 = r2.OooO0o()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            byte r9 = r4.OooOO0o()
            r12 = 8
            if (r9 == r12) goto L_0x0134
            if (r9 == r5) goto L_0x0134
            r4.OooO0O0()
            goto L_0x01b9
        L_0x0134:
            byte r9 = r4.OooOO0o()
            if (r9 != r10) goto L_0x0144
            if (r2 == 0) goto L_0x0140
            r4.OooO0O0()
            goto L_0x0134
        L_0x0140:
            r4.DxDJysLV5r()
            goto L_0x0134
        L_0x0144:
            if (r9 != r12) goto L_0x0147
            goto L_0x0149
        L_0x0147:
            if (r9 != r5) goto L_0x0151
        L_0x0149:
            java.lang.Byte r9 = java.lang.Byte.valueOf(r9)
            r6.add(r9)
            goto L_0x01b0
        L_0x0151:
            r13 = 9
            oOOO0O0O.oO0ooO0O.OooO r14 = r4.Wja3o2vx62
            if (r9 != r13) goto L_0x0180
            java.lang.Object r9 = oOOO0O0O.oO0oO0.OooOO0.o000OO(r6)
            java.lang.Number r9 = (java.lang.Number) r9
            byte r9 = r9.byteValue()
            if (r9 != r12) goto L_0x0167
            oOOO0O0O.oO0oO0.C8182OooOOOo.o000OOo(r6)
            goto L_0x01b0
        L_0x0167:
            int r1 = r4.HISPj7KHQ7
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "found ] instead of } at path: "
            r2.<init>(r3)
            r2.append(r14)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = r4.OooOO0()
            kotlinx.serialization.json.internal.JsonDecodingException r1 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.DxDJysLV5r(r1, r2, r3)
            throw r1
        L_0x0180:
            r13 = 7
            if (r9 != r13) goto L_0x01ac
            java.lang.Object r9 = oOOO0O0O.oO0oO0.OooOO0.o000OO(r6)
            java.lang.Number r9 = (java.lang.Number) r9
            byte r9 = r9.byteValue()
            if (r9 != r5) goto L_0x0193
            oOOO0O0O.oO0oO0.C8182OooOOOo.o000OOo(r6)
            goto L_0x01b0
        L_0x0193:
            int r1 = r4.HISPj7KHQ7
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "found } instead of ] at path: "
            r2.<init>(r3)
            r2.append(r14)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = r4.OooOO0()
            kotlinx.serialization.json.internal.JsonDecodingException r1 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.DxDJysLV5r(r1, r2, r3)
            throw r1
        L_0x01ac:
            r13 = 10
            if (r9 == r13) goto L_0x01c1
        L_0x01b0:
            r4.BsUTWEAMAI()
            int r9 = r6.size()
            if (r9 != 0) goto L_0x0134
        L_0x01b9:
            boolean r2 = r4.OooOOOo()
        L_0x01bd:
            r9 = 58
            goto L_0x005b
        L_0x01c1:
            java.lang.String r1 = "Unexpected end of input due to malformed JSON during ignoring unknown keys"
            oOOO0O0O.oO0ooO0O.C8716HISPj7KHQ7.OooO0oO(r4, r1, r7, r8, r5)
            throw r8
        L_0x01c7:
            r2 = r6
            goto L_0x01bd
        L_0x01c9:
            if (r2 == 0) goto L_0x01dc
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r1 = r0.json
            oOOO0O0O.oO0ooO0.cWbN6pumKk r1 = r1.eyd3OXAZgV()
            boolean r1 = r1.eyd3OXAZgV()
            if (r1 == 0) goto L_0x01d8
            goto L_0x01dc
        L_0x01d8:
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo00O(r4, r3)
            throw r8
        L_0x01dc:
            kotlinx.serialization.json.internal.Wja3o2vx62 r1 = r0.elementMarker
            if (r1 == 0) goto L_0x023a
            int r11 = r1.DxDJysLV5r()
            goto L_0x023a
        L_0x01e5:
            int r1 = r0.currentIndex
            int r2 = r1 % 2
            if (r2 == 0) goto L_0x01ed
            r2 = r10
            goto L_0x01ee
        L_0x01ed:
            r2 = r7
        L_0x01ee:
            if (r2 == 0) goto L_0x01f7
            if (r1 == r11) goto L_0x01fc
            boolean r7 = r4.OooOOOo()
            goto L_0x01fc
        L_0x01f7:
            r1 = 58
            r4.cWbN6pumKk(r1)
        L_0x01fc:
            boolean r1 = r4.Wja3o2vx62()
            if (r1 == 0) goto L_0x0227
            if (r2 == 0) goto L_0x0220
            int r1 = r0.currentIndex
            if (r1 != r11) goto L_0x0215
            r1 = r7 ^ 1
            int r2 = r4.HISPj7KHQ7
            if (r1 == 0) goto L_0x020f
            goto L_0x0220
        L_0x020f:
            java.lang.String r1 = "Unexpected leading comma"
            oOOO0O0O.oO0ooO0O.C8716HISPj7KHQ7.OooO0oO(r4, r1, r2, r8, r6)
            throw r8
        L_0x0215:
            int r1 = r4.HISPj7KHQ7
            if (r7 == 0) goto L_0x021a
            goto L_0x0220
        L_0x021a:
            java.lang.String r2 = "Expected comma after the key-value pair"
            oOOO0O0O.oO0ooO0O.C8716HISPj7KHQ7.OooO0oO(r4, r2, r1, r8, r6)
            throw r8
        L_0x0220:
            int r1 = r0.currentIndex
            int r11 = r1 + 1
            r0.currentIndex = r11
            goto L_0x023a
        L_0x0227:
            if (r7 == 0) goto L_0x023a
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r1 = r0.json
            oOOO0O0O.oO0ooO0.cWbN6pumKk r1 = r1.eyd3OXAZgV()
            boolean r1 = r1.eyd3OXAZgV()
            if (r1 == 0) goto L_0x0236
            goto L_0x023a
        L_0x0236:
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo00O(r4, r3)
            throw r8
        L_0x023a:
            kotlinx.serialization.json.internal.WriteMode r1 = r0.mode
            kotlinx.serialization.json.internal.WriteMode r2 = kotlinx.serialization.json.internal.WriteMode.MAP
            if (r1 == r2) goto L_0x0245
            oOOO0O0O.oO0ooO0O.OooO r1 = r4.Wja3o2vx62
            r1.R7N8DF4OVS(r11)
        L_0x0245:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0ooO0O.C8738OooOo0o.OooO0Oo(kotlinx.serialization.descriptors.SerialDescriptor):int");
    }

    public final Decoder OooO0o0(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        return C8739OooOoO.HISPj7KHQ7(serialDescriptor) ? new C8724OooO0oO(this.HISPj7KHQ7, this.json) : this;
    }

    public final short OooO0oO() {
        C8716HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        long SJowARcXwM = hISPj7KHQ7.SJowARcXwM();
        short s = (short) ((int) SJowARcXwM);
        if (SJowARcXwM == ((long) s)) {
            return s;
        }
        C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ7, "Failed to parse short for input '" + SJowARcXwM + '\'', 0, (String) null, 6);
        throw null;
    }

    public final float OooO0oo() {
        C8716HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        String OooO0O0 = hISPj7KHQ7.OooO0O0();
        try {
            float parseFloat = Float.parseFloat(OooO0O0);
            if (this.json.eyd3OXAZgV().HISPj7KHQ7() || (!Float.isInfinite(parseFloat) && !Float.isNaN(parseFloat))) {
                return parseFloat;
            }
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OoooOOo(hISPj7KHQ7, Float.valueOf(parseFloat));
            throw null;
        } catch (IllegalArgumentException unused) {
            C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ7, OooOOO0.eyd3OXAZgV('\'', "Failed to parse type 'float' for input '", OooO0O0), 0, (String) null, 6);
            throw null;
        }
    }

    public final double OooOO0() {
        C8716HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        String OooO0O0 = hISPj7KHQ7.OooO0O0();
        try {
            double parseDouble = Double.parseDouble(OooO0O0);
            if (this.json.eyd3OXAZgV().HISPj7KHQ7() || (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble))) {
                return parseDouble;
            }
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OoooOOo(hISPj7KHQ7, Double.valueOf(parseDouble));
            throw null;
        } catch (IllegalArgumentException unused) {
            C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ7, OooOOO0.eyd3OXAZgV('\'', "Failed to parse type 'double' for input '", OooO0O0), 0, (String) null, 6);
            throw null;
        }
    }

    public final boolean OooOO0O() {
        boolean z;
        boolean z2;
        C8716HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        int OooOOOO = hISPj7KHQ7.OooOOOO();
        if (OooOOOO != hISPj7KHQ7.OooOO0().length()) {
            if (hISPj7KHQ7.OooOO0().charAt(OooOOOO) == '\"') {
                OooOOOO++;
                z = true;
            } else {
                z = false;
            }
            int OooOOO = hISPj7KHQ7.OooOOO(OooOOOO);
            if (OooOOO >= hISPj7KHQ7.OooOO0().length() || OooOOO == -1) {
                C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ7, "EOF", 0, (String) null, 6);
                throw null;
            }
            int i = OooOOO + 1;
            char charAt = hISPj7KHQ7.OooOO0().charAt(OooOOO) | ' ';
            if (charAt == 'f') {
                hISPj7KHQ7.eyd3OXAZgV(i, "alse");
                z2 = false;
            } else if (charAt == 't') {
                hISPj7KHQ7.eyd3OXAZgV(i, "rue");
                z2 = true;
            } else {
                C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ7, "Expected valid boolean literal prefix, but had '" + hISPj7KHQ7.OooO0O0() + '\'', 0, (String) null, 6);
                throw null;
            }
            if (z) {
                if (hISPj7KHQ7.HISPj7KHQ7 == hISPj7KHQ7.OooOO0().length()) {
                    C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ7, "EOF", 0, (String) null, 6);
                    throw null;
                } else if (hISPj7KHQ7.OooOO0().charAt(hISPj7KHQ7.HISPj7KHQ7) == '\"') {
                    hISPj7KHQ7.HISPj7KHQ7++;
                } else {
                    C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ7, "Expected closing quotation mark", 0, (String) null, 6);
                    throw null;
                }
            }
            return z2;
        }
        C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ7, "EOF", 0, (String) null, 6);
        throw null;
    }

    public final char OooOO0o() {
        C8716HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        String OooO0O0 = hISPj7KHQ7.OooO0O0();
        if (OooO0O0.length() == 1) {
            return OooO0O0.charAt(0);
        }
        C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ7, OooOOO0.eyd3OXAZgV('\'', "Expected single char, but got '", OooO0O0), 0, (String) null, 6);
        throw null;
    }

    public final Object OooOOO0(SerialDescriptor serialDescriptor, int i, C8600HISPj7KHQ7 hISPj7KHQ7, Object obj) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "deserializer");
        boolean z = this.mode == WriteMode.MAP && (i & 1) == 0;
        C8716HISPj7KHQ7 hISPj7KHQ72 = this.HISPj7KHQ7;
        if (z) {
            hISPj7KHQ72.Wja3o2vx62.DxDJysLV5r();
        }
        Object OooOOO0 = super.OooOOO0(serialDescriptor, i, hISPj7KHQ7, obj);
        if (z) {
            hISPj7KHQ72.Wja3o2vx62.BsUTWEAMAI(OooOOO0);
        }
        return OooOOO0;
    }

    public final String OooOOOO() {
        boolean OooO0o = this.configuration.OooO0o();
        C8716HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        return OooO0o ? hISPj7KHQ7.OooO0OO() : hISPj7KHQ7.OyIbF7L6XB();
    }

    /* JADX WARNING: type inference failed for: r3v8, types: [java.lang.Object, oOOO0O0O.oO0ooO0O.OooOo0] */
    public final Object OooOOoo(C8600HISPj7KHQ7 hISPj7KHQ7) {
        C8716HISPj7KHQ7 hISPj7KHQ72 = this.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "deserializer");
        try {
            if (hISPj7KHQ7 instanceof C8705Wja3o2vx62) {
                if (!this.json.eyd3OXAZgV().OooO0o0()) {
                    String OyIbF7L6XB = DxDJysLV5r.OyIbF7L6XB(hISPj7KHQ7.getDescriptor(), this.json);
                    String OooOO0O = hISPj7KHQ72.OooOO0O(OyIbF7L6XB, this.configuration.OooO0o());
                    if (OooOO0O == null) {
                        return DxDJysLV5r.OooO0OO(this, hISPj7KHQ7);
                    }
                    C8600HISPj7KHQ7 OooOoOO = C8275HISPj7KHQ7.OooOoOO((C8705Wja3o2vx62) hISPj7KHQ7, this, OooOO0O);
                    ? obj = new Object();
                    obj.HISPj7KHQ7 = OyIbF7L6XB;
                    this.discriminatorHolder = obj;
                    return OooOoOO.deserialize(this);
                }
            }
            return hISPj7KHQ7.deserialize(this);
        } catch (SerializationException e) {
            String message = e.getMessage();
            C8255OooO0o0.OooOO0(message);
            String o0000O0 = OooOO0.o0000O0(OooOO0.o0000o0o(message, 10), ".");
            String message2 = e.getMessage();
            C8255OooO0o0.OooOO0(message2);
            C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ72, o0000O0, 0, OooOO0.o0000Oo(10, message2, ""), 2);
            throw null;
        } catch (MissingFieldException e2) {
            String message3 = e2.getMessage();
            C8255OooO0o0.OooOO0(message3);
            if (OooOO0.o0Oo0oo(message3, "at path", false)) {
                throw e2;
            }
            List<String> missingFields = e2.getMissingFields();
            throw new MissingFieldException(missingFields, e2.getMessage() + " at path: " + hISPj7KHQ72.Wja3o2vx62.HISPj7KHQ7(), e2);
        }
    }

    public final boolean OooOo00() {
        Wja3o2vx62 wja3o2vx62 = this.elementMarker;
        return !(wja3o2vx62 != null ? wja3o2vx62.Wja3o2vx62() : false) && !this.HISPj7KHQ7.OooOOo0(true);
    }

    public final byte OooOo0o() {
        C8716HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        long SJowARcXwM = hISPj7KHQ7.SJowARcXwM();
        byte b2 = (byte) ((int) SJowARcXwM);
        if (SJowARcXwM == ((long) b2)) {
            return b2;
        }
        C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ7, "Failed to parse byte for input '" + SJowARcXwM + '\'', 0, (String) null, 6);
        throw null;
    }

    public final int SJowARcXwM() {
        C8716HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        long SJowARcXwM = hISPj7KHQ7.SJowARcXwM();
        int i = (int) SJowARcXwM;
        if (SJowARcXwM == ((long) i)) {
            return i;
        }
        C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ7, "Failed to parse int for input '" + SJowARcXwM + '\'', 0, (String) null, 6);
        throw null;
    }

    public final C8534HISPj7KHQ7 Wja3o2vx62(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "descriptor");
        WriteMode OooOoO0 = HISPj7KHQ7.OooOoO0(serialDescriptor, this.json);
        C8716HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        hISPj7KHQ7.Wja3o2vx62.eyd3OXAZgV(serialDescriptor);
        hISPj7KHQ7.cWbN6pumKk(OooOoO0.begin);
        if (hISPj7KHQ7.OooOO0o() != 4) {
            int i = C8737OooOo0O.HISPj7KHQ7[OooOoO0.ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                return new C8738OooOo0o(this.json, OooOoO0, this.HISPj7KHQ7, serialDescriptor, this.discriminatorHolder);
            } else if (this.mode == OooOoO0 && this.json.eyd3OXAZgV().OyIbF7L6XB()) {
                return this;
            } else {
                return new C8738OooOo0o(this.json, OooOoO0, this.HISPj7KHQ7, serialDescriptor, this.discriminatorHolder);
            }
        } else {
            C8716HISPj7KHQ7.OooO0oO(hISPj7KHQ7, "Unexpected leading comma", 0, (String) null, 6);
            throw null;
        }
    }

    public final kotlinx.serialization.json.Wja3o2vx62 cWbN6pumKk() {
        return new kotlinx.serialization.json.internal.DxDJysLV5r(this.json.eyd3OXAZgV(), this.HISPj7KHQ7).eyd3OXAZgV();
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(kotlinx.serialization.descriptors.SerialDescriptor r3) {
        /*
            r2 = this;
            java.lang.String r0 = "descriptor"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r0 = r2.json
            oOOO0O0O.oO0ooO0.cWbN6pumKk r0 = r0.eyd3OXAZgV()
            boolean r0 = r0.OooO00o()
            if (r0 == 0) goto L_0x001e
            int r0 = r3.DxDJysLV5r()
            if (r0 != 0) goto L_0x001e
        L_0x0017:
            int r0 = r2.OooO0Oo(r3)
            r1 = -1
            if (r0 != r1) goto L_0x0017
        L_0x001e:
            oOOO0O0O.oO0ooO0O.HISPj7KHQ7 r3 = r2.HISPj7KHQ7
            boolean r0 = r3.OooOOOo()
            if (r0 == 0) goto L_0x003a
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r0 = r2.json
            oOOO0O0O.oO0ooO0.cWbN6pumKk r0 = r0.eyd3OXAZgV()
            boolean r0 = r0.eyd3OXAZgV()
            if (r0 == 0) goto L_0x0033
            goto L_0x003a
        L_0x0033:
            java.lang.String r0 = ""
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo00O(r3, r0)
            r3 = 0
            throw r3
        L_0x003a:
            kotlinx.serialization.json.internal.WriteMode r0 = r2.mode
            char r0 = r0.end
            r3.cWbN6pumKk(r0)
            oOOO0O0O.oO0ooO0O.OooO r3 = r3.Wja3o2vx62
            r3.Wja3o2vx62()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0ooO0O.C8738OooOo0o.eyd3OXAZgV(kotlinx.serialization.descriptors.SerialDescriptor):void");
    }
}
