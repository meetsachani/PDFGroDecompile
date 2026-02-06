package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

public class i0 {
    private static Map<Character, Character> a;

    /* renamed from: b  reason: collision with root package name */
    private static Map<Character, Character> f5635b;
    private static byte[] c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};
    private static char[] d = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    static {
        HashMap hashMap = new HashMap();
        a = hashMap;
        hashMap.put('v', 'A');
        a.put('S', 'B');
        a.put('o', 'C');
        a.put('a', 'D');
        a.put('j', 'E');
        a.put('c', 'F');
        a.put('7', 'G');
        a.put('d', 'H');
        a.put('R', 'I');
        a.put('z', 'J');
        a.put('p', 'K');
        a.put('W', 'L');
        a.put('i', 'M');
        a.put('f', 'N');
        a.put('G', 'O');
        a.put('y', 'P');
        a.put('N', 'Q');
        a.put('x', 'R');
        a.put('Z', 'S');
        a.put('n', 'T');
        a.put('V', 'U');
        a.put('5', 'V');
        a.put('k', 'W');
        a.put('+', 'X');
        a.put('D', 'Y');
        a.put('H', 'Z');
        a.put('L', 'a');
        a.put('Y', 'b');
        a.put('h', 'c');
        a.put('J', 'd');
        a.put('4', 'e');
        a.put('6', 'f');
        a.put('l', 'g');
        a.put('t', 'h');
        a.put('0', 'i');
        a.put('U', 'j');
        a.put('3', 'k');
        a.put('Q', 'l');
        a.put('r', 'm');
        a.put('g', 'n');
        a.put('E', 'o');
        a.put('u', 'p');
        a.put('q', 'q');
        a.put('8', 'r');
        a.put('s', 's');
        a.put('w', 't');
        a.put('/', 'u');
        a.put('X', 'v');
        a.put('M', 'w');
        a.put('e', 'x');
        a.put('B', 'y');
        a.put('A', 'z');
        a.put('T', '0');
        a.put('2', '1');
        a.put(70, '2');
        a.put('b', '3');
        a.put('9', '4');
        a.put('P', '5');
        a.put('1', '6');
        a.put('O', 55);
        a.put('I', '8');
        a.put('K', '9');
        a.put('m', '+');
        a.put(67, '/');
        HashMap hashMap2 = new HashMap();
        f5635b = hashMap2;
        hashMap2.put('A', 'v');
        f5635b.put('B', 'S');
        f5635b.put(67, 'o');
        f5635b.put('D', 'a');
        f5635b.put('E', 'j');
        f5635b.put(70, 'c');
        f5635b.put('G', 55);
        f5635b.put('H', 100);
        f5635b.put('I', 'R');
        f5635b.put('J', 'z');
        f5635b.put('K', 'p');
        f5635b.put('L', 'W');
        f5635b.put('M', 'i');
        f5635b.put('N', 'f');
        f5635b.put('O', 'G');
        f5635b.put('P', 'y');
        f5635b.put('Q', 'N');
        f5635b.put('R', 'x');
        f5635b.put('S', 'Z');
        f5635b.put('T', 'n');
        f5635b.put('U', 'V');
        f5635b.put('V', '5');
        f5635b.put('W', 'k');
        f5635b.put('X', '+');
        f5635b.put('Y', 'D');
        f5635b.put('Z', 'H');
        f5635b.put('a', 'L');
        f5635b.put('b', 'Y');
        f5635b.put('c', 'h');
        f5635b.put(100, 'J');
        f5635b.put('e', '4');
        f5635b.put('f', '6');
        f5635b.put('g', 'l');
        f5635b.put('h', 't');
        f5635b.put('i', '0');
        f5635b.put('j', 'U');
        f5635b.put('k', '3');
        f5635b.put('l', 'Q');
        f5635b.put('m', 'r');
        f5635b.put('n', 'g');
        f5635b.put('o', 'E');
        f5635b.put('p', 'u');
        f5635b.put('q', 'q');
        f5635b.put('r', '8');
        f5635b.put('s', 's');
        f5635b.put('t', 'w');
        f5635b.put('u', '/');
        f5635b.put('v', 'X');
        f5635b.put('w', 'M');
        f5635b.put('x', 'e');
        f5635b.put('y', 'B');
        f5635b.put('z', 'A');
        f5635b.put('0', 'T');
        f5635b.put('1', '2');
        f5635b.put('2', 70);
        f5635b.put('3', 'b');
        f5635b.put('4', '9');
        f5635b.put('5', 'P');
        f5635b.put('6', '1');
        f5635b.put(55, 'O');
        f5635b.put('8', 'I');
        f5635b.put('9', 'K');
        f5635b.put('+', 'm');
        f5635b.put('/', 67);
    }

    public static String a(String str) {
        return p0.b(str);
    }

    public static String b(String str) {
        return TextUtils.isEmpty(str) ? "" : p0.c(str);
    }
}
