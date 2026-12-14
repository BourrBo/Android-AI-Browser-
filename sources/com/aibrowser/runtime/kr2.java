package com.aibrowser.runtime;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class kr2 implements jk0 {
    public final /* synthetic */ lr2 a;

    public kr2(lr2 lr2Var) {
        this.a = lr2Var;
    }

    @Override // com.aibrowser.runtime.jk0
    public final List a() {
        return lq1.k;
    }

    @Override // com.aibrowser.runtime.jk0
    public final Member b() {
        return null;
    }

    @Override // com.aibrowser.runtime.jk0
    public final boolean c() {
        return false;
    }

    @Override // com.aibrowser.runtime.jk0
    public final Object d(Object[] objArr) {
        objArr.getClass();
        ut1 ut1Var = this.a.n;
        int length = objArr.length;
        if (length == 0) {
            return ut1Var;
        }
        lw.n(ps4.i("Callable expects 0 arguments, but ", length, " were provided."));
        return null;
    }

    @Override // com.aibrowser.runtime.jk0
    public final Type k() {
        a03 a03VarK = this.a.k();
        a03VarK.getClass();
        if (a03VarK instanceof v0) {
            a35 a35Var = ((v0) a03VarK).k;
            Type type = a35Var != null ? (Type) a35Var.a() : null;
            if (type != null) {
                return type;
            }
        }
        return yk6.a(a03VarK, false);
    }
}
