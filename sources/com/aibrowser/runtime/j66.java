package com.aibrowser.runtime;

import android.view.textclassifier.TextClassification;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j66 {
    public final CharSequence a;
    public final long b;
    public final TextClassification c;
    public final ArrayList d;

    public j66(CharSequence charSequence, long j, TextClassification textClassification, ArrayList arrayList) {
        this.a = charSequence;
        this.b = j;
        this.c = textClassification;
        this.d = arrayList;
    }

    public final List a() {
        return this.d;
    }

    public final long b() {
        return this.b;
    }

    public final CharSequence c() {
        return this.a;
    }

    public final TextClassification d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j66)) {
            return false;
        }
        j66 j66Var = (j66) obj;
        return qp2.o(this.a, j66Var.a) && zb6.c(this.b, j66Var.b) && qp2.o(this.c, j66Var.c) && this.d.equals(j66Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = zb6.c;
        return this.d.hashCode() + ((this.c.hashCode() + gt2.g(this.b, iHashCode, 31)) * 31);
    }

    public final String toString() {
        return "TextClassificationResult(text=" + ((Object) this.a) + ", selection=" + zb6.i(this.b) + ", textClassification=" + this.c + ", icons=" + this.d + ")";
    }
}
