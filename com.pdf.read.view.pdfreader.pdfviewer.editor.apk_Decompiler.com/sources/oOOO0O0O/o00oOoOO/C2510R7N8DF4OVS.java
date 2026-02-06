package oOOO0O0O.o00OoOOo;

import android.database.Cursor;
import com.facebook.appevents.UserDataStore;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOOo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C2510R7N8DF4OVS extends C2511SJowARcXwM {
    /* access modifiers changed from: private */
    public int[] bindingTypes = new int[0];
    /* access modifiers changed from: private */
    public byte[][] blobBindings = new byte[0][];
    private Cursor cursor;
    /* access modifiers changed from: private */
    public double[] doubleBindings = new double[0];
    /* access modifiers changed from: private */
    public long[] longBindings = new long[0];
    /* access modifiers changed from: private */
    public String[] stringBindings = new String[0];

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C2510R7N8DF4OVS(C2628Wja3o2vx62 wja3o2vx62, String str) {
        super(wja3o2vx62, str);
        C8255OooO0o0.OooOOO0(wja3o2vx62, UserDataStore.DATE_OF_BIRTH);
        C8255OooO0o0.OooOOO0(str, "sql");
    }

    public static void Oooo00O(Cursor cursor2, int i) {
        if (i < 0 || i >= cursor2.getColumnCount()) {
            Wja3o2vx62.OoooOo0(25, "column index out of range");
            throw null;
        }
    }

    public final String DxDJysLV5r(int i) {
        OooO0oo();
        Cursor cursor2 = this.cursor;
        if (cursor2 != null) {
            Oooo00O(cursor2, i);
            String string = cursor2.getString(i);
            C8255OooO0o0.OooOO0o(string, "getString(...)");
            return string;
        }
        Wja3o2vx62.OoooOo0(21, "no row");
        throw null;
    }

    public final boolean OooO0O0() {
        OooO0oo();
        Oooo000();
        Cursor cursor2 = this.cursor;
        if (cursor2 != null) {
            return cursor2.moveToNext();
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final void Oooo000() {
        if (this.cursor == null) {
            this.cursor = Wja3o2vx62().Oooo0O0(new eyd3OXAZgV(this, 24));
        }
    }

    public final void close() {
        if (!isClosed()) {
            OooO0oo();
            this.bindingTypes = new int[0];
            this.longBindings = new long[0];
            this.doubleBindings = new double[0];
            this.stringBindings = new String[0];
            this.blobBindings = new byte[0][];
            reset();
        }
        OyIbF7L6XB();
    }

    public final int getColumnCount() {
        OooO0oo();
        Oooo000();
        Cursor cursor2 = this.cursor;
        if (cursor2 != null) {
            return cursor2.getColumnCount();
        }
        return 0;
    }

    public final String getColumnName(int i) {
        OooO0oo();
        Oooo000();
        Cursor cursor2 = this.cursor;
        if (cursor2 != null) {
            Oooo00O(cursor2, i);
            String columnName = cursor2.getColumnName(i);
            C8255OooO0o0.OooOO0o(columnName, "getColumnName(...)");
            return columnName;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final long getLong(int i) {
        OooO0oo();
        Cursor cursor2 = this.cursor;
        if (cursor2 != null) {
            Oooo00O(cursor2, i);
            return cursor2.getLong(i);
        }
        Wja3o2vx62.OoooOo0(21, "no row");
        throw null;
    }

    public final boolean isNull(int i) {
        OooO0oo();
        Cursor cursor2 = this.cursor;
        if (cursor2 != null) {
            Oooo00O(cursor2, i);
            return cursor2.isNull(i);
        }
        Wja3o2vx62.OoooOo0(21, "no row");
        throw null;
    }

    public final void reset() {
        OooO0oo();
        Cursor cursor2 = this.cursor;
        if (cursor2 != null) {
            cursor2.close();
        }
        this.cursor = null;
    }
}
