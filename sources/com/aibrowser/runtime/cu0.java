package com.aibrowser.runtime;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cu0 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cu0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                for (k82 k82Var : (k82[]) obj3) {
                    int iQ = b91.q((Comparable) k82Var.A(obj), (Comparable) k82Var.A(obj2));
                    if (iQ != 0) {
                        return iQ;
                    }
                }
                return 0;
            default:
                return ((Number) ((aq4) obj3).invoke(obj, obj2)).intValue();
        }
    }
}
