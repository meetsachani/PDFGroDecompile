package oOOO0O0O.o0oo0000;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CursorAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o0OOOo0o.C4056HISPj7KHQ7;
import oOOO0O0O.o0oOoOoO.C6397OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class SJowARcXwM extends OooO0OO {
    /* access modifiers changed from: private */
    @NotNull
    public final Context context;
    /* access modifiers changed from: private */
    @NotNull
    public final CursorAdapter cursorAdapter;
    /* access modifiers changed from: private */
    @NotNull
    public final Function2<Integer, Long, Unit> onItemClick;

    public SJowARcXwM(Context context2, CursorAdapter cursorAdapter2, C4056HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(cursorAdapter2, "cursorAdapter");
        this.context = context2;
        this.cursorAdapter = cursorAdapter2;
        this.onItemClick = hISPj7KHQ7;
    }

    public final int getItemCount() {
        return this.cursorAdapter.getCount();
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) oooOO0o;
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "holder");
        cwbn6pumkk.HISPj7KHQ7(i);
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.image_album, viewGroup, false);
        int i2 = R.id.border;
        View OooOO0o = HISPj7KHQ7.OooOO0o(R.id.border, inflate);
        if (OooOO0o != null) {
            i2 = R.id.chevronIcon;
            if (((ImageView) HISPj7KHQ7.OooOO0o(R.id.chevronIcon, inflate)) != null) {
                i2 = R.id.image_album;
                AppCompatImageView appCompatImageView = (AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.image_album, inflate);
                if (appCompatImageView != null) {
                    i2 = R.id.image_album_container;
                    if (((CardView) HISPj7KHQ7.OooOO0o(R.id.image_album_container, inflate)) != null) {
                        i2 = R.id.text_album_count;
                        TextView textView = (TextView) HISPj7KHQ7.OooOO0o(R.id.text_album_count, inflate);
                        if (textView != null) {
                            i2 = R.id.text_album_name;
                            TextView textView2 = (TextView) HISPj7KHQ7.OooOO0o(R.id.text_album_name, inflate);
                            if (textView2 != null) {
                                return new cWbN6pumKk(this, new C6397OooO0OO((ConstraintLayout) inflate, OooOO0o, appCompatImageView, textView, textView2));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i2)));
    }
}
