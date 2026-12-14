package com.aibrowser.runtime;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class vt {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a(String str, Object obj, on4 on4Var) {
        nn4 nn4Var = nn4.a;
        str.getClass();
        LinkedHashMap linkedHashMap = this.a;
        ut utVar = (ut) linkedHashMap.get(str);
        if (utVar == null) {
            return;
        }
        lc lcVar = utVar.a;
        if (obj == null || utVar.b == obj) {
            linkedHashMap.remove(str);
            try {
                n8 n8Var = utVar.c;
                if (n8Var != null) {
                    n8Var.a();
                }
            } finally {
                if (on4Var instanceof kn4) {
                    on4Var = nn4Var;
                }
                lcVar.o(on4Var);
            }
        }
    }
}
