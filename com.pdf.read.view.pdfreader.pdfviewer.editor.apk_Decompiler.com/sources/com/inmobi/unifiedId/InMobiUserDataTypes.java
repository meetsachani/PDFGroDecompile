package com.inmobi.unifiedId;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InMobiUserDataTypes {
    @Nullable
    private final String md5;
    @Nullable
    private final String sha1;
    @Nullable
    private final String sha256;

    public static final class Builder {
        public String a;

        /* renamed from: b  reason: collision with root package name */
        public String f4603b;
        public String c;

        @NotNull
        public final InMobiUserDataTypes build() {
            return new InMobiUserDataTypes(this.a, this.f4603b, this.c);
        }

        @NotNull
        public final Builder md5(@Nullable String str) {
            this.a = str;
            return this;
        }

        @NotNull
        public final Builder sha1(@Nullable String str) {
            this.f4603b = str;
            return this;
        }

        @NotNull
        public final Builder sha256(@Nullable String str) {
            this.c = str;
            return this;
        }
    }

    public InMobiUserDataTypes(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.md5 = str;
        this.sha1 = str2;
        this.sha256 = str3;
    }

    public static /* synthetic */ InMobiUserDataTypes copy$default(InMobiUserDataTypes inMobiUserDataTypes, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = inMobiUserDataTypes.md5;
        }
        if ((i & 2) != 0) {
            str2 = inMobiUserDataTypes.sha1;
        }
        if ((i & 4) != 0) {
            str3 = inMobiUserDataTypes.sha256;
        }
        return inMobiUserDataTypes.copy(str, str2, str3);
    }

    @Nullable
    public final String component1() {
        return this.md5;
    }

    @Nullable
    public final String component2() {
        return this.sha1;
    }

    @Nullable
    public final String component3() {
        return this.sha256;
    }

    @NotNull
    public final InMobiUserDataTypes copy(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        return new InMobiUserDataTypes(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InMobiUserDataTypes)) {
            return false;
        }
        InMobiUserDataTypes inMobiUserDataTypes = (InMobiUserDataTypes) obj;
        return C8255OooO0o0.OooO0o(this.md5, inMobiUserDataTypes.md5) && C8255OooO0o0.OooO0o(this.sha1, inMobiUserDataTypes.sha1) && C8255OooO0o0.OooO0o(this.sha256, inMobiUserDataTypes.sha256);
    }

    @Nullable
    public final String getMd5() {
        return this.md5;
    }

    @Nullable
    public final String getSha1() {
        return this.sha1;
    }

    @Nullable
    public final String getSha256() {
        return this.sha256;
    }

    public int hashCode() {
        String str = this.md5;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.sha1;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sha256;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("InMobiUserDataTypes(md5=");
        sb.append(this.md5);
        sb.append(", sha1=");
        sb.append(this.sha1);
        sb.append(", sha256=");
        return OooOOO0.OooO0OO(sb, this.sha256, ')');
    }
}
