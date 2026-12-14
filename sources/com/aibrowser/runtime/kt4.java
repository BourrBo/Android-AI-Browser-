package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class kt4 implements nn5 {
    public final String a;
    public final it4 b;

    public kt4(String str, it4 it4Var) {
        this.a = str;
        this.b = it4Var;
    }

    @Override // com.aibrowser.runtime.nn5
    public final String a() {
        return this.a;
    }

    public final void b() {
        throw new IllegalStateException(ps4.n(new StringBuilder("Primitive descriptor "), this.a, " does not have elements"));
    }

    @Override // com.aibrowser.runtime.nn5
    public final int d(String str) {
        str.getClass();
        b();
        throw null;
    }

    @Override // com.aibrowser.runtime.nn5
    public final int e() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kt4)) {
            return false;
        }
        kt4 kt4Var = (kt4) obj;
        return this.a.equals(kt4Var.a) && this.b.equals(kt4Var.b);
    }

    @Override // com.aibrowser.runtime.nn5
    public final String f(int i) {
        b();
        throw null;
    }

    @Override // com.aibrowser.runtime.nn5
    public final List g(int i) {
        b();
        throw null;
    }

    @Override // com.aibrowser.runtime.nn5
    public final et2 h() {
        return this.b;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // com.aibrowser.runtime.nn5
    public final nn5 i(int i) {
        b();
        throw null;
    }

    @Override // com.aibrowser.runtime.nn5
    public final boolean k(int i) {
        b();
        throw null;
    }

    public final String toString() {
        return l8.j(new StringBuilder("PrimitiveDescriptor("), this.a, ')');
    }
}
