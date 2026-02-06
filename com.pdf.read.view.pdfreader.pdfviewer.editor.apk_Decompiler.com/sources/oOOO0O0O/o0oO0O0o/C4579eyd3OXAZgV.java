package oOOO0O0O.o0Oo0O0O;

import androidx.annotation.Nullable;
import com.artifex.sonui.editor.R;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o0Oo0O0.C4567Wja3o2vx62;
import oOOO0O0O.o0Oo0O0.OooO0o;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0Oo0O0O.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4579eyd3OXAZgV extends OooO00o {
    private static final int[] BASIC_CHARACTER_SET = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, R.styleable.AppCompatTheme_windowNoTitle, Sdk$SDKError.Reason.TPAT_ERROR_VALUE, Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 231, 247, Sdk$SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 241, 9632};
    private static final int CC_FIELD_FLAG = 1;
    private static final byte CC_IMPLICIT_DATA_HEADER = -4;
    private static final int CC_MODE_PAINT_ON = 3;
    private static final int CC_MODE_POP_ON = 2;
    private static final int CC_MODE_ROLL_UP = 1;
    private static final int CC_MODE_UNKNOWN = 0;
    private static final int CC_TYPE_FLAG = 2;
    private static final int CC_VALID_FLAG = 4;
    private static final int[] COLUMN_INDICES = {0, 4, 8, 12, 16, 20, 24, 28};
    private static final byte CTRL_BACKSPACE = 33;
    private static final byte CTRL_CARRIAGE_RETURN = 45;
    private static final byte CTRL_DELETE_TO_END_OF_ROW = 36;
    private static final byte CTRL_END_OF_CAPTION = 47;
    private static final byte CTRL_ERASE_DISPLAYED_MEMORY = 44;
    private static final byte CTRL_ERASE_NON_DISPLAYED_MEMORY = 46;
    private static final byte CTRL_RESUME_CAPTION_LOADING = 32;
    private static final byte CTRL_RESUME_DIRECT_CAPTIONING = 41;
    private static final byte CTRL_RESUME_TEXT_DISPLAY = 43;
    private static final byte CTRL_ROLL_UP_CAPTIONS_2_ROWS = 37;
    private static final byte CTRL_ROLL_UP_CAPTIONS_3_ROWS = 38;
    private static final byte CTRL_ROLL_UP_CAPTIONS_4_ROWS = 39;
    private static final byte CTRL_TEXT_RESTART = 42;
    private static final int DEFAULT_CAPTIONS_ROW_COUNT = 4;
    private static final int NTSC_CC_CHANNEL_1 = 0;
    private static final int NTSC_CC_CHANNEL_2 = 1;
    private static final int NTSC_CC_FIELD_1 = 0;
    private static final int NTSC_CC_FIELD_2 = 1;
    private static final boolean[] ODD_PARITY_BYTE_TABLE = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    private static final int[] ROW_INDICES = {11, 1, 3, 12, 14, 5, 7, 9};
    private static final int[] SPECIAL_CHARACTER_SET = {174, 176, PsExtractor.PRIVATE_STREAM_1, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    private static final int[] SPECIAL_ES_FR_CHARACTER_SET = {193, 201, 211, Sdk$SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, Sdk$SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, PsExtractor.AUDIO_STREAM, 194, 199, 200, 202, 203, 235, 206, 207, 239, Sdk$SDKError.Reason.PLACEMENT_SLEEP_VALUE, Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, 249, Sdk$SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 171, 187};
    private static final int[] SPECIAL_PT_DE_CHARACTER_SET = {195, 227, 205, 204, 236, Sdk$SDKError.Reason.AD_NOT_LOADED_VALUE, 242, Sdk$SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 245, Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 92, 94, 95, Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, 126, 196, 228, Sdk$SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 246, Sdk$SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 165, 164, 9474, 197, 229, Sdk$SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 248, 9484, 9488, 9492, 9496};
    /* access modifiers changed from: private */
    public static final int[] STYLE_COLORS = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    private static final int STYLE_ITALICS = 7;
    private static final int STYLE_UNCHANGED = 8;
    private static final String TAG = "Cea608Decoder";
    private int captionMode;
    private int captionRowCount;
    private final C4643OooOoo0 ccData = new C4643OooOoo0();
    private final ArrayList<C4577Wja3o2vx62> cueBuilders = new ArrayList<>();
    @Nullable
    private List<C4567Wja3o2vx62> cues;
    private int currentChannel = 0;
    private C4577Wja3o2vx62 currentCueBuilder = new C4577Wja3o2vx62(0, 4);
    private boolean isCaptionValid;
    private boolean isInCaptionService;
    private long lastCueUpdateUs;
    @Nullable
    private List<C4567Wja3o2vx62> lastCues;
    private final int packetLength;
    private byte repeatableControlCc1;
    private byte repeatableControlCc2;
    private boolean repeatableControlSet;
    private final int selectedChannel;
    private final int selectedField;
    private final long validDataChannelTimeoutUs = 16000000;

    public C4579eyd3OXAZgV(String str, int i) {
        this.packetLength = MimeTypes.APPLICATION_MP4CEA608.equals(str) ? 2 : 3;
        if (i == 1) {
            this.selectedChannel = 0;
            this.selectedField = 0;
        } else if (i == 2) {
            this.selectedChannel = 1;
            this.selectedField = 0;
        } else if (i == 3) {
            this.selectedChannel = 0;
            this.selectedField = 1;
        } else if (i != 4) {
            C4632OooOOOo.R7N8DF4OVS(TAG, "Invalid channel. Defaulting to CC1.");
            this.selectedChannel = 0;
            this.selectedField = 0;
        } else {
            this.selectedChannel = 1;
            this.selectedField = 1;
        }
        OooO0OO(0);
        OooO0O0();
        this.isInCaptionService = true;
        this.lastCueUpdateUs = C.TIME_UNSET;
    }

    /* renamed from: DxDJysLV5r */
    public final OooO0o dequeueOutputBuffer() {
        OooO0o BsUTWEAMAI;
        OooO0o DxDJysLV5r = super.dequeueOutputBuffer();
        if (DxDJysLV5r != null) {
            return DxDJysLV5r;
        }
        if (this.validDataChannelTimeoutUs == C.TIME_UNSET || this.lastCueUpdateUs == C.TIME_UNSET || R7N8DF4OVS() - this.lastCueUpdateUs < this.validDataChannelTimeoutUs || (BsUTWEAMAI = BsUTWEAMAI()) == null) {
            return null;
        }
        this.cues = Collections.emptyList();
        this.lastCueUpdateUs = C.TIME_UNSET;
        OooO0o oooO0o = BsUTWEAMAI;
        oooO0o.cWbN6pumKk(R7N8DF4OVS(), Wja3o2vx62(), Long.MAX_VALUE);
        return BsUTWEAMAI;
    }

    public final ArrayList OooO00o() {
        int size = this.cueBuilders.size();
        ArrayList arrayList = new ArrayList(size);
        int i = 2;
        for (int i2 = 0; i2 < size; i2++) {
            C4567Wja3o2vx62 cWbN6pumKk = this.cueBuilders.get(i2).cWbN6pumKk(Integer.MIN_VALUE);
            arrayList.add(cWbN6pumKk);
            if (cWbN6pumKk != null) {
                i = Math.min(i, cWbN6pumKk.o0000o0O);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            C4567Wja3o2vx62 wja3o2vx62 = (C4567Wja3o2vx62) arrayList.get(i3);
            if (wja3o2vx62 != null) {
                if (wja3o2vx62.o0000o0O != i) {
                    wja3o2vx62 = this.cueBuilders.get(i3).cWbN6pumKk(i);
                    wja3o2vx62.getClass();
                }
                arrayList2.add(wja3o2vx62);
            }
        }
        return arrayList2;
    }

    public final void OooO0O0() {
        this.currentCueBuilder.OooO00o(this.captionMode);
        this.cueBuilders.clear();
        this.cueBuilders.add(this.currentCueBuilder);
    }

    public final void OooO0OO(int i) {
        int i2 = this.captionMode;
        if (i2 != i) {
            this.captionMode = i;
            if (i == 3) {
                for (int i3 = 0; i3 < this.cueBuilders.size(); i3++) {
                    this.cueBuilders.get(i3).OooO0OO(i);
                }
                return;
            }
            OooO0O0();
            if (i2 == 3 || i == 1 || i == 0) {
                this.cues = Collections.emptyList();
            }
        }
    }

    public final OooO0O0 Wja3o2vx62() {
        List<C4567Wja3o2vx62> list = this.cues;
        this.lastCues = list;
        list.getClass();
        return new OooO0O0(list);
    }

    public final boolean cWbN6pumKk() {
        return this.cues != this.lastCues;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x008d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(oOOO0O0O.o0Oo0O0O.C4576SJowARcXwM r14) {
        /*
            r13 = this;
            java.nio.ByteBuffer r14 = r14.o0000OO
            r14.getClass()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r0 = r13.ccData
            byte[] r1 = r14.array()
            int r14 = r14.limit()
            r0.OooOoO0(r1, r14)
            r14 = 0
            r0 = r14
        L_0x0014:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r13.ccData
            int r1 = r1.HISPj7KHQ7()
            int r2 = r13.packetLength
            r3 = 3
            r4 = 1
            if (r1 < r2) goto L_0x0244
            r1 = 2
            if (r2 != r1) goto L_0x0025
            r2 = -4
            goto L_0x002b
        L_0x0025:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r13.ccData
            int r2 = r2.OooOOOo()
        L_0x002b:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r5 = r13.ccData
            int r5 = r5.OooOOOo()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = r13.ccData
            int r6 = r6.OooOOOo()
            r7 = r2 & 2
            if (r7 == 0) goto L_0x003c
            goto L_0x0014
        L_0x003c:
            r7 = r2 & 1
            int r8 = r13.selectedField
            if (r7 == r8) goto L_0x0043
            goto L_0x0014
        L_0x0043:
            r7 = r5 & 127(0x7f, float:1.78E-43)
            byte r7 = (byte) r7
            r8 = r6 & 127(0x7f, float:1.78E-43)
            byte r8 = (byte) r8
            if (r7 != 0) goto L_0x004e
            if (r8 != 0) goto L_0x004e
            goto L_0x0014
        L_0x004e:
            boolean r9 = r13.isCaptionValid
            r2 = r2 & 4
            r10 = 4
            if (r2 != r10) goto L_0x0061
            boolean[] r2 = ODD_PARITY_BYTE_TABLE
            boolean r5 = r2[r5]
            if (r5 == 0) goto L_0x0061
            boolean r2 = r2[r6]
            if (r2 == 0) goto L_0x0061
            r2 = r4
            goto L_0x0062
        L_0x0061:
            r2 = r14
        L_0x0062:
            r13.isCaptionValid = r2
            r5 = 16
            if (r2 == 0) goto L_0x0082
            r6 = r7 & 240(0xf0, float:3.36E-43)
            if (r6 != r5) goto L_0x0082
            boolean r6 = r13.repeatableControlSet
            if (r6 == 0) goto L_0x007b
            byte r6 = r13.repeatableControlCc1
            if (r6 != r7) goto L_0x007b
            byte r6 = r13.repeatableControlCc2
            if (r6 != r8) goto L_0x007b
            r13.repeatableControlSet = r14
            goto L_0x0014
        L_0x007b:
            r13.repeatableControlSet = r4
            r13.repeatableControlCc1 = r7
            r13.repeatableControlCc2 = r8
            goto L_0x0084
        L_0x0082:
            r13.repeatableControlSet = r14
        L_0x0084:
            if (r2 != 0) goto L_0x008d
            if (r9 == 0) goto L_0x0014
            r13.OooO0O0()
        L_0x008b:
            r0 = r4
            goto L_0x0014
        L_0x008d:
            r2 = 32
            r6 = 20
            if (r4 > r7) goto L_0x009a
            r9 = 15
            if (r7 > r9) goto L_0x009a
            r13.isInCaptionService = r14
            goto L_0x00b0
        L_0x009a:
            r9 = r7 & 246(0xf6, float:3.45E-43)
            if (r9 != r6) goto L_0x00b0
            if (r8 == r2) goto L_0x00ae
            r9 = 47
            if (r8 == r9) goto L_0x00ae
            switch(r8) {
                case 37: goto L_0x00ae;
                case 38: goto L_0x00ae;
                case 39: goto L_0x00ae;
                default: goto L_0x00a7;
            }
        L_0x00a7:
            switch(r8) {
                case 41: goto L_0x00ae;
                case 42: goto L_0x00ab;
                case 43: goto L_0x00ab;
                default: goto L_0x00aa;
            }
        L_0x00aa:
            goto L_0x00b0
        L_0x00ab:
            r13.isInCaptionService = r14
            goto L_0x00b0
        L_0x00ae:
            r13.isInCaptionService = r4
        L_0x00b0:
            boolean r9 = r13.isInCaptionService
            if (r9 != 0) goto L_0x00b6
            goto L_0x0014
        L_0x00b6:
            r9 = r7 & 224(0xe0, float:3.14E-43)
            if (r9 != 0) goto L_0x00bf
            int r11 = r7 >> 3
            r11 = r11 & r4
            r13.currentChannel = r11
        L_0x00bf:
            int r11 = r13.currentChannel
            int r12 = r13.selectedChannel
            if (r11 != r12) goto L_0x0014
            if (r9 != 0) goto L_0x0226
            r0 = r7 & 247(0xf7, float:3.46E-43)
            r9 = 17
            if (r0 != r9) goto L_0x00e0
            r11 = r8 & 240(0xf0, float:3.36E-43)
            r12 = 48
            if (r11 != r12) goto L_0x00e0
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r0 = r13.currentCueBuilder
            r1 = r8 & 15
            int[] r2 = SPECIAL_CHARACTER_SET
            r1 = r2[r1]
            char r1 = (char) r1
            r0.BsUTWEAMAI(r1)
            goto L_0x008b
        L_0x00e0:
            r11 = r7 & 246(0xf6, float:3.45E-43)
            r12 = 18
            if (r11 != r12) goto L_0x0108
            r12 = r8 & 224(0xe0, float:3.14E-43)
            if (r12 != r2) goto L_0x0108
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r0 = r13.currentCueBuilder
            r0.R7N8DF4OVS()
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r0 = r13.currentCueBuilder
            r1 = r7 & 1
            if (r1 != 0) goto L_0x00fd
            r1 = r8 & 31
            int[] r2 = SPECIAL_ES_FR_CHARACTER_SET
            r1 = r2[r1]
        L_0x00fb:
            char r1 = (char) r1
            goto L_0x0104
        L_0x00fd:
            r1 = r8 & 31
            int[] r2 = SPECIAL_PT_DE_CHARACTER_SET
            r1 = r2[r1]
            goto L_0x00fb
        L_0x0104:
            r0.BsUTWEAMAI(r1)
            goto L_0x008b
        L_0x0108:
            if (r0 != r9) goto L_0x0125
            r9 = r8 & 240(0xf0, float:3.36E-43)
            if (r9 != r2) goto L_0x0125
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r0 = r13.currentCueBuilder
            r0.BsUTWEAMAI(r2)
            r0 = r8 & 1
            if (r0 != r4) goto L_0x0119
            r0 = r4
            goto L_0x011a
        L_0x0119:
            r0 = r14
        L_0x011a:
            int r1 = r8 >> 1
            r1 = r1 & 7
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r2 = r13.currentCueBuilder
            r2.OooO0o0(r1, r0)
            goto L_0x008b
        L_0x0125:
            r9 = r7 & 240(0xf0, float:3.36E-43)
            if (r9 != r5) goto L_0x018e
            r9 = r8 & 192(0xc0, float:2.69E-43)
            r12 = 64
            if (r9 != r12) goto L_0x018e
            int[] r0 = ROW_INDICES
            r1 = r7 & 7
            r0 = r0[r1]
            r1 = r8 & 32
            if (r1 == 0) goto L_0x013b
            int r0 = r0 + 1
        L_0x013b:
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r1 = r13.currentCueBuilder
            int r1 = r1.row
            if (r0 == r1) goto L_0x0164
            int r1 = r13.captionMode
            if (r1 == r4) goto L_0x015f
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r1 = r13.currentCueBuilder
            boolean r1 = r1.OyIbF7L6XB()
            if (r1 != 0) goto L_0x015f
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r1 = new oOOO0O0O.o0Oo0O0O.Wja3o2vx62
            int r2 = r13.captionMode
            int r3 = r13.captionRowCount
            r1.<init>(r2, r3)
            r13.currentCueBuilder = r1
            java.util.ArrayList<oOOO0O0O.o0Oo0O0O.Wja3o2vx62> r2 = r13.cueBuilders
            r2.add(r1)
        L_0x015f:
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r1 = r13.currentCueBuilder
            r1.row = r0
        L_0x0164:
            r0 = r8 & 16
            if (r0 != r5) goto L_0x016a
            r0 = r4
            goto L_0x016b
        L_0x016a:
            r0 = r14
        L_0x016b:
            r1 = r8 & 1
            if (r1 != r4) goto L_0x0171
            r1 = r4
            goto L_0x0172
        L_0x0171:
            r1 = r14
        L_0x0172:
            int r2 = r8 >> 1
            r2 = r2 & 7
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r3 = r13.currentCueBuilder
            if (r0 == 0) goto L_0x017d
            r5 = 8
            goto L_0x017e
        L_0x017d:
            r5 = r2
        L_0x017e:
            r3.OooO0o0(r5, r1)
            if (r0 == 0) goto L_0x008b
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r0 = r13.currentCueBuilder
            int[] r1 = COLUMN_INDICES
            r1 = r1[r2]
            r0.indent = r1
            goto L_0x008b
        L_0x018e:
            r5 = 23
            r7 = 33
            if (r0 != r5) goto L_0x01a3
            if (r8 < r7) goto L_0x01a3
            r0 = 35
            if (r8 > r0) goto L_0x01a3
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r0 = r13.currentCueBuilder
            int r8 = r8 + -32
            r0.tabOffset = r8
            goto L_0x008b
        L_0x01a3:
            if (r11 != r6) goto L_0x008b
            r0 = r8 & 240(0xf0, float:3.36E-43)
            if (r0 != r2) goto L_0x008b
            if (r8 == r2) goto L_0x0221
            r0 = 41
            if (r8 == r0) goto L_0x021c
            switch(r8) {
                case 37: goto L_0x0210;
                case 38: goto L_0x0204;
                case 39: goto L_0x01f8;
                default: goto L_0x01b2;
            }
        L_0x01b2:
            int r0 = r13.captionMode
            if (r0 != 0) goto L_0x01b8
            goto L_0x008b
        L_0x01b8:
            if (r8 == r7) goto L_0x01f1
            switch(r8) {
                case 44: goto L_0x01e0;
                case 45: goto L_0x01cf;
                case 46: goto L_0x01ca;
                case 47: goto L_0x01bf;
                default: goto L_0x01bd;
            }
        L_0x01bd:
            goto L_0x008b
        L_0x01bf:
            java.util.ArrayList r0 = r13.OooO00o()
            r13.cues = r0
            r13.OooO0O0()
            goto L_0x008b
        L_0x01ca:
            r13.OooO0O0()
            goto L_0x008b
        L_0x01cf:
            if (r0 != r4) goto L_0x008b
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r0 = r13.currentCueBuilder
            boolean r0 = r0.OyIbF7L6XB()
            if (r0 != 0) goto L_0x008b
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r0 = r13.currentCueBuilder
            r0.OooO0O0()
            goto L_0x008b
        L_0x01e0:
            java.util.List r0 = java.util.Collections.emptyList()
            r13.cues = r0
            int r0 = r13.captionMode
            if (r0 == r4) goto L_0x01ec
            if (r0 != r3) goto L_0x008b
        L_0x01ec:
            r13.OooO0O0()
            goto L_0x008b
        L_0x01f1:
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r0 = r13.currentCueBuilder
            r0.R7N8DF4OVS()
            goto L_0x008b
        L_0x01f8:
            r13.OooO0OO(r4)
            r13.captionRowCount = r10
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r0 = r13.currentCueBuilder
            r0.OooO0Oo(r10)
            goto L_0x008b
        L_0x0204:
            r13.OooO0OO(r4)
            r13.captionRowCount = r3
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r0 = r13.currentCueBuilder
            r0.OooO0Oo(r3)
            goto L_0x008b
        L_0x0210:
            r13.OooO0OO(r4)
            r13.captionRowCount = r1
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r0 = r13.currentCueBuilder
            r0.OooO0Oo(r1)
            goto L_0x008b
        L_0x021c:
            r13.OooO0OO(r3)
            goto L_0x008b
        L_0x0221:
            r13.OooO0OO(r1)
            goto L_0x008b
        L_0x0226:
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r0 = r13.currentCueBuilder
            r1 = r7 & 127(0x7f, float:1.78E-43)
            int r1 = r1 - r2
            int[] r3 = BASIC_CHARACTER_SET
            r1 = r3[r1]
            char r1 = (char) r1
            r0.BsUTWEAMAI(r1)
            r0 = r8 & 224(0xe0, float:3.14E-43)
            if (r0 == 0) goto L_0x008b
            oOOO0O0O.o0Oo0O0O.Wja3o2vx62 r0 = r13.currentCueBuilder
            r1 = r8 & 127(0x7f, float:1.78E-43)
            int r1 = r1 - r2
            r1 = r3[r1]
            char r1 = (char) r1
            r0.BsUTWEAMAI(r1)
            goto L_0x008b
        L_0x0244:
            if (r0 == 0) goto L_0x0258
            int r14 = r13.captionMode
            if (r14 == r4) goto L_0x024c
            if (r14 != r3) goto L_0x0258
        L_0x024c:
            java.util.ArrayList r14 = r13.OooO00o()
            r13.cues = r14
            long r0 = r13.R7N8DF4OVS()
            r13.lastCueUpdateUs = r0
        L_0x0258:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0O0O.C4579eyd3OXAZgV.eyd3OXAZgV(oOOO0O0O.o0Oo0O0O.SJowARcXwM):void");
    }

    public final void flush() {
        super.flush();
        this.cues = null;
        this.lastCues = null;
        OooO0OO(0);
        this.captionRowCount = 4;
        this.currentCueBuilder.OooO0Oo(4);
        OooO0O0();
        this.isCaptionValid = false;
        this.repeatableControlSet = false;
        this.repeatableControlCc1 = 0;
        this.repeatableControlCc2 = 0;
        this.currentChannel = 0;
        this.isInCaptionService = true;
        this.lastCueUpdateUs = C.TIME_UNSET;
    }

    public final void release() {
    }
}
