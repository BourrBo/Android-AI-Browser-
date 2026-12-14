package com.aibrowser.runtime;

import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class po extends Exception {
    public final Status k;

    /* JADX WARN: Illegal instructions before constructor call */
    public po(Status status) {
        int i = status.k;
        String str = status.l;
        super(i + ": " + (str == null ? "" : str));
        this.k = status;
    }
}
