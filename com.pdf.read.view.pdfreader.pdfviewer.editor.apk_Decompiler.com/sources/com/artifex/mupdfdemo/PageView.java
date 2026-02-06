package com.artifex.mupdfdemo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.artifex.mupdfdemo.Annotation;
import com.artifex.utils.DigitalizedEventCallback;
import com.artifex.utils.PdfBitmap;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public abstract class PageView extends ViewGroup {
    private static final int BACKGROUND_COLOR = -1;
    private static final int BOX_COLOR = -12303105;
    private static final int HIGHLIGHT_COLOR = -2145029460;
    private static final int INK_COLOR = -65536;
    private static final float INK_THICKNESS = 10.0f;
    private static final int LINK_COLOR = -2136182235;
    private static final int PROGRESS_DIALOG_DELAY = 200;
    private static final int SIGN_HEIGHT = 50;
    private static final int SIGN_WIDTH = 100;
    private static final String TAG = "PageView";
    private static DigitalizedEventCallback eventCallback = null;
    private static boolean flagPositions = true;
    private MuPDFCore core;
    public long drawingStartMillis = 0;
    /* access modifiers changed from: private */
    public boolean flagHQ = false;
    public boolean isMultiTouched = false;
    public Boolean isScaling = Boolean.FALSE;
    private MuPDFPageAdapter mAdapter;
    private Paint mBitmapPaint;
    /* access modifiers changed from: private */
    public ProgressBar mBusyIndicator;
    protected final Context mContext;
    private CancellableAsyncTask<Void, Void> mDrawEntire;
    private CancellableAsyncTask<Void, Void> mDrawPatch;
    public ArrayList<ArrayList<PointF>> mDrawing;
    /* access modifiers changed from: private */
    public ImageView mEntire;
    /* access modifiers changed from: private */
    public Bitmap mEntireBm;
    private Matrix mEntireMat;
    private AsyncTask<Void, Void, LinkInfo[]> mGetLinkInfo;
    private AsyncTask<Void, Void, TextWord[][]> mGetText;
    /* access modifiers changed from: private */
    public final Handler mHandler = new Handler();
    /* access modifiers changed from: private */
    public boolean mHighlightLinks;
    /* access modifiers changed from: private */
    public boolean mIsBlank;
    /* access modifiers changed from: private */
    public RectF mItemSelectBox;
    protected LinkInfo[] mLinks;
    public int mPageNumber;
    private Point mParentSize;
    /* access modifiers changed from: private */
    public ImageView mPatch;
    /* access modifiers changed from: private */
    public Rect mPatchArea;
    /* access modifiers changed from: private */
    public Bitmap mPatchBm;
    /* access modifiers changed from: private */
    public Point mPatchViewSize;
    /* access modifiers changed from: private */
    public RectF[] mSearchBoxes;
    /* access modifiers changed from: private */
    public View mSearchView;
    /* access modifiers changed from: private */
    public RectF mSelectBox;
    protected Point mSize;
    protected float mSourceScale;
    /* access modifiers changed from: private */
    public TextWord[][] mText;
    private PointF pdfSize;
    private PdfBitmap picturePdfBitmap;
    public long scalingEndMillis = 0;
    private Bitmap signBitmap;
    private Point signBitmapSize;

    public PageView(Context context, Point point, MuPDFPageAdapter muPDFPageAdapter) {
        super(context);
        this.mContext = context;
        flagPositions = true;
        this.mParentSize = point;
        setBackgroundColor(-1);
        this.mEntireMat = new Matrix();
        this.mAdapter = muPDFPageAdapter;
    }

    private PointF correctBugMuPdf(PointF pointF) {
        return new PointF(pointF.x / 2.0f, pointF.y / 2.0f);
    }

    /* access modifiers changed from: private */
    public void drawBitmaps(Canvas canvas, Point point, Rect rect) {
        Point point2 = point;
        Rect rect2 = rect;
        for (PdfBitmap next : this.mAdapter.getPdfBitmapList()) {
            float[] scaledSize = scaledSize(next.width, next.height);
            float f = scaledSize[0];
            float f2 = scaledSize[1];
            float f3 = point2 != null ? ((float) point2.y) / ((float) this.mSize.y) : 1.0f;
            float f4 = f * f3;
            float f5 = f2 * f3;
            if (next.pageNumber == getPage()) {
                float[] pdfCoordsToScreen = pdfCoordsToScreen((float) next.pdfX, (float) next.pdfY);
                float f6 = pdfCoordsToScreen[0] * f3;
                float f7 = pdfCoordsToScreen[1] * f3;
                float f8 = rect2 != null ? f6 - ((float) rect2.left) : f6;
                float f9 = rect2 != null ? f7 - ((float) rect2.top) : f7;
                float f10 = f4 / 2.0f;
                float f11 = f6 - f10;
                float f12 = f6 + f10;
                float f13 = f5 / 2.0f;
                float f14 = f7 - f13;
                float f15 = f7 + f13;
                int i = (int) f8;
                int i2 = ((int) f4) / 2;
                int i3 = (int) f9;
                int i4 = ((int) f5) / 2;
                Rect rect3 = new Rect(i - i2, i3 - i4, i + i2, i3 + i4);
                if (rect2 == null || (f12 > ((float) rect2.left) && f11 < ((float) rect2.right) && f14 < ((float) rect2.bottom) && f15 > ((float) rect2.top))) {
                    Bitmap bitmapImage = next.getBitmapImage();
                    try {
                        if (!isBitmapRecycled(bitmapImage)) {
                            try {
                                canvas.drawBitmap(bitmapImage, new Rect(0, 0, bitmapImage.getWidth(), bitmapImage.getHeight()), rect3, this.mBitmapPaint);
                                canvas.save();
                            } catch (RuntimeException e) {
                                e = e;
                                Log.e(TAG, e.getLocalizedMessage(), e);
                                point2 = point;
                            }
                        } else {
                            Canvas canvas2 = canvas;
                            Log.i(TAG, "Avoided using recycled bitmap");
                        }
                    } catch (RuntimeException e2) {
                        e = e2;
                        Canvas canvas3 = canvas;
                        Log.e(TAG, e.getLocalizedMessage(), e);
                        point2 = point;
                    }
                    point2 = point;
                }
            }
            Canvas canvas4 = canvas;
            point2 = point;
        }
    }

    private float[] pdfCoordsToScreen(float f, float f2) {
        Point point = this.mSize;
        float f3 = f * ((float) point.x);
        PointF pointF = this.pdfSize;
        float f4 = pointF.y;
        return new float[]{f3 / pointF.x, ((f4 - f2) * ((float) point.y)) / f4};
    }

    private void redrawZoomedBitmaps() {
        Bitmap bitmap = this.mPatchBm;
        if (bitmap != null && !bitmap.isRecycled()) {
            drawBitmaps(new Canvas(this.mPatchBm), this.mPatchViewSize, this.mPatchArea);
            this.mPatch.setImageBitmap(this.mPatchBm);
            this.mPatch.invalidate();
        }
    }

    private void reinit() {
        CancellableAsyncTask<Void, Void> cancellableAsyncTask = this.mDrawEntire;
        if (cancellableAsyncTask != null) {
            cancellableAsyncTask.cancelAndWait();
            this.mDrawEntire = null;
        }
        CancellableAsyncTask<Void, Void> cancellableAsyncTask2 = this.mDrawPatch;
        if (cancellableAsyncTask2 != null) {
            cancellableAsyncTask2.cancelAndWait();
            this.mDrawPatch = null;
        }
        AsyncTask<Void, Void, LinkInfo[]> asyncTask = this.mGetLinkInfo;
        if (asyncTask != null) {
            asyncTask.cancel(true);
            this.mGetLinkInfo = null;
        }
        AsyncTask<Void, Void, TextWord[][]> asyncTask2 = this.mGetText;
        if (asyncTask2 != null) {
            asyncTask2.cancel(true);
            this.mGetText = null;
        }
        this.mIsBlank = true;
        this.mPageNumber = 0;
        if (this.mSize == null) {
            this.mSize = this.mParentSize;
        }
        ImageView imageView = this.mEntire;
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) null);
            this.mEntire.invalidate();
        }
        ImageView imageView2 = this.mPatch;
        if (imageView2 != null) {
            imageView2.setImageBitmap((Bitmap) null);
            this.mPatch.invalidate();
        }
        this.mPatchViewSize = null;
        this.mPatchArea = null;
        this.mSearchBoxes = null;
        this.mLinks = null;
        this.mSelectBox = null;
        this.mText = null;
        this.mItemSelectBox = null;
    }

    private int removeIfExistSign(Point point) {
        int i;
        for (PdfBitmap next : this.mAdapter.getPdfBitmapList()) {
            if (next.pageNumber == this.mPageNumber) {
                float[] scaledSize = scaledSize(next.width, next.height);
                float[] pdfCoordsToScreen = pdfCoordsToScreen((float) next.pdfX, (float) next.pdfY);
                int i2 = (int) pdfCoordsToScreen[0];
                int i3 = (int) pdfCoordsToScreen[1];
                int i4 = ((int) scaledSize[0]) / 2;
                int i5 = ((int) scaledSize[1]) / 2;
                Rect rect = new Rect(i2 - i4, i3 + i5, i2 + i4, i3 - i5);
                int i6 = point.x;
                if (i6 > rect.left && i6 < rect.right && (i = point.y) < rect.top && i > rect.bottom && this.mAdapter.getPdfBitmapList().contains(next) && next.isRemovable) {
                    this.mAdapter.getPdfBitmapList().remove(next);
                    MuPDFPageAdapter muPDFPageAdapter = this.mAdapter;
                    muPDFPageAdapter.setNumSignature(muPDFPageAdapter.getNumSignature() - 1);
                    Log.i(TAG, "Recycle mEntire on removeIfExistSign: " + this.mEntireBm);
                    Bitmap bitmap = this.mEntireBm;
                    try {
                        Point point2 = this.mParentSize;
                        this.mEntireBm = Bitmap.createBitmap(point2.x, point2.y, Bitmap.Config.ARGB_8888);
                        updateEntireCanvas(true);
                        updateHq(true);
                    } catch (OutOfMemoryError e) {
                        Log.e(TAG, e.getMessage(), e);
                    }
                    if (bitmap != null && !bitmap.equals(this.mEntireBm)) {
                        recycleBitmap(bitmap);
                    }
                    return 0;
                }
            }
        }
        return -1;
    }

    private float[] scaledSize(int i, int i2) {
        float f;
        float f2;
        Point point;
        PointF pointF = this.pdfSize;
        if (pointF == null || (point = this.mSize) == null) {
            f2 = 0.0f;
            f = 0.0f;
        } else {
            f2 = ((float) (i * point.x)) / pointF.x;
            f = ((float) (i2 * point.y)) / pointF.y;
        }
        return new float[]{f2, f};
    }

    private float[] translateCoords(float f, float f2, float f3) {
        Point point;
        if (this.pdfSize == null || (point = this.mSize) == null) {
            return null;
        }
        float left = ((f2 - ((float) getLeft())) / f) * (((float) point.x) / ((float) getWidth())) * f;
        float top = ((f3 - ((float) getTop())) / f) * (((float) this.mSize.y) / ((float) getHeight())) * f;
        float left2 = (f2 - ((float) getLeft())) / ((float) getWidth());
        float top2 = (f3 - ((float) getTop())) / ((float) getHeight());
        PointF pointF = this.pdfSize;
        return new float[]{left, top, left2 * pointF.x, (1.0f - top2) * pointF.y};
    }

    public abstract void addMarkup(PointF[] pointFArr, Annotation.Type type);

    public void blank(int i) {
        reinit();
        this.mPageNumber = i;
        if (this.mBusyIndicator == null) {
            ProgressBar progressBar = new ProgressBar(this.mContext);
            this.mBusyIndicator = progressBar;
            progressBar.setIndeterminate(true);
            this.mBusyIndicator.setBackgroundResource(R.drawable.busy);
            addView(this.mBusyIndicator);
        }
        setBackgroundColor(-1);
    }

    public void cancelDraw() {
        this.mDrawing = null;
        View view = this.mSearchView;
        if (view != null) {
            view.invalidate();
        }
    }

    public void continueDraw(float f, float f2) {
        if (!this.isMultiTouched && !this.isScaling.booleanValue()) {
            float width = (this.mSourceScale * ((float) getWidth())) / ((float) this.mSize.x);
            float left = (f - ((float) getLeft())) / width;
            float top = (f2 - ((float) getTop())) / width;
            ArrayList<ArrayList<PointF>> arrayList = this.mDrawing;
            if (arrayList != null && arrayList.size() > 0) {
                this.drawingStartMillis = -1;
                ((ArrayList) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.mDrawing)).add(new PointF(left, top));
                View view = this.mSearchView;
                if (view != null) {
                    view.invalidate();
                }
            }
        }
    }

    public void deselectText() {
        this.mSelectBox = null;
        View view = this.mSearchView;
        if (view != null) {
            view.invalidate();
        }
    }

    public PointF[][] getDraw() {
        ArrayList<ArrayList<PointF>> arrayList = this.mDrawing;
        if (arrayList == null) {
            return null;
        }
        PointF[][] pointFArr = new PointF[arrayList.size()][];
        for (int i = 0; i < this.mDrawing.size(); i++) {
            ArrayList arrayList2 = this.mDrawing.get(i);
            pointFArr[i] = (PointF[]) arrayList2.toArray(new PointF[arrayList2.size()]);
        }
        return pointFArr;
    }

    public abstract CancellableTaskDefinition<Void, Void> getDrawPageTask(Bitmap bitmap, int i, int i2, int i3, int i4, int i5, int i6);

    public DigitalizedEventCallback getEventCallback() {
        return eventCallback;
    }

    public abstract LinkInfo[] getLinkInfo();

    public int getPage() {
        return this.mPageNumber;
    }

    public abstract TextWord[][] getText();

    public abstract CancellableTaskDefinition<Void, Void> getUpdatePageTask(Bitmap bitmap, int i, int i2, int i3, int i4, int i5, int i6);

    public boolean isBitmapRecycled(Bitmap bitmap) {
        return bitmap.isRecycled() || (!bitmap.isPremultiplied() && bitmap.getConfig() == Bitmap.Config.ARGB_8888 && bitmap.hasAlpha());
    }

    public boolean isOpaque() {
        return true;
    }

    public boolean isTextSelected() {
        return this.mSelectBox != null;
    }

    public boolean onDoubleTap(MotionEvent motionEvent, float f) {
        if (flagPositions) {
            flagPositions = false;
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x < ((float) getLeft()) || x > ((float) getRight())) {
                flagPositions = true;
                DigitalizedEventCallback digitalizedEventCallback = eventCallback;
                if (digitalizedEventCallback != null) {
                    digitalizedEventCallback.error("ERROR_OUTSIDE_HORIZONTAL");
                }
            } else if (y < ((float) getTop()) || y > ((float) getBottom())) {
                flagPositions = true;
                DigitalizedEventCallback digitalizedEventCallback2 = eventCallback;
                if (digitalizedEventCallback2 != null) {
                    digitalizedEventCallback2.error("ERROR_OUTSIDE_VERTICAL");
                }
                return true;
            } else {
                float[] translateCoords = translateCoords(f, x, y);
                if (translateCoords != null) {
                    float f2 = translateCoords[0];
                    float f3 = translateCoords[1];
                    float f4 = translateCoords[2];
                    float f5 = translateCoords[3];
                    DigitalizedEventCallback digitalizedEventCallback3 = eventCallback;
                    if (digitalizedEventCallback3 != null) {
                        flagPositions = true;
                        digitalizedEventCallback3.doubleTapOnPdfPosition(this.mPageNumber, f2, f3, f4, f5);
                        return true;
                    }
                    int i = (int) f2;
                    int i2 = (int) f3;
                    boolean removeBitmapOnPosition = removeBitmapOnPosition(new Point(i, i2));
                    if (!(this.signBitmap == null || this.signBitmapSize == null || removeBitmapOnPosition)) {
                        this.mAdapter.getPdfBitmapList().add(new PdfBitmap(this.signBitmap, 100, 50, i, i2, this.mPageNumber, PdfBitmap.Type.SIGNATURE));
                        MuPDFPageAdapter muPDFPageAdapter = this.mAdapter;
                        muPDFPageAdapter.setNumSignature(muPDFPageAdapter.getNumSignature() + 1);
                    }
                }
                flagPositions = true;
            }
        }
        return true;
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        ImageView imageView = this.mEntire;
        if (imageView != null) {
            if (!(imageView.getWidth() == i5 && this.mEntire.getHeight() == i6)) {
                Matrix matrix = this.mEntireMat;
                Point point = this.mSize;
                matrix.setScale(((float) i5) / ((float) point.x), ((float) i6) / ((float) point.y));
                this.mEntire.setImageMatrix(this.mEntireMat);
                this.mEntire.invalidate();
            }
            this.mEntire.layout(0, 0, i5, i6);
        }
        View view = this.mSearchView;
        if (view != null) {
            view.layout(0, 0, i5, i6);
        }
        Point point2 = this.mPatchViewSize;
        if (point2 != null) {
            if (point2.x == i5 && point2.y == i6) {
                ImageView imageView2 = this.mPatch;
                Rect rect = this.mPatchArea;
                imageView2.layout(rect.left, rect.top, rect.right, rect.bottom);
            } else {
                this.mPatchViewSize = null;
                this.mPatchArea = null;
                ImageView imageView3 = this.mPatch;
                if (imageView3 != null) {
                    imageView3.setImageBitmap((Bitmap) null);
                    this.mPatch.invalidate();
                }
            }
        }
        ProgressBar progressBar = this.mBusyIndicator;
        if (progressBar != null) {
            int measuredWidth = progressBar.getMeasuredWidth();
            int measuredHeight = this.mBusyIndicator.getMeasuredHeight();
            this.mBusyIndicator.layout((i5 - measuredWidth) / 2, (i6 - measuredHeight) / 2, (i5 + measuredWidth) / 2, (i6 + measuredHeight) / 2);
        }
    }

    public void onLongPress(MotionEvent motionEvent, float f) {
        if (eventCallback != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x < ((float) getLeft()) || x > ((float) getRight())) {
                eventCallback.error("ERROR_OUTSIDE_HORIZONTAL");
            }
            if (y < ((float) getTop()) || y > ((float) getBottom())) {
                eventCallback.error("ERROR_OUTSIDE_VERTICAL");
            }
            float[] translateCoords = translateCoords(f, x, y);
            if (translateCoords != null) {
                eventCallback.longPressOnPdfPosition(this.mPageNumber, translateCoords[0], translateCoords[1], translateCoords[2], translateCoords[3]);
            }
        }
    }

    public void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getMode(i) != 0 ? View.MeasureSpec.getSize(i) : this.mSize.x, View.MeasureSpec.getMode(i2) != 0 ? View.MeasureSpec.getSize(i2) : this.mSize.y);
        if (this.mBusyIndicator != null) {
            Point point = this.mParentSize;
            int min = (Math.min(point.x, point.y) / 2) | Integer.MIN_VALUE;
            this.mBusyIndicator.measure(min, min);
        }
    }

    public void onSingleTap(MotionEvent motionEvent, float f) {
        if (eventCallback != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x < ((float) getLeft()) || x > ((float) getRight())) {
                eventCallback.error("ERROR_OUTSIDE_HORIZONTAL");
            } else if (y < ((float) getTop()) || y > ((float) getBottom())) {
                eventCallback.error("ERROR_OUTSIDE_VERTICAL");
            } else {
                float[] translateCoords = translateCoords(f, x, y);
                if (translateCoords != null) {
                    eventCallback.singleTapOnPdfPosition(this.mPageNumber, translateCoords[0], translateCoords[1], translateCoords[2], translateCoords[3]);
                }
            }
        }
    }

    public void processSelectedText(TextProcessor textProcessor) {
        new TextSelector(this.mText, this.mSelectBox).select(textProcessor);
    }

    public void recycleBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            Log.d(TAG, "Recycling bitmap " + bitmap.toString());
            bitmap.recycle();
            if (!bitmap.isRecycled()) {
                Log.e(TAG, "NOT Recycled bitmap " + bitmap.toString());
            }
        }
    }

    public void redrawEntireBitmaps() {
        Bitmap bitmap = this.mEntireBm;
        if (bitmap != null && !bitmap.isRecycled()) {
            drawBitmaps(new Canvas(this.mEntireBm), (Point) null, (Rect) null);
            this.mEntire.setImageBitmap(this.mEntireBm);
            this.mEntire.invalidate();
        }
    }

    public void releaseBitmaps() {
        ImageView imageView = this.mEntire;
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) null);
            this.mEntire.invalidate();
        }
        ImageView imageView2 = this.mPatch;
        if (imageView2 != null) {
            imageView2.setImageBitmap((Bitmap) null);
            this.mPatch.invalidate();
        }
        Log.i(TAG, "Recycle mEntire on releaseBitmaps: " + this.mEntireBm);
        recycleBitmap(this.mEntireBm);
        this.mEntireBm = null;
        Log.i(TAG, "Recycle mPathBm on releaseBitmaps: " + this.mPatchBm);
        recycleBitmap(this.mPatchBm);
        this.mPatchBm = null;
    }

    public void releaseResources() {
        releaseBitmaps();
        reinit();
        ProgressBar progressBar = this.mBusyIndicator;
        if (progressBar != null) {
            removeView(progressBar);
            this.mBusyIndicator = null;
        }
    }

    public boolean removeBitmapOnPosition(Point point) {
        int removeIfExistSign = removeIfExistSign(point);
        boolean z = false;
        if (removeIfExistSign != -1 && (removeIfExistSign == 0 || removeIfExistSign == 1)) {
            z = true;
        }
        invalidate();
        return z;
    }

    public void removeHq() {
        CancellableAsyncTask<Void, Void> cancellableAsyncTask = this.mDrawPatch;
        if (cancellableAsyncTask != null) {
            cancellableAsyncTask.cancelAndWait();
            this.mDrawPatch = null;
        }
        this.mPatchViewSize = null;
        this.mPatchArea = null;
        ImageView imageView = this.mPatch;
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) null);
            this.mPatch.invalidate();
        }
        this.flagHQ = false;
    }

    public void removeLastItem() {
        ArrayList<ArrayList<PointF>> arrayList = this.mDrawing;
        if (arrayList != null && arrayList.size() > 0) {
            this.drawingStartMillis = -1;
            ArrayList<ArrayList<PointF>> arrayList2 = this.mDrawing;
            arrayList2.remove(arrayList2.size() - 1);
            View view = this.mSearchView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public void selectText(float f, float f2, float f3, float f4) {
        float width = (this.mSourceScale * ((float) getWidth())) / ((float) this.mSize.x);
        float left = (f - ((float) getLeft())) / width;
        float top = (f2 - ((float) getTop())) / width;
        float left2 = (f3 - ((float) getLeft())) / width;
        float top2 = (f4 - ((float) getTop())) / width;
        if (top <= top2) {
            this.mSelectBox = new RectF(left, top, left2, top2);
        } else {
            this.mSelectBox = new RectF(left2, top2, left, top);
        }
        View view = this.mSearchView;
        if (view != null) {
            view.invalidate();
        }
        if (this.mGetText == null) {
            AnonymousClass4 r3 = new AsyncTask<Void, Void, TextWord[][]>() {
                public TextWord[][] doInBackground(Void... voidArr) {
                    return PageView.this.getText();
                }

                public void onPostExecute(TextWord[][] textWordArr) {
                    PageView.this.mText = textWordArr;
                    if (PageView.this.mSearchView != null) {
                        PageView.this.mSearchView.invalidate();
                    }
                }
            };
            this.mGetText = r3;
            r3.execute((Params[]) new Void[0]);
        }
    }

    public void setEventCallback(DigitalizedEventCallback digitalizedEventCallback) {
        eventCallback = digitalizedEventCallback;
    }

    public void setItemSelectBox(RectF rectF) {
        this.mItemSelectBox = rectF;
        View view = this.mSearchView;
        if (view != null) {
            view.invalidate();
        }
    }

    public void setLinkHighlighting(boolean z) {
        this.mHighlightLinks = z;
        View view = this.mSearchView;
        if (view != null) {
            view.invalidate();
        }
    }

    public void setPage(int i, PointF pointF) {
        int i2;
        int i3;
        this.pdfSize = correctBugMuPdf(pointF);
        if (this.mEntireBm == null) {
            try {
                Point point = this.mParentSize;
                if (point != null && (i2 = point.x) > 0 && (i3 = point.y) > 0) {
                    this.mEntireBm = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                }
            } catch (OutOfMemoryError e) {
                e.printStackTrace();
            }
        }
        CancellableAsyncTask<Void, Void> cancellableAsyncTask = this.mDrawEntire;
        if (cancellableAsyncTask != null) {
            cancellableAsyncTask.cancelAndWait();
            this.mDrawEntire = null;
        }
        this.mIsBlank = false;
        View view = this.mSearchView;
        if (view != null) {
            view.invalidate();
        }
        this.mPageNumber = i;
        if (this.mEntire == null) {
            OpaqueImageView opaqueImageView = new OpaqueImageView(this.mContext);
            this.mEntire = opaqueImageView;
            opaqueImageView.setScaleType(ImageView.ScaleType.MATRIX);
            addView(this.mEntire);
        }
        Point point2 = this.mParentSize;
        this.mSourceScale = Math.min(((float) point2.x) / pointF.x, ((float) point2.y) / pointF.y);
        float f = pointF.x;
        float f2 = this.mSourceScale;
        this.mSize = new Point((int) (f * f2), (int) (pointF.y * f2));
        this.mEntire.setImageBitmap((Bitmap) null);
        this.mEntire.invalidate();
        AnonymousClass1 r5 = new AsyncTask<Void, Void, LinkInfo[]>() {
            public LinkInfo[] doInBackground(Void... voidArr) {
                return PageView.this.getLinkInfo();
            }

            public void onPostExecute(LinkInfo[] linkInfoArr) {
                PageView pageView = PageView.this;
                pageView.mLinks = linkInfoArr;
                if (pageView.mSearchView != null) {
                    PageView.this.mSearchView.invalidate();
                }
            }
        };
        this.mGetLinkInfo = r5;
        r5.execute((Params[]) new Void[0]);
        updateEntireCanvas(false);
        if (this.mSearchView == null) {
            AnonymousClass2 r52 = new View(this.mContext) {
                public void onDraw(final Canvas canvas) {
                    super.onDraw(canvas);
                    final float width = (PageView.this.mSourceScale * ((float) getWidth())) / ((float) PageView.this.mSize.x);
                    final Paint paint = new Paint();
                    if (!PageView.this.mIsBlank && PageView.this.mSearchBoxes != null) {
                        paint.setColor(PageView.HIGHLIGHT_COLOR);
                        for (RectF rectF : PageView.this.mSearchBoxes) {
                            canvas.drawRect(rectF.left * width, rectF.top * width, rectF.right * width, rectF.bottom * width, paint);
                        }
                    }
                    if (!PageView.this.mIsBlank) {
                        PageView pageView = PageView.this;
                        if (pageView.mLinks != null && pageView.mHighlightLinks) {
                            paint.setColor(PageView.LINK_COLOR);
                            for (LinkInfo linkInfo : PageView.this.mLinks) {
                                RectF rectF2 = linkInfo.rect;
                                canvas.drawRect(rectF2.left * width, rectF2.top * width, rectF2.right * width, rectF2.bottom * width, paint);
                            }
                        }
                    }
                    if (!(PageView.this.mSelectBox == null || PageView.this.mText == null)) {
                        paint.setColor(PageView.HIGHLIGHT_COLOR);
                        PageView.this.processSelectedText(new TextProcessor() {
                            RectF rect;

                            public void onEndLine() {
                                if (!this.rect.isEmpty()) {
                                    Canvas canvas = canvas;
                                    RectF rectF = this.rect;
                                    float f = rectF.left;
                                    float f2 = width;
                                    float f3 = rectF.right * f2;
                                    float f4 = rectF.bottom * f2;
                                    canvas.drawRect(f * f2, rectF.top * f2, f3, f4, paint);
                                }
                            }

                            public void onStartLine() {
                                this.rect = new RectF();
                            }

                            public void onWord(TextWord textWord) {
                                this.rect.union(textWord);
                            }
                        });
                    }
                    if (PageView.this.mItemSelectBox != null) {
                        paint.setStyle(Paint.Style.STROKE);
                        paint.setColor(PageView.BOX_COLOR);
                        canvas.drawRect(PageView.this.mItemSelectBox.left * width, PageView.this.mItemSelectBox.top * width, PageView.this.mItemSelectBox.right * width, PageView.this.mItemSelectBox.bottom * width, paint);
                    }
                    if (PageView.this.mDrawing != null) {
                        Path path = new Path();
                        paint.setAntiAlias(true);
                        paint.setDither(true);
                        paint.setStrokeJoin(Paint.Join.ROUND);
                        paint.setStrokeCap(Paint.Cap.ROUND);
                        paint.setStyle(Paint.Style.FILL);
                        float f = PageView.INK_THICKNESS * width;
                        paint.setStrokeWidth(f);
                        paint.setColor(PageView.INK_COLOR);
                        Iterator<ArrayList<PointF>> it2 = PageView.this.mDrawing.iterator();
                        while (it2.hasNext()) {
                            ArrayList next = it2.next();
                            if (next.size() >= 2) {
                                Iterator it3 = next.iterator();
                                PointF pointF = (PointF) it3.next();
                                float f2 = pointF.x * width;
                                float f3 = pointF.y * width;
                                path.moveTo(f2, f3);
                                while (it3.hasNext()) {
                                    PointF pointF2 = (PointF) it3.next();
                                    float f4 = pointF2.x * width;
                                    float f5 = pointF2.y * width;
                                    path.quadTo(f2, f3, (f4 + f2) / 2.0f, (f5 + f3) / 2.0f);
                                    f3 = f5;
                                    f2 = f4;
                                }
                                path.lineTo(f2, f3);
                            } else {
                                PointF pointF3 = (PointF) next.get(0);
                                canvas.drawCircle(pointF3.x * width, pointF3.y * width, f / 2.0f, paint);
                            }
                        }
                        paint.setStyle(Paint.Style.STROKE);
                        canvas.drawPath(path, paint);
                    }
                }
            };
            this.mSearchView = r52;
            addView(r52);
        }
        requestLayout();
    }

    public void setParentSize(Point point) {
        this.mParentSize = point;
    }

    public void setSearchBoxes(RectF[] rectFArr) {
        this.mSearchBoxes = rectFArr;
        View view = this.mSearchView;
        if (view != null) {
            view.invalidate();
        }
    }

    public void startDraw(float f, float f2) {
        if (!this.isMultiTouched && !this.isScaling.booleanValue()) {
            float width = (this.mSourceScale * ((float) getWidth())) / ((float) this.mSize.x);
            float left = (f - ((float) getLeft())) / width;
            float top = (f2 - ((float) getTop())) / width;
            if (this.mDrawing == null) {
                this.mDrawing = new ArrayList<>();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new PointF(left, top));
            this.mDrawing.add(arrayList);
            this.drawingStartMillis = System.currentTimeMillis();
            View view = this.mSearchView;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public void update() {
        CancellableAsyncTask<Void, Void> cancellableAsyncTask = this.mDrawEntire;
        if (cancellableAsyncTask != null) {
            cancellableAsyncTask.cancelAndWait();
            this.mDrawEntire = null;
        }
        CancellableAsyncTask<Void, Void> cancellableAsyncTask2 = this.mDrawPatch;
        if (cancellableAsyncTask2 != null) {
            cancellableAsyncTask2.cancelAndWait();
            this.mDrawPatch = null;
        }
        Bitmap bitmap = this.mEntireBm;
        Point point = this.mSize;
        int i = point.x;
        int i2 = point.y;
        AnonymousClass6 r0 = new CancellableAsyncTask<Void, Void>(getUpdatePageTask(bitmap, i, i2, 0, 0, i, i2)) {
            public void cancelAndWait() {
                super.cancelAndWait();
                PageView.this.flagHQ = false;
            }

            public void onPostExecute(Void voidR) {
                if (PageView.this.mEntireBm != null && !PageView.this.mEntireBm.isRecycled()) {
                    PageView.this.drawBitmaps(new Canvas(PageView.this.mEntireBm), (Point) null, (Rect) null);
                    PageView.this.mEntire.setImageBitmap(PageView.this.mEntireBm);
                    PageView.this.mEntire.invalidate();
                    PageView.this.flagHQ = false;
                }
            }
        };
        this.mDrawEntire = r0;
        r0.execute(new Void[0]);
        updateHq(true);
    }

    public void updateEntireCanvas(final boolean z) {
        Bitmap bitmap = this.mEntireBm;
        Point point = this.mSize;
        int i = point.x;
        int i2 = point.y;
        AnonymousClass3 r0 = new CancellableAsyncTask<Void, Void>(getDrawPageTask(bitmap, i, i2, 0, 0, i, i2)) {
            public void cancelAndWait() {
                super.cancelAndWait();
                PageView.this.flagHQ = false;
            }

            public void onPreExecute() {
                PageView.this.setBackgroundColor(-1);
                PageView.this.mEntire.setImageBitmap((Bitmap) null);
                PageView.this.mEntire.invalidate();
                if (PageView.this.mBusyIndicator == null) {
                    PageView.this.mBusyIndicator = new ProgressBar(PageView.this.mContext);
                    PageView.this.mBusyIndicator.setIndeterminate(true);
                    PageView.this.mBusyIndicator.setBackgroundResource(R.drawable.busy);
                    PageView pageView = PageView.this;
                    pageView.addView(pageView.mBusyIndicator);
                    PageView.this.mBusyIndicator.setVisibility(4);
                    PageView.this.mHandler.postDelayed(new Runnable() {
                        public void run() {
                            if (PageView.this.mBusyIndicator != null) {
                                PageView.this.mBusyIndicator.setVisibility(0);
                            }
                        }
                    }, 200);
                }
            }

            public void onPostExecute(Void voidR) {
                PageView pageView = PageView.this;
                pageView.removeView(pageView.mBusyIndicator);
                PageView.this.mBusyIndicator = null;
                PageView.this.mEntire.setImageBitmap(PageView.this.mEntireBm);
                if (PageView.this.mEntireBm != null && !PageView.this.mEntireBm.isRecycled()) {
                    PageView.this.drawBitmaps(new Canvas(PageView.this.mEntireBm), (Point) null, (Rect) null);
                }
                if (z && PageView.this.mPatchBm != null && !PageView.this.mPatchBm.isRecycled()) {
                    Canvas canvas = new Canvas(PageView.this.mPatchBm);
                    PageView pageView2 = PageView.this;
                    pageView2.drawBitmaps(canvas, pageView2.mPatchViewSize, PageView.this.mPatchArea);
                }
                PageView.this.flagHQ = false;
                PageView.this.mEntire.invalidate();
                PageView.this.setBackgroundColor(0);
            }
        };
        this.mDrawEntire = r0;
        r0.execute(new Void[0]);
    }

    public void updateHq(boolean z) {
        if (!this.flagHQ) {
            Rect rect = new Rect(getLeft(), getTop(), getRight(), getBottom());
            if (rect.width() == this.mSize.x || rect.height() == this.mSize.y) {
                ImageView imageView = this.mPatch;
                if (imageView != null) {
                    imageView.setImageBitmap((Bitmap) null);
                    this.mPatch.invalidate();
                }
                this.flagHQ = false;
                return;
            }
            Point point = new Point(rect.width(), rect.height());
            Point point2 = this.mParentSize;
            Rect rect2 = new Rect(0, 0, point2.x, point2.y);
            if (!rect2.intersect(rect)) {
                this.flagHQ = false;
                return;
            }
            rect2.offset(-rect.left, -rect.top);
            boolean z2 = !rect2.equals(this.mPatchArea) || !point.equals(this.mPatchViewSize) || z;
            CancellableAsyncTask<Void, Void> cancellableAsyncTask = this.mDrawPatch;
            if (cancellableAsyncTask != null) {
                cancellableAsyncTask.cancelAndWait();
                this.mDrawPatch = null;
            }
            if (this.mPatch == null) {
                OpaqueImageView opaqueImageView = new OpaqueImageView(this.mContext);
                this.mPatch = opaqueImageView;
                opaqueImageView.setScaleType(ImageView.ScaleType.MATRIX);
                addView(this.mPatch);
                View view = this.mSearchView;
                if (view != null) {
                    view.bringToFront();
                }
            }
            Bitmap bitmap = this.mPatchBm;
            try {
                this.mPatchBm = Bitmap.createBitmap(rect2.right - rect2.left, rect2.bottom - rect2.top, Bitmap.Config.ARGB_8888);
                Log.i(TAG, "Recycle oldPatchBm on updateHQ: " + bitmap);
                this.flagHQ = true;
            } catch (OutOfMemoryError e) {
                Log.e(TAG, e.getMessage(), e);
                this.flagHQ = false;
            }
            final Point point3 = point;
            final Rect rect3 = rect2;
            final Bitmap bitmap2 = bitmap;
            AnonymousClass5 r1 = new CancellableAsyncTask<Void, Void>(z2 ? getDrawPageTask(this.mPatchBm, point.x, point.y, rect2.left, rect2.top, rect2.width(), rect2.height()) : getUpdatePageTask(this.mPatchBm, point.x, point.y, rect2.left, rect2.top, rect2.width(), rect2.height())) {
                public void cancelAndWait() {
                    super.cancelAndWait();
                    PageView.this.flagHQ = false;
                }

                public void onPostExecute(Void voidR) {
                    PageView.this.mPatchViewSize = point3;
                    PageView.this.mPatchArea = rect3;
                    if (PageView.this.mPatchBm != null && !PageView.this.mPatchBm.isRecycled()) {
                        Canvas canvas = new Canvas(PageView.this.mPatchBm);
                        PageView pageView = PageView.this;
                        pageView.drawBitmaps(canvas, pageView.mPatchViewSize, PageView.this.mPatchArea);
                        PageView.this.mPatch.setImageBitmap(PageView.this.mPatchBm);
                        PageView.this.mPatch.invalidate();
                    }
                    PageView.this.mPatch.layout(PageView.this.mPatchArea.left, PageView.this.mPatchArea.top, PageView.this.mPatchArea.right, PageView.this.mPatchArea.bottom);
                    if (PageView.this.mPatchBm != null && !PageView.this.mPatchBm.equals(bitmap2)) {
                        PageView.this.recycleBitmap(bitmap2);
                    }
                    PageView.this.flagHQ = false;
                }
            };
            this.mDrawPatch = r1;
            r1.execute(new Void[0]);
        }
    }
}
