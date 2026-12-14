package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class oq8 {
    public static im3 a(String str) {
        str.getClass();
        nl3 nl3VarB = im3.d.b(0, str);
        if (nl3VarB == null) {
            lw.n(ps4.f('\"', "No subtype found for: \"", str));
            return null;
        }
        String str2 = (String) ((ll3) nl3VarB.a()).get(1);
        Locale locale = Locale.ROOT;
        String lowerCase = str2.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = ((String) ((ll3) nl3VarB.a()).get(2)).toLowerCase(locale);
        lowerCase2.getClass();
        ArrayList arrayList = new ArrayList();
        int i = nl3VarB.b().l;
        while (true) {
            int i2 = i + 1;
            if (i2 >= str.length()) {
                return new im3(str, lowerCase, lowerCase2, (String[]) arrayList.toArray(new String[0]));
            }
            nl3 nl3VarB2 = im3.e.b(i2, str);
            if (nl3VarB2 == null) {
                throw new IllegalArgumentException(("Parameter is not formatted correctly: \"" + str.substring(i2) + "\" for: \"" + str + '\"').toString());
            }
            ml3 ml3Var = nl3VarB2.c;
            jl3 jl3VarB = ml3Var.b(1);
            String str3 = jl3VarB != null ? jl3VarB.a : null;
            if (str3 == null) {
                i = nl3VarB2.b().l;
            } else {
                jl3 jl3VarB2 = ml3Var.b(2);
                String strSubstring = jl3VarB2 != null ? jl3VarB2.a : null;
                if (strSubstring == null) {
                    jl3 jl3VarB3 = ml3Var.b(3);
                    jl3VarB3.getClass();
                    strSubstring = jl3VarB3.a;
                } else if (j06.C0(strSubstring, '\'') && j06.h0(strSubstring, '\'') && strSubstring.length() > 2) {
                    strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                }
                arrayList.add(str3);
                arrayList.add(strSubstring);
                i = nl3VarB2.b().l;
            }
        }
    }
}
