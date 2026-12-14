package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d21 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    public /* synthetic */ d21(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
        this.o = obj4;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        byte b = this.k;
        Object obj2 = this.o;
        Object obj3 = this.n;
        Object obj4 = this.m;
        Object obj5 = this.l;
        switch (b) {
            case 0:
                uc3 uc3Var = (uc3) obj5;
                hb6 hb6Var = (hb6) obj4;
                bb6 bb6Var = (bb6) obj3;
                rj2 rj2Var = (rj2) obj2;
                if (uc3Var.b()) {
                    gm2 gm2Var = uc3Var.d;
                    x11 x11Var = uc3Var.v;
                    x11 x11Var2 = uc3Var.w;
                    m15 m15Var = new m15();
                    vq5 vq5Var = new vq5((Object) gm2Var, (k82) x11Var, (Object) m15Var, (byte) 2);
                    oo4 oo4Var = hb6Var.a;
                    oo4Var.g(bb6Var, rj2Var, vq5Var, x11Var2);
                    kb6 kb6Var = new kb6(hb6Var, oo4Var);
                    hb6Var.b.set(kb6Var);
                    m15Var.k = kb6Var;
                    uc3Var.e = kb6Var;
                }
                return new i21();
            case 1:
                gl2 gl2Var = (gl2) obj4;
                j15 j15Var = (j15) obj3;
                d31 d31Var = (d31) obj2;
                long jLongValue = ((Long) obj).longValue();
                uy5 uy5Var = (uy5) ((ku3) obj5).getValue();
                long jLongValue2 = uy5Var != null ? ((Number) uy5Var.getValue()).longValue() : jLongValue;
                long j = gl2Var.c;
                nu3 nu3Var = gl2Var.a;
                if (j == Long.MIN_VALUE || j15Var.k != hq2.u(d31Var.w())) {
                    gl2Var.c = jLongValue;
                    Object[] objArr = nu3Var.k;
                    int i = nu3Var.m;
                    for (int i2 = 0; i2 < i; i2++) {
                        ((el2) objArr[i2]).p = true;
                    }
                    j15Var.k = hq2.u(d31Var.w());
                }
                float f = j15Var.k;
                if (f == 0.0f) {
                    Object[] objArr2 = nu3Var.k;
                    int i3 = nu3Var.m;
                    for (int i4 = 0; i4 < i3; i4++) {
                        el2 el2Var = (el2) objArr2[i4];
                        el2Var.m.setValue(el2Var.n.c);
                        el2Var.p = true;
                    }
                } else {
                    long j2 = (long) ((jLongValue2 - gl2Var.c) / f);
                    Object[] objArr3 = nu3Var.k;
                    int i5 = nu3Var.m;
                    boolean z = true;
                    for (int i6 = 0; i6 < i5; i6++) {
                        el2 el2Var2 = (el2) objArr3[i6];
                        boolean zE = el2Var2.o;
                        if (!zE) {
                            el2Var2.r.b.setValue(Boolean.FALSE);
                            if (el2Var2.p) {
                                el2Var2.p = false;
                                el2Var2.q = j2;
                            }
                            long j3 = j2 - el2Var2.q;
                            el2Var2.m.setValue(el2Var2.n.f(j3));
                            zE = el2Var2.n.e(j3);
                            el2Var2.o = zE;
                        }
                        if (!zE) {
                            z = false;
                        }
                    }
                    gl2Var.d.setValue(Boolean.valueOf(!z));
                }
                return nm6.a;
            default:
                ka3 ka3Var = (ka3) obj5;
                ka3Var.c = new i53((x93) obj4, (e16) obj3, (ts4) obj2);
                return new dj(ka3Var, (byte) 4);
        }
    }
}
