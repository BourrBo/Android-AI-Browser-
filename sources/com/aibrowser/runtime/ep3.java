package com.aibrowser.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ep3 extends un5 {
    public final List k;
    public final String l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ep3(String str, String str2) {
        this(ps4.m("Field '", str, "' is required for type with serial name '", str2, "', but it was missing"), null, qp2.V(str), str2);
        str2.getClass();
    }

    public ep3(String str, Throwable th, List list, String str2) {
        super(str, th);
        this.k = list;
        this.l = str2;
    }
}
