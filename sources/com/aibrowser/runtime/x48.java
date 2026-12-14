package com.aibrowser.runtime;

import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class x48 {
    public static w2 a(Locale locale) {
        w2 w2Var = w2.f;
        if (w2Var != null) {
            return w2Var;
        }
        w2 w2Var2 = new w2((byte) 1);
        w2Var2.d = BreakIterator.getWordInstance(locale);
        w2.f = w2Var2;
        return w2Var2;
    }

    public static final int b(ap3 ap3Var) {
        return System.identityHashCode(ap3Var);
    }
}
