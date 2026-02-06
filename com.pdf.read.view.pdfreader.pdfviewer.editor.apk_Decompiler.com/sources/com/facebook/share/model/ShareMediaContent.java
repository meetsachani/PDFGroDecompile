package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareContent;
import com.facebook.share.model.SharePhoto;
import com.facebook.share.model.ShareVideo;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ShareMediaContent extends ShareContent<ShareMediaContent, Builder> {
    @NotNull
    public static final Parcelable.Creator<ShareMediaContent> CREATOR = new Object();
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private final List<ShareMedia<?, ?>> media;

    public static final class Builder extends ShareContent.Builder<ShareMediaContent, Builder> {
        @NotNull
        private final List<ShareMedia<?, ?>> media = new ArrayList();

        @NotNull
        public final Builder addMedia(@Nullable List<? extends ShareMedia<?, ?>> list) {
            if (list != null) {
                for (ShareMedia addMedium : list) {
                    addMedium(addMedium);
                }
            }
            return this;
        }

        @NotNull
        public final Builder addMedium(@Nullable ShareMedia<?, ?> shareMedia) {
            Object obj;
            if (shareMedia != null) {
                if (shareMedia instanceof SharePhoto) {
                    obj = new SharePhoto.Builder().readFrom((SharePhoto) shareMedia).build();
                } else if (shareMedia instanceof ShareVideo) {
                    obj = new ShareVideo.Builder().readFrom((ShareVideo) shareMedia).build();
                } else {
                    throw new IllegalArgumentException("medium must be either a SharePhoto or ShareVideo");
                }
                this.media.add(obj);
            }
            return this;
        }

        @NotNull
        public final List<ShareMedia<?, ?>> getMedia$facebook_common_release() {
            return this.media;
        }

        @NotNull
        public final Builder setMedia(@Nullable List<? extends ShareMedia<?, ?>> list) {
            this.media.clear();
            addMedia(list);
            return this;
        }

        @NotNull
        public ShareMediaContent build() {
            return new ShareMediaContent(this, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public Builder readFrom(@Nullable ShareMediaContent shareMediaContent) {
            return shareMediaContent == null ? this : ((Builder) super.readFrom(shareMediaContent)).addMedia(shareMediaContent.getMedia());
        }
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public ShareMediaContent(Builder builder, C8263OyIbF7L6XB oyIbF7L6XB) {
        super((ShareContent.Builder) builder);
        this.media = OooOO0.o0000oo0(builder.getMedia$facebook_common_release());
    }

    public int describeContents() {
        return 0;
    }

    @NotNull
    public final List<ShareMedia<?, ?>> getMedia() {
        return this.media;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "out");
        super.writeToParcel(parcel, i);
        parcel.writeParcelableArray((Parcelable[]) this.media.toArray(new ShareMedia[0]), i);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShareMediaContent(@NotNull Parcel parcel) {
        super(parcel);
        List<ShareMedia<?, ?>> list;
        C8255OooO0o0.OooOOO0(parcel, "source");
        Parcelable[] readParcelableArray = parcel.readParcelableArray(ShareMedia.class.getClassLoader());
        if (readParcelableArray != null) {
            list = new ArrayList<>();
            for (Parcelable parcelable : readParcelableArray) {
                ShareMedia shareMedia = (ShareMedia) parcelable;
                if (shareMedia != null) {
                    list.add(shareMedia);
                }
            }
        } else {
            list = EmptyList.INSTANCE;
        }
        this.media = list;
    }
}
