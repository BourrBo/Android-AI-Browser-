package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class rk3 extends tk3 implements Iterator, az2 {
    @Override // java.util.Iterator
    public final Object next() {
        b();
        int i = this.k;
        vk3 vk3Var = (vk3) this.n;
        if (i >= vk3Var.p) {
            zu3.r();
            return null;
        }
        this.k = i + 1;
        this.l = i;
        sk3 sk3Var = new sk3(vk3Var, i);
        c();
        return sk3Var;
    }
}
