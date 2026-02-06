package com.mbridge.msdk.tracker;

import android.database.Cursor;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.List;

class y {
    public static long a(int i, long j, long j2) {
        if (i <= 0 || j == 0 || i <= 10) {
            return j2;
        }
        if (i <= 20) {
            return ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
        }
        if (i <= 30) {
            return 120000;
        }
        if (i <= 40) {
            return 180000;
        }
        return i <= 50 ? 240000 : 300000;
    }

    public static boolean b(Object obj) {
        return obj == null;
    }

    public static boolean a(Object obj) {
        return obj != null;
    }

    public static boolean b(List<?> list) {
        return list == null || list.isEmpty();
    }

    public static boolean a(List<i> list) {
        if (b((List<?>) list)) {
            return false;
        }
        for (i next : list) {
            if (!b((Object) next)) {
                e a = next.a();
                if (!b((Object) a) && a.c() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x00fe  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.List<com.mbridge.msdk.tracker.i> b(android.database.Cursor r19) {
        /*
            r1 = r19
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.String r0 = "name"
            int r3 = r1.getColumnIndex(r0)     // Catch:{ Exception -> 0x0108 }
            java.lang.String r0 = "type"
            int r4 = r1.getColumnIndex(r0)     // Catch:{ Exception -> 0x0108 }
            java.lang.String r0 = "time_stamp"
            int r5 = r1.getColumnIndex(r0)     // Catch:{ Exception -> 0x0108 }
            java.lang.String r0 = "properties"
            int r6 = r1.getColumnIndex(r0)     // Catch:{ Exception -> 0x0108 }
            java.lang.String r0 = "priority"
            int r7 = r1.getColumnIndex(r0)     // Catch:{ Exception -> 0x0108 }
            java.lang.String r0 = "uuid"
            int r8 = r1.getColumnIndex(r0)     // Catch:{ Exception -> 0x0108 }
            java.lang.String r0 = "duration"
            int r9 = r1.getColumnIndex(r0)     // Catch:{ Exception -> 0x0108 }
            java.lang.String r0 = "state"
            int r10 = r1.getColumnIndex(r0)     // Catch:{ Exception -> 0x0108 }
            java.lang.String r0 = "report_count"
            int r11 = r1.getColumnIndex(r0)     // Catch:{ Exception -> 0x0108 }
            java.lang.String r0 = "ignore_max_timeout"
            int r12 = r1.getColumnIndex(r0)     // Catch:{ Exception -> 0x0108 }
            java.lang.String r0 = "ignore_max_retry_times"
            int r13 = r1.getColumnIndex(r0)     // Catch:{ Exception -> 0x0108 }
            java.lang.String r0 = "invalid_time"
            int r14 = r1.getColumnIndex(r0)     // Catch:{ Exception -> 0x0108 }
            java.lang.String r0 = "report_error_message"
            int r15 = r1.getColumnIndex(r0)     // Catch:{ Exception -> 0x0108 }
        L_0x0055:
            boolean r0 = r19.moveToNext()
            if (r0 == 0) goto L_0x0108
            java.lang.String r0 = r1.getString(r3)     // Catch:{ JSONException -> 0x00f6 }
            r16 = r3
            com.mbridge.msdk.tracker.e r3 = new com.mbridge.msdk.tracker.e     // Catch:{ JSONException -> 0x00f2 }
            r3.<init>(r0)     // Catch:{ JSONException -> 0x00f2 }
            int r0 = r1.getInt(r4)     // Catch:{ JSONException -> 0x00f2 }
            r3.b((int) r0)     // Catch:{ JSONException -> 0x00f2 }
            r17 = r14
            r18 = r15
            long r14 = r1.getLong(r5)     // Catch:{ JSONException -> 0x00ee }
            r3.c(r14)     // Catch:{ JSONException -> 0x00ee }
            java.lang.String r0 = r1.getString(r6)     // Catch:{ JSONException -> 0x00ee }
            org.json.JSONObject r14 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00ee }
            r14.<init>(r0)     // Catch:{ JSONException -> 0x00ee }
            r3.a((org.json.JSONObject) r14)     // Catch:{ JSONException -> 0x00ee }
            int r0 = r1.getInt(r7)     // Catch:{ JSONException -> 0x00ee }
            r3.a((int) r0)     // Catch:{ JSONException -> 0x00ee }
            java.lang.String r0 = r1.getString(r8)     // Catch:{ JSONException -> 0x00ee }
            r3.a((java.lang.String) r0)     // Catch:{ JSONException -> 0x00ee }
            long r14 = r1.getLong(r9)     // Catch:{ JSONException -> 0x00ee }
            r3.a((long) r14)     // Catch:{ JSONException -> 0x00ee }
            com.mbridge.msdk.tracker.i r0 = new com.mbridge.msdk.tracker.i     // Catch:{ JSONException -> 0x00ee }
            r0.<init>(r3)     // Catch:{ JSONException -> 0x00ee }
            int r3 = r1.getInt(r10)     // Catch:{ JSONException -> 0x00ee }
            r0.b((int) r3)     // Catch:{ JSONException -> 0x00ee }
            int r3 = r1.getInt(r11)     // Catch:{ JSONException -> 0x00ee }
            r0.a((int) r3)     // Catch:{ JSONException -> 0x00ee }
            int r3 = r1.getInt(r12)     // Catch:{ JSONException -> 0x00ee }
            r14 = 0
            r15 = 1
            if (r3 != 0) goto L_0x00b6
            r3 = r15
            goto L_0x00b7
        L_0x00b6:
            r3 = r14
        L_0x00b7:
            r0.b((boolean) r3)     // Catch:{ JSONException -> 0x00ee }
            int r3 = r1.getInt(r13)     // Catch:{ JSONException -> 0x00ee }
            if (r3 != 0) goto L_0x00c1
            r14 = r15
        L_0x00c1:
            r0.a((boolean) r14)     // Catch:{ JSONException -> 0x00ee }
            r3 = r17
            long r14 = r1.getLong(r3)     // Catch:{ JSONException -> 0x00ea }
            r0.a((long) r14)     // Catch:{ JSONException -> 0x00ea }
            r14 = r18
            java.lang.String r15 = r1.getString(r14)     // Catch:{ JSONException -> 0x00dc }
            boolean r17 = android.text.TextUtils.isEmpty(r15)     // Catch:{ JSONException -> 0x00dc }
            if (r17 == 0) goto L_0x00de
            java.lang.String r15 = ""
            goto L_0x00de
        L_0x00dc:
            r0 = move-exception
            goto L_0x00fa
        L_0x00de:
            r0.a((java.lang.String) r15)     // Catch:{ JSONException -> 0x00dc }
            r2.add(r0)     // Catch:{ JSONException -> 0x00dc }
        L_0x00e4:
            r15 = r14
            r14 = r3
            r3 = r16
            goto L_0x0055
        L_0x00ea:
            r0 = move-exception
        L_0x00eb:
            r14 = r18
            goto L_0x00fa
        L_0x00ee:
            r0 = move-exception
            r3 = r17
            goto L_0x00eb
        L_0x00f2:
            r0 = move-exception
        L_0x00f3:
            r3 = r14
            r14 = r15
            goto L_0x00fa
        L_0x00f6:
            r0 = move-exception
            r16 = r3
            goto L_0x00f3
        L_0x00fa:
            boolean r15 = com.mbridge.msdk.tracker.a.a
            if (r15 == 0) goto L_0x0105
            java.lang.String r15 = "TrackManager"
            java.lang.String r1 = "create: "
            android.util.Log.e(r15, r1, r0)
        L_0x0105:
            r1 = r19
            goto L_0x00e4
        L_0x0108:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.tracker.y.b(android.database.Cursor):java.util.List");
    }

    public static boolean a(e eVar) {
        return a((Object) eVar) && eVar.c() == 1;
    }

    public static void a(Cursor cursor) {
        try {
            if (a((Object) cursor) && !cursor.isClosed()) {
                cursor.close();
            }
        } catch (Exception unused) {
        }
    }
}
