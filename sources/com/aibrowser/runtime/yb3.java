package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class yb3 implements oa3 {
    public final /* synthetic */ d83 a;

    public yb3(d83 d83Var) {
        this.a = d83Var;
    }

    @Override // com.aibrowser.runtime.oa3
    public final int a() {
        d83 d83Var = this.a;
        return (int) (d83Var.g().r == c74.k ? d83Var.g().i() & 4294967295L : d83Var.g().i() >> 32);
    }

    @Override // com.aibrowser.runtime.oa3
    public final float b() {
        d83 d83Var = this.a;
        return (((ei4) d83Var.d.b).g() * 500) + ((ei4) d83Var.d.c).g();
    }

    @Override // com.aibrowser.runtime.oa3
    public final int c() {
        d83 d83Var = this.a;
        return (-d83Var.g().o) + d83Var.g().s;
    }

    @Override // com.aibrowser.runtime.oa3
    public final float d() {
        d83 d83Var = this.a;
        int iG = ((ei4) d83Var.d.b).g();
        int iG2 = ((ei4) d83Var.d.c).g();
        return d83Var.c() ? (iG * 500) + iG2 + 100.0f : (iG * 500) + iG2;
    }

    @Override // com.aibrowser.runtime.oa3
    public final fs0 e() {
        return new fs0(-1, -1);
    }

    @Override // com.aibrowser.runtime.oa3
    public final Object f(int i, ua3 ua3Var) {
        gm2 gm2Var = d83.w;
        d83 d83Var = this.a;
        d83Var.getClass();
        Object objE = d83Var.e(qu3.k, new c83(d83Var, i, null, (byte) 0), ua3Var);
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (objE != e31Var) {
            objE = nm6Var;
        }
        return objE == e31Var ? objE : nm6Var;
    }
}
