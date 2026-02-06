package com.facebook.share.model;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.share.model.ShareMedia;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SharePhoto extends ShareMedia<SharePhoto, Builder> {
    @NotNull
    public static final Parcelable.Creator<SharePhoto> CREATOR = new Object();
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private final Bitmap bitmap;
    @Nullable
    private final String caption;
    @Nullable
    private final Uri imageUrl;
    @NotNull
    private final ShareMedia.Type mediaType = ShareMedia.Type.PHOTO;
    private final boolean userGenerated;

    public static final class Builder extends ShareMedia.Builder<SharePhoto, Builder> {
        @NotNull
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        @Nullable
        private Bitmap bitmap;
        @Nullable
        private String caption;
        @Nullable
        private Uri imageUrl;
        private boolean userGenerated;

        public static final class Companion {
            public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            }

            @NotNull
            public final List<SharePhoto> readPhotoListFrom$facebook_common_release(@NotNull Parcel parcel) {
                C8255OooO0o0.OooOOO0(parcel, "parcel");
                ArrayList arrayList = new ArrayList();
                for (Object next : ShareMedia.Builder.Companion.readListFrom$facebook_common_release(parcel)) {
                    if (next instanceof SharePhoto) {
                        arrayList.add(next);
                    }
                }
                return arrayList;
            }

            public final void writePhotoListTo$facebook_common_release(@NotNull Parcel parcel, int i, @NotNull List<SharePhoto> list) {
                C8255OooO0o0.OooOOO0(parcel, "out");
                C8255OooO0o0.OooOOO0(list, "photos");
                parcel.writeParcelableArray((Parcelable[]) ((SharePhoto[]) list.toArray(new SharePhoto[0])), i);
            }
        }

        @Nullable
        public final Bitmap getBitmap$facebook_common_release() {
            return this.bitmap;
        }

        @Nullable
        public final String getCaption$facebook_common_release() {
            return this.caption;
        }

        @Nullable
        public final Uri getImageUrl$facebook_common_release() {
            return this.imageUrl;
        }

        public final boolean getUserGenerated$facebook_common_release() {
            return this.userGenerated;
        }

        @NotNull
        public final Builder readFrom$facebook_common_release(@NotNull Parcel parcel) {
            C8255OooO0o0.OooOOO0(parcel, "parcel");
            return readFrom((SharePhoto) parcel.readParcelable(SharePhoto.class.getClassLoader()));
        }

        @NotNull
        public final Builder setBitmap(@Nullable Bitmap bitmap2) {
            this.bitmap = bitmap2;
            return this;
        }

        @NotNull
        public final Builder setCaption(@Nullable String str) {
            this.caption = str;
            return this;
        }

        @NotNull
        public final Builder setImageUrl(@Nullable Uri uri) {
            this.imageUrl = uri;
            return this;
        }

        @NotNull
        public final Builder setUserGenerated(boolean z) {
            this.userGenerated = z;
            return this;
        }

        @NotNull
        public SharePhoto build() {
            return new SharePhoto(this, (C8263OyIbF7L6XB) null);
        }

        @NotNull
        public Builder readFrom(@Nullable SharePhoto sharePhoto) {
            if (sharePhoto == null) {
                return this;
            }
            return ((Builder) super.readFrom(sharePhoto)).setBitmap(sharePhoto.getBitmap()).setImageUrl(sharePhoto.getImageUrl()).setUserGenerated(sharePhoto.getUserGenerated()).setCaption(sharePhoto.getCaption());
        }
    }

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public SharePhoto(Builder builder, C8263OyIbF7L6XB oyIbF7L6XB) {
        super((ShareMedia.Builder) builder);
        this.bitmap = builder.getBitmap$facebook_common_release();
        this.imageUrl = builder.getImageUrl$facebook_common_release();
        this.userGenerated = builder.getUserGenerated$facebook_common_release();
        this.caption = builder.getCaption$facebook_common_release();
    }

    public int describeContents() {
        return 0;
    }

    @Nullable
    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    @Nullable
    public final String getCaption() {
        return this.caption;
    }

    @Nullable
    public final Uri getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public ShareMedia.Type getMediaType() {
        return this.mediaType;
    }

    public final boolean getUserGenerated() {
        return this.userGenerated;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "out");
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.bitmap, 0);
        parcel.writeParcelable(this.imageUrl, 0);
        parcel.writeByte(this.userGenerated ? (byte) 1 : 0);
        parcel.writeString(this.caption);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SharePhoto(@NotNull Parcel parcel) {
        super(parcel);
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        this.bitmap = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        this.imageUrl = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.userGenerated = parcel.readByte() != 0;
        this.caption = parcel.readString();
    }
}
