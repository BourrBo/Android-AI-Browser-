package com.aibrowser.runtime;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ow1 {
    public static volatile ow1 a;
    public static final ow1 b;

    static {
        ow1 ow1Var = new ow1();
        Map map = Collections.EMPTY_MAP;
        b = ow1Var;
    }

    public static ow1 a() {
        ow1 ow1Var;
        lx4 lx4Var = lx4.c;
        ow1 ow1Var2 = a;
        if (ow1Var2 != null) {
            return ow1Var2;
        }
        synchronized (ow1.class) {
            try {
                ow1Var = a;
                if (ow1Var == null) {
                    Class cls = lw1.a;
                    ow1 ow1Var3 = null;
                    if (cls != null) {
                        try {
                            ow1Var3 = (ow1) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    ow1Var = ow1Var3 != null ? ow1Var3 : b;
                    a = ow1Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ow1Var;
    }
}
