package android.supportv1.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import android.supportv1.v4.os.ResultReceiver;
import java.util.ArrayList;
import oOOO0O0O.OooOOOo.eyd3OXAZgV;
import oOOO0O0O.OooOOo0.C0429Wja3o2vx62;

class MediaBrowserCompat$SearchResultReceiver extends ResultReceiver {
    private final eyd3OXAZgV mCallback;
    private final Bundle mExtras;
    private final String mQuery;

    public final void HISPj7KHQ7(int i, Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(C0429Wja3o2vx62.class.getClassLoader());
        }
        if (i != 0 || bundle == null || !bundle.containsKey("search_results")) {
            throw null;
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
        if (parcelableArray != null) {
            ArrayList arrayList = new ArrayList();
            for (Parcelable parcelable : parcelableArray) {
                arrayList.add((MediaBrowserCompat$MediaItem) parcelable);
            }
        }
        throw null;
    }
}
