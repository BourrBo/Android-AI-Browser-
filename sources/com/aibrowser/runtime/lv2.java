package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lv2 extends jv2 {
    public final yu2 j;
    public final List k;
    public final int l;
    public int m;

    public lv2(nt2 nt2Var, yu2 yu2Var) {
        super(nt2Var, yu2Var, (String) null, 12);
        this.j = yu2Var;
        List listJ1 = is0.j1(yu2Var.k.keySet());
        this.k = listJ1;
        this.l = listJ1.size() * 2;
        this.m = -1;
    }

    @Override // com.aibrowser.runtime.jv2, com.aibrowser.runtime.u0
    public final eu2 F(String str) {
        str.getClass();
        return this.m % 2 == 0 ? gu2.a(str) : (eu2) il3.S(str, this.j);
    }

    @Override // com.aibrowser.runtime.jv2, com.aibrowser.runtime.u0
    public final String R(nn5 nn5Var, int i) {
        nn5Var.getClass();
        return (String) this.k.get(i / 2);
    }

    @Override // com.aibrowser.runtime.jv2, com.aibrowser.runtime.u0
    public final eu2 T() {
        return this.j;
    }

    @Override // com.aibrowser.runtime.jv2
    /* JADX INFO: renamed from: Y */
    public final yu2 T() {
        return this.j;
    }

    @Override // com.aibrowser.runtime.jv2, com.aibrowser.runtime.kx0
    public final int l(nn5 nn5Var) {
        nn5Var.getClass();
        int i = this.m;
        if (i >= this.l - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.m = i2;
        return i2;
    }

    @Override // com.aibrowser.runtime.jv2, com.aibrowser.runtime.u0, com.aibrowser.runtime.kx0
    public final void r(nn5 nn5Var) {
        nn5Var.getClass();
    }
}
