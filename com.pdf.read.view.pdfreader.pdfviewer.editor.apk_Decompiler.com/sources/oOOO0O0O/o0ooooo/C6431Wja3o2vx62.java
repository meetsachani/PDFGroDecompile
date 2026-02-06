package oOOO0O0O.o0oOooo;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.MergeCursor;
import android.net.Uri;
import android.provider.MediaStore;
import com.grow.pdfpro.photopick.internal.entity.Item;
import com.ironsource.a4;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import oOOO0O0O.o0O0ooO.eyd3OXAZgV;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOooo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6431Wja3o2vx62 extends eyd3OXAZgV {
    @NotNull
    private static final String ORDER_BY = "datetaken DESC";
    public static final /* synthetic */ int OooOO0 = 0;
    @NotNull
    private static final String[] PROJECTION = {"_id", "_display_name", "mime_type", "_size", IronSourceConstants.EVENTS_DURATION};
    @NotNull
    private static final Uri QUERY_URI;
    @NotNull
    private static final String SELECTION_ALBUM = "(media_type=? OR media_type=?) AND  bucket_id=? AND _size>0";
    @NotNull
    private static final String SELECTION_ALBUM_FOR_GIF = "media_type=? AND  bucket_id=? AND mime_type=? AND _size>0";
    @NotNull
    private static final String SELECTION_ALBUM_FOR_SINGLE_MEDIA_TYPE = "media_type=? AND  bucket_id=? AND _size>0";
    @NotNull
    private static final String SELECTION_ALL = "(media_type=? OR media_type=?) AND _size>0";
    /* access modifiers changed from: private */
    @NotNull
    public static final String[] SELECTION_ALL_ARGS = {"1", C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER};
    @NotNull
    private static final String SELECTION_ALL_FOR_GIF = "media_type=? AND mime_type=? AND _size>0";
    @NotNull
    private static final String SELECTION_ALL_FOR_SINGLE_MEDIA_TYPE = "media_type=? AND _size>0";
    private final boolean mEnableCapture;

    static {
        Uri contentUri = MediaStore.Files.getContentUri(a4.e);
        C8255OooO0o0.OooOO0o(contentUri, "getContentUri(...)");
        QUERY_URI = contentUri;
    }

    public C6431Wja3o2vx62(Context context, String str, String[] strArr, boolean z) {
        super(context, QUERY_URI, PROJECTION, str, strArr);
        this.mEnableCapture = z;
    }

    public final Object DxDJysLV5r() {
        Cursor R7N8DF4OVS = super.R7N8DF4OVS();
        if (!this.mEnableCapture) {
            return R7N8DF4OVS;
        }
        Context context = this.eyd3OXAZgV;
        C8255OooO0o0.OooOO0o(context, "getContext(...)");
        if (!context.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.camera.any")) {
            return R7N8DF4OVS;
        }
        MatrixCursor matrixCursor = new MatrixCursor(PROJECTION);
        matrixCursor.addRow(new Object[]{-1L, Item.ITEM_DISPLAY_NAME_CAPTURE, "", 0, 0});
        return new MergeCursor(new Cursor[]{matrixCursor, R7N8DF4OVS});
    }
}
