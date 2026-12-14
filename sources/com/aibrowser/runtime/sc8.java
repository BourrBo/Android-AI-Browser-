package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sc8 {
    public static aq0 a(String str, boolean z) {
        String strA0;
        str.getClass();
        int iL0 = j06.l0(str, '`', 0, 6);
        if (iL0 == -1) {
            iL0 = str.length();
        }
        int iR0 = j06.r0(str, "/", iL0, 4);
        String str2 = "";
        if (iR0 == -1) {
            strA0 = q06.a0(str, "`", "");
        } else {
            String strReplace = str.substring(0, iR0).replace('/', '.');
            strReplace.getClass();
            strA0 = q06.a0(str.substring(iR0 + 1), "`", "");
            str2 = strReplace;
        }
        return new aq0(new c62(str2), new c62(strA0), z);
    }

    public static aq0 b(c62 c62Var) {
        c62Var.getClass();
        return new aq0(c62Var.b(), c62Var.a.g());
    }

    public static String c(qg7 qg7Var) {
        Iterator it = qg7Var.iterator();
        float fO = 0.0f;
        String strP = "und";
        while (it.hasNext()) {
            r17 r17Var = (r17) it.next();
            if (fO < r17Var.o()) {
                fO = r17Var.o();
                strP = r17Var.p();
            }
        }
        return strP;
    }
}
