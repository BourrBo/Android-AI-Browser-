package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public enum nf1 {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);

    public static final Set l;
    public static final Set m;
    public final boolean k;

    static {
        nf1[] nf1VarArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (nf1 nf1Var : nf1VarArrValues) {
            if (nf1Var.k) {
                arrayList.add(nf1Var);
            }
        }
        l = is0.n1(arrayList);
        m = ix.f1(values());
    }

    nf1(boolean z) {
        this.k = z;
    }
}
