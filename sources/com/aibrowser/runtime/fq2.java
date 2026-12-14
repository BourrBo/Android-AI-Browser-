package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fq2 extends x26 implements p82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fq2(byte b, g11 g11Var, Object obj) {
        super(3, g11Var);
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj4 = this.l;
        g11 g11Var = (g11) obj3;
        switch (b) {
            case 0:
                new fq2((byte) 0, g11Var, (gq2) obj4).invokeSuspend(nm6Var);
                break;
            default:
                new fq2((byte) 1, g11Var, (ss3) obj4).invokeSuspend(nm6Var);
                break;
        }
        return nm6Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                et2.M(obj);
                ((gq2) this.l).e.decrementAndGet();
                break;
            default:
                et2.M(obj);
                break;
        }
        return nm6Var;
    }
}
