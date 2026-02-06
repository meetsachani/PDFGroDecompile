package oOOO0O0O.OyIbF7L6XB;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.MediaDescriptionCompat;

public final class R7N8DF4OVS {
    private CharSequence mDescription;
    private Bundle mExtras;
    private Bitmap mIcon;
    private Uri mIconUri;
    private String mMediaId;
    private Uri mMediaUri;
    private CharSequence mSubtitle;
    private CharSequence mTitle;

    public final void BsUTWEAMAI(Uri uri) {
        this.mIconUri = uri;
    }

    public final void DxDJysLV5r(Bitmap bitmap) {
        this.mIcon = bitmap;
    }

    public final MediaDescriptionCompat HISPj7KHQ7() {
        return new MediaDescriptionCompat(this.mMediaId, this.mTitle, this.mSubtitle, this.mDescription, this.mIcon, this.mIconUri, this.mExtras, this.mMediaUri);
    }

    public final void OyIbF7L6XB(CharSequence charSequence) {
        this.mTitle = charSequence;
    }

    public final void R7N8DF4OVS(String str) {
        this.mMediaId = str;
    }

    public final void SJowARcXwM(CharSequence charSequence) {
        this.mSubtitle = charSequence;
    }

    public final void Wja3o2vx62(CharSequence charSequence) {
        this.mDescription = charSequence;
    }

    public final void cWbN6pumKk(Uri uri) {
        this.mMediaUri = uri;
    }

    public final void eyd3OXAZgV(Bundle bundle) {
        this.mExtras = bundle;
    }
}
