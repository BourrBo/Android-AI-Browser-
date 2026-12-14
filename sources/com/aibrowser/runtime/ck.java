package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ck extends x26 implements o82 {
    public byte k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ dk m;
    public final /* synthetic */ long n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ck(boolean z, dk dkVar, long j, g11 g11Var) {
        super(2, g11Var);
        this.l = z;
        this.m = dkVar;
        this.n = j;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new ck(this.l, this.m, this.n, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((ck) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        if (b == 0) {
            et2.M(obj);
            xx3 xx3Var = this.m.k;
            e31 e31Var = e31.k;
            if (this.l) {
                this.k = (byte) 2;
                Object objA = xx3Var.a(this.n, 0L, this);
                if (objA != e31Var) {
                    obj = objA;
                    long j = ((sq6) obj).a;
                }
            } else {
                this.k = (byte) 1;
                Object objA2 = xx3Var.a(0L, this.n, this);
                if (objA2 != e31Var) {
                    obj = objA2;
                    long j2 = ((sq6) obj).a;
                }
            }
            return e31Var;
        }
        if (b == 1) {
            et2.M(obj);
            long j3 = ((sq6) obj).a;
        } else {
            if (b != 2) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
            long j4 = ((sq6) obj).a;
        }
        return nm6.a;
    }
}
