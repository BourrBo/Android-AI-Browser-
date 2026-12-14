package com.aibrowser.runtime;

import android.view.autofill.AutofillId;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class w6 {
    public final String a;
    public final AutofillId b;
    public final AutofillId c;
    public final String d;
    public final String e;

    public w6(String str, AutofillId autofillId, AutofillId autofillId2, String str2, String str3) {
        this.a = str;
        this.b = autofillId;
        this.c = autofillId2;
        this.d = str2;
        this.e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w6)) {
            return false;
        }
        w6 w6Var = (w6) obj;
        return this.a.equals(w6Var.a) && this.b.equals(w6Var.b) && this.c.equals(w6Var.c) && qp2.o(this.d, w6Var.d) && qp2.o(this.e, w6Var.e);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31;
        String str = this.d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AutofillForm(origin=");
        sb.append(this.a);
        sb.append(", usernameId=");
        sb.append(this.b);
        sb.append(", passwordId=");
        sb.append(this.c);
        sb.append(", username=");
        sb.append(this.d);
        sb.append(", password=");
        return ps4.n(sb, this.e, ")");
    }
}
