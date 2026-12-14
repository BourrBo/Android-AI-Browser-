package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class he5 extends kq3 implements z53, km5 {
    public le5 y;
    public boolean z;

    @Override // com.aibrowser.runtime.z53
    public final int F0(gj3 gj3Var, vl3 vl3Var, int i) {
        if (this.z) {
            i = Integer.MAX_VALUE;
        }
        return vl3Var.q(i);
    }

    @Override // com.aibrowser.runtime.z53
    public final int I0(gj3 gj3Var, vl3 vl3Var, int i) {
        if (!this.z) {
            i = Integer.MAX_VALUE;
        }
        return vl3Var.b(i);
    }

    @Override // com.aibrowser.runtime.z53
    public final int M0(gj3 gj3Var, vl3 vl3Var, int i) {
        if (this.z) {
            i = Integer.MAX_VALUE;
        }
        return vl3Var.w(i);
    }

    @Override // com.aibrowser.runtime.km5
    public final void Q0(um5 um5Var) {
        sm5.r(um5Var);
        final byte b = 0;
        final byte b2 = 1;
        vd5 vd5Var = new vd5(new z72(this) { // from class: com.aibrowser.runtime.ge5
            public final /* synthetic */ he5 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                int iG;
                byte b3 = b;
                he5 he5Var = this.l;
                switch (b3) {
                    case 0:
                        iG = he5Var.y.a.g();
                        break;
                    default:
                        iG = he5Var.y.f.g();
                        break;
                }
                return Float.valueOf(iG);
            }
        }, new z72(this) { // from class: com.aibrowser.runtime.ge5
            public final /* synthetic */ he5 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                int iG;
                byte b3 = b2;
                he5 he5Var = this.l;
                switch (b3) {
                    case 0:
                        iG = he5Var.y.a.g();
                        break;
                    default:
                        iG = he5Var.y.f.g();
                        break;
                }
                return Float.valueOf(iG);
            }
        });
        if (this.z) {
            tm5 tm5Var = rm5.w;
            yz2 yz2Var = sm5.a[13];
            tm5Var.getClass();
            um5Var.a(tm5Var, vd5Var);
            return;
        }
        tm5 tm5Var2 = rm5.v;
        yz2 yz2Var2 = sm5.a[12];
        tm5Var2.getClass();
        um5Var.a(tm5Var2, vd5Var);
    }

    @Override // com.aibrowser.runtime.z53
    public final bm3 e(cm3 cm3Var, vl3 vl3Var, long j) {
        ds3.E(j, this.z ? c74.k : c74.l);
        um4 um4VarF = vl3Var.F(tz0.a(j, 0, this.z ? tz0.h(j) : Integer.MAX_VALUE, 0, this.z ? Integer.MAX_VALUE : tz0.g(j), 5));
        int i = um4VarF.k;
        int iH = tz0.h(j);
        if (i > iH) {
            i = iH;
        }
        int i2 = um4VarF.l;
        int iG = tz0.g(j);
        if (i2 > iG) {
            i2 = iG;
        }
        int i3 = um4VarF.l - i2;
        int i4 = um4VarF.k - i;
        if (!this.z) {
            i3 = i4;
        }
        this.y.f(i3);
        this.y.b.h(this.z ? i2 : i);
        this.y.c.h(this.z ? um4VarF.l : um4VarF.k);
        this.y.d.setValue(Boolean.FALSE);
        return cm3Var.Z(i, i2, mq1.k, new fe5(this, i3, um4VarF));
    }

    @Override // com.aibrowser.runtime.z53
    public final int p(gj3 gj3Var, vl3 vl3Var, int i) {
        if (!this.z) {
            i = Integer.MAX_VALUE;
        }
        return vl3Var.V(i);
    }
}
