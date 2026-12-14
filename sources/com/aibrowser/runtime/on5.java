package com.aibrowser.runtime;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class on5 implements nn5, gj0 {
    public final nn5 a;
    public final String b;
    public final Set c;

    public on5(nn5 nn5Var) {
        nn5Var.getClass();
        this.a = nn5Var;
        this.b = nn5Var.a() + '?';
        this.c = he.m(nn5Var);
    }

    @Override // com.aibrowser.runtime.nn5
    public final String a() {
        return this.b;
    }

    @Override // com.aibrowser.runtime.gj0
    public final Set b() {
        return this.c;
    }

    @Override // com.aibrowser.runtime.nn5
    public final boolean c() {
        return true;
    }

    @Override // com.aibrowser.runtime.nn5
    public final int d(String str) {
        str.getClass();
        return this.a.d(str);
    }

    @Override // com.aibrowser.runtime.nn5
    public final int e() {
        return this.a.e();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof on5) {
            return qp2.o(this.a, ((on5) obj).a);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.nn5
    public final String f(int i) {
        return this.a.f(i);
    }

    @Override // com.aibrowser.runtime.nn5
    public final List g(int i) {
        return this.a.g(i);
    }

    @Override // com.aibrowser.runtime.nn5
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // com.aibrowser.runtime.nn5
    public final et2 h() {
        return this.a.h();
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // com.aibrowser.runtime.nn5
    public final nn5 i(int i) {
        return this.a.i(i);
    }

    @Override // com.aibrowser.runtime.nn5
    public final boolean j() {
        return this.a.j();
    }

    @Override // com.aibrowser.runtime.nn5
    public final boolean k(int i) {
        return this.a.k(i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
