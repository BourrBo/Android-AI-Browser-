package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dm7 {
    public static final e31 a = e31.k;

    public static cv3 a(cv3 cv3Var, String str, String str2, int i) {
        char cCharAt;
        char cCharAt2;
        Object next;
        boolean z = (i & 4) != 0;
        if ((i & 8) != 0) {
            str2 = null;
        }
        if (!cv3Var.l) {
            String strC = cv3Var.c();
            if (q06.c0(strC, str, false) && strC.length() != str.length() && ('a' > (cCharAt = strC.charAt(str.length())) || cCharAt >= '{')) {
                if (str2 != null) {
                    return cv3.e(str2.concat(j06.w0(str, strC)));
                }
                if (!z) {
                    return cv3Var;
                }
                String strW0 = j06.w0(str, strC);
                if (strW0.length() != 0 && tb8.b(0, strW0)) {
                    if (strW0.length() != 1 && tb8.b(1, strW0)) {
                        Iterator it = new yn2(0, strW0.length() - 1, 1).iterator();
                        do {
                            if (!((xn2) it).m) {
                                next = null;
                                break;
                            }
                            next = ((rn2) it).next();
                        } while (tb8.b(((Number) next).intValue(), strW0));
                        Integer num = (Integer) next;
                        if (num != null) {
                            int iIntValue = num.intValue() - 1;
                            strW0 = tb8.d(strW0.substring(0, iIntValue)).concat(strW0.substring(iIntValue));
                        } else {
                            strW0 = tb8.d(strW0);
                        }
                    } else if (strW0.length() != 0 && 'A' <= (cCharAt2 = strW0.charAt(0)) && cCharAt2 < '[') {
                        strW0 = Character.toLowerCase(cCharAt2) + strW0.substring(1);
                    }
                }
                if (cv3.f(strW0)) {
                    return cv3.e(strW0);
                }
            }
        }
        return null;
    }
}
