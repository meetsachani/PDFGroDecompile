package com.facebook.share.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.ShareMedia.Builder;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class ShareMedia<M extends ShareMedia<M, B>, B extends Builder<M, B>> implements ShareModel {
    /* access modifiers changed from: private */
    @NotNull
    public final Bundle params;

    public static abstract class Builder<M extends ShareMedia<M, B>, B extends Builder<M, B>> implements ShareModelBuilder<M, B> {
        @NotNull
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        @NotNull
        private Bundle params = new Bundle();

        public static final class Companion {
            public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            }

            @NotNull
            public final List<ShareMedia<?, ?>> readListFrom$facebook_common_release(@NotNull Parcel parcel) {
                C8255OooO0o0.OooOOO0(parcel, "parcel");
                Parcelable[] readParcelableArray = parcel.readParcelableArray(ShareMedia.class.getClassLoader());
                if (readParcelableArray == null) {
                    return EmptyList.INSTANCE;
                }
                ArrayList arrayList = new ArrayList();
                for (Parcelable parcelable : readParcelableArray) {
                    if (parcelable instanceof ShareMedia) {
                        arrayList.add(parcelable);
                    }
                }
                return arrayList;
            }

            public final void writeListTo$facebook_common_release(@NotNull Parcel parcel, int i, @NotNull List<? extends ShareMedia<?, ?>> list) {
                C8255OooO0o0.OooOOO0(parcel, "out");
                C8255OooO0o0.OooOOO0(list, "media");
                parcel.writeParcelableArray((Parcelable[]) list.toArray(new ShareMedia[0]), i);
            }
        }

        @NotNull
        public static final List<ShareMedia<?, ?>> readListFrom$facebook_common_release(@NotNull Parcel parcel) {
            return Companion.readListFrom$facebook_common_release(parcel);
        }

        public static final void writeListTo$facebook_common_release(@NotNull Parcel parcel, int i, @NotNull List<? extends ShareMedia<?, ?>> list) {
            Companion.writeListTo$facebook_common_release(parcel, i, list);
        }

        @NotNull
        public final Bundle getParams$facebook_common_release() {
            return this.params;
        }

        @C8197BsUTWEAMAI
        @NotNull
        public final B setParameter(@NotNull String str, @NotNull String str2) {
            C8255OooO0o0.OooOOO0(str, "key");
            C8255OooO0o0.OooOOO0(str2, "value");
            this.params.putString(str, str2);
            return this;
        }

        @C8197BsUTWEAMAI
        @NotNull
        public final B setParameters(@NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(bundle, "parameters");
            this.params.putAll(bundle);
            return this;
        }

        public final void setParams$facebook_common_release(@NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(bundle, "<set-?>");
            this.params = bundle;
        }

        @NotNull
        public B readFrom(@Nullable M m) {
            return m == null ? this : setParameters(m.params);
        }
    }

    public enum Type {
        PHOTO,
        VIDEO
    }

    public ShareMedia(Builder builder) {
        C8255OooO0o0.OooOOO0(builder, "builder");
        this.params = new Bundle(builder.getParams$facebook_common_release());
    }

    public int describeContents() {
        return 0;
    }

    @NotNull
    public abstract Type getMediaType();

    @C8197BsUTWEAMAI
    @NotNull
    public final Bundle getParameters() {
        return new Bundle(this.params);
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "dest");
        parcel.writeBundle(this.params);
    }

    public ShareMedia(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        Bundle readBundle = parcel.readBundle(getClass().getClassLoader());
        this.params = readBundle == null ? new Bundle() : readBundle;
    }
}
