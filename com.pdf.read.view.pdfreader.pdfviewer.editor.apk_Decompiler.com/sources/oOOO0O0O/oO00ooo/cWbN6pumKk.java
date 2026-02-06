package oOOO0O0O.oO00OOO;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;

public abstract class cWbN6pumKk implements OooOO0O {
    private static final int DISTINCT_CHARS = 65536;
    private static final String NINES;
    private static final String ZEROES = "0٠۰߀०০੦૦୦௦౦೦൦๐໐༠၀႐០᠐᥆᧐᭐᮰᱀᱐꘠꣐꤀꩐０";
    public final String o0000OO0;

    static {
        new cWbN6pumKk();
        new HISPj7KHQ7("CharMatcher.ASCII", 0, 127);
        StringBuilder sb = new StringBuilder(31);
        for (int i = 0; i < 31; i++) {
            sb.append((char) (ZEROES.charAt(i) + 9));
        }
        String sb2 = sb.toString();
        NINES = sb2;
        new R7N8DF4OVS("CharMatcher.DIGIT", ZEROES.toCharArray(), sb2.toCharArray());
        Wja3o2vx62(0, 31).R7N8DF4OVS(Wja3o2vx62(127, 159)).SJowARcXwM();
        new R7N8DF4OVS("CharMatcher.INVISIBLE", "\u0000­؀؜۝܏ ᠎   ⁦⁧⁨⁩⁪　?﻿￹￺".toCharArray(), "  ­؄؜۝܏ ᠎‏ ⁤⁦⁧⁨⁩⁯　﻿￹￻".toCharArray());
        new R7N8DF4OVS("CharMatcher.SINGLE_WIDTH", "\u0000־א׳؀ݐ฀Ḁ℀ﭐﹰ｡".toCharArray(), "ӹ־ת״ۿݿ๿₯℺﷿﻿ￜ".toCharArray());
        Integer.numberOfLeadingZeros(31);
    }

    public cWbN6pumKk() {
        this.o0000OO0 = super.toString();
    }

    public static eyd3OXAZgV DxDJysLV5r(char c) {
        return new eyd3OXAZgV("CharMatcher.is('" + cWbN6pumKk(c) + "')", c);
    }

    public static HISPj7KHQ7 Wja3o2vx62(char c, char c2) {
        C6887OooO0oo.OooO(c2 >= c);
        return new HISPj7KHQ7("CharMatcher.inRange('" + cWbN6pumKk(c) + "', '" + cWbN6pumKk(c2) + "')", c, c2);
    }

    public static String cWbN6pumKk(char c) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public abstract boolean BsUTWEAMAI(char c);

    /* renamed from: HISPj7KHQ7 */
    public final boolean apply(Character ch) {
        return BsUTWEAMAI(ch.charValue());
    }

    public cWbN6pumKk R7N8DF4OVS(cWbN6pumKk cwbn6pumkk) {
        return new BsUTWEAMAI(this, (HISPj7KHQ7) cwbn6pumkk, "CharMatcher.or(" + this + ", " + cwbn6pumkk + ")");
    }

    public void SJowARcXwM() {
        throw new UnsupportedOperationException();
    }

    public int eyd3OXAZgV(CharSequence charSequence, int i) {
        int length = charSequence.length();
        C6887OooO0oo.OooOOOO(i, length);
        while (i < length) {
            if (BsUTWEAMAI(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public String toString() {
        return this.o0000OO0;
    }

    public cWbN6pumKk(String str) {
        this.o0000OO0 = str;
    }
}
