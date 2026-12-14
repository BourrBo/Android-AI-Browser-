package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mu6 {
    public final List a;
    public final boolean b;
    public final hu6 c;

    public /* synthetic */ mu6(hu6 hu6Var, int i) {
        this(lq1.k, false, (i & 4) != 0 ? null : hu6Var);
    }

    public static mu6 a(mu6 mu6Var, List list, int i) {
        if ((i & 1) != 0) {
            list = mu6Var.a;
        }
        boolean z = (i & 2) != 0 ? mu6Var.b : true;
        hu6 hu6Var = (i & 4) != 0 ? mu6Var.c : null;
        mu6Var.getClass();
        list.getClass();
        return new mu6(list, z, hu6Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mu6)) {
            return false;
        }
        mu6 mu6Var = (mu6) obj;
        return qp2.o(this.a, mu6Var.a) && this.b == mu6Var.b && this.c == mu6Var.c;
    }

    public final int hashCode() {
        int iF = gt2.f(this.a.hashCode() * 31, 31, this.b);
        hu6 hu6Var = this.c;
        return iF + (hu6Var == null ? 0 : hu6Var.hashCode());
    }

    public final String toString() {
        return "WebAppsUiState(apps=" + this.a + ", isInstalling=" + this.b + ", message=" + this.c + ")";
    }

    public mu6(List list, boolean z, hu6 hu6Var) {
        this.a = list;
        this.b = z;
        this.c = hu6Var;
    }
}
