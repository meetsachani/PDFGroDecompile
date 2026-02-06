package oOOO0O0O.o0Oo0OOo;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.OooO0OO;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.OooOooO.C0501eyd3OXAZgV;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.C4165OooOooO;
import oOOO0O0O.o0OOo0O.C4203o00000o0;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0OOo0O.C4205o00000oo;
import oOOO0O0O.o0OOo0O.C4209o0ooOO0;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0O.o0000;
import oOOO0O0O.o0OOo0O.o0000Ooo;
import oOOO0O0O.o0OOo0O.o00Ooo;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0oOoo00.C4858SJowARcXwM;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0Oo0OOo.OooOOOo  reason: case insensitive filesystem */
public final class C4603OooOOOo extends FrameLayout {
    private static final int MAX_UPDATE_INTERVAL_MS = 1000;
    private static final float[] PLAYBACK_SPEEDS = {0.25f, 0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    private static final int SETTINGS_AUDIO_TRACK_SELECTION_POSITION = 1;
    private static final int SETTINGS_PLAYBACK_SPEED_POSITION = 0;
    private long[] adGroupTimesMs;
    /* access modifiers changed from: private */
    @Nullable
    public final View audioTrackButton;
    /* access modifiers changed from: private */
    public final C4592OooO0OO audioTrackSelectionAdapter;
    private final float buttonAlphaDisabled;
    private final float buttonAlphaEnabled;
    private final C4593OooO0Oo componentListener;
    /* access modifiers changed from: private */
    public final C4607OooOo0 controlViewLayoutManager;
    private long currentWindowOffset;
    @Nullable
    private final TextView durationView;
    private long[] extraAdGroupTimesMs;
    private boolean[] extraPlayedAdGroups;
    /* access modifiers changed from: private */
    @Nullable
    public final View fastForwardButton;
    @Nullable
    private final TextView fastForwardButtonTextView;
    /* access modifiers changed from: private */
    public final StringBuilder formatBuilder;
    /* access modifiers changed from: private */
    public final Formatter formatter;
    @Nullable
    private final ImageView fullScreenButton;
    private final String fullScreenEnterContentDescription;
    private final Drawable fullScreenEnterDrawable;
    private final String fullScreenExitContentDescription;
    private final Drawable fullScreenExitDrawable;
    private boolean isAttachedToWindow;
    private boolean isFullScreen;
    @Nullable
    private final ImageView minimalFullScreenButton;
    private boolean multiWindowTimeBar;
    /* access modifiers changed from: private */
    public boolean needToHideBars;
    /* access modifiers changed from: private */
    @Nullable
    public final View nextButton;
    @Nullable
    private C4595OooO0o0 onFullScreenModeChangedListener;
    private final C4203o00000o0 period;
    /* access modifiers changed from: private */
    @Nullable
    public final View playPauseButton;
    /* access modifiers changed from: private */
    public final C4594OooO0o playbackSpeedAdapter;
    /* access modifiers changed from: private */
    @Nullable
    public final View playbackSpeedButton;
    private boolean[] playedAdGroups;
    /* access modifiers changed from: private */
    @Nullable
    public C4209o0ooOO0 player;
    /* access modifiers changed from: private */
    @Nullable
    public final TextView positionView;
    /* access modifiers changed from: private */
    @Nullable
    public final View previousButton;
    @Nullable
    private C4596OooO0oO progressUpdateListener;
    private final String repeatAllButtonContentDescription;
    private final Drawable repeatAllButtonDrawable;
    private final String repeatOffButtonContentDescription;
    private final Drawable repeatOffButtonDrawable;
    private final String repeatOneButtonContentDescription;
    private final Drawable repeatOneButtonDrawable;
    /* access modifiers changed from: private */
    @Nullable
    public final ImageView repeatToggleButton;
    /* access modifiers changed from: private */
    public int repeatToggleModes = 0;
    private final Resources resources;
    /* access modifiers changed from: private */
    @Nullable
    public final View rewindButton;
    @Nullable
    private final TextView rewindButtonTextView;
    /* access modifiers changed from: private */
    public boolean scrubbing;
    /* access modifiers changed from: private */
    public final C4589OooO settingsAdapter;
    /* access modifiers changed from: private */
    @Nullable
    public final View settingsButton;
    private final RecyclerView settingsView;
    /* access modifiers changed from: private */
    public final PopupWindow settingsWindow;
    private final int settingsWindowMargin;
    private boolean showMultiWindowTimeBar;
    private int showTimeoutMs = 5000;
    /* access modifiers changed from: private */
    @Nullable
    public final ImageView shuffleButton;
    private final Drawable shuffleOffButtonDrawable;
    private final String shuffleOffContentDescription;
    private final Drawable shuffleOnButtonDrawable;
    private final String shuffleOnContentDescription;
    /* access modifiers changed from: private */
    @Nullable
    public final ImageView subtitleButton;
    /* access modifiers changed from: private */
    public final Drawable subtitleOffButtonDrawable;
    /* access modifiers changed from: private */
    public final String subtitleOffContentDescription;
    /* access modifiers changed from: private */
    public final Drawable subtitleOnButtonDrawable;
    /* access modifiers changed from: private */
    public final String subtitleOnContentDescription;
    /* access modifiers changed from: private */
    public final C4599OooOO0O textTrackSelectionAdapter;
    @Nullable
    private final C4614OooOoo0 timeBar;
    private int timeBarMinUpdateIntervalMs = 200;
    private final C4613OooOoo trackNameProvider;
    private final Runnable updateProgressAction;
    private final CopyOnWriteArrayList<OooOOOO> visibilityListeners;
    @Nullable
    private final View vrButton;
    private final o0000Ooo window;

    static {
        C4165OooOooO.HISPj7KHQ7("goog.exo.ui");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C4603OooOOOo(android.content.Context r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3)
            r4 = 5000(0x1388, float:7.006E-42)
            r0.showTimeoutMs = r4
            r0.repeatToggleModes = r3
            r4 = 200(0xc8, float:2.8E-43)
            r0.timeBarMinUpdateIntervalMs = r4
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r17)
            r5 = 2131558570(0x7f0d00aa, float:1.874246E38)
            r4.inflate(r5, r0)
            r4 = 262144(0x40000, float:3.67342E-40)
            r0.setDescendantFocusability(r4)
            oOOO0O0O.o0Oo0OOo.OooO0Oo r4 = new oOOO0O0O.o0Oo0OOo.OooO0Oo
            r4.<init>(r0)
            r0.componentListener = r4
            java.util.concurrent.CopyOnWriteArrayList r5 = new java.util.concurrent.CopyOnWriteArrayList
            r5.<init>()
            r0.visibilityListeners = r5
            oOOO0O0O.o0OOo0O.o00000o0 r5 = new oOOO0O0O.o0OOo0O.o00000o0
            r5.<init>()
            r0.period = r5
            oOOO0O0O.o0OOo0O.o0000Ooo r5 = new oOOO0O0O.o0OOo0O.o0000Ooo
            r5.<init>()
            r0.window = r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r0.formatBuilder = r5
            java.util.Formatter r6 = new java.util.Formatter
            java.util.Locale r7 = java.util.Locale.getDefault()
            r6.<init>(r5, r7)
            r0.formatter = r6
            long[] r5 = new long[r3]
            r0.adGroupTimesMs = r5
            boolean[] r5 = new boolean[r3]
            r0.playedAdGroups = r5
            long[] r5 = new long[r3]
            r0.extraAdGroupTimesMs = r5
            boolean[] r5 = new boolean[r3]
            r0.extraPlayedAdGroups = r5
            oOOO0O0O.o0OOo0o.cWbN6pumKk r5 = new oOOO0O0O.o0OOo0o.cWbN6pumKk
            r6 = 4
            r5.<init>(r0, r6)
            r0.updateProgressAction = r5
            r5 = 2131362419(0x7f0a0273, float:1.8344618E38)
            android.view.View r5 = r0.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r0.durationView = r5
            r5 = 2131362438(0x7f0a0286, float:1.8344657E38)
            android.view.View r5 = r0.findViewById(r5)
            android.widget.TextView r5 = (android.widget.TextView) r5
            r0.positionView = r5
            r5 = 2131362450(0x7f0a0292, float:1.834468E38)
            android.view.View r5 = r0.findViewById(r5)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r0.subtitleButton = r5
            if (r5 == 0) goto L_0x008e
            r5.setOnClickListener(r4)
        L_0x008e:
            r6 = 2131362425(0x7f0a0279, float:1.834463E38)
            android.view.View r6 = r0.findViewById(r6)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r0.fullScreenButton = r6
            com.facebook.cWbN6pumKk r7 = new com.facebook.cWbN6pumKk
            r8 = 15
            r7.<init>(r0, r8)
            r8 = 8
            if (r6 != 0) goto L_0x00a5
            goto L_0x00ab
        L_0x00a5:
            r6.setVisibility(r8)
            r6.setOnClickListener(r7)
        L_0x00ab:
            r6 = 2131362429(0x7f0a027d, float:1.8344638E38)
            android.view.View r6 = r0.findViewById(r6)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r0.minimalFullScreenButton = r6
            com.facebook.cWbN6pumKk r7 = new com.facebook.cWbN6pumKk
            r9 = 15
            r7.<init>(r0, r9)
            if (r6 != 0) goto L_0x00c0
            goto L_0x00c6
        L_0x00c0:
            r6.setVisibility(r8)
            r6.setOnClickListener(r7)
        L_0x00c6:
            r6 = 2131362445(0x7f0a028d, float:1.834467E38)
            android.view.View r6 = r0.findViewById(r6)
            r0.settingsButton = r6
            if (r6 == 0) goto L_0x00d4
            r6.setOnClickListener(r4)
        L_0x00d4:
            r6 = 2131362437(0x7f0a0285, float:1.8344655E38)
            android.view.View r6 = r0.findViewById(r6)
            r0.playbackSpeedButton = r6
            if (r6 == 0) goto L_0x00e2
            r6.setOnClickListener(r4)
        L_0x00e2:
            r6 = 2131362409(0x7f0a0269, float:1.8344598E38)
            android.view.View r6 = r0.findViewById(r6)
            r0.audioTrackButton = r6
            if (r6 == 0) goto L_0x00f0
            r6.setOnClickListener(r4)
        L_0x00f0:
            r6 = 2131362440(0x7f0a0288, float:1.834466E38)
            android.view.View r7 = r0.findViewById(r6)
            oOOO0O0O.o0Oo0OOo.OooOoo0 r7 = (oOOO0O0O.o0Oo0OOo.C4614OooOoo0) r7
            r8 = 2131362441(0x7f0a0289, float:1.8344663E38)
            android.view.View r8 = r0.findViewById(r8)
            if (r7 == 0) goto L_0x0105
            r0.timeBar = r7
            goto L_0x012b
        L_0x0105:
            if (r8 == 0) goto L_0x0129
            oOOO0O0O.o0Oo0OOo.R7N8DF4OVS r7 = new oOOO0O0O.o0Oo0OOo.R7N8DF4OVS
            r7.<init>(r1)
            r7.setId(r6)
            android.view.ViewGroup$LayoutParams r6 = r8.getLayoutParams()
            r7.setLayoutParams(r6)
            android.view.ViewParent r6 = r8.getParent()
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            int r9 = r6.indexOfChild(r8)
            r6.removeView(r8)
            r6.addView(r7, r9)
            r0.timeBar = r7
            goto L_0x012b
        L_0x0129:
            r0.timeBar = r2
        L_0x012b:
            oOOO0O0O.o0Oo0OOo.OooOoo0 r6 = r0.timeBar
            if (r6 == 0) goto L_0x0134
            oOOO0O0O.o0Oo0OOo.R7N8DF4OVS r6 = (oOOO0O0O.o0Oo0OOo.C4620R7N8DF4OVS) r6
            r6.Wja3o2vx62(r4)
        L_0x0134:
            r6 = 2131362436(0x7f0a0284, float:1.8344653E38)
            android.view.View r6 = r0.findViewById(r6)
            r0.playPauseButton = r6
            if (r6 == 0) goto L_0x0142
            r6.setOnClickListener(r4)
        L_0x0142:
            r6 = 2131362439(0x7f0a0287, float:1.8344659E38)
            android.view.View r6 = r0.findViewById(r6)
            r0.previousButton = r6
            if (r6 == 0) goto L_0x0150
            r6.setOnClickListener(r4)
        L_0x0150:
            r7 = 2131362430(0x7f0a027e, float:1.834464E38)
            android.view.View r7 = r0.findViewById(r7)
            r0.nextButton = r7
            if (r7 == 0) goto L_0x015e
            r7.setOnClickListener(r4)
        L_0x015e:
            r8 = 2131296263(0x7f090007, float:1.8210438E38)
            android.graphics.Typeface r8 = oOOO0O0O.o000OOoO.C1447OooO0oO.Wja3o2vx62(r8, r1)
            r9 = 2131362443(0x7f0a028b, float:1.8344667E38)
            android.view.View r9 = r0.findViewById(r9)
            if (r9 != 0) goto L_0x0178
            r10 = 2131362444(0x7f0a028c, float:1.8344669E38)
            android.view.View r10 = r0.findViewById(r10)
            android.widget.TextView r10 = (android.widget.TextView) r10
            goto L_0x0179
        L_0x0178:
            r10 = r2
        L_0x0179:
            r0.rewindButtonTextView = r10
            if (r10 == 0) goto L_0x0180
            r10.setTypeface(r8)
        L_0x0180:
            if (r9 != 0) goto L_0x0183
            r9 = r10
        L_0x0183:
            r0.rewindButton = r9
            if (r9 == 0) goto L_0x018a
            r9.setOnClickListener(r4)
        L_0x018a:
            r10 = 2131362423(0x7f0a0277, float:1.8344626E38)
            android.view.View r10 = r0.findViewById(r10)
            if (r10 != 0) goto L_0x019d
            r11 = 2131362424(0x7f0a0278, float:1.8344628E38)
            android.view.View r11 = r0.findViewById(r11)
            android.widget.TextView r11 = (android.widget.TextView) r11
            goto L_0x019e
        L_0x019d:
            r11 = r2
        L_0x019e:
            r0.fastForwardButtonTextView = r11
            if (r11 == 0) goto L_0x01a5
            r11.setTypeface(r8)
        L_0x01a5:
            if (r10 != 0) goto L_0x01a8
            r10 = r11
        L_0x01a8:
            r0.fastForwardButton = r10
            if (r10 == 0) goto L_0x01af
            r10.setOnClickListener(r4)
        L_0x01af:
            r8 = 2131362442(0x7f0a028a, float:1.8344665E38)
            android.view.View r8 = r0.findViewById(r8)
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r0.repeatToggleButton = r8
            if (r8 == 0) goto L_0x01bf
            r8.setOnClickListener(r4)
        L_0x01bf:
            r11 = 2131362447(0x7f0a028f, float:1.8344675E38)
            android.view.View r11 = r0.findViewById(r11)
            android.widget.ImageView r11 = (android.widget.ImageView) r11
            r0.shuffleButton = r11
            if (r11 == 0) goto L_0x01cf
            r11.setOnClickListener(r4)
        L_0x01cf:
            android.content.res.Resources r12 = r17.getResources()
            r0.resources = r12
            r13 = 2131427360(0x7f0b0020, float:1.8476334E38)
            int r13 = r12.getInteger(r13)
            float r13 = (float) r13
            r14 = 1120403456(0x42c80000, float:100.0)
            float r13 = r13 / r14
            r0.buttonAlphaEnabled = r13
            r13 = 2131427359(0x7f0b001f, float:1.8476332E38)
            int r13 = r12.getInteger(r13)
            float r13 = (float) r13
            float r13 = r13 / r14
            r0.buttonAlphaDisabled = r13
            r13 = 2131362455(0x7f0a0297, float:1.8344691E38)
            android.view.View r13 = r0.findViewById(r13)
            r0.vrButton = r13
            if (r13 == 0) goto L_0x01fb
            r0.Oooo0o0(r13, r3)
        L_0x01fb:
            oOOO0O0O.o0Oo0OOo.OooOo0 r14 = new oOOO0O0O.o0Oo0OOo.OooOo0
            r14.<init>(r0)
            r0.controlViewLayoutManager = r14
            r15 = 1
            r14.OooOo(r15)
            r3 = 2131952405(0x7f130315, float:1.9541252E38)
            java.lang.String r3 = r12.getString(r3)
            r15 = 2131231317(0x7f080255, float:1.8078712E38)
            android.graphics.drawable.Drawable r15 = r12.getDrawable(r15)
            r2 = 2131952438(0x7f130336, float:1.9541319E38)
            java.lang.String r2 = r12.getString(r2)
            java.lang.String[] r2 = new java.lang.String[]{r3, r2}
            r3 = 2131231299(0x7f080243, float:1.8078675E38)
            android.graphics.drawable.Drawable r3 = r12.getDrawable(r3)
            android.graphics.drawable.Drawable[] r3 = new android.graphics.drawable.Drawable[]{r15, r3}
            oOOO0O0O.o0Oo0OOo.OooO r15 = new oOOO0O0O.o0Oo0OOo.OooO
            r15.<init>(r0, r2, r3)
            r0.settingsAdapter = r15
            r2 = 2131166183(0x7f0703e7, float:1.7946604E38)
            int r2 = r12.getDimensionPixelSize(r2)
            r0.settingsWindowMargin = r2
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r17)
            r2 = 2131558572(0x7f0d00ac, float:1.8742464E38)
            r3 = 0
            android.view.View r1 = r1.inflate(r2, r3)
            androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
            r0.settingsView = r1
            r1.setAdapter(r15)
            androidx.recyclerview.widget.LinearLayoutManager r2 = new androidx.recyclerview.widget.LinearLayoutManager
            r16.getContext()
            r2.<init>()
            r1.setLayoutManager(r2)
            android.widget.PopupWindow r2 = new android.widget.PopupWindow
            r3 = -2
            r15 = 1
            r2.<init>(r1, r3, r3, r15)
            r0.settingsWindow = r2
            int r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            r3 = 23
            if (r1 >= r3) goto L_0x0270
            android.graphics.drawable.ColorDrawable r1 = new android.graphics.drawable.ColorDrawable
            r3 = 0
            r1.<init>(r3)
            r2.setBackgroundDrawable(r1)
        L_0x0270:
            r2.setOnDismissListener(r4)
            r0.needToHideBars = r15
            oOOO0O0O.o0Oo0OOo.cWbN6pumKk r1 = new oOOO0O0O.o0Oo0OOo.cWbN6pumKk
            android.content.res.Resources r2 = r16.getResources()
            r1.<init>(r2)
            r0.trackNameProvider = r1
            r1 = 2131231319(0x7f080257, float:1.8078716E38)
            android.graphics.drawable.Drawable r1 = r12.getDrawable(r1)
            r0.subtitleOnButtonDrawable = r1
            r1 = 2131231318(0x7f080256, float:1.8078714E38)
            android.graphics.drawable.Drawable r1 = r12.getDrawable(r1)
            r0.subtitleOffButtonDrawable = r1
            r1 = 2131952394(0x7f13030a, float:1.954123E38)
            java.lang.String r1 = r12.getString(r1)
            r0.subtitleOnContentDescription = r1
            r1 = 2131952393(0x7f130309, float:1.9541227E38)
            java.lang.String r1 = r12.getString(r1)
            r0.subtitleOffContentDescription = r1
            oOOO0O0O.o0Oo0OOo.OooOO0O r1 = new oOOO0O0O.o0Oo0OOo.OooOO0O
            r1.<init>(r0)
            r0.textTrackSelectionAdapter = r1
            oOOO0O0O.o0Oo0OOo.OooO0OO r1 = new oOOO0O0O.o0Oo0OOo.OooO0OO
            r1.<init>(r0)
            r0.audioTrackSelectionAdapter = r1
            oOOO0O0O.o0Oo0OOo.OooO0o r1 = new oOOO0O0O.o0Oo0OOo.OooO0o
            r2 = 2130903041(0x7f030001, float:1.7412889E38)
            java.lang.String[] r2 = r12.getStringArray(r2)
            float[] r3 = PLAYBACK_SPEEDS
            r1.<init>(r0, r2, r3)
            r0.playbackSpeedAdapter = r1
            r1 = 2131231303(0x7f080247, float:1.8078683E38)
            android.graphics.drawable.Drawable r1 = r12.getDrawable(r1)
            r0.fullScreenExitDrawable = r1
            r1 = 2131231302(0x7f080246, float:1.8078681E38)
            android.graphics.drawable.Drawable r1 = r12.getDrawable(r1)
            r0.fullScreenEnterDrawable = r1
            r1 = 2131231311(0x7f08024f, float:1.80787E38)
            android.graphics.drawable.Drawable r1 = r12.getDrawable(r1)
            r0.repeatOffButtonDrawable = r1
            r1 = 2131231312(0x7f080250, float:1.8078701E38)
            android.graphics.drawable.Drawable r1 = r12.getDrawable(r1)
            r0.repeatOneButtonDrawable = r1
            r1 = 2131231310(0x7f08024e, float:1.8078697E38)
            android.graphics.drawable.Drawable r1 = r12.getDrawable(r1)
            r0.repeatAllButtonDrawable = r1
            r1 = 2131231316(0x7f080254, float:1.807871E38)
            android.graphics.drawable.Drawable r1 = r12.getDrawable(r1)
            r0.shuffleOnButtonDrawable = r1
            r1 = 2131231315(0x7f080253, float:1.8078708E38)
            android.graphics.drawable.Drawable r1 = r12.getDrawable(r1)
            r0.shuffleOffButtonDrawable = r1
            r1 = 2131952398(0x7f13030e, float:1.9541238E38)
            java.lang.String r1 = r12.getString(r1)
            r0.fullScreenExitContentDescription = r1
            r1 = 2131952397(0x7f13030d, float:1.9541236E38)
            java.lang.String r1 = r12.getString(r1)
            r0.fullScreenEnterContentDescription = r1
            r1 = 2131952408(0x7f130318, float:1.9541258E38)
            java.lang.String r1 = r12.getString(r1)
            r0.repeatOffButtonContentDescription = r1
            r1 = 2131952409(0x7f130319, float:1.954126E38)
            java.lang.String r1 = r12.getString(r1)
            r0.repeatOneButtonContentDescription = r1
            r1 = 2131952407(0x7f130317, float:1.9541256E38)
            java.lang.String r1 = r12.getString(r1)
            r0.repeatAllButtonContentDescription = r1
            r1 = 2131952415(0x7f13031f, float:1.9541272E38)
            java.lang.String r1 = r12.getString(r1)
            r0.shuffleOnContentDescription = r1
            r1 = 2131952414(0x7f13031e, float:1.954127E38)
            java.lang.String r1 = r12.getString(r1)
            r0.shuffleOffContentDescription = r1
            r1 = 2131362411(0x7f0a026b, float:1.8344602E38)
            android.view.View r1 = r0.findViewById(r1)
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r2 = 1
            r14.OooOoO0(r1, r2)
            r14.OooOoO0(r10, r2)
            r14.OooOoO0(r9, r2)
            r14.OooOoO0(r6, r2)
            r14.OooOoO0(r7, r2)
            r1 = 0
            r14.OooOoO0(r11, r1)
            r14.OooOoO0(r5, r1)
            r14.OooOoO0(r13, r1)
            int r3 = r0.repeatToggleModes
            if (r3 == 0) goto L_0x0369
            r3 = r2
            goto L_0x036a
        L_0x0369:
            r3 = r1
        L_0x036a:
            r14.OooOoO0(r8, r3)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooOO0o r1 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooOO0o
            r2 = 1
            r1.<init>(r0, r2)
            r0.addOnLayoutChangeListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0OOo.C4603OooOOOo.<init>(android.content.Context):void");
    }

    public static void HISPj7KHQ7(C4603OooOOOo oooOOOo) {
        if (oooOOOo.onFullScreenModeChangedListener != null) {
            boolean z = !oooOOOo.isFullScreen;
            oooOOOo.isFullScreen = z;
            ImageView imageView = oooOOOo.fullScreenButton;
            if (imageView != null) {
                if (z) {
                    imageView.setImageDrawable(oooOOOo.fullScreenExitDrawable);
                    imageView.setContentDescription(oooOOOo.fullScreenExitContentDescription);
                } else {
                    imageView.setImageDrawable(oooOOOo.fullScreenEnterDrawable);
                    imageView.setContentDescription(oooOOOo.fullScreenEnterContentDescription);
                }
            }
            ImageView imageView2 = oooOOOo.minimalFullScreenButton;
            boolean z2 = oooOOOo.isFullScreen;
            if (imageView2 != null) {
                if (z2) {
                    imageView2.setImageDrawable(oooOOOo.fullScreenExitDrawable);
                    imageView2.setContentDescription(oooOOOo.fullScreenExitContentDescription);
                } else {
                    imageView2.setImageDrawable(oooOOOo.fullScreenEnterDrawable);
                    imageView2.setContentDescription(oooOOOo.fullScreenEnterContentDescription);
                }
            }
            C4595OooO0o0 oooO0o0 = oooOOOo.onFullScreenModeChangedListener;
            if (oooO0o0 != null) {
                ((C4608OooOo0O) oooO0o0).o0000OO0.getClass();
            }
        }
    }

    public static void OooOOo(C4603OooOOOo oooOOOo, int i) {
        if (i == 0) {
            C4594OooO0o oooO0o = oooOOOo.playbackSpeedAdapter;
            View view = oooOOOo.settingsButton;
            view.getClass();
            oooOOOo.OooOoOO(oooO0o, view);
        } else if (i == 1) {
            C4592OooO0OO oooO0OO = oooOOOo.audioTrackSelectionAdapter;
            View view2 = oooOOOo.settingsButton;
            view2.getClass();
            oooOOOo.OooOoOO(oooO0OO, view2);
        } else {
            oooOOOo.settingsWindow.dismiss();
        }
    }

    public static void OyIbF7L6XB(C4603OooOOOo oooOOOo, C4209o0ooOO0 o0oooo0, long j) {
        int i;
        oooOOOo.getClass();
        C4159OooOo0o oooOo0o = (C4159OooOo0o) o0oooo0;
        C4204o00000oO Oooooo = oooOo0o.Oooooo();
        if (oooOOOo.multiWindowTimeBar && !Oooooo.OooO0oo()) {
            int OooO0oO = Oooooo.OooO0oO();
            i = 0;
            while (true) {
                long OooOoOO = C4650Oooo0o0.OooOoOO(Oooooo.OooO0o0(i, oooOOOo.window, 0).o0000oOo);
                if (j < OooOoOO) {
                    break;
                } else if (i == OooO0oO - 1) {
                    j = OooOoOO;
                    break;
                } else {
                    j -= OooOoOO;
                    i++;
                }
            }
        } else {
            i = oooOo0o.OooooO0();
        }
        oooOo0o.o0000Oo();
        oooOo0o.o00000O(j, i, false);
        oooOOOo.Oooo();
    }

    public static void Wja3o2vx62(C4603OooOOOo oooOOOo, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        oooOOOo.getClass();
        int i9 = i4 - i2;
        int i10 = i8 - i6;
        if (!(i3 - i == i7 - i5 && i9 == i10) && oooOOOo.settingsWindow.isShowing()) {
            oooOOOo.OoooO0();
            oooOOOo.settingsWindow.update(view, (oooOOOo.getWidth() - oooOOOo.settingsWindow.getWidth()) - oooOOOo.settingsWindowMargin, (-oooOOOo.settingsWindow.getHeight()) - oooOOOo.settingsWindowMargin, -1, -1);
        }
    }

    /* access modifiers changed from: private */
    public void setPlaybackSpeed(float f) {
        C4209o0ooOO0 o0oooo0 = this.player;
        if (o0oooo0 != null) {
            C4159OooOo0o oooOo0o = (C4159OooOo0o) o0oooo0;
            oooOo0o.o0000(new o00Ooo(f, oooOo0o.o00Oo0().o0000OO));
        }
    }

    public final boolean OooOoO(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        C4209o0ooOO0 o0oooo0 = this.player;
        if (o0oooo0 == null || (keyCode != 90 && keyCode != 89 && keyCode != 85 && keyCode != 79 && keyCode != 126 && keyCode != 127 && keyCode != 87 && keyCode != 88)) {
            return false;
        }
        if (keyEvent.getAction() == 0) {
            if (keyCode == 90) {
                if (((C4159OooOo0o) o0oooo0).o00Ooo() != 4) {
                    C0501eyd3OXAZgV eyd3oxazgv = (C0501eyd3OXAZgV) o0oooo0;
                    eyd3oxazgv.OooOOo0(((C4159OooOo0o) eyd3oxazgv).o0ooOO0());
                }
            } else if (keyCode == 89) {
                C0501eyd3OXAZgV eyd3oxazgv2 = (C0501eyd3OXAZgV) o0oooo0;
                eyd3oxazgv2.OooOOo0(-((C4159OooOo0o) eyd3oxazgv2).o00oO0O());
            } else if (keyEvent.getRepeatCount() == 0) {
                if (keyCode == 79 || keyCode == 85) {
                    C4159OooOo0o oooOo0o = (C4159OooOo0o) o0oooo0;
                    int o00Ooo = oooOo0o.o00Ooo();
                    if (o00Ooo == 1 || o00Ooo == 4 || !oooOo0o.o00O0O()) {
                        int o00Ooo2 = oooOo0o.o00Ooo();
                        if (o00Ooo2 == 1) {
                            oooOo0o.o000000O();
                        } else if (o00Ooo2 == 4) {
                            int OooooO0 = oooOo0o.OooooO0();
                            oooOo0o.o0000Oo();
                            oooOo0o.o00000O(C.TIME_UNSET, OooooO0, false);
                        }
                        oooOo0o.o00000oo(true);
                    } else {
                        oooOo0o.o00000oo(false);
                    }
                } else if (keyCode == 87) {
                    ((C0501eyd3OXAZgV) o0oooo0).OooOOOo();
                } else if (keyCode == 88) {
                    ((C0501eyd3OXAZgV) o0oooo0).OooOOo();
                } else if (keyCode == 126) {
                    C4159OooOo0o oooOo0o2 = (C4159OooOo0o) o0oooo0;
                    int o00Ooo3 = oooOo0o2.o00Ooo();
                    if (o00Ooo3 == 1) {
                        oooOo0o2.o000000O();
                    } else if (o00Ooo3 == 4) {
                        int OooooO02 = oooOo0o2.OooooO0();
                        oooOo0o2.o0000Oo();
                        oooOo0o2.o00000O(C.TIME_UNSET, OooooO02, false);
                    }
                    oooOo0o2.o00000oo(true);
                } else if (keyCode == 127) {
                    ((C4159OooOo0o) ((C0501eyd3OXAZgV) o0oooo0)).o00000oo(false);
                }
            }
        }
        return true;
    }

    public final void OooOoO0(OooOOOO oooOOOO) {
        oooOOOO.getClass();
        this.visibilityListeners.add(oooOOOO);
    }

    public final void OooOoOO(OooO0OO oooO0OO, View view) {
        this.settingsView.setAdapter(oooO0OO);
        OoooO0();
        this.needToHideBars = false;
        this.settingsWindow.dismiss();
        this.needToHideBars = true;
        this.settingsWindow.showAsDropDown(view, (getWidth() - this.settingsWindow.getWidth()) - this.settingsWindowMargin, (-this.settingsWindow.getHeight()) - this.settingsWindowMargin);
    }

    public final void OooOoo() {
        this.controlViewLayoutManager.OooOO0o();
    }

    public final ImmutableList OooOoo0(o0000 o0000, int i) {
        C8275HISPj7KHQ7.OooO(4, "initialCapacity");
        Object[] objArr = new Object[4];
        ImmutableList HISPj7KHQ7 = o0000.HISPj7KHQ7();
        int i2 = 0;
        for (int i3 = 0; i3 < HISPj7KHQ7.size(); i3++) {
            C4205o00000oo o00000oo = (C4205o00000oo) HISPj7KHQ7.get(i3);
            if (o00000oo.eyd3OXAZgV() == i) {
                for (int i4 = 0; i4 < o00000oo.o0000OO0; i4++) {
                    if (o00000oo.cWbN6pumKk(i4)) {
                        Oooo000 Wja3o2vx62 = o00000oo.Wja3o2vx62(i4);
                        if ((Wja3o2vx62.o0000OOo & 2) == 0) {
                            C4600OooOO0o oooOO0o = new C4600OooOO0o(o0000, i3, i4, ((C4623cWbN6pumKk) this.trackNameProvider).eyd3OXAZgV(Wja3o2vx62));
                            int i5 = i2 + 1;
                            if (objArr.length < i5) {
                                objArr = Arrays.copyOf(objArr, Wja3o2vx62.OooOOo(objArr.length, i5));
                            }
                            objArr[i2] = oooOO0o;
                            i2 = i5;
                        }
                    }
                }
            }
        }
        return ImmutableList.asImmutableList(objArr, i2);
    }

    public final void OooOooO() {
        this.controlViewLayoutManager.OooOOO();
    }

    public final boolean OooOooo() {
        return this.controlViewLayoutManager.OooOOOo();
    }

    public final void Oooo() {
        long j;
        long j2;
        if (Oooo000() && this.isAttachedToWindow) {
            C4209o0ooOO0 o0oooo0 = this.player;
            if (o0oooo0 != null) {
                C4159OooOo0o oooOo0o = (C4159OooOo0o) o0oooo0;
                j2 = oooOo0o.OoooOoO() + this.currentWindowOffset;
                j = oooOo0o.OoooOo0() + this.currentWindowOffset;
            } else {
                j2 = 0;
                j = 0;
            }
            TextView textView = this.positionView;
            if (textView != null && !this.scrubbing) {
                textView.setText(C4650Oooo0o0.OooOO0o(this.formatBuilder, this.formatter, j2));
            }
            C4614OooOoo0 oooOoo0 = this.timeBar;
            if (oooOoo0 != null) {
                ((C4620R7N8DF4OVS) oooOoo0).setPosition(j2);
                ((C4620R7N8DF4OVS) this.timeBar).setBufferedPosition(j);
            }
            removeCallbacks(this.updateProgressAction);
            int o00Ooo = o0oooo0 == null ? 1 : ((C4159OooOo0o) o0oooo0).o00Ooo();
            long j3 = 1000;
            if (o0oooo0 != null) {
                C4159OooOo0o oooOo0o2 = (C4159OooOo0o) ((C0501eyd3OXAZgV) o0oooo0);
                if (oooOo0o2.o00Ooo() == 3 && oooOo0o2.o00O0O() && oooOo0o2.o00o0O() == 0) {
                    C4614OooOoo0 oooOoo02 = this.timeBar;
                    long min = Math.min(oooOoo02 != null ? ((C4620R7N8DF4OVS) oooOoo02).getPreferredUpdateDelay() : 1000, 1000 - (j2 % 1000));
                    float f = ((C4159OooOo0o) o0oooo0).o00Oo0().o0000OO0;
                    if (f > 0.0f) {
                        j3 = (long) (((float) min) / f);
                    }
                    postDelayed(this.updateProgressAction, C4650Oooo0o0.OooO00o(j3, (long) this.timeBarMinUpdateIntervalMs, 1000));
                    return;
                }
            }
            if (o00Ooo != 4 && o00Ooo != 1) {
                postDelayed(this.updateProgressAction, 1000);
            }
        }
    }

    public final void Oooo0() {
        View view = this.playPauseButton;
        if (view != null) {
            view.requestFocus();
        }
    }

    public final boolean Oooo000() {
        return getVisibility() == 0;
    }

    public final void Oooo00O() {
        Iterator<OooOOOO> it2 = this.visibilityListeners.iterator();
        while (it2.hasNext()) {
            getVisibility();
            ((C4608OooOo0O) it2.next()).o0000OO0.OooO();
        }
    }

    public final void Oooo00o(OooOOOO oooOOOO) {
        this.visibilityListeners.remove(oooOOOO);
    }

    public final void Oooo0O0() {
        this.controlViewLayoutManager.OooOoo0();
    }

    public final void Oooo0OO() {
        Oooo0oO();
        Oooo0o();
        OoooO00();
        OoooO0O();
        OoooOO0();
        Oooo0oo();
        OoooO();
    }

    public final void Oooo0o() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (Oooo000() && this.isAttachedToWindow) {
            C4209o0ooOO0 o0oooo0 = this.player;
            if (o0oooo0 != null) {
                C0501eyd3OXAZgV eyd3oxazgv = (C0501eyd3OXAZgV) o0oooo0;
                z4 = eyd3oxazgv.OooOO0O(5);
                z3 = eyd3oxazgv.OooOO0O(7);
                z2 = eyd3oxazgv.OooOO0O(11);
                z = eyd3oxazgv.OooOO0O(12);
                z5 = eyd3oxazgv.OooOO0O(9);
            } else {
                z4 = false;
                z5 = false;
                z3 = false;
                z2 = false;
                z = false;
            }
            if (z2) {
                C4209o0ooOO0 o0oooo02 = this.player;
                int o00oO0O = (int) ((o0oooo02 != null ? ((C4159OooOo0o) o0oooo02).o00oO0O() : 5000) / 1000);
                TextView textView = this.rewindButtonTextView;
                if (textView != null) {
                    textView.setText(String.valueOf(o00oO0O));
                }
                View view = this.rewindButton;
                if (view != null) {
                    view.setContentDescription(this.resources.getQuantityString(R.plurals.exo_controls_rewind_by_amount_description, o00oO0O, new Object[]{Integer.valueOf(o00oO0O)}));
                }
            }
            if (z) {
                C4209o0ooOO0 o0oooo03 = this.player;
                int o0ooOO0 = (int) ((o0oooo03 != null ? ((C4159OooOo0o) o0oooo03).o0ooOO0() : MBInterstitialActivity.WEB_LOAD_TIME) / 1000);
                TextView textView2 = this.fastForwardButtonTextView;
                if (textView2 != null) {
                    textView2.setText(String.valueOf(o0ooOO0));
                }
                View view2 = this.fastForwardButton;
                if (view2 != null) {
                    view2.setContentDescription(this.resources.getQuantityString(R.plurals.exo_controls_fastforward_by_amount_description, o0ooOO0, new Object[]{Integer.valueOf(o0ooOO0)}));
                }
            }
            Oooo0o0(this.previousButton, z3);
            Oooo0o0(this.rewindButton, z2);
            Oooo0o0(this.fastForwardButton, z);
            Oooo0o0(this.nextButton, z5);
            C4614OooOoo0 oooOoo0 = this.timeBar;
            if (oooOoo0 != null) {
                ((C4620R7N8DF4OVS) oooOoo0).setEnabled(z4);
            }
        }
    }

    public final void Oooo0o0(View view, boolean z) {
        if (view != null) {
            view.setEnabled(z);
            view.setAlpha(z ? this.buttonAlphaEnabled : this.buttonAlphaDisabled);
        }
    }

    public final void Oooo0oO() {
        if (Oooo000() && this.isAttachedToWindow && this.playPauseButton != null) {
            C4209o0ooOO0 o0oooo0 = this.player;
            if (o0oooo0 == null || ((C4159OooOo0o) o0oooo0).o00Ooo() == 4 || ((C4159OooOo0o) this.player).o00Ooo() == 1 || !((C4159OooOo0o) this.player).o00O0O()) {
                ((ImageView) this.playPauseButton).setImageDrawable(this.resources.getDrawable(R.drawable.exo_styled_controls_play));
                this.playPauseButton.setContentDescription(this.resources.getString(R.string.exo_controls_play_description));
                return;
            }
            ((ImageView) this.playPauseButton).setImageDrawable(this.resources.getDrawable(R.drawable.exo_styled_controls_pause));
            this.playPauseButton.setContentDescription(this.resources.getString(R.string.exo_controls_pause_description));
        }
    }

    public final void Oooo0oo() {
        C4209o0ooOO0 o0oooo0 = this.player;
        if (o0oooo0 != null) {
            this.playbackSpeedAdapter.eyd3OXAZgV(((C4159OooOo0o) o0oooo0).o00Oo0().o0000OO0);
            this.settingsAdapter.HISPj7KHQ7(0, this.playbackSpeedAdapter.Wja3o2vx62());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0137  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OoooO() {
        /*
            r21 = this;
            r0 = r21
            oOOO0O0O.o0OOo0O.o0ooOO0 r1 = r0.player
            if (r1 != 0) goto L_0x0007
            return
        L_0x0007:
            boolean r2 = r0.showMultiWindowTimeBar
            r3 = 1
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r6 = 0
            r8 = 0
            if (r2 == 0) goto L_0x003d
            r2 = r1
            oOOO0O0O.o0OOo0O.OooOo0o r2 = (oOOO0O0O.o0OOo0O.C4159OooOo0o) r2
            oOOO0O0O.o0OOo0O.o00000oO r2 = r2.Oooooo()
            oOOO0O0O.o0OOo0O.o0000Ooo r9 = r0.window
            int r10 = r2.OooO0oO()
            r11 = 100
            if (r10 <= r11) goto L_0x0026
            goto L_0x003d
        L_0x0026:
            int r10 = r2.OooO0oO()
            r11 = r8
        L_0x002b:
            if (r11 >= r10) goto L_0x003b
            oOOO0O0O.o0OOo0O.o0000Ooo r12 = r2.OooO0o0(r11, r9, r6)
            long r12 = r12.o0000oOo
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 != 0) goto L_0x0038
            goto L_0x003d
        L_0x0038:
            int r11 = r11 + 1
            goto L_0x002b
        L_0x003b:
            r2 = r3
            goto L_0x003e
        L_0x003d:
            r2 = r8
        L_0x003e:
            r0.multiWindowTimeBar = r2
            r0.currentWindowOffset = r6
            oOOO0O0O.o0OOo0O.OooOo0o r1 = (oOOO0O0O.o0OOo0O.C4159OooOo0o) r1
            oOOO0O0O.o0OOo0O.o00000oO r2 = r1.Oooooo()
            boolean r9 = r2.OooO0oo()
            if (r9 != 0) goto L_0x011e
            int r1 = r1.OooooO0()
            boolean r9 = r0.multiWindowTimeBar
            if (r9 == 0) goto L_0x0058
            r10 = r8
            goto L_0x0059
        L_0x0058:
            r10 = r1
        L_0x0059:
            if (r9 == 0) goto L_0x0061
            int r9 = r2.OooO0oO()
            int r9 = r9 - r3
            goto L_0x0062
        L_0x0061:
            r9 = r1
        L_0x0062:
            r11 = r6
            r13 = r8
        L_0x0064:
            if (r10 > r9) goto L_0x011c
            if (r10 != r1) goto L_0x006e
            long r14 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoOO(r11)
            r0.currentWindowOffset = r14
        L_0x006e:
            oOOO0O0O.o0OOo0O.o0000Ooo r14 = r0.window
            r2.OooO0o(r10, r14)
            oOOO0O0O.o0OOo0O.o0000Ooo r14 = r0.window
            long r6 = r14.o0000oOo
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 != 0) goto L_0x0083
            boolean r1 = r0.multiWindowTimeBar
            r1 = r1 ^ r3
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r1)
            goto L_0x011c
        L_0x0083:
            int r6 = r14.o0000oo0
        L_0x0085:
            oOOO0O0O.o0OOo0O.o0000Ooo r7 = r0.window
            int r14 = r7.o0000ooO
            if (r6 > r14) goto L_0x010c
            oOOO0O0O.o0OOo0O.o00000o0 r7 = r0.period
            r2.cWbN6pumKk(r6, r7, r8)
            oOOO0O0O.o0OOo0O.o00000o0 r7 = r0.period
            int r7 = r7.OooO0Oo()
            oOOO0O0O.o0OOo0O.o00000o0 r14 = r0.period
            int r14 = r14.eyd3OXAZgV()
        L_0x009c:
            if (r7 >= r14) goto L_0x0100
            oOOO0O0O.o0OOo0O.o00000o0 r3 = r0.period
            long r17 = r3.R7N8DF4OVS(r7)
            r19 = -9223372036854775808
            int r3 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r3 != 0) goto L_0x00ba
            oOOO0O0O.o0OOo0O.o00000o0 r3 = r0.period
            r20 = r9
            long r8 = r3.o0000OOo
            int r3 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r3 != 0) goto L_0x00b7
            r8 = 0
            goto L_0x00f9
        L_0x00b7:
            r17 = r8
            goto L_0x00bc
        L_0x00ba:
            r20 = r9
        L_0x00bc:
            oOOO0O0O.o0OOo0O.o00000o0 r3 = r0.period
            long r8 = r3.o0000Oo0
            long r17 = r17 + r8
            r8 = 0
            int r3 = (r17 > r8 ? 1 : (r17 == r8 ? 0 : -1))
            if (r3 < 0) goto L_0x00f9
            long[] r3 = r0.adGroupTimesMs
            int r15 = r3.length
            if (r13 != r15) goto L_0x00e3
            int r15 = r3.length
            if (r15 != 0) goto L_0x00d2
            r15 = 1
            goto L_0x00d5
        L_0x00d2:
            int r15 = r3.length
            int r15 = r15 * 2
        L_0x00d5:
            long[] r3 = java.util.Arrays.copyOf(r3, r15)
            r0.adGroupTimesMs = r3
            boolean[] r3 = r0.playedAdGroups
            boolean[] r3 = java.util.Arrays.copyOf(r3, r15)
            r0.playedAdGroups = r3
        L_0x00e3:
            long[] r3 = r0.adGroupTimesMs
            long r17 = r11 + r17
            long r15 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoOO(r17)
            r3[r13] = r15
            boolean[] r3 = r0.playedAdGroups
            oOOO0O0O.o0OOo0O.o00000o0 r15 = r0.period
            boolean r15 = r15.OooO0o0(r7)
            r3[r13] = r15
            int r13 = r13 + 1
        L_0x00f9:
            int r7 = r7 + 1
            r9 = r20
            r3 = 1
            r8 = 0
            goto L_0x009c
        L_0x0100:
            r20 = r9
            r8 = 0
            int r6 = r6 + 1
            r9 = r20
            r3 = 1
            r8 = 0
            goto L_0x0085
        L_0x010c:
            r20 = r9
            r8 = 0
            long r6 = r7.o0000oOo
            long r11 = r11 + r6
            int r10 = r10 + 1
            r6 = r8
            r9 = r20
            r3 = 1
            r8 = 0
            goto L_0x0064
        L_0x011c:
            r6 = r11
            goto L_0x0120
        L_0x011e:
            r8 = r6
            r13 = 0
        L_0x0120:
            long r1 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOoOO(r6)
            android.widget.TextView r3 = r0.durationView
            if (r3 == 0) goto L_0x0133
            java.lang.StringBuilder r4 = r0.formatBuilder
            java.util.Formatter r5 = r0.formatter
            java.lang.String r4 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooOO0o(r4, r5, r1)
            r3.setText(r4)
        L_0x0133:
            oOOO0O0O.o0Oo0OOo.OooOoo0 r3 = r0.timeBar
            if (r3 == 0) goto L_0x016e
            oOOO0O0O.o0Oo0OOo.R7N8DF4OVS r3 = (oOOO0O0O.o0Oo0OOo.C4620R7N8DF4OVS) r3
            r3.setDuration(r1)
            long[] r1 = r0.extraAdGroupTimesMs
            int r1 = r1.length
            int r2 = r13 + r1
            long[] r3 = r0.adGroupTimesMs
            int r4 = r3.length
            if (r2 <= r4) goto L_0x0154
            long[] r3 = java.util.Arrays.copyOf(r3, r2)
            r0.adGroupTimesMs = r3
            boolean[] r3 = r0.playedAdGroups
            boolean[] r3 = java.util.Arrays.copyOf(r3, r2)
            r0.playedAdGroups = r3
        L_0x0154:
            long[] r3 = r0.extraAdGroupTimesMs
            long[] r4 = r0.adGroupTimesMs
            r5 = 0
            java.lang.System.arraycopy(r3, r5, r4, r13, r1)
            boolean[] r3 = r0.extraPlayedAdGroups
            boolean[] r4 = r0.playedAdGroups
            java.lang.System.arraycopy(r3, r5, r4, r13, r1)
            oOOO0O0O.o0Oo0OOo.OooOoo0 r1 = r0.timeBar
            long[] r3 = r0.adGroupTimesMs
            boolean[] r4 = r0.playedAdGroups
            oOOO0O0O.o0Oo0OOo.R7N8DF4OVS r1 = (oOOO0O0O.o0Oo0OOo.C4620R7N8DF4OVS) r1
            r1.cWbN6pumKk(r3, r4, r2)
        L_0x016e:
            r21.Oooo()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0OOo.C4603OooOOOo.OoooO():void");
    }

    public final void OoooO0() {
        this.settingsView.measure(0, 0);
        this.settingsWindow.setWidth(Math.min(this.settingsView.getMeasuredWidth(), getWidth() - (this.settingsWindowMargin * 2)));
        this.settingsWindow.setHeight(Math.min(getHeight() - (this.settingsWindowMargin * 2), this.settingsView.getMeasuredHeight()));
    }

    public final void OoooO00() {
        ImageView imageView;
        if (Oooo000() && this.isAttachedToWindow && (imageView = this.repeatToggleButton) != null) {
            if (this.repeatToggleModes == 0) {
                Oooo0o0(imageView, false);
                return;
            }
            C4209o0ooOO0 o0oooo0 = this.player;
            if (o0oooo0 == null) {
                Oooo0o0(imageView, false);
                this.repeatToggleButton.setImageDrawable(this.repeatOffButtonDrawable);
                this.repeatToggleButton.setContentDescription(this.repeatOffButtonContentDescription);
                return;
            }
            Oooo0o0(imageView, true);
            int oo000o = ((C4159OooOo0o) o0oooo0).oo000o();
            if (oo000o == 0) {
                this.repeatToggleButton.setImageDrawable(this.repeatOffButtonDrawable);
                this.repeatToggleButton.setContentDescription(this.repeatOffButtonContentDescription);
            } else if (oo000o == 1) {
                this.repeatToggleButton.setImageDrawable(this.repeatOneButtonDrawable);
                this.repeatToggleButton.setContentDescription(this.repeatOneButtonContentDescription);
            } else if (oo000o == 2) {
                this.repeatToggleButton.setImageDrawable(this.repeatAllButtonDrawable);
                this.repeatToggleButton.setContentDescription(this.repeatAllButtonContentDescription);
            }
        }
    }

    public final void OoooO0O() {
        ImageView imageView;
        if (Oooo000() && this.isAttachedToWindow && (imageView = this.shuffleButton) != null) {
            C4209o0ooOO0 o0oooo0 = this.player;
            if (!this.controlViewLayoutManager.OooOO0(imageView)) {
                Oooo0o0(this.shuffleButton, false);
            } else if (o0oooo0 == null) {
                Oooo0o0(this.shuffleButton, false);
                this.shuffleButton.setImageDrawable(this.shuffleOffButtonDrawable);
                this.shuffleButton.setContentDescription(this.shuffleOffContentDescription);
            } else {
                Oooo0o0(this.shuffleButton, true);
                C4159OooOo0o oooOo0o = (C4159OooOo0o) o0oooo0;
                this.shuffleButton.setImageDrawable(oooOo0o.o0ooOOo() ? this.shuffleOnButtonDrawable : this.shuffleOffButtonDrawable);
                this.shuffleButton.setContentDescription(oooOo0o.o0ooOOo() ? this.shuffleOnContentDescription : this.shuffleOffContentDescription);
            }
        }
    }

    public final void OoooOO0() {
        C4599OooOO0O oooOO0O = this.textTrackSelectionAdapter;
        oooOO0O.getClass();
        oooOO0O.HISPj7KHQ7 = Collections.emptyList();
        C4592OooO0OO oooO0OO = this.audioTrackSelectionAdapter;
        oooO0OO.getClass();
        oooO0OO.HISPj7KHQ7 = Collections.emptyList();
        C4209o0ooOO0 o0oooo0 = this.player;
        boolean z = true;
        if (o0oooo0 != null && ((C0501eyd3OXAZgV) o0oooo0).OooOO0O(30) && ((C0501eyd3OXAZgV) this.player).OooOO0O(29)) {
            o0000 OoooooO = ((C4159OooOo0o) this.player).OoooooO();
            C4592OooO0OO oooO0OO2 = this.audioTrackSelectionAdapter;
            ImmutableList OooOoo0 = OooOoo0(OoooooO, 1);
            oooO0OO2.HISPj7KHQ7 = OooOoo0;
            C4603OooOOOo oooOOOo = oooO0OO2.eyd3OXAZgV;
            C4209o0ooOO0 o0oooo02 = oooOOOo.player;
            o0oooo02.getClass();
            C4858SJowARcXwM o0OOO0o = ((C4159OooOo0o) o0oooo02).o0OOO0o();
            if (!OooOoo0.isEmpty()) {
                if (oooO0OO2.DxDJysLV5r(o0OOO0o)) {
                    int i = 0;
                    while (true) {
                        if (i >= OooOoo0.size()) {
                            break;
                        }
                        C4600OooOO0o oooOO0o = (C4600OooOO0o) OooOoo0.get(i);
                        if (oooOO0o.HISPj7KHQ7.R7N8DF4OVS(oooOO0o.Wja3o2vx62)) {
                            oooOOOo.settingsAdapter.HISPj7KHQ7(1, oooOO0o.eyd3OXAZgV);
                            break;
                        }
                        i++;
                    }
                } else {
                    oooOOOo.settingsAdapter.HISPj7KHQ7(1, oooOOOo.getResources().getString(R.string.exo_track_selection_auto));
                }
            } else {
                oooOOOo.settingsAdapter.HISPj7KHQ7(1, oooOOOo.getResources().getString(R.string.exo_track_selection_none));
            }
            if (this.controlViewLayoutManager.OooOO0(this.subtitleButton)) {
                this.textTrackSelectionAdapter.DxDJysLV5r(OooOoo0(OoooooO, 3));
            } else {
                this.textTrackSelectionAdapter.DxDJysLV5r(ImmutableList.of());
            }
        }
        if (this.textTrackSelectionAdapter.getItemCount() <= 0) {
            z = false;
        }
        Oooo0o0(this.subtitleButton, z);
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return OooOoO(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Nullable
    public C4209o0ooOO0 getPlayer() {
        return this.player;
    }

    public int getRepeatToggleModes() {
        return this.repeatToggleModes;
    }

    public boolean getShowShuffleButton() {
        return this.controlViewLayoutManager.OooOO0(this.shuffleButton);
    }

    public boolean getShowSubtitleButton() {
        return this.controlViewLayoutManager.OooOO0(this.subtitleButton);
    }

    public int getShowTimeoutMs() {
        return this.showTimeoutMs;
    }

    public boolean getShowVrButton() {
        return this.controlViewLayoutManager.OooOO0(this.vrButton);
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.controlViewLayoutManager.OooOOo();
        this.isAttachedToWindow = true;
        if (this.controlViewLayoutManager.OooOOOo()) {
            this.controlViewLayoutManager.OooOo0o();
        }
        Oooo0OO();
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.controlViewLayoutManager.OooOOoo();
        this.isAttachedToWindow = false;
        removeCallbacks(this.updateProgressAction);
        this.controlViewLayoutManager.OooOo0O();
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.controlViewLayoutManager.OooOo00(i, i2, i3, i4);
    }

    public void setAnimationEnabled(boolean z) {
        this.controlViewLayoutManager.OooOo(z);
    }

    @Deprecated
    public void setOnFullScreenModeChangedListener(@Nullable C4595OooO0o0 oooO0o0) {
        this.onFullScreenModeChangedListener = oooO0o0;
        ImageView imageView = this.fullScreenButton;
        boolean z = true;
        boolean z2 = oooO0o0 != null;
        if (imageView != null) {
            if (z2) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        ImageView imageView2 = this.minimalFullScreenButton;
        if (oooO0o0 == null) {
            z = false;
        }
        if (imageView2 != null) {
            if (z) {
                imageView2.setVisibility(0);
            } else {
                imageView2.setVisibility(8);
            }
        }
    }

    public void setPlayer(@Nullable C4209o0ooOO0 o0oooo0) {
        boolean z = false;
        C3607eyd3OXAZgV.OooO0Oo(Looper.myLooper() == Looper.getMainLooper());
        if (o0oooo0 == null || ((C4159OooOo0o) o0oooo0).OoooOOO() == Looper.getMainLooper()) {
            z = true;
        }
        C3607eyd3OXAZgV.OooO00o(z);
        C4209o0ooOO0 o0oooo02 = this.player;
        if (o0oooo02 != o0oooo0) {
            if (o0oooo02 != null) {
                ((C4159OooOo0o) o0oooo02).o00000(this.componentListener);
            }
            this.player = o0oooo0;
            if (o0oooo0 != null) {
                ((C4159OooOo0o) o0oooo0).OoooO00(this.componentListener);
            }
            Oooo0OO();
        }
    }

    public void setProgressUpdateListener(@Nullable C4596OooO0oO oooO0oO) {
    }

    public void setRepeatToggleModes(int i) {
        this.repeatToggleModes = i;
        C4209o0ooOO0 o0oooo0 = this.player;
        boolean z = false;
        if (o0oooo0 != null) {
            int oo000o = ((C4159OooOo0o) o0oooo0).oo000o();
            if (i == 0 && oo000o != 0) {
                ((C4159OooOo0o) this.player).o0000O00(0);
            } else if (i == 1 && oo000o == 2) {
                ((C4159OooOo0o) this.player).o0000O00(1);
            } else if (i == 2 && oo000o == 1) {
                ((C4159OooOo0o) this.player).o0000O00(2);
            }
        }
        C4607OooOo0 oooOo0 = this.controlViewLayoutManager;
        ImageView imageView = this.repeatToggleButton;
        if (i != 0) {
            z = true;
        }
        oooOo0.OooOoO0(imageView, z);
        OoooO00();
    }

    public void setShowFastForwardButton(boolean z) {
        this.controlViewLayoutManager.OooOoO0(this.fastForwardButton, z);
        Oooo0o();
    }

    public void setShowMultiWindowTimeBar(boolean z) {
        this.showMultiWindowTimeBar = z;
        OoooO();
    }

    public void setShowNextButton(boolean z) {
        this.controlViewLayoutManager.OooOoO0(this.nextButton, z);
        Oooo0o();
    }

    public void setShowPreviousButton(boolean z) {
        this.controlViewLayoutManager.OooOoO0(this.previousButton, z);
        Oooo0o();
    }

    public void setShowRewindButton(boolean z) {
        this.controlViewLayoutManager.OooOoO0(this.rewindButton, z);
        Oooo0o();
    }

    public void setShowShuffleButton(boolean z) {
        this.controlViewLayoutManager.OooOoO0(this.shuffleButton, z);
        OoooO0O();
    }

    public void setShowSubtitleButton(boolean z) {
        this.controlViewLayoutManager.OooOoO0(this.subtitleButton, z);
    }

    public void setShowTimeoutMs(int i) {
        this.showTimeoutMs = i;
        if (this.controlViewLayoutManager.OooOOOo()) {
            this.controlViewLayoutManager.OooOo0o();
        }
    }

    public void setShowVrButton(boolean z) {
        this.controlViewLayoutManager.OooOoO0(this.vrButton, z);
    }

    public void setTimeBarMinUpdateInterval(int i) {
        this.timeBarMinUpdateIntervalMs = C4650Oooo0o0.OyIbF7L6XB(i, 16, 1000);
    }

    public void setVrButtonListener(@Nullable View.OnClickListener onClickListener) {
        View view = this.vrButton;
        if (view != null) {
            view.setOnClickListener(onClickListener);
            Oooo0o0(this.vrButton, onClickListener != null);
        }
    }
}
