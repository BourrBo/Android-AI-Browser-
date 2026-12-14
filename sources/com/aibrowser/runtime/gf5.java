package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class gf5 extends x26 implements o82 {
    public long k;
    public byte l;
    public /* synthetic */ long m;
    public final /* synthetic */ hf5 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf5(hf5 hf5Var, g11 g11Var) {
        super(2, g11Var);
        this.n = hf5Var;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        gf5 gf5Var = new gf5(this.n, g11Var);
        gf5Var.m = ((sq6) obj).a;
        return gf5Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        long j = ((sq6) obj).a;
        gf5 gf5Var = new gf5(this.n, (g11) obj2);
        gf5Var.m = j;
        return gf5Var.invokeSuspend(nm6.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) throws Throwable {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        byte b = this.l;
        hf5 hf5Var = this.n;
        e31 e31Var = e31.k;
        if (b == 0) {
            et2.M(obj);
            j = this.m;
            xx3 xx3Var = hf5Var.f;
            this.m = j;
            this.l = (byte) 1;
            obj = xx3Var.b(j, this);
            if (obj != e31Var) {
            }
            return e31Var;
        }
        if (b == 1) {
            j = this.m;
            et2.M(obj);
        } else {
            if (b == 2) {
                j2 = this.k;
                j = this.m;
                et2.M(obj);
                j3 = ((sq6) obj).a;
                xx3 xx3Var2 = hf5Var.f;
                long jF = sq6.f(j2, j3);
                this.m = j;
                this.k = j3;
                this.l = (byte) 3;
                obj = xx3Var2.a(jF, j3, this);
                if (obj != e31Var) {
                    j4 = j;
                    j5 = j3;
                }
                return e31Var;
            }
            if (b != 3) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j5 = this.k;
            j4 = this.m;
            et2.M(obj);
        }
        return new sq6(sq6.f(j4, sq6.f(j5, ((sq6) obj).a)));
        long jF2 = sq6.f(j, ((sq6) obj).a);
        this.m = j;
        this.k = jF2;
        this.l = (byte) 2;
        obj = hf5Var.a(jF2, this);
        if (obj != e31Var) {
            j2 = jF2;
            j3 = ((sq6) obj).a;
            xx3 xx3Var3 = hf5Var.f;
            long jF3 = sq6.f(j2, j3);
            this.m = j;
            this.k = j3;
            this.l = (byte) 3;
            obj = xx3Var3.a(jF3, j3, this);
            if (obj != e31Var) {
                j4 = j;
                j5 = j3;
                return new sq6(sq6.f(j4, sq6.f(j5, ((sq6) obj).a)));
            }
        }
        return e31Var;
    }
}
