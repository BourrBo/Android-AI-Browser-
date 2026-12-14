package com.aibrowser.runtime;

import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jz0 {
    public static final pu2 a = qu2.a(new vm0((byte) 7));

    public static String a(yu2 yu2Var, String str) {
        eu2 eu2Var = (eu2) yu2Var.get(str);
        String strA = eu2Var != null ? gu2.h(eu2Var).a() : null;
        return strA == null ? "" : strA;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0087  */
    public static t7 b(yu2 yu2Var, zh2 zh2Var, String str) {
        Object a65Var;
        String str2;
        String str3;
        String strA = a(yu2Var, "url");
        try {
            Set setF1 = ix.f1(new String[]{"http", "https"});
            yh2 yh2Var = new yh2();
            yh2Var.d(null, strA);
            a65Var = Boolean.valueOf(setF1.contains(yh2Var.b().a));
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        Object obj = Boolean.FALSE;
        if (a65Var instanceof a65) {
            a65Var = obj;
        }
        String str4 = ((Boolean) a65Var).booleanValue() ? strA : null;
        if (str4 == null) {
            return null;
        }
        String strA2 = a(yu2Var, "thumbnail_url");
        if (j06.o0(strA2)) {
            strA2 = null;
        }
        if (strA2 != null) {
            zh2 zh2VarI = zh2Var.i(strA2);
            if (zh2VarI != null) {
                String str5 = zh2VarI.a;
                if (!qp2.o(str5, "https") || !qp2.o(str5, zh2Var.a) || !qp2.o(zh2VarI.d, zh2Var.d) || zh2VarI.e != zh2Var.e) {
                    zh2VarI = null;
                }
                if (zh2VarI != null) {
                    str3 = zh2VarI.i;
                } else {
                    str3 = null;
                }
            } else {
                str3 = null;
            }
            str2 = str3;
        } else {
            str2 = null;
        }
        String strA3 = a(yu2Var, "title");
        if (j06.o0(strA3)) {
            strA3 = str4;
        }
        String strJ0 = j06.J0(300, strA3);
        String strA4 = a(yu2Var, "excerpt");
        Pattern patternCompile = Pattern.compile("<[^>]+>");
        patternCompile.getClass();
        String strReplaceAll = patternCompile.matcher(strA4).replaceAll(" ");
        strReplaceAll.getClass();
        Pattern patternCompile2 = Pattern.compile("\\s+");
        patternCompile2.getClass();
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll(" ");
        strReplaceAll2.getClass();
        String strJ1 = j06.J0(1000, j06.K0(strReplaceAll2).toString());
        String strJ2 = j06.J0(100, str);
        String strJ3 = j06.J0(100, a(yu2Var, "published_at"));
        String str6 = !j06.o0(strJ3) ? strJ3 : null;
        String strJ4 = j06.J0(160, a(yu2Var, "author"));
        String str7 = !j06.o0(strJ4) ? strJ4 : null;
        String strA5 = a(yu2Var, "source");
        if (j06.o0(strA5)) {
            strA5 = str;
        }
        return new t7(strJ0, str4, strJ1, strJ2, str2, str6, str7, null, null, j06.J0(100, strA5));
    }
}
