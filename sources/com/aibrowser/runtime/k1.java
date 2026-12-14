package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k1 implements zz2 {
    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        obj.getClass();
        zz2 zz2VarA = vl7.a(this, heVar, obj);
        nn5 nn5VarD = d();
        he heVarK = heVar.k(nn5VarD);
        heVarK.T(d(), 0, zz2VarA.d().a());
        heVarK.P(d(), 1, zz2VarA, obj);
        heVarK.V(nn5VarD);
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5VarD = d();
        kx0 kx0VarA = t91Var.a(nn5VarD);
        Object objO = null;
        String strJ = null;
        while (true) {
            int iL = kx0VarA.l(d());
            if (iL == -1) {
                if (objO != null) {
                    kx0VarA.r(nn5VarD);
                    return objO;
                }
                lw.e(ps4.k("Polymorphic value has not been read for class ", strJ));
                return null;
            }
            if (iL == 0) {
                strJ = kx0VarA.j(d(), iL);
            } else {
                if (iL != 1) {
                    StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    if (strJ == null) {
                        strJ = "unknown class";
                    }
                    sb.append(strJ);
                    sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb.append(iL);
                    throw new un5(sb.toString());
                }
                if (strJ == null) {
                    lw.n("Cannot read polymorphic value before its type token");
                    return null;
                }
                objO = kx0VarA.o(d(), iL, vl7.b(this, kx0VarA, strJ), null);
            }
        }
    }

    public zz2 e(he heVar, Object obj) {
        obj.getClass();
        lr0 lr0VarZ = heVar.Z();
        gy2 gy2VarG = g();
        lr0VarZ.getClass();
        gy2VarG.getClass();
        if (!gy2VarG.L(obj)) {
            return null;
        }
        pj6.j0(1, null);
        return null;
    }

    public zz2 f(kx0 kx0Var, String str) {
        lr0 lr0VarI = kx0Var.i();
        gy2 gy2VarG = g();
        lr0VarI.getClass();
        gy2VarG.getClass();
        pj6.j0(1, null);
        return null;
    }

    public gy2 g() {
        return f35.a.b(k81.class);
    }
}
