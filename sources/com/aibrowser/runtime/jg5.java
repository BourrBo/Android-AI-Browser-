package com.aibrowser.runtime;

import java.net.IDN;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jg5 {
    public static final List a = qp2.W("://", "/", "\\", "?", "#", "@", ":", "*");

    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    public static String a(String str) {
        Object a65Var;
        String lowerCase;
        str.getClass();
        String strX0 = j06.x0(j06.K0(str).toString(), ".");
        if (!j06.o0(strX0) && strX0.length() <= 253) {
            int i = 0;
            while (true) {
                if (i >= strX0.length()) {
                    List list = a;
                    if (list != null && list.isEmpty()) {
                        break;
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (j06.f0(strX0, (String) it.next(), false)) {
                        }
                    }
                    break;
                }
                if (!rl3.P(strX0.charAt(i))) {
                    i++;
                }
                strX0 = null;
                break;
            }
        }
        strX0 = null;
        break;
        if (strX0 != null) {
            try {
                a65Var = IDN.toASCII(strX0, 2);
            } catch (Throwable th) {
                a65Var = new a65(th);
            }
            if (a65Var instanceof a65) {
                a65Var = null;
            }
            String str2 = (String) a65Var;
            if (str2 != null) {
                Locale locale = Locale.ROOT;
                locale.getClass();
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
        } else {
            lowerCase = null;
        }
        if (lowerCase == null) {
            return null;
        }
        List<String> listA0 = j06.A0(lowerCase, new char[]{'.'}, 6);
        if (lowerCase.length() > 253 || listA0.size() < 2) {
            return null;
        }
        if (!listA0.isEmpty()) {
            for (String str3 : listA0) {
                int length = str3.length();
                if (1 > length || length >= 64) {
                    return null;
                }
                if (str3.length() == 0) {
                    zu3.n("Char sequence is empty.");
                    return null;
                }
                if (str3.charAt(0) == '-' || j06.p0(str3) == '-') {
                    return null;
                }
                for (int i2 = 0; i2 < str3.length(); i2++) {
                    char cCharAt = str3.charAt(i2);
                    if (('a' > cCharAt || cCharAt >= '{') && (('0' > cCharAt || cCharAt >= ':') && cCharAt != '-')) {
                        return null;
                    }
                }
            }
        }
        return lowerCase;
    }
}
