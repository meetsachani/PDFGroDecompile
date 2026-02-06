package oOOO0O0O.o0O00O0o;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.FileNotFoundException;

public final class HISPj7KHQ7 extends C3611OooO0oo {
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HISPj7KHQ7(ContentResolver contentResolver, Uri uri, int i) {
        super(contentResolver, uri);
        this.o0000OO0 = i;
    }

    public final void DxDJysLV5r(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                ((AssetFileDescriptor) obj).close();
                return;
            default:
                ((ParcelFileDescriptor) obj).close();
                return;
        }
    }

    public final Class HISPj7KHQ7() {
        switch (this.o0000OO0) {
            case 0:
                return AssetFileDescriptor.class;
            default:
                return ParcelFileDescriptor.class;
        }
    }

    public final Object R7N8DF4OVS(ContentResolver contentResolver, Uri uri) {
        switch (this.o0000OO0) {
            case 0:
                AssetFileDescriptor openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, CampaignEx.JSON_KEY_AD_R);
                if (openAssetFileDescriptor != null) {
                    return openAssetFileDescriptor;
                }
                throw new FileNotFoundException("FileDescriptor is null for: " + uri);
            default:
                AssetFileDescriptor openAssetFileDescriptor2 = contentResolver.openAssetFileDescriptor(uri, CampaignEx.JSON_KEY_AD_R);
                if (openAssetFileDescriptor2 != null) {
                    return openAssetFileDescriptor2.getParcelFileDescriptor();
                }
                throw new FileNotFoundException("FileDescriptor is null for: " + uri);
        }
    }
}
