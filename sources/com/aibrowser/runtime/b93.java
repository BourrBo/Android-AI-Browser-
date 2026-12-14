package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class b93 {
    public final s43 a;
    public final List b;
    public final ArrayList c;
    public final List d;

    public b93(s43 s43Var, List list, ArrayList arrayList, List list2) {
        this.a = s43Var;
        this.b = list;
        this.c = arrayList;
        this.d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b93)) {
            return false;
        }
        b93 b93Var = (b93) obj;
        return this.a.equals(b93Var.a) && this.b.equals(b93Var.b) && this.c.equals(b93Var.c) && this.d.equals(b93Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + gt2.f((this.c.hashCode() + gt2.e(this.a.hashCode() * 961, 31, this.b)) * 31, 31, false);
    }

    public final String toString() {
        return "MethodSignatureData(returnType=" + this.a + ", receiverType=null, valueParameters=" + this.b + ", typeParameters=" + this.c + ", hasStableParameterNames=false, errors=" + this.d + ')';
    }
}
