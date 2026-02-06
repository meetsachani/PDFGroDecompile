package oOOO0O0O.o0oo0000;

import android.content.Context;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.C0372OooOO0o;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.grow.pdfpro.photopick.internal.entity.Album;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0oOoOoO.C6397OooO0OO;
import oOOO0O0O.o0oOooo0.C6433HISPj7KHQ7;
import oOOO0O0O.o0oOooo0.C6435eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class cWbN6pumKk extends C0372OooOO0o {
    public final /* synthetic */ SJowARcXwM Wja3o2vx62;
    @NotNull
    private final C6397OooO0OO binding;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public cWbN6pumKk(SJowARcXwM sJowARcXwM, C6397OooO0OO oooO0OO) {
        super(oooO0OO.HISPj7KHQ7());
        this.Wja3o2vx62 = sJowARcXwM;
        this.binding = oooO0OO;
    }

    public final void HISPj7KHQ7(int i) {
        C6397OooO0OO oooO0OO = this.binding;
        SJowARcXwM sJowARcXwM = this.Wja3o2vx62;
        Cursor cursor = sJowARcXwM.cursorAdapter.getCursor();
        cursor.moveToPosition(i);
        Album.Companion.getClass();
        Album HISPj7KHQ7 = C6433HISPj7KHQ7.HISPj7KHQ7(cursor);
        TextView textView = oooO0OO.DxDJysLV5r;
        Context context = this.itemView.getContext();
        C8255OooO0o0.OooOO0o(context, "getContext(...)");
        textView.setText(HISPj7KHQ7.getDisplayName(context));
        oooO0OO.eyd3OXAZgV.setText(String.valueOf(HISPj7KHQ7.getCount()));
        C4456OooO0O0 oooO0O0 = C6435eyd3OXAZgV.INSTANCE.DxDJysLV5r;
        Context HISPj7KHQ72 = sJowARcXwM.context;
        int dimensionPixelSize = sJowARcXwM.context.getResources().getDimensionPixelSize(R.dimen.media_grid_size);
        AppCompatImageView appCompatImageView = this.binding.Wja3o2vx62;
        C8255OooO0o0.OooOO0o(appCompatImageView, "imageAlbum");
        Uri coverUri = HISPj7KHQ7.getCoverUri();
        oooO0O0.getClass();
        C4456OooO0O0.OooOO0(HISPj7KHQ72, dimensionPixelSize, (Drawable) null, appCompatImageView, coverUri);
        View view = this.itemView;
        C8255OooO0o0.OooOO0o(view, "itemView");
        HISPj7KHQ7.eyd3OXAZgV(view, new C2516DxDJysLV5r(14, this, sJowARcXwM));
    }
}
