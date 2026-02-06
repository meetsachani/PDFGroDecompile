package oOOO0O0O.o0oOoooO;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.grow.pdfpro.photopick.internal.entity.Album;
import oOOO0O0O.o00O0000.HISPj7KHQ7;
import oOOO0O0O.o00O0000.Wja3o2vx62;
import oOOO0O0O.o0O0ooO.BsUTWEAMAI;
import oOOO0O0O.o0oOooo.C6431Wja3o2vx62;
import oOOO0O0O.o0oOooo0.C6435eyd3OXAZgV;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOoooO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6437DxDJysLV5r implements HISPj7KHQ7 {
    private static final String ARGS_ALBUM = "args_album";
    private static final String ARGS_ENABLE_CAPTURE = "args_enable_capture";
    private C6440eyd3OXAZgV mCallbacks;
    private Context mContext;
    private int mCurrentLoaderId = 2;
    private Wja3o2vx62 mLoaderManager;

    public final void BsUTWEAMAI(FragmentActivity fragmentActivity, C6440eyd3OXAZgV eyd3oxazgv) {
        this.mContext = fragmentActivity;
        this.mLoaderManager = fragmentActivity.getSupportLoaderManager();
        this.mCallbacks = eyd3oxazgv;
    }

    public final void DxDJysLV5r(Album album) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ARGS_ALBUM, album);
        bundle.putBoolean(ARGS_ENABLE_CAPTURE, false);
        int currentTimeMillis = (int) System.currentTimeMillis();
        this.mCurrentLoaderId = currentTimeMillis;
        this.mLoaderManager.eyd3OXAZgV(currentTimeMillis, bundle, this);
    }

    public final void HISPj7KHQ7() {
        C6440eyd3OXAZgV eyd3oxazgv;
        if (this.mContext != null && (eyd3oxazgv = this.mCallbacks) != null) {
            eyd3oxazgv.R7N8DF4OVS();
        }
    }

    public final void R7N8DF4OVS() {
        Wja3o2vx62 wja3o2vx62 = this.mLoaderManager;
        if (wja3o2vx62 != null) {
            wja3o2vx62.HISPj7KHQ7(this.mCurrentLoaderId);
        }
        this.mCallbacks = null;
    }

    public final void Wja3o2vx62(Object obj) {
        Cursor cursor = (Cursor) obj;
        if (this.mContext != null) {
            this.mCallbacks.eyd3OXAZgV(cursor);
        }
    }

    public final BsUTWEAMAI eyd3OXAZgV(Bundle bundle) {
        Album album;
        String str;
        String[] strArr;
        String[] strArr2;
        String str2;
        String[] strArr3;
        if (this.mContext == null || (album = (Album) bundle.getParcelable(ARGS_ALBUM)) == null) {
            return null;
        }
        boolean z = false;
        boolean z2 = album.isAll() && bundle.getBoolean(ARGS_ENABLE_CAPTURE, false);
        Context context = this.mContext;
        int i = C6431Wja3o2vx62.OooOO0;
        C8255OooO0o0.OooOOO0(context, "context");
        if (album.isAll()) {
            if (C6435eyd3OXAZgV.INSTANCE.HISPj7KHQ7()) {
                strArr = new String[]{"1", "image/gif"};
                str = "media_type=? AND mime_type=? AND _size>0";
            } else {
                if (C6435eyd3OXAZgV.INSTANCE.Wja3o2vx62()) {
                    strArr = new String[]{String.valueOf(1)};
                } else if (C6435eyd3OXAZgV.INSTANCE.eyd3OXAZgV()) {
                    strArr = new String[]{String.valueOf(3)};
                } else {
                    strArr = C6431Wja3o2vx62.SELECTION_ALL_ARGS;
                    str = "(media_type=? OR media_type=?) AND _size>0";
                }
                str = "media_type=? AND _size>0";
            }
            z = z2;
        } else {
            if (C6435eyd3OXAZgV.INSTANCE.HISPj7KHQ7()) {
                strArr2 = new String[]{"1", album.getId(), "image/gif"};
                str2 = "media_type=? AND  bucket_id=? AND mime_type=? AND _size>0";
            } else {
                if (C6435eyd3OXAZgV.INSTANCE.Wja3o2vx62()) {
                    strArr3 = new String[]{String.valueOf(1), album.getId()};
                } else if (C6435eyd3OXAZgV.INSTANCE.eyd3OXAZgV()) {
                    strArr3 = new String[]{String.valueOf(3), album.getId()};
                } else {
                    strArr2 = new String[]{"1", C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER, album.getId()};
                    str2 = "(media_type=? OR media_type=?) AND  bucket_id=? AND _size>0";
                }
                strArr = strArr3;
                str = "media_type=? AND  bucket_id=? AND _size>0";
            }
            str = str2;
            strArr = strArr2;
        }
        return new C6431Wja3o2vx62(context, str, strArr, z);
    }
}
