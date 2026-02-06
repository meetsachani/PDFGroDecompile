package oOOO0O0O.o00Ooo0o;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;
import oOOO0O0O.o00OooO0.C2641eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00Ooo0o.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C2630eyd3OXAZgV {
    private static final String TAG = "SupportSQLite";
    public final int HISPj7KHQ7;

    public C2630eyd3OXAZgV(int i) {
        this.HISPj7KHQ7 = i;
    }

    public static void HISPj7KHQ7(String str) {
        if (!str.equalsIgnoreCase(":memory:")) {
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = C8255OooO0o0.OooOOo(str.charAt(!z ? i : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            if (str.subSequence(i, length + 1).toString().length() != 0) {
                Log.w(TAG, "deleting the database file: ".concat(str));
                try {
                    SQLiteDatabase.deleteDatabase(new File(str));
                } catch (Exception e) {
                    Log.w(TAG, "delete failed: ", e);
                }
            }
        }
    }

    public abstract void BsUTWEAMAI(C2641eyd3OXAZgV eyd3oxazgv);

    public abstract void DxDJysLV5r(C2641eyd3OXAZgV eyd3oxazgv, int i, int i2);

    public abstract void R7N8DF4OVS(C2641eyd3OXAZgV eyd3oxazgv, int i, int i2);

    public abstract void Wja3o2vx62(C2641eyd3OXAZgV eyd3oxazgv);

    public abstract void eyd3OXAZgV(C2641eyd3OXAZgV eyd3oxazgv);
}
