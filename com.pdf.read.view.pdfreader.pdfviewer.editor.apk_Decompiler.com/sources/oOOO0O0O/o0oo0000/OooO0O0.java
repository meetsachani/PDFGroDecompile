package oOOO0O0O.o0oo0000;

import android.database.Cursor;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import com.grow.pdfpro.photopick.internal.entity.Item;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

public abstract class OooO0O0 extends OooO0OO {
    @Nullable
    private Cursor mCursor;
    private int mRowIDColumn = -1;

    public OooO0O0() {
        setHasStableIds(true);
        eyd3OXAZgV((Cursor) null);
    }

    public final Cursor HISPj7KHQ7() {
        return this.mCursor;
    }

    public abstract void Wja3o2vx62(C0372OooOO0o oooOO0o, Cursor cursor);

    public final void eyd3OXAZgV(Cursor cursor) {
        if (!C8255OooO0o0.OooO0o(cursor, this.mCursor)) {
            if (cursor != null) {
                this.mCursor = cursor;
                this.mRowIDColumn = cursor.getColumnIndexOrThrow("_id");
                notifyDataSetChanged();
                return;
            }
            notifyItemRangeRemoved(0, getItemCount());
            this.mCursor = null;
            this.mRowIDColumn = -1;
        }
    }

    public final int getItemCount() {
        Cursor cursor = this.mCursor;
        if (cursor == null || cursor.isClosed()) {
            return 0;
        }
        Cursor cursor2 = this.mCursor;
        C8255OooO0o0.OooOO0(cursor2);
        return cursor2.getCount();
    }

    public final long getItemId(int i) {
        Cursor cursor = this.mCursor;
        if (cursor == null || cursor.isClosed()) {
            throw new IllegalStateException("Cannot lookup item id when cursor is in invalid state.");
        }
        Cursor cursor2 = this.mCursor;
        C8255OooO0o0.OooOO0(cursor2);
        if (cursor2.moveToPosition(i)) {
            Cursor cursor3 = this.mCursor;
            C8255OooO0o0.OooOO0(cursor3);
            return cursor3.getLong(this.mRowIDColumn);
        }
        throw new IllegalStateException(OooOOO0.SJowARcXwM("Could not move cursor to position ", i, " when trying to get an item id"));
    }

    public final int getItemViewType(int i) {
        Cursor cursor = this.mCursor;
        C8255OooO0o0.OooOO0(cursor);
        if (cursor.moveToPosition(i)) {
            Cursor cursor2 = this.mCursor;
            C8255OooO0o0.OooOO0(cursor2);
            return Item.valueOf(cursor2).isCapture() ? 1 : 2;
        }
        throw new IllegalStateException(OooOOO0.SJowARcXwM("Could not move cursor to position ", i, " when trying to get item view type."));
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        C8255OooO0o0.OooOOO0(oooOO0o, "holder");
        Cursor cursor = this.mCursor;
        if (cursor == null || cursor.isClosed()) {
            throw new IllegalStateException("Cannot bind view holder when cursor is in invalid state.");
        }
        Cursor cursor2 = this.mCursor;
        C8255OooO0o0.OooOO0(cursor2);
        if (cursor2.moveToPosition(i)) {
            Cursor cursor3 = this.mCursor;
            C8255OooO0o0.OooOO0(cursor3);
            Wja3o2vx62(oooOO0o, cursor3);
            return;
        }
        throw new IllegalStateException(OooOOO0.SJowARcXwM("Could not move cursor to position ", i, " when trying to bind view holder"));
    }
}
