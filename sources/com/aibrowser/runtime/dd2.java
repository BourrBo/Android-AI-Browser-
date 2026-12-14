package com.aibrowser.runtime;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dd2 {
    public static final m35 a = new m35("\\s+");
    public static final Set b = ix.f1(new String[]{"q", "query", "search"});
    public static final List c = qp2.W(" - Google Search", " - Brave Search", " at DuckDuckGo", " - Bing");
    public static final List d = qp2.W("content", "read", "say", "show", "contain", "describe", "explain");

    public static String a(o9 o9Var) {
        Object a65Var;
        Object next;
        String str;
        String strDecode;
        Set set;
        String lowerCase;
        o9Var.getClass();
        String str2 = o9Var.b;
        if (str2 != null) {
            try {
                String rawQuery = new URI(str2).getRawQuery();
                if (rawQuery == null) {
                    rawQuery = "";
                }
                ez1 ez1Var = new ez1(hn5.O(new os0(j06.A0(rawQuery, new char[]{'&'}, 6), (byte) 0), new vm0((byte) 20)));
                do {
                    if (!ez1Var.hasNext()) {
                        next = null;
                        break;
                    }
                    next = ez1Var.next();
                    String str3 = (String) ((List) next).get(0);
                    set = b;
                    Locale locale = Locale.ROOT;
                    locale.getClass();
                    lowerCase = str3.toLowerCase(locale);
                    lowerCase.getClass();
                } while (!set.contains(lowerCase));
                List list = (List) next;
                if (list == null || (str = (String) list.get(1)) == null || (strDecode = URLDecoder.decode(str, StandardCharsets.UTF_8.name())) == null || j06.o0(strDecode)) {
                    a65Var = strDecode;
                    a65Var = null;
                }
            } catch (Throwable th) {
                a65Var = new a65(th);
            }
            a65Var = strDecode;
            boolean z = a65Var instanceof a65;
            Object obj = a65Var;
            if (z) {
                obj = null;
            }
            String str4 = (String) obj;
            if (str4 != null) {
                return str4;
            }
        }
        for (String str5 : c) {
            String str6 = o9Var.a;
            str6.getClass();
            str5.getClass();
            int iM0 = j06.m0(str6, str5, 0, false, 6);
            String string = j06.K0(iM0 == -1 ? "" : str6.substring(0, iM0)).toString();
            if (j06.o0(string)) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        return null;
    }
}
