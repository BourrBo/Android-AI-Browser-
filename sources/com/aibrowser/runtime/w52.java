package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w52 extends ty1 {
    public final ty1 m;

    public w52(ty1 ty1Var) {
        ty1Var.getClass();
        this.m = ty1Var;
    }

    @Override // com.aibrowser.runtime.ty1
    public final ky1 G(pj4 pj4Var) {
        pj4Var.getClass();
        ky1 ky1VarG = this.m.G(pj4Var);
        if (ky1VarG == null) {
            return null;
        }
        pj4 pj4Var2 = ky1VarG.c;
        if (pj4Var2 == null) {
            return ky1VarG;
        }
        boolean z = ky1VarG.a;
        boolean z2 = ky1VarG.b;
        Long l = ky1VarG.d;
        Long l2 = ky1VarG.e;
        Long l3 = ky1VarG.f;
        Long l4 = ky1VarG.g;
        Map map = ky1VarG.h;
        map.getClass();
        return new ky1(z, z2, pj4Var2, l, l2, l3, l4, map);
    }

    @Override // com.aibrowser.runtime.ty1
    public final lw2 H(pj4 pj4Var) {
        return this.m.H(pj4Var);
    }

    @Override // com.aibrowser.runtime.ty1
    public final ow5 L(pj4 pj4Var) {
        pj4Var.getClass();
        return this.m.L(pj4Var);
    }

    @Override // com.aibrowser.runtime.ty1
    public final xs5 a(pj4 pj4Var) {
        pj4Var.getClass();
        return this.m.a(pj4Var);
    }

    @Override // com.aibrowser.runtime.ty1
    public final void b(pj4 pj4Var, pj4 pj4Var2) throws IOException {
        pj4Var.getClass();
        pj4Var2.getClass();
        this.m.b(pj4Var, pj4Var2);
    }

    @Override // com.aibrowser.runtime.ty1, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.m.close();
    }

    @Override // com.aibrowser.runtime.ty1
    public final void j(pj4 pj4Var) throws IOException {
        pj4Var.getClass();
        this.m.j(pj4Var);
    }

    @Override // com.aibrowser.runtime.ty1
    public final void m(pj4 pj4Var) {
        pj4Var.getClass();
        this.m.m(pj4Var);
    }

    public final String toString() {
        return f35.a.b(getClass()).C() + '(' + this.m + ')';
    }

    @Override // com.aibrowser.runtime.ty1
    public final List x(pj4 pj4Var) throws IOException {
        List<pj4> listX = this.m.x(pj4Var);
        ArrayList arrayList = new ArrayList();
        for (pj4 pj4Var2 : listX) {
            pj4Var2.getClass();
            arrayList.add(pj4Var2);
        }
        ms0.q0(arrayList);
        return arrayList;
    }
}
