package com.aibrowser.runtime;

/* JADX INFO: loaded from: classes2.dex */
public final class b43 implements z72 {
    public final /* synthetic */ byte k;
    public final m43 l;

    public /* synthetic */ b43(m43 m43Var, byte b) {
        this.k = b;
        this.l = m43Var;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        m43 m43Var = this.l;
        switch (b) {
            case 0:
                m43 m43Var2 = this.l;
                l23 l23Var = m43Var2.p;
                return wo8.a(m43Var2, l23Var.h, l23Var.f, lq1.k, (xj6) m43Var2.t.getValue(), true);
            case 1:
                m43 m43Var3 = this.l;
                if (!t25.e(m43Var3)) {
                    return m43Var3.r();
                }
                l23 l23Var2 = m43Var3.p;
                return wo8.a(m43Var3, l23Var2.h, l23Var2.f, lq1.k, (xj6) m43Var3.t.getValue(), false);
            case 2:
                n23 n23Var = m43Var.p.j;
                if (n23Var != null) {
                    return wd8.g(n23Var, p15.d(m43Var.m.a()), (xj6) m43Var.t.getValue(), cn7.c(m43Var) ? null : new b43(m43Var, (byte) 5), 4);
                }
                qp2.m0("returnType");
                throw null;
            case 3:
                yy2 yy2Var = m43Var.m;
                oy2 oy2Var = yy2Var instanceof oy2 ? (oy2) yy2Var : null;
                xj6 xj6VarD = oy2Var != null ? ((ky2) oy2Var.m.getValue()).d() : null;
                xj6 xj6Var = xj6.d;
                return m98.a(m43Var.p.e, xj6VarD, m43Var, p15.d(yy2Var.a()));
            case 4:
                boolean zC = cn7.c(m43Var);
                l23 l23Var3 = m43Var.p;
                if (zC) {
                    return null;
                }
                yy2 yy2Var2 = m43Var.m;
                l23Var3.getClass();
                kw2 kw2Var = an8.d(l23Var3).b;
                if (kw2Var == null) {
                    return null;
                }
                if (yy2Var2 instanceof pz2) {
                    try {
                        return ((pz2) yy2Var2).l.getDeclaredField(kw2Var.a);
                    } catch (NoSuchFieldException unused) {
                        return null;
                    }
                }
                StringBuilder sb = new StringBuilder("javaField is only supported for top-level properties for now: ");
                sb.append(yy2Var2);
                bv1.o(sb, l23Var3.b, m43Var.n);
                return null;
            default:
                return m43Var.s().k();
        }
    }
}
