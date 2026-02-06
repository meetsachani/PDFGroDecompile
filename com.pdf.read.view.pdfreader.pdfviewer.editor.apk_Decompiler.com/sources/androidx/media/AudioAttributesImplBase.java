package androidx.media;

import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class AudioAttributesImplBase implements AudioAttributesImpl {
    public int DxDJysLV5r = -1;
    public int HISPj7KHQ7 = 0;
    public int Wja3o2vx62 = 0;
    public int eyd3OXAZgV = 0;

    public final boolean equals(Object obj) {
        int i;
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.Wja3o2vx62 == audioAttributesImplBase.Wja3o2vx62) {
            int i2 = this.eyd3OXAZgV;
            int i3 = audioAttributesImplBase.eyd3OXAZgV;
            int i4 = audioAttributesImplBase.DxDJysLV5r;
            if (i4 == -1) {
                int i5 = audioAttributesImplBase.HISPj7KHQ7;
                int i6 = AudioAttributesCompat.Wja3o2vx62;
                if ((i3 & 1) != 1) {
                    if ((i3 & 4) != 4) {
                        switch (i5) {
                            case 2:
                                i = 0;
                                break;
                            case 3:
                                i = 8;
                                break;
                            case 4:
                                i = 4;
                                break;
                            case 5:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                                i = 5;
                                break;
                            case 6:
                                i = 2;
                                break;
                            case 11:
                                i = 10;
                                break;
                            case 13:
                                i = 1;
                                break;
                            default:
                                i = 3;
                                break;
                        }
                    } else {
                        i = 6;
                    }
                } else {
                    i = 7;
                }
            } else {
                i = i4;
            }
            if (i == 6) {
                i3 |= 4;
            } else if (i == 7) {
                i3 |= 1;
            }
            if (i2 == (i3 & 273) && this.HISPj7KHQ7 == audioAttributesImplBase.HISPj7KHQ7 && this.DxDJysLV5r == i4) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.Wja3o2vx62), Integer.valueOf(this.eyd3OXAZgV), Integer.valueOf(this.HISPj7KHQ7), Integer.valueOf(this.DxDJysLV5r)});
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.DxDJysLV5r != -1) {
            sb.append(" stream=");
            sb.append(this.DxDJysLV5r);
            sb.append(" derived");
        }
        sb.append(" usage=");
        int i = this.HISPj7KHQ7;
        int i2 = AudioAttributesCompat.Wja3o2vx62;
        switch (i) {
            case 0:
                str = "USAGE_UNKNOWN";
                break;
            case 1:
                str = "USAGE_MEDIA";
                break;
            case 2:
                str = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                str = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                str = "USAGE_ALARM";
                break;
            case 5:
                str = "USAGE_NOTIFICATION";
                break;
            case 6:
                str = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                str = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                str = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                str = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                str = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                str = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                str = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                str = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                str = "USAGE_GAME";
                break;
            case 16:
                str = "USAGE_ASSISTANT";
                break;
            default:
                str = C2371HISPj7KHQ7.cWbN6pumKk(i, "unknown usage ");
                break;
        }
        sb.append(str);
        sb.append(" content=");
        sb.append(this.Wja3o2vx62);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.eyd3OXAZgV).toUpperCase());
        return sb.toString();
    }
}
