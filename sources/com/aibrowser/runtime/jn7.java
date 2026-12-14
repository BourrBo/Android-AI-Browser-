package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jn7 {
    public static final lq3 a(lq3 lq3Var, v93 v93Var) {
        return lq3Var.y0(new zi1(v93Var));
    }

    public static final String b(String str, String str2, z72 z72Var, z72 z72Var2, k82 k82Var) {
        str.getClass();
        str2.getClass();
        k82Var.getClass();
        String str3 = (String) z72Var.a();
        String strD = d(str, str3 + "Mutable", str2, str3, str3 + "(Mutable)");
        if (strD != null) {
            return strD;
        }
        String strD2 = d(str, str3.concat("MutableMap.MutableEntry"), str2, str3.concat("Map.Entry"), str3.concat("(Mutable)Map.(Mutable)Entry"));
        if (strD2 != null) {
            return strD2;
        }
        String str4 = (String) z72Var2.a();
        String strD3 = d(str, str4 + ((String) k82Var.A("Array<")), str2, str4 + ((String) k82Var.A("Array<out ")), str4 + ((String) k82Var.A("Array<(out) ")));
        if (strD3 != null) {
            return strD3;
        }
        return null;
    }

    public static final String c(List list) {
        StringBuilder sb = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cv3 cv3Var = (cv3) it.next();
            if (sb.length() > 0) {
                sb.append(".");
            }
            sb.append(nr8.b(cv3Var));
        }
        return sb.toString();
    }

    public static final String d(String str, String str2, String str3, String str4, String str5) {
        str.getClass();
        str3.getClass();
        str4.getClass();
        if (!q06.c0(str, str2, false) || !q06.c0(str3, str4, false)) {
            return null;
        }
        String strSubstring = str.substring(str2.length());
        String strSubstring2 = str3.substring(str4.length());
        String strConcat = str5.concat(strSubstring);
        if (strSubstring.equals(strSubstring2)) {
            return strConcat;
        }
        if (e(strSubstring, strSubstring2)) {
            return strConcat.concat("!");
        }
        return null;
    }

    public static final boolean e(String str, String str2) {
        str.getClass();
        str2.getClass();
        if (str.equals(q06.a0(str2, "?", ""))) {
            return true;
        }
        if (q06.U(str2, "?", false) && str.concat("?").equals(str2)) {
            return true;
        }
        StringBuilder sb = new StringBuilder("(");
        sb.append(str);
        sb.append(")?");
        return sb.toString().equals(str2);
    }
}
