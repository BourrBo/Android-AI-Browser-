package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class dz1 implements wn {
    public final wn k;
    public final yr4 l;

    public dz1(wn wnVar, yr4 yr4Var) {
        this.k = wnVar;
        this.l = yr4Var;
    }

    @Override // com.aibrowser.runtime.wn
    public final jn H(c62 c62Var) {
        c62Var.getClass();
        if (((Boolean) this.l.A(c62Var)).booleanValue()) {
            return this.k.H(c62Var);
        }
        return null;
    }

    @Override // com.aibrowser.runtime.wn
    public final boolean J(c62 c62Var) {
        c62Var.getClass();
        if (((Boolean) this.l.A(c62Var)).booleanValue()) {
            return this.k.J(c62Var);
        }
        return false;
    }

    @Override // com.aibrowser.runtime.wn
    public final boolean isEmpty() {
        wn wnVar = this.k;
        if ((wnVar instanceof Collection) && ((Collection) wnVar).isEmpty()) {
            return false;
        }
        Iterator it = wnVar.iterator();
        while (it.hasNext()) {
            c62 c62VarE = ((jn) it.next()).e();
            if (c62VarE != null && ((Boolean) this.l.A(c62VarE)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.k) {
            c62 c62VarE = ((jn) obj).e();
            if (c62VarE != null && ((Boolean) this.l.A(c62VarE)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }
}
