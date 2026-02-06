package oOOO0O0O.o0O00oO0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0OoO00O.C4729OyIbF7L6XB;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;
import oOOO0O0O.o0OoO00O.C4733cWbN6pumKk;

public final class cWbN6pumKk implements C4729OyIbF7L6XB {
    private static final String ANDROID_PACKAGE_NAME = "android";
    public static final C4733cWbN6pumKk HISPj7KHQ7 = C4733cWbN6pumKk.eyd3OXAZgV("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");
    private static final int ID_PATH_SEGMENTS = 1;
    private static final int MISSING_RESOURCE_ID = 0;
    private static final int NAME_PATH_SEGMENT_INDEX = 1;
    private static final int NAME_URI_PATH_SEGMENTS = 2;
    private static final int RESOURCE_ID_SEGMENT_INDEX = 0;
    private static final int TYPE_PATH_SEGMENT_INDEX = 0;
    private final Context context;

    public cWbN6pumKk(Context context2) {
        this.context = context2.getApplicationContext();
    }

    public final /* bridge */ /* synthetic */ C3627OooOoo HISPj7KHQ7(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        return eyd3OXAZgV((Uri) obj, sJowARcXwM);
    }

    public final boolean Wja3o2vx62(Object obj, C4731SJowARcXwM sJowARcXwM) {
        String scheme = ((Uri) obj).getScheme();
        return scheme != null && scheme.equals("android.resource");
    }

    public final C3627OooOoo eyd3OXAZgV(Uri uri, C4731SJowARcXwM sJowARcXwM) {
        Context context2;
        int i;
        Drawable drawable;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            if (authority.equals(this.context.getPackageName())) {
                context2 = this.context;
            } else {
                try {
                    context2 = this.context.createPackageContext(authority, 0);
                } catch (PackageManager.NameNotFoundException e) {
                    if (authority.contains(this.context.getPackageName())) {
                        context2 = this.context;
                    } else {
                        throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
                    }
                }
            }
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() == 2) {
                List<String> pathSegments2 = uri.getPathSegments();
                String authority2 = uri.getAuthority();
                String str = pathSegments2.get(0);
                String str2 = pathSegments2.get(1);
                i = context2.getResources().getIdentifier(str2, str, authority2);
                if (i == 0) {
                    i = Resources.getSystem().getIdentifier(str2, str, "android");
                }
                if (i == 0) {
                    throw new IllegalArgumentException("Failed to find resource id for: " + uri);
                }
            } else if (pathSegments.size() == 1) {
                try {
                    i = Integer.parseInt(uri.getPathSegments().get(0));
                } catch (NumberFormatException e2) {
                    throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e2);
                }
            } else {
                throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
            }
            Resources.Theme theme = authority.equals(this.context.getPackageName()) ? (Resources.Theme) sJowARcXwM.eyd3OXAZgV(HISPj7KHQ7) : null;
            if (theme == null) {
                drawable = BsUTWEAMAI.HISPj7KHQ7(this.context, context2, i, (Resources.Theme) null);
            } else {
                Context context3 = this.context;
                drawable = BsUTWEAMAI.HISPj7KHQ7(context3, context3, i, theme);
            }
            if (drawable != null) {
                return new R7N8DF4OVS(drawable, 0);
            }
            return null;
        }
        throw new IllegalStateException("Package name for " + uri + " is null or empty");
    }
}
