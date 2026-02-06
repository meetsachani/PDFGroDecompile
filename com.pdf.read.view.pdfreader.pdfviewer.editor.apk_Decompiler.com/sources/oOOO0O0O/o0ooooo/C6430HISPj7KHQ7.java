package oOOO0O0O.o0oOooo;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import com.facebook.share.internal.ShareConstants;
import com.ironsource.a4;
import oOOO0O0O.o0O0ooO.eyd3OXAZgV;
import oOOO0O0O.o0OOoOo0.C4456OooO0O0;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0oOooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6430HISPj7KHQ7 extends eyd3OXAZgV {
    @NotNull
    private static final String BUCKET_ORDER_BY = "datetaken DESC";
    @NotNull
    private static final String[] COLUMNS = {"_id", COLUMN_BUCKET_ID, COLUMN_BUCKET_DISPLAY_NAME, "mime_type", ShareConstants.MEDIA_URI, "count"};
    @NotNull
    private static final String COLUMN_BUCKET_DISPLAY_NAME = "bucket_display_name";
    @NotNull
    private static final String COLUMN_BUCKET_ID = "bucket_id";
    public static final /* synthetic */ int OooOO0 = 0;
    @NotNull
    private static final String[] PROJECTION = {"_id", COLUMN_BUCKET_ID, COLUMN_BUCKET_DISPLAY_NAME, "mime_type", "COUNT(*) AS count"};
    @NotNull
    private static final String[] PROJECTION_29 = {"_id", COLUMN_BUCKET_ID, COLUMN_BUCKET_DISPLAY_NAME, "mime_type"};
    @NotNull
    private static final Uri QUERY_URI;
    @NotNull
    private static final String SELECTION = "(media_type=? OR media_type=?) AND _size>0) GROUP BY (bucket_id";
    @NotNull
    private static final String SELECTION_29 = "(media_type=? OR media_type=?) AND _size>0";
    /* access modifiers changed from: private */
    @NotNull
    public static final String[] SELECTION_ARGS = {"1", C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER};
    @NotNull
    private static final String SELECTION_FOR_SINGLE_MEDIA_GIF_TYPE = "media_type=? AND _size>0 AND mime_type=?) GROUP BY (bucket_id";
    @NotNull
    private static final String SELECTION_FOR_SINGLE_MEDIA_GIF_TYPE_29 = "media_type=? AND _size>0 AND mime_type=?";
    @NotNull
    private static final String SELECTION_FOR_SINGLE_MEDIA_TYPE = "media_type=? AND _size>0) GROUP BY (bucket_id";
    @NotNull
    private static final String SELECTION_FOR_SINGLE_MEDIA_TYPE_29 = "media_type=? AND _size>0";

    static {
        Uri contentUri = MediaStore.Files.getContentUri(a4.e);
        C8255OooO0o0.OooOO0o(contentUri, "getContentUri(...)");
        QUERY_URI = contentUri;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6430HISPj7KHQ7(Context context, String str, String[] strArr) {
        super(context, QUERY_URI, C4456OooO0O0.OooO00o() ? PROJECTION : PROJECTION_29, str, strArr);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x008d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object DxDJysLV5r() {
        /*
            r28 = this;
            r1 = 2
            r2 = 0
            android.database.Cursor r3 = super.R7N8DF4OVS()
            android.database.MatrixCursor r4 = new android.database.MatrixCursor
            java.lang.String[] r5 = COLUMNS
            r4.<init>(r5)
            boolean r6 = oOOO0O0O.o0OOoOo0.C4456OooO0O0.OooO00o()
            java.lang.String r7 = "mime_type"
            java.lang.String r8 = "bucket_display_name"
            java.lang.String r9 = "_id"
            java.lang.String r10 = "bucket_id"
            if (r6 == 0) goto L_0x00ad
            android.database.MatrixCursor r6 = new android.database.MatrixCursor
            r6.<init>(r5)
            r5 = r2
            if (r3 == 0) goto L_0x007b
        L_0x0023:
            boolean r12 = r3.moveToNext()
            if (r12 == 0) goto L_0x0070
            int r12 = r3.getColumnIndex(r9)
            long r12 = r3.getLong(r12)
            int r14 = r3.getColumnIndex(r10)
            long r14 = r3.getLong(r14)
            int r11 = r3.getColumnIndex(r8)
            java.lang.String r18 = r3.getString(r11)
            int r11 = r3.getColumnIndex(r7)
            java.lang.String r19 = r3.getString(r11)
            android.net.Uri r11 = oOOO0O0O.o0OOoOo0.C4456OooO0O0.OyIbF7L6XB(r3)
            java.lang.String r0 = "count"
            int r0 = r3.getColumnIndex(r0)
            int r0 = r3.getInt(r0)
            java.lang.String r16 = java.lang.String.valueOf(r12)
            java.lang.String r17 = java.lang.String.valueOf(r14)
            java.lang.String r20 = r11.toString()
            java.lang.String r21 = java.lang.String.valueOf(r0)
            java.lang.String[] r11 = new java.lang.String[]{r16, r17, r18, r19, r20, r21}
            r6.addRow(r11)
            int r5 = r5 + r0
            goto L_0x0023
        L_0x0070:
            boolean r0 = r3.moveToFirst()
            if (r0 == 0) goto L_0x007b
            android.net.Uri r0 = oOOO0O0O.o0OOoOo0.C4456OooO0O0.OyIbF7L6XB(r3)
            goto L_0x007c
        L_0x007b:
            r0 = 0
        L_0x007c:
            oOOO0O0O.o0oOooo0.HISPj7KHQ7 r3 = com.grow.pdfpro.photopick.internal.entity.Album.Companion
            r3.getClass()
            java.lang.String r7 = com.grow.pdfpro.photopick.internal.entity.Album.ALBUM_ID_ALL
            java.lang.String r8 = com.grow.pdfpro.photopick.internal.entity.Album.ALBUM_ID_ALL
            if (r0 != 0) goto L_0x008d
            r11 = 0
            goto L_0x0091
        L_0x008d:
            java.lang.String r11 = r0.toString()
        L_0x0091:
            java.lang.String r12 = java.lang.String.valueOf(r5)
            java.lang.String r9 = "All"
            r10 = 0
            java.lang.String[] r0 = new java.lang.String[]{r7, r8, r9, r10, r11, r12}
            r4.addRow(r0)
            android.database.MergeCursor r0 = new android.database.MergeCursor
            android.database.Cursor[] r1 = new android.database.Cursor[r1]
            r1[r2] = r4
            r2 = 1
            r1[r2] = r6
            r0.<init>(r1)
            goto L_0x019b
        L_0x00ad:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            if (r3 == 0) goto L_0x00e1
        L_0x00b4:
            boolean r5 = r3.moveToNext()
            if (r5 == 0) goto L_0x00e1
            int r5 = r3.getColumnIndex(r10)
            long r5 = r3.getLong(r5)
            java.lang.Long r11 = java.lang.Long.valueOf(r5)
            java.lang.Object r11 = r0.get(r11)
            java.lang.Long r11 = (java.lang.Long) r11
            r12 = 1
            if (r11 == 0) goto L_0x00d5
            long r14 = r11.longValue()
            long r12 = r12 + r14
        L_0x00d5:
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            java.lang.Long r6 = java.lang.Long.valueOf(r12)
            r0.put(r5, r6)
            goto L_0x00b4
        L_0x00e1:
            android.database.MatrixCursor r5 = new android.database.MatrixCursor
            java.lang.String[] r6 = COLUMNS
            r5.<init>(r6)
            if (r3 == 0) goto L_0x0165
            boolean r6 = r3.moveToFirst()
            if (r6 == 0) goto L_0x0165
            android.net.Uri r6 = oOOO0O0O.o0OOoOo0.C4456OooO0O0.OyIbF7L6XB(r3)
            java.util.HashSet r11 = new java.util.HashSet
            r11.<init>()
            r12 = r2
        L_0x00fa:
            int r13 = r3.getColumnIndex(r10)
            long r13 = r3.getLong(r13)
            java.lang.Long r15 = java.lang.Long.valueOf(r13)
            boolean r15 = r11.contains(r15)
            if (r15 == 0) goto L_0x010d
            goto L_0x015c
        L_0x010d:
            int r15 = r3.getColumnIndex(r9)
            long r16 = r3.getLong(r15)
            int r15 = r3.getColumnIndex(r8)
            java.lang.String r24 = r3.getString(r15)
            int r15 = r3.getColumnIndex(r7)
            java.lang.String r25 = r3.getString(r15)
            android.net.Uri r15 = oOOO0O0O.o0OOoOo0.C4456OooO0O0.OyIbF7L6XB(r3)
            java.lang.Long r2 = java.lang.Long.valueOf(r13)
            java.lang.Object r2 = r0.get(r2)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            long r19 = r2.longValue()
            java.lang.String r22 = java.lang.String.valueOf(r16)
            java.lang.String r23 = java.lang.String.valueOf(r13)
            java.lang.String r26 = r15.toString()
            java.lang.String r27 = java.lang.String.valueOf(r19)
            java.lang.String[] r2 = new java.lang.String[]{r22, r23, r24, r25, r26, r27}
            r5.addRow(r2)
            java.lang.Long r2 = java.lang.Long.valueOf(r13)
            r11.add(r2)
            long r12 = (long) r12
            long r12 = r12 + r19
            int r12 = (int) r12
        L_0x015c:
            boolean r2 = r3.moveToNext()
            if (r2 != 0) goto L_0x0163
            goto L_0x0167
        L_0x0163:
            r2 = 0
            goto L_0x00fa
        L_0x0165:
            r6 = 0
            r12 = 0
        L_0x0167:
            oOOO0O0O.o0oOooo0.HISPj7KHQ7 r0 = com.grow.pdfpro.photopick.internal.entity.Album.Companion
            r0.getClass()
            java.lang.String r22 = com.grow.pdfpro.photopick.internal.entity.Album.ALBUM_ID_ALL
            java.lang.String r23 = com.grow.pdfpro.photopick.internal.entity.Album.ALBUM_ID_ALL
            if (r6 == 0) goto L_0x017d
            java.lang.String r11 = r6.toString()
            r26 = r11
            goto L_0x017f
        L_0x017d:
            r26 = 0
        L_0x017f:
            java.lang.String r27 = java.lang.String.valueOf(r12)
            java.lang.String r24 = "All"
            r25 = 0
            java.lang.String[] r0 = new java.lang.String[]{r22, r23, r24, r25, r26, r27}
            r4.addRow(r0)
            android.database.MergeCursor r0 = new android.database.MergeCursor
            android.database.Cursor[] r1 = new android.database.Cursor[r1]
            r2 = 0
            r1[r2] = r4
            r2 = 1
            r1[r2] = r5
            r0.<init>(r1)
        L_0x019b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOooo.C6430HISPj7KHQ7.DxDJysLV5r():java.lang.Object");
    }
}
