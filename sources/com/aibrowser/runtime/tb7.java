package com.aibrowser.runtime;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class tb7 implements Serializable {
    public static ub7 d(Object obj) {
        obj.getClass();
        return new ub7(obj);
    }

    public Object a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    public Object b() {
        return "";
    }

    public boolean c() {
        return false;
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public int hashCode() {
        return 2040732332;
    }
}
