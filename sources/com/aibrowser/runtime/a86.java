package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class a86 extends x26 implements o82 {
    public byte k;
    public final /* synthetic */ n03 l;
    public final /* synthetic */ d86 m;
    public final /* synthetic */ boolean n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a86(n03 n03Var, d86 d86Var, boolean z, g11 g11Var) {
        super(2, g11Var);
        this.l = n03Var;
        this.m = d86Var;
        this.n = z;
    }

    @Override // com.aibrowser.runtime.s10
    public final g11 create(Object obj, g11 g11Var) {
        return new a86(this.l, this.m, this.n, g11Var);
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        return ((a86) create((d31) obj, (g11) obj2)).invokeSuspend(nm6.a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x004d A[RETURN] */
    @Override // com.aibrowser.runtime.s10
    public final Object invokeSuspend(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        if (b == 0) {
            et2.M(obj);
            int iOrdinal = this.l.ordinal();
            d86 d86Var = this.m;
            e31 e31Var = e31.k;
            switch (iOrdinal) {
                case 17:
                    ra6 ra6Var = d86Var.C;
                    this.k = (byte) 1;
                    ra6Var.c(false, this);
                    if (nm6Var == e31Var) {
                        return e31Var;
                    }
                    break;
                case 18:
                    ra6 ra6Var2 = d86Var.C;
                    this.k = (byte) 3;
                    if (ra6Var2.u(this.n, this) == e31Var) {
                        return e31Var;
                    }
                    break;
                case 19:
                    ra6 ra6Var3 = d86Var.C;
                    this.k = (byte) 2;
                    ra6Var3.d(this);
                    if (nm6Var == e31Var) {
                        return e31Var;
                    }
                    break;
            }
        } else {
            if (b != 1 && b != 2 && b != 3) {
                lw.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            et2.M(obj);
        }
        return nm6Var;
    }
}
