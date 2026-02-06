package oOOO0O0O.o0oOoOOo;

import android.app.Application;
import android.webkit.WebView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.Pair;
import oOOO0O0O.o0oooooO.C7146HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oOoOOo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C6384eyd3OXAZgV extends BaseApplication {
    private static ArrayList<MasterDocsEntity> arrayListAll;
    private static ArrayList<MasterDocsEntity> arrayListMerge;
    private static ArrayList<C7146HISPj7KHQ7> arrayPdfToImage;
    private static ArrayList<String> arrayPhoto;
    private static ArrayList<Integer> arraySplit;
    private static Pair<String, String> compressData;
    private static C6384eyd3OXAZgV mInstance;

    public static C6384eyd3OXAZgV getInstance() {
        return mInstance;
    }

    public void clearArrayListMerge() {
        arrayListMerge.clear();
    }

    public void clearArrayListSplit() {
        arraySplit.clear();
    }

    public void clearSelectedImages() {
        arrayPhoto.clear();
    }

    public ArrayList<MasterDocsEntity> getArrayListMerge() {
        return arrayListMerge;
    }

    public ArrayList<Integer> getArrayListSplit() {
        return arraySplit;
    }

    public ArrayList<C7146HISPj7KHQ7> getArraylistPdfToImage() {
        return arrayPdfToImage;
    }

    public Pair<String, String> getCompressData() {
        return compressData;
    }

    public ArrayList<String> getSelectedImages() {
        return arrayPhoto;
    }

    public void onCreate() {
        super.onCreate();
        if (mInstance == null) {
            synchronized (C6384eyd3OXAZgV.class) {
                synchronized (C6384eyd3OXAZgV.class) {
                    mInstance = this;
                }
            }
        }
        arrayListAll = new ArrayList<>();
        arrayListMerge = new ArrayList<>();
        arraySplit = new ArrayList<>();
        arrayPhoto = new ArrayList<>();
        String processName = Application.getProcessName();
        if (processName != null && !Objects.equals(getPackageName(), processName)) {
            WebView.setDataDirectorySuffix(processName);
        }
    }

    public void setArraylistPdfToImage(ArrayList<C7146HISPj7KHQ7> arrayList) {
        arrayPdfToImage = arrayList;
    }

    public void setArraylistSplit(ArrayList<Integer> arrayList) {
        arraySplit = arrayList;
    }

    public void setCompressData(Pair<String, String> pair) {
        compressData = pair;
    }

    public void setMergePdfList(ArrayList<MasterDocsEntity> arrayList) {
        arrayListMerge = arrayList;
    }

    public void setSelectedImages(ArrayList<String> arrayList) {
        arrayPhoto = arrayList;
    }
}
