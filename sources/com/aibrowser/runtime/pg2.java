package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pg2 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ i15 l;

    public /* synthetic */ pg2(i15 i15Var, byte b) {
        this.k = b;
        this.l = i15Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        i15 i15Var = this.l;
        switch (b) {
            case 0:
                if (!((qg2) obj).A) {
                    return ch6.k;
                }
                i15Var.k = false;
                return ch6.m;
            default:
                if (((jk5) obj).f.a.a.l.length() > 0) {
                    i15Var.k = false;
                }
                return nm6.a;
        }
    }
}
