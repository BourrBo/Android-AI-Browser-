package com.aibrowser.runtime;

import java.net.URI;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rq4 {
    public static final Set a = ix.f1(new String[]{"http", "https"});

    public static void a(String str) {
        if (str.length() <= 1024) {
            for (int i = 0; i < str.length(); i++) {
                if (!Character.isISOControl(str.charAt(i))) {
                }
            }
            return;
        }
        lw.n("Failed requirement.");
    }

    public static void b(String str) {
        Object a65Var;
        try {
            a65Var = new URI(str);
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (a65Var instanceof a65) {
            a65Var = null;
        }
        URI uri = (URI) a65Var;
        if (q06.V(uri != null ? uri.getScheme() : null, "https", true)) {
            String host = uri != null ? uri.getHost() : null;
            if (host != null && !j06.o0(host) && uri.getUserInfo() == null) {
                return;
            }
        }
        lw.n("Failed requirement.");
    }

    public static void c(int i, String str) {
        if (!j06.o0(str) && str.length() <= i) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (!Character.isISOControl(str.charAt(i2))) {
                }
            }
            return;
        }
        lw.n("Failed requirement.");
    }

    public static void d(String str) {
        Object a65Var;
        String lowerCase;
        String scheme;
        try {
            a65Var = new URI(str);
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (a65Var instanceof a65) {
            a65Var = null;
        }
        URI uri = (URI) a65Var;
        Set set = a;
        if (uri == null || (scheme = uri.getScheme()) == null) {
            lowerCase = null;
        } else {
            lowerCase = scheme.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (is0.y0(set, lowerCase)) {
            String host = uri != null ? uri.getHost() : null;
            if (host != null && !j06.o0(host) && uri.getUserInfo() == null) {
                return;
            }
        }
        lw.n("Failed requirement.");
    }
}
