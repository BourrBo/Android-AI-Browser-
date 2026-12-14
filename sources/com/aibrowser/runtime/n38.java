package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n38 {
    public static final aq0 a(String str) {
        c62 c62Var = xx5.a;
        return new aq0(xx5.h, cv3.e(str));
    }

    public static final aq0 b(String str) {
        c62 c62Var = xx5.a;
        return new aq0(xx5.a, cv3.e(str));
    }

    public static final aq0 c(String str) {
        c62 c62Var = xx5.a;
        return new aq0(xx5.c, cv3.e(str));
    }

    public static final wm3 d(gw4 gw4Var, ev3 ev3Var, ri1 ri1Var, boolean z, boolean z2, boolean z3) {
        ev3Var.getClass();
        pa2 pa2Var = tx2.d;
        pa2Var.getClass();
        nx2 nx2Var = (nx2) fm7.a(gw4Var, pa2Var);
        if (nx2Var != null) {
            if (z) {
                nw1 nw1Var = ux2.a;
                tw2 tw2VarB = ux2.b(gw4Var, ev3Var, ri1Var, z3);
                if (tw2VarB != null) {
                    return rq8.a(tw2VarB);
                }
            } else if (z2 && (nx2Var.l & 2) == 2) {
                lx2 lx2Var = nx2Var.n;
                lx2Var.getClass();
                return new wm3(ev3Var.getString(lx2Var.m).concat(ev3Var.getString(lx2Var.n)));
            }
        }
        return null;
    }

    public static final void f(LinkedHashMap linkedHashMap) {
        Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
        int iT = il3.T(js0.p0(setEntrySet, 10));
        if (iT < 16) {
            iT = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iT);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap2.put(entry.getValue(), entry.getKey());
        }
    }

    public static final aq0 g(cv3 cv3Var) {
        c62 c62Var = xx5.a;
        aq0 aq0Var = xx5.l;
        return new aq0(aq0Var.a, cv3.e(cv3Var.c().concat(aq0Var.f().c())));
    }

    public static final aq0 h(String str) {
        c62 c62Var = xx5.a;
        return new aq0(xx5.b, cv3.e(str));
    }

    public static final aq0 i(aq0 aq0Var) {
        c62 c62Var = xx5.a;
        return new aq0(xx5.a, cv3.e("U".concat(aq0Var.f().c())));
    }
}
