package com.aibrowser.runtime;

import java.io.Serializable;
import java.time.DateTimeException;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@tn5(with = yy6.class)
public final class qy6 implements Comparable<qy6>, Serializable {
    public static final py6 Companion = new py6();
    public final YearMonth k;

    public qy6(int i, int i2) {
        try {
            YearMonth yearMonthOf = YearMonth.of(i, i2);
            yearMonthOf.getClass();
            this.k = yearMonthOf;
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(qy6 qy6Var) {
        qy6 qy6Var2 = qy6Var;
        qy6Var2.getClass();
        return this.k.compareTo(qy6Var2.k);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qy6) {
            return qp2.o(this.k, ((qy6) obj).k);
        }
        return false;
    }

    public final int hashCode() {
        return this.k.hashCode();
    }

    public final String toString() {
        String str = ((DateTimeFormatter) xy6.a.getValue()).format(this.k);
        str.getClass();
        return str;
    }

    public qy6(YearMonth yearMonth) {
        yearMonth.getClass();
        this.k = yearMonth;
    }
}
