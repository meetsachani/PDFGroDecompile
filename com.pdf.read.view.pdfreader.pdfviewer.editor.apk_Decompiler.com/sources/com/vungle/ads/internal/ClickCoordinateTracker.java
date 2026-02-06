package com.vungle.ads.internal;

import android.content.Context;
import android.view.MotionEvent;
import androidx.core.app.NotificationCompat;
import com.vungle.ads.ServiceLocator$Companion;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import kotlin.text.Regex;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO0OO00O.OooOo00;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OOO0O.OooO00o;
import oOOO0O0O.oO0OOO0O.OooO0O0;
import oOOO0O0O.oO0OOO0O.OyIbF7L6XB;
import oOOO0O0O.oO0OOO0O.SJowARcXwM;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OoooO.C8044OooO0oO;
import oOOO0O0O.oO0OoooO.OooOO0O;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class ClickCoordinateTracker {
    @NotNull
    public static final OyIbF7L6XB Companion = new OyIbF7L6XB((C8263OyIbF7L6XB) null);
    private static final String MACRO_DOWN_X = Pattern.quote("{{{down_x}}}");
    private static final String MACRO_DOWN_Y = Pattern.quote("{{{down_y}}}");
    private static final String MACRO_HEIGHT = Pattern.quote("{{{height}}}");
    private static final String MACRO_REQ_HEIGHT = Pattern.quote("{{{req_height}}}");
    private static final String MACRO_REQ_WIDTH = Pattern.quote("{{{req_width}}}");
    private static final String MACRO_UP_X = Pattern.quote("{{{up_x}}}");
    private static final String MACRO_UP_Y = Pattern.quote("{{{up_y}}}");
    private static final String MACRO_WIDTH = Pattern.quote("{{{width}}}");
    @NotNull
    private static final String TAG = "ClickCoordinateTracker";
    @NotNull
    private final C7449OooOo0 advertisement;
    @NotNull
    private final Context context;
    @NotNull
    private final SJowARcXwM currentClick = new SJowARcXwM(new OooO00o(Integer.MIN_VALUE, Integer.MIN_VALUE), new OooO00o(Integer.MIN_VALUE, Integer.MIN_VALUE));

    public ClickCoordinateTracker(@NotNull Context context2, @NotNull C7449OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(oooOo0, "advertisement");
        this.context = context2;
        this.advertisement = oooOo0;
    }

    public static /* synthetic */ void getCurrentClick$vungle_ads_release$annotations() {
    }

    private final int getDeviceHeight() {
        return new OooO0O0(this.context).getDeviceHeight();
    }

    private final int getDeviceWidth() {
        return new OooO0O0(this.context).getDeviceWidth();
    }

    private final int getRequestedHeight() {
        int adHeight = this.advertisement.adHeight();
        return adHeight == 0 ? getDeviceHeight() : OooOo00.INSTANCE.dpToPixels(this.context, adHeight);
    }

    private final int getRequestedWidth() {
        int adWidth = this.advertisement.adWidth();
        return adWidth == 0 ? getDeviceWidth() : OooOo00.INSTANCE.dpToPixels(this.context, adWidth);
    }

    private final void sendClickCoordinates() {
        List<String> tpatUrls$default = C7449OooOo0.getTpatUrls$default(this.advertisement, C7449OooOo0.TPAT_CLICK_COORDINATES_URLS, (String) null, (String) null, 6, (Object) null);
        Collection collection = tpatUrls$default;
        if (collection == null || collection.isEmpty()) {
            new TpatError(Sdk$SDKError.Reason.EMPTY_TPAT_ERROR, "Empty urls for tpat: video.clickCoordinates").setLogEntry$vungle_ads_release(this.advertisement.getLogEntry$vungle_ads_release()).logErrorNoReturnValue$vungle_ads_release();
            return;
        }
        int requestedWidth = getRequestedWidth();
        int requestedHeight = getRequestedHeight();
        int requestedWidth2 = getRequestedWidth();
        int requestedHeight2 = getRequestedHeight();
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        C8218SJowARcXwM HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new ClickCoordinateTracker$sendClickCoordinates$$inlined$inject$1(this.context));
        for (String replace : tpatUrls$default) {
            String str = MACRO_REQ_WIDTH;
            C8255OooO0o0.OooOO0o(str, "MACRO_REQ_WIDTH");
            String replace2 = new Regex(str).replace((CharSequence) replace, String.valueOf(requestedWidth));
            String str2 = MACRO_REQ_HEIGHT;
            C8255OooO0o0.OooOO0o(str2, "MACRO_REQ_HEIGHT");
            String replace3 = new Regex(str2).replace((CharSequence) replace2, String.valueOf(requestedHeight));
            String str3 = MACRO_WIDTH;
            C8255OooO0o0.OooOO0o(str3, "MACRO_WIDTH");
            String replace4 = new Regex(str3).replace((CharSequence) replace3, String.valueOf(requestedWidth2));
            String str4 = MACRO_HEIGHT;
            C8255OooO0o0.OooOO0o(str4, "MACRO_HEIGHT");
            String replace5 = new Regex(str4).replace((CharSequence) replace4, String.valueOf(requestedHeight2));
            String str5 = MACRO_DOWN_X;
            C8255OooO0o0.OooOO0o(str5, "MACRO_DOWN_X");
            String replace6 = new Regex(str5).replace((CharSequence) replace5, String.valueOf(this.currentClick.getDownCoordinate().getX()));
            String str6 = MACRO_DOWN_Y;
            C8255OooO0o0.OooOO0o(str6, "MACRO_DOWN_Y");
            String replace7 = new Regex(str6).replace((CharSequence) replace6, String.valueOf(this.currentClick.getDownCoordinate().getY()));
            String str7 = MACRO_UP_X;
            C8255OooO0o0.OooOO0o(str7, "MACRO_UP_X");
            String replace8 = new Regex(str7).replace((CharSequence) replace7, String.valueOf(this.currentClick.getUpCoordinate().getX()));
            String str8 = MACRO_UP_Y;
            C8255OooO0o0.OooOO0o(str8, "MACRO_UP_Y");
            OooOO0O.sendTpat$default(m4336sendClickCoordinates$lambda0(HISPj7KHQ7), new C8044OooO0oO(new Regex(str8).replace((CharSequence) replace8, String.valueOf(this.currentClick.getUpCoordinate().getY()))).tpatKey(C7804OooO0Oo.COORDINATE).build(), false, 2, (Object) null);
        }
    }

    /* renamed from: sendClickCoordinates$lambda-0  reason: not valid java name */
    private static final OooOO0O m4336sendClickCoordinates$lambda0(C8218SJowARcXwM sJowARcXwM) {
        return (OooOO0O) sJowARcXwM.getValue();
    }

    @NotNull
    public final SJowARcXwM getCurrentClick$vungle_ads_release() {
        return this.currentClick;
    }

    public final void trackCoordinate(@NotNull MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (this.advertisement.isClickCoordinatesTrackingEnabled()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.currentClick.setDownCoordinate(new OooO00o((int) motionEvent.getX(), (int) motionEvent.getY()));
            } else if (action == 1) {
                this.currentClick.setUpCoordinate(new OooO00o((int) motionEvent.getX(), (int) motionEvent.getY()));
                if (this.currentClick.ready()) {
                    sendClickCoordinates();
                }
            }
        }
    }
}
