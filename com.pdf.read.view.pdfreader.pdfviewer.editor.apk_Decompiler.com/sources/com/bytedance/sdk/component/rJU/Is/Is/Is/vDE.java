package com.bytedance.sdk.component.rJU.Is.Is.Is;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.sdk.component.rJU.Is.Da;
import java.util.List;
import org.json.JSONObject;

class vDE {
    private C0057vDE Is;
    private Context vDE;

    public class Is extends AbstractCursor {
        private Is() {
        }

        public String[] getColumnNames() {
            return new String[0];
        }

        public int getCount() {
            return 0;
        }

        public double getDouble(int i) {
            return 0.0d;
        }

        public float getFloat(int i) {
            return 0.0f;
        }

        public int getInt(int i) {
            return 0;
        }

        public long getLong(int i) {
            return 0;
        }

        public short getShort(int i) {
            return 0;
        }

        public String getString(int i) {
            return null;
        }

        public boolean isNull(int i) {
            return true;
        }
    }

    public vDE(Context context) {
        try {
            this.vDE = context.getApplicationContext();
            if (this.Is == null) {
                this.Is = new C0057vDE();
            }
        } catch (Throwable unused) {
        }
    }

    public C0057vDE Is() {
        return this.Is;
    }

    /* renamed from: com.bytedance.sdk.component.rJU.Is.Is.Is.vDE$vDE  reason: collision with other inner class name */
    public class C0057vDE {
        private volatile SQLiteDatabase vDE = null;

        public C0057vDE() {
        }

        private void Is() {
            try {
                if (this.vDE != null) {
                    if (this.vDE.isOpen()) {
                        return;
                    }
                }
                synchronized (this) {
                    if (this.vDE != null) {
                        if (!this.vDE.isOpen()) {
                        }
                    }
                    this.vDE = Da.bTR().EM().Is(Da.bTR().rJU());
                    this.vDE.setLockingEnabled(false);
                }
            } catch (Throwable th) {
                if (vDE()) {
                    throw th;
                }
            }
        }

        private boolean vDE() {
            SQLiteDatabase sQLiteDatabase = this.vDE;
            return sQLiteDatabase != null && sQLiteDatabase.inTransaction();
        }

        public void Is(String str) throws SQLException {
            try {
                Is();
                this.vDE.execSQL(str);
            } catch (Throwable th) {
                if (vDE()) {
                    throw th;
                }
            }
        }

        public Cursor Is(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            try {
                Is();
                return this.vDE.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                Is is = new Is();
                if (!vDE()) {
                    return is;
                }
                throw th;
            }
        }

        public int Is(String str, ContentValues contentValues, String str2, String[] strArr) {
            try {
                Is();
                return this.vDE.update(str, contentValues, str2, strArr);
            } catch (Exception e) {
                if (!vDE()) {
                    return 0;
                }
                throw e;
            }
        }

        public long Is(String str, String str2, ContentValues contentValues) {
            try {
                Is();
                return this.vDE.insert(str, str2, contentValues);
            } catch (Exception e) {
                if (!vDE()) {
                    return -1;
                }
                throw e;
            }
        }

        public synchronized void Is(String str, String str2, List<com.bytedance.sdk.component.rJU.Is.EM.Is> list) {
            JSONObject bTR;
            try {
                Is();
                this.vDE.beginTransaction();
                ContentValues contentValues = new ContentValues();
                for (int i = 0; i < list.size(); i++) {
                    com.bytedance.sdk.component.rJU.Is.EM.Is is = list.get(i);
                    if (!(is == null || (bTR = is.bTR()) == null)) {
                        contentValues.put("id", is.Eq());
                        String vDE2 = Da.bTR().YWK().vDE(bTR.toString());
                        if (!TextUtils.isEmpty(vDE2)) {
                            contentValues.put("value", vDE2);
                            contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
                            contentValues.put("retry", 0);
                            contentValues.put("encrypt", 1);
                            if (com.bytedance.sdk.component.rJU.Is.Eq.Is.EM() && is.nO() > 0) {
                                if (is.EM() != 0) {
                                    if (is.EM() == 3) {
                                    }
                                }
                                contentValues.put("channel", Integer.valueOf(is.nO()));
                            }
                            this.vDE.insert(str, str2, contentValues);
                        }
                        contentValues.clear();
                    }
                }
                this.vDE.setTransactionSuccessful();
                list.size();
                if (this.vDE != null) {
                    this.vDE.endTransaction();
                }
            } catch (Exception e) {
                list.size();
                if (!vDE()) {
                    if (this.vDE != null) {
                        this.vDE.endTransaction();
                        return;
                    }
                    return;
                }
                throw e;
            } catch (Throwable th) {
                if (this.vDE != null) {
                    this.vDE.endTransaction();
                }
                throw th;
            }
        }

        public int Is(String str, String str2, String[] strArr) {
            try {
                Is();
                return this.vDE.delete(str, str2, strArr);
            } catch (Exception e) {
                if (!vDE()) {
                    return 0;
                }
                throw e;
            }
        }
    }
}
