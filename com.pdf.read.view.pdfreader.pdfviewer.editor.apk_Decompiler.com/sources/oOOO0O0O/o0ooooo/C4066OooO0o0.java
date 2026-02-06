package oOOO0O0O.o0OOOoO;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOOoO.OooO0o0  reason: case insensitive filesystem */
public final class C4066OooO0o0 extends C4060HISPj7KHQ7 {
    private final String applicationBuild;
    private final String country;
    private final String device;
    private final String fingerprint;
    private final String hardware;
    private final String locale;
    private final String manufacturer;
    private final String mccMnc;
    private final String model;
    private final String osBuild;
    private final String product;
    private final Integer sdkVersion;

    public C4066OooO0o0(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.sdkVersion = num;
        this.model = str;
        this.hardware = str2;
        this.device = str3;
        this.product = str4;
        this.osBuild = str5;
        this.manufacturer = str6;
        this.fingerprint = str7;
        this.locale = str8;
        this.country = str9;
        this.mccMnc = str10;
        this.applicationBuild = str11;
    }

    public final String BsUTWEAMAI() {
        return this.hardware;
    }

    public final String DxDJysLV5r() {
        return this.fingerprint;
    }

    public final String HISPj7KHQ7() {
        return this.applicationBuild;
    }

    public final String OooO00o() {
        return this.osBuild;
    }

    public final String OooO0O0() {
        return this.product;
    }

    public final Integer OooO0OO() {
        return this.sdkVersion;
    }

    public final String OyIbF7L6XB() {
        return this.model;
    }

    public final String R7N8DF4OVS() {
        return this.locale;
    }

    public final String SJowARcXwM() {
        return this.mccMnc;
    }

    public final String Wja3o2vx62() {
        return this.country;
    }

    public final String cWbN6pumKk() {
        return this.manufacturer;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4060HISPj7KHQ7)) {
            return false;
        }
        C4060HISPj7KHQ7 hISPj7KHQ7 = (C4060HISPj7KHQ7) obj;
        Integer num = this.sdkVersion;
        if (num != null ? num.equals(((C4066OooO0o0) hISPj7KHQ7).sdkVersion) : ((C4066OooO0o0) hISPj7KHQ7).sdkVersion == null) {
            String str = this.model;
            if (str != null ? str.equals(((C4066OooO0o0) hISPj7KHQ7).model) : ((C4066OooO0o0) hISPj7KHQ7).model == null) {
                String str2 = this.hardware;
                if (str2 != null ? str2.equals(((C4066OooO0o0) hISPj7KHQ7).hardware) : ((C4066OooO0o0) hISPj7KHQ7).hardware == null) {
                    String str3 = this.device;
                    if (str3 != null ? str3.equals(((C4066OooO0o0) hISPj7KHQ7).device) : ((C4066OooO0o0) hISPj7KHQ7).device == null) {
                        String str4 = this.product;
                        if (str4 != null ? str4.equals(((C4066OooO0o0) hISPj7KHQ7).product) : ((C4066OooO0o0) hISPj7KHQ7).product == null) {
                            String str5 = this.osBuild;
                            if (str5 != null ? str5.equals(((C4066OooO0o0) hISPj7KHQ7).osBuild) : ((C4066OooO0o0) hISPj7KHQ7).osBuild == null) {
                                String str6 = this.manufacturer;
                                if (str6 != null ? str6.equals(((C4066OooO0o0) hISPj7KHQ7).manufacturer) : ((C4066OooO0o0) hISPj7KHQ7).manufacturer == null) {
                                    String str7 = this.fingerprint;
                                    if (str7 != null ? str7.equals(((C4066OooO0o0) hISPj7KHQ7).fingerprint) : ((C4066OooO0o0) hISPj7KHQ7).fingerprint == null) {
                                        String str8 = this.locale;
                                        if (str8 != null ? str8.equals(((C4066OooO0o0) hISPj7KHQ7).locale) : ((C4066OooO0o0) hISPj7KHQ7).locale == null) {
                                            String str9 = this.country;
                                            if (str9 != null ? str9.equals(((C4066OooO0o0) hISPj7KHQ7).country) : ((C4066OooO0o0) hISPj7KHQ7).country == null) {
                                                String str10 = this.mccMnc;
                                                if (str10 != null ? str10.equals(((C4066OooO0o0) hISPj7KHQ7).mccMnc) : ((C4066OooO0o0) hISPj7KHQ7).mccMnc == null) {
                                                    String str11 = this.applicationBuild;
                                                    if (str11 == null) {
                                                        if (((C4066OooO0o0) hISPj7KHQ7).applicationBuild == null) {
                                                            return true;
                                                        }
                                                    } else if (str11.equals(((C4066OooO0o0) hISPj7KHQ7).applicationBuild)) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final String eyd3OXAZgV() {
        return this.device;
    }

    public final int hashCode() {
        Integer num = this.sdkVersion;
        int i = 0;
        int hashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.model;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.hardware;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.device;
        int hashCode4 = (hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.product;
        int hashCode5 = (hashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.osBuild;
        int hashCode6 = (hashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.manufacturer;
        int hashCode7 = (hashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.fingerprint;
        int hashCode8 = (hashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.locale;
        int hashCode9 = (hashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.country;
        int hashCode10 = (hashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.mccMnc;
        int hashCode11 = (hashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.applicationBuild;
        if (str11 != null) {
            i = str11.hashCode();
        }
        return hashCode11 ^ i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb.append(this.sdkVersion);
        sb.append(", model=");
        sb.append(this.model);
        sb.append(", hardware=");
        sb.append(this.hardware);
        sb.append(", device=");
        sb.append(this.device);
        sb.append(", product=");
        sb.append(this.product);
        sb.append(", osBuild=");
        sb.append(this.osBuild);
        sb.append(", manufacturer=");
        sb.append(this.manufacturer);
        sb.append(", fingerprint=");
        sb.append(this.fingerprint);
        sb.append(", locale=");
        sb.append(this.locale);
        sb.append(", country=");
        sb.append(this.country);
        sb.append(", mccMnc=");
        sb.append(this.mccMnc);
        sb.append(", applicationBuild=");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.applicationBuild, "}");
    }
}
