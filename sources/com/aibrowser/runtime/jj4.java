package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jj4 {
    public final boolean a;
    public final List b;
    public final String c;

    public jj4(boolean z, List list, String str) {
        list.getClass();
        this.a = z;
        this.b = list;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jj4)) {
            return false;
        }
        jj4 jj4Var = (jj4) obj;
        return this.a == jj4Var.a && qp2.o(this.b, jj4Var.b) && qp2.o(this.c, jj4Var.c);
    }

    public final int hashCode() {
        int iE = gt2.e(Boolean.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PasswordUiState(isUnlocked=");
        sb.append(this.a);
        sb.append(", credentials=");
        sb.append(this.b);
        sb.append(", message=");
        return ps4.n(sb, this.c, ")");
    }
}
