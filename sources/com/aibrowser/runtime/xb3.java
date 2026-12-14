package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class xb3 implements um3 {
    public final /* synthetic */ byte b = 0;
    public final Object c;

    public xb3(ci3 ci3Var, z72 z72Var) {
        ci3Var.getClass();
        this.c = new ai3(ci3Var, new ng1(z72Var, (byte) 1));
    }

    @Override // com.aibrowser.runtime.um3
    public final Set a() {
        return l().a();
    }

    @Override // com.aibrowser.runtime.um3
    public final pq0 b(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        ez3Var.getClass();
        return l().b(cv3Var, ez3Var);
    }

    @Override // com.aibrowser.runtime.um3
    public Collection c(hf1 hf1Var, k82 k82Var) {
        switch (this.b) {
            case 1:
                hf1Var.getClass();
                Collection collectionI = i(hf1Var, k82Var);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : collectionI) {
                    if (((f91) obj) instanceof ak0) {
                        arrayList.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                return is0.T0(fn2.d(arrayList, dj6.o), arrayList2);
            default:
                return i(hf1Var, k82Var);
        }
    }

    @Override // com.aibrowser.runtime.um3
    public final Set d() {
        return l().d();
    }

    @Override // com.aibrowser.runtime.um3
    public Collection e(cv3 cv3Var, ez3 ez3Var) {
        switch (this.b) {
            case 1:
                cv3Var.getClass();
                return fn2.d(k(cv3Var, ez3Var), dj6.n);
            default:
                return k(cv3Var, ez3Var);
        }
    }

    @Override // com.aibrowser.runtime.um3
    public final Set f() {
        return l().f();
    }

    @Override // com.aibrowser.runtime.um3
    public Collection g(cv3 cv3Var, ez3 ez3Var) {
        switch (this.b) {
            case 1:
                cv3Var.getClass();
                return fn2.d(j(cv3Var, ez3Var), dj6.m);
            default:
                return j(cv3Var, ez3Var);
        }
    }

    public final um3 h() {
        if (!(l() instanceof xb3)) {
            return l();
        }
        um3 um3VarL = l();
        um3VarL.getClass();
        return ((xb3) um3VarL).h();
    }

    public final Collection i(hf1 hf1Var, k82 k82Var) {
        hf1Var.getClass();
        return l().c(hf1Var, k82Var);
    }

    public final Collection j(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        return l().g(cv3Var, ez3Var);
    }

    public final Collection k(cv3 cv3Var, ez3 ez3Var) {
        cv3Var.getClass();
        return l().e(cv3Var, ez3Var);
    }

    public final um3 l() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return (um3) ((ai3) obj).a();
            default:
                return (um3) obj;
        }
    }

    public xb3(um3 um3Var) {
        this.c = um3Var;
    }
}
