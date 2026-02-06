package com.grow.pdfpro.photopick.internal.entity;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0OoOOoO.C5063DxDJysLV5r;
import oOOO0O0O.o0oOooo0.C6433HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

@Keep
public final class Album implements Parcelable {
    /* access modifiers changed from: private */
    @NotNull
    public static final String ALBUM_ID_ALL = "-1";
    @NotNull
    public static final String ALBUM_NAME_ALL = "All";
    @NotNull
    public static final Parcelable.Creator<Album> CREATOR = new C5063DxDJysLV5r(6);
    @NotNull
    public static final C6433HISPj7KHQ7 Companion = new Object();
    private long mCount;
    @NotNull
    private final Uri mCoverUri;
    @NotNull
    private final String mDisplayName;
    @NotNull
    private final String mId;

    public /* synthetic */ Album(Parcel parcel, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(parcel);
    }

    public final void addCaptureCount() {
        this.mCount++;
    }

    public int describeContents() {
        return 0;
    }

    public final long getCount() {
        return this.mCount;
    }

    @NotNull
    public final Uri getCoverUri() {
        return this.mCoverUri;
    }

    @NotNull
    public final String getDisplayName(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (!isAll()) {
            return this.mDisplayName;
        }
        String string = context.getString(R.string.album_name_all);
        C8255OooO0o0.OooOO0(string);
        return string;
    }

    @NotNull
    public final String getId() {
        return this.mId;
    }

    public final boolean isAll() {
        return C8255OooO0o0.OooO0o(ALBUM_ID_ALL, this.mId);
    }

    public final boolean isEmpty() {
        return this.mCount == 0;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "dest");
        parcel.writeString(this.mId);
        parcel.writeParcelable(this.mCoverUri, 0);
        parcel.writeString(this.mDisplayName);
        parcel.writeLong(this.mCount);
    }

    public Album(@NotNull String str, @NotNull Uri uri, @NotNull String str2, long j) {
        C8255OooO0o0.OooOOO0(str, "id");
        C8255OooO0o0.OooOOO0(uri, "coverUri");
        C8255OooO0o0.OooOOO0(str2, "albumName");
        this.mId = str;
        this.mCoverUri = uri;
        this.mDisplayName = str2;
        this.mCount = j;
    }

    private Album(Parcel parcel) {
        String readString = parcel.readString();
        String str = "";
        this.mId = readString == null ? str : readString;
        Uri uri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        if (uri == null) {
            uri = Uri.EMPTY;
            C8255OooO0o0.OooOO0o(uri, "EMPTY");
        }
        this.mCoverUri = uri;
        String readString2 = parcel.readString();
        this.mDisplayName = readString2 != null ? readString2 : str;
        this.mCount = parcel.readLong();
    }
}
