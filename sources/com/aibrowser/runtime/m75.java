package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m75 extends x26 implements k82 {
    public byte k;
    public final /* synthetic */ oz5 l;
    public final /* synthetic */ String m;
    public final /* synthetic */ y7 n;
    public final /* synthetic */ String o;
    public final /* synthetic */ long p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m75(oz5 oz5Var, String str, y7 y7Var, String str2, long j, g11 g11Var) {
        super(1, g11Var);
        this.l = oz5Var;
        this.m = str;
        this.n = y7Var;
        this.o = str2;
        this.p = j;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((m75) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new m75(this.l, this.m, this.n, this.o, this.p, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        h9 h9Var = (h9) this.l.m;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (b == 0) {
            et2.M(obj);
            k9 k9Var = new k9(this.p, this.m, this.n.name(), this.o);
            this.k = (byte) 1;
            Object objC = le8.c(this, new v(h9Var, k9Var, (byte) 5), h9Var.a, false, true);
            if (objC != e31Var) {
                objC = nm6Var;
            }
            if (objC != e31Var) {
            }
        }
        if (b != 1) {
            if (b == 2) {
                et2.M(obj);
                return nm6Var;
            }
            lw.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        et2.M(obj);
        this.k = (byte) 2;
        Object objC2 = le8.c(this, new f9((byte) 0, this.p, this.m), h9Var.a, false, true);
        if (objC2 != e31Var) {
            objC2 = nm6Var;
        }
        return objC2 == e31Var ? e31Var : nm6Var;
    }
}
