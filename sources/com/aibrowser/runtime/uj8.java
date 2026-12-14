package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class uj8 {
    public static final c62 a(c62 c62Var, c62 c62Var2) {
        c62Var.getClass();
        d62 d62Var = c62Var.a;
        c62Var2.getClass();
        d62 d62Var2 = c62Var2.a;
        if (!c62Var.equals(c62Var2) && !d62Var2.c()) {
            String str = d62Var.a;
            String str2 = d62Var2.a;
            if (!q06.c0(str, str2, false) || str.charAt(str2.length()) != '.') {
                return c62Var;
            }
        }
        if (d62Var2.c()) {
            return c62Var;
        }
        return c62Var.equals(c62Var2) ? c62.c : new c62(d62Var.a.substring(d62Var2.a.length() + 1));
    }
}
