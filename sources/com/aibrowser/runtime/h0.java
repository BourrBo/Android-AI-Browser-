package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 implements zz2 {
    @Override // com.aibrowser.runtime.zz2
    public Object b(t91 t91Var) {
        return i(t91Var);
    }

    public Object e() {
        return new ArrayList();
    }

    public int f(Object obj) {
        dt4 dt4Var = (dt4) obj;
        dt4Var.getClass();
        return dt4Var.d();
    }

    public Iterator g(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.iterator();
    }

    public int h(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.size();
    }

    public final Object i(t91 t91Var) {
        Object objE = e();
        int iF = f(objE);
        kx0 kx0VarA = t91Var.a(d());
        while (true) {
            int iL = kx0VarA.l(d());
            if (iL == -1) {
                kx0VarA.r(d());
                return l(objE);
            }
            j(kx0VarA, iL + iF, objE);
        }
    }

    public abstract void j(kx0 kx0Var, int i, Object obj);

    public Object k(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        d60 d60Var = new d60();
        d60Var.a = zArr;
        d60Var.b = zArr.length;
        d60Var.b(10);
        return d60Var;
    }

    public Object l(Object obj) {
        dt4 dt4Var = (dt4) obj;
        dt4Var.getClass();
        return dt4Var.a();
    }
}
