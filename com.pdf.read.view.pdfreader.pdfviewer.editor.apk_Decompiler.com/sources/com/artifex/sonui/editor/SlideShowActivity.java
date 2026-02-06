package com.artifex.sonui.editor;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.artifex.solib.k;

public class SlideShowActivity extends BaseActivity implements SlideShowViewListener {
    private static SODocSession d;
    private boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    private String f3886b = "SlideShowActivity";
    private SODocSession c;
    /* access modifiers changed from: private */
    public SlideShowView e = null;

    public class a extends GestureDetector.SimpleOnGestureListener {
        public a() {
        }

        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            float y = motionEvent2.getY();
            float y2 = motionEvent.getY();
            float x = motionEvent2.getX() - motionEvent.getX();
            if (Math.abs(x) <= Math.abs(y - y2) || Math.abs(x) <= 100.0f || Math.abs(f) <= 100.0f) {
                return true;
            }
            if (x > 0.0f) {
                SlideShowActivity.this.e.goBack();
                return true;
            }
            SlideShowActivity.this.e.goForward();
            return true;
        }

        public void onLongPress(MotionEvent motionEvent) {
            SlideShowActivity.this.finish();
        }

        public boolean onSingleTapUp(MotionEvent motionEvent) {
            SlideShowActivity.this.e.goForward();
            return false;
        }
    }

    public static void setSession(SODocSession sODocSession) {
        d = sODocSession;
    }

    public void finish() {
        findViewById(R.id.sodk_editor_mask).setOnTouchListener((View.OnTouchListener) null);
        this.c = null;
        this.e.dispose();
        this.e = null;
        super.finish();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SODocSession sODocSession = d;
        this.c = sODocSession;
        SlideShowView.setDoc(sODocSession.getDoc());
        SlideShowView.setLib(k.b((Activity) this));
        setContentView(R.layout.sodk_editor_slide_show);
        SODocSession sODocSession2 = this.c;
        if (sODocSession2 == null || sODocSession2.getDoc() == null) {
            super.finish();
            return;
        }
        View findViewById = findViewById(R.id.sodk_editor_mask);
        final GestureDetector gestureDetector = new GestureDetector(getBaseContext(), new a());
        findViewById.setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View view, MotionEvent motionEvent) {
                gestureDetector.onTouchEvent(motionEvent);
                return true;
            }
        });
        SlideShowView slideShowView = (SlideShowView) findViewById(R.id.sodk_editor_slide_show_view);
        this.e = slideShowView;
        slideShowView.setListener(this);
    }

    public void slideAnimating(int i) {
        if (this.a) {
            Log.i(this.f3886b, String.format("Page %d is currently animating", new Object[]{Integer.valueOf(i)}));
        }
    }

    public void slideAnimationsCompleted(int i) {
        if (this.a) {
            Log.i(this.f3886b, String.format("Animations completed for page %d", new Object[]{Integer.valueOf(i)}));
        }
    }

    public void slideAnimationsStarted(int i) {
        if (this.a) {
            Log.i(this.f3886b, String.format("Animations started for page %d", new Object[]{Integer.valueOf(i)}));
        }
    }

    public void slideAnimationsWaiting(int i) {
        if (this.a) {
            Log.i(this.f3886b, String.format("Animations waiting for an event on page %d", new Object[]{Integer.valueOf(i)}));
        }
    }

    public void slideEnded(int i) {
        if (this.a) {
            Log.i(this.f3886b, String.format("Slide %d ended", new Object[]{Integer.valueOf(i)}));
        }
    }

    public void slideShowCompleted() {
        if (this.a) {
            Log.i(this.f3886b, "Slide show completed");
        }
        finish();
    }

    public void slideStarted(int i) {
        if (this.a) {
            Log.i(this.f3886b, String.format("Slide %d started", new Object[]{Integer.valueOf(i)}));
        }
    }
}
