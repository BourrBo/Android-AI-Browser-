package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y81 {
    public static final y81 b;
    public final List a;

    static {
        new y81(qp2.W("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"));
        b = new y81(qp2.W("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"));
    }

    public y81(List list) {
        this.a = list;
        if (list.size() != 7) {
            lw.n("Day of week names must contain exactly 7 elements");
            throw null;
        }
        Iterator it = qp2.P(list).iterator();
        while (((xn2) it).m) {
            int iNextInt = ((rn2) it).nextInt();
            if (((CharSequence) this.a.get(iNextInt)).length() <= 0) {
                lw.n("A day-of-week name can not be empty");
                throw null;
            }
            for (int i = 0; i < iNextInt; i++) {
                if (qp2.o(this.a.get(iNextInt), this.a.get(i))) {
                    lw.e(ps4.n(new StringBuilder("Day-of-week names must be unique, but '"), (String) this.a.get(iNextInt), "' was repeated"));
                    throw null;
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y81) {
            return this.a.equals(((y81) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return is0.L0(this.a, ", ", "DayOfWeekNames(", ")", x81.r, 24);
    }
}
