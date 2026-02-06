package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteDatabase;
import com.google.android.gms.internal.measurement.zzbx;
import com.google.android.gms.internal.measurement.zzcc;
import java.io.File;

public final class zzax {
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0022, code lost:
        if (r3 == false) goto L_0x003f;
     */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0071 A[Catch:{ all -> 0x00ca, SQLiteException -> 0x009b }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x009f A[Catch:{ all -> 0x00ca, SQLiteException -> 0x009b }, LOOP:1: B:35:0x009f->B:40:0x00b1, LOOP_START, PHI: r1 
      PHI: (r1v4 int) = (r1v3 int), (r1v5 int) binds: [B:34:0x009d, B:40:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00ba A[Catch:{ all -> 0x00ca, SQLiteException -> 0x009b }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:60:? A[Catch:{  }, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void zza(com.google.android.gms.measurement.internal.zzhe r10, android.database.sqlite.SQLiteDatabase r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String[] r15) throws android.database.sqlite.SQLiteException {
        /*
            java.lang.String r0 = "SELECT * FROM "
            if (r10 == 0) goto L_0x00df
            r1 = 0
            java.lang.String r3 = "SQLITE_MASTER"
            java.lang.String r2 = "name"
            java.lang.String[] r4 = new java.lang.String[]{r2}     // Catch:{ SQLiteException -> 0x002e, all -> 0x002b }
            java.lang.String r5 = "name=?"
            java.lang.String[] r6 = new java.lang.String[]{r12}     // Catch:{ SQLiteException -> 0x002e, all -> 0x002b }
            r8 = 0
            r9 = 0
            r7 = 0
            r2 = r11
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ SQLiteException -> 0x002e, all -> 0x002b }
            boolean r3 = r2.moveToFirst()     // Catch:{ SQLiteException -> 0x0029 }
            r2.close()
            if (r3 != 0) goto L_0x0042
            goto L_0x003f
        L_0x0025:
            r10 = move-exception
            r1 = r2
            goto L_0x00d9
        L_0x0029:
            r3 = move-exception
            goto L_0x0031
        L_0x002b:
            r10 = move-exception
            goto L_0x00d9
        L_0x002e:
            r2 = move-exception
            r3 = r2
            r2 = r1
        L_0x0031:
            com.google.android.gms.measurement.internal.zzhc r4 = r10.zzk()     // Catch:{ all -> 0x0025 }
            java.lang.String r5 = "Error querying for table"
            r4.zzc(r5, r12, r3)     // Catch:{ all -> 0x0025 }
            if (r2 == 0) goto L_0x003f
            r2.close()
        L_0x003f:
            r11.execSQL(r13)
        L_0x0042:
            java.util.HashSet r13 = new java.util.HashSet     // Catch:{ SQLiteException -> 0x009b }
            r13.<init>()     // Catch:{ SQLiteException -> 0x009b }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x009b }
            r2.<init>(r0)     // Catch:{ SQLiteException -> 0x009b }
            r2.append(r12)     // Catch:{ SQLiteException -> 0x009b }
            java.lang.String r0 = " LIMIT 0"
            r2.append(r0)     // Catch:{ SQLiteException -> 0x009b }
            java.lang.String r0 = r2.toString()     // Catch:{ SQLiteException -> 0x009b }
            android.database.Cursor r0 = r11.rawQuery(r0, r1)     // Catch:{ SQLiteException -> 0x009b }
            java.lang.String[] r1 = r0.getColumnNames()     // Catch:{ all -> 0x00ca }
            java.util.Collections.addAll(r13, r1)     // Catch:{ all -> 0x00ca }
            r0.close()     // Catch:{ SQLiteException -> 0x009b }
            java.lang.String r0 = ","
            java.lang.String[] r14 = r14.split(r0)     // Catch:{ SQLiteException -> 0x009b }
            int r0 = r14.length     // Catch:{ SQLiteException -> 0x009b }
            r1 = 0
            r2 = r1
        L_0x006f:
            if (r2 >= r0) goto L_0x009d
            r3 = r14[r2]     // Catch:{ SQLiteException -> 0x009b }
            boolean r4 = r13.remove(r3)     // Catch:{ SQLiteException -> 0x009b }
            if (r4 == 0) goto L_0x007c
            int r2 = r2 + 1
            goto L_0x006f
        L_0x007c:
            android.database.sqlite.SQLiteException r11 = new android.database.sqlite.SQLiteException     // Catch:{ SQLiteException -> 0x009b }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ SQLiteException -> 0x009b }
            r13.<init>()     // Catch:{ SQLiteException -> 0x009b }
            java.lang.String r14 = "Table "
            r13.append(r14)     // Catch:{ SQLiteException -> 0x009b }
            r13.append(r12)     // Catch:{ SQLiteException -> 0x009b }
            java.lang.String r14 = " is missing required column: "
            r13.append(r14)     // Catch:{ SQLiteException -> 0x009b }
            r13.append(r3)     // Catch:{ SQLiteException -> 0x009b }
            java.lang.String r13 = r13.toString()     // Catch:{ SQLiteException -> 0x009b }
            r11.<init>(r13)     // Catch:{ SQLiteException -> 0x009b }
            throw r11     // Catch:{ SQLiteException -> 0x009b }
        L_0x009b:
            r11 = move-exception
            goto L_0x00cf
        L_0x009d:
            if (r15 == 0) goto L_0x00b4
        L_0x009f:
            int r14 = r15.length     // Catch:{ SQLiteException -> 0x009b }
            if (r1 >= r14) goto L_0x00b4
            r14 = r15[r1]     // Catch:{ SQLiteException -> 0x009b }
            boolean r14 = r13.remove(r14)     // Catch:{ SQLiteException -> 0x009b }
            if (r14 != 0) goto L_0x00b1
            int r14 = r1 + 1
            r14 = r15[r14]     // Catch:{ SQLiteException -> 0x009b }
            r11.execSQL(r14)     // Catch:{ SQLiteException -> 0x009b }
        L_0x00b1:
            int r1 = r1 + 2
            goto L_0x009f
        L_0x00b4:
            boolean r11 = r13.isEmpty()     // Catch:{ SQLiteException -> 0x009b }
            if (r11 != 0) goto L_0x00c9
            com.google.android.gms.measurement.internal.zzhc r11 = r10.zzk()     // Catch:{ SQLiteException -> 0x009b }
            java.lang.String r14 = "Table has extra columns. table, columns"
            java.lang.String r15 = ", "
            java.lang.String r13 = android.text.TextUtils.join(r15, r13)     // Catch:{ SQLiteException -> 0x009b }
            r11.zzc(r14, r12, r13)     // Catch:{ SQLiteException -> 0x009b }
        L_0x00c9:
            return
        L_0x00ca:
            r11 = move-exception
            r0.close()     // Catch:{ SQLiteException -> 0x009b }
            throw r11     // Catch:{ SQLiteException -> 0x009b }
        L_0x00cf:
            com.google.android.gms.measurement.internal.zzhc r10 = r10.zze()
            java.lang.String r13 = "Failed to verify columns on table that was just created"
            r10.zzb(r13, r12)
            throw r11
        L_0x00d9:
            if (r1 == 0) goto L_0x00de
            r1.close()
        L_0x00de:
            throw r10
        L_0x00df:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Monitor must not be null"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzax.zza(com.google.android.gms.measurement.internal.zzhe, android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String, java.lang.String, java.lang.String[]):void");
    }

    public static void zzb(zzhe zzhe, SQLiteDatabase sQLiteDatabase) {
        if (zzhe != null) {
            zzbx.zza();
            String path = sQLiteDatabase.getPath();
            int i = zzcc.zzb;
            File file = new File(path);
            if (!file.setReadable(false, false)) {
                zzhe.zzk().zza("Failed to turn off database read permission");
            }
            if (!file.setWritable(false, false)) {
                zzhe.zzk().zza("Failed to turn off database write permission");
            }
            if (!file.setReadable(true, true)) {
                zzhe.zzk().zza("Failed to turn on database read permission for owner");
            }
            if (!file.setWritable(true, true)) {
                zzhe.zzk().zza("Failed to turn on database write permission for owner");
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Monitor must not be null");
    }
}
