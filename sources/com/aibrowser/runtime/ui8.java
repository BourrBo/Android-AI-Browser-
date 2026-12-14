package com.aibrowser.runtime;

import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ui8 {
    public static void a(ty1 ty1Var, pj4 pj4Var) {
        if (ty1Var.w(pj4Var)) {
            return;
        }
        try {
            ty1Var.J(pj4Var, false).close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    public static final void b(ty1 ty1Var, pj4 pj4Var) throws IOException {
        try {
            IOException iOException = null;
            for (pj4 pj4Var2 : ty1Var.x(pj4Var)) {
                try {
                    if (ty1Var.D(pj4Var2).b) {
                        b(ty1Var, pj4Var2);
                    }
                    ty1Var.m(pj4Var2);
                } catch (IOException e) {
                    if (iOException == null) {
                        iOException = e;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }
}
