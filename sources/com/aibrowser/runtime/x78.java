package com.aibrowser.runtime;

import android.system.Os;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x78 {
    public static int a(AccessibilityManager accessibilityManager, int i, int i2) {
        return accessibilityManager.getRecommendedTimeoutMillis(i, i2);
    }

    public static final void b(ul4 ul4Var, Throwable th) throws Throwable {
        zt4 zt4Var = ul4Var.b;
        Thread threadCurrentThread = Thread.currentThread();
        long id = threadCurrentThread.getId();
        fd6 fd6VarB = zt4Var.o;
        fd6 fd6Var = zt4Var.p;
        if (fd6VarB == null || fd6VarB.n != id) {
            if (fd6Var == null || fd6Var.n != id) {
                fd6VarB = zt4Var.b(id, Os.gettid(), threadCurrentThread.getName());
                zt4Var.p = zt4Var.o;
                zt4Var.o = fd6VarB;
            } else {
                fd6VarB = fd6Var;
            }
        }
        vq1 vq1Var = fd6VarB.k;
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            stackTraceElement.getClassName();
            stackTraceElement.getMethodName();
            stackTraceElement.getFileName();
            stackTraceElement.getLineNumber();
        }
        throw th;
    }
}
