package com.aibrowser.runtime;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rh1 extends dr1 {
    public final vh0 m;
    public final dr1 n;
    public final HashMap o;

    public rh1(vh0 vh0Var, boolean z, dr1 dr1Var) {
        this.o = new HashMap();
        this.m = vh0Var;
        ci0 ci0Var = ci0.O;
        dr1 dr1VarE = vh0Var.k.containsKey(ci0Var) ? dr1.e(vh0Var.j0(ci0Var)) : null;
        if (dr1VarE != null) {
            dr1Var = dr1VarE;
        } else if (z) {
            dr1Var = zx5.n;
        } else if (dr1Var == null) {
            lw.n("Symbolic fonts must have a built-in encoding");
            throw null;
        }
        this.n = dr1Var;
        this.k.putAll(dr1Var.k);
        this.l.putAll(dr1Var.l);
        g();
    }

    @Override // com.aibrowser.runtime.hi0
    public final th0 G() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.dr1
    public final String d() {
        dr1 dr1Var = this.n;
        return dr1Var == null ? "differences" : dr1Var.d().concat(" with differences");
    }

    public final void g() {
        Integer num;
        th0 th0VarL0 = this.m.l0(ci0.l1);
        if (th0VarL0 instanceof rh0) {
            rh0 rh0Var = (rh0) th0VarL0;
            int iH0 = -1;
            for (int i = 0; i < rh0Var.k.size(); i++) {
                th0 th0VarJ0 = rh0Var.j0(i);
                if (th0VarJ0 instanceof ei0) {
                    iH0 = ((ei0) th0VarJ0).h0();
                } else if (th0VarJ0 instanceof ci0) {
                    String str = ((ci0) th0VarJ0).k;
                    Integer numValueOf = Integer.valueOf(iH0);
                    HashMap map = this.k;
                    String str2 = (String) map.get(numValueOf);
                    HashMap map2 = this.l;
                    if (str2 != null && (num = (Integer) map2.get(str2)) != null && num.intValue() == iH0) {
                        map2.remove(str2);
                    }
                    map2.put(str, Integer.valueOf(iH0));
                    map.put(Integer.valueOf(iH0), str);
                    this.o.put(Integer.valueOf(iH0), str);
                    iH0++;
                }
            }
        }
    }

    public rh1(vh0 vh0Var) {
        this.o = new HashMap();
        this.m = vh0Var;
        this.n = null;
        g();
    }
}
