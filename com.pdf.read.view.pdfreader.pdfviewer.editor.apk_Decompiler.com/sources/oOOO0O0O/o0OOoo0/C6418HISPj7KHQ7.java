package oOOO0O0O.o0oOoo0;

import android.app.Activity;
import android.text.format.Formatter;
import com.itextpdf.text.pdf.PRStream;
import com.itextpdf.text.pdf.PdfName;
import com.itextpdf.text.pdf.PdfObject;
import com.itextpdf.text.pdf.cWbN6pumKk;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Pair;
import kotlin.Unit;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6384eyd3OXAZgV;
import oOOO0O0O.o0oOoo.C6414cWbN6pumKk;
import oOOO0O0O.o0oo00oO.C6474R7N8DF4OVS;
import oOOO0O0O.o0ooO0OO.o000000O;
import oOOO0O0O.o0ooO0OO.o00000O0;
import oOOO0O0O.o0ooOO0o.C6800HISPj7KHQ7;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOoo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6418HISPj7KHQ7 {
    @NotNull
    private final Activity activity;
    @NotNull
    private final C6414cWbN6pumKk callback;
    @Nullable
    private Long compressedFileLength;
    @Nullable
    private String compressedPDFPath;
    private final int compressionQuality = 50;
    private final ExecutorService executor;
    @NotNull
    private final String password;
    @NotNull
    private final String pdfPath;
    @Nullable
    private String reducedPercent;
    @Nullable
    private Long uncompressedFileLength;
    private int xrefSize;

    public C6418HISPj7KHQ7(Activity activity2, String str, String str2, C6474R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(activity2, "activity");
        C8255OooO0o0.OooOOO0(str, "pdfPath");
        C8255OooO0o0.OooOOO0(str2, "password");
        this.activity = activity2;
        this.pdfPath = str;
        this.password = str2;
        this.callback = r7n8df4ovs;
        this.executor = Executors.newSingleThreadExecutor();
    }

    public static Unit HISPj7KHQ7(File file, C6418HISPj7KHQ7 hISPj7KHQ7, Long l) {
        C6418HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        if (l == null || l.longValue() == -1) {
            hISPj7KHQ72.callback.onFailure(new Exception("File not scanned by Media Scanner"));
        } else {
            long longValue = l.longValue();
            String name = file.getName();
            C8255OooO0o0.OooOO0o(name, "getName(...)");
            String absolutePath = file.getAbsolutePath();
            C8255OooO0o0.OooOO0o(absolutePath, "getAbsolutePath(...)");
            C8255OooO0o0.OooOooo(hISPj7KHQ72.activity).insert(new MasterDocsEntity(longValue, name, absolutePath, file.isDirectory(), file.lastModified(), file.length(), OyIbF7L6XB.Oooo0(file), C8259OooOO0O.OooOoo(file), false, false, System.currentTimeMillis(), false, false, false, (MasterDocsEntity.AdContent) null, 24576, (C8263OyIbF7L6XB) null));
            hISPj7KHQ72.callback.HISPj7KHQ7(file, l.longValue());
        }
        return Unit.INSTANCE;
    }

    public static void Wja3o2vx62(C6418HISPj7KHQ7 hISPj7KHQ7) {
        try {
            hISPj7KHQ7.SJowARcXwM();
            hISPj7KHQ7.cWbN6pumKk();
        } catch (Exception e) {
            hISPj7KHQ7.callback.onFailure(e);
        }
    }

    public final void BsUTWEAMAI() {
        this.executor.execute(new C4299cWbN6pumKk(this, 19));
    }

    /* JADX WARNING: type inference failed for: r1v13, types: [oOOO0O0O.o0oOoOOo.Wja3o2vx62, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0094, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0098, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void DxDJysLV5r(com.itextpdf.text.pdf.PRStream r5) {
        /*
            r4 = this;
            oOOO0O0O.o0ooOooo.Wja3o2vx62 r0 = new oOOO0O0O.o0ooOooo.Wja3o2vx62     // Catch:{ Exception -> 0x0090 }
            r0.<init>(r5)     // Catch:{ Exception -> 0x0090 }
            oOOO0O0O.o0oOoOOo.Wja3o2vx62 r1 = oOOO0O0O.o0oOoOOo.C6382Wja3o2vx62.imageUtils     // Catch:{ Exception -> 0x0090 }
            if (r1 != 0) goto L_0x0013
            oOOO0O0O.o0oOoOOo.Wja3o2vx62 r1 = new oOOO0O0O.o0oOoOOo.Wja3o2vx62     // Catch:{ Exception -> 0x0090 }
            r1.<init>()     // Catch:{ Exception -> 0x0090 }
            oOOO0O0O.o0oOoOOo.C6382Wja3o2vx62.imageUtils = r1     // Catch:{ Exception -> 0x0090 }
        L_0x0013:
            oOOO0O0O.o0oOoOOo.Wja3o2vx62 r1 = oOOO0O0O.o0oOoOOo.C6382Wja3o2vx62.imageUtils     // Catch:{ Exception -> 0x0090 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r1)     // Catch:{ Exception -> 0x0090 }
            byte[] r0 = r0.Wja3o2vx62()     // Catch:{ Exception -> 0x0090 }
            java.lang.String r1 = "getImageAsBytes(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r1)     // Catch:{ Exception -> 0x0090 }
            android.graphics.Bitmap r0 = oOOO0O0O.o0oOoOOo.C6382Wja3o2vx62.BsUTWEAMAI(r0)     // Catch:{ Exception -> 0x0090 }
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch:{ Exception -> 0x0090 }
            r1.<init>()     // Catch:{ Exception -> 0x0090 }
            android.graphics.Bitmap$CompressFormat r2 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch:{ all -> 0x0092 }
            int r3 = r4.compressionQuality     // Catch:{ all -> 0x0092 }
            r0.compress(r2, r3, r1)     // Catch:{ all -> 0x0092 }
            byte[] r2 = r1.toByteArray()     // Catch:{ all -> 0x0092 }
            r3 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r3)     // Catch:{ Exception -> 0x0090 }
            r5.clear()     // Catch:{ Exception -> 0x0090 }
            r1 = 0
            r5.setData(r2, r1, r1)     // Catch:{ Exception -> 0x0090 }
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.TYPE     // Catch:{ Exception -> 0x0090 }
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.XOBJECT     // Catch:{ Exception -> 0x0090 }
            r5.put(r1, r2)     // Catch:{ Exception -> 0x0090 }
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.SUBTYPE     // Catch:{ Exception -> 0x0090 }
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.IMAGE     // Catch:{ Exception -> 0x0090 }
            r5.put(r1, r2)     // Catch:{ Exception -> 0x0090 }
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.FILTER     // Catch:{ Exception -> 0x0090 }
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.DCTDECODE     // Catch:{ Exception -> 0x0090 }
            r5.put(r1, r2)     // Catch:{ Exception -> 0x0090 }
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.WIDTH     // Catch:{ Exception -> 0x0090 }
            com.itextpdf.text.pdf.PdfNumber r2 = new com.itextpdf.text.pdf.PdfNumber     // Catch:{ Exception -> 0x0090 }
            int r3 = r0.getWidth()     // Catch:{ Exception -> 0x0090 }
            r2.<init>((int) r3)     // Catch:{ Exception -> 0x0090 }
            r5.put(r1, r2)     // Catch:{ Exception -> 0x0090 }
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.HEIGHT     // Catch:{ Exception -> 0x0090 }
            com.itextpdf.text.pdf.PdfNumber r2 = new com.itextpdf.text.pdf.PdfNumber     // Catch:{ Exception -> 0x0090 }
            int r3 = r0.getHeight()     // Catch:{ Exception -> 0x0090 }
            r2.<init>((int) r3)     // Catch:{ Exception -> 0x0090 }
            r5.put(r1, r2)     // Catch:{ Exception -> 0x0090 }
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.BITSPERCOMPONENT     // Catch:{ Exception -> 0x0090 }
            com.itextpdf.text.pdf.PdfNumber r2 = new com.itextpdf.text.pdf.PdfNumber     // Catch:{ Exception -> 0x0090 }
            r3 = 8
            r2.<init>((int) r3)     // Catch:{ Exception -> 0x0090 }
            r5.put(r1, r2)     // Catch:{ Exception -> 0x0090 }
            com.itextpdf.text.pdf.PdfName r1 = com.itextpdf.text.pdf.PdfName.COLORSPACE     // Catch:{ Exception -> 0x0090 }
            com.itextpdf.text.pdf.PdfName r2 = com.itextpdf.text.pdf.PdfName.DEVICERGB     // Catch:{ Exception -> 0x0090 }
            r5.put(r1, r2)     // Catch:{ Exception -> 0x0090 }
            boolean r5 = r0.isRecycled()     // Catch:{ Exception -> 0x0090 }
            if (r5 != 0) goto L_0x00a2
            r0.recycle()     // Catch:{ Exception -> 0x0090 }
            goto L_0x00a2
        L_0x0090:
            r5 = move-exception
            goto L_0x0099
        L_0x0092:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x0094 }
        L_0x0094:
            r0 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r1, r5)     // Catch:{ Exception -> 0x0090 }
            throw r0     // Catch:{ Exception -> 0x0090 }
        L_0x0099:
            java.lang.String r0 = oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7.OooO0OO()
            java.lang.String r1 = "Image compression failed"
            android.util.Log.e(r0, r1, r5)
        L_0x00a2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOoo0.C6418HISPj7KHQ7.DxDJysLV5r(com.itextpdf.text.pdf.PRStream):void");
    }

    public final void R7N8DF4OVS() {
        try {
            String str = this.compressedPDFPath;
            C8255OooO0o0.OooOO0(str);
            File file = new File(str);
            this.compressedFileLength = Long.valueOf(file.length());
            this.reducedPercent = eyd3OXAZgV();
            C6384eyd3OXAZgV instance = C6384eyd3OXAZgV.getInstance();
            Activity activity2 = this.activity;
            Long l = this.uncompressedFileLength;
            String formatShortFileSize = Formatter.formatShortFileSize(activity2, l != null ? l.longValue() : 0);
            C8255OooO0o0.OooOO0o(formatShortFileSize, "formatShortFileSize(...)");
            String o00oO0o = C8337OooOOo0.o00oO0o(formatShortFileSize, ",", ".", false);
            String str2 = this.reducedPercent;
            if (str2 == null) {
                str2 = "0%";
            }
            instance.setCompressData(new Pair(o00oO0o, str2));
            C8259OooOO0O.o00Oo0(this.activity, C8368OooOo0o.Oooo0o0(file), C6378HISPj7KHQ7.OooO0O0(), new C2516DxDJysLV5r(9, file, this));
        } catch (Exception e) {
            this.callback.onFailure(e);
        }
    }

    public final void SJowARcXwM() {
        File file = new File(this.pdfPath);
        if (file.exists()) {
            this.uncompressedFileLength = Long.valueOf(file.length());
            File file2 = new File(C6378HISPj7KHQ7.R7N8DF4OVS());
            if (!file2.exists()) {
                file2.mkdirs();
            }
            String name = file.getName();
            C8255OooO0o0.OooOO0o(name, "getName(...)");
            this.compressedPDFPath = new File(file2, OooOO0.o0000o(name, name).concat("-Compressed.pdf")).getAbsolutePath();
            try {
                String str = this.pdfPath;
                byte[] bytes = this.password.getBytes(eyd3OXAZgV.HISPj7KHQ7);
                C8255OooO0o0.OooOO0o(bytes, "getBytes(...)");
                o000000O o000000o = new o000000O(str, bytes);
                o000000O.OooOO0O = true;
                this.xrefSize = o000000o.BsUTWEAMAI.size();
                o000000o.R7N8DF4OVS();
                this.callback.getClass();
            } catch (Exception e) {
                this.callback.onFailure(e);
            }
        } else {
            throw new FileNotFoundException(C0810OooO0o.OooO0o("PDF file not found: ", this.pdfPath));
        }
    }

    public final void cWbN6pumKk() {
        try {
            String str = this.pdfPath;
            byte[] bytes = this.password.getBytes(eyd3OXAZgV.HISPj7KHQ7);
            C8255OooO0o0.OooOO0o(bytes, "getBytes(...)");
            o000000O o000000o = new o000000O(str, bytes);
            o000000O.OooOO0O = true;
            o00000O0 o00000o0 = new o00000O0(o000000o, new FileOutputStream(this.compressedPDFPath));
            int i = this.xrefSize;
            int i2 = 0;
            while (i2 < i && !Thread.currentThread().isInterrupted()) {
                PdfObject OooO0Oo = o000000o.OooO0Oo(i2);
                PRStream pRStream = null;
                PRStream pRStream2 = OooO0Oo instanceof PRStream ? (PRStream) OooO0Oo : null;
                if (pRStream2 != null) {
                    if (C8255OooO0o0.OooO0o(pRStream2.get(PdfName.SUBTYPE), PdfName.IMAGE)) {
                        pRStream = pRStream2;
                    }
                    if (pRStream != null) {
                        DxDJysLV5r(pRStream);
                    }
                }
                C6414cWbN6pumKk cwbn6pumkk = this.callback;
                i2++;
                int i3 = (i2 * 100) / this.xrefSize;
                cwbn6pumkk.getClass();
            }
            cWbN6pumKk cwbn6pumkk2 = o00000o0.HISPj7KHQ7;
            if (!cwbn6pumkk2.o000o0OO) {
                cwbn6pumkk2.o0000ooO = true;
                C6800HISPj7KHQ7 hISPj7KHQ7 = cwbn6pumkk2.o0000oO0;
                if ('5' > hISPj7KHQ7.eyd3OXAZgV) {
                    hISPj7KHQ7.HISPj7KHQ7('5');
                }
            }
            o00000o0.HISPj7KHQ7();
            o000000o.R7N8DF4OVS();
            R7N8DF4OVS();
        } catch (Exception e) {
            this.callback.onFailure(e);
        }
    }

    public final String eyd3OXAZgV() {
        Long l = this.uncompressedFileLength;
        long j = 0;
        if (l != null && l.longValue() == 0) {
            return "0%";
        }
        Long l2 = this.uncompressedFileLength;
        long longValue = l2 != null ? l2.longValue() : 0;
        Long l3 = this.compressedFileLength;
        double longValue2 = ((double) (longValue - (l3 != null ? l3.longValue() : 0))) * 100.0d;
        Long l4 = this.uncompressedFileLength;
        if (l4 != null) {
            j = l4.longValue();
        }
        return OooOOO0.DxDJysLV5r((int) (longValue2 / ((double) j)), "%");
    }
}
