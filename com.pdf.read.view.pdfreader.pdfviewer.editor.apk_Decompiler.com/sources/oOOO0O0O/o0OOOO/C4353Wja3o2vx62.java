package oOOO0O0O.o0OOoO;

import com.google.android.exoplayer2.ParserException;
import com.google.firebase.FirebaseError;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.ArrayDeque;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;

/* renamed from: oOOO0O0O.o0OOoO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4353Wja3o2vx62 implements C4349DxDJysLV5r {
    private static final int ELEMENT_STATE_READ_CONTENT = 2;
    private static final int ELEMENT_STATE_READ_CONTENT_SIZE = 1;
    private static final int ELEMENT_STATE_READ_ID = 0;
    private static final int MAX_ID_BYTES = 4;
    private static final int MAX_INTEGER_ELEMENT_SIZE_BYTES = 8;
    private static final int MAX_LENGTH_BYTES = 8;
    private static final int VALID_FLOAT32_ELEMENT_SIZE_BYTES = 4;
    private static final int VALID_FLOAT64_ELEMENT_SIZE_BYTES = 8;
    private long elementContentSize;
    private int elementId;
    private int elementState;
    private final ArrayDeque<C4350HISPj7KHQ7> masterElementsStack = new ArrayDeque<>();
    private C4355eyd3OXAZgV processor;
    private final byte[] scratch = new byte[8];
    private final C4352SJowARcXwM varintReader = new C4352SJowARcXwM();

    public final void DxDJysLV5r() {
        this.elementState = 0;
        this.masterElementsStack.clear();
        this.varintReader.BsUTWEAMAI();
    }

    public final void HISPj7KHQ7(SJowARcXwM sJowARcXwM) {
        this.processor = sJowARcXwM;
    }

    public final boolean Wja3o2vx62(C4318OooO0oO oooO0oO) {
        int i;
        String str;
        int eyd3OXAZgV;
        int HISPj7KHQ7;
        C3607eyd3OXAZgV.OooO0o0(this.processor);
        while (true) {
            C4350HISPj7KHQ7 peek = this.masterElementsStack.peek();
            if (peek == null || oooO0oO.getPosition() < peek.elementEndPosition) {
                if (this.elementState == 0) {
                    long DxDJysLV5r = this.varintReader.DxDJysLV5r(oooO0oO, true, false, 4);
                    if (DxDJysLV5r == -2) {
                        oooO0oO.resetPeekPosition();
                        while (true) {
                            oooO0oO.peekFully(this.scratch, 0, 4);
                            eyd3OXAZgV = C4352SJowARcXwM.eyd3OXAZgV(this.scratch[0]);
                            if (eyd3OXAZgV != -1 && eyd3OXAZgV <= 4) {
                                HISPj7KHQ7 = (int) C4352SJowARcXwM.HISPj7KHQ7(this.scratch, eyd3OXAZgV, false);
                                ((C4351R7N8DF4OVS) ((SJowARcXwM) this.processor).o0000OO).getClass();
                                if (HISPj7KHQ7 == 357149030 || HISPj7KHQ7 == 524531317 || HISPj7KHQ7 == 475249515 || HISPj7KHQ7 == 374648427) {
                                    oooO0oO.skipFully(eyd3OXAZgV);
                                    DxDJysLV5r = (long) HISPj7KHQ7;
                                }
                            }
                            oooO0oO.skipFully(1);
                        }
                        oooO0oO.skipFully(eyd3OXAZgV);
                        DxDJysLV5r = (long) HISPj7KHQ7;
                    }
                    if (DxDJysLV5r == -1) {
                        return false;
                    }
                    this.elementId = (int) DxDJysLV5r;
                    this.elementState = 1;
                }
                if (this.elementState == 1) {
                    this.elementContentSize = this.varintReader.DxDJysLV5r(oooO0oO, false, true, 8);
                    this.elementState = 2;
                }
                C4355eyd3OXAZgV eyd3oxazgv = this.processor;
                int i2 = this.elementId;
                ((C4351R7N8DF4OVS) ((SJowARcXwM) eyd3oxazgv).o0000OO).getClass();
                switch (i2) {
                    case MRAID_JS_WRITE_FAILED_VALUE:
                    case PRIVACY_URL_ERROR_VALUE:
                    case 155:
                    case 159:
                    case 176:
                    case 179:
                    case 186:
                    case AD_RESPONSE_EMPTY_VALUE:
                    case 231:
                    case 238:
                    case 241:
                    case 251:
                    case 16871:
                    case 16980:
                    case 17029:
                    case 17143:
                    case 18401:
                    case 18408:
                    case 20529:
                    case 20530:
                    case 21420:
                    case 21432:
                    case 21680:
                    case 21682:
                    case 21690:
                    case 21930:
                    case 21945:
                    case 21946:
                    case 21947:
                    case 21948:
                    case 21949:
                    case 21998:
                    case 22186:
                    case 22203:
                    case 25188:
                    case 30114:
                    case 30321:
                    case 2352003:
                    case 2807729:
                        i = 2;
                        break;
                    case 134:
                    case FirebaseError.ERROR_WEAK_PASSWORD:
                    case 21358:
                    case 2274716:
                        i = 3;
                        break;
                    case 160:
                    case 166:
                    case 174:
                    case 183:
                    case 187:
                    case 224:
                    case 225:
                    case 16868:
                    case 18407:
                    case 19899:
                    case 20532:
                    case 20533:
                    case 21936:
                    case 21968:
                    case 25152:
                    case 28032:
                    case 30113:
                    case 30320:
                    case 290298740:
                    case 357149030:
                    case 374648427:
                    case 408125543:
                    case 440786851:
                    case 475249515:
                    case 524531317:
                        i = 1;
                        break;
                    case 161:
                    case 163:
                    case 165:
                    case 16877:
                    case 16981:
                    case 18402:
                    case 21419:
                    case 25506:
                    case 30322:
                        i = 4;
                        break;
                    case 181:
                    case 17545:
                    case 21969:
                    case 21970:
                    case 21971:
                    case 21972:
                    case 21973:
                    case 21974:
                    case 21975:
                    case 21976:
                    case 21977:
                    case 21978:
                    case 30323:
                    case 30324:
                    case 30325:
                        i = 5;
                        break;
                    default:
                        i = 0;
                        break;
                }
                if (i == 0) {
                    oooO0oO.skipFully((int) this.elementContentSize);
                    this.elementState = 0;
                } else if (i == 1) {
                    long position = oooO0oO.getPosition();
                    this.masterElementsStack.push(new C4350HISPj7KHQ7(this.elementId, this.elementContentSize + position));
                    ((C4351R7N8DF4OVS) ((SJowARcXwM) this.processor).o0000OO).OooO(this.elementId, position, this.elementContentSize);
                    this.elementState = 0;
                    return true;
                } else if (i == 2) {
                    long j = this.elementContentSize;
                    if (j <= 8) {
                        ((C4351R7N8DF4OVS) ((SJowARcXwM) this.processor).o0000OO).OooO0o0(this.elementId, eyd3OXAZgV(oooO0oO, (int) j));
                        this.elementState = 0;
                        return true;
                    }
                    throw ParserException.createForMalformedContainer("Invalid integer size: " + this.elementContentSize, (Throwable) null);
                } else if (i == 3) {
                    long j2 = this.elementContentSize;
                    if (j2 <= 2147483647L) {
                        C4355eyd3OXAZgV eyd3oxazgv2 = this.processor;
                        int i3 = this.elementId;
                        int i4 = (int) j2;
                        if (i4 == 0) {
                            str = "";
                        } else {
                            byte[] bArr = new byte[i4];
                            oooO0oO.readFully(bArr, 0, i4);
                            while (i4 > 0 && bArr[i4 - 1] == 0) {
                                i4--;
                            }
                            str = new String(bArr, 0, i4);
                        }
                        ((C4351R7N8DF4OVS) ((SJowARcXwM) eyd3oxazgv2).o0000OO).OooOO0(i3, str);
                        this.elementState = 0;
                        return true;
                    }
                    throw ParserException.createForMalformedContainer("String element size: " + this.elementContentSize, (Throwable) null);
                } else if (i == 4) {
                    ((C4351R7N8DF4OVS) ((SJowARcXwM) this.processor).o0000OO).OyIbF7L6XB(this.elementId, (int) this.elementContentSize, oooO0oO);
                    this.elementState = 0;
                    return true;
                } else if (i == 5) {
                    long j3 = this.elementContentSize;
                    if (j3 == 4 || j3 == 8) {
                        C4355eyd3OXAZgV eyd3oxazgv3 = this.processor;
                        int i5 = this.elementId;
                        int i6 = (int) j3;
                        long eyd3OXAZgV2 = eyd3OXAZgV(oooO0oO, i6);
                        ((C4351R7N8DF4OVS) ((SJowARcXwM) eyd3oxazgv3).o0000OO).OooO0OO(i5, i6 == 4 ? (double) Float.intBitsToFloat((int) eyd3OXAZgV2) : Double.longBitsToDouble(eyd3OXAZgV2));
                        this.elementState = 0;
                        return true;
                    }
                    throw ParserException.createForMalformedContainer("Invalid float size: " + this.elementContentSize, (Throwable) null);
                } else {
                    throw ParserException.createForMalformedContainer("Invalid element type " + i, (Throwable) null);
                }
            } else {
                ((C4351R7N8DF4OVS) ((SJowARcXwM) this.processor).o0000OO).OooO0O0(this.masterElementsStack.pop().elementId);
                return true;
            }
        }
    }

    public final long eyd3OXAZgV(C4318OooO0oO oooO0oO, int i) {
        oooO0oO.readFully(this.scratch, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (this.scratch[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        }
        return j;
    }
}
