package oOOO0O0O.o000OoOo;

import android.content.ContentProviderClient;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;

/* renamed from: oOOO0O0O.o000OoOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1480eyd3OXAZgV {
    private final ContentProviderClient mClient;

    public C1480eyd3OXAZgV(Context context, Uri uri) {
        this.mClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
    }

    public final void HISPj7KHQ7() {
        ContentProviderClient contentProviderClient = this.mClient;
        if (contentProviderClient != null) {
            contentProviderClient.close();
        }
    }

    public final Cursor Wja3o2vx62(Uri uri, String[] strArr, String[] strArr2) {
        ContentProviderClient contentProviderClient = this.mClient;
        if (contentProviderClient == null) {
            return null;
        }
        try {
            return contentProviderClient.query(uri, strArr, "query = ?", strArr2, (String) null, (CancellationSignal) null);
        } catch (RemoteException e) {
            Log.w("FontsProvider", "Unable to query the content provider", e);
            return null;
        }
    }
}
