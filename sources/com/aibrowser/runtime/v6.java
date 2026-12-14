package com.aibrowser.runtime;

import android.view.autofill.AutofillId;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v6 {
    public final AutofillId a;
    public final x6 b;
    public final String c;
    public final String d;

    public v6(AutofillId autofillId, x6 x6Var, String str, String str2) {
        this.a = autofillId;
        this.b = x6Var;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v6)) {
            return false;
        }
        v6 v6Var = (v6) obj;
        return this.a.equals(v6Var.a) && this.b == v6Var.b && qp2.o(this.c, v6Var.c) && qp2.o(this.d, v6Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "AutofillField(id=" + this.a + ", kind=" + this.b + ", value=" + this.c + ", webDomain=" + this.d + ")";
    }
}
