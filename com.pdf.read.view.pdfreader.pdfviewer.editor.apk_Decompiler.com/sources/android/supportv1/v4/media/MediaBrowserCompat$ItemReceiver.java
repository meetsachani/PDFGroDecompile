package android.supportv1.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import android.supportv1.v4.os.ResultReceiver;
import oOOO0O0O.OooOOOo.Wja3o2vx62;
import oOOO0O0O.OooOOo0.C0429Wja3o2vx62;

class MediaBrowserCompat$ItemReceiver extends ResultReceiver {
    private final Wja3o2vx62 mCallback;
    private final String mMediaId;

    public final void HISPj7KHQ7(int i, Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(C0429Wja3o2vx62.class.getClassLoader());
        }
        if (i != 0 || bundle == null || !bundle.containsKey("media_item")) {
            throw null;
        }
        Parcelable parcelable = bundle.getParcelable("media_item");
        if (parcelable == null || (parcelable instanceof MediaBrowserCompat$MediaItem)) {
            MediaBrowserCompat$MediaItem mediaBrowserCompat$MediaItem = (MediaBrowserCompat$MediaItem) parcelable;
            throw null;
        }
        throw null;
    }
}
