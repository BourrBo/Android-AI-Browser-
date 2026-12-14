package com.aibrowser.runtime;

import android.net.Uri;
import android.view.ActionMode;
import java.net.URI;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m78 {
    public static String a(String str) {
        Object a65Var;
        try {
            a65Var = new JSONArray("[" + str + "]").getString(0);
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (a65Var instanceof a65) {
            a65Var = "";
        }
        return (String) a65Var;
    }

    public static String b(String str) {
        str.getClass();
        return j06.K0(uk.F.e(q06.a0(uk.E.e(uk.D.e(uk.C.e(str, "(X11; Linux x86_64)"), ""), ""), "Version/4.0 ", ""), " ")).toString();
    }

    public static void c(ActionMode actionMode) {
        actionMode.invalidateContentRect();
    }

    public static boolean d(String str, String str2) {
        Object a65Var;
        str2.getClass();
        try {
            a65Var = new URI(str).getHost();
        } catch (Throwable th) {
            a65Var = new a65(th);
        }
        if (a65Var instanceof a65) {
            a65Var = null;
        }
        if ((qp2.o(a65Var, "search.brave.com") && j06.f0(str2, "verifying you're not a bot", false) && j06.f0(str2, "quick check before you continue searching", false)) || j06.f0(str, "/sorry/", true)) {
            return true;
        }
        List list = uk.H;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (j06.f0(str2, (CharSequence) it.next(), false)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static hg4 e(String str) {
        String lowerCase;
        str.getClass();
        Uri uri = Uri.parse(str);
        uri.getClass();
        String scheme = uri.getScheme();
        if (scheme != null) {
            lowerCase = scheme.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != 3213448) {
                if (iHashCode != 92611469) {
                    if (iHashCode == 99617003 && lowerCase.equals("https")) {
                        return hg4.k;
                    }
                } else if (lowerCase.equals("about")) {
                    return hg4.m;
                }
            } else if (lowerCase.equals("http")) {
                return hg4.l;
            }
        }
        return hg4.n;
    }
}
