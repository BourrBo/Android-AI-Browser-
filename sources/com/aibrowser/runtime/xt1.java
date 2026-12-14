package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xt1 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ yt1 l;

    public /* synthetic */ xt1(yt1 yt1Var, byte b) {
        this.k = b;
        this.l = yt1Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        ez3 ez3Var = ez3.p;
        yt1 yt1Var = this.l;
        switch (b) {
            case 0:
                cv3 cv3Var = (cv3) obj;
                if (cv3Var != null) {
                    return yt1Var.j(cv3Var, yt1Var.i().g(cv3Var, ez3Var));
                }
                yt1.h(8);
                throw null;
            default:
                cv3 cv3Var2 = (cv3) obj;
                if (cv3Var2 != null) {
                    return yt1Var.j(cv3Var2, yt1Var.i().e(cv3Var2, ez3Var));
                }
                yt1.h(4);
                throw null;
        }
    }
}
