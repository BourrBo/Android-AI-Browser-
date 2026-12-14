package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y01 implements nn5 {
    public final pn5 a;
    public final gy2 b;
    public final String c;

    public y01(pn5 pn5Var, gy2 gy2Var) {
        gy2Var.getClass();
        this.a = pn5Var;
        this.b = gy2Var;
        this.c = pn5Var.a + '<' + gy2Var.C() + '>';
    }

    @Override // com.aibrowser.runtime.nn5
    public final String a() {
        return this.c;
    }

    @Override // com.aibrowser.runtime.nn5
    public final boolean c() {
        return false;
    }

    @Override // com.aibrowser.runtime.nn5
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // com.aibrowser.runtime.nn5
    public final int e() {
        return this.a.c;
    }

    public final boolean equals(Object obj) {
        y01 y01Var = obj instanceof y01 ? (y01) obj : null;
        return y01Var != null && this.a.equals(y01Var.a) && qp2.o(y01Var.b, this.b);
    }

    @Override // com.aibrowser.runtime.nn5
    public final String f(int i) {
        return this.a.f[i];
    }

    @Override // com.aibrowser.runtime.nn5
    public final List g(int i) {
        return this.a.h[i];
    }

    @Override // com.aibrowser.runtime.nn5
    public final List getAnnotations() {
        return this.a.d;
    }

    @Override // com.aibrowser.runtime.nn5
    public final et2 h() {
        return this.a.b;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // com.aibrowser.runtime.nn5
    public final nn5 i(int i) {
        return this.a.g[i];
    }

    @Override // com.aibrowser.runtime.nn5
    public final boolean j() {
        return false;
    }

    @Override // com.aibrowser.runtime.nn5
    public final boolean k(int i) {
        return this.a.i[i];
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.b + ", original: " + this.a + ')';
    }
}
