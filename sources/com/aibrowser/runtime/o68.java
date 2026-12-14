package com.aibrowser.runtime;

import android.graphics.ColorFilter;
import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o68 {
    public static final ColorFilter a(g50 g50Var) {
        return g50Var.a;
    }

    public static final boolean b(KeyEvent keyEvent) {
        return keyEvent.getAction() == 0 && !Character.isISOControl(keyEvent.getUnicodeChar());
    }
}
