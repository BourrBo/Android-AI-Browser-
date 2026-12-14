package com.aibrowser.runtime;

import java.io.Serializable;
import java.time.DateTimeException;
import java.time.LocalTime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5(with = nh3.class)
public final class jh3 implements Comparable<jh3>, Serializable {
    public static final ih3 Companion = new ih3();
    public final LocalTime k;

    static {
        LocalTime localTime = LocalTime.MIN;
        localTime.getClass();
        new jh3(localTime);
        LocalTime localTime2 = LocalTime.MAX;
        localTime2.getClass();
        new jh3(localTime2);
    }

    public jh3(int i, int i2, int i3, int i4) {
        try {
            LocalTime localTimeOf = LocalTime.of(i, i2, i3, i4);
            localTimeOf.getClass();
            this.k = localTimeOf;
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(jh3 jh3Var) {
        jh3 jh3Var2 = jh3Var;
        jh3Var2.getClass();
        return this.k.compareTo(jh3Var2.k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jh3) {
            return qp2.o(this.k, ((jh3) obj).k);
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        String string = this.k.toString();
        string.getClass();
        return string;
    }

    public jh3(LocalTime localTime) {
        localTime.getClass();
        this.k = localTime;
    }
}
