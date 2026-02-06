package oOOO0O0O.o00OoOo;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.net.Uri;
import android.os.Bundle;
import androidx.room.support.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00OoOo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C2527cWbN6pumKk implements Cursor {
    private final HISPj7KHQ7 autoCloser;
    private final Cursor delegate;

    public C2527cWbN6pumKk(Cursor cursor, HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(cursor, "delegate");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "autoCloser");
        this.delegate = cursor;
        this.autoCloser = hISPj7KHQ7;
    }

    public final void close() {
        this.delegate.close();
        this.autoCloser.DxDJysLV5r();
    }

    public final void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
        this.delegate.copyStringToBuffer(i, charArrayBuffer);
    }

    public final void deactivate() {
        this.delegate.deactivate();
    }

    public final byte[] getBlob(int i) {
        return this.delegate.getBlob(i);
    }

    public final int getColumnCount() {
        return this.delegate.getColumnCount();
    }

    public final int getColumnIndex(String str) {
        return this.delegate.getColumnIndex(str);
    }

    public final int getColumnIndexOrThrow(String str) {
        return this.delegate.getColumnIndexOrThrow(str);
    }

    public final String getColumnName(int i) {
        return this.delegate.getColumnName(i);
    }

    public final String[] getColumnNames() {
        return this.delegate.getColumnNames();
    }

    public final int getCount() {
        return this.delegate.getCount();
    }

    public final double getDouble(int i) {
        return this.delegate.getDouble(i);
    }

    public final Bundle getExtras() {
        return this.delegate.getExtras();
    }

    public final float getFloat(int i) {
        return this.delegate.getFloat(i);
    }

    public final int getInt(int i) {
        return this.delegate.getInt(i);
    }

    public final long getLong(int i) {
        return this.delegate.getLong(i);
    }

    public final Uri getNotificationUri() {
        return this.delegate.getNotificationUri();
    }

    public final int getPosition() {
        return this.delegate.getPosition();
    }

    public final short getShort(int i) {
        return this.delegate.getShort(i);
    }

    public final String getString(int i) {
        return this.delegate.getString(i);
    }

    public final int getType(int i) {
        return this.delegate.getType(i);
    }

    public final boolean getWantsAllOnMoveCalls() {
        return this.delegate.getWantsAllOnMoveCalls();
    }

    public final boolean isAfterLast() {
        return this.delegate.isAfterLast();
    }

    public final boolean isBeforeFirst() {
        return this.delegate.isBeforeFirst();
    }

    public final boolean isClosed() {
        return this.delegate.isClosed();
    }

    public final boolean isFirst() {
        return this.delegate.isFirst();
    }

    public final boolean isLast() {
        return this.delegate.isLast();
    }

    public final boolean isNull(int i) {
        return this.delegate.isNull(i);
    }

    public final boolean move(int i) {
        return this.delegate.move(i);
    }

    public final boolean moveToFirst() {
        return this.delegate.moveToFirst();
    }

    public final boolean moveToLast() {
        return this.delegate.moveToLast();
    }

    public final boolean moveToNext() {
        return this.delegate.moveToNext();
    }

    public final boolean moveToPosition(int i) {
        return this.delegate.moveToPosition(i);
    }

    public final boolean moveToPrevious() {
        return this.delegate.moveToPrevious();
    }

    public final void registerContentObserver(ContentObserver contentObserver) {
        this.delegate.registerContentObserver(contentObserver);
    }

    public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.delegate.registerDataSetObserver(dataSetObserver);
    }

    public final boolean requery() {
        return this.delegate.requery();
    }

    public final Bundle respond(Bundle bundle) {
        return this.delegate.respond(bundle);
    }

    public final void setExtras(Bundle bundle) {
        this.delegate.setExtras(bundle);
    }

    public final void setNotificationUri(ContentResolver contentResolver, Uri uri) {
        this.delegate.setNotificationUri(contentResolver, uri);
    }

    public final void unregisterContentObserver(ContentObserver contentObserver) {
        this.delegate.unregisterContentObserver(contentObserver);
    }

    public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.delegate.unregisterDataSetObserver(dataSetObserver);
    }
}
