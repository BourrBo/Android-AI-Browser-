package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vl extends a53 implements k82 {
    public final /* synthetic */ byte l;
    public final /* synthetic */ wl m;
    public final /* synthetic */ long n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vl(wl wlVar, long j, byte b) {
        super(1);
        this.l = b;
        this.m = wlVar;
        this.n = j;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        mz1 mz1Var;
        byte b = this.l;
        long j = 0;
        long j2 = this.n;
        wl wlVar = this.m;
        switch (b) {
            case 0:
                kg6 kg6Var = (kg6) obj;
                if (!qp2.o(kg6Var.a(), wlVar.A.a())) {
                    uy5 uy5Var = (uy5) wlVar.A.d.g(kg6Var.a());
                    j2 = uy5Var != null ? ((eo2) uy5Var.getValue()).a : 0L;
                } else if (!eo2.a(wlVar.H, -9223372034707292160L)) {
                    j2 = wlVar.H;
                }
                uy5 uy5Var2 = (uy5) wlVar.A.d.g(kg6Var.c());
                j = uy5Var2 != null ? ((eo2) uy5Var2.getValue()).a : 0L;
                tt5 tt5Var = (tt5) wlVar.z.getValue();
                return (tt5Var == null || (mz1Var = (mz1) ((ut5) tt5Var).a.invoke(new eo2(j2), new eo2(j))) == null) ? b91.R(0.0f, 400.0f, null, 5) : mz1Var;
            default:
                if (qp2.o(obj, wlVar.A.a())) {
                    j = eo2.a(wlVar.H, -9223372034707292160L) ? j2 : wlVar.H;
                } else {
                    uy5 uy5Var3 = (uy5) wlVar.A.d.g(obj);
                    if (uy5Var3 != null) {
                        j = ((eo2) uy5Var3.getValue()).a;
                    }
                }
                return new eo2(j);
        }
    }
}
