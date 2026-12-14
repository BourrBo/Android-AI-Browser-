package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kv2 extends u0 {
    public final pt2 f;
    public final int g;
    public int h;

    public kv2(nt2 nt2Var, pt2 pt2Var) {
        super(nt2Var, null);
        this.f = pt2Var;
        this.g = pt2Var.k.size();
        this.h = -1;
    }

    @Override // com.aibrowser.runtime.u0
    public final eu2 F(String str) {
        str.getClass();
        return (eu2) this.f.k.get(Integer.parseInt(str));
    }

    @Override // com.aibrowser.runtime.u0
    public final String R(nn5 nn5Var, int i) {
        nn5Var.getClass();
        return String.valueOf(i);
    }

    @Override // com.aibrowser.runtime.u0
    public final eu2 T() {
        return this.f;
    }

    @Override // com.aibrowser.runtime.kx0
    public final int l(nn5 nn5Var) {
        nn5Var.getClass();
        int i = this.h;
        if (i >= this.g - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.h = i2;
        return i2;
    }
}
