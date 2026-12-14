package com.aibrowser.runtime;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ke8 {
    public static final void a(va5 va5Var) {
        va5Var.getClass();
        df3 df3VarF = qp2.F();
        ab5 ab5VarD0 = va5Var.d0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (ab5VarD0.Y()) {
            try {
                df3VarF.add(ab5VarD0.F(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    a98.a(ab5VarD0, th);
                    throw th2;
                }
            }
        }
        a98.a(ab5VarD0, null);
        ListIterator listIterator = qp2.t(df3VarF).listIterator(0);
        while (true) {
            ef2 ef2Var = (ef2) listIterator;
            if (!ef2Var.hasNext()) {
                return;
            }
            String str = (String) ef2Var.next();
            if (q06.c0(str, "room_fts_content_sync_", false)) {
                ir7.h(va5Var, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    public static final Object b(g11 g11Var, k82 k82Var, x75 x75Var, boolean z, boolean z2) {
        return le8.c(g11Var, k82Var, x75Var, z, z2);
    }
}
