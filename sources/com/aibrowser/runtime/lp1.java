package com.aibrowser.runtime;

import android.text.Editable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class lp1 extends Editable.Factory {
    public static final Object a = new Object();
    public static volatile lp1 b;
    public static Class c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? new zw5(cls, charSequence) : super.newEditable(charSequence);
    }
}
