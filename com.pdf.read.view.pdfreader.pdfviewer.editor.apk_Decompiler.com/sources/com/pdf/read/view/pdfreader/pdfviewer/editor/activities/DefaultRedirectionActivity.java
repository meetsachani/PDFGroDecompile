package com.pdf.read.view.pdfreader.pdfviewer.editor.activities;

import com.artifex.sonui.editor.BaseActivity;
import org.jetbrains.annotations.Nullable;

public final class DefaultRedirectionActivity extends BaseActivity {
    public static final /* synthetic */ int o0000OOO = 0;
    @Nullable
    private String filePath;

    /* JADX WARNING: Can't wrap try/catch for region: R(5:238|239|(1:241)|(2:242|243)|(3:247|248|251)) */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003b, code lost:
        if (new java.io.File(r11).exists() != false) goto L_0x0460;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x028c, code lost:
        r8 = r7.getColumnIndex("_display_name");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x0380, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:0x0381, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r3, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:200:0x0384, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:223:0x03cb, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:224:0x03cc, code lost:
        r2 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:240:0x0400, code lost:
        if (r5.exists() != false) goto L_0x0402;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x0402, code lost:
        r5.delete();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:?, code lost:
        r11.close();
        kotlin.Result.m4391constructorimpl(kotlin.Unit.INSTANCE);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:244:0x040e, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:0x040f, code lost:
        kotlin.Result.m4391constructorimpl(kotlin.Wja3o2vx62.HISPj7KHQ7(r11));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:246:0x0416, code lost:
        if (r3 != null) goto L_0x0418;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:248:?, code lost:
        r3.close();
        r11 = kotlin.Result.m4391constructorimpl(kotlin.Unit.INSTANCE);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x0422, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x0423, code lost:
        r11 = kotlin.Result.m4391constructorimpl(kotlin.Wja3o2vx62.HISPj7KHQ7(r11));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:251:0x042b, code lost:
        kotlin.Result.m4390boximpl(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:258:?, code lost:
        r2.close();
        r11 = kotlin.Result.m4391constructorimpl(kotlin.Unit.INSTANCE);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:259:0x044c, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:260:0x044d, code lost:
        r11 = kotlin.Result.m4391constructorimpl(kotlin.Wja3o2vx62.HISPj7KHQ7(r11));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:261:0x0455, code lost:
        kotlin.Result.m4390boximpl(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:265:0x045a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:266:0x045b, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r4, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:0x045e, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:278:0x04bc, code lost:
        if (r3 != false) goto L_0x04c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0146, code lost:
        if (r4 != null) goto L_0x0150;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x016d, code lost:
        if (new java.io.File(r3).exists() != false) goto L_0x01b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x019b, code lost:
        if (new java.io.File(r3).exists() != false) goto L_0x01b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x01b9, code lost:
        if (r3 == null) goto L_0x01be;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:238:0x03fc */
    /* JADX WARNING: Removed duplicated region for block: B:215:0x03b7 A[SYNTHETIC, Splitter:B:215:0x03b7] */
    /* JADX WARNING: Removed duplicated region for block: B:257:0x0442 A[SYNTHETIC, Splitter:B:257:0x0442] */
    /* JADX WARNING: Removed duplicated region for block: B:272:0x0477  */
    /* JADX WARNING: Removed duplicated region for block: B:288:0x050b  */
    /* JADX WARNING: Removed duplicated region for block: B:295:0x0550  */
    /* JADX WARNING: Removed duplicated region for block: B:298:0x0579  */
    /* JADX WARNING: Removed duplicated region for block: B:299:0x05a6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r11) {
        /*
            r10 = this;
            super.onCreate(r11)
            android.content.Intent r11 = r10.getIntent()
            android.net.Uri r11 = r11.getData()
            r0 = 1
            r1 = 0
            r2 = 0
            if (r11 == 0) goto L_0x045f
            java.lang.String r3 = r11.getAuthority()
            boolean r3 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0o(r3)
            if (r3 == 0) goto L_0x001c
            goto L_0x045f
        L_0x001c:
            java.lang.String r3 = r11.getScheme()
            if (r3 != 0) goto L_0x0024
            goto L_0x045f
        L_0x0024:
            java.lang.String r4 = "file"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x003f
            java.lang.String r11 = r11.getPath()
            if (r11 == 0) goto L_0x045f
            java.io.File r3 = new java.io.File
            r3.<init>(r11)
            boolean r3 = r3.exists()
            if (r3 == 0) goto L_0x045f
            goto L_0x0460
        L_0x003f:
            java.lang.String r4 = "content"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x045f
            android.content.ContentResolver r3 = r10.getContentResolver()     // Catch:{ Exception -> 0x045f }
            java.lang.String r3 = r3.getType(r11)     // Catch:{ Exception -> 0x045f }
            if (r3 == 0) goto L_0x045f
            boolean r3 = android.provider.DocumentsContract.isDocumentUri(r10, r11)
            if (r3 == 0) goto L_0x01be
            java.lang.String r3 = android.provider.DocumentsContract.getDocumentId(r11)
            if (r3 != 0) goto L_0x0060
        L_0x005d:
            r3 = r2
            goto L_0x01b9
        L_0x0060:
            java.lang.String r4 = r11.getAuthority()
            if (r4 != 0) goto L_0x0067
            goto L_0x005d
        L_0x0067:
            int r5 = r4.hashCode()
            r6 = 320699453(0x131d7c3d, float:1.987744E-27)
            if (r5 == r6) goto L_0x0170
            r6 = 6
            r7 = 2
            r8 = 596745902(0x23919eae, float:1.5788135E-17)
            java.lang.String r9 = ":"
            if (r5 == r8) goto L_0x00ff
            r8 = 1734583286(0x6763a3f6, float:1.07500174E24)
            if (r5 == r8) goto L_0x0080
            goto L_0x0178
        L_0x0080:
            java.lang.String r5 = "com.android.providers.media.documents"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x008a
            goto L_0x0178
        L_0x008a:
            java.lang.String[] r4 = new java.lang.String[]{r9}
            java.util.List r3 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO(r3, r4, r1, r6)
            int r4 = r3.size()
            if (r4 >= r7) goto L_0x0099
            goto L_0x005d
        L_0x0099:
            java.lang.Object r4 = r3.get(r1)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r3.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            int r5 = r4.length()
            if (r5 != 0) goto L_0x00ac
            goto L_0x00b2
        L_0x00ac:
            int r5 = r3.length()
            if (r5 != 0) goto L_0x00b3
        L_0x00b2:
            goto L_0x005d
        L_0x00b3:
            int r5 = r4.hashCode()
            r6 = 93166550(0x58d9bd6, float:1.3316821E-35)
            if (r5 == r6) goto L_0x00df
            r6 = 100313435(0x5faa95b, float:2.3572098E-35)
            if (r5 == r6) goto L_0x00d3
            r6 = 112202875(0x6b0147b, float:6.6233935E-35)
            if (r5 == r6) goto L_0x00c7
            goto L_0x00e7
        L_0x00c7:
            java.lang.String r5 = "video"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x00d0
            goto L_0x00e7
        L_0x00d0:
            android.net.Uri r4 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI
            goto L_0x00f0
        L_0x00d3:
            java.lang.String r5 = "image"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x00dc
            goto L_0x00e7
        L_0x00dc:
            android.net.Uri r4 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            goto L_0x00f0
        L_0x00df:
            java.lang.String r5 = "audio"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x00ee
        L_0x00e7:
            java.lang.String r4 = "external"
            android.net.Uri r4 = android.provider.MediaStore.Files.getContentUri(r4)
            goto L_0x00f0
        L_0x00ee:
            android.net.Uri r4 = android.provider.MediaStore.Audio.Media.EXTERNAL_CONTENT_URI
        L_0x00f0:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)
            java.lang.String r5 = "_id=?"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            java.lang.String r3 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoOO(r10, r4, r5, r3)
            goto L_0x01b9
        L_0x00ff:
            java.lang.String r5 = "com.android.externalstorage.documents"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0109
            goto L_0x0178
        L_0x0109:
            java.lang.String[] r4 = new java.lang.String[]{r9}
            java.util.List r3 = oOOO0O0O.oO0oOo00.OooOO0.o0000OO(r3, r4, r1, r6)
            int r4 = r3.size()
            if (r4 >= r7) goto L_0x0119
            goto L_0x005d
        L_0x0119:
            java.lang.Object r4 = r3.get(r1)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r3.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            int r5 = r4.length()
            if (r5 != 0) goto L_0x012c
            goto L_0x0132
        L_0x012c:
            int r5 = r3.length()
            if (r5 != 0) goto L_0x0134
        L_0x0132:
            goto L_0x005d
        L_0x0134:
            java.lang.String r5 = "primary"
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L_0x014a
            java.io.File r4 = android.os.Environment.getExternalStorageDirectory()
            if (r4 == 0) goto L_0x005d
            java.lang.String r4 = r4.getAbsolutePath()
            if (r4 != 0) goto L_0x0150
            goto L_0x005d
        L_0x014a:
            java.lang.String r5 = "/storage/"
            java.lang.String r4 = r5.concat(r4)
        L_0x0150:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            r4 = 47
            r5.append(r4)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            java.io.File r4 = new java.io.File
            r4.<init>(r3)
            boolean r4 = r4.exists()
            if (r4 == 0) goto L_0x005d
            goto L_0x01b9
        L_0x0170:
            java.lang.String r5 = "com.android.providers.downloads.documents"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x017a
        L_0x0178:
            goto L_0x005d
        L_0x017a:
            java.lang.String r4 = "raw:"
            boolean r4 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r3, r4, r1)
            if (r4 == 0) goto L_0x019e
            r4 = 4
            java.lang.String r3 = r3.substring(r4)
            java.lang.String r4 = "substring(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r4)
            int r4 = r3.length()
            if (r4 <= 0) goto L_0x005d
            java.io.File r4 = new java.io.File
            r4.<init>(r3)
            boolean r4 = r4.exists()
            if (r4 == 0) goto L_0x005d
            goto L_0x01b9
        L_0x019e:
            java.lang.String r4 = "content://downloads/public_downloads"
            android.net.Uri r4 = android.net.Uri.parse(r4)
            android.net.Uri r3 = android.net.Uri.withAppendedPath(r4, r3)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r3)
            android.content.ContentResolver r4 = r10.getContentResolver()     // Catch:{ Exception -> 0x005d }
            java.lang.String r4 = r4.getType(r3)     // Catch:{ Exception -> 0x005d }
            if (r4 == 0) goto L_0x005d
            java.lang.String r3 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoOO(r10, r3, r2, r2)
        L_0x01b9:
            if (r3 == 0) goto L_0x01be
        L_0x01bb:
            r11 = r3
            goto L_0x0460
        L_0x01be:
            java.lang.String r3 = r11.getAuthority()
            java.lang.String r4 = "media"
            boolean r3 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r3, r4)
            if (r3 == 0) goto L_0x01d1
            java.lang.String r3 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.OooOoOO(r10, r11, r2, r2)
            if (r3 == 0) goto L_0x01d1
            goto L_0x01bb
        L_0x01d1:
            java.lang.String r3 = "_data"
            java.lang.String r4 = r11.getAuthority()
            boolean r4 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0o(r4)
            if (r4 == 0) goto L_0x01df
        L_0x01dd:
            r6 = r2
            goto L_0x0238
        L_0x01df:
            android.database.Cursor r4 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.o000oOoO(r10, r11)
            if (r4 != 0) goto L_0x01e6
            goto L_0x01dd
        L_0x01e6:
            java.io.Closeable r4 = (java.io.Closeable) r4
            r5 = r4
            android.database.Cursor r5 = (android.database.Cursor) r5     // Catch:{ all -> 0x022f }
            boolean r6 = r5.moveToFirst()     // Catch:{ all -> 0x022f }
            if (r6 != 0) goto L_0x01f5
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r4, r2)
            goto L_0x01dd
        L_0x01f5:
            java.lang.String[] r3 = new java.lang.String[]{r3, r3}     // Catch:{ all -> 0x022f }
            java.util.List r3 = oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(r3)     // Catch:{ all -> 0x022f }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x022f }
        L_0x0201:
            boolean r6 = r3.hasNext()     // Catch:{ all -> 0x022f }
            if (r6 == 0) goto L_0x0232
            java.lang.Object r6 = r3.next()     // Catch:{ all -> 0x022f }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x022f }
            int r6 = r5.getColumnIndex(r6)     // Catch:{ all -> 0x022f }
            if (r6 < 0) goto L_0x0201
            java.lang.String r6 = r5.getString(r6)     // Catch:{ all -> 0x022f }
            if (r6 == 0) goto L_0x0201
            int r7 = r6.length()     // Catch:{ all -> 0x022f }
            if (r7 != 0) goto L_0x0220
            goto L_0x0201
        L_0x0220:
            java.io.File r7 = new java.io.File     // Catch:{ all -> 0x022f }
            r7.<init>(r6)     // Catch:{ all -> 0x022f }
            boolean r7 = r7.exists()     // Catch:{ all -> 0x022f }
            if (r7 == 0) goto L_0x0201
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r4, r2)
            goto L_0x0238
        L_0x022f:
            r11 = move-exception
            goto L_0x0459
        L_0x0232:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x022f }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r4, r2)
            goto L_0x01dd
        L_0x0238:
            if (r6 == 0) goto L_0x023d
            r11 = r6
            goto L_0x0460
        L_0x023d:
            java.lang.String r3 = r11.getAuthority()
            boolean r3 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0o(r3)
            java.lang.String r4 = "shared_file_"
            java.lang.String r5 = "tmp"
            r6 = 46
            if (r3 == 0) goto L_0x027b
            android.content.ContentResolver r3 = r10.getContentResolver()     // Catch:{ Exception -> 0x0256 }
            java.lang.String r3 = r3.getType(r11)     // Catch:{ Exception -> 0x0256 }
            goto L_0x0257
        L_0x0256:
            r3 = r2
        L_0x0257:
            java.lang.String r3 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo000(r3)
            if (r3 != 0) goto L_0x025e
            goto L_0x025f
        L_0x025e:
            r5 = r3
        L_0x025f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r4)
            int r4 = r11.hashCode()
            int r4 = java.lang.Math.abs(r4)
            r3.append(r4)
            r3.append(r6)
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            goto L_0x032b
        L_0x027b:
            android.database.Cursor r3 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.o000oOoO(r10, r11)
            if (r3 == 0) goto L_0x02a8
            java.io.Closeable r3 = (java.io.Closeable) r3
            r7 = r3
            android.database.Cursor r7 = (android.database.Cursor) r7     // Catch:{ all -> 0x0299 }
            boolean r8 = r7.moveToFirst()     // Catch:{ all -> 0x0299 }
            if (r8 == 0) goto L_0x029b
            java.lang.String r8 = "_display_name"
            int r8 = r7.getColumnIndex(r8)     // Catch:{ all -> 0x0299 }
            if (r8 < 0) goto L_0x029b
            java.lang.String r7 = r7.getString(r8)     // Catch:{ all -> 0x0299 }
            goto L_0x029c
        L_0x0299:
            r11 = move-exception
            goto L_0x02a2
        L_0x029b:
            r7 = r2
        L_0x029c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0299 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r3, r2)
            goto L_0x02a9
        L_0x02a2:
            throw r11     // Catch:{ all -> 0x02a3 }
        L_0x02a3:
            r0 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r3, r11)
            throw r0
        L_0x02a8:
            r7 = r2
        L_0x02a9:
            android.content.ContentResolver r3 = r10.getContentResolver()     // Catch:{ Exception -> 0x02b2 }
            java.lang.String r3 = r3.getType(r11)     // Catch:{ Exception -> 0x02b2 }
            goto L_0x02b3
        L_0x02b2:
            r3 = r2
        L_0x02b3:
            java.lang.String r3 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo000(r3)
            if (r7 == 0) goto L_0x030d
            int r8 = r7.length()
            if (r8 != 0) goto L_0x02c0
            goto L_0x030d
        L_0x02c0:
            boolean r4 = oOOO0O0O.oO0oOo00.OooOO0.o0OO00O(r7, r6)
            if (r4 == 0) goto L_0x02f6
            java.lang.String r4 = oOOO0O0O.oO0oOo00.OooOO0.o0000o0(r6, r7, r7)
            java.util.Locale r5 = java.util.Locale.ROOT
            java.lang.String r4 = r4.toLowerCase(r5)
            java.lang.String r5 = "toLowerCase(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r5)
            if (r3 == 0) goto L_0x02f4
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto L_0x02f4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = oOOO0O0O.oO0oOo00.OooOO0.o0000oO0(r7, r6)
            r4.append(r5)
            r4.append(r6)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            goto L_0x032b
        L_0x02f4:
            r3 = r7
            goto L_0x032b
        L_0x02f6:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r7)
            r4.append(r6)
            if (r3 != 0) goto L_0x0304
            goto L_0x0305
        L_0x0304:
            r5 = r3
        L_0x0305:
            r4.append(r5)
            java.lang.String r3 = r4.toString()
            goto L_0x032b
        L_0x030d:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r4)
            int r4 = r11.hashCode()
            int r4 = java.lang.Math.abs(r4)
            r7.append(r4)
            r7.append(r6)
            if (r3 != 0) goto L_0x0323
            goto L_0x0324
        L_0x0323:
            r5 = r3
        L_0x0324:
            r7.append(r5)
            java.lang.String r3 = r7.toString()
        L_0x032b:
            java.io.File r4 = new java.io.File
            java.io.File r5 = r10.getCacheDir()
            java.lang.String r6 = "shared_documents"
            r4.<init>(r5, r6)
            boolean r5 = r4.exists()
            if (r5 != 0) goto L_0x0344
            boolean r5 = r4.mkdirs()
            if (r5 != 0) goto L_0x0344
            goto L_0x045f
        L_0x0344:
            java.io.File r5 = new java.io.File
            r5.<init>(r4, r3)
            java.lang.String r3 = r11.getAuthority()
            boolean r3 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0o(r3)
            r6 = -1
            if (r3 == 0) goto L_0x0356
            goto L_0x0385
        L_0x0356:
            android.database.Cursor r3 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.o000oOoO(r10, r11)
            if (r3 == 0) goto L_0x0385
            java.io.Closeable r3 = (java.io.Closeable) r3
            r4 = r3
            android.database.Cursor r4 = (android.database.Cursor) r4     // Catch:{ all -> 0x0377 }
            boolean r8 = r4.moveToFirst()     // Catch:{ all -> 0x0377 }
            if (r8 == 0) goto L_0x0379
            java.lang.String r8 = "_size"
            int r8 = r4.getColumnIndex(r8)     // Catch:{ all -> 0x0377 }
            if (r8 < 0) goto L_0x0379
            long r6 = r4.getLong(r8)     // Catch:{ all -> 0x0377 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r3, r2)
            goto L_0x0385
        L_0x0377:
            r11 = move-exception
            goto L_0x037f
        L_0x0379:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0377 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r3, r2)
            goto L_0x0385
        L_0x037f:
            throw r11     // Catch:{ all -> 0x0380 }
        L_0x0380:
            r0 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r3, r11)
            throw r0
        L_0x0385:
            boolean r3 = r5.exists()
            if (r3 == 0) goto L_0x039f
            r3 = 0
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x039f
            long r3 = r5.length()
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 != 0) goto L_0x039f
            java.lang.String r11 = r5.getAbsolutePath()
            goto L_0x0460
        L_0x039f:
            java.lang.String r3 = r11.getAuthority()
            boolean r3 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0o(r3)
            if (r3 == 0) goto L_0x03ab
        L_0x03a9:
            r11 = r2
            goto L_0x03b3
        L_0x03ab:
            android.content.ContentResolver r3 = r10.getContentResolver()     // Catch:{ Exception -> 0x03a9 }
            java.io.InputStream r11 = r3.openInputStream(r11)     // Catch:{ Exception -> 0x03a9 }
        L_0x03b3:
            if (r11 != 0) goto L_0x03b7
            goto L_0x045f
        L_0x03b7:
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x03fb, all -> 0x03f9 }
            r3.<init>(r5)     // Catch:{ Exception -> 0x03fb, all -> 0x03f9 }
            r4 = 8192(0x2000, float:1.14794E-41)
            byte[] r4 = new byte[r4]     // Catch:{ Exception -> 0x03fc }
        L_0x03c0:
            int r6 = r11.read(r4)     // Catch:{ Exception -> 0x03fc }
            r7 = -1
            if (r6 == r7) goto L_0x03ce
            r3.write(r4, r1, r6)     // Catch:{ Exception -> 0x03fc }
            goto L_0x03c0
        L_0x03cb:
            r0 = move-exception
            r2 = r3
            goto L_0x042f
        L_0x03ce:
            r3.flush()     // Catch:{ Exception -> 0x03fc }
            java.lang.String r4 = r5.getAbsolutePath()     // Catch:{ Exception -> 0x03fc }
            r11.close()     // Catch:{ all -> 0x03de }
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x03de }
            kotlin.Result.m4391constructorimpl(r11)     // Catch:{ all -> 0x03de }
            goto L_0x03e6
        L_0x03de:
            r11 = move-exception
            kotlin.Result$Failure r11 = kotlin.Wja3o2vx62.HISPj7KHQ7(r11)
            kotlin.Result.m4391constructorimpl(r11)
        L_0x03e6:
            r3.close()     // Catch:{ all -> 0x03ef }
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x03ef }
            kotlin.Result.m4391constructorimpl(r11)     // Catch:{ all -> 0x03ef }
            goto L_0x03f7
        L_0x03ef:
            r11 = move-exception
            kotlin.Result$Failure r11 = kotlin.Wja3o2vx62.HISPj7KHQ7(r11)
            kotlin.Result.m4391constructorimpl(r11)
        L_0x03f7:
            r11 = r4
            goto L_0x0460
        L_0x03f9:
            r0 = move-exception
            goto L_0x042f
        L_0x03fb:
            r3 = r2
        L_0x03fc:
            boolean r4 = r5.exists()     // Catch:{ all -> 0x03cb }
            if (r4 == 0) goto L_0x0405
            r5.delete()     // Catch:{ all -> 0x03cb }
        L_0x0405:
            r11.close()     // Catch:{ all -> 0x040e }
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x040e }
            kotlin.Result.m4391constructorimpl(r11)     // Catch:{ all -> 0x040e }
            goto L_0x0416
        L_0x040e:
            r11 = move-exception
            kotlin.Result$Failure r11 = kotlin.Wja3o2vx62.HISPj7KHQ7(r11)
            kotlin.Result.m4391constructorimpl(r11)
        L_0x0416:
            if (r3 == 0) goto L_0x045f
            r3.close()     // Catch:{ all -> 0x0422 }
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0422 }
            java.lang.Object r11 = kotlin.Result.m4391constructorimpl(r11)     // Catch:{ all -> 0x0422 }
            goto L_0x042b
        L_0x0422:
            r11 = move-exception
            kotlin.Result$Failure r11 = kotlin.Wja3o2vx62.HISPj7KHQ7(r11)
            java.lang.Object r11 = kotlin.Result.m4391constructorimpl(r11)
        L_0x042b:
            kotlin.Result.m4390boximpl(r11)
            goto L_0x045f
        L_0x042f:
            r11.close()     // Catch:{ all -> 0x0438 }
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0438 }
            kotlin.Result.m4391constructorimpl(r11)     // Catch:{ all -> 0x0438 }
            goto L_0x0440
        L_0x0438:
            r11 = move-exception
            kotlin.Result$Failure r11 = kotlin.Wja3o2vx62.HISPj7KHQ7(r11)
            kotlin.Result.m4391constructorimpl(r11)
        L_0x0440:
            if (r2 == 0) goto L_0x0458
            r2.close()     // Catch:{ all -> 0x044c }
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x044c }
            java.lang.Object r11 = kotlin.Result.m4391constructorimpl(r11)     // Catch:{ all -> 0x044c }
            goto L_0x0455
        L_0x044c:
            r11 = move-exception
            kotlin.Result$Failure r11 = kotlin.Wja3o2vx62.HISPj7KHQ7(r11)
            java.lang.Object r11 = kotlin.Result.m4391constructorimpl(r11)
        L_0x0455:
            kotlin.Result.m4390boximpl(r11)
        L_0x0458:
            throw r0
        L_0x0459:
            throw r11     // Catch:{ all -> 0x045a }
        L_0x045a:
            r0 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r4, r11)
            throw r0
        L_0x045f:
            r11 = r2
        L_0x0460:
            r10.filePath = r11
            com.grow.common.utilities.ads.AdModuleController$Companion r11 = com.grow.common.utilities.ads.AdModuleController.Companion
            com.grow.common.utilities.ads.AdModuleController r11 = r11.with()
            r11.setControlOnPreventOpenAdForSystemDialogAndShare(r0)
            com.pdf.read.view.pdfreader.pdfviewer.editor.activities.DefaultRedirectionActivity$onCreate$1 r11 = new com.pdf.read.view.pdfreader.pdfviewer.editor.activities.DefaultRedirectionActivity$onCreate$1
            r11.<init>(r2)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0oo(r10, r11)
            java.lang.String r11 = r10.filePath
            if (r11 == 0) goto L_0x04fb
            int r3 = oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.HISPj7KHQ7
            r3 = 2131953001(0x7f130569, float:1.954246E38)
            java.lang.String r4 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r3, r10)
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            java.lang.Object r4 = oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.Wja3o2vx62(r5, r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L_0x048f
            goto L_0x04bf
        L_0x048f:
            java.lang.String r3 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r3, r10)
            oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.eyd3OXAZgV(r5, r3)
            java.io.File r3 = new java.io.File
            r3.<init>(r11)
            java.lang.String r4 = r3.getName()
            java.lang.String r6 = "getName(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r6)
            java.lang.String r6 = "pdf_reader_demo"
            boolean r0 = oOOO0O0O.oO0oOo00.OooOO0.o0Oo0oo(r4, r6, r0)
            java.lang.String r3 = oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo0(r3)
            java.lang.String r3 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.Oooo000(r3)
            boolean r3 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.OoooO0O(r10, r3)
            if (r0 == 0) goto L_0x04ba
            r10.filePath = r2
        L_0x04ba:
            if (r0 == 0) goto L_0x04bf
            if (r3 == 0) goto L_0x04bf
            goto L_0x04c0
        L_0x04bf:
            r11 = r2
        L_0x04c0:
            if (r11 == 0) goto L_0x04fb
            java.io.File r0 = new java.io.File
            r0.<init>(r11)
            java.lang.String r11 = oOOO0O0O.oO0oO.OyIbF7L6XB.Oooo0(r0)
            r0 = 2131953002(0x7f13056a, float:1.9542463E38)
            java.lang.String r3 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r0, r10)
            java.lang.Object r3 = oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.Wja3o2vx62(r5, r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L_0x04f1
            java.lang.String r0 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r0, r10)
            oOOO0O0O.oO0OOooo.C7893HISPj7KHQ7.eyd3OXAZgV(r5, r0)
            r0 = 2131952348(0x7f1302dc, float:1.9541136E38)
            java.lang.String r0 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r0, r10)
            java.lang.String r11 = r0.concat(r11)
            goto L_0x04f8
        L_0x04f1:
            r11 = 2131952330(0x7f1302ca, float:1.95411E38)
            java.lang.String r11 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r11, r10)
        L_0x04f8:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o(r2, r11)
        L_0x04fb:
            java.lang.String r11 = "DefaultRedirectionActivity"
            java.lang.String r0 = "Notification dismissed for file: "
            android.content.Intent r3 = r10.getIntent()
            java.lang.String r4 = "KEY_SELECTED_FILE_URI"
            java.lang.String r3 = r3.getStringExtra(r4)
            if (r3 == 0) goto L_0x0531
            java.lang.String r5 = "notification"
            java.lang.Object r5 = r10.getSystemService(r5)     // Catch:{ Exception -> 0x0527 }
            java.lang.String r6 = "null cannot be cast to non-null type android.app.NotificationManager"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r5, r6)     // Catch:{ Exception -> 0x0527 }
            android.app.NotificationManager r5 = (android.app.NotificationManager) r5     // Catch:{ Exception -> 0x0527 }
            int r6 = r3.hashCode()     // Catch:{ Exception -> 0x0527 }
            r5.cancel(r6)     // Catch:{ Exception -> 0x0527 }
            java.lang.String r0 = r0.concat(r3)     // Catch:{ Exception -> 0x0527 }
            android.util.Log.d(r11, r0)     // Catch:{ Exception -> 0x0527 }
            goto L_0x0531
        L_0x0527:
            r0 = move-exception
            java.lang.String r5 = "Failed to dismiss notification for file: "
            java.lang.String r3 = r5.concat(r3)
            android.util.Log.e(r11, r3, r0)
        L_0x0531:
            com.grow.common.utilities.ads.AdModuleController$Companion r11 = com.grow.common.utilities.ads.AdModuleController.Companion
            com.grow.common.utilities.ads.AdModuleController r11 = r11.with()
            r11.clearAdsCacheMap()
            com.moloco.sdk.acm.db.eyd3OXAZgV r11 = new com.moloco.sdk.acm.db.eyd3OXAZgV
            r0 = 14
            r11.<init>(r10, r0)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.eyd3OXAZgV.eyd3OXAZgV(r10, r11)
            android.content.Intent r11 = r10.getIntent()
            java.lang.String r0 = "is_from_notification"
            boolean r11 = r11.getBooleanExtra(r0, r1)
            if (r11 == 0) goto L_0x055a
            r11 = 2131952269(0x7f13028d, float:1.9540976E38)
            java.lang.String r11 = oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooOo0o(r11, r10)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO0o(r2, r11)
        L_0x055a:
            android.content.Intent r11 = new android.content.Intent
            java.lang.Class<com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity> r0 = com.pdf.read.view.pdfreader.pdfviewer.editor.activities.HomeActivity.class
            r11.<init>(r10, r0)
            r0 = 268468224(0x10008000, float:2.5342157E-29)
            r11.addFlags(r0)
            android.content.Intent r0 = r10.getIntent()
            java.lang.String r0 = r0.getAction()
            java.lang.String r1 = "android.intent.action.CREATE_SHORTCUT"
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r1)
            java.lang.String r1 = "KEY_SELECTED_FILE_NAME"
            if (r0 == 0) goto L_0x05a6
            android.content.Intent r0 = r10.getIntent()
            java.lang.String r0 = r0.getAction()
            r11.setAction(r0)
            android.content.Intent r0 = r10.getIntent()
            android.net.Uri r0 = r0.getData()
            r11.setData(r0)
            android.content.Intent r0 = r10.getIntent()
            java.lang.String r0 = r0.getStringExtra(r4)
            r11.putExtra(r4, r0)
            android.content.Intent r0 = r10.getIntent()
            java.lang.String r0 = r0.getStringExtra(r1)
            r11.putExtra(r1, r0)
            goto L_0x05d1
        L_0x05a6:
            android.content.Intent r0 = r10.getIntent()
            java.lang.String r0 = r0.getAction()
            java.lang.String r2 = "android.intent.action.VIEW"
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r2)
            if (r0 == 0) goto L_0x05d1
            android.content.Intent r0 = r10.getIntent()
            java.lang.String r0 = r0.getAction()
            r11.setAction(r0)
            java.lang.String r0 = r10.filePath
            r11.putExtra(r4, r0)
            android.content.Intent r0 = r10.getIntent()
            java.lang.String r0 = r0.getStringExtra(r1)
            r11.putExtra(r1, r0)
        L_0x05d1:
            r10.startActivity(r11)
            r10.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pdf.read.view.pdfreader.pdfviewer.editor.activities.DefaultRedirectionActivity.onCreate(android.os.Bundle):void");
    }
}
