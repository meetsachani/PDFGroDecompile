package com.artifex.mupdfdemo;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.artifex.mupdfdemo.FilePicker;
import com.artifex.utils.PdfBitmap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class MuPDFPageAdapter extends BaseAdapter {
    private final Context mContext;
    public final MuPDFCore mCore;
    private final FilePicker.FilePickerSupport mFilePickerSupport;
    public final SparseArray<PointF> mPageSizes = new SparseArray<>();
    private int numSignature;
    private final SparseArray<MuPDFPageView> pages = new SparseArray<>();
    private Collection<PdfBitmap> pdfBitmapList;

    public MuPDFPageAdapter(Context context, FilePicker.FilePickerSupport filePickerSupport, MuPDFCore muPDFCore) {
        this.mContext = context;
        this.mFilePickerSupport = filePickerSupport;
        this.mCore = muPDFCore;
    }

    public void addBitmap(PdfBitmap pdfBitmap) {
        if (pdfBitmap.getType() == PdfBitmap.Type.SIGNATURE) {
            this.numSignature++;
        }
        getPdfBitmapList().add(pdfBitmap);
    }

    public void addBitmaps(Set<PdfBitmap> set) {
        if (set != null) {
            for (PdfBitmap addBitmap : set) {
                addBitmap(addBitmap);
            }
        }
    }

    public int getCount() {
        return this.mCore.countPages();
    }

    public Object getItem(int i) {
        return this.pages.get(i);
    }

    public long getItemId(int i) {
        return 0;
    }

    public int getNumSignature() {
        return this.numSignature;
    }

    public Collection<PdfBitmap> getPdfBitmapList() {
        if (this.pdfBitmapList == null) {
            this.pdfBitmapList = new HashSet();
        }
        return this.pdfBitmapList;
    }

    public View getView(final int i, View view, ViewGroup viewGroup) {
        final MuPDFPageView muPDFPageView;
        if (this.pages.get(i) == null) {
            muPDFPageView = new MuPDFPageView(this.mContext, this.mFilePickerSupport, this.mCore, new Point(viewGroup.getWidth(), viewGroup.getHeight()), this);
            this.pages.put(i, muPDFPageView);
        } else {
            muPDFPageView = this.pages.get(i);
        }
        if (this.pages.size() > 3 && i > 1) {
            MuPDFPageView muPDFPageView2 = this.pages.get(i - 2);
            if (muPDFPageView2 != null) {
                SparseArray<MuPDFPageView> sparseArray = this.pages;
                sparseArray.removeAt(sparseArray.indexOfValue(muPDFPageView2));
            }
            MuPDFPageView muPDFPageView3 = this.pages.get(i + 2);
            if (muPDFPageView3 != null) {
                SparseArray<MuPDFPageView> sparseArray2 = this.pages;
                sparseArray2.removeAt(sparseArray2.indexOfValue(muPDFPageView3));
            }
        }
        PointF pointF = this.mPageSizes.get(i);
        if (pointF != null) {
            muPDFPageView.setPage(i, pointF);
        } else {
            muPDFPageView.blank(i);
            new AsyncTask<Void, Void, PointF>() {
                public PointF doInBackground(Void... voidArr) {
                    return MuPDFPageAdapter.this.mCore.getPageSize(i);
                }

                public void onPostExecute(PointF pointF) {
                    super.onPostExecute(pointF);
                    MuPDFPageAdapter.this.mPageSizes.put(i, pointF);
                    int page = muPDFPageView.getPage();
                    int i = i;
                    if (page == i) {
                        muPDFPageView.setPage(i, pointF);
                    }
                }
            }.execute((Params[]) new Void[]{null});
        }
        return muPDFPageView;
    }

    public void setNumSignature(int i) {
        this.numSignature = i;
    }

    public void setPdfBitmapList(Collection<PdfBitmap> collection) {
        this.pdfBitmapList = collection;
    }
}
