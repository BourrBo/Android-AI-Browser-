package com.aibrowser.runtime;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p58 {
    public static hj2 a;

    public static void a(Status status, Object obj, l56 l56Var) {
        if (status.k <= 0) {
            l56Var.a.i(obj);
        } else {
            l56Var.a(status.m != null ? new f55(status) : new po(status));
        }
    }
}
