package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mx0 implements le4 {
    public final List a;
    public final String b;

    public mx0(List list, String str) {
        this.a = list;
        this.b = str;
        list.size();
        is0.n1(list).size();
    }

    @Override // com.aibrowser.runtime.le4
    public final boolean a(c62 c62Var) {
        c62Var.getClass();
        List list = this.a;
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!g85.h((le4) it.next(), c62Var)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.aibrowser.runtime.le4
    public final void b(c62 c62Var, ArrayList arrayList) {
        c62Var.getClass();
        for (le4 le4Var : this.a) {
            le4Var.getClass();
            c62Var.getClass();
            le4Var.b(c62Var, arrayList);
        }
    }

    @Override // com.aibrowser.runtime.le4
    public final Collection s(c62 c62Var, k82 k82Var) {
        c62Var.getClass();
        HashSet hashSet = new HashSet();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((le4) it.next()).s(c62Var, k82Var));
        }
        return hashSet;
    }

    public final String toString() {
        return this.b;
    }
}
