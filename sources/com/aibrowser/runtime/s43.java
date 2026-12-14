package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s43 implements vm, w43 {
    public int k;

    public um3 J() {
        return xu1.a(su1.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s43)) {
            return false;
        }
        s43 s43Var = (s43) obj;
        if (p0() == s43Var.p0()) {
            return z38.c(zs8.v, r0(), s43Var.r0());
        }
        return false;
    }

    @Override // com.aibrowser.runtime.vm
    public final wn getAnnotations() {
        return ao.a(n0());
    }

    public final int hashCode() {
        int iHashCode;
        int i = this.k;
        if (i != 0) {
            return i;
        }
        if (zo8.a(this)) {
            iHashCode = super.hashCode();
        } else {
            iHashCode = (p0() ? 1 : 0) + ((m0().hashCode() + (o0().hashCode() * 31)) * 31);
        }
        this.k = iHashCode;
        return iHashCode;
    }

    public List m0() {
        return lq1.k;
    }

    public ui6 n0() {
        ui6.l.getClass();
        return ui6.m;
    }

    public abstract zi6 o0();

    public abstract boolean p0();

    public abstract pn6 r0();

    public s43 q0(x43 x43Var) {
        return this;
    }
}
