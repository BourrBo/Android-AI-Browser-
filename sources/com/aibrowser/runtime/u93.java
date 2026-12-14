package com.aibrowser.runtime;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class u93 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ht3 b;

    public /* synthetic */ u93(ht3 ht3Var, byte b) {
        this.a = b;
        this.b = ht3Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ht3 ht3Var = this.b;
        switch (b) {
            case 0:
                return Integer.valueOf(ht3Var.c(((da3) obj).getKey())).compareTo(Integer.valueOf(ht3Var.c(((da3) obj2).getKey())));
            case 1:
                return Integer.valueOf(ht3Var.c(((da3) obj).getKey())).compareTo(Integer.valueOf(ht3Var.c(((da3) obj2).getKey())));
            case 2:
                return Integer.valueOf(ht3Var.c(((da3) obj2).getKey())).compareTo(Integer.valueOf(ht3Var.c(((da3) obj).getKey())));
            default:
                return Integer.valueOf(ht3Var.c(((da3) obj2).getKey())).compareTo(Integer.valueOf(ht3Var.c(((da3) obj).getKey())));
        }
    }
}
