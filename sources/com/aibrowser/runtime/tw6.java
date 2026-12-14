package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class tw6 implements sw6 {
    public final String b;
    public final bm2 c;
    public final bm2 d;

    public tw6(String str) {
        this.b = str;
        this.c = new bm2(str);
        this.d = new bm2(str.concat(" maximum"));
    }

    public final String toString() {
        return this.b;
    }
}
