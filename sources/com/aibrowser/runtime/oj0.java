package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class oj0 extends x26 implements p82 {
    public final /* synthetic */ byte k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oj0(int i, g11 g11Var, byte b) {
        super(i, g11Var);
        this.k = b;
    }

    @Override // com.aibrowser.runtime.p82
    public final Object f(Object obj, Object obj2, Object obj3) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                new oj0(3, (g11) obj3, (byte) 0).invokeSuspend(nm6Var);
                break;
            case 1:
                long j = ((c34) obj2).a;
                new oj0(3, (g11) obj3, (byte) 1).invokeSuspend(nm6Var);
                break;
            case 2:
                ((Number) obj2).floatValue();
                new oj0(3, (g11) obj3, (byte) 2).invokeSuspend(nm6Var);
                break;
            default:
                long j2 = ((c34) obj2).a;
                new oj0(3, (g11) obj3, (byte) 3).invokeSuspend(nm6Var);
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
                break;
            case 1:
                et2.M(obj);
                break;
            case 2:
                et2.M(obj);
                break;
            default:
                et2.M(obj);
                break;
        }
        return nm6Var;
    }
}
