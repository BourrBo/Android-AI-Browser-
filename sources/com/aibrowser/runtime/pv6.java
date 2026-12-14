package com.aibrowser.runtime;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class pv6 extends WindowInsetsAnimation$Callback {
    public final vn0 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public pv6(vn0 vn0Var) {
        super(vn0Var.k);
        this.d = new HashMap();
        this.a = vn0Var;
    }

    public final sv6 a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.d;
        sv6 sv6Var = (sv6) map.get(windowInsetsAnimation);
        if (sv6Var != null) {
            return sv6Var;
        }
        sv6 sv6Var2 = new sv6(0, null, 0L);
        sv6Var2.a = new qv6(windowInsetsAnimation);
        map.put(windowInsetsAnimation, sv6Var2);
        return sv6Var2;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.e(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.f(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationK = c5.k(list.get(size));
            sv6 sv6VarA = a(windowInsetsAnimationK);
            sv6VarA.a.e(windowInsetsAnimationK.getFraction());
            this.c.add(sv6VarA);
        }
        return this.a.g(mw6.c(windowInsets, null), this.b).b();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        return this.a.h(a(windowInsetsAnimation), d14.c1(bounds)).b1();
    }
}
