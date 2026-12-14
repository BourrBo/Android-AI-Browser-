package com.aibrowser.runtime;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f48 {
    public static fu2 a(iv2 iv2Var) {
        boolean z;
        try {
            try {
                iv2Var.peek();
                z = false;
                try {
                    ku2.a.getClass();
                    return ku2.a(iv2Var);
                } catch (EOFException e) {
                    e = e;
                    if (z) {
                        return vu2.k;
                    }
                    throw new nu2(e);
                }
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
        } catch (ok3 e3) {
            throw new nu2(e3);
        } catch (IOException e4) {
            throw new nu2(e4);
        } catch (NumberFormatException e5) {
            throw new nu2(e5);
        }
    }

    public w43 b(w43 w43Var) {
        w43Var.getClass();
        return w43Var;
    }
}
