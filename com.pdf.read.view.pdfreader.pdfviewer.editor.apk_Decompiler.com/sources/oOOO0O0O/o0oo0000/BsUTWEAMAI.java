package oOOO0O0O.o0oo0000;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.C0369OooO0o0;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.grow.commondata.utils.HISPj7KHQ7;
import com.grow.pdfpro.photopick.internal.entity.Item;
import com.grow.pdfpro.photopick.internal.ui.widget.MediaGrid;
import com.grow.pdfpro.photopick.ui.MatisseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOOo0o.C4056HISPj7KHQ7;
import oOOO0O0O.o0oOooo0.C6432DxDJysLV5r;
import oOOO0O0O.o0oOooo0.C6434Wja3o2vx62;
import oOOO0O0O.o0oOooo0.C6435eyd3OXAZgV;
import oOOO0O0O.o0oOoooO.C6436BsUTWEAMAI;
import oOOO0O0O.o0oo00O0.C6452DxDJysLV5r;
import oOOO0O0O.o0oo00O0.C6455eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BsUTWEAMAI extends OooO0O0 implements C6455eyd3OXAZgV {
    private static final int VIEW_TYPE_CAPTURE = 1;
    private static final int VIEW_TYPE_MEDIA = 2;
    @Nullable
    private Wja3o2vx62 checkStateListener;
    @NotNull
    private final Context context;
    private int imageResize;
    @NotNull
    private final Function2<Item, Integer, Unit> onMediaClickListener;
    @Nullable
    private final Drawable placeholder;
    @NotNull
    private final RecyclerView recyclerView;
    @NotNull
    private final C6436BsUTWEAMAI selectedCollection;
    private final C6432DxDJysLV5r selectionSpec = C6435eyd3OXAZgV.INSTANCE;

    public BsUTWEAMAI(Context context2, C6436BsUTWEAMAI bsUTWEAMAI, RecyclerView recyclerView2, C4056HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "selectedCollection");
        this.context = context2;
        this.selectedCollection = bsUTWEAMAI;
        this.recyclerView = recyclerView2;
        this.onMediaClickListener = hISPj7KHQ7;
        TypedArray obtainStyledAttributes = context2.getTheme().obtainStyledAttributes(new int[]{R.attr.item_placeholder});
        C8255OooO0o0.OooOO0o(obtainStyledAttributes, "obtainStyledAttributes(...)");
        this.placeholder = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
    }

    public final void BsUTWEAMAI(int i) {
        notifyItemChanged(i);
        Wja3o2vx62 wja3o2vx62 = this.checkStateListener;
        if (wja3o2vx62 != null) {
            ((MatisseActivity) wja3o2vx62).OooOOOO();
        }
    }

    public final boolean DxDJysLV5r(Context context2, Item item) {
        String HISPj7KHQ7;
        if (context2 == null) {
            Log.e("AlbumMediaAdapter", "Context is null in assertAddSelection");
            return false;
        }
        C6434Wja3o2vx62 OyIbF7L6XB = this.selectedCollection.OyIbF7L6XB(item);
        if (!(OyIbF7L6XB == null || (HISPj7KHQ7 = OyIbF7L6XB.mMessage) == null)) {
            Toast.makeText(context2, HISPj7KHQ7, 0).show();
        }
        return OyIbF7L6XB == null;
    }

    public final void OooO00o(Item item, C0372OooOO0o oooOO0o, AppCompatImageView appCompatImageView) {
        if (this.selectionSpec.HISPj7KHQ7) {
            if (this.selectedCollection.BsUTWEAMAI(item) != Integer.MIN_VALUE) {
                this.selectedCollection.OooO0o(item);
                appCompatImageView.setBackground(C3607eyd3OXAZgV.OooOo0O(R.drawable.bg_preview_split_foreground_unselected, this.context));
                BsUTWEAMAI(oooOO0o.getBindingAdapterPosition());
            } else if (DxDJysLV5r(oooOO0o.itemView.getContext(), item)) {
                this.selectedCollection.HISPj7KHQ7(item);
                appCompatImageView.setBackground(C3607eyd3OXAZgV.OooOo0O(2131231111, this.context));
                BsUTWEAMAI(oooOO0o.getBindingAdapterPosition());
            }
        } else if (this.selectedCollection.OooO00o(item)) {
            this.selectedCollection.OooO0o(item);
            appCompatImageView.setBackground(C3607eyd3OXAZgV.OooOo0O(R.drawable.bg_preview_split_foreground_unselected, this.context));
            BsUTWEAMAI(oooOO0o.getBindingAdapterPosition());
        } else if (DxDJysLV5r(oooOO0o.itemView.getContext(), item)) {
            this.selectedCollection.HISPj7KHQ7(item);
            appCompatImageView.setBackground(C3607eyd3OXAZgV.OooOo0O(2131231111, this.context));
            BsUTWEAMAI(oooOO0o.getBindingAdapterPosition());
        }
    }

    public final void OyIbF7L6XB(Item item, MediaGrid mediaGrid) {
        if (this.selectionSpec.HISPj7KHQ7) {
            int BsUTWEAMAI = this.selectedCollection.BsUTWEAMAI(item);
            if (BsUTWEAMAI > 0) {
                mediaGrid.setCheckEnabled(true);
                mediaGrid.setCheckedNum(BsUTWEAMAI);
            } else if (this.selectedCollection.OooO0O0()) {
                mediaGrid.setCheckEnabled(false);
                mediaGrid.setCheckedNum(Integer.MIN_VALUE);
            } else {
                mediaGrid.setCheckEnabled(true);
                mediaGrid.setCheckedNum(BsUTWEAMAI);
            }
        } else if (this.selectedCollection.OooO00o(item)) {
            mediaGrid.setCheckEnabled(true);
            mediaGrid.setChecked(true);
        } else if (this.selectedCollection.OooO0O0()) {
            mediaGrid.setCheckEnabled(false);
            mediaGrid.setChecked(false);
        } else {
            mediaGrid.setCheckEnabled(true);
            mediaGrid.setChecked(false);
        }
    }

    public final void R7N8DF4OVS(Item item, C0372OooOO0o oooOO0o, AppCompatImageView appCompatImageView) {
        C8255OooO0o0.OooOOO0(item, "item");
        C8255OooO0o0.OooOOO0(oooOO0o, "holder");
        C8255OooO0o0.OooOOO0(appCompatImageView, "pdfSelectForeground");
        if (!this.selectionSpec.OyIbF7L6XB) {
            OooO00o(item, oooOO0o, appCompatImageView);
            cWbN6pumKk();
            return;
        }
        this.onMediaClickListener.invoke(item, Integer.valueOf(oooOO0o.getBindingAdapterPosition()));
    }

    public final void SJowARcXwM(Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.checkStateListener = wja3o2vx62;
    }

    public final void Wja3o2vx62(C0372OooOO0o oooOO0o, Cursor cursor) {
        Drawable.ConstantState constantState;
        Drawable newDrawable;
        Drawable mutate;
        C8255OooO0o0.OooOOO0(oooOO0o, "holder");
        C8255OooO0o0.OooOOO0(cursor, "cursor");
        int i = 0;
        if (oooOO0o instanceof HISPj7KHQ7) {
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) oooOO0o;
            Drawable[] compoundDrawables = hISPj7KHQ7.HISPj7KHQ7().getCompoundDrawables();
            C8255OooO0o0.OooOO0o(compoundDrawables, "getCompoundDrawables(...)");
            TypedArray obtainStyledAttributes = oooOO0o.itemView.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.capture_textColor});
            C8255OooO0o0.OooOO0o(obtainStyledAttributes, "obtainStyledAttributes(...)");
            int color = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
            int length = compoundDrawables.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                Drawable drawable = compoundDrawables[i2];
                int i4 = i3 + 1;
                if (!(drawable == null || (constantState = drawable.getConstantState()) == null || (newDrawable = constantState.newDrawable()) == null || (mutate = newDrawable.mutate()) == null)) {
                    mutate.setColorFilter(color, PorterDuff.Mode.SRC_IN);
                    mutate.setBounds(drawable.getBounds());
                    compoundDrawables[i3] = mutate;
                }
                i2++;
                i3 = i4;
            }
            hISPj7KHQ7.HISPj7KHQ7().setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
        } else if (oooOO0o instanceof eyd3OXAZgV) {
            Item valueOf = Item.valueOf(cursor);
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) oooOO0o;
            MediaGrid HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7();
            Context context2 = eyd3oxazgv.HISPj7KHQ7().getContext();
            C8255OooO0o0.OooOO0o(context2, "getContext(...)");
            if (this.imageResize == 0) {
                C0369OooO0o0 layoutManager = this.recyclerView.getLayoutManager();
                int i5 = layoutManager instanceof GridLayoutManager ? ((GridLayoutManager) layoutManager).Wja3o2vx62 : 0;
                int dimensionPixelSize = (context2.getResources().getDisplayMetrics().widthPixels - ((i5 - 1) * context2.getResources().getDimensionPixelSize(R.dimen.media_grid_spacing))) / i5;
                this.imageResize = dimensionPixelSize;
                this.imageResize = (int) (((float) dimensionPixelSize) * this.selectionSpec.OooO0Oo);
            }
            int i6 = this.imageResize;
            Drawable drawable2 = this.placeholder;
            boolean z = this.selectionSpec.HISPj7KHQ7;
            C0369OooO0o0 layoutManager2 = this.recyclerView.getLayoutManager();
            if (layoutManager2 instanceof GridLayoutManager) {
                i = ((GridLayoutManager) layoutManager2).Wja3o2vx62;
            }
            HISPj7KHQ7.BsUTWEAMAI(new C6452DxDJysLV5r(i6, drawable2, z, oooOO0o, i));
            MediaGrid HISPj7KHQ72 = eyd3oxazgv.HISPj7KHQ7();
            C8255OooO0o0.OooOO0(valueOf);
            HISPj7KHQ72.DxDJysLV5r(valueOf);
            eyd3oxazgv.HISPj7KHQ7().setOnMediaGridClickListener(this);
            OyIbF7L6XB(valueOf, eyd3oxazgv.HISPj7KHQ7());
            AppCompatImageView appCompatImageView = (AppCompatImageView) eyd3oxazgv.HISPj7KHQ7().findViewById(R.id.pdfSelectForeground);
            if (this.selectedCollection.OooO00o(valueOf)) {
                appCompatImageView.setBackgroundDrawable(C3607eyd3OXAZgV.OooOo0O(2131231111, this.context));
            } else {
                appCompatImageView.setBackgroundDrawable(C3607eyd3OXAZgV.OooOo0O(R.drawable.bg_preview_split_foreground_unselected, this.context));
            }
        }
    }

    public final void cWbN6pumKk() {
        C0369OooO0o0 layoutManager = this.recyclerView.getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager != null) {
            int findFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
            int findLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
            Cursor HISPj7KHQ7 = HISPj7KHQ7();
            if (HISPj7KHQ7 != null && findFirstVisibleItemPosition != -1 && findLastVisibleItemPosition != -1 && findFirstVisibleItemPosition <= findLastVisibleItemPosition) {
                while (true) {
                    C0372OooOO0o findViewHolderForAdapterPosition = this.recyclerView.findViewHolderForAdapterPosition(findFirstVisibleItemPosition);
                    if ((findViewHolderForAdapterPosition instanceof eyd3OXAZgV) && HISPj7KHQ7.moveToPosition(findFirstVisibleItemPosition)) {
                        Item valueOf = Item.valueOf(HISPj7KHQ7);
                        C8255OooO0o0.OooOO0o(valueOf, "valueOf(...)");
                        OyIbF7L6XB(valueOf, ((eyd3OXAZgV) findViewHolderForAdapterPosition).HISPj7KHQ7());
                    }
                    if (findFirstVisibleItemPosition != findLastVisibleItemPosition) {
                        findFirstVisibleItemPosition++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        if (i == 1) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.photo_capture_item, viewGroup, false);
            C8255OooO0o0.OooOO0(inflate);
            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(inflate);
            View view = hISPj7KHQ7.itemView;
            C8255OooO0o0.OooOO0o(view, "itemView");
            HISPj7KHQ7.eyd3OXAZgV(view, new oOOO0O0O.o.HISPj7KHQ7(20));
            return hISPj7KHQ7;
        } else if (i != 2) {
            View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.media_grid_item, viewGroup, false);
            C8255OooO0o0.OooOO0(inflate2);
            return new eyd3OXAZgV(inflate2);
        } else {
            View inflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.media_grid_item, viewGroup, false);
            C8255OooO0o0.OooOO0(inflate3);
            return new eyd3OXAZgV(inflate3);
        }
    }
}
