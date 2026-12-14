package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class jp3 extends Exception {
    public final int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp3(String str, Exception exc) {
        super(str, exc);
        ip2.h(str, "Provided message must not be empty.");
        this.k = 13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp3(int i, String str) {
        super(str);
        ip2.h(str, "Provided message must not be empty.");
        this.k = i;
    }
}
