package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kp3 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ jl0 l;

    public /* synthetic */ kp3(jl0 jl0Var, byte b) {
        this.k = b;
        this.l = jl0Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        jl0 jl0Var = this.l;
        switch (b) {
            case 0:
                a66 a66Var = (a66) obj;
                if (jl0Var.s() instanceof j04) {
                    String str = a66Var.a;
                    str.getClass();
                    jl0Var.resumeWith(j06.K0(str).toString());
                }
                break;
            default:
                jl0Var.resumeWith(nm6Var);
                break;
        }
        return nm6Var;
    }
}
