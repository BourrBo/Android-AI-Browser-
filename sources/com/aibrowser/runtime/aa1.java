package com.aibrowser.runtime;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class aa1 implements dj0 {
    public static final Set b = ix.f1(new Integer[]{300, 301, 404, 405, 410, 414, 501});

    @Override // com.aibrowser.runtime.dj0
    public final Object a(uy3 uy3Var, ty3 ty3Var, uy3 uy3Var2, a74 a74Var, py3 py3Var) {
        int i = uy3Var2.a;
        if (i != 304 || uy3Var == null) {
            if (200 > i || i >= 300) {
                if (!b.contains(new Integer(i))) {
                    return cj0.b;
                }
            }
            return new cj0(uy3Var2);
        }
        sy3 sy3Var = uy3Var.d;
        sy3 sy3Var2 = uy3Var2.d;
        sy3Var.getClass();
        Map map = sy3Var.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), is0.k1((Collection) entry.getValue()));
        }
        for (Map.Entry entry2 : sy3Var2.a.entrySet()) {
            String str = (String) entry2.getKey();
            List list = (List) entry2.getValue();
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            linkedHashMap.put(lowerCase, is0.k1(list));
        }
        return new cj0(uy3.a(uy3Var2, new sy3(il3.Y(linkedHashMap)), 39));
    }

    @Override // com.aibrowser.runtime.dj0
    public final bj0 b(uy3 uy3Var, ty3 ty3Var) {
        return new bj0(uy3Var);
    }
}
