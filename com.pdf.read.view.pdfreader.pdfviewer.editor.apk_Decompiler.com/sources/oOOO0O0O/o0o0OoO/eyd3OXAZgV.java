package oOOO0O0O.o0O0ooO;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Looper;
import androidx.core.os.OperationCanceledException;
import oOOO0O0O.o000OoOO.C1464eyd3OXAZgV;

public abstract class eyd3OXAZgV extends Wja3o2vx62 {
    public C1464eyd3OXAZgV OooO;
    public final DxDJysLV5r OooO0O0 = new DxDJysLV5r(this);
    public final Uri OooO0OO;
    public final String[] OooO0Oo;
    public final String[] OooO0o;
    public final String OooO0o0;
    public final String OooO0oO;
    public Cursor OooO0oo;

    public eyd3OXAZgV(Context context, Uri uri, String[] strArr, String str, String[] strArr2) {
        super(context);
        this.OooO0OO = uri;
        this.OooO0Oo = strArr;
        this.OooO0o0 = str;
        this.OooO0o = strArr2;
        this.OooO0oO = "datetaken DESC";
    }

    public final void BsUTWEAMAI(Cursor cursor) {
        oOOO0O0O.o00O0000.eyd3OXAZgV eyd3oxazgv;
        if (!this.R7N8DF4OVS) {
            Cursor cursor2 = this.OooO0oo;
            this.OooO0oo = cursor;
            if (this.DxDJysLV5r && (eyd3oxazgv = this.Wja3o2vx62) != null) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    eyd3oxazgv.setValue(cursor);
                } else {
                    eyd3oxazgv.postValue(cursor);
                }
            }
            if (cursor2 != null && cursor2 != cursor && !cursor2.isClosed()) {
                cursor2.close();
            }
        } else if (cursor != null) {
            cursor.close();
        }
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [oOOO0O0O.o000OoOO.eyd3OXAZgV, java.lang.Object] */
    public Cursor R7N8DF4OVS() {
        Cursor query;
        synchronized (this) {
            if (this.OooO00o == null) {
                this.OooO = new Object();
            } else {
                throw new OperationCanceledException();
            }
        }
        try {
            ContentResolver contentResolver = this.eyd3OXAZgV.getContentResolver();
            Uri uri = this.OooO0OO;
            String[] strArr = this.OooO0Oo;
            String str = this.OooO0o0;
            String[] strArr2 = this.OooO0o;
            String str2 = this.OooO0oO;
            C1464eyd3OXAZgV eyd3oxazgv = this.OooO;
            query = contentResolver.query(uri, strArr, str, strArr2, str2, eyd3oxazgv != null ? (CancellationSignal) eyd3oxazgv.Wja3o2vx62() : null);
            if (query != null) {
                query.getCount();
                query.registerContentObserver(this.OooO0O0);
            }
            synchronized (this) {
                this.OooO = null;
            }
            return query;
        } catch (Exception e) {
            if (e instanceof android.os.OperationCanceledException) {
                throw new OperationCanceledException();
            }
            throw e;
        } catch (RuntimeException e2) {
            query.close();
            throw e2;
        } catch (Throwable th) {
            synchronized (this) {
                this.OooO = null;
                throw th;
            }
        }
    }
}
