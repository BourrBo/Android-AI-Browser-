package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class fl3 {
    public static el3 a(Object obj, Object obj2) {
        el3 el3VarC = (el3) obj;
        el3 el3Var = (el3) obj2;
        if (!el3Var.isEmpty()) {
            if (!el3VarC.k) {
                el3VarC = el3VarC.c();
            }
            el3VarC.a();
            if (!el3Var.isEmpty()) {
                el3VarC.putAll(el3Var);
            }
        }
        return el3VarC;
    }
}
