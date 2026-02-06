package oOOO0O0O.o0O00Ooo;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import java.util.List;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00Ooo.OoooOO0  reason: case insensitive filesystem */
public final class C3696OoooOO0 implements C3681OooOooO {
    private static final int INVALID_RESOURCE_ID = 0;
    private static final String TAG = "ResourceUriLoader";
    private final Context context;
    private final C3681OooOooO delegate;

    public C3696OoooOO0(Context context2, C3681OooOooO oooOooO) {
        this.context = context2.getApplicationContext();
        this.delegate = oooOooO;
    }

    public final boolean HISPj7KHQ7(Object obj) {
        Uri uri = (Uri) obj;
        return "android.resource".equals(uri.getScheme()) && this.context.getPackageName().equals(uri.getAuthority());
    }

    public final C3679OooOoo Wja3o2vx62(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        Uri uri = (Uri) obj;
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            try {
                int parseInt = Integer.parseInt(uri.getPathSegments().get(0));
                if (parseInt != 0) {
                    return this.delegate.Wja3o2vx62(Integer.valueOf(parseInt), i, i2, sJowARcXwM);
                }
                if (!Log.isLoggable(TAG, 5)) {
                    return null;
                }
                Log.w(TAG, "Failed to parse a valid non-0 resource id from: " + uri);
                return null;
            } catch (NumberFormatException e) {
                if (!Log.isLoggable(TAG, 5)) {
                    return null;
                }
                Log.w(TAG, "Failed to parse resource id from: " + uri, e);
                return null;
            }
        } else if (pathSegments.size() == 2) {
            List<String> pathSegments2 = uri.getPathSegments();
            String str = pathSegments2.get(1);
            int identifier = this.context.getResources().getIdentifier(str, pathSegments2.get(0), this.context.getPackageName());
            if (identifier != 0) {
                return this.delegate.Wja3o2vx62(Integer.valueOf(identifier), i, i2, sJowARcXwM);
            }
            if (!Log.isLoggable(TAG, 5)) {
                return null;
            }
            Log.w(TAG, "Failed to find resource id for: " + uri);
            return null;
        } else if (!Log.isLoggable(TAG, 5)) {
            return null;
        } else {
            Log.w(TAG, "Failed to parse resource uri: " + uri);
            return null;
        }
    }
}
