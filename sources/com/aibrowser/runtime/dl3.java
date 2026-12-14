package com.aibrowser.runtime;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dl3 implements zz2 {
    public final zz2 a;
    public final zz2 b;
    public final /* synthetic */ byte c;
    public final pn5 d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dl3(zz2 zz2Var, zz2 zz2Var2, byte b) {
        this(zz2Var, zz2Var2, (char) 0);
        this.c = b;
        zz2Var.getClass();
        zz2Var2.getClass();
        switch (b) {
            case 1:
                this(zz2Var, zz2Var2, (char) 0);
                nn5[] nn5VarArr = new nn5[0];
                if (j06.o0("com.aibrowser.runtime.gh4")) {
                    lw.n("Blank serial names are prohibited");
                    throw null;
                }
                hq0 hq0Var = new hq0("com.aibrowser.runtime.gh4");
                hq0Var.a("first", zz2Var.d());
                hq0Var.a("second", zz2Var2.d());
                this.d = new pn5("com.aibrowser.runtime.gh4", s06.b, hq0Var.c.size(), ix.d1(nn5VarArr), hq0Var);
                return;
            default:
                this.d = hq2.k("kotlin.collections.Map.Entry", s06.d, new nn5[0], new gl1((Object) zz2Var, (Object) zz2Var2, (byte) 7));
                return;
        }
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        Object key;
        Object value;
        he heVarK = heVar.k(d());
        nn5 nn5VarD = d();
        zz2 zz2Var = this.a;
        byte b = this.c;
        switch (b) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                key = entry.getKey();
                break;
            default:
                gh4 gh4Var = (gh4) obj;
                gh4Var.getClass();
                key = gh4Var.k;
                break;
        }
        heVarK.P(nn5VarD, 0, zz2Var, key);
        nn5 nn5VarD2 = d();
        zz2 zz2Var2 = this.b;
        switch (b) {
            case 0:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                value = entry2.getValue();
                break;
            default:
                gh4 gh4Var2 = (gh4) obj;
                gh4Var2.getClass();
                value = gh4Var2.l;
                break;
        }
        heVarK.P(nn5VarD2, 1, zz2Var2, value);
        heVarK.V(d());
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        Object cl3Var;
        nn5 nn5VarD = d();
        kx0 kx0VarA = t91Var.a(nn5VarD);
        Object obj = ju7.a;
        Object objO = obj;
        Object objO2 = objO;
        while (true) {
            int iL = kx0VarA.l(d());
            if (iL == -1) {
                if (objO == obj) {
                    throw new un5("Element 'key' is missing");
                }
                if (objO2 == obj) {
                    throw new un5("Element 'value' is missing");
                }
                switch (this.c) {
                    case 0:
                        cl3Var = new cl3(objO, objO2);
                        break;
                    default:
                        cl3Var = new gh4(objO, objO2);
                        break;
                }
                kx0VarA.r(nn5VarD);
                return cl3Var;
            }
            if (iL == 0) {
                objO = kx0VarA.o(d(), 0, this.a, null);
            } else {
                if (iL != 1) {
                    throw new un5(ps4.h(iL, "Invalid index: "));
                }
                objO2 = kx0VarA.o(d(), 1, this.b, null);
            }
        }
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        byte b = this.c;
        return this.d;
    }

    public dl3(zz2 zz2Var, zz2 zz2Var2, char c) {
        this.a = zz2Var;
        this.b = zz2Var2;
    }
}
