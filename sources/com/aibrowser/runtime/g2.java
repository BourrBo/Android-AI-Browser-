package com.aibrowser.runtime;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g2 implements zi6 {
    public int k;
    public final wh3 l;

    public g2(ci3 ci3Var) {
        ci3Var.getClass();
        this.l = new wh3(ci3Var, new d2(this, (byte) 1), new m(this, (byte) 5));
    }

    public abstract Collection a();

    public s43 b() {
        return xu1.c(vu1.q, new String[0]);
    }

    public pc2 c() {
        return pc2.u;
    }

    @Override // com.aibrowser.runtime.zi6
    /* JADX INFO: renamed from: e */
    public final List d() {
        return ((f2) this.l.a()).b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof zi6) && obj.hashCode() == hashCode()) {
            zi6 zi6Var = (zi6) obj;
            if (zi6Var.g().size() == g().size()) {
                pq0 pq0VarA = A();
                pq0 pq0VarA2 = zi6Var.A();
                if (pq0VarA2 == null || xu1.f(pq0VarA) || rf1.m(pq0VarA) || xu1.f(pq0VarA2) || rf1.m(pq0VarA2)) {
                    return false;
                }
                return h(pq0VarA2);
            }
        }
        return false;
    }

    public abstract boolean h(pq0 pq0Var);

    public final int hashCode() {
        int i = this.k;
        if (i != 0) {
            return i;
        }
        pq0 pq0VarA = A();
        int iIdentityHashCode = (xu1.f(pq0VarA) || rf1.m(pq0VarA)) ? System.identityHashCode(this) : rf1.f(pq0VarA).a.hashCode();
        this.k = iIdentityHashCode;
        return iIdentityHashCode;
    }

    public List i(List list) {
        return list;
    }
}
