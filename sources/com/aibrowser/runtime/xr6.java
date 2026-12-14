package com.aibrowser.runtime;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import com.google.ai.edge.litertlm.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xr6 {
    public static WeakHashMap a;
    public static final or6 b = new or6();

    public static rs6 a(View view) {
        WeakHashMap weakHashMap = a;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            a = weakHashMap;
        }
        rs6 rs6Var = (rs6) weakHashMap.get(view);
        if (rs6Var != null) {
            return rs6Var;
        }
        rs6 rs6Var2 = new rs6(view);
        a.put(view, rs6Var2);
        return rs6Var2;
    }

    public static void b(View view, mw6 mw6Var) {
        WindowInsets windowInsetsB = mw6Var.b();
        if (windowInsetsB != null) {
            WindowInsets windowInsetsA = Build.VERSION.SDK_INT >= 30 ? vr6.a(view, windowInsetsB) : pr6.a(view, windowInsetsB);
            if (windowInsetsA.equals(windowInsetsB)) {
                return;
            }
            mw6.c(windowInsetsA, view);
        }
    }

    public static String[] c(aq aqVar) {
        return Build.VERSION.SDK_INT >= 31 ? wr6.a(aqVar) : (String[]) aqVar.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static n01 d(aq aqVar, n01 n01Var) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + n01Var + ", view=" + aq.class.getSimpleName() + "[" + aqVar.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return wr6.b(aqVar, n01Var);
        }
        if (((sc6) aqVar.getTag(R.id.tag_on_receive_content_listener)) == null) {
            return aqVar.b(n01Var);
        }
        n01 n01VarA = sc6.a(aqVar, n01Var);
        if (n01VarA == null) {
            return null;
        }
        return aqVar.b(n01VarA);
    }

    public static void e(View view, t2 t2Var) {
        if (t2Var == null && (ur6.a(view) instanceof s2)) {
            t2Var = new t2();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(t2Var == null ? null : t2Var.l);
    }

    public static void f(View view, CharSequence charSequence) {
        new nr6((byte) 1).b(view, charSequence);
        or6 or6Var = b;
        if (charSequence == null) {
            or6Var.k.remove(view);
            view.removeOnAttachStateChangeListener(or6Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(or6Var);
        } else {
            or6Var.k.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(or6Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(or6Var);
            }
        }
    }
}
