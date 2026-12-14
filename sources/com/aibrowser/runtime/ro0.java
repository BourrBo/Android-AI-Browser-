package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ro0 {
    public final cv3 a;
    public final m35 b;
    public final Collection c;
    public final k82 d;
    public final jo0[] e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ro0(cv3 cv3Var, jo0[] jo0VarArr, k82 k82Var) {
        this(cv3Var, null, null, k82Var, (jo0[]) Arrays.copyOf(jo0VarArr, jo0VarArr.length));
        cv3Var.getClass();
    }

    public /* synthetic */ ro0(cv3 cv3Var, jo0[] jo0VarArr) {
        this(cv3Var, jo0VarArr, th.z);
    }

    public ro0(cv3 cv3Var, m35 m35Var, Collection collection, k82 k82Var, jo0... jo0VarArr) {
        this.a = cv3Var;
        this.b = m35Var;
        this.c = collection;
        this.d = k82Var;
        this.e = jo0VarArr;
    }

    public /* synthetic */ ro0(Collection collection, jo0[] jo0VarArr) {
        this(collection, jo0VarArr, th.B);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ro0(Collection collection, jo0[] jo0VarArr, k82 k82Var) {
        this(null, null, collection, k82Var, (jo0[]) Arrays.copyOf(jo0VarArr, jo0VarArr.length));
        collection.getClass();
    }
}
