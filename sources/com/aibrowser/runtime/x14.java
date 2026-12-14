package com.aibrowser.runtime;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class x14 implements zz2 {
    public final Object a;
    public final List b;
    public final b73 c;

    public x14(String str, Object obj) {
        obj.getClass();
        this.a = obj;
        this.b = lq1.k;
        this.c = hw2.t(fc3.k, new bl(str, this, (byte) 11));
    }

    @Override // com.aibrowser.runtime.zz2
    public final void a(he heVar, Object obj) {
        obj.getClass();
        heVar.k(d()).V(d());
    }

    @Override // com.aibrowser.runtime.zz2
    public final Object b(t91 t91Var) {
        nn5 nn5VarD = d();
        kx0 kx0VarA = t91Var.a(nn5VarD);
        int iL = kx0VarA.l(d());
        if (iL != -1) {
            throw new un5(ps4.h(iL, "Unexpected index "));
        }
        kx0VarA.r(nn5VarD);
        return this.a;
    }

    @Override // com.aibrowser.runtime.zz2
    public final nn5 d() {
        return (nn5) this.c.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public x14(String str, Object obj, Annotation[] annotationArr) {
        this(str, obj);
        obj.getClass();
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.b = listAsList;
    }
}
