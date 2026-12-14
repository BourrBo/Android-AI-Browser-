package com.aibrowser.runtime;

import java.net.IDN;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o88 {
    public static hj2 a;

    public static final hj2 a() {
        hj2 hj2Var = a;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("AutoMirrored.Outlined.ArrowBack", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(20.0f, 11.0f);
        zvVar.e(7.83f);
        zvVar.h(5.59f, -5.59f);
        zvVar.g(12.0f, 4.0f);
        zvVar.h(-8.0f, 8.0f);
        zvVar.h(8.0f, 8.0f);
        zvVar.h(1.41f, -1.41f);
        zvVar.g(7.83f, 13.0f);
        zvVar.e(20.0f);
        zvVar.m(-2.0f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        a = hj2VarB;
        return hj2VarB;
    }

    public static mf6 b(fn5 fn5Var) {
        Object a65Var;
        int i;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = fn5Var.iterator();
        while (it.hasNext()) {
            String string = j06.K0((String) it.next()).toString();
            if (!j06.o0(string) && !j06.C0(string, '!') && !j06.C0(string, '#')) {
                boolean zC0 = q06.c0(string, "@@", false);
                if (zC0) {
                    string = j06.w0("@@", string);
                }
                str = null;
                str = null;
                str = null;
                String str = null;
                try {
                    String strL0 = j06.L0(j06.K0(j06.x0(j06.w0("||", string), "^")).toString(), '.');
                    if (strL0.length() != 0) {
                        while (true) {
                            if (i < strL0.length()) {
                                char cCharAt = strL0.charAt(i);
                                i = (cCharAt == '*' || cCharAt == '/' || cCharAt == ':') ? 0 : i + 1;
                            } else {
                                String ascii = IDN.toASCII(strL0, 2);
                                ascii.getClass();
                                String lowerCase = ascii.toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                                if (lowerCase.length() > 253 || !j06.g0(lowerCase, '.')) {
                                    a65Var = lowerCase;
                                    a65Var = null;
                                }
                                a65Var = lowerCase;
                                str = (String) (a65Var instanceof a65 ? null : a65Var);
                            }
                        }
                    }
                } catch (Throwable th) {
                    a65Var = new a65(th);
                }
                if (str != null) {
                    if (zC0) {
                        linkedHashSet2.add(str);
                    } else {
                        linkedHashSet.add(str);
                    }
                }
            }
        }
        return new mf6(linkedHashSet, linkedHashSet2);
    }
}
