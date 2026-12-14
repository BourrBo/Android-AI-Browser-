package com.aibrowser.runtime;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class j05 {
    public final LinkedHashMap a = new LinkedHashMap(0, 0.75f, true);
    public long b;
    public long c;
    public final /* synthetic */ pt d;

    public j05(pt ptVar, long j) {
        this.d = ptVar;
        this.b = j;
        if (j > 0) {
            return;
        }
        lw.n("maxSize <= 0");
        throw null;
    }

    public final void a(Object obj, Object obj2, i05 i05Var) {
        i05 i05Var2 = (i05) obj2;
        ((oa) this.d.b).r((xm3) obj, i05Var2.a, i05Var2.b, i05Var2.c);
    }

    public final long b() {
        long j = this.c;
        if (j != -1) {
            return j;
        }
        long jC = 0;
        for (Map.Entry entry : this.a.entrySet()) {
            jC += c(entry.getKey(), entry.getValue());
        }
        this.c = jC;
        return jC;
    }

    public final long c(Object obj, Object obj2) throws Exception {
        try {
            long j = ((i05) obj2).c;
            if (j >= 0) {
                return j;
            }
            throw new IllegalStateException(("sizeOf(" + obj + ", " + obj2 + ") returned a negative value: " + j).toString());
        } catch (Exception e) {
            this.c = -1L;
            throw e;
        }
    }

    public final void d(long j) {
        while (b() > j) {
            LinkedHashMap linkedHashMap = this.a;
            if (linkedHashMap.isEmpty()) {
                if (b() == 0) {
                    return;
                }
                lw.r("sizeOf() is returning inconsistent values");
                return;
            } else {
                Map.Entry entry = (Map.Entry) is0.C0(linkedHashMap.entrySet());
                Object key = entry.getKey();
                Object value = entry.getValue();
                linkedHashMap.remove(key);
                this.c = b() - c(key, value);
                a(key, value, null);
            }
        }
    }
}
