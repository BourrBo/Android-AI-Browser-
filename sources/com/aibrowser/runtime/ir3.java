package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ir3 {
    public static final ir3 b;
    public final List a;

    static {
        new ir3(qp2.W("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"));
        b = new ir3(qp2.W("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"));
    }

    public ir3(List list) {
        this.a = list;
        if (list.size() != 12) {
            lw.n("Month names must contain exactly 12 elements");
            throw null;
        }
        Iterator it = qp2.P(list).iterator();
        while (((xn2) it).m) {
            int iNextInt = ((rn2) it).nextInt();
            if (((CharSequence) this.a.get(iNextInt)).length() <= 0) {
                lw.n("A month name can not be empty");
                throw null;
            }
            for (int i = 0; i < iNextInt; i++) {
                if (qp2.o(this.a.get(iNextInt), this.a.get(i))) {
                    lw.e(ps4.n(new StringBuilder("Month names must be unique, but '"), (String) this.a.get(iNextInt), "' was repeated"));
                    throw null;
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ir3) {
            return this.a.equals(((ir3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return is0.L0(this.a, ", ", "MonthNames(", ")", hr3.r, 24);
    }
}
