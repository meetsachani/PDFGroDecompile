package com.mbridge.msdk.foundation.download.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.GlobalComponent;
import com.mbridge.msdk.foundation.download.database.IDatabaseHelper;
import com.mbridge.msdk.foundation.download.utils.Objects;
import com.mbridge.msdk.foundation.tools.o0;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper implements IDatabaseHelper {
    /* access modifiers changed from: private */
    public volatile SQLiteDatabase database;
    /* access modifiers changed from: private */
    public final IDatabaseOpenHelper databaseOpenHelper;
    private final Handler handler;
    /* access modifiers changed from: private */
    public final String tableName = GlobalComponent.getInstance().getDatabaseTableName();

    public DatabaseHelper(Context context, Handler handler2, IDatabaseOpenHelper iDatabaseOpenHelper) {
        this.handler = handler2;
        this.databaseOpenHelper = iDatabaseOpenHelper;
    }

    public void clear() {
        this.handler.post(new Runnable() {
            public void run() {
                if (Objects.isNull(DatabaseHelper.this.database)) {
                    DatabaseHelper databaseHelper = DatabaseHelper.this;
                    SQLiteDatabase unused = databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                }
                if (!Objects.isNull(DatabaseHelper.this.database) && DatabaseHelper.this.database.isOpen()) {
                    try {
                        DatabaseHelper.this.database.beginTransaction();
                        DatabaseHelper.this.database.delete(DatabaseHelper.this.tableName, (String) null, (String[]) null);
                        DatabaseHelper.this.database.setTransactionSuccessful();
                        try {
                            if (DatabaseHelper.this.database.inTransaction()) {
                                DatabaseHelper.this.database.endTransaction();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            o0.b(IDatabaseHelper.TAG, th.getMessage());
                            return;
                        }
                    } catch (Exception e) {
                        try {
                            if (MBridgeConstans.DEBUG) {
                                e.printStackTrace();
                            }
                            if (DatabaseHelper.this.database.inTransaction()) {
                                DatabaseHelper.this.database.endTransaction();
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            o0.b(IDatabaseHelper.TAG, th2.getMessage());
                        }
                    } catch (Throwable th3) {
                        o0.b(IDatabaseHelper.TAG, th3.getMessage());
                        return;
                    }
                } else {
                    return;
                }
                throw th;
            }
        });
    }

    public void find(final String str, final String str2, final IDatabaseHelper.IDatabaseListener iDatabaseListener) {
        this.handler.post(new Runnable() {
            /* JADX WARNING: Removed duplicated region for block: B:27:0x0083 A[Catch:{ all -> 0x006c }] */
            /* JADX WARNING: Removed duplicated region for block: B:29:0x0088  */
            /* JADX WARNING: Removed duplicated region for block: B:34:0x0095  */
            /* JADX WARNING: Removed duplicated region for block: B:37:0x009c  */
            /* JADX WARNING: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void run() {
                /*
                    r5 = this;
                    java.lang.String r0 = " WHERE download_id = ? AND director_path = ?"
                    java.lang.String r1 = "SELECT * FROM "
                    com.mbridge.msdk.foundation.download.database.DatabaseHelper r2 = com.mbridge.msdk.foundation.download.database.DatabaseHelper.this
                    android.database.sqlite.SQLiteDatabase r2 = r2.database
                    boolean r2 = com.mbridge.msdk.foundation.download.utils.Objects.isNull(r2)
                    if (r2 == 0) goto L_0x001d
                    com.mbridge.msdk.foundation.download.database.DatabaseHelper r2 = com.mbridge.msdk.foundation.download.database.DatabaseHelper.this
                    com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper r3 = r2.databaseOpenHelper
                    android.database.sqlite.SQLiteDatabase r3 = r3.getWritableDatabase()
                    android.database.sqlite.SQLiteDatabase unused = r2.database = r3
                L_0x001d:
                    com.mbridge.msdk.foundation.download.database.DatabaseHelper r2 = com.mbridge.msdk.foundation.download.database.DatabaseHelper.this
                    android.database.sqlite.SQLiteDatabase r2 = r2.database
                    boolean r2 = com.mbridge.msdk.foundation.download.utils.Objects.isNull(r2)
                    r3 = 0
                    if (r2 != 0) goto L_0x00a0
                    com.mbridge.msdk.foundation.download.database.DatabaseHelper r2 = com.mbridge.msdk.foundation.download.database.DatabaseHelper.this
                    android.database.sqlite.SQLiteDatabase r2 = r2.database
                    boolean r2 = r2.isOpen()
                    if (r2 != 0) goto L_0x0038
                    goto L_0x00a0
                L_0x0038:
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x007d, all -> 0x007a }
                    r2.<init>(r1)     // Catch:{ Exception -> 0x007d, all -> 0x007a }
                    com.mbridge.msdk.foundation.download.database.DatabaseHelper r1 = com.mbridge.msdk.foundation.download.database.DatabaseHelper.this     // Catch:{ Exception -> 0x007d, all -> 0x007a }
                    java.lang.String r1 = r1.tableName     // Catch:{ Exception -> 0x007d, all -> 0x007a }
                    r2.append(r1)     // Catch:{ Exception -> 0x007d, all -> 0x007a }
                    r2.append(r0)     // Catch:{ Exception -> 0x007d, all -> 0x007a }
                    java.lang.String r0 = r2.toString()     // Catch:{ Exception -> 0x007d, all -> 0x007a }
                    com.mbridge.msdk.foundation.download.database.DatabaseHelper r1 = com.mbridge.msdk.foundation.download.database.DatabaseHelper.this     // Catch:{ Exception -> 0x007d, all -> 0x007a }
                    android.database.sqlite.SQLiteDatabase r1 = r1.database     // Catch:{ Exception -> 0x007d, all -> 0x007a }
                    java.lang.String r2 = r3     // Catch:{ Exception -> 0x007d, all -> 0x007a }
                    java.lang.String r4 = r4     // Catch:{ Exception -> 0x007d, all -> 0x007a }
                    java.lang.String[] r2 = new java.lang.String[]{r2, r4}     // Catch:{ Exception -> 0x007d, all -> 0x007a }
                    android.database.Cursor r0 = r1.rawQuery(r0, r2)     // Catch:{ Exception -> 0x007d, all -> 0x007a }
                    if (r0 == 0) goto L_0x0070
                    boolean r1 = r0.moveToFirst()     // Catch:{ Exception -> 0x006e }
                    if (r1 == 0) goto L_0x0070
                    com.mbridge.msdk.foundation.download.database.DownloadModel r3 = com.mbridge.msdk.foundation.download.database.DownloadModel.create((android.database.Cursor) r0)     // Catch:{ Exception -> 0x006e }
                    goto L_0x0070
                L_0x006c:
                    r1 = move-exception
                    goto L_0x0093
                L_0x006e:
                    r1 = move-exception
                    goto L_0x007f
                L_0x0070:
                    if (r0 == 0) goto L_0x0075
                    r0.close()
                L_0x0075:
                    com.mbridge.msdk.foundation.download.database.IDatabaseHelper$IDatabaseListener r0 = r5
                    if (r0 == 0) goto L_0x0092
                    goto L_0x008f
                L_0x007a:
                    r1 = move-exception
                    r0 = r3
                    goto L_0x0093
                L_0x007d:
                    r1 = move-exception
                    r0 = r3
                L_0x007f:
                    boolean r2 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ all -> 0x006c }
                    if (r2 == 0) goto L_0x0086
                    r1.printStackTrace()     // Catch:{ all -> 0x006c }
                L_0x0086:
                    if (r0 == 0) goto L_0x008b
                    r0.close()
                L_0x008b:
                    com.mbridge.msdk.foundation.download.database.IDatabaseHelper$IDatabaseListener r0 = r5
                    if (r0 == 0) goto L_0x0092
                L_0x008f:
                    r0.onDatabase(r3)
                L_0x0092:
                    return
                L_0x0093:
                    if (r0 == 0) goto L_0x0098
                    r0.close()
                L_0x0098:
                    com.mbridge.msdk.foundation.download.database.IDatabaseHelper$IDatabaseListener r0 = r5
                    if (r0 == 0) goto L_0x009f
                    r0.onDatabase(r3)
                L_0x009f:
                    throw r1
                L_0x00a0:
                    com.mbridge.msdk.foundation.download.database.IDatabaseHelper$IDatabaseListener r0 = r5
                    boolean r0 = com.mbridge.msdk.foundation.download.utils.Objects.isNotNull(r0)
                    if (r0 == 0) goto L_0x00ad
                    com.mbridge.msdk.foundation.download.database.IDatabaseHelper$IDatabaseListener r0 = r5
                    r0.onDatabase(r3)
                L_0x00ad:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.download.database.DatabaseHelper.AnonymousClass1.run():void");
            }
        });
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.String[], android.database.Cursor] */
    public List<DownloadModel> findAll() {
        ArrayList arrayList = new ArrayList();
        ? r2 = 0;
        try {
            if (Objects.isNull(this.database)) {
                this.database = this.databaseOpenHelper.getWritableDatabase();
            }
            if (!Objects.isNull(this.database)) {
                if (this.database.isOpen()) {
                    Cursor rawQuery = rawQuery("SELECT * FROM " + this.tableName, r2);
                    if (rawQuery != null) {
                        while (rawQuery.moveToNext()) {
                            arrayList.add(DownloadModel.create(rawQuery));
                        }
                    }
                    if (rawQuery != null) {
                        rawQuery.close();
                    }
                }
            }
            return arrayList;
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
            return arrayList;
        } catch (Throwable unused) {
            if (r2 != 0) {
                r2.close();
            }
            return arrayList;
        }
    }

    public void findByDownloadUrl(final String str, final IDatabaseHelper.IDatabaseListener iDatabaseListener) {
        this.handler.post(new Runnable() {
            /* JADX WARNING: Removed duplicated region for block: B:27:0x0081 A[Catch:{ all -> 0x006a }] */
            /* JADX WARNING: Removed duplicated region for block: B:29:0x0086  */
            /* JADX WARNING: Removed duplicated region for block: B:34:0x0093  */
            /* JADX WARNING: Removed duplicated region for block: B:37:0x009a  */
            /* JADX WARNING: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void run() {
                /*
                    r4 = this;
                    java.lang.String r0 = " WHERE download_url = ?"
                    java.lang.String r1 = "SELECT * FROM "
                    com.mbridge.msdk.foundation.download.database.DatabaseHelper r2 = com.mbridge.msdk.foundation.download.database.DatabaseHelper.this
                    android.database.sqlite.SQLiteDatabase r2 = r2.database
                    boolean r2 = com.mbridge.msdk.foundation.download.utils.Objects.isNull(r2)
                    if (r2 == 0) goto L_0x001d
                    com.mbridge.msdk.foundation.download.database.DatabaseHelper r2 = com.mbridge.msdk.foundation.download.database.DatabaseHelper.this
                    com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper r3 = r2.databaseOpenHelper
                    android.database.sqlite.SQLiteDatabase r3 = r3.getWritableDatabase()
                    android.database.sqlite.SQLiteDatabase unused = r2.database = r3
                L_0x001d:
                    com.mbridge.msdk.foundation.download.database.DatabaseHelper r2 = com.mbridge.msdk.foundation.download.database.DatabaseHelper.this
                    android.database.sqlite.SQLiteDatabase r2 = r2.database
                    boolean r2 = com.mbridge.msdk.foundation.download.utils.Objects.isNull(r2)
                    r3 = 0
                    if (r2 != 0) goto L_0x009e
                    com.mbridge.msdk.foundation.download.database.DatabaseHelper r2 = com.mbridge.msdk.foundation.download.database.DatabaseHelper.this
                    android.database.sqlite.SQLiteDatabase r2 = r2.database
                    boolean r2 = r2.isOpen()
                    if (r2 != 0) goto L_0x0038
                    goto L_0x009e
                L_0x0038:
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x007b, all -> 0x0078 }
                    r2.<init>(r1)     // Catch:{ Exception -> 0x007b, all -> 0x0078 }
                    com.mbridge.msdk.foundation.download.database.DatabaseHelper r1 = com.mbridge.msdk.foundation.download.database.DatabaseHelper.this     // Catch:{ Exception -> 0x007b, all -> 0x0078 }
                    java.lang.String r1 = r1.tableName     // Catch:{ Exception -> 0x007b, all -> 0x0078 }
                    r2.append(r1)     // Catch:{ Exception -> 0x007b, all -> 0x0078 }
                    r2.append(r0)     // Catch:{ Exception -> 0x007b, all -> 0x0078 }
                    java.lang.String r0 = r2.toString()     // Catch:{ Exception -> 0x007b, all -> 0x0078 }
                    com.mbridge.msdk.foundation.download.database.DatabaseHelper r1 = com.mbridge.msdk.foundation.download.database.DatabaseHelper.this     // Catch:{ Exception -> 0x007b, all -> 0x0078 }
                    android.database.sqlite.SQLiteDatabase r1 = r1.database     // Catch:{ Exception -> 0x007b, all -> 0x0078 }
                    java.lang.String r2 = r3     // Catch:{ Exception -> 0x007b, all -> 0x0078 }
                    java.lang.String[] r2 = new java.lang.String[]{r2}     // Catch:{ Exception -> 0x007b, all -> 0x0078 }
                    android.database.Cursor r0 = r1.rawQuery(r0, r2)     // Catch:{ Exception -> 0x007b, all -> 0x0078 }
                    if (r0 == 0) goto L_0x006e
                    boolean r1 = r0.moveToFirst()     // Catch:{ Exception -> 0x006c }
                    if (r1 == 0) goto L_0x006e
                    com.mbridge.msdk.foundation.download.database.DownloadModel r3 = com.mbridge.msdk.foundation.download.database.DownloadModel.create((android.database.Cursor) r0)     // Catch:{ Exception -> 0x006c }
                    goto L_0x006e
                L_0x006a:
                    r1 = move-exception
                    goto L_0x0091
                L_0x006c:
                    r1 = move-exception
                    goto L_0x007d
                L_0x006e:
                    if (r0 == 0) goto L_0x0073
                    r0.close()
                L_0x0073:
                    com.mbridge.msdk.foundation.download.database.IDatabaseHelper$IDatabaseListener r0 = r4
                    if (r0 == 0) goto L_0x0090
                    goto L_0x008d
                L_0x0078:
                    r1 = move-exception
                    r0 = r3
                    goto L_0x0091
                L_0x007b:
                    r1 = move-exception
                    r0 = r3
                L_0x007d:
                    boolean r2 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ all -> 0x006a }
                    if (r2 == 0) goto L_0x0084
                    r1.printStackTrace()     // Catch:{ all -> 0x006a }
                L_0x0084:
                    if (r0 == 0) goto L_0x0089
                    r0.close()
                L_0x0089:
                    com.mbridge.msdk.foundation.download.database.IDatabaseHelper$IDatabaseListener r0 = r4
                    if (r0 == 0) goto L_0x0090
                L_0x008d:
                    r0.onDatabase(r3)
                L_0x0090:
                    return
                L_0x0091:
                    if (r0 == 0) goto L_0x0096
                    r0.close()
                L_0x0096:
                    com.mbridge.msdk.foundation.download.database.IDatabaseHelper$IDatabaseListener r0 = r4
                    if (r0 == 0) goto L_0x009d
                    r0.onDatabase(r3)
                L_0x009d:
                    throw r1
                L_0x009e:
                    com.mbridge.msdk.foundation.download.database.IDatabaseHelper$IDatabaseListener r0 = r4
                    boolean r0 = com.mbridge.msdk.foundation.download.utils.Objects.isNotNull(r0)
                    if (r0 == 0) goto L_0x00ab
                    com.mbridge.msdk.foundation.download.database.IDatabaseHelper$IDatabaseListener r0 = r4
                    r0.onDatabase(r3)
                L_0x00ab:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.download.database.DatabaseHelper.AnonymousClass2.run():void");
            }
        });
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0069, code lost:
        if (r3 == null) goto L_0x0079;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0074, code lost:
        if (r3 != null) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0076, code lost:
        r3.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0079, code lost:
        return r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<com.mbridge.msdk.foundation.download.database.DownloadModel> getUnwantedModels(long r7) {
        /*
            r6 = this;
            java.lang.String r0 = " WHERE last_modified_time <= ?"
            java.lang.String r1 = "SELECT * FROM "
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = 0
            android.database.sqlite.SQLiteDatabase r4 = r6.database     // Catch:{ Exception -> 0x001d }
            boolean r4 = com.mbridge.msdk.foundation.download.utils.Objects.isNull(r4)     // Catch:{ Exception -> 0x001d }
            if (r4 == 0) goto L_0x001f
            com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper r4 = r6.databaseOpenHelper     // Catch:{ Exception -> 0x001d }
            android.database.sqlite.SQLiteDatabase r4 = r4.getWritableDatabase()     // Catch:{ Exception -> 0x001d }
            r6.database = r4     // Catch:{ Exception -> 0x001d }
            goto L_0x001f
        L_0x001b:
            r7 = move-exception
            goto L_0x007a
        L_0x001d:
            r7 = move-exception
            goto L_0x006d
        L_0x001f:
            android.database.sqlite.SQLiteDatabase r4 = r6.database     // Catch:{ Exception -> 0x001d }
            boolean r4 = com.mbridge.msdk.foundation.download.utils.Objects.isNull(r4)     // Catch:{ Exception -> 0x001d }
            if (r4 != 0) goto L_0x006c
            android.database.sqlite.SQLiteDatabase r4 = r6.database     // Catch:{ Exception -> 0x001d }
            boolean r4 = r4.isOpen()     // Catch:{ Exception -> 0x001d }
            if (r4 != 0) goto L_0x0030
            goto L_0x006c
        L_0x0030:
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ Exception -> 0x001d }
            long r4 = r4 - r7
            android.database.sqlite.SQLiteDatabase r7 = r6.database     // Catch:{ Exception -> 0x001d }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x001d }
            r8.<init>(r1)     // Catch:{ Exception -> 0x001d }
            java.lang.String r1 = r6.tableName     // Catch:{ Exception -> 0x001d }
            r8.append(r1)     // Catch:{ Exception -> 0x001d }
            r8.append(r0)     // Catch:{ Exception -> 0x001d }
            java.lang.String r8 = r8.toString()     // Catch:{ Exception -> 0x001d }
            java.lang.String r0 = java.lang.String.valueOf(r4)     // Catch:{ Exception -> 0x001d }
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch:{ Exception -> 0x001d }
            android.database.Cursor r3 = r7.rawQuery(r8, r0)     // Catch:{ Exception -> 0x001d }
            if (r3 == 0) goto L_0x0069
            boolean r7 = r3.moveToFirst()     // Catch:{ Exception -> 0x001d }
            if (r7 == 0) goto L_0x0069
        L_0x005c:
            com.mbridge.msdk.foundation.download.database.DownloadModel r7 = com.mbridge.msdk.foundation.download.database.DownloadModel.create((android.database.Cursor) r3)     // Catch:{ Exception -> 0x001d }
            r2.add(r7)     // Catch:{ Exception -> 0x001d }
            boolean r7 = r3.moveToNext()     // Catch:{ Exception -> 0x001d }
            if (r7 != 0) goto L_0x005c
        L_0x0069:
            if (r3 == 0) goto L_0x0079
            goto L_0x0076
        L_0x006c:
            return r2
        L_0x006d:
            boolean r8 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ all -> 0x001b }
            if (r8 == 0) goto L_0x0074
            r7.printStackTrace()     // Catch:{ all -> 0x001b }
        L_0x0074:
            if (r3 == 0) goto L_0x0079
        L_0x0076:
            r3.close()
        L_0x0079:
            return r2
        L_0x007a:
            if (r3 == 0) goto L_0x007f
            r3.close()
        L_0x007f:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.download.database.DatabaseHelper.getUnwantedModels(long):java.util.List");
    }

    public void insert(final DownloadModel downloadModel) {
        this.handler.postAtFrontOfQueue(new Runnable() {
            public void run() {
                if (Objects.isNull(DatabaseHelper.this.database)) {
                    DatabaseHelper databaseHelper = DatabaseHelper.this;
                    SQLiteDatabase unused = databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                }
                if (!Objects.isNull(DatabaseHelper.this.database) && DatabaseHelper.this.database.isOpen()) {
                    try {
                        DatabaseHelper.this.database.beginTransaction();
                        DatabaseHelper.this.database.insert(DatabaseHelper.this.tableName, (String) null, DownloadModel.create(downloadModel));
                        DatabaseHelper.this.database.setTransactionSuccessful();
                        try {
                            if (DatabaseHelper.this.database.inTransaction()) {
                                DatabaseHelper.this.database.endTransaction();
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            o0.b(IDatabaseHelper.TAG, th.getMessage());
                            return;
                        }
                    } catch (Exception e) {
                        try {
                            if (MBridgeConstans.DEBUG) {
                                e.printStackTrace();
                            }
                            if (DatabaseHelper.this.database.inTransaction()) {
                                DatabaseHelper.this.database.endTransaction();
                                return;
                            }
                            return;
                        } catch (Throwable th2) {
                            o0.b(IDatabaseHelper.TAG, th2.getMessage());
                        }
                    } catch (Throwable th3) {
                        o0.b(IDatabaseHelper.TAG, th3.getMessage());
                        return;
                    }
                } else {
                    return;
                }
                throw th;
            }
        });
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0083, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x009a, code lost:
        throw r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.database.Cursor rawQuery(java.lang.String r3, java.lang.String[] r4) {
        /*
            r2 = this;
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r2.database     // Catch:{ Exception -> 0x0015 }
            boolean r1 = com.mbridge.msdk.foundation.download.utils.Objects.isNull(r1)     // Catch:{ Exception -> 0x0015 }
            if (r1 == 0) goto L_0x0017
            com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper r1 = r2.databaseOpenHelper     // Catch:{ Exception -> 0x0015 }
            android.database.sqlite.SQLiteDatabase r1 = r1.getWritableDatabase()     // Catch:{ Exception -> 0x0015 }
            r2.database = r1     // Catch:{ Exception -> 0x0015 }
            goto L_0x0017
        L_0x0012:
            r3 = move-exception
            goto L_0x0084
        L_0x0015:
            r3 = move-exception
            goto L_0x0066
        L_0x0017:
            android.database.sqlite.SQLiteDatabase r1 = r2.database     // Catch:{ Exception -> 0x0015 }
            boolean r1 = com.mbridge.msdk.foundation.download.utils.Objects.isNull(r1)     // Catch:{ Exception -> 0x0015 }
            if (r1 != 0) goto L_0x004f
            android.database.sqlite.SQLiteDatabase r1 = r2.database     // Catch:{ Exception -> 0x0015 }
            boolean r1 = r1.isOpen()     // Catch:{ Exception -> 0x0015 }
            if (r1 != 0) goto L_0x0028
            goto L_0x004f
        L_0x0028:
            android.database.sqlite.SQLiteDatabase r1 = r2.database     // Catch:{ Exception -> 0x0015 }
            r1.beginTransaction()     // Catch:{ Exception -> 0x0015 }
            android.database.sqlite.SQLiteDatabase r1 = r2.database     // Catch:{ Exception -> 0x0015 }
            android.database.Cursor r3 = r1.rawQuery(r3, r4)     // Catch:{ Exception -> 0x0015 }
            android.database.sqlite.SQLiteDatabase r4 = r2.database     // Catch:{ Exception -> 0x0015 }
            r4.setTransactionSuccessful()     // Catch:{ Exception -> 0x0015 }
            android.database.sqlite.SQLiteDatabase r4 = r2.database     // Catch:{ all -> 0x0046 }
            boolean r4 = r4.inTransaction()     // Catch:{ all -> 0x0046 }
            if (r4 == 0) goto L_0x004e
            android.database.sqlite.SQLiteDatabase r4 = r2.database     // Catch:{ all -> 0x0046 }
            r4.endTransaction()     // Catch:{ all -> 0x0046 }
            goto L_0x004e
        L_0x0046:
            r4 = move-exception
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r0 == 0) goto L_0x004e
            r4.printStackTrace()
        L_0x004e:
            return r3
        L_0x004f:
            android.database.sqlite.SQLiteDatabase r3 = r2.database     // Catch:{ all -> 0x005d }
            boolean r3 = r3.inTransaction()     // Catch:{ all -> 0x005d }
            if (r3 == 0) goto L_0x0065
            android.database.sqlite.SQLiteDatabase r3 = r2.database     // Catch:{ all -> 0x005d }
            r3.endTransaction()     // Catch:{ all -> 0x005d }
            goto L_0x0065
        L_0x005d:
            r3 = move-exception
            boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r4 == 0) goto L_0x0065
            r3.printStackTrace()
        L_0x0065:
            return r0
        L_0x0066:
            boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG     // Catch:{ all -> 0x0012 }
            if (r4 == 0) goto L_0x006d
            r3.printStackTrace()     // Catch:{ all -> 0x0012 }
        L_0x006d:
            android.database.sqlite.SQLiteDatabase r3 = r2.database     // Catch:{ all -> 0x007b }
            boolean r3 = r3.inTransaction()     // Catch:{ all -> 0x007b }
            if (r3 == 0) goto L_0x0083
            android.database.sqlite.SQLiteDatabase r3 = r2.database     // Catch:{ all -> 0x007b }
            r3.endTransaction()     // Catch:{ all -> 0x007b }
            goto L_0x0083
        L_0x007b:
            r3 = move-exception
            boolean r4 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r4 == 0) goto L_0x0083
            r3.printStackTrace()
        L_0x0083:
            return r0
        L_0x0084:
            android.database.sqlite.SQLiteDatabase r4 = r2.database     // Catch:{ all -> 0x0092 }
            boolean r4 = r4.inTransaction()     // Catch:{ all -> 0x0092 }
            if (r4 == 0) goto L_0x009a
            android.database.sqlite.SQLiteDatabase r4 = r2.database     // Catch:{ all -> 0x0092 }
            r4.endTransaction()     // Catch:{ all -> 0x0092 }
            goto L_0x009a
        L_0x0092:
            r4 = move-exception
            boolean r0 = com.mbridge.msdk.MBridgeConstans.DEBUG
            if (r0 == 0) goto L_0x009a
            r4.printStackTrace()
        L_0x009a:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.download.database.DatabaseHelper.rawQuery(java.lang.String, java.lang.String[]):android.database.Cursor");
    }

    public void remove(final String str, final String str2) {
        this.handler.post(new Runnable() {
            public void run() {
                if (Objects.isNull(DatabaseHelper.this.database)) {
                    DatabaseHelper databaseHelper = DatabaseHelper.this;
                    SQLiteDatabase unused = databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                }
                if (!Objects.isNull(DatabaseHelper.this.database) && DatabaseHelper.this.database.isOpen()) {
                    try {
                        SQLiteDatabase access$000 = DatabaseHelper.this.database;
                        access$000.execSQL("DELETE FROM " + DatabaseHelper.this.tableName + " WHERE download_id = ? AND director_path = ?", new Object[]{str, str2});
                    } catch (Exception e) {
                        if (MBridgeConstans.DEBUG) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        });
    }

    public void update(final DownloadModel downloadModel, final String str) {
        this.handler.post(new Runnable() {
            public void run() {
                if (Objects.isNull(DatabaseHelper.this.database)) {
                    DatabaseHelper databaseHelper = DatabaseHelper.this;
                    SQLiteDatabase unused = databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                }
                if (!Objects.isNull(DatabaseHelper.this.database) && DatabaseHelper.this.database.isOpen()) {
                    try {
                        DatabaseHelper.this.database.update(DatabaseHelper.this.tableName, DownloadModel.create(downloadModel), "download_id = ? AND director_path = ?", new String[]{downloadModel.getDownloadId(), str});
                    } catch (Exception e) {
                        if (MBridgeConstans.DEBUG) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        });
    }

    public void updateProgress(final String str, final String str2, final DownloadModel downloadModel) {
        this.handler.post(new Runnable() {
            public void run() {
                if (Objects.isNull(DatabaseHelper.this.database)) {
                    DatabaseHelper databaseHelper = DatabaseHelper.this;
                    SQLiteDatabase unused = databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                }
                if (!Objects.isNull(DatabaseHelper.this.database) && DatabaseHelper.this.database.isOpen()) {
                    try {
                        DatabaseHelper.this.database.update(DatabaseHelper.this.tableName, DownloadModel.create(downloadModel), "download_id = ? AND director_path = ?", new String[]{str, str2});
                    } catch (Exception e) {
                        if (MBridgeConstans.DEBUG) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        });
    }

    public void updateUnzipResource(final String str, String str2, long j) {
        this.handler.post(new Runnable() {
            public void run() {
                if (Objects.isNull(DatabaseHelper.this.database)) {
                    DatabaseHelper databaseHelper = DatabaseHelper.this;
                    SQLiteDatabase unused = databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                }
                if (!Objects.isNull(DatabaseHelper.this.database) && DatabaseHelper.this.database.isOpen()) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(DownloadModel.DOWNLOAD_ID, str);
                        DatabaseHelper.this.database.update(DatabaseHelper.this.tableName, contentValues, "download_id = ?", new String[]{str});
                    } catch (Exception e) {
                        if (MBridgeConstans.DEBUG) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        });
    }

    public void remove(final String str) {
        this.handler.post(new Runnable() {
            public void run() {
                if (Objects.isNull(DatabaseHelper.this.database)) {
                    DatabaseHelper databaseHelper = DatabaseHelper.this;
                    SQLiteDatabase unused = databaseHelper.database = databaseHelper.databaseOpenHelper.getWritableDatabase();
                }
                if (!Objects.isNull(DatabaseHelper.this.database) && DatabaseHelper.this.database.isOpen()) {
                    try {
                        SQLiteDatabase access$000 = DatabaseHelper.this.database;
                        access$000.execSQL("DELETE FROM " + DatabaseHelper.this.tableName + " WHERE download_id = ?", new Object[]{str});
                    } catch (Exception e) {
                        if (MBridgeConstans.DEBUG) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        });
    }
}
