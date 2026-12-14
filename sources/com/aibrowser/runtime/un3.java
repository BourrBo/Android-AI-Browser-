package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class un3 implements o82 {
    public final /* synthetic */ byte k = 0;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public un3(o82 o82Var, jn3 jn3Var, boolean z, mv0 mv0Var) {
        this.m = o82Var;
        this.n = jn3Var;
        this.l = z;
        this.o = mv0Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj3 = this.o;
        Object obj4 = this.n;
        Object obj5 = this.m;
        byte b2 = 2;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Number) obj2).intValue();
                jn3 jn3Var = (jn3) obj4;
                o82 o82Var = (o82) obj5;
                if (!z92Var.N(1 & iIntValue, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    boolean z = this.l;
                    if (o82Var != null) {
                        z92Var.W(-864613220);
                        b91.f(e01.a.a(new ps0(z ? jn3Var.b : jn3Var.e)), ds3.e0(1241781204, new ua(o82Var, b2), z92Var), z92Var, 56);
                        z92Var.p(false);
                    } else {
                        z92Var.W(-864293207);
                        z92Var.p(false);
                    }
                    b91.f(e01.a.a(new ps0(z ? jn3Var.a : jn3Var.d)), ds3.e0(-893579015, new wa(o82Var, (mv0) obj3, (byte) 2), z92Var), z92Var, 56);
                    z92Var.W(-863072055);
                    z92Var.p(false);
                }
                break;
            default:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!z92Var2.N(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    es3.p.i(this.l, false, (gt3) obj5, null, (m76) obj4, (bq5) obj3, 0.0f, 0.0f, z92Var2, 100663296, 200);
                }
                break;
        }
        return nm6Var;
    }

    public un3(boolean z, gt3 gt3Var, m76 m76Var, bq5 bq5Var) {
        this.l = z;
        this.m = gt3Var;
        this.n = m76Var;
        this.o = bq5Var;
    }
}
