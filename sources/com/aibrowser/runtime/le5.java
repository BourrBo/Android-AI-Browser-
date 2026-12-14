package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class le5 implements bf5 {
    public static final gm2 k = new gm2(new tc5((byte) 3), new uc5(5));
    public final ei4 a;
    public float g;
    public final pd1 i;
    public final pd1 j;
    public final ei4 b = new ei4(0);
    public final ei4 c = new ei4(0);
    public final hi4 d = ip2.A(Boolean.FALSE);
    public final gt3 e = new gt3();
    public final ei4 f = new ei4(Integer.MAX_VALUE);
    public final db1 h = new db1(new rm1(this, 28));

    public le5(int i) {
        this.a = new ei4(i);
        final byte b = 0;
        this.i = zv5.b(new z72(this) { // from class: com.aibrowser.runtime.ke5
            public final /* synthetic */ le5 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b2 = b;
                le5 le5Var = this.l;
                switch (b2) {
                    case 0:
                        return Boolean.valueOf(le5Var.a.g() < le5Var.f.g());
                    default:
                        return Boolean.valueOf(le5Var.a.g() > 0);
                }
            }
        });
        final byte b2 = 1;
        this.j = zv5.b(new z72(this) { // from class: com.aibrowser.runtime.ke5
            public final /* synthetic */ le5 l;

            {
                this.l = this;
            }

            @Override // com.aibrowser.runtime.z72
            public final Object a() {
                byte b3 = b2;
                le5 le5Var = this.l;
                switch (b3) {
                    case 0:
                        return Boolean.valueOf(le5Var.a.g() < le5Var.f.g());
                    default:
                        return Boolean.valueOf(le5Var.a.g() > 0);
                }
            }
        });
    }

    @Override // com.aibrowser.runtime.bf5
    public final boolean a() {
        return this.h.a();
    }

    @Override // com.aibrowser.runtime.bf5
    public final boolean b() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    @Override // com.aibrowser.runtime.bf5
    public final boolean c() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    @Override // com.aibrowser.runtime.bf5
    public final float d(float f) {
        return this.h.d(f);
    }

    @Override // com.aibrowser.runtime.bf5
    public final Object e(qu3 qu3Var, o82 o82Var, h11 h11Var) {
        Object objE = this.h.e(qu3Var, o82Var, h11Var);
        return objE == e31.k ? objE : nm6.a;
    }

    public final void f(int i) {
        ei4 ei4Var = this.a;
        this.f.h(i);
        jv5 jv5VarS = qu2.s();
        k82 k82VarE = jv5VarS != null ? jv5VarS.e() : null;
        jv5 jv5VarZ = qu2.z(jv5VarS);
        try {
            if (ei4Var.g() > i) {
                ei4Var.h(i);
            }
        } finally {
            qu2.G(jv5VarS, jv5VarZ, k82VarE);
        }
    }
}
