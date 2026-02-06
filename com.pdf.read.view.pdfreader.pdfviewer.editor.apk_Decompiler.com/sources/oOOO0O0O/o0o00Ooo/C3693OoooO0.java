package oOOO0O0O.o0O00Ooo;

import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00Ooo.OoooO0  reason: case insensitive filesystem */
public final class C3693OoooO0 implements C3681OooOooO {
    private static final String TAG = "ResourceLoader";
    private final Resources resources;
    private final C3681OooOooO uriLoader;

    public C3693OoooO0(Resources resources2, C3681OooOooO oooOooO) {
        this.resources = resources2;
        this.uriLoader = oooOooO;
    }

    public final /* bridge */ /* synthetic */ boolean HISPj7KHQ7(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    public final C3679OooOoo Wja3o2vx62(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        Uri uri;
        Integer num = (Integer) obj;
        try {
            uri = Uri.parse("android.resource://" + this.resources.getResourcePackageName(num.intValue()) + '/' + this.resources.getResourceTypeName(num.intValue()) + '/' + this.resources.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (Log.isLoggable(TAG, 5)) {
                Log.w(TAG, "Received invalid resource id: " + num, e);
            }
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return this.uriLoader.Wja3o2vx62(uri, i, i2, sJowARcXwM);
    }
}
