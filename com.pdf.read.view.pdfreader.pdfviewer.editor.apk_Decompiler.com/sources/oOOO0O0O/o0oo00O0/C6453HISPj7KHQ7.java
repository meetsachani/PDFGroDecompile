package oOOO0O0O.o0oo00O0;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.AdapterView;
import android.widget.CursorAdapter;
import android.widget.TextView;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.grow.pdfpro.photopick.internal.entity.Album;
import com.ironsource.ne;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import kotlin.Unit;
import oOOO0O0O.o0OOOo0o.C4056HISPj7KHQ7;
import oOOO0O0O.o0oOooo0.C6433HISPj7KHQ7;
import oOOO0O0O.o0oo000O.C6448HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oo00O0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6453HISPj7KHQ7 {
    @NotNull
    private final Context context;
    @Nullable
    private CursorAdapter mAdapter;
    @Nullable
    private C6448HISPj7KHQ7 mBottomSheetDialog;
    @Nullable
    private AdapterView.OnItemSelectedListener mOnItemSelectedListener;
    @Nullable
    private TextView mSelected;

    public C6453HISPj7KHQ7(Context context2) {
        C8255OooO0o0.OooOOO0(context2, "context");
        this.context = context2;
    }

    public static Unit HISPj7KHQ7(C6453HISPj7KHQ7 hISPj7KHQ7, View view) {
        C8255OooO0o0.OooOOO0(view, "it");
        if (hISPj7KHQ7.mBottomSheetDialog == null && hISPj7KHQ7.mAdapter != null) {
            Context context2 = hISPj7KHQ7.context;
            CursorAdapter cursorAdapter = hISPj7KHQ7.mAdapter;
            C8255OooO0o0.OooOO0(cursorAdapter);
            hISPj7KHQ7.mBottomSheetDialog = new C6448HISPj7KHQ7(context2, cursorAdapter, new C4056HISPj7KHQ7(hISPj7KHQ7, 5));
        }
        C6448HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7.mBottomSheetDialog;
        if (hISPj7KHQ72 != null) {
            hISPj7KHQ72.show();
        }
        return Unit.INSTANCE;
    }

    public static Unit Wja3o2vx62(C6453HISPj7KHQ7 hISPj7KHQ7, int i, long j) {
        Context context2;
        TextView textView = hISPj7KHQ7.mSelected;
        if (textView == null || (context2 = textView.getContext()) == null) {
            context2 = hISPj7KHQ7.context;
        }
        hISPj7KHQ7.eyd3OXAZgV(i, context2);
        AdapterView.OnItemSelectedListener onItemSelectedListener = hISPj7KHQ7.mOnItemSelectedListener;
        if (onItemSelectedListener != null) {
            onItemSelectedListener.onItemSelected((AdapterView) null, (View) null, i, j);
        }
        return Unit.INSTANCE;
    }

    public final void BsUTWEAMAI(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.mOnItemSelectedListener = onItemSelectedListener;
    }

    public final void DxDJysLV5r(CursorAdapter cursorAdapter) {
        C8255OooO0o0.OooOOO0(cursorAdapter, ne.E1);
        this.mAdapter = cursorAdapter;
    }

    public final void R7N8DF4OVS(TextView textView) {
        this.mSelected = textView;
        textView.setVisibility(4);
        TextView textView2 = this.mSelected;
        if (textView2 != null) {
            HISPj7KHQ7.eyd3OXAZgV(textView2, new eyd3OXAZgV(this, 10));
        }
    }

    public final void eyd3OXAZgV(int i, Context context2) {
        Album album;
        ViewPropertyAnimator animate;
        ViewPropertyAnimator alpha;
        ViewPropertyAnimator duration;
        C6448HISPj7KHQ7 hISPj7KHQ7 = this.mBottomSheetDialog;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.dismiss();
        }
        CursorAdapter cursorAdapter = this.mAdapter;
        String str = null;
        Cursor cursor = cursorAdapter != null ? cursorAdapter.getCursor() : null;
        if (cursor != null) {
            cursor.moveToPosition(i);
        }
        if (cursor != null) {
            Album.Companion.getClass();
            album = C6433HISPj7KHQ7.HISPj7KHQ7(cursor);
        } else {
            album = null;
        }
        if (album != null) {
            str = album.getDisplayName(context2);
        }
        TextView textView = this.mSelected;
        if (textView == null || textView.getVisibility() != 0) {
            TextView textView2 = this.mSelected;
            if (textView2 != null) {
                textView2.setAlpha(0.0f);
            }
            TextView textView3 = this.mSelected;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = this.mSelected;
            if (textView4 != null) {
                textView4.setText(str);
            }
            TextView textView5 = this.mSelected;
            if (textView5 != null && (animate = textView5.animate()) != null && (alpha = animate.alpha(1.0f)) != null && (duration = alpha.setDuration((long) context2.getResources().getInteger(17694722))) != null) {
                duration.start();
                return;
            }
            return;
        }
        TextView textView6 = this.mSelected;
        if (textView6 != null) {
            textView6.setText(str);
        }
    }
}
