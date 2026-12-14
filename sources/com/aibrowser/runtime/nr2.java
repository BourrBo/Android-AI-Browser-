package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class nr2 implements ax1 {
    @Override // com.aibrowser.runtime.ax1
    public final int a() {
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0040  */
    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aibrowser.runtime.ax1
    public final int b(ak0 ak0Var, ak0 ak0Var2, uq3 uq3Var) {
        boolean z;
        e92 e92Var;
        ak0Var.getClass();
        ak0Var2.getClass();
        if ((ak0Var instanceof ck0) && (ak0Var2 instanceof e92) && !y23.A(ak0Var2)) {
            int i = se0.l;
            e92 e92Var2 = (e92) ak0Var2;
            g91 g91Var = (g91) e92Var2;
            cv3 name = g91Var.getName();
            name.getClass();
            if (ix5.e.contains(name)) {
                ck0 ck0VarE = hw7.e((ck0) ak0Var);
                z = ak0Var instanceof e92;
                if (z) {
                    e92Var = (e92) ak0Var;
                } else {
                    e92Var = null;
                }
                if (e92Var == null) {
                    if (uq3Var instanceof m83) {
                        if (zl8.a(ak0Var, ak0Var2)) {
                            return 3;
                        }
                    } else if (zl8.a(ak0Var, ak0Var2)) {
                        return 3;
                    }
                } else if (uq3Var instanceof m83) {
                    if (zl8.a(ak0Var, ak0Var2)) {
                        return 3;
                    }
                } else if (zl8.a(ak0Var, ak0Var2)) {
                    return 3;
                }
            } else {
                ArrayList arrayList = ix5.a;
                cv3 name2 = g91Var.getName();
                name2.getClass();
                if (ix5.j.contains(name2)) {
                    ck0 ck0VarE2 = hw7.e((ck0) ak0Var);
                    z = ak0Var instanceof e92;
                    if (z) {
                        e92Var = (e92) ak0Var;
                    } else {
                        e92Var = null;
                    }
                    if ((e92Var == null && e92Var2.d0() == e92Var.d0()) || (ck0VarE2 != null && e92Var2.d0())) {
                        if ((uq3Var instanceof m83) || e92Var2.O() != null || ck0VarE2 == null || hw7.f(uq3Var, ck0VarE2)) {
                            if (zl8.a(ak0Var, ak0Var2)) {
                                return 3;
                            }
                        } else if ((ck0VarE2 instanceof e92) && z && se0.a((e92) ck0VarE2) != null) {
                            String strA = tq8.a(e92Var2, 2);
                            e92 e92VarS0 = ((e92) ak0Var).s0();
                            e92VarS0.getClass();
                            if (strA.equals(tq8.a(e92VarS0, 2))) {
                                if (zl8.a(ak0Var, ak0Var2)) {
                                    return 3;
                                }
                            }
                        }
                    }
                } else if (zl8.a(ak0Var, ak0Var2)) {
                    return 3;
                }
            }
        } else if (zl8.a(ak0Var, ak0Var2)) {
            return 3;
        }
        return 2;
    }
}
