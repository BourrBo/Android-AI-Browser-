package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class zh6 implements Serializable {
    public final Object k;
    public final Object l;
    public final Object m;

    public zh6(Object obj, Object obj2, Object obj3) {
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zh6)) {
            return false;
        }
        zh6 zh6Var = (zh6) obj;
        return qp2.o(this.k, zh6Var.k) && qp2.o(this.l, zh6Var.l) && qp2.o(this.m, zh6Var.m);
    }

    public final int hashCode() {
        Object obj = this.k;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.l;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.m;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.k + ", " + this.l + ", " + this.m + ')';
    }
}
