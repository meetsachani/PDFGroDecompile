package oOOO0O0O.o00OOO0;

import java.util.Map;

public abstract class cWbN6pumKk {
    private static final String TAG = "TtmlRenderUtil";

    public static SJowARcXwM HISPj7KHQ7(SJowARcXwM sJowARcXwM, String[] strArr, Map map) {
        int i = 0;
        if (sJowARcXwM == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (SJowARcXwM) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                SJowARcXwM sJowARcXwM2 = new SJowARcXwM();
                int length = strArr.length;
                while (i < length) {
                    sJowARcXwM2.HISPj7KHQ7((SJowARcXwM) map.get(strArr[i]));
                    i++;
                }
                return sJowARcXwM2;
            }
        } else if (strArr != null && strArr.length == 1) {
            sJowARcXwM.HISPj7KHQ7((SJowARcXwM) map.get(strArr[0]));
            return sJowARcXwM;
        } else if (strArr != null && strArr.length > 1) {
            int length2 = strArr.length;
            while (i < length2) {
                sJowARcXwM.HISPj7KHQ7((SJowARcXwM) map.get(strArr[i]));
                i++;
            }
        }
        return sJowARcXwM;
    }
}
