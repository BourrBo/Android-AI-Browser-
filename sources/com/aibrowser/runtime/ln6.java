package com.aibrowser.runtime;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ln6 {
    public static final Set a;
    public static final HashMap b;
    public static final HashMap c;
    public static final LinkedHashSet d;

    static {
        kn6[] kn6VarArrValues = kn6.values();
        ArrayList arrayList = new ArrayList(kn6VarArrValues.length);
        for (kn6 kn6Var : kn6VarArrValues) {
            arrayList.add(kn6Var.l);
        }
        a = is0.n1(arrayList);
        gn6[] gn6VarArrValues = gn6.values();
        ArrayList arrayList2 = new ArrayList(gn6VarArrValues.length);
        for (gn6 gn6Var : gn6VarArrValues) {
            arrayList2.add(gn6Var.k);
        }
        is0.n1(arrayList2);
        b = new HashMap();
        c = new HashMap();
        il3.W(new HashMap(il3.T(4)), new gh4[]{new gh4(gn6.UBYTEARRAY, cv3.e("ubyteArrayOf")), new gh4(gn6.USHORTARRAY, cv3.e("ushortArrayOf")), new gh4(gn6.UINTARRAY, cv3.e("uintArrayOf")), new gh4(gn6.ULONGARRAY, cv3.e("ulongArrayOf"))});
        kn6[] kn6VarArrValues2 = kn6.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (kn6 kn6Var2 : kn6VarArrValues2) {
            linkedHashSet.add(kn6Var2.m.f());
        }
        d = linkedHashSet;
        for (kn6 kn6Var3 : kn6.values()) {
            HashMap map = b;
            aq0 aq0Var = kn6Var3.m;
            aq0 aq0Var2 = kn6Var3.k;
            map.put(aq0Var, aq0Var2);
            c.put(aq0Var2, kn6Var3.m);
        }
    }

    public static final boolean a(s43 s43Var) {
        pq0 pq0VarA;
        if (lk6.l(s43Var) || (pq0VarA = s43Var.o0().A()) == null) {
            return false;
        }
        f91 f91VarQ = pq0VarA.q();
        return (f91VarQ instanceof ie4) && qp2.o(((je4) ((ie4) f91VarQ)).o, ey5.k) && a.contains(pq0VarA.getName());
    }
}
