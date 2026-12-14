package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nm3 implements z72 {
    public final pm3 k;
    public final boolean l;
    public final gw4 m;

    public nm3(pm3 pm3Var, boolean z, gw4 gw4Var) {
        this.k = pm3Var;
        this.l = z;
        this.m = gw4Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        List listJ1;
        pm3 pm3Var = this.k;
        xf1 xf1Var = pm3Var.a;
        ix4 ix4VarA = pm3Var.a(xf1Var.c);
        if (ix4VarA != null) {
            wf1 wf1Var = xf1Var.a;
            boolean z = this.l;
            gw4 gw4Var = this.m;
            listJ1 = z ? is0.j1(wf1Var.e.e(ix4VarA, gw4Var)) : is0.j1(wf1Var.e.n(ix4VarA, gw4Var));
        } else {
            listJ1 = null;
        }
        return listJ1 == null ? lq1.k : listJ1;
    }
}
