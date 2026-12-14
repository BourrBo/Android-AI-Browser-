package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nr8 {
    public static final String a(d62 d62Var) {
        d62Var.getClass();
        List<cv3> listF = d62.f(d62Var);
        StringBuilder sb = new StringBuilder();
        for (cv3 cv3Var : listF) {
            if (sb.length() > 0) {
                sb.append(".");
            }
            sb.append(b(cv3Var));
        }
        return sb.toString();
    }

    public static String b(cv3 cv3Var) {
        cv3Var.getClass();
        String strB = cv3Var.b();
        strB.getClass();
        if (!d13.a.contains(strB)) {
            for (int i = 0; i < strB.length(); i++) {
                char cCharAt = strB.charAt(i);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                }
            }
            if (strB.length() != 0 && Character.isJavaIdentifierStart(strB.codePointAt(0))) {
                return strB;
            }
        }
        return "`".concat(strB).concat("`");
    }
}
