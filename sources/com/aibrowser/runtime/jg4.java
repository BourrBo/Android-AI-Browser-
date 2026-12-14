package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jg4 extends x26 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jg4(byte b, g11 g11Var, Object obj) {
        super(1, g11Var);
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        g11 g11Var = (g11) obj;
        switch (b) {
            case 0:
                return ((jg4) create(g11Var)).invokeSuspend(nm6Var);
            default:
                ((jg4) create(g11Var)).invokeSuspend(nm6Var);
                return nm6Var;
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                return new jg4((byte) 0, g11Var, (z72) obj);
            default:
                return new jg4((byte) 1, g11Var, (r76) obj);
        }
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                et2.M(obj);
                return ((z72) obj2).a();
            default:
                et2.M(obj);
                ((r76) obj2).E.u.setValue(Boolean.FALSE);
                return nm6.a;
        }
    }
}
