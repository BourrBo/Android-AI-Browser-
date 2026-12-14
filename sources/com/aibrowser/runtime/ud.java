package com.aibrowser.runtime;

import android.app.Notification;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ud {
    public static void a(Notification.Action.Builder builder) {
        builder.setEmphasisHint(0);
    }

    public static final void b(nm5 nm5Var, AccessibilityEvent accessibilityEvent) {
        hm5 hm5Var = nm5Var.d;
        Object objG = hm5Var.k.g(rm5.M);
        if (objG == null) {
            objG = null;
        }
        om2 om2Var = (om2) objG;
        Object objG2 = hm5Var.k.g(rm5.I);
        int i = ((zb6) (objG2 != null ? objG2 : null)) != null ? 1 : 0;
        if (om2Var != null && om2Var.b) {
            i |= 4;
        }
        if (om2Var != null && om2Var.a) {
            i |= 2;
        }
        accessibilityEvent.setTextChangeTypes(i | accessibilityEvent.getTextChangeTypes());
    }

    public static void c(Notification.Action.Builder builder) {
        builder.setStyleHint(0);
    }
}
