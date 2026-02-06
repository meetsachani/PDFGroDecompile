package oOOO0O0O.o0oOoooO;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.grow.pdfpro.photopick.ui.MatisseActivity;
import java.lang.ref.WeakReference;
import oOOO0O0O.o00O0000.HISPj7KHQ7;
import oOOO0O0O.o00O0000.Wja3o2vx62;
import oOOO0O0O.o0O0ooO.BsUTWEAMAI;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0oOooo.C6430HISPj7KHQ7;
import oOOO0O0O.o0oOooo0.C6435eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0oOoooO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6439Wja3o2vx62 implements HISPj7KHQ7 {
    private static final int LOADER_ID = 1;
    private static final String STATE_CURRENT_SELECTION = "state_current_selection";
    private C6438HISPj7KHQ7 mCallbacks;
    private WeakReference<Context> mContext;
    private int mCurrentSelection;
    private boolean mLoadFinished;
    private Wja3o2vx62 mLoaderManager;

    public final void BsUTWEAMAI() {
        this.mLoaderManager.eyd3OXAZgV(1, (Bundle) null, this);
    }

    public final int DxDJysLV5r() {
        return this.mCurrentSelection;
    }

    public final void HISPj7KHQ7() {
        if (this.mContext.get() != null) {
            ((MatisseActivity) this.mCallbacks).OooOOO0();
        }
    }

    public final void OooO00o(int i) {
        this.mCurrentSelection = i;
    }

    public final void OyIbF7L6XB(Bundle bundle) {
        bundle.putInt(STATE_CURRENT_SELECTION, this.mCurrentSelection);
    }

    public final void R7N8DF4OVS(FragmentActivity fragmentActivity, C6438HISPj7KHQ7 hISPj7KHQ7) {
        this.mContext = new WeakReference<>(fragmentActivity);
        this.mLoaderManager = fragmentActivity.getSupportLoaderManager();
        this.mCallbacks = hISPj7KHQ7;
    }

    public final void SJowARcXwM(Bundle bundle) {
        if (bundle != null) {
            this.mCurrentSelection = bundle.getInt(STATE_CURRENT_SELECTION);
        }
    }

    public final void Wja3o2vx62(Object obj) {
        Cursor cursor = (Cursor) obj;
        if (this.mContext.get() != null && !this.mLoadFinished) {
            this.mLoadFinished = true;
            ((MatisseActivity) this.mCallbacks).OooOO0o(cursor);
        }
    }

    public final void cWbN6pumKk() {
        Wja3o2vx62 wja3o2vx62 = this.mLoaderManager;
        if (wja3o2vx62 != null) {
            wja3o2vx62.HISPj7KHQ7(1);
        }
        this.mCallbacks = null;
    }

    public final BsUTWEAMAI eyd3OXAZgV(Bundle bundle) {
        String[] strArr;
        String str;
        Context context = this.mContext.get();
        if (context == null) {
            return null;
        }
        this.mLoadFinished = false;
        int i = C6430HISPj7KHQ7.OooOO0;
        if (C6435eyd3OXAZgV.INSTANCE.HISPj7KHQ7()) {
            str = C4456OooO0O0.OooO00o() ? "media_type=? AND _size>0 AND mime_type=?) GROUP BY (bucket_id" : "media_type=? AND _size>0 AND mime_type=?";
            strArr = new String[]{String.valueOf(1), "image/gif"};
        } else if (C6435eyd3OXAZgV.INSTANCE.Wja3o2vx62()) {
            str = !C4456OooO0O0.OooO00o() ? "media_type=? AND _size>0" : "media_type=? AND _size>0) GROUP BY (bucket_id";
            strArr = new String[]{String.valueOf(1)};
        } else if (C6435eyd3OXAZgV.INSTANCE.eyd3OXAZgV()) {
            str = !C4456OooO0O0.OooO00o() ? "media_type=? AND _size>0" : "media_type=? AND _size>0) GROUP BY (bucket_id";
            strArr = new String[]{String.valueOf(3)};
        } else {
            str = C4456OooO0O0.OooO00o() ? "(media_type=? OR media_type=?) AND _size>0) GROUP BY (bucket_id" : "(media_type=? OR media_type=?) AND _size>0";
            strArr = C6430HISPj7KHQ7.SELECTION_ARGS;
        }
        return new C6430HISPj7KHQ7(context, str, strArr);
    }
}
