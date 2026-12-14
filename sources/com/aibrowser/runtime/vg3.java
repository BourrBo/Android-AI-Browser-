package com.aibrowser.runtime;

import java.io.Serializable;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.Month;
import java.time.chrono.ChronoLocalDate;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5(with = zg3.class)
public final class vg3 implements Comparable<vg3>, Serializable {
    public static final tg3 Companion = new tg3();
    public final LocalDate k;

    static {
        LocalDate localDate = LocalDate.MIN;
        localDate.getClass();
        new vg3(localDate);
        LocalDate localDate2 = LocalDate.MAX;
        localDate2.getClass();
        new vg3(localDate2);
    }

    public vg3(int i, int i2, int i3) {
        try {
            LocalDate localDateOf = LocalDate.of(i, i2, i3);
            localDateOf.getClass();
            this.k = localDateOf;
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final dr3 a() {
        Month month = this.k.getMonth();
        month.getClass();
        return (dr3) dr3.l.get(month.getValue() - 1);
    }

    @Override // java.lang.Comparable
    public final int compareTo(vg3 vg3Var) {
        vg3 vg3Var2 = vg3Var;
        vg3Var2.getClass();
        return this.k.compareTo((ChronoLocalDate) vg3Var2.k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vg3) {
            return qp2.o(this.k, ((vg3) obj).k);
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

    public vg3(LocalDate localDate) {
        localDate.getClass();
        this.k = localDate;
    }
}
