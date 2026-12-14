package com.aibrowser.runtime;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rc3 implements gc5 {
    public final void a(jc5 jc5Var) {
        if (!(jc5Var instanceof ns6)) {
            zu3.g("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ", jc5Var);
            return;
        }
        ms6 ms6VarF = ((ns6) jc5Var).f();
        gm2 gm2VarJ = jc5Var.j();
        LinkedHashMap linkedHashMap = ms6VarF.a;
        LinkedHashMap linkedHashMap2 = ms6VarF.a;
        Iterator it = is0.n1(linkedHashMap.keySet()).iterator();
        while (it.hasNext()) {
            gs6 gs6Var = (gs6) linkedHashMap2.get(it.next());
            if (gs6Var != null) {
                rp8.a(gs6Var, gm2VarJ, jc5Var.m());
            }
        }
        if (is0.n1(linkedHashMap2.keySet()).isEmpty()) {
            return;
        }
        gm2VarJ.L();
    }
}
