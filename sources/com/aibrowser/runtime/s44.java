package com.aibrowser.runtime;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class s44 implements Comparator {
    public static final s44 b = new s44((byte) 0);
    public final /* synthetic */ byte a;

    public /* synthetic */ s44(byte b2) {
        this.a = b2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                i63 i63Var = (i63) obj;
                i63 i63Var2 = (i63) obj2;
                int iA = qp2.A(i63Var2.z, i63Var.z);
                return iA != 0 ? iA : qp2.A(i63Var.hashCode(), i63Var2.hashCode());
            default:
                i63 i63Var3 = (i63) obj;
                i63 i63Var4 = (i63) obj2;
                int iA2 = qp2.A(i63Var3.z, i63Var4.z);
                return iA2 != 0 ? iA2 : qp2.A(i63Var3.hashCode(), i63Var4.hashCode());
        }
    }
}
