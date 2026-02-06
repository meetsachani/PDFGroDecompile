package com.grow.pdfpro.photopick.internal.entity;

import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.MediaStore;
import androidx.annotation.Keep;
import com.grow.pdfpro.photopick.MimeType;
import com.ironsource.a4;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import oOOO0O0O.o0OoOOoO.C5063DxDJysLV5r;
import oOOO0O0O.o0oOooO.C6426Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;

@Keep
public class Item implements Parcelable {
    public static final Parcelable.Creator<Item> CREATOR = new C5063DxDJysLV5r(7);
    public static final String ITEM_DISPLAY_NAME_CAPTURE = "Capture";
    public static final long ITEM_ID_CAPTURE = -1;
    public final long duration;
    public final long id;
    public final String mimeType;
    public final long size;
    public final Uri uri;

    public /* synthetic */ Item(int i, Parcel parcel) {
        this(parcel);
    }

    public static Item valueOf(Cursor cursor) {
        return new Item(cursor.getLong(cursor.getColumnIndex("_id")), cursor.getString(cursor.getColumnIndex("mime_type")), cursor.getLong(cursor.getColumnIndex("_size")), cursor.getLong(cursor.getColumnIndex(IronSourceConstants.EVENTS_DURATION)));
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Item)) {
            return false;
        }
        Item item = (Item) obj;
        if (this.id != item.id) {
            return false;
        }
        String str = this.mimeType;
        if ((str == null || !str.equals(item.mimeType)) && (this.mimeType != null || item.mimeType != null)) {
            return false;
        }
        Uri uri2 = this.uri;
        return ((uri2 != null && uri2.equals(item.uri)) || (this.uri == null && item.uri == null)) && this.size == item.size && this.duration == item.duration;
    }

    public Uri getContentUri() {
        return this.uri;
    }

    public int hashCode() {
        int hashCode = Long.valueOf(this.id).hashCode() + 31;
        String str = this.mimeType;
        if (str != null) {
            hashCode = (hashCode * 31) + str.hashCode();
        }
        int hashCode2 = this.uri.hashCode();
        int hashCode3 = Long.valueOf(this.size).hashCode();
        return Long.valueOf(this.duration).hashCode() + ((hashCode3 + ((hashCode2 + (hashCode * 31)) * 31)) * 31);
    }

    public boolean isCapture() {
        return this.id == -1;
    }

    public boolean isGif() {
        C6426Wja3o2vx62 wja3o2vx62 = MimeType.Companion;
        String str = this.mimeType;
        wja3o2vx62.getClass();
        return C8255OooO0o0.OooO0o(str, MimeType.GIF.toString());
    }

    public boolean isImage() {
        C6426Wja3o2vx62 wja3o2vx62 = MimeType.Companion;
        String str = this.mimeType;
        wja3o2vx62.getClass();
        return str != null && C8337OooOOo0.o0ooOOo(str, "image", false);
    }

    public boolean isVideo() {
        C6426Wja3o2vx62 wja3o2vx62 = MimeType.Companion;
        String str = this.mimeType;
        wja3o2vx62.getClass();
        return str != null && C8337OooOOo0.o0ooOOo(str, "video", false);
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.mimeType);
        parcel.writeParcelable(this.uri, 0);
        parcel.writeLong(this.size);
        parcel.writeLong(this.duration);
    }

    private Item(long j, String str, long j2, long j3) {
        Uri uri2;
        this.id = j;
        this.mimeType = str;
        if (isImage()) {
            uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else if (isVideo()) {
            uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            uri2 = MediaStore.Files.getContentUri(a4.e);
        }
        this.uri = ContentUris.withAppendedId(uri2, j);
        this.size = j2;
        this.duration = j3;
    }

    private Item(Parcel parcel) {
        this.id = parcel.readLong();
        this.mimeType = parcel.readString();
        this.uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.size = parcel.readLong();
        this.duration = parcel.readLong();
    }
}
