package com.artifex.utils;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.util.HashMap;
import kotlin.enums.HISPj7KHQ7;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PdfBitmap implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<?> CREATOR = new PdfBitmap$Companion$CREATOR$1();
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private final Bitmap bitmapImage;
    public final int height;
    public boolean isRemovable;
    @Nullable
    private HashMap<String, String> metadata;
    public final int pageNumber;
    public final int pdfX;
    public final int pdfY;
    @Nullable
    private Type type;
    public final int width;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public enum Type {
        SIGNATURE,
        SIGNATURE_USER_IMAGE,
        IMAGE;

        static {
            Type[] $values;
            $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
        }

        @NotNull
        public static C8242HISPj7KHQ7 getEntries() {
            return $ENTRIES;
        }
    }

    public PdfBitmap(@Nullable Bitmap bitmap, int i, int i2, int i3, int i4, int i5, @NotNull Type type2) {
        C8255OooO0o0.OooOOO0(type2, "type");
        this.bitmapImage = bitmap;
        this.height = i2;
        this.width = i;
        this.pdfX = i3;
        this.pdfY = i4;
        this.pageNumber = i5;
        this.type = type2;
        this.isRemovable = true;
        this.metadata = new HashMap<>();
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj == this) {
            return true;
        }
        try {
            if (!(obj instanceof PdfBitmap)) {
                return false;
            }
            Bitmap bitmap = ((PdfBitmap) obj).bitmapImage;
            return ((PdfBitmap) obj).pdfX == this.pdfX && ((PdfBitmap) obj).pdfY == this.pdfY && ((PdfBitmap) obj).height == this.height && ((PdfBitmap) obj).width == this.width && ((PdfBitmap) obj).pageNumber == this.pageNumber && C8255OooO0o0.OooO0o(bitmap != null ? Boolean.valueOf(bitmap.sameAs(this.bitmapImage)) : null, Boolean.TRUE);
        } catch (Exception e) {
            Log.e("PdfBitmap", e.getLocalizedMessage(), e);
            return false;
        }
    }

    @Nullable
    public final Bitmap getBitmapImage() {
        return this.bitmapImage;
    }

    @Nullable
    public final HashMap<String, String> getMetadata() {
        return this.metadata;
    }

    @Nullable
    public final Type getType() {
        return this.type;
    }

    public final void setMetadata(@NotNull HashMap<String, String> hashMap) {
        C8255OooO0o0.OooOOO0(hashMap, TtmlNode.TAG_METADATA);
        this.metadata = hashMap;
    }

    public final void setType(@NotNull Type type2) {
        C8255OooO0o0.OooOOO0(type2, "type");
        this.type = type2;
    }

    @NotNull
    public String toString() {
        int i = this.pageNumber;
        int i2 = this.pdfX;
        int i3 = this.pdfY;
        int i4 = this.width;
        int i5 = this.height;
        Type type2 = this.type;
        String name = type2 != null ? type2.name() : null;
        StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "page:", ", x:", ", y:");
        OooOOO0.OooOOOo(BsUTWEAMAI, i3, ", width:", i4, ", height:");
        BsUTWEAMAI.append(i5);
        BsUTWEAMAI.append(", type:");
        BsUTWEAMAI.append(name);
        return BsUTWEAMAI.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        parcel.writeParcelable(this.bitmapImage, i);
        parcel.writeInt(this.height);
        parcel.writeInt(this.width);
        parcel.writeInt(this.pdfX);
        parcel.writeInt(this.pdfY);
        parcel.writeInt(this.pageNumber);
        Type type2 = this.type;
        parcel.writeString(type2 != null ? type2.name() : null);
        parcel.writeByte(this.isRemovable ? (byte) 1 : 0);
        parcel.writeMap(this.metadata);
    }

    public PdfBitmap(@NotNull Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "in");
        this.bitmapImage = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
        this.height = parcel.readInt();
        this.width = parcel.readInt();
        this.pdfX = parcel.readInt();
        this.pdfY = parcel.readInt();
        this.pageNumber = parcel.readInt();
        String readString = parcel.readString();
        if (readString != null) {
            this.type = Type.valueOf(readString);
        }
        this.isRemovable = parcel.readByte() != 0;
        HashMap<String, String> hashMap = this.metadata;
        if (hashMap != null) {
            parcel.readMap(hashMap, HashMap.class.getClassLoader());
        }
    }
}
