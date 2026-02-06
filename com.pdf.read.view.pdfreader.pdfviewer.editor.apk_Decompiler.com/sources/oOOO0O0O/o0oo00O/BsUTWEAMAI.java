package oOOO0O0O.o0oo00O;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.util.Log;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BsUTWEAMAI implements MediaScannerConnection.MediaScannerConnectionClient {
    @Nullable
    private final DxDJysLV5r mListener;
    @NotNull
    private final MediaScannerConnection mMsc;
    @Nullable
    private final String mPath;

    public BsUTWEAMAI(Context context, String str, C4456OooO0O0 oooO0O0) {
        this.mPath = str;
        this.mListener = oooO0O0;
        MediaScannerConnection mediaScannerConnection = new MediaScannerConnection(context, this);
        this.mMsc = mediaScannerConnection;
        mediaScannerConnection.connect();
    }

    public final void onMediaScannerConnected() {
        this.mMsc.scanFile(this.mPath, (String) null);
    }

    public final void onScanCompleted(String str, Uri uri) {
        this.mMsc.disconnect();
        DxDJysLV5r dxDJysLV5r = this.mListener;
        if (dxDJysLV5r != null) {
            ((C4456OooO0O0) dxDJysLV5r).getClass();
            Log.i("SingleMediaScanner", "scan finish!");
        }
    }
}
