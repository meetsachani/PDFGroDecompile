package android.support.v4.media;

import android.media.MediaMetadata;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.OooO00o.Wja3o2vx62;
import oOOO0O0O.OooO00o.eyd3OXAZgV;
import oOOO0O0O.OoooOo0.C0787OooOOo;

public final class MediaMetadataCompat implements Parcelable {
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR = new Wja3o2vx62(20);
    private static final String[] PREFERRED_BITMAP_ORDER = {"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"};
    private static final String[] PREFERRED_DESCRIPTION_ORDER = {"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
    private static final String[] PREFERRED_URI_ORDER = {"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"};
    private static final String TAG = "MediaMetadata";
    private MediaDescriptionCompat mDescription;
    private MediaMetadata mMetadataFwk;
    public final Bundle o0000OO0;

    static {
        C0787OooOOo oooOOo = new C0787OooOOo(0);
        oooOOo.put("android.media.metadata.TITLE", 1);
        oooOOo.put("android.media.metadata.ARTIST", 1);
        oooOOo.put("android.media.metadata.DURATION", 0);
        oooOOo.put("android.media.metadata.ALBUM", 1);
        oooOOo.put("android.media.metadata.AUTHOR", 1);
        oooOOo.put("android.media.metadata.WRITER", 1);
        oooOOo.put("android.media.metadata.COMPOSER", 1);
        oooOOo.put("android.media.metadata.COMPILATION", 1);
        oooOOo.put("android.media.metadata.DATE", 1);
        oooOOo.put("android.media.metadata.YEAR", 0);
        oooOOo.put("android.media.metadata.GENRE", 1);
        oooOOo.put("android.media.metadata.TRACK_NUMBER", 0);
        oooOOo.put("android.media.metadata.NUM_TRACKS", 0);
        oooOOo.put("android.media.metadata.DISC_NUMBER", 0);
        oooOOo.put("android.media.metadata.ALBUM_ARTIST", 1);
        oooOOo.put("android.media.metadata.ART", 2);
        oooOOo.put("android.media.metadata.ART_URI", 1);
        oooOOo.put("android.media.metadata.ALBUM_ART", 2);
        oooOOo.put("android.media.metadata.ALBUM_ART_URI", 1);
        oooOOo.put("android.media.metadata.USER_RATING", 3);
        oooOOo.put("android.media.metadata.RATING", 3);
        oooOOo.put("android.media.metadata.DISPLAY_TITLE", 1);
        oooOOo.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        oooOOo.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        oooOOo.put("android.media.metadata.DISPLAY_ICON", 2);
        oooOOo.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        oooOOo.put("android.media.metadata.MEDIA_ID", 1);
        oooOOo.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        oooOOo.put("android.media.metadata.MEDIA_URI", 1);
        oooOOo.put("android.media.metadata.ADVERTISEMENT", 0);
        oooOOo.put("android.media.metadata.DOWNLOAD_STATUS", 0);
    }

    public MediaMetadataCompat(Parcel parcel) {
        this.o0000OO0 = parcel.readBundle(eyd3OXAZgV.class.getClassLoader());
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.o0000OO0);
    }
}
