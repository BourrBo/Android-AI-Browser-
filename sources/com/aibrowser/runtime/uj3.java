package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uj3 extends vj3 {
    public static final Object[][] o;
    public static final uj3 p;

    static {
        Object[][] objArr = {new Object[]{255, "notequal"}, new Object[]{260, "infinity"}, new Object[]{262, "lessequal"}, new Object[]{263, "greaterequal"}, new Object[]{266, "partialdiff"}, new Object[]{267, "summation"}, new Object[]{270, "product"}, new Object[]{271, "pi"}, new Object[]{272, "integral"}, new Object[]{275, "Omega"}, new Object[]{303, "radical"}, new Object[]{305, "approxequal"}, new Object[]{306, "Delta"}, new Object[]{327, "lozenge"}, new Object[]{333, "Euro"}, new Object[]{360, "apple"}};
        o = objArr;
        uj3 uj3Var = new uj3();
        for (Object[] objArr2 : objArr) {
            uj3Var.c(((Integer) objArr2[0]).intValue(), objArr2[1].toString());
        }
        p = uj3Var;
    }

    @Override // com.aibrowser.runtime.vj3, com.aibrowser.runtime.hi0
    public final th0 G() {
        return null;
    }
}
