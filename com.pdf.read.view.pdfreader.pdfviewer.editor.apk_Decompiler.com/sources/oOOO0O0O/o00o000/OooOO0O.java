package oOOO0O0O.o00O000;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.Metadata;
import androidx.media3.common.Wja3o2vx62;
import com.google.common.collect.ImmutableList;
import java.util.List;

public final class OooOO0O {
    /* access modifiers changed from: private */
    public int accessibilityChannel;
    /* access modifiers changed from: private */
    public int averageBitrate;
    /* access modifiers changed from: private */
    public int channelCount;
    /* access modifiers changed from: private */
    public String codecs;
    /* access modifiers changed from: private */
    public OooO0OO colorInfo;
    /* access modifiers changed from: private */
    public String containerMimeType;
    /* access modifiers changed from: private */
    public int cryptoType;
    /* access modifiers changed from: private */
    public int cueReplacementBehavior;
    /* access modifiers changed from: private */
    public Object customData;
    /* access modifiers changed from: private */
    public DrmInitData drmInitData;
    /* access modifiers changed from: private */
    public int encoderDelay;
    /* access modifiers changed from: private */
    public int encoderPadding;
    /* access modifiers changed from: private */
    public float frameRate;
    /* access modifiers changed from: private */
    public int height;
    /* access modifiers changed from: private */
    public String id;
    /* access modifiers changed from: private */
    public List<byte[]> initializationData;
    /* access modifiers changed from: private */
    public String label;
    /* access modifiers changed from: private */
    public List<OooOOO0> labels;
    /* access modifiers changed from: private */
    public String language;
    /* access modifiers changed from: private */
    public int maxInputSize;
    /* access modifiers changed from: private */
    public int maxNumReorderSamples;
    /* access modifiers changed from: private */
    public Metadata metadata;
    /* access modifiers changed from: private */
    public int pcmEncoding;
    /* access modifiers changed from: private */
    public int peakBitrate;
    /* access modifiers changed from: private */
    public float pixelWidthHeightRatio;
    /* access modifiers changed from: private */
    public byte[] projectionData;
    /* access modifiers changed from: private */
    public int roleFlags;
    /* access modifiers changed from: private */
    public int rotationDegrees;
    /* access modifiers changed from: private */
    public String sampleMimeType;
    /* access modifiers changed from: private */
    public int sampleRate;
    /* access modifiers changed from: private */
    public int selectionFlags;
    /* access modifiers changed from: private */
    public int stereoMode;
    /* access modifiers changed from: private */
    public long subsampleOffsetUs;
    /* access modifiers changed from: private */
    public int tileCountHorizontal;
    /* access modifiers changed from: private */
    public int tileCountVertical;
    /* access modifiers changed from: private */
    public int width;

    public OooOO0O() {
        this.labels = ImmutableList.of();
        this.averageBitrate = -1;
        this.peakBitrate = -1;
        this.maxInputSize = -1;
        this.maxNumReorderSamples = -1;
        this.subsampleOffsetUs = Long.MAX_VALUE;
        this.width = -1;
        this.height = -1;
        this.frameRate = -1.0f;
        this.pixelWidthHeightRatio = 1.0f;
        this.stereoMode = -1;
        this.channelCount = -1;
        this.sampleRate = -1;
        this.pcmEncoding = -1;
        this.accessibilityChannel = -1;
        this.cueReplacementBehavior = 1;
        this.tileCountHorizontal = -1;
        this.tileCountVertical = -1;
        this.cryptoType = 0;
    }

    public final void OooOoo(int i) {
        this.accessibilityChannel = i;
    }

    public final Wja3o2vx62 OooOoo0() {
        return new Wja3o2vx62(this);
    }

    public final void OooOooO(int i) {
        this.averageBitrate = i;
    }

    public final void OooOooo(int i) {
        this.channelCount = i;
    }

    public final void Oooo(int i) {
        this.height = i;
    }

    public final void Oooo0(int i) {
        this.cryptoType = i;
    }

    public final void Oooo000(String str) {
        this.codecs = str;
    }

    public final void Oooo00O(OooO0OO oooO0OO) {
        this.colorInfo = oooO0OO;
    }

    public final void Oooo00o(String str) {
        this.containerMimeType = C1886Oooo00O.OyIbF7L6XB(str);
    }

    public final void Oooo0O0(int i) {
        this.cueReplacementBehavior = i;
    }

    public final void Oooo0OO(Object obj) {
        this.customData = obj;
    }

    public final void Oooo0o(int i) {
        this.encoderDelay = i;
    }

    public final void Oooo0o0(DrmInitData drmInitData2) {
        this.drmInitData = drmInitData2;
    }

    public final void Oooo0oO(int i) {
        this.encoderPadding = i;
    }

    public final void Oooo0oo(float f) {
        this.frameRate = f;
    }

    public final void OoooO(String str) {
        this.label = str;
    }

    public final void OoooO0(String str) {
        this.id = str;
    }

    public final void OoooO00(int i) {
        this.id = Integer.toString(i);
    }

    public final void OoooO0O(List list) {
        this.initializationData = list;
    }

    public final void OoooOO0(List list) {
        this.labels = ImmutableList.copyOf(list);
    }

    public final void OoooOOO(int i) {
        this.maxInputSize = i;
    }

    public final void OoooOOo(int i) {
        this.maxNumReorderSamples = i;
    }

    public final void OoooOo0(Metadata metadata2) {
        this.metadata = metadata2;
    }

    public final void OoooOoO(int i) {
        this.pcmEncoding = i;
    }

    public final void OoooOoo(int i) {
        this.peakBitrate = i;
    }

    public final void Ooooo00(float f) {
        this.pixelWidthHeightRatio = f;
    }

    public final void Ooooo0o(byte[] bArr) {
        this.projectionData = bArr;
    }

    public final void OooooO0(int i) {
        this.roleFlags = i;
    }

    public final void OooooOO(int i) {
        this.rotationDegrees = i;
    }

    public final void OooooOo(String str) {
        this.sampleMimeType = C1886Oooo00O.OyIbF7L6XB(str);
    }

    public final void Oooooo(int i) {
        this.selectionFlags = i;
    }

    public final void Oooooo0(int i) {
        this.sampleRate = i;
    }

    public final void OoooooO(int i) {
        this.stereoMode = i;
    }

    public final void Ooooooo(long j) {
        this.subsampleOffsetUs = j;
    }

    public final void o000oOoO(String str) {
        this.language = str;
    }

    public final void o00O0O(int i) {
        this.width = i;
    }

    public final void o0OoOo0(int i) {
        this.tileCountHorizontal = i;
    }

    public final void ooOO(int i) {
        this.tileCountVertical = i;
    }

    public OooOO0O(Wja3o2vx62 wja3o2vx62) {
        this.id = wja3o2vx62.HISPj7KHQ7;
        this.label = wja3o2vx62.Wja3o2vx62;
        this.labels = wja3o2vx62.eyd3OXAZgV;
        this.language = wja3o2vx62.DxDJysLV5r;
        this.selectionFlags = wja3o2vx62.BsUTWEAMAI;
        this.roleFlags = wja3o2vx62.R7N8DF4OVS;
        this.averageBitrate = wja3o2vx62.cWbN6pumKk;
        this.peakBitrate = wja3o2vx62.SJowARcXwM;
        this.codecs = wja3o2vx62.OooO00o;
        this.metadata = wja3o2vx62.OooO0O0;
        this.customData = wja3o2vx62.OooO0OO;
        this.containerMimeType = wja3o2vx62.OooO0Oo;
        this.sampleMimeType = wja3o2vx62.OooO0o0;
        this.maxInputSize = wja3o2vx62.OooO0o;
        this.maxNumReorderSamples = wja3o2vx62.OooO0oO;
        this.initializationData = wja3o2vx62.OooO0oo;
        this.drmInitData = wja3o2vx62.OooO;
        this.subsampleOffsetUs = wja3o2vx62.OooOO0;
        this.width = wja3o2vx62.OooOO0O;
        this.height = wja3o2vx62.OooOO0o;
        this.frameRate = wja3o2vx62.OooOOO0;
        this.rotationDegrees = wja3o2vx62.OooOOO;
        this.pixelWidthHeightRatio = wja3o2vx62.OooOOOO;
        this.projectionData = wja3o2vx62.OooOOOo;
        this.stereoMode = wja3o2vx62.OooOOo0;
        this.colorInfo = wja3o2vx62.OooOOo;
        this.channelCount = wja3o2vx62.OooOOoo;
        this.sampleRate = wja3o2vx62.OooOo00;
        this.pcmEncoding = wja3o2vx62.OooOo0;
        this.encoderDelay = wja3o2vx62.OooOo0O;
        this.encoderPadding = wja3o2vx62.OooOo0o;
        this.accessibilityChannel = wja3o2vx62.OooOo;
        this.cueReplacementBehavior = wja3o2vx62.OooOoO0;
        this.tileCountHorizontal = wja3o2vx62.OooOoO;
        this.tileCountVertical = wja3o2vx62.OooOoOO;
        this.cryptoType = wja3o2vx62.OooOoo0;
    }
}
