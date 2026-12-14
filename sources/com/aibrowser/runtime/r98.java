package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r98 {
    public static hj2 a;

    public static final zr5 a(s43 s43Var) {
        s43Var.getClass();
        pn6 pn6VarR0 = s43Var.r0();
        zr5 zr5Var = pn6VarR0 instanceof zr5 ? (zr5) pn6VarR0 : null;
        if (zr5Var != null) {
            return zr5Var;
        }
        lw.i("This is should be simple type: ", s43Var);
        return null;
    }

    public static final hj2 b() {
        hj2 hj2Var = a;
        if (hj2Var != null) {
            return hj2Var;
        }
        gj2 gj2Var = new gj2("Outlined.Bookmark", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = dq6.a;
        lw5 lw5Var = new lw5(ps0.b);
        zv zvVar = new zv((byte) 2);
        zvVar.i(17.0f, 3.0f);
        zvVar.e(7.0f);
        zvVar.d(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        zvVar.m(16.0f);
        zvVar.h(7.0f, -3.0f);
        zvVar.h(7.0f, 3.0f);
        zvVar.l(5.0f);
        zvVar.d(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        zvVar.b();
        gj2.a(gj2Var, zvVar.a, lw5Var);
        hj2 hj2VarB = gj2Var.b();
        a = hj2VarB;
        return hj2VarB;
    }

    public static final zr5 c(zr5 zr5Var, List list, ui6 ui6Var) {
        zr5Var.getClass();
        list.getClass();
        ui6Var.getClass();
        if (list.isEmpty() && ui6Var == zr5Var.n0()) {
            return zr5Var;
        }
        if (list.isEmpty()) {
            return zr5Var.u0(ui6Var);
        }
        if (!(zr5Var instanceof tu1)) {
            return yo8.c(ui6Var, zr5Var.o0(), list, zr5Var.p0());
        }
        tu1 tu1Var = (tu1) zr5Var;
        zi6 zi6Var = tu1Var.l;
        ru1 ru1Var = tu1Var.m;
        vu1 vu1Var = tu1Var.n;
        boolean z = tu1Var.p;
        String[] strArr = tu1Var.q;
        return new tu1(zi6Var, ru1Var, vu1Var, list, z, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static s43 d(s43 s43Var, List list, wn wnVar, int i) {
        if ((i & 2) != 0) {
            wnVar = s43Var.getAnnotations();
        }
        s43Var.getClass();
        if ((list.isEmpty() || list == s43Var.m0()) && wnVar == s43Var.getAnnotations()) {
            return s43Var;
        }
        ui6 ui6VarN0 = s43Var.n0();
        if ((wnVar instanceof dz1) && ((dz1) wnVar).isEmpty()) {
            wnVar = pm8.m;
        }
        ui6 ui6VarA = d98.a(ui6VarN0, wnVar);
        pn6 pn6VarR0 = s43Var.r0();
        if (pn6VarR0 instanceof k02) {
            k02 k02Var = (k02) pn6VarR0;
            return yo8.a(c(k02Var.l, list, ui6VarA), c(k02Var.m, list, ui6VarA));
        }
        if (pn6VarR0 instanceof zr5) {
            return c((zr5) pn6VarR0, list, ui6VarA);
        }
        bv1.p();
        return null;
    }

    public static /* synthetic */ zr5 e(zr5 zr5Var, List list, ui6 ui6Var, int i) {
        if ((i & 1) != 0) {
            list = zr5Var.m0();
        }
        if ((i & 2) != 0) {
            ui6Var = zr5Var.n0();
        }
        return c(zr5Var, list, ui6Var);
    }
}
