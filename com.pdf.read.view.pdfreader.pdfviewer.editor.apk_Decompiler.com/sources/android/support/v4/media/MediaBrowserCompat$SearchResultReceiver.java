package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.os.ResultReceiver;
import java.util.ArrayList;
import oOOO0O0O.OyIbF7L6XB.eyd3OXAZgV;

class MediaBrowserCompat$SearchResultReceiver extends ResultReceiver {
    private final eyd3OXAZgV mCallback;
    private final Bundle mExtras;
    private final String mQuery;

    public final void HISPj7KHQ7(int i, Bundle bundle) {
        if (bundle != null) {
            bundle = oOOO0O0O.OooO00o.eyd3OXAZgV.HISPj7KHQ7(bundle);
        }
        if (i != 0 || bundle == null || !bundle.containsKey("search_results")) {
            throw null;
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
        parcelableArray.getClass();
        ArrayList arrayList = new ArrayList(parcelableArray.length);
        for (Parcelable parcelable : parcelableArray) {
            arrayList.add((MediaBrowserCompat$MediaItem) parcelable);
        }
        throw null;
    }
}
