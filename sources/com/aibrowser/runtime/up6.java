package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class up6 extends xp6 implements oh4 {
    public final int p;
    public final boolean q;
    public final boolean r;
    public final boolean s;
    public final s43 t;
    public final up6 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public up6(ak0 ak0Var, up6 up6Var, int i, wn wnVar, cv3 cv3Var, s43 s43Var, boolean z, boolean z2, boolean z3, s43 s43Var2, qw5 qw5Var) {
        super(ak0Var, wnVar, cv3Var, s43Var, qw5Var);
        ak0Var.getClass();
        wnVar.getClass();
        cv3Var.getClass();
        s43Var.getClass();
        qw5Var.getClass();
        this.p = i;
        this.q = z;
        this.r = z2;
        this.s = z3;
        this.t = s43Var2;
        this.u = up6Var == null ? this : up6Var;
    }

    @Override // com.aibrowser.runtime.wp6
    public final rz0 I() {
        return null;
    }

    @Override // com.aibrowser.runtime.wp6
    public final boolean T() {
        return false;
    }

    @Override // com.aibrowser.runtime.k91
    public final uf1 e() {
        uf1 uf1Var = vf1.f;
        uf1Var.getClass();
        return uf1Var;
    }

    @Override // com.aibrowser.runtime.q16
    public final h91 g(gk6 gk6Var) {
        gk6Var.getClass();
        if (gk6Var.a.e()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // com.aibrowser.runtime.ak0
    public final Collection r() {
        Collection collectionR = q().r();
        collectionR.getClass();
        Collection collection = collectionR;
        ArrayList arrayList = new ArrayList(js0.p0(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((up6) ((ak0) it.next()).K().get(this.p));
        }
        return arrayList;
    }

    public up6 t0(h92 h92Var, cv3 cv3Var, int i) {
        wn annotations = getAnnotations();
        annotations.getClass();
        s43 type = getType();
        type.getClass();
        return new up6(h92Var, null, i, annotations, cv3Var, type, u0(), this.r, this.s, this.t, qw5.h);
    }

    public final boolean u0() {
        return this.q && ((ck0) q()).h() != 2;
    }

    @Override // com.aibrowser.runtime.i91, com.aibrowser.runtime.f91
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public final ak0 q() {
        f91 f91VarQ = super.q();
        f91VarQ.getClass();
        return (ak0) f91VarQ;
    }

    @Override // com.aibrowser.runtime.f91
    public final Object w(j91 j91Var, Object obj) {
        return j91Var.Q(this, obj);
    }

    @Override // com.aibrowser.runtime.i91
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public final up6 s0() {
        up6 up6Var = this.u;
        return up6Var == this ? this : up6Var.s0();
    }
}
