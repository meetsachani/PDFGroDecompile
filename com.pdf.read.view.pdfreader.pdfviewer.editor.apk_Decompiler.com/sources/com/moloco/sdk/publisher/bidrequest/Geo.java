package com.moloco.sdk.publisher.bidrequest;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8666OooOo0o;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class Geo {
    public static final int $stable = 0;
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private final String city;
    @Nullable
    private final String country;
    @Nullable
    private final Float latitude;
    @Nullable
    private final Float longitude;
    @Nullable
    private final String region;
    @Nullable
    private final String zipCode;

    public static final class Companion {
        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return Geo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ Geo(int i, String str, String str2, String str3, String str4, Float f, Float f2, C8698Oooooo oooooo) {
        if (63 == (i & 63)) {
            this.city = str;
            this.country = str2;
            this.region = str3;
            this.zipCode = str4;
            this.latitude = f;
            this.longitude = f2;
            return;
        }
        C8691OoooOoO.BsUTWEAMAI(i, 63, Geo$$serializer.INSTANCE.getDescriptor());
        throw null;
    }

    public static /* synthetic */ Geo copy$default(Geo geo, String str, String str2, String str3, String str4, Float f, Float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = geo.city;
        }
        if ((i & 2) != 0) {
            str2 = geo.country;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = geo.region;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = geo.zipCode;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            f = geo.latitude;
        }
        Float f3 = f;
        if ((i & 32) != 0) {
            f2 = geo.longitude;
        }
        return geo.copy(str, str5, str6, str7, f3, f2);
    }

    public static final /* synthetic */ void write$Self(Geo geo, C8535Wja3o2vx62 wja3o2vx62, SerialDescriptor serialDescriptor) {
        o00O0O o00o0o = o00O0O.HISPj7KHQ7;
        wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, o00o0o, geo.city);
        wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, o00o0o, geo.country);
        wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, o00o0o, geo.region);
        wja3o2vx62.OyIbF7L6XB(serialDescriptor, 3, o00o0o, geo.zipCode);
        C8666OooOo0o oooOo0o = C8666OooOo0o.HISPj7KHQ7;
        wja3o2vx62.OyIbF7L6XB(serialDescriptor, 4, oooOo0o, geo.latitude);
        wja3o2vx62.OyIbF7L6XB(serialDescriptor, 5, oooOo0o, geo.longitude);
    }

    @Nullable
    public final String component1() {
        return this.city;
    }

    @Nullable
    public final String component2() {
        return this.country;
    }

    @Nullable
    public final String component3() {
        return this.region;
    }

    @Nullable
    public final String component4() {
        return this.zipCode;
    }

    @Nullable
    public final Float component5() {
        return this.latitude;
    }

    @Nullable
    public final Float component6() {
        return this.longitude;
    }

    @NotNull
    public final Geo copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Float f, @Nullable Float f2) {
        return new Geo(str, str2, str3, str4, f, f2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Geo)) {
            return false;
        }
        Geo geo = (Geo) obj;
        return C8255OooO0o0.OooO0o(this.city, geo.city) && C8255OooO0o0.OooO0o(this.country, geo.country) && C8255OooO0o0.OooO0o(this.region, geo.region) && C8255OooO0o0.OooO0o(this.zipCode, geo.zipCode) && C8255OooO0o0.OooO0o(this.latitude, geo.latitude) && C8255OooO0o0.OooO0o(this.longitude, geo.longitude);
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final Float getLatitude() {
        return this.latitude;
    }

    @Nullable
    public final Float getLongitude() {
        return this.longitude;
    }

    @Nullable
    public final String getRegion() {
        return this.region;
    }

    @Nullable
    public final String getZipCode() {
        return this.zipCode;
    }

    public int hashCode() {
        String str = this.city;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.country;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.region;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zipCode;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Float f = this.latitude;
        int hashCode5 = (hashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.longitude;
        if (f2 != null) {
            i = f2.hashCode();
        }
        return hashCode5 + i;
    }

    @NotNull
    public String toString() {
        return "Geo(city=" + this.city + ", country=" + this.country + ", region=" + this.region + ", zipCode=" + this.zipCode + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ')';
    }

    public Geo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Float f, @Nullable Float f2) {
        this.city = str;
        this.country = str2;
        this.region = str3;
        this.zipCode = str4;
        this.latitude = f;
        this.longitude = f2;
    }
}
