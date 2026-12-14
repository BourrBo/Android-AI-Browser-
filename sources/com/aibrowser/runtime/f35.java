package com.aibrowser.runtime;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f35 {
    public static final g35 a;

    static {
        g35 g35Var = null;
        try {
            g35Var = (g35) i35.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (g35Var == null) {
            g35Var = new g35();
        }
        a = g35Var;
    }

    public static void a(au3 au3Var) {
        a.f(au3Var);
    }

    public static a03 b(Class cls, f03 f03Var) {
        g35 g35Var = a;
        return g35Var.k(g35Var.b(cls), Collections.singletonList(f03Var), false);
    }
}
