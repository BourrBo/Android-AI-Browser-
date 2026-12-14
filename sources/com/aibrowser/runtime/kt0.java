package com.aibrowser.runtime;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kt0 extends x26 implements o82 {
    public boolean k;
    public final /* synthetic */ e12[] l;
    public final /* synthetic */ int m;
    public final /* synthetic */ AtomicInteger n;
    public final /* synthetic */ rd0 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt0(e12[] e12VarArr, int i, AtomicInteger atomicInteger, rd0 rd0Var, g11 g11Var) {
        super(2, g11Var);
        this.l = e12VarArr;
        this.m = i;
        this.n = atomicInteger;
        this.o = rd0Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new kt0(this.l, this.m, this.n, this.o, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((kt0) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        boolean z = this.k;
        AtomicInteger atomicInteger = this.n;
        rd0 rd0Var = this.o;
        try {
            if (!z) {
                et2.M(obj);
                e12[] e12VarArr = this.l;
                int i = this.m;
                e12 e12Var = e12VarArr[i];
                jt0 jt0Var = new jt0(rd0Var, i);
                this.k = true;
                Object objF0 = e12Var.f0(jt0Var, this);
                e31 e31Var = e31.k;
                if (objF0 == e31Var) {
                    return e31Var;
                }
            } else {
                if (!z) {
                    lw.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                et2.M(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                rd0Var.d(null);
            }
            return nm6.a;
        } catch (Throwable th) {
            if (atomicInteger.decrementAndGet() == 0) {
                rd0Var.d(null);
            }
            throw th;
        }
    }
}
