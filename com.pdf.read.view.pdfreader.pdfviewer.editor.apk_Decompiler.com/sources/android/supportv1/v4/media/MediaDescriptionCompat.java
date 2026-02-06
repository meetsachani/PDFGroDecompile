package android.supportv1.v4.media;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.OooO00o.Wja3o2vx62;

public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new Wja3o2vx62(6);
    private final CharSequence mDescription;
    private Object mDescriptionObj;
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

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.OooOOOo.DxDJysLV5r, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0070  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.supportv1.v4.media.MediaDescriptionCompat HISPj7KHQ7(java.lang.Object r9) {
        /*
            r0 = 0
            if (r9 == 0) goto L_0x007d
            oOOO0O0O.OooOOOo.DxDJysLV5r r1 = new oOOO0O0O.OooOOOo.DxDJysLV5r
            r1.<init>()
            r2 = r9
            android.media.MediaDescription r2 = (android.media.MediaDescription) r2
            java.lang.String r3 = r2.getMediaId()
            r1.R7N8DF4OVS(r3)
            java.lang.CharSequence r3 = r2.getTitle()
            r1.OyIbF7L6XB(r3)
            java.lang.CharSequence r3 = r2.getSubtitle()
            r1.SJowARcXwM(r3)
            java.lang.CharSequence r3 = r2.getDescription()
            r1.Wja3o2vx62(r3)
            android.graphics.Bitmap r3 = r2.getIconBitmap()
            r1.DxDJysLV5r(r3)
            android.net.Uri r3 = r2.getIconUri()
            r1.BsUTWEAMAI(r3)
            android.os.Bundle r3 = r2.getExtras()
            java.lang.String r4 = "android.supportv1.v4.media.description.MEDIA_URI"
            if (r3 == 0) goto L_0x004d
            java.lang.Class<oOOO0O0O.OooOOo0.Wja3o2vx62> r5 = oOOO0O0O.OooOOo0.C0429Wja3o2vx62.class
            java.lang.ClassLoader r5 = r5.getClassLoader()
            r3.setClassLoader(r5)
            android.os.Parcelable r5 = r3.getParcelable(r4)
            android.net.Uri r5 = (android.net.Uri) r5
            goto L_0x004e
        L_0x004d:
            r5 = r0
        L_0x004e:
            if (r5 == 0) goto L_0x0066
            java.lang.String r6 = "android.supportv1.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r7 = r3.containsKey(r6)
            if (r7 == 0) goto L_0x0060
            int r7 = r3.size()
            r8 = 2
            if (r7 != r8) goto L_0x0060
            goto L_0x0067
        L_0x0060:
            r3.remove(r4)
            r3.remove(r6)
        L_0x0066:
            r0 = r3
        L_0x0067:
            r1.eyd3OXAZgV(r0)
            if (r5 == 0) goto L_0x0070
            r1.cWbN6pumKk(r5)
            goto L_0x0077
        L_0x0070:
            android.net.Uri r0 = r2.getMediaUri()
            r1.cWbN6pumKk(r0)
        L_0x0077:
            android.supportv1.v4.media.MediaDescriptionCompat r0 = r1.HISPj7KHQ7()
            r0.mDescriptionObj = r9
        L_0x007d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.supportv1.v4.media.MediaDescriptionCompat.HISPj7KHQ7(java.lang.Object):android.supportv1.v4.media.MediaDescriptionCompat");
    }

    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return this.mTitle + ", " + this.mSubtitle + ", " + this.mDescription;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        Object obj = this.mDescriptionObj;
        if (obj == null) {
            MediaDescription.Builder builder = new MediaDescription.Builder();
            builder.setMediaId(this.mMediaId);
            builder.setTitle(this.mTitle);
            builder.setSubtitle(this.mSubtitle);
            builder.setDescription(this.mDescription);
            builder.setIconBitmap(this.mIcon);
            builder.setIconUri(this.mIconUri);
            builder.setExtras(this.mExtras);
            builder.setMediaUri(this.mMediaUri);
            obj = builder.build();
            this.mDescriptionObj = obj;
        }
        ((MediaDescription) obj).writeToParcel(parcel, i);
    }
}
