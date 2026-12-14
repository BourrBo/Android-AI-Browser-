package com.aibrowser.runtime;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class uo1 extends to1 {
    @Override // com.aibrowser.runtime.so1, com.aibrowser.runtime.qo1
    public void b(r36 r36Var, r36 r36Var2, Window window, View view, boolean z, boolean z2) {
        vp2 ow6Var;
        r36Var.getClass();
        r36Var2.getClass();
        window.getClass();
        view.getClass();
        fo2.A(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            int i = 0;
            while (true) {
                if (!(i < viewGroup.getChildCount())) {
                    break;
                }
                int i2 = i + 1;
                View childAt = viewGroup.getChildAt(i);
                if (childAt == null) {
                    throw new IndexOutOfBoundsException();
                }
                Object tag = childAt.getTag();
                if (tag instanceof List) {
                    List list = (List) tag;
                    if (list.size() == 4 && (list.get(0) instanceof ts0)) {
                        Iterator it = ((Iterable) tag).iterator();
                        while (it.hasNext()) {
                            it.next();
                        }
                        break;
                    }
                }
                i = i2;
            }
        }
        window.setNavigationBarContrastEnforced(true);
        nv5 nv5Var = new nv5(view);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            ow6Var = new pw6(window, nv5Var);
        } else {
            ow6Var = i3 >= 30 ? new ow6(window, nv5Var) : new nw6(window, nv5Var);
        }
        ow6Var.w(!z);
        ow6Var.v(!z2);
    }
}
