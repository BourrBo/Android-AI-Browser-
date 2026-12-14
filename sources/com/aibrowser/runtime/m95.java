package com.aibrowser.runtime;

import java.time.Clock;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class m95 extends x26 implements k82 {
    public byte k;
    public final /* synthetic */ lc l;
    public final /* synthetic */ String m;
    public final /* synthetic */ boolean n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m95(lc lcVar, String str, boolean z, g11 g11Var) {
        super(1, g11Var);
        this.l = lcVar;
        this.m = str;
        this.n = z;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        return ((m95) create((g11) obj)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(g11 g11Var) {
        return new m95(this.l, this.m, this.n, g11Var);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        Object objC;
        lc lcVar = this.l;
        e46 e46Var = (e46) lcVar.l;
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        e31 e31Var = e31.k;
        if (b == 0) {
            et2.M(obj);
            this.k = (byte) 1;
            objC = e46Var.c(this.m, this);
            if (objC != e31Var) {
            }
            return e31Var;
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
        objC = obj;
        f46 f46Var = (f46) objC;
        if (f46Var != null) {
            f46 f46VarA = f46.a(f46Var, null, null, null, this.n, ((Clock) lcVar.o).millis(), 223);
            this.k = (byte) 2;
            if (e46Var.d(f46VarA, this) == e31Var) {
                return e31Var;
            }
        }
        return nm6Var;
    }
}
