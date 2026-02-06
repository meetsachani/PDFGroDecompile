package com.inmobi.unifiedId;

import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InMobiUserDataModel {
    public final InMobiUserDataTypes a;

    /* renamed from: b  reason: collision with root package name */
    public final InMobiUserDataTypes f4601b;
    public final HashMap c;

    public static final class Builder {
        public InMobiUserDataTypes a;

        /* renamed from: b  reason: collision with root package name */
        public InMobiUserDataTypes f4602b;
        public HashMap c;

        @NotNull
        public final InMobiUserDataModel build() {
            return new InMobiUserDataModel(this.a, this.f4602b, this.c);
        }

        @NotNull
        public final Builder emailId(@Nullable InMobiUserDataTypes inMobiUserDataTypes) {
            this.f4602b = inMobiUserDataTypes;
            return this;
        }

        @NotNull
        public final Builder extras(@Nullable HashMap<String, String> hashMap) {
            this.c = hashMap;
            return this;
        }

        @NotNull
        public final Builder phoneNumber(@Nullable InMobiUserDataTypes inMobiUserDataTypes) {
            this.a = inMobiUserDataTypes;
            return this;
        }
    }

    public InMobiUserDataModel(@Nullable InMobiUserDataTypes inMobiUserDataTypes, @Nullable InMobiUserDataTypes inMobiUserDataTypes2, @Nullable HashMap<String, String> hashMap) {
        this.a = inMobiUserDataTypes;
        this.f4601b = inMobiUserDataTypes2;
        this.c = hashMap;
    }

    public static /* synthetic */ InMobiUserDataModel copy$default(InMobiUserDataModel inMobiUserDataModel, InMobiUserDataTypes inMobiUserDataTypes, InMobiUserDataTypes inMobiUserDataTypes2, HashMap hashMap, int i, Object obj) {
        if ((i & 1) != 0) {
            inMobiUserDataTypes = inMobiUserDataModel.a;
        }
        if ((i & 2) != 0) {
            inMobiUserDataTypes2 = inMobiUserDataModel.f4601b;
        }
        if ((i & 4) != 0) {
            hashMap = inMobiUserDataModel.c;
        }
        return inMobiUserDataModel.copy(inMobiUserDataTypes, inMobiUserDataTypes2, hashMap);
    }

    @Nullable
    public final InMobiUserDataTypes component1() {
        return this.a;
    }

    @Nullable
    public final InMobiUserDataTypes component2() {
        return this.f4601b;
    }

    @Nullable
    public final HashMap<String, String> component3() {
        return this.c;
    }

    @NotNull
    public final InMobiUserDataModel copy(@Nullable InMobiUserDataTypes inMobiUserDataTypes, @Nullable InMobiUserDataTypes inMobiUserDataTypes2, @Nullable HashMap<String, String> hashMap) {
        return new InMobiUserDataModel(inMobiUserDataTypes, inMobiUserDataTypes2, hashMap);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InMobiUserDataModel)) {
            return false;
        }
        InMobiUserDataModel inMobiUserDataModel = (InMobiUserDataModel) obj;
        return C8255OooO0o0.OooO0o(this.a, inMobiUserDataModel.a) && C8255OooO0o0.OooO0o(this.f4601b, inMobiUserDataModel.f4601b) && C8255OooO0o0.OooO0o(this.c, inMobiUserDataModel.c);
    }

    @Nullable
    public final InMobiUserDataTypes getEmailId() {
        return this.f4601b;
    }

    @Nullable
    public final HashMap<String, String> getExtras() {
        return this.c;
    }

    @Nullable
    public final InMobiUserDataTypes getPhoneNumber() {
        return this.a;
    }

    public int hashCode() {
        InMobiUserDataTypes inMobiUserDataTypes = this.a;
        int i = 0;
        int hashCode = (inMobiUserDataTypes == null ? 0 : inMobiUserDataTypes.hashCode()) * 31;
        InMobiUserDataTypes inMobiUserDataTypes2 = this.f4601b;
        int hashCode2 = (hashCode + (inMobiUserDataTypes2 == null ? 0 : inMobiUserDataTypes2.hashCode())) * 31;
        HashMap hashMap = this.c;
        if (hashMap != null) {
            i = hashMap.hashCode();
        }
        return hashCode2 + i;
    }

    @NotNull
    public String toString() {
        return "InMobiUserDataModel(phoneNumber=" + this.a + ", emailId=" + this.f4601b + ", extras=" + this.c + ')';
    }
}
