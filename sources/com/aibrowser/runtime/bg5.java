package com.aibrowser.runtime;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class bg5 {
    public final String a;
    public final String b;
    public final LinkedHashSet c;
    public final Set d;
    public final boolean e;

    public bg5(String str, String str2, LinkedHashSet linkedHashSet, Set set, boolean z) {
        str2.getClass();
        set.getClass();
        this.a = str;
        this.b = str2;
        this.c = linkedHashSet;
        this.d = set;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bg5)) {
            return false;
        }
        bg5 bg5Var = (bg5) obj;
        return this.a.equals(bg5Var.a) && qp2.o(this.b, bg5Var.b) && this.c.equals(bg5Var.c) && qp2.o(this.d, bg5Var.d) && this.e == bg5Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + gt2.f((this.d.hashCode() + ((this.c.hashCode() + ps4.c(this.a.hashCode() * 31, this.b, 31)) * 31)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sbR = ps4.r("SearchConnectorDraft(name=", this.a, ", baseUrl=", this.b, ", categories=");
        sbR.append(this.c);
        sbR.append(", certificatePins=");
        sbR.append(this.d);
        sbR.append(", authenticated=");
        sbR.append(this.e);
        sbR.append(", enabled=false)");
        return sbR.toString();
    }
}
