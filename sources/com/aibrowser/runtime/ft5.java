package com.aibrowser.runtime;

import java.net.IDN;
import java.net.URI;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ft5 {
    public static final Set a = ix.f1(new String[]{"http", "https"});

    public static String a(String str) {
        Object a65Var;
        String lowerCase;
        str.getClass();
        try {
            URI uri = new URI(str);
            Set set = a;
            String scheme = uri.getScheme();
            if (scheme != null) {
                lowerCase = scheme.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (is0.y0(set, lowerCase) && uri.getUserInfo() == null) {
                a65Var = b(uri.getHost());
                return (String) (a65Var instanceof a65 ? null : a65Var);
            }
            return null;
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public static String b(String str) {
        ?? a65Var;
        String strL0;
        if (str == null) {
            return null;
        }
        try {
            String string = j06.K0(str).toString();
            if (string == null || (strL0 = j06.L0(string, '.')) == null) {
                return null;
            }
            if (strL0.length() <= 0) {
                strL0 = null;
            }
            if (strL0 == null) {
                return null;
            }
            String ascii = IDN.toASCII(strL0, 2);
            ascii.getClass();
            a65Var = ascii.toLowerCase(Locale.ROOT);
            a65Var.getClass();
            if (a65Var.length() > 253 || !j06.g0(a65Var, '.')) {
                a65Var = 0;
                break;
            }
            List listA0 = j06.A0(a65Var, new char[]{'.'}, 6);
            if (!listA0.isEmpty()) {
                Iterator it = listA0.iterator();
                while (it.hasNext()) {
                    if (j06.o0((String) it.next())) {
                        a65Var = 0;
                        break;
                    }
                }
            }
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        return (String) (a65Var instanceof a65 ? 0 : a65Var);
    }
}
