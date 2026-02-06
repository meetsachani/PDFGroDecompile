package oOOO0O0O.o0oOo000;

import java.util.Map;

public abstract class SJowARcXwM {
    private static final String TAG = "TtmlRenderUtil";

    public static OyIbF7L6XB HISPj7KHQ7(OyIbF7L6XB oyIbF7L6XB, String[] strArr, Map map) {
        int i = 0;
        if (oyIbF7L6XB == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (OyIbF7L6XB) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                OyIbF7L6XB oyIbF7L6XB2 = new OyIbF7L6XB();
                int length = strArr.length;
                while (i < length) {
                    oyIbF7L6XB2.HISPj7KHQ7((OyIbF7L6XB) map.get(strArr[i]));
                    i++;
                }
                return oyIbF7L6XB2;
            }
        } else if (strArr != null && strArr.length == 1) {
            oyIbF7L6XB.HISPj7KHQ7((OyIbF7L6XB) map.get(strArr[0]));
            return oyIbF7L6XB;
        } else if (strArr != null && strArr.length > 1) {
            int length2 = strArr.length;
            while (i < length2) {
                oyIbF7L6XB.HISPj7KHQ7((OyIbF7L6XB) map.get(strArr[i]));
                i++;
            }
        }
        return oyIbF7L6XB;
    }
}
