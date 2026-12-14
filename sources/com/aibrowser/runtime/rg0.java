package com.aibrowser.runtime;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class rg0 {
    public ArrayList a;
    public ng0 b;

    public final Number a(int i) {
        return (Number) this.a.get(i);
    }

    public final boolean b() {
        return !this.a.isEmpty();
    }

    public final String toString() {
        return rg0.class.getName() + "[operands=" + this.a + ", operator=" + this.b + "]";
    }
}
