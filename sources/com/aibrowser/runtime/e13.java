package com.aibrowser.runtime;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class e13 {
    public final String a;
    public final Map b;

    public e13(String str, Map map) {
        str.getClass();
        this.a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e13)) {
            return false;
        }
        e13 e13Var = (e13) obj;
        return qp2.o(this.a, e13Var.a) && this.b.equals(e13Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r2
  0x000a: PHI (r2v8 java.lang.Iterable) = (r2v0 java.lang.Iterable), (r2v0 java.lang.Iterable), (r2v6 java.lang.Iterable) binds: [B:3:0x0008, B:6:0x0018, B:10:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    public final String toString() throws IOException {
        Iterable iterable;
        Map map = this.b;
        int size = map.size();
        Iterable iterableV = lq1.k;
        if (size == 0) {
            iterable = iterableV;
        } else {
            Iterator it = map.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (it.hasNext()) {
                    ArrayList arrayList = new ArrayList(map.size());
                    arrayList.add(new gh4(entry.getKey(), entry.getValue()));
                    do {
                        Map.Entry entry2 = (Map.Entry) it.next();
                        arrayList.add(new gh4(entry2.getKey(), entry2.getValue()));
                    } while (it.hasNext());
                    iterable = arrayList;
                } else {
                    iterableV = qp2.V(new gh4(entry.getKey(), entry.getValue()));
                    iterable = iterableV;
                }
            } else {
                iterable = iterableV;
            }
        }
        return "@" + this.a + '(' + is0.L0(iterable, null, null, null, lf1.J, 31) + ')';
    }
}
