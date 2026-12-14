package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class se8 {
    public static final void a(g81 g81Var, k82[] k82VarArr, k82 k82Var) {
        g81Var.getClass();
        if (!(g81Var instanceof p0)) {
            lw.r("impossible");
            return;
        }
        p0 p0Var = (p0) g81Var;
        k82[] k82VarArr2 = (k82[]) Arrays.copyOf(k82VarArr, k82VarArr.length);
        pj6.S(1, k82Var);
        ArrayList arrayList = new ArrayList(k82VarArr2.length);
        for (k82 k82Var2 : k82VarArr2) {
            p0 p0VarO = p0Var.o();
            k82Var2.A(p0VarO);
            arrayList.add(new dy0(p0VarO.c().a));
        }
        p0 p0VarO2 = p0Var.o();
        k82Var.A(p0VarO2);
        p0Var.c().a(new ib(new dy0(p0VarO2.c().a), arrayList));
    }

    public static final void b(g81 g81Var, char c) {
        g81Var.getClass();
        g81Var.a(String.valueOf(c));
    }

    public static final void c(g81 g81Var, String str, k82 k82Var) {
        g81Var.getClass();
        if (!(g81Var instanceof p0)) {
            lw.r("impossible");
            return;
        }
        p0 p0Var = (p0) g81Var;
        pj6.S(1, k82Var);
        zv zvVarC = p0Var.c();
        p0 p0VarO = p0Var.o();
        k82Var.A(p0VarO);
        zvVarC.a(new u64(str, new dy0(p0VarO.c().a)));
    }
}
