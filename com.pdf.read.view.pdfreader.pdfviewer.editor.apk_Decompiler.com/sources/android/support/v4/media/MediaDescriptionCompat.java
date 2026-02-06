package android.support.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.OooO00o.Wja3o2vx62;
import oOOO0O0O.OyIbF7L6XB.BsUTWEAMAI;
import oOOO0O0O.OyIbF7L6XB.DxDJysLV5r;

public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new Wja3o2vx62(19);
    private static final String TAG = "MediaDescriptionCompat";
    private final CharSequence mDescription;
    private MediaDescription mDescriptionFwk;
    private final Bundle mExtras;
    private final Bitmap mIcon;
    private final Uri mIconUri;
    private final String mMediaId;
    private final Uri mMediaUri;
    private final CharSequence mSubtitle;
    private final CharSequence mTitle;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.mMediaId = str;
        this.mTitle = charSequence;
        this.mSubtitle = charSequence2;
        this.mDescription = charSequence3;
        this.mIcon = bitmap;
        this.mIconUri = uri;
        this.mExtras = bundle;
        this.mMediaUri = uri2;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.OyIbF7L6XB.R7N8DF4OVS, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.support.v4.media.MediaDescriptionCompat HISPj7KHQ7(java.lang.Object r8) {
        /*
            r0 = 0
            if (r8 == 0) goto L_0x0079
            oOOO0O0O.OyIbF7L6XB.R7N8DF4OVS r1 = new oOOO0O0O.OyIbF7L6XB.R7N8DF4OVS
            r1.<init>()
            android.media.MediaDescription r8 = (android.media.MediaDescription) r8
            java.lang.String r2 = oOOO0O0O.OyIbF7L6XB.DxDJysLV5r.cWbN6pumKk(r8)
            r1.R7N8DF4OVS(r2)
            java.lang.CharSequence r2 = oOOO0O0O.OyIbF7L6XB.DxDJysLV5r.OyIbF7L6XB(r8)
            r1.OyIbF7L6XB(r2)
            java.lang.CharSequence r2 = oOOO0O0O.OyIbF7L6XB.DxDJysLV5r.SJowARcXwM(r8)
            r1.SJowARcXwM(r2)
            java.lang.CharSequence r2 = oOOO0O0O.OyIbF7L6XB.DxDJysLV5r.eyd3OXAZgV(r8)
            r1.Wja3o2vx62(r2)
            android.graphics.Bitmap r2 = oOOO0O0O.OyIbF7L6XB.DxDJysLV5r.BsUTWEAMAI(r8)
            r1.DxDJysLV5r(r2)
            android.net.Uri r2 = oOOO0O0O.OyIbF7L6XB.DxDJysLV5r.R7N8DF4OVS(r8)
            r1.BsUTWEAMAI(r2)
            android.os.Bundle r2 = oOOO0O0O.OyIbF7L6XB.DxDJysLV5r.DxDJysLV5r(r8)
            if (r2 == 0) goto L_0x003e
            android.os.Bundle r2 = oOOO0O0O.OooO00o.eyd3OXAZgV.HISPj7KHQ7(r2)
        L_0x003e:
            java.lang.String r3 = "android.support.v4.media.description.MEDIA_URI"
            if (r2 == 0) goto L_0x0049
            android.os.Parcelable r4 = r2.getParcelable(r3)
            android.net.Uri r4 = (android.net.Uri) r4
            goto L_0x004a
        L_0x0049:
            r4 = r0
        L_0x004a:
            if (r4 == 0) goto L_0x0062
            java.lang.String r5 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r6 = r2.containsKey(r5)
            if (r6 == 0) goto L_0x005c
            int r6 = r2.size()
            r7 = 2
            if (r6 != r7) goto L_0x005c
            goto L_0x0063
        L_0x005c:
            r2.remove(r3)
            r2.remove(r5)
        L_0x0062:
            r0 = r2
        L_0x0063:
            r1.eyd3OXAZgV(r0)
            if (r4 == 0) goto L_0x006c
            r1.cWbN6pumKk(r4)
            goto L_0x0073
        L_0x006c:
            android.net.Uri r0 = oOOO0O0O.OyIbF7L6XB.BsUTWEAMAI.HISPj7KHQ7(r8)
            r1.cWbN6pumKk(r0)
        L_0x0073:
            android.support.v4.media.MediaDescriptionCompat r0 = r1.HISPj7KHQ7()
            r0.mDescriptionFwk = r8
        L_0x0079:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.MediaDescriptionCompat.HISPj7KHQ7(java.lang.Object):android.support.v4.media.MediaDescriptionCompat");
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return this.mTitle + ", " + this.mSubtitle + ", " + this.mDescription;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        MediaDescription mediaDescription = this.mDescriptionFwk;
        if (mediaDescription == null) {
            MediaDescription.Builder Wja3o2vx62 = DxDJysLV5r.Wja3o2vx62();
            DxDJysLV5r.OooO0o0(Wja3o2vx62, this.mMediaId);
            DxDJysLV5r.OooO0oO(Wja3o2vx62, this.mTitle);
            DxDJysLV5r.OooO0o(Wja3o2vx62, this.mSubtitle);
            DxDJysLV5r.OooO00o(Wja3o2vx62, this.mDescription);
            DxDJysLV5r.OooO0OO(Wja3o2vx62, this.mIcon);
            DxDJysLV5r.OooO0Oo(Wja3o2vx62, this.mIconUri);
            DxDJysLV5r.OooO0O0(Wja3o2vx62, this.mExtras);
            BsUTWEAMAI.Wja3o2vx62(Wja3o2vx62, this.mMediaUri);
            mediaDescription = DxDJysLV5r.HISPj7KHQ7(Wja3o2vx62);
            this.mDescriptionFwk = mediaDescription;
        }
        mediaDescription.writeToParcel(parcel, i);
    }
}
