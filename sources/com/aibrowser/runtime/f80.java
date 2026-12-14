package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class f80 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ f80(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        long j;
        switch (this.k) {
            case 0:
                ((kl0) this.l).cancel();
                return nm6.a;
            case 1:
                pv5 pv5Var = (pv5) obj;
                synchronized (sv5.c) {
                    j = sv5.e;
                    sv5.e = 1 + j;
                }
                return new lz4(j, pv5Var, (k82) this.l);
            default:
                Throwable th = (Throwable) obj;
                d36 d36Var = (d36) this.l;
                jl0 jl0Var = d36Var.m;
                if (jl0Var != null) {
                    jl0Var.q(th);
                }
                d36Var.m = null;
                return nm6.a;
        }
    }
}
