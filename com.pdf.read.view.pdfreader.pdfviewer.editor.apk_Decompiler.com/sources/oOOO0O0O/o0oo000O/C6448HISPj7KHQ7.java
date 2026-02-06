package oOOO0O0O.o0oo000O;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CursorAdapter;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00o000o.C2695HISPj7KHQ7;
import oOOO0O0O.o0OOOo0o.C4056HISPj7KHQ7;
import oOOO0O0O.o0oOoOoO.C6403SJowARcXwM;
import oOOO0O0O.o0oo0000.SJowARcXwM;
import oOOO0O0O.o0oooo0O.C7134Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oo000O.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6448HISPj7KHQ7 extends C7134Wja3o2vx62 {
    @Nullable
    private SJowARcXwM albumsAdapter;
    @NotNull
    private final CursorAdapter cursorAdapter;
    @NotNull
    private final Function2<Integer, Long, Unit> onAlbumSelected;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6448HISPj7KHQ7(Context context, CursorAdapter cursorAdapter2, C4056HISPj7KHQ7 hISPj7KHQ7) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(cursorAdapter2, "cursorAdapter");
        this.cursorAdapter = cursorAdapter2;
        this.onAlbumSelected = hISPj7KHQ7;
    }

    public static Unit OooO0oo(C6448HISPj7KHQ7 hISPj7KHQ7, int i, long j) {
        hISPj7KHQ7.onAlbumSelected.invoke(Integer.valueOf(i), Long.valueOf(j));
        hISPj7KHQ7.dismiss();
        return Unit.INSTANCE;
    }

    public final C2695HISPj7KHQ7 OooO0o0() {
        View inflate = getLayoutInflater().inflate(R.layout.bottom_sheet_albums, (ViewGroup) null, false);
        int i = R.id.conFolderRecyclerView;
        if (((ConstraintLayout) HISPj7KHQ7.OooOO0o(R.id.conFolderRecyclerView, inflate)) != null) {
            i = R.id.folderRecyclerView;
            RecyclerView recyclerView = (RecyclerView) HISPj7KHQ7.OooOO0o(R.id.folderRecyclerView, inflate);
            if (recyclerView != null) {
                i = R.id.imgDialogLine;
                if (((AppCompatImageView) HISPj7KHQ7.OooOO0o(R.id.imgDialogLine, inflate)) != null) {
                    return new C6403SJowARcXwM((ConstraintLayout) inflate, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i)));
    }

    public final void onCreate(Bundle bundle) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        super.onCreate(bundle);
        C6403SJowARcXwM sJowARcXwM = (C6403SJowARcXwM) OooO0o();
        if (!(sJowARcXwM == null || (recyclerView2 = sJowARcXwM.HISPj7KHQ7) == null)) {
            getContext();
            recyclerView2.setLayoutManager(new LinearLayoutManager());
        }
        Context context = getContext();
        C8255OooO0o0.OooOO0o(context, "getContext(...)");
        this.albumsAdapter = new SJowARcXwM(context, this.cursorAdapter, new C4056HISPj7KHQ7(this, 4));
        C6403SJowARcXwM sJowARcXwM2 = (C6403SJowARcXwM) OooO0o();
        if (sJowARcXwM2 != null && (recyclerView = sJowARcXwM2.HISPj7KHQ7) != null) {
            recyclerView.setAdapter(this.albumsAdapter);
        }
    }

    public final void onStart() {
        super.onStart();
        int i = (int) (((double) getContext().getResources().getDisplayMetrics().heightPixels) * 0.7d);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, i);
        }
    }
}
