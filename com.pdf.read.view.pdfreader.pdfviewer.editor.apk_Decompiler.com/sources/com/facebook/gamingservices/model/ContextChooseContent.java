package com.facebook.gamingservices.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareModel;
import com.facebook.share.model.ShareModelBuilder;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ContextChooseContent implements ShareModel {
    @NotNull
    public static final CREATOR CREATOR = new CREATOR((C8263OyIbF7L6XB) null);
    @Nullable
    private final List<String> filters;
    @Nullable
    private final Integer maxSize;
    @Nullable
    private final Integer minSize;

    public static final class Builder implements ShareModelBuilder<ContextChooseContent, Builder> {
        @Nullable
        private List<String> filters;
        @Nullable
        private Integer maxSize;
        @Nullable
        private Integer minSize;

        @Nullable
        public final List<String> getFilters$facebook_gamingservices_release() {
            return this.filters;
        }

        @Nullable
        public final Integer getMaxSize$facebook_gamingservices_release() {
            return this.maxSize;
        }

        @Nullable
        public final Integer getMinSize$facebook_gamingservices_release() {
            return this.minSize;
        }

        @NotNull
        public final Builder setFilters(@Nullable List<String> list) {
            this.filters = list;
            return this;
        }

        public final void setFilters$facebook_gamingservices_release(@Nullable List<String> list) {
            this.filters = list;
        }

        @NotNull
        public final Builder setMaxSize(@Nullable Integer num) {
            this.maxSize = num;
            return this;
        }

        public final void setMaxSize$facebook_gamingservices_release(@Nullable Integer num) {
            this.maxSize = num;
        }

        @NotNull
        public final Builder setMinSize(@Nullable Integer num) {
            this.minSize = num;
            return this;
        }

        public final void setMinSize$facebook_gamingservices_release(@Nullable Integer num) {
            this.minSize = num;
        }

        @NotNull
        public ContextChooseContent build() {
            return new ContextChooseContent(this, (C8263OyIbF7L6XB) null);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
            r3 = setFilters(r3.getFilters()).setMaxSize(r3.getMaxSize()).setMinSize(r3.getMinSize());
         */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public com.facebook.gamingservices.model.ContextChooseContent.Builder readFrom(@org.jetbrains.annotations.Nullable com.facebook.gamingservices.model.ContextChooseContent r3) {
            /*
                r2 = this;
                if (r3 == 0) goto L_0x001c
                java.util.List r0 = r3.getFilters()
                com.facebook.gamingservices.model.ContextChooseContent$Builder r0 = r2.setFilters(r0)
                java.lang.Integer r1 = r3.getMaxSize()
                com.facebook.gamingservices.model.ContextChooseContent$Builder r0 = r0.setMaxSize(r1)
                java.lang.Integer r3 = r3.getMinSize()
                com.facebook.gamingservices.model.ContextChooseContent$Builder r3 = r0.setMinSize(r3)
                if (r3 != 0) goto L_0x001d
            L_0x001c:
                r3 = r2
            L_0x001d:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.gamingservices.model.ContextChooseContent.Builder.readFrom(com.facebook.gamingservices.model.ContextChooseContent):com.facebook.gamingservices.model.ContextChooseContent$Builder");
        }

        @NotNull
        public final Builder readFrom(@NotNull Parcel parcel) {
            C8255OooO0o0.OooOOO0(parcel, "parcel");
            return readFrom((ContextChooseContent) parcel.readParcelable(ContextChooseContent.class.getClassLoader()));
        }
    }

    public static final class CREATOR implements Parcelable.Creator<ContextChooseContent> {
        public CREATOR(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        @NotNull
        public ContextChooseContent createFromParcel(@NotNull Parcel parcel) {
            C8255OooO0o0.OooOOO0(parcel, "parcel");
            return new ContextChooseContent(parcel);
        }

        @NotNull
        public ContextChooseContent[] newArray(int i) {
            return new ContextChooseContent[i];
        }
    }

    public ContextChooseContent(Builder builder, C8263OyIbF7L6XB oyIbF7L6XB) {
        this.filters = builder.getFilters$facebook_gamingservices_release();
        this.maxSize = builder.getMaxSize$facebook_gamingservices_release();
        this.minSize = builder.getMinSize$facebook_gamingservices_release();
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public final List<String> getFilters() {
        List<String> list = this.filters;
        if (list != null) {
            return Collections.unmodifiableList(list);
        }
        return null;
    }

    @Nullable
    public final Integer getMaxSize() {
        return this.maxSize;
    }

    @Nullable
    public final Integer getMinSize() {
        return this.minSize;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "out");
        parcel.writeStringList(this.filters);
        Integer num = this.maxSize;
        int i2 = 0;
        parcel.writeInt(num != null ? num.intValue() : 0);
        Integer num2 = this.minSize;
        if (num2 != null) {
            i2 = num2.intValue();
        }
        parcel.writeInt(i2);
    }

    public ContextChooseContent(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        this.filters = parcel.createStringArrayList();
        this.maxSize = Integer.valueOf(parcel.readInt());
        this.minSize = Integer.valueOf(parcel.readInt());
    }
}
