package oOOO0O0O.o0oo0000;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CursorAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.grow.pdfpro.photopick.internal.entity.Album;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.o0oOooo0.C6433HISPj7KHQ7;
import oOOO0O0O.o0oOooo0.C6435eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

public final class R7N8DF4OVS extends CursorAdapter {
    @Nullable
    private final Drawable mPlaceholder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public R7N8DF4OVS(Context context) {
        super(context, (Cursor) null, false);
        C8255OooO0o0.OooOOO0(context, "context");
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.album_thumbnail_placeholder});
        C8255OooO0o0.OooOO0o(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.mPlaceholder = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
    }

    public final void bindView(View view, Context context, Cursor cursor) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(cursor, "cursor");
        Album.Companion.getClass();
        Album HISPj7KHQ7 = C6433HISPj7KHQ7.HISPj7KHQ7(cursor);
        ((TextView) view.findViewById(R.id.album_name)).setText(HISPj7KHQ7.getDisplayName(context));
        ((TextView) view.findViewById(R.id.album_media_count)).setText(String.valueOf(HISPj7KHQ7.getCount()));
        C4456OooO0O0 oooO0O0 = C6435eyd3OXAZgV.INSTANCE.DxDJysLV5r;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.media_grid_size);
        Drawable drawable = this.mPlaceholder;
        View findViewById = view.findViewById(R.id.album_cover);
        C8255OooO0o0.OooOO0o(findViewById, "findViewById(...)");
        Uri coverUri = HISPj7KHQ7.getCoverUri();
        oooO0O0.getClass();
        C4456OooO0O0.OooOO0(context, dimensionPixelSize, drawable, (ImageView) findViewById, coverUri);
    }

    public final View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(cursor, "cursor");
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(context).inflate(R.layout.album_list_item, viewGroup, false);
        C8255OooO0o0.OooOO0o(inflate, "inflate(...)");
        return inflate;
    }
}
