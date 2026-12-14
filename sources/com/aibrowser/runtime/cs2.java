package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class cs2 extends as2 implements uz2, tz2 {
    public final b73 m = hw2.t(fc3.k, new d2(this, (byte) 24));
    public final ds2 n;

    public cs2(ds2 ds2Var) {
        this.n = ds2Var;
    }

    @Override // com.aibrowser.runtime.sz2
    public final yz2 S() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.as2
    public final ds2 U() {
        return this.n;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        return this.n.get();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cs2) {
            return qp2.o(this.n, ((cs2) obj).n);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.ey2
    public final List g() {
        return this.n.g();
    }

    @Override // com.aibrowser.runtime.ey2
    public final String getName() {
        return "<get-" + this.n.getName() + '>';
    }

    public final int hashCode() {
        return this.n.hashCode();
    }

    @Override // com.aibrowser.runtime.ey2
    public final a03 k() {
        return this.n.k();
    }

    @Override // com.aibrowser.runtime.s25, com.aibrowser.runtime.r25
    public final List r() {
        return this.n.r();
    }

    @Override // com.aibrowser.runtime.r25
    public final jk0 s() {
        return (jk0) this.m.getValue();
    }

    public final String toString() {
        return "getter of " + this.n;
    }
}
