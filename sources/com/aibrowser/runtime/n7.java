package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class n7 {
    public final List a;
    public final List b;
    public final int c;

    public n7(List list, List list2, int i) {
        this.a = list;
        this.b = list2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n7)) {
            return false;
        }
        n7 n7Var = (n7) obj;
        return this.a.equals(n7Var.a) && this.b.equals(n7Var.b) && this.c == n7Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + gt2.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AiBrowserSearchPage(results=");
        sb.append(this.a);
        sb.append(", relatedQueries=");
        sb.append(this.b);
        sb.append(", unavailableEngineCount=");
        return gt2.k(sb, this.c, ")");
    }
}
