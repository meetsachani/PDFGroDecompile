package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.os.ResultReceiver;
import oOOO0O0O.OooO00o.eyd3OXAZgV;
import oOOO0O0O.OyIbF7L6XB.Wja3o2vx62;

class MediaBrowserCompat$ItemReceiver extends ResultReceiver {
    private final Wja3o2vx62 mCallback;
    private final String mMediaId;

    public final void HISPj7KHQ7(int i, Bundle bundle) {
        if (bundle != null) {
            bundle = eyd3OXAZgV.HISPj7KHQ7(bundle);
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
