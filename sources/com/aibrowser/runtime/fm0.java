package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fm0 implements tj6 {
    public final tj6 k;
    public final f91 l;
    public final int m;

    public fm0(tj6 tj6Var, f91 f91Var, int i) {
        this.k = tj6Var;
        this.l = f91Var;
        this.m = i;
    }

    @Override // com.aibrowser.runtime.tj6
    public final yp6 D() {
        yp6 yp6VarD = this.k.D();
        yp6VarD.getClass();
        return yp6VarD;
    }

    @Override // com.aibrowser.runtime.tj6
    public final ci3 S() {
        ci3 ci3VarS = this.k.S();
        ci3VarS.getClass();
        return ci3VarS;
    }

    @Override // com.aibrowser.runtime.tj6
    public final boolean X() {
        return true;
    }

    @Override // com.aibrowser.runtime.pq0
    public final zr5 Z() {
        zr5 zr5VarZ = this.k.Z();
        zr5VarZ.getClass();
        return zr5VarZ;
    }

    @Override // com.aibrowser.runtime.pq0, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final pq0 s0() {
        return this.k.s0();
    }

    @Override // com.aibrowser.runtime.h91
    public final qw5 d() {
        qw5 qw5VarD = this.k.d();
        qw5VarD.getClass();
        return qw5VarD;
    }

    @Override // com.aibrowser.runtime.vm
    public final wn getAnnotations() {
        return this.k.getAnnotations();
    }

    @Override // com.aibrowser.runtime.tj6
    public final int getIndex() {
        return this.k.getIndex() + this.m;
    }

    @Override // com.aibrowser.runtime.f91
    public final cv3 getName() {
        cv3 name = this.k.getName();
        name.getClass();
        return name;
    }

    @Override // com.aibrowser.runtime.tj6
    public final List getUpperBounds() {
        List upperBounds = this.k.getUpperBounds();
        upperBounds.getClass();
        return upperBounds;
    }

    @Override // com.aibrowser.runtime.tj6, com.aibrowser.runtime.pq0
    public final zi6 m() {
        zi6 zi6VarM = this.k.m();
        zi6VarM.getClass();
        return zi6VarM;
    }

    @Override // com.aibrowser.runtime.f91
    public final f91 q() {
        return this.l;
    }

    public final String toString() {
        return this.k + "[inner-copy]";
    }

    @Override // com.aibrowser.runtime.f91
    public final Object w(j91 j91Var, Object obj) {
        return this.k.w(j91Var, obj);
    }

    @Override // com.aibrowser.runtime.tj6
    public final boolean z() {
        return this.k.z();
    }

    @Override // com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final f91 s0() {
        return this.k.s0();
    }

    @Override // com.aibrowser.runtime.tj6, com.aibrowser.runtime.pq0, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: a */
    public final tj6 s0() {
        return this.k.s0();
    }
}
