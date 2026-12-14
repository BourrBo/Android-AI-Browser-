package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yx0 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ p82 l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ yx0(Object obj, Object obj2, p82 p82Var, int i, byte b) {
        this.k = b;
        this.m = obj;
        this.n = obj2;
        this.l = p82Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        p82 p82Var = this.l;
        Object obj3 = this.n;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                ay0.a((q84) obj4, (es3) obj3, (mv0) p82Var, (z92) obj, hw2.z(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                pj6.J((lq3) obj4, (y96) obj3, (mv0) p82Var, (z92) obj, hw2.z(385));
                break;
            default:
                ((Integer) obj2).getClass();
                et2.g((av5) obj4, (lq3) obj3, p82Var, (z92) obj, hw2.z(1));
                break;
        }
        return nm6Var;
    }
}
