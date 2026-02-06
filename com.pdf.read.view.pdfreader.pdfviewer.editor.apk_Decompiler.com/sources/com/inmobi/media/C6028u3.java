package com.inmobi.media;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.facebook.appevents.UserDataStore;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.u3  reason: case insensitive filesystem */
public final class C6028u3 extends SQLiteOpenHelper {
    public static final /* synthetic */ int a = 0;

    public C6028u3(Context context) {
        super(context, "com.im_10.8.3.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        C8255OooO0o0.OooOOO0(sQLiteDatabase, UserDataStore.DATE_OF_BIRTH);
    }

    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        C8255OooO0o0.OooOOO0(sQLiteDatabase, UserDataStore.DATE_OF_BIRTH);
    }
}
