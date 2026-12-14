package com.aibrowser.runtime;

import android.app.LocaleManager;
import android.content.pm.ShortcutInfo;
import android.os.LocaleList;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g3 {
    public static OnBackInvokedDispatcher a(Toolbar toolbar) {
        return toolbar.findOnBackInvokedDispatcher();
    }

    public static String b(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    public static boolean c(nn1 nn1Var) {
        return nn1Var.isSelectedChildViewEnabled();
    }

    public static boolean d(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static LocaleList e(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }

    public static void f(Object obj, LocaleList localeList) {
        ((LocaleManager) obj).setApplicationLocales(localeList);
    }

    public static final void g(cq4 cq4Var, Object obj) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (!(obj instanceof OnBackInvokedCallback) || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = cq4Var.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj);
    }

    public static final void h(cq4 cq4Var, lo loVar) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher;
        if (loVar == null || (onBackInvokedDispatcherFindOnBackInvokedDispatcher = cq4Var.findOnBackInvokedDispatcher()) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(loVar);
    }

    public static final void i(CursorAnchorInfo.Builder builder, c15 c15Var) {
        builder.setEditorBoundsInfo(b5.c().setEditorBounds(wm7.c(c15Var)).setHandwritingBounds(wm7.c(c15Var)).build());
    }

    public static final void j(CursorAnchorInfo.Builder builder, c15 c15Var) {
        builder.setEditorBoundsInfo(b5.c().setEditorBounds(wm7.c(c15Var)).setHandwritingBounds(wm7.c(c15Var)).build());
    }

    public static void k(ShortcutInfo.Builder builder) {
        builder.setExcludedFromSurfaces(0);
    }

    public static void l(nn1 nn1Var, boolean z) {
        nn1Var.setSelectedChildViewEnabled(z);
    }

    public static void m(Object obj, Object obj2) {
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
    }

    public static void n(Object obj, lo loVar) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback(loVar);
    }
}
