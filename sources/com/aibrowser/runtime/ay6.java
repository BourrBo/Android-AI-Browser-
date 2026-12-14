package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ay6 {
    public final String a;
    public final boolean b;
    public final String c;
    public final List d;

    public ay6(String str, boolean z, String str2, List list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ay6)) {
            return false;
        }
        ay6 ay6Var = (ay6) obj;
        return qp2.o(this.a, ay6Var.a) && this.b == ay6Var.b && qp2.o(this.c, ay6Var.c) && qp2.o(this.d, ay6Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ps4.c(gt2.f(this.a.hashCode() * 31, 31, this.b), this.c, 31);
    }

    public final String toString() {
        return "WorkspaceEditorState(domainDraft=" + this.a + ", domainError=" + this.b + ", nameDraft=" + this.c + ", saved=" + this.d + ")";
    }
}
