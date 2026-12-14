package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u1 extends x26 implements o82 {
    public boolean k;
    public final /* synthetic */ af5 l;
    public final /* synthetic */ float m;
    public final /* synthetic */ float n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(af5 af5Var, float f, float f2, g11 g11Var) {
        super(2, g11Var);
        this.l = af5Var;
        this.m = f;
        this.n = f2;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new u1(this.l, this.m, this.n, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((u1) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        boolean z = this.k;
        if (!z) {
            et2.M(obj);
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.m)) << 32) | (((long) Float.floatToRawIntBits(this.n)) & 4294967295L);
            this.k = true;
            Object objB = ue5.b(this.l.b0, jFloatToRawIntBits, this);
            e31 e31Var = e31.k;
            if (objB == e31Var) {
                return e31Var;
            }
        } else {
            if (!z) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6.a;
    }
}
