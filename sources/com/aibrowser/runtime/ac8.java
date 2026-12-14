package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ac8 {
    public static final zj6 a(zj6 zj6Var, tj6 tj6Var) {
        if (tj6Var == null || zj6Var.a() == yp6.m) {
            return zj6Var;
        }
        if (tj6Var.D() != zj6Var.a()) {
            bm0 bm0Var = new bm0(zj6Var);
            ui6.l.getClass();
            return new jy5(new yl0(zj6Var, bm0Var, false, ui6.m));
        }
        if (!zj6Var.c()) {
            return new jy5(zj6Var.b());
        }
        uh3 uh3Var = ci3.e;
        uh3Var.getClass();
        return new jy5(new ic3(uh3Var, new d2(zj6Var, (byte) 5)));
    }

    public static final int b(int i, uq uqVar) {
        int iU;
        int iU2;
        if (uqVar.o(uqVar.u(i))) {
            uqVar.c(i);
            iU = i;
            while (iU != -1 && (uqVar.s(iU) || !uqVar.o(iU))) {
                iU = uqVar.u(iU);
            }
        } else {
            uqVar.c(i);
            if (uqVar.n(i)) {
                if (!uqVar.p(i) || uqVar.r(i)) {
                    iU2 = uqVar.u(i);
                    iU = iU2;
                } else {
                    iU = i;
                }
            } else if (uqVar.r(i)) {
                iU2 = uqVar.u(i);
                iU = iU2;
            } else {
                iU = -1;
            }
        }
        return iU == -1 ? i : iU;
    }

    public static final int c(int i, uq uqVar) {
        int iW;
        int iW2;
        if (uqVar.s(uqVar.w(i))) {
            uqVar.c(i);
            iW = i;
            while (iW != -1 && (!uqVar.s(iW) || uqVar.o(iW))) {
                iW = uqVar.w(iW);
            }
        } else {
            uqVar.c(i);
            if (uqVar.r(i)) {
                if (!uqVar.p(i) || uqVar.n(i)) {
                    iW2 = uqVar.w(i);
                    iW = iW2;
                } else {
                    iW = i;
                }
            } else if (uqVar.n(i)) {
                iW2 = uqVar.w(i);
                iW = iW2;
            } else {
                iW = -1;
            }
        }
        return iW == -1 ? i : iW;
    }

    public static ek6 d(ek6 ek6Var) {
        if (!(ek6Var instanceof ik2)) {
            return new cm0(ek6Var, (byte) 0);
        }
        ik2 ik2Var = (ik2) ek6Var;
        tj6[] tj6VarArr = ik2Var.b;
        ArrayList<gh4> arrayListG1 = ix.g1(ik2Var.c, tj6VarArr);
        ArrayList arrayList = new ArrayList(js0.p0(arrayListG1, 10));
        for (gh4 gh4Var : arrayListG1) {
            arrayList.add(a((zj6) gh4Var.k, (tj6) gh4Var.l));
        }
        return new ik2(tj6VarArr, (zj6[]) arrayList.toArray(new zj6[0]), true);
    }
}
