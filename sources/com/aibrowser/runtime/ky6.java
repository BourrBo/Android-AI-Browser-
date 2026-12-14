package com.aibrowser.runtime;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class ky6 {
    public static final ky6 b;
    public jc a;

    static {
        ky6 ky6Var = new ky6();
        ky6Var.a = null;
        b = ky6Var;
    }

    public static jc a(Context context) {
        jc jcVar;
        ky6 ky6Var = b;
        synchronized (ky6Var) {
            try {
                jcVar = ky6Var.a;
                if (jcVar == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    jcVar = new jc(context);
                    ky6Var.a = jcVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jcVar;
    }
}
