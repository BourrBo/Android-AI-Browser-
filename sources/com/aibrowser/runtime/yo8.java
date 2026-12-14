package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class yo8 {
    public static final pn6 a(zr5 zr5Var, zr5 zr5Var2) {
        zr5Var.getClass();
        zr5Var2.getClass();
        return zr5Var.equals(zr5Var2) ? zr5Var : new m02(zr5Var, zr5Var2);
    }

    public static final zr5 b(ui6 ui6Var, uq3 uq3Var, List list) {
        ui6Var.getClass();
        uq3Var.getClass();
        list.getClass();
        zi6 zi6VarM = uq3Var.m();
        zi6VarM.getClass();
        return c(ui6Var, zi6VarM, list, false);
    }

    public static zr5 c(ui6 ui6Var, zi6 zi6Var, List list, boolean z) {
        um3 um3VarA;
        uq3 uq3Var;
        um3 um3VarM0;
        um3 um3Var;
        um3 um3VarS0;
        ui6Var.getClass();
        zi6Var.getClass();
        list.getClass();
        if (ui6Var.isEmpty() && list.isEmpty() && !z && zi6Var.A() != null) {
            pq0 pq0VarA = zi6Var.A();
            pq0VarA.getClass();
            zr5 zr5VarZ = pq0VarA.Z();
            zr5VarZ.getClass();
            return zr5VarZ;
        }
        pq0 pq0VarA2 = zi6Var.A();
        if (pq0VarA2 instanceof tj6) {
            um3VarA = ((tj6) pq0VarA2).Z().J();
        } else {
            if (pq0VarA2 instanceof uq3) {
                int i = tf1.a;
                xq3 xq3VarC = rf1.c(pq0VarA2);
                xq3VarC.getClass();
                tf1.h(xq3VarC);
                boolean zIsEmpty = list.isEmpty();
                x43 x43Var = x43.a;
                if (zIsEmpty) {
                    uq3 uq3Var2 = (uq3) pq0VarA2;
                    uq3Var = uq3Var2 instanceof uq3 ? uq3Var2 : null;
                    if (uq3Var == null || (um3VarS0 = uq3Var.s0(x43Var)) == null) {
                        um3VarA = uq3Var2.r0();
                        um3VarA.getClass();
                    } else {
                        um3Var = um3VarS0;
                    }
                } else {
                    uq3 uq3Var3 = (uq3) pq0VarA2;
                    ek6 ek6VarA = bj6.b.a(zi6Var, list);
                    uq3Var = uq3Var3 instanceof uq3 ? uq3Var3 : null;
                    if (uq3Var == null || (um3VarM0 = uq3Var.m0(ek6VarA, x43Var)) == null) {
                        um3VarA = uq3Var3.k0(ek6VarA);
                        um3VarA.getClass();
                    } else {
                        um3Var = um3VarM0;
                    }
                }
                return e(ui6Var, zi6Var, list, z, um3Var, new v43(ui6Var, zi6Var, list, z));
            }
            if (pq0VarA2 instanceof vg1) {
                String str = ((vg1) pq0VarA2).getName().k;
                str.getClass();
                um3VarA = xu1.a(su1.SCOPE_FOR_ABBREVIATION_TYPE, true, str);
            } else {
                if (!(zi6Var instanceof gp2)) {
                    throw new IllegalStateException("Unsupported classifier: " + pq0VarA2 + " for constructor: " + zi6Var);
                }
                um3VarA = j98.a("member scope for intersection type", ((gp2) zi6Var).l);
            }
        }
        um3Var = um3VarA;
        return e(ui6Var, zi6Var, list, z, um3Var, new v43(ui6Var, zi6Var, list, z));
    }

    public static final zr5 d(um3 um3Var, ui6 ui6Var, zi6 zi6Var, List list, boolean z) {
        ui6Var.getClass();
        zi6Var.getClass();
        list.getClass();
        um3Var.getClass();
        as5 as5Var = new as5(zi6Var, list, z, um3Var, new v43(um3Var, ui6Var, zi6Var, list, z));
        return ui6Var.isEmpty() ? as5Var : new cs5(as5Var, ui6Var);
    }

    public static final zr5 e(ui6 ui6Var, zi6 zi6Var, List list, boolean z, um3 um3Var, k82 k82Var) {
        ui6Var.getClass();
        zi6Var.getClass();
        list.getClass();
        um3Var.getClass();
        as5 as5Var = new as5(zi6Var, list, z, um3Var, k82Var);
        return ui6Var.isEmpty() ? as5Var : new cs5(as5Var, ui6Var);
    }
}
