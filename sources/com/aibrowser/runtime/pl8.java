package com.aibrowser.runtime;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pl8 {
    public static final en2 a(CharSequence charSequence, o0 o0Var) {
        en2 en2Var = en2.m;
        charSequence.getClass();
        o0Var.getClass();
        try {
            return w71.a((w71) o0Var.c(charSequence));
        } catch (IllegalArgumentException e) {
            throw new h81("Failed to parse an instant from '" + ((Object) charSequence) + '\'', e);
        }
    }
}
