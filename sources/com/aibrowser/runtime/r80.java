package com.aibrowser.runtime;

import java.net.URI;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r80 {
    public static final Set a;
    public static final LinkedHashSet b;

    static {
        Set setF1 = ix.f1(new String[]{"http", "https"});
        a = setF1;
        b = ko5.C(setF1, ix.f1(new String[]{"mailto", "tel", "sms", "geo", "market"}));
    }

    public static String a(String str, Set set) {
        String string;
        Object a65Var;
        String lowerCase;
        String host;
        if (str == null || (string = j06.K0(str).toString()) == null) {
            return null;
        }
        if (string.length() > 8192) {
            string = null;
        }
        if (string == null) {
            return null;
        }
        try {
            a65Var = new URI(string);
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (a65Var instanceof a65) {
            a65Var = null;
        }
        URI uri = (URI) a65Var;
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        if (scheme != null) {
            lowerCase = scheme.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        boolean z = (is0.y0(a, lowerCase) && ((host = uri.getHost()) == null || j06.o0(host))) ? false : true;
        if (is0.y0(set, lowerCase) && uri.getUserInfo() == null && z) {
            return string;
        }
        return null;
    }
}
