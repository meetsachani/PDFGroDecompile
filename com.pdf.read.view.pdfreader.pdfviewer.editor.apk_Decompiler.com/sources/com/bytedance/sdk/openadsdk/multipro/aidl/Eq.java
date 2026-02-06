package com.bytedance.sdk.openadsdk.multipro.aidl;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Eq implements Cursor {
    int Eq = 0;
    Map<String, List<String>> Is;
    String[] vDE;

    public Eq(Map<String, List<String>> map) {
        if (map == null || map.keySet() == null) {
            this.Is = new HashMap();
            return;
        }
        this.Is = map;
        try {
            this.vDE = (String[]) map.keySet().toArray(new String[map.keySet().size()]);
        } catch (Exception unused) {
        }
    }

    public void close() {
    }

    public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
    }

    public void deactivate() {
    }

    public byte[] getBlob(int i) {
        return new byte[0];
    }

    public int getColumnCount() {
        String[] strArr = this.vDE;
        if (strArr != null) {
            return strArr.length;
        }
        return 0;
    }

    public int getColumnIndex(String str) {
        String[] strArr = this.vDE;
        if (strArr == null || strArr.length == 0) {
            return -1;
        }
        int i = 0;
        while (true) {
            String[] strArr2 = this.vDE;
            if (i >= strArr2.length) {
                return 0;
            }
            if (str.equals(strArr2[i])) {
                return i;
            }
            i++;
        }
    }

    public int getColumnIndexOrThrow(String str) throws IllegalArgumentException {
        return 0;
    }

    public String getColumnName(int i) {
        if (i < 0) {
            return "";
        }
        String[] strArr = this.vDE;
        return i < strArr.length ? strArr[i] : "";
    }

    public String[] getColumnNames() {
        return this.vDE;
    }

    public int getCount() {
        try {
            String[] strArr = this.vDE;
            if (strArr == null) {
                return 0;
            }
            if (strArr.length == 0) {
                return 0;
            }
            return this.Is.get(strArr[0]).size();
        } catch (Exception unused) {
            return 0;
        }
    }

    public double getDouble(int i) {
        try {
            return Double.parseDouble(getString(i));
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public Bundle getExtras() {
        return null;
    }

    public float getFloat(int i) {
        try {
            return Float.parseFloat(getString(i));
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    public int getInt(int i) {
        try {
            return Integer.parseInt(getString(i));
        } catch (Exception unused) {
            return 0;
        }
    }

    public long getLong(int i) {
        try {
            return Long.parseLong(getString(i));
        } catch (Exception unused) {
            return 0;
        }
    }

    public Uri getNotificationUri() {
        return null;
    }

    public int getPosition() {
        return this.Eq;
    }

    public short getShort(int i) {
        try {
            return Short.parseShort(getString(i));
        } catch (Exception unused) {
            return 0;
        }
    }

    public String getString(int i) {
        return (i < 0 || i >= getColumnCount()) ? "" : (String) this.Is.get(this.vDE[i]).get(getPosition());
    }

    public int getType(int i) {
        return 0;
    }

    public boolean getWantsAllOnMoveCalls() {
        return false;
    }

    public boolean isAfterLast() {
        return false;
    }

    public boolean isBeforeFirst() {
        return false;
    }

    public boolean isClosed() {
        return false;
    }

    public boolean isFirst() {
        return this.Eq == 0;
    }

    public boolean isLast() {
        return this.Eq == getCount() - 1;
    }

    public boolean isNull(int i) {
        return getString(i) == null;
    }

    public boolean move(int i) {
        if (this.Eq + i >= getCount()) {
            return false;
        }
        this.Eq += i;
        return true;
    }

    public boolean moveToFirst() {
        if (getCount() <= 0) {
            return false;
        }
        this.Eq = 0;
        return true;
    }

    public boolean moveToLast() {
        if (getCount() <= 0) {
            return false;
        }
        this.Eq = this.Is.get(this.vDE[0]).size() - 1;
        return true;
    }

    public boolean moveToNext() {
        if (this.Eq + 1 >= getCount()) {
            return false;
        }
        this.Eq++;
        return true;
    }

    public boolean moveToPosition(int i) {
        if (i >= getCount()) {
            return false;
        }
        this.Eq = i;
        return true;
    }

    public boolean moveToPrevious() {
        int i = this.Eq;
        if (i - 1 < 0) {
            return false;
        }
        this.Eq = i - 1;
        return true;
    }

    public void registerContentObserver(ContentObserver contentObserver) {
    }

    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
    }

    public boolean requery() {
        return false;
    }

    public Bundle respond(Bundle bundle) {
        return null;
    }

    public void setExtras(Bundle bundle) {
    }

    public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
    }

    public void unregisterContentObserver(ContentObserver contentObserver) {
    }

    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
    }
}
