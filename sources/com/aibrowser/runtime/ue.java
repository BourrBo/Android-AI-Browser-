package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ue implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ float l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ ue(rn6 rn6Var, float f, k82 k82Var) {
        this.k = (byte) 2;
        this.m = rn6Var;
        this.l = f;
        this.n = k82Var;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0090  */
    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        float fFloatValue = 0.0f;
        Object obj2 = this.n;
        float f = this.l;
        Object obj3 = this.m;
        switch (b) {
            case 0:
                xf xfVar = (xf) obj3;
                g50 g50Var = (g50) obj2;
                k63 k63Var = (k63) obj;
                k63Var.b();
                kr krVar = k63Var.k.l;
                long jZ = krVar.z();
                krVar.v().e();
                try {
                    d45 d45Var = (d45) krVar.l;
                    d45Var.v(f, 0.0f);
                    d45Var.q(45.0f, 0L);
                    zm1.t(k63Var, xfVar, g50Var);
                    return nm6Var;
                } finally {
                    ps4.u(krVar, jZ);
                }
            case 1:
                j15 j15Var = (j15) obj3;
                ib3 ib3Var = (ib3) obj2;
                mm mmVar = (mm) obj;
                if (f > 0.0f) {
                    fFloatValue = ((Number) mmVar.e.getValue()).floatValue();
                    if (fFloatValue > f) {
                        fFloatValue = f;
                    }
                } else if (f < 0.0f) {
                    fFloatValue = ((Number) mmVar.e.getValue()).floatValue();
                    if (fFloatValue < f) {
                        fFloatValue = f;
                    }
                }
                float f2 = fFloatValue - j15Var.k;
                if (f2 != ((je5) ib3Var.b).a(f2) || fFloatValue != ((Number) mmVar.e.getValue()).floatValue()) {
                    mmVar.a();
                }
                j15Var.k += f2;
                return nm6Var;
            default:
                rn6 rn6Var = (rn6) obj3;
                k82 k82Var = (k82) obj2;
                long jLongValue = ((Long) obj).longValue();
                long j = rn6Var.b;
                if (j == Long.MIN_VALUE) {
                    rn6Var.b = jLongValue;
                    j = jLongValue;
                }
                float f3 = rn6Var.e;
                pm pmVar = new pm(f3);
                pm pmVar2 = rn6.f;
                long jB = f == 0.0f ? rn6Var.a.b(new pm(f3), pmVar2, rn6Var.c) : rl3.V((jLongValue - j) / f);
                float f4 = ((pm) rn6Var.a.c(jB, pmVar, pmVar2, rn6Var.c)).a;
                rn6Var.c = (pm) rn6Var.a.f(jB, pmVar, pmVar2, rn6Var.c);
                rn6Var.b = jLongValue;
                float f5 = rn6Var.e - f4;
                rn6Var.e = f4;
                k82Var.A(Float.valueOf(f5));
                return nm6Var;
        }
    }

    public /* synthetic */ ue(float f, Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = f;
        this.m = obj;
        this.n = obj2;
    }
}
