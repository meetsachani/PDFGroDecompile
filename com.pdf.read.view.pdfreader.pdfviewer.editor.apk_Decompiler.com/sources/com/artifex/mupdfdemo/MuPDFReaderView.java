package com.artifex.mupdfdemo;

import android.content.Context;
import android.content.Intent;
import android.graphics.PointF;
import android.graphics.RectF;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.WindowManager;
import com.artifex.mupdfdemo.MuPDFView;
import java.util.ArrayList;

public class MuPDFReaderView extends ReaderView {
    private static final float TOUCH_TOLERANCE = 2.0f;
    private final boolean TAP_PAGING_ENABLED = false;
    /* access modifiers changed from: private */
    public final Context mContext;
    private boolean mLinksEnabled = false;
    private Mode mMode = Mode.Viewing;
    private float mX;
    private float mY;
    private boolean tapDisabled = false;
    private int tapPageMargin;

    public enum Mode {
        Viewing,
        Selecting,
        Drawing
    }

    public MuPDFReaderView(Context context) {
        super(context);
        this.mContext = context;
        setup();
    }

    private void setup() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        int i = (int) displayMetrics.xdpi;
        this.tapPageMargin = i;
        if (i < 100) {
            this.tapPageMargin = 100;
        }
        int i2 = this.tapPageMargin;
        int i3 = displayMetrics.widthPixels;
        if (i2 > i3 / 5) {
            this.tapPageMargin = i3 / 5;
        }
    }

    private void touch_move(float f, float f2) {
        if (!checkDifference(Long.valueOf(this.currentPage.scalingEndMillis))) {
            float abs = Math.abs(f - this.mX);
            float abs2 = Math.abs(f2 - this.mY);
            if (abs >= TOUCH_TOLERANCE || abs2 >= TOUCH_TOLERANCE) {
                MuPDFView muPDFView = (MuPDFView) getDisplayedView();
                if (muPDFView != null) {
                    muPDFView.continueDraw(f, f2);
                }
                this.mX = f;
                this.mY = f2;
            }
        }
    }

    private void touch_start(float f, float f2) {
        MuPDFView muPDFView = (MuPDFView) getDisplayedView();
        if (muPDFView != null) {
            muPDFView.startDraw(f, f2);
        }
        this.mX = f;
        this.mY = f2;
    }

    private void touch_up() {
    }

    public boolean checkDifference(Long l) {
        return l.longValue() != -1 && System.currentTimeMillis() - l.longValue() < 100;
    }

    public void onChildSetup(int i, View view) {
        if (SearchTaskResult.get() == null || SearchTaskResult.get().pageNumber != i) {
            ((MuPDFView) view).setSearchBoxes((RectF[]) null);
        } else {
            ((MuPDFView) view).setSearchBoxes(SearchTaskResult.get().searchBoxes);
        }
        MuPDFView muPDFView = (MuPDFView) view;
        muPDFView.setLinkHighlighting(this.mLinksEnabled);
        muPDFView.setChangeReporter(new Runnable() {
            public void run() {
                MuPDFReaderView.this.applyToChildren(new ViewMapper() {
                    public void applyToView(View view) {
                        ((MuPDFView) view).update();
                    }
                });
            }
        });
    }

    public void onDocMotion() {
    }

    public boolean onDown(MotionEvent motionEvent) {
        return super.onDown(motionEvent);
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.mMode.ordinal() != 0) {
            return true;
        }
        return super.onFling(motionEvent, motionEvent2, f, f2);
    }

    public void onHit(MuPDFView.Hit hit) {
    }

    public void onMoveOffChild(int i) {
        View view = getView(i);
        if (view != null) {
            ((MuPDFView) view).deselectAnnotation();
        }
    }

    public void onMoveToChild(int i) {
        if (SearchTaskResult.get() != null && SearchTaskResult.get().pageNumber != i) {
            SearchTaskResult.set((SearchTaskResult) null);
            resetupChildren();
        }
    }

    public void onNotInUse(View view) {
        ((MuPDFView) view).releaseResources();
    }

    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.tapDisabled = true;
        this.currentPage.isScaling = Boolean.TRUE;
        return super.onScaleBegin(scaleGestureDetector);
    }

    public void onScaleChild(View view, Float f) {
        ((MuPDFView) view).setScale(f.floatValue());
    }

    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        MuPDFView muPDFView = (MuPDFView) getDisplayedView();
        int ordinal = this.mMode.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1 && motionEvent2.getPointerCount() <= 1 && muPDFView != null) {
                muPDFView.selectText(motionEvent.getX(), motionEvent.getY(), motionEvent2.getX(), motionEvent2.getY());
            }
            return true;
        }
        if (!this.tapDisabled) {
            onDocMotion();
        }
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }

    public void onSettle(View view) {
        ((MuPDFView) view).updateHq(false);
    }

    public boolean onSingleTapUp(MotionEvent motionEvent) {
        LinkInfo hitLink;
        MuPDFView muPDFView = (MuPDFView) getDisplayedView();
        if (muPDFView == null) {
            return super.onSingleTapUp(motionEvent);
        }
        if (this.mMode != Mode.Viewing || this.tapDisabled) {
            PageView pageView = this.currentPage;
            if (pageView != null && pageView.isTextSelected()) {
                muPDFView.deselectText();
            }
        } else {
            MuPDFView.Hit passClickEvent = muPDFView.passClickEvent(motionEvent.getX(), motionEvent.getY());
            onHit(passClickEvent);
            if (passClickEvent == MuPDFView.Hit.Nothing) {
                if (!this.mLinksEnabled || (hitLink = muPDFView.hitLink(motionEvent.getX(), motionEvent.getY())) == null) {
                    onTapMainDocArea();
                } else {
                    hitLink.acceptVisitor(new LinkInfoVisitor() {
                        public void visitExternal(LinkInfoExternal linkInfoExternal) {
                            MuPDFReaderView.this.mContext.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(linkInfoExternal.url)));
                        }

                        public void visitInternal(LinkInfoInternal linkInfoInternal) {
                            MuPDFReaderView.this.setDisplayedViewIndex(linkInfoInternal.pageNumber);
                        }

                        public void visitRemote(LinkInfoRemote linkInfoRemote) {
                        }
                    });
                }
            }
        }
        return super.onSingleTapUp(motionEvent);
    }

    public void onTapMainDocArea() {
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        ArrayList<ArrayList<PointF>> arrayList;
        if (motionEvent.getPointerCount() > 1 || this.currentPage.isScaling.booleanValue()) {
            PageView pageView = this.currentPage;
            pageView.isMultiTouched = true;
            if (pageView.drawingStartMillis != -1 && (arrayList = pageView.mDrawing) != null && !arrayList.isEmpty() && checkDifference(Long.valueOf(this.currentPage.drawingStartMillis))) {
                this.currentPage.removeLastItem();
            }
            return super.onTouchEvent(motionEvent);
        }
        this.currentPage.isMultiTouched = false;
        if (this.mMode == Mode.Drawing) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                touch_start(x, y);
            } else if (action == 1) {
                touch_up();
            } else if (action == 2) {
                touch_move(x, y);
            }
        }
        if ((motionEvent.getAction() & motionEvent.getActionMasked()) == 0) {
            this.tapDisabled = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void onUnsettle(View view) {
        ((MuPDFView) view).removeHq();
    }

    public void setLinksEnabled(boolean z) {
        this.mLinksEnabled = z;
        resetupChildren();
    }

    public void setMode(Mode mode) {
        this.mMode = mode;
    }

    public MuPDFReaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mContext = context;
        setup();
    }
}
