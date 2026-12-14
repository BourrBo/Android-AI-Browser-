package com.aibrowser.runtime;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class uc1 implements fn5 {
    public final CharSequence a;
    public final int b;
    public final o82 c;

    public uc1(CharSequence charSequence, int i, o82 o82Var) {
        charSequence.getClass();
        this.a = charSequence;
        this.b = i;
        this.c = o82Var;
    }

    @Override // com.aibrowser.runtime.fn5
    public final Iterator iterator() {
        return new tc1(this);
    }
}
