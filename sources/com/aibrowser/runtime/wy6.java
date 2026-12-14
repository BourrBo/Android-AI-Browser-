package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wy6 {
    public static final dk2 a = new dk2(null, null);
    public static final o36 b = new o36(new jo6(5));

    public static final void a(String str, Object obj) {
        if (obj == null) {
            throw new h81(ps4.m("Can not create a ", str, " from the given input: the field ", str, " is missing"));
        }
    }
}
