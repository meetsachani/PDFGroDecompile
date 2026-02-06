package oOOO0O0O.o0O00Ooo;

import android.content.res.AssetManager;
import android.net.Uri;
import oOOO0O0O.o0O0OO0.DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00Ooo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3656DxDJysLV5r implements C3681OooOooO {
    private static final String ASSET_PATH_SEGMENT = "android_asset";
    private static final String ASSET_PREFIX = "file:///android_asset/";
    private static final int ASSET_PREFIX_LENGTH = 22;
    private final AssetManager assetManager;
    private final C3657HISPj7KHQ7 factory;

    public C3656DxDJysLV5r(AssetManager assetManager2, C3657HISPj7KHQ7 hISPj7KHQ7) {
        this.assetManager = assetManager2;
        this.factory = hISPj7KHQ7;
    }

    public final boolean HISPj7KHQ7(Object obj) {
        Uri uri = (Uri) obj;
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && ASSET_PATH_SEGMENT.equals(uri.getPathSegments().get(0));
    }

    public final C3679OooOoo Wja3o2vx62(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        Uri uri = (Uri) obj;
        return new C3679OooOoo(new DxDJysLV5r(uri), this.factory.HISPj7KHQ7(this.assetManager, uri.toString().substring(ASSET_PREFIX_LENGTH)));
    }
}
