package com.aibrowser.runtime;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class xh8 {
    public static final g23 a(Collection collection, h23 h23Var) {
        Iterator it = collection.iterator();
        g23 g23Var = null;
        while (it.hasNext()) {
            g23 g23Var2 = (g23) it.next();
            if (qp2.o(g23Var2.getType(), h23Var)) {
                if (g23Var != null) {
                    lw.o("Multiple extensions handle the same extension type: ", h23Var);
                    return null;
                }
                g23Var = g23Var2;
            }
        }
        if (g23Var != null) {
            return g23Var;
        }
        lw.o("No extensions handle the extension type: ", h23Var);
        return null;
    }
}
