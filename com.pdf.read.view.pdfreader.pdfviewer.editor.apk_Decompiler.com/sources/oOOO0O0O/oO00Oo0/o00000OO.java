package oOOO0O0O.oO00oO0;

import com.ironsource.ne;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.Oooo000;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class o00000OO {
    @NotNull
    public static final C7489o000000o Companion = new C7489o000000o((C8263OyIbF7L6XB) null);
    @Nullable
    private final String carrier;
    @Nullable
    private o00000O ext;
    private int h;
    @Nullable
    private String ifa;
    @Nullable
    private Integer lmt;
    @NotNull
    private final String make;
    @NotNull
    private final String model;
    @NotNull
    private final String os;
    @NotNull
    private final String osv;
    @Nullable
    private String ua;
    private int w;

    @C8197BsUTWEAMAI
    public /* synthetic */ o00000OO(int i, String str, String str2, String str3, String str4, String str5, int i2, int i3, String str6, String str7, Integer num, o00000O o00000o, C8698Oooooo oooooo) {
        if (119 == (i & 119)) {
            this.make = str;
            this.model = str2;
            this.osv = str3;
            if ((i & 8) == 0) {
                this.carrier = null;
            } else {
                this.carrier = str4;
            }
            this.os = str5;
            this.w = i2;
            this.h = i3;
            if ((i & 128) == 0) {
                this.ua = null;
            } else {
                this.ua = str6;
            }
            if ((i & 256) == 0) {
                this.ifa = null;
            } else {
                this.ifa = str7;
            }
            if ((i & 512) == 0) {
                this.lmt = null;
            } else {
                this.lmt = num;
            }
            if ((i & 1024) == 0) {
                this.ext = null;
            } else {
                this.ext = o00000o;
            }
        } else {
            C8691OoooOoO.BsUTWEAMAI(i, 119, o000000O.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public static /* synthetic */ o00000OO copy$default(o00000OO o00000oo, String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, String str7, Integer num, o00000O o00000o, int i3, Object obj) {
        o00000OO o00000oo2 = o00000oo;
        int i4 = i3;
        return o00000oo.copy((i4 & 1) != 0 ? o00000oo2.make : str, (i4 & 2) != 0 ? o00000oo2.model : str2, (i4 & 4) != 0 ? o00000oo2.osv : str3, (i4 & 8) != 0 ? o00000oo2.carrier : str4, (i4 & 16) != 0 ? o00000oo2.os : str5, (i4 & 32) != 0 ? o00000oo2.w : i, (i4 & 64) != 0 ? o00000oo2.h : i2, (i4 & 128) != 0 ? o00000oo2.ua : str6, (i4 & 256) != 0 ? o00000oo2.ifa : str7, (i4 & 512) != 0 ? o00000oo2.lmt : num, (i4 & 1024) != 0 ? o00000oo2.ext : o00000o);
    }

    public static final void write$Self(@NotNull o00000OO o00000oo, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(o00000oo, "self");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "output");
        C8255OooO0o0.OooOOO0(serialDescriptor, "serialDesc");
        wja3o2vx62.OooOOo0(serialDescriptor, 0, o00000oo.make);
        wja3o2vx62.OooOOo0(serialDescriptor, 1, o00000oo.model);
        wja3o2vx62.OooOOo0(serialDescriptor, 2, o00000oo.osv);
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000oo.carrier != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 3, o00O0O.HISPj7KHQ7, o00000oo.carrier);
        }
        wja3o2vx62.OooOOo0(serialDescriptor, 4, o00000oo.os);
        wja3o2vx62.OooOOO0(5, o00000oo.w, serialDescriptor);
        wja3o2vx62.OooOOO0(6, o00000oo.h, serialDescriptor);
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000oo.ua != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 7, o00O0O.HISPj7KHQ7, o00000oo.ua);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000oo.ifa != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 8, o00O0O.HISPj7KHQ7, o00000oo.ifa);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000oo.lmt != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 9, Oooo000.HISPj7KHQ7, o00000oo.lmt);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000oo.ext != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 10, o00000.INSTANCE, o00000oo.ext);
        }
    }

    @NotNull
    public final String component1() {
        return this.make;
    }

    @Nullable
    public final Integer component10() {
        return this.lmt;
    }

    @Nullable
    public final o00000O component11() {
        return this.ext;
    }

    @NotNull
    public final String component2() {
        return this.model;
    }

    @NotNull
    public final String component3() {
        return this.osv;
    }

    @Nullable
    public final String component4() {
        return this.carrier;
    }

    @NotNull
    public final String component5() {
        return this.os;
    }

    public final int component6() {
        return this.w;
    }

    public final int component7() {
        return this.h;
    }

    @Nullable
    public final String component8() {
        return this.ua;
    }

    @Nullable
    public final String component9() {
        return this.ifa;
    }

    @NotNull
    public final o00000OO copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @NotNull String str5, int i, int i2, @Nullable String str6, @Nullable String str7, @Nullable Integer num, @Nullable o00000O o00000o) {
        C8255OooO0o0.OooOOO0(str, ne.t);
        C8255OooO0o0.OooOOO0(str2, "model");
        String str8 = str3;
        C8255OooO0o0.OooOOO0(str8, ne.F);
        String str9 = str5;
        C8255OooO0o0.OooOOO0(str9, ne.E);
        return new o00000OO(str, str2, str8, str4, str9, i, i2, str6, str7, num, o00000o);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o00000OO)) {
            return false;
        }
        o00000OO o00000oo = (o00000OO) obj;
        return C8255OooO0o0.OooO0o(this.make, o00000oo.make) && C8255OooO0o0.OooO0o(this.model, o00000oo.model) && C8255OooO0o0.OooO0o(this.osv, o00000oo.osv) && C8255OooO0o0.OooO0o(this.carrier, o00000oo.carrier) && C8255OooO0o0.OooO0o(this.os, o00000oo.os) && this.w == o00000oo.w && this.h == o00000oo.h && C8255OooO0o0.OooO0o(this.ua, o00000oo.ua) && C8255OooO0o0.OooO0o(this.ifa, o00000oo.ifa) && C8255OooO0o0.OooO0o(this.lmt, o00000oo.lmt) && C8255OooO0o0.OooO0o(this.ext, o00000oo.ext);
    }

    @Nullable
    public final String getCarrier() {
        return this.carrier;
    }

    @Nullable
    public final o00000O getExt() {
        return this.ext;
    }

    public final int getH() {
        return this.h;
    }

    @Nullable
    public final String getIfa() {
        return this.ifa;
    }

    @Nullable
    public final Integer getLmt() {
        return this.lmt;
    }

    @NotNull
    public final String getMake() {
        return this.make;
    }

    @NotNull
    public final String getModel() {
        return this.model;
    }

    @NotNull
    public final String getOs() {
        return this.os;
    }

    @NotNull
    public final String getOsv() {
        return this.osv;
    }

    @Nullable
    public final String getUa() {
        return this.ua;
    }

    public final int getW() {
        return this.w;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.make.hashCode() * 31, 31, this.model), 31, this.osv);
        String str = this.carrier;
        int i = 0;
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.h, C0810OooO0o.Wja3o2vx62(this.w, OooOOO0.HISPj7KHQ7((HISPj7KHQ7 + (str == null ? 0 : str.hashCode())) * 31, 31, this.os), 31), 31);
        String str2 = this.ua;
        int hashCode = (Wja3o2vx62 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.ifa;
        int hashCode2 = (hashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.lmt;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        o00000O o00000o = this.ext;
        if (o00000o != null) {
            i = o00000o.hashCode();
        }
        return hashCode3 + i;
    }

    public final void setExt(@Nullable o00000O o00000o) {
        this.ext = o00000o;
    }

    public final void setH(int i) {
        this.h = i;
    }

    public final void setIfa(@Nullable String str) {
        this.ifa = str;
    }

    public final void setLmt(@Nullable Integer num) {
        this.lmt = num;
    }

    public final void setUa(@Nullable String str) {
        this.ua = str;
    }

    public final void setW(int i) {
        this.w = i;
    }

    @NotNull
    public String toString() {
        return "DeviceNode(make=" + this.make + ", model=" + this.model + ", osv=" + this.osv + ", carrier=" + this.carrier + ", os=" + this.os + ", w=" + this.w + ", h=" + this.h + ", ua=" + this.ua + ", ifa=" + this.ifa + ", lmt=" + this.lmt + ", ext=" + this.ext + ')';
    }

    public o00000OO(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable String str4, @NotNull String str5, int i, int i2, @Nullable String str6, @Nullable String str7, @Nullable Integer num, @Nullable o00000O o00000o) {
        C8255OooO0o0.OooOOO0(str, ne.t);
        C8255OooO0o0.OooOOO0(str2, "model");
        C8255OooO0o0.OooOOO0(str3, ne.F);
        C8255OooO0o0.OooOOO0(str5, ne.E);
        this.make = str;
        this.model = str2;
        this.osv = str3;
        this.carrier = str4;
        this.os = str5;
        this.w = i;
        this.h = i2;
        this.ua = str6;
        this.ifa = str7;
        this.lmt = num;
        this.ext = o00000o;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ o00000OO(java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, int r21, int r22, java.lang.String r23, java.lang.String r24, java.lang.Integer r25, oOOO0O0O.oO00oO0.o00000O r26, int r27, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r28) {
        /*
            r15 = this;
            r0 = r27
            r1 = r0 & 8
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r7 = r2
            goto L_0x000b
        L_0x0009:
            r7 = r19
        L_0x000b:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x0011
            r11 = r2
            goto L_0x0013
        L_0x0011:
            r11 = r23
        L_0x0013:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0019
            r12 = r2
            goto L_0x001b
        L_0x0019:
            r12 = r24
        L_0x001b:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0021
            r13 = r2
            goto L_0x0023
        L_0x0021:
            r13 = r25
        L_0x0023:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0029
            r14 = r2
            goto L_0x002b
        L_0x0029:
            r14 = r26
        L_0x002b:
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r8 = r20
            r9 = r21
            r10 = r22
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00oO0.o00000OO.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, java.lang.String, java.lang.String, java.lang.Integer, oOOO0O0O.oO00oO0.o00000O, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
