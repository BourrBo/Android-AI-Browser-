package com.aibrowser.runtime;

import java.io.Serializable;
import java.lang.reflect.GenericDeclaration;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ek0 implements ey2, Serializable, j33 {
    public transient ey2 k;
    public final Object l;
    public final Class m;
    public final String n;
    public final String o;
    public final boolean p;

    public ek0(Object obj, Class cls, String str, String str2, boolean z) {
        this.l = obj;
        this.m = cls;
        this.n = str;
        this.o = str2;
        this.p = z;
    }

    public ey2 S() {
        ey2 ey2Var = this.k;
        if (ey2Var != null) {
            return ey2Var;
        }
        ey2 ey2VarT = T();
        this.k = ey2VarT;
        return ey2VarT;
    }

    public abstract ey2 T();

    public final wy2 U() {
        boolean z = this.p;
        Class cls = this.m;
        return z ? f35.a.c(cls) : f35.a.b(cls);
    }

    public ey2 V() {
        ey2 ey2VarS = S();
        if (ey2VarS != this) {
            return ey2VarS;
        }
        throw new h31();
    }

    @Override // com.aibrowser.runtime.ey2
    public final List g() {
        return V().g();
    }

    @Override // com.aibrowser.runtime.dy2
    public final List getAnnotations() {
        return V().getAnnotations();
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        return V().k();
    }

    @Override // com.aibrowser.runtime.ey2
    public final Object u(LinkedHashMap linkedHashMap) {
        return V().u(linkedHashMap);
    }

    @Override // com.aibrowser.runtime.j33
    public final GenericDeclaration w() {
        return uo8.b(U(), this.o);
    }
}
