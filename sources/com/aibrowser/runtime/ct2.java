package com.aibrowser.runtime;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ct2 extends CancellationException {
    public final transient kt2 k;

    public ct2(String str, Throwable th, kt2 kt2Var) {
        super(str);
        this.k = kt2Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ct2)) {
            return false;
        }
        ct2 ct2Var = (ct2) obj;
        if (!qp2.o(ct2Var.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = ct2Var.k;
        if (obj2 == null) {
            obj2 = wz3.l;
        }
        Object obj3 = this.k;
        if (obj3 == null) {
            obj3 = wz3.l;
        }
        return qp2.o(obj2, obj3) && qp2.o(ct2Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        message.getClass();
        int iHashCode = message.hashCode() * 31;
        Object obj = this.k;
        if (obj == null) {
            obj = wz3.l;
        }
        int iHashCode2 = (obj.hashCode() + iHashCode) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.k;
        if (obj == null) {
            obj = wz3.l;
        }
        sb.append(obj);
        return sb.toString();
    }
}
