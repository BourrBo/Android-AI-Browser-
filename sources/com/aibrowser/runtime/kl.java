package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kl extends a53 implements k82 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kl(Object obj, Object obj2, Object obj3, byte b) {
        super(1);
        this.l = b;
        this.m = obj;
        this.n = obj2;
        this.o = obj3;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.l;
        Object obj2 = this.m;
        Object obj3 = this.o;
        Object obj4 = this.n;
        switch (b) {
            case 0:
                return new jl((cw5) obj2, obj4, (xl) obj3, (byte) 0);
            default:
                int iOrdinal = ((xs1) obj).ordinal();
                float f = 1.0f;
                if (iOrdinal == 0) {
                    ed5 ed5Var = ((pt1) obj2).a.d;
                    if (ed5Var != null) {
                        f = ed5Var.a;
                    }
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        bv1.p();
                        return null;
                    }
                    ed5 ed5Var2 = ((gw1) obj4).a.d;
                    f = ed5Var2 != null ? ed5Var2.a : ((nq5) obj3).g;
                }
                return Float.valueOf(f);
        }
    }
}
