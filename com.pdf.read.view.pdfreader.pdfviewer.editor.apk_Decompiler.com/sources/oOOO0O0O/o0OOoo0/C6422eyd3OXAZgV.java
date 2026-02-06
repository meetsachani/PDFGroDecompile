package oOOO0O0O.o0oOoo0;

import android.app.Activity;
import android.graphics.Bitmap;
import android.media.ExifInterface;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7;
import com.tom_roush.pdfbox.pdmodel.PDPageContentStream$AppendMode;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import oOOO0O0O.o00OoOo.C2516DxDJysLV5r;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oOoOOo.C6378HISPj7KHQ7;
import oOOO0O0O.o0oOoOOo.C6382Wja3o2vx62;
import oOOO0O0O.o0oOoo.C6414cWbN6pumKk;
import oOOO0O0O.o0oo00oO.C6474R7N8DF4OVS;
import oOOO0O0O.oO00OoO0.Wja3o2vx62;
import oOOO0O0O.oO00Ooo.C7378BsUTWEAMAI;
import oOOO0O0O.oO00Ooo.C7384R7N8DF4OVS;
import oOOO0O0O.oO00Ooo.C7386Wja3o2vx62;
import oOOO0O0O.oO00OooO.C7397cWbN6pumKk;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oOoo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6422eyd3OXAZgV {
    @NotNull
    private final Activity activity;
    @Nullable
    private final ArrayList<String> arrayListPhoto;
    @NotNull
    private final C6414cWbN6pumKk callback;
    @NotNull
    private final ExecutorService executor;
    @Nullable
    private String generatedPDFPath;
    @Nullable
    private final String newFileName;
    private int totalPages;

    public C6422eyd3OXAZgV(Activity activity2, String str, ArrayList arrayList, C6474R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(activity2, "activity");
        this.activity = activity2;
        this.newFileName = str;
        this.arrayListPhoto = arrayList;
        this.callback = r7n8df4ovs;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C8255OooO0o0.OooOO0o(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this.executor = newSingleThreadExecutor;
    }

    public static Unit HISPj7KHQ7(File file, C6422eyd3OXAZgV eyd3oxazgv, Long l) {
        C6422eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
        if (l != null) {
            long longValue = l.longValue();
            String name = file.getName();
            C8255OooO0o0.OooOO0o(name, "getName(...)");
            String absolutePath = file.getAbsolutePath();
            C8255OooO0o0.OooOO0o(absolutePath, "getAbsolutePath(...)");
            MasterDocsEntity masterDocsEntity = r1;
            MasterDocsEntity masterDocsEntity2 = new MasterDocsEntity(longValue, name, absolutePath, file.isDirectory(), file.lastModified(), file.length(), OyIbF7L6XB.Oooo0(file), C8259OooOO0O.OooOoo(file), false, false, System.currentTimeMillis(), false, false, false, (MasterDocsEntity.AdContent) null, 24576, (C8263OyIbF7L6XB) null);
            C8255OooO0o0.OooOooo(eyd3oxazgv2.activity).insert(masterDocsEntity);
            eyd3oxazgv2.callback.HISPj7KHQ7(file, l.longValue());
        } else {
            eyd3oxazgv2.callback.onFailure(new Exception("File not scanned by Media Scanner"));
        }
        return Unit.INSTANCE;
    }

    public static void Wja3o2vx62(C6422eyd3OXAZgV eyd3oxazgv) {
        HISPj7KHQ7.OooO0Oo(eyd3oxazgv.activity, "Photo to PDF conversion failed. Please try again.");
    }

    public static void eyd3OXAZgV(C6422eyd3OXAZgV eyd3oxazgv) {
        try {
            eyd3oxazgv.BsUTWEAMAI();
        } catch (Exception e) {
            e.printStackTrace();
            eyd3oxazgv.callback.onFailure(e);
        }
    }

    /* JADX WARNING: type inference failed for: r5v11, types: [oOOO0O0O.o0oOoOOo.Wja3o2vx62, java.lang.Object] */
    public final void BsUTWEAMAI() {
        C7386Wja3o2vx62 wja3o2vx62;
        this.callback.getClass();
        try {
            this.callback.getClass();
            String SJowARcXwM = C6378HISPj7KHQ7.SJowARcXwM();
            File file = new File(SJowARcXwM);
            this.generatedPDFPath = SJowARcXwM + this.newFileName + ".pdf";
            if (!file.exists()) {
                file.mkdirs();
            }
            Wja3o2vx62.HISPj7KHQ7(this.activity);
            wja3o2vx62 = new C7386Wja3o2vx62();
            ArrayList<String> arrayList = this.arrayListPhoto;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    String str = this.arrayListPhoto.get(i);
                    C8255OooO0o0.OooOO0o(str, "get(...)");
                    String str2 = str;
                    if (C6382Wja3o2vx62.imageUtils == null) {
                        C6382Wja3o2vx62.imageUtils = new Object();
                    }
                    C8255OooO0o0.OooOO0(C6382Wja3o2vx62.imageUtils);
                    Bitmap o0000oo = C5505OooOOO0.o0000oo(C6382Wja3o2vx62.DxDJysLV5r(str2), new ExifInterface(str2).getAttributeInt("Orientation", 0));
                    float width = (float) o0000oo.getWidth();
                    float height = (float) o0000oo.getHeight();
                    C7378BsUTWEAMAI bsUTWEAMAI = new C7378BsUTWEAMAI(new C7397cWbN6pumKk(width, height));
                    wja3o2vx62.Wja3o2vx62(bsUTWEAMAI);
                    oOOO0O0O.oO00o0.HISPj7KHQ7 OooO0oo = OooO0O0.OooO0oo(wja3o2vx62, o0000oo);
                    C7384R7N8DF4OVS r7n8df4ovs = new C7384R7N8DF4OVS(wja3o2vx62, bsUTWEAMAI, PDPageContentStream$AppendMode.APPEND);
                    r7n8df4ovs.Wja3o2vx62(OooO0oo, width, height);
                    r7n8df4ovs.close();
                    o0000oo.recycle();
                    ArrayList<String> arrayList2 = this.arrayListPhoto;
                    if (arrayList2 != null) {
                        String valueOf = String.valueOf(((i + 1) * 100) / arrayList2.size());
                        C6414cWbN6pumKk cwbn6pumkk = this.callback;
                        Integer.parseInt(valueOf);
                        cwbn6pumkk.getClass();
                    }
                }
                wja3o2vx62.OooOOOo(new File(this.generatedPDFPath));
                wja3o2vx62.close();
            }
            if (C3595DxDJysLV5r.OooOOO0(this.generatedPDFPath)) {
                File file2 = new File(String.valueOf(this.generatedPDFPath));
                if (!file2.exists() || file2.isDirectory()) {
                    this.callback.onFailure(new Exception("Output file was corrupted"));
                } else {
                    C8259OooOO0O.o00Oo0(this.activity, C8368OooOo0o.Oooo0o0(file2), C6378HISPj7KHQ7.OooO0O0(), new C2516DxDJysLV5r(10, file2, this));
                }
            } else {
                this.callback.onFailure(new Exception("Output file path was null or empty"));
            }
        } catch (Exception unused) {
            this.activity.runOnUiThread(new C6420Wja3o2vx62(this, 1));
        } catch (Throwable th) {
            wja3o2vx62.close();
            throw th;
        }
    }

    public final void DxDJysLV5r() {
        this.executor.execute(new C6420Wja3o2vx62(this, 0));
    }

    public final void R7N8DF4OVS() {
        this.executor.shutdownNow();
    }
}
