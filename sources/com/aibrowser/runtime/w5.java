package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w5 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ mv0 l;
    public final /* synthetic */ byte m;
    public final /* synthetic */ Object n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ w5(Object obj, mv0 mv0Var, int i, byte b) {
        this.k = b;
        this.n = obj;
        this.l = mv0Var;
        this.m = i;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        byte b2 = this.m;
        mv0 mv0Var = this.l;
        Object obj3 = this.n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                qp2.a((lq3) obj3, mv0Var, (z92) obj, hw2.z(b2 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                mb6.a((jc6) obj3, mv0Var, (z92) obj, hw2.z(b2 | 1));
                break;
        }
        return nm6Var;
    }
}
