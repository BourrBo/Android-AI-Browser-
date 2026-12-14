package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class g35 {
    public gy2 b(Class cls) {
        return new gq0(cls);
    }

    public wy2 c(Class cls) {
        return new me4(cls);
    }

    public a03 d(a03 a03Var) {
        bk6 bk6Var = (bk6) a03Var;
        return new bk6(a03Var.J(), a03Var.I(), bk6Var.w(), bk6Var.f() | 2);
    }

    public String i(y82 y82Var) {
        String string = y82Var.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String j(a53 a53Var) {
        return i(a53Var);
    }

    public a03 k(gy2 gy2Var, List list, boolean z) {
        return new bk6(gy2Var, list, z);
    }

    public zy2 a(j92 j92Var) {
        return j92Var;
    }

    public gz2 e(zt3 zt3Var) {
        return zt3Var;
    }

    public iz2 f(au3 au3Var) {
        return au3Var;
    }

    public vz2 g(wu4 wu4Var) {
        return wu4Var;
    }

    public xz2 h(xu4 xu4Var) {
        return xu4Var;
    }
}
