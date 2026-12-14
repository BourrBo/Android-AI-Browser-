package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class b65 implements Serializable {
    public final Object k;

    public /* synthetic */ b65(Object obj) {
        this.k = obj;
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof a65) {
            return ((a65) obj).k;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b65) {
            return qp2.o(this.k, ((b65) obj).k);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.k;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.k;
        if (obj instanceof a65) {
            return ((a65) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
