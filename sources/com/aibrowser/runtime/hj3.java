package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class hj3 extends tm4 {
    public final /* synthetic */ byte l;
    public final Object m;

    public /* synthetic */ hj3(Object obj, byte b) {
        this.l = b;
        this.m = obj;
    }

    @Override // com.aibrowser.runtime.wc1
    public final float a() {
        byte b = this.l;
        Object obj = this.m;
        switch (b) {
            case 0:
                return ((gj3) obj).a();
            default:
                return ((sd) obj).getDensity().a();
        }
    }

    @Override // com.aibrowser.runtime.tm4
    public float b(kg2 kg2Var) {
        k82 k82Var;
        int iP0;
        s84 snapshotObserver;
        int iP1;
        switch (this.l) {
            case 0:
                o82 o82Var = kg2Var.a;
                if (o82Var != null) {
                    return ((Number) o82Var.invoke(this, Float.valueOf(Float.NaN))).floatValue();
                }
                gj3 gj3Var = (gj3) this.m;
                if (gj3Var.y) {
                    return Float.NaN;
                }
                m15 m15Var = new m15();
                m15Var.k = gj3Var;
                while (true) {
                    ew3 ew3Var = ((gj3) m15Var.k).A;
                    float f = (ew3Var == null || (iP1 = ix.P0(kg2Var, (kg2[]) ew3Var.b)) < 0) ? Float.NaN : ((float[]) ew3Var.c)[iP1];
                    boolean zIsNaN = Float.isNaN(f);
                    Object obj = m15Var.k;
                    if (!zIsNaN) {
                        ((gj3) obj).n0(gj3Var.z0(), kg2Var);
                        return kg2Var.a(f, ((gj3) m15Var.k).x0(), gj3Var.x0());
                    }
                    gj3 gj3Var2 = (gj3) obj;
                    o82 o82Var2 = gj3Var2.r;
                    if (o82Var2 != null && (k82Var = gj3Var2.s) != null && ((Boolean) k82Var.A(kg2Var)).booleanValue()) {
                        gj3 gj3Var3 = (gj3) m15Var.k;
                        du3 du3Var = gj3Var3.u;
                        if (du3Var == null) {
                            long[] jArr = gd5.a;
                            du3Var = new du3();
                            gj3Var3.u = du3Var;
                        }
                        Object objG = du3Var.g(kg2Var);
                        if (objG == null) {
                            objG = new wm4(gj3Var3.A0(), gj3Var3, kg2Var);
                            du3Var.n(kg2Var, objG);
                        }
                        wm4 wm4Var = (wm4) objG;
                        wm4Var.k = gj3Var3.A0();
                        q84 q84Var = gj3Var.z0().x;
                        if (q84Var != null && (snapshotObserver = ((sd) q84Var).getSnapshotObserver()) != null) {
                            snapshotObserver.a.d(wm4Var, gj3.D, new f30((Object) o82Var2, (Object) m15Var, (Object) kg2Var, (byte) 8));
                        }
                        ((gj3) m15Var.k).n0(gj3Var.z0(), kg2Var);
                        ew3 ew3Var2 = ((gj3) m15Var.k).A;
                        float f2 = (ew3Var2 == null || (iP0 = ix.P0(kg2Var, (kg2[]) ew3Var2.b)) < 0) ? Float.NaN : ((float[]) ew3Var2.c)[iP0];
                        if (!Float.isNaN(f2)) {
                            return kg2Var.a(f2, ((gj3) m15Var.k).x0(), gj3Var.x0());
                        }
                    }
                    gj3 gj3VarD0 = ((gj3) m15Var.k).D0();
                    if (gj3VarD0 == null) {
                        ((gj3) m15Var.k).n0(gj3Var.z0(), kg2Var);
                        return Float.NaN;
                    }
                    m15Var.k = gj3VarD0;
                }
                break;
            default:
                return super.b(kg2Var);
        }
    }

    @Override // com.aibrowser.runtime.tm4
    public final p53 c() {
        byte b = this.l;
        Object obj = this.m;
        switch (b) {
            case 0:
                return ((gj3) obj).getLayoutDirection();
            default:
                return ((sd) obj).getLayoutDirection();
        }
    }

    @Override // com.aibrowser.runtime.tm4
    public final int d() {
        byte b = this.l;
        Object obj = this.m;
        switch (b) {
            case 0:
                return ((gj3) obj).b0();
            default:
                return ((sd) obj).getRoot().Q.p.k;
        }
    }

    @Override // com.aibrowser.runtime.wc1
    public final float e0() {
        byte b = this.l;
        Object obj = this.m;
        switch (b) {
            case 0:
                return ((gj3) obj).e0();
            default:
                return ((sd) obj).getDensity().e0();
        }
    }
}
