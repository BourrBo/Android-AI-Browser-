package com.aibrowser.runtime;

import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import com.aibrowser.app.MainActivity;
import com.google.ai.edge.litertlm.R;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class nv5 implements wa5, um, kq6 {
    public final /* synthetic */ byte k;
    public Object l;

    public nv5(long[] jArr) {
        kt3 kt3Var;
        this.k = (byte) 0;
        if (jArr != null) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
            kt3Var = new kt3(jArrCopyOf.length);
            int i = kt3Var.b;
            if (i < 0) {
                yn7.g("");
                throw null;
            }
            if (jArrCopyOf.length != 0) {
                kt3Var.b(jArrCopyOf.length + i);
                long[] jArr2 = kt3Var.a;
                int i2 = kt3Var.b;
                if (i != i2) {
                    ix.x0(jArr2, jArr2, jArrCopyOf.length + i, i, i2);
                }
                ix.x0(jArrCopyOf, jArr2, i, 0, jArrCopyOf.length);
                kt3Var.b += jArrCopyOf.length;
            }
        } else {
            kt3Var = new kt3();
        }
        this.l = kt3Var;
    }

    @Override // com.aibrowser.runtime.kq6, com.aibrowser.runtime.hq6
    public boolean a() {
        return false;
    }

    @Override // com.aibrowser.runtime.hq6
    public long b(tm tmVar, tm tmVar2, tm tmVar3) {
        return ((u51) this.l).b(tmVar, tmVar2, tmVar3);
    }

    @Override // com.aibrowser.runtime.hq6
    public tm c(long j, tm tmVar, tm tmVar2, tm tmVar3) {
        return ((u51) this.l).c(j, tmVar, tmVar2, tmVar3);
    }

    @Override // com.aibrowser.runtime.hq6
    public tm d(tm tmVar, tm tmVar2, tm tmVar3) {
        return ((u51) this.l).d(tmVar, tmVar2, tmVar3);
    }

    public void e() {
        View view = (View) this.l;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    @Override // com.aibrowser.runtime.hq6
    public tm f(long j, tm tmVar, tm tmVar2, tm tmVar3) {
        return ((u51) this.l).f(j, tmVar, tmVar2, tmVar3);
    }

    @Override // com.aibrowser.runtime.um
    public u02 get(int i) {
        switch (this.k) {
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                return (a12) this.l;
            default:
                return (u02) this.l;
        }
    }

    public void i() {
        int i;
        TypedValue typedValue = new TypedValue();
        MainActivity mainActivity = (MainActivity) this.l;
        Resources.Theme theme = mainActivity.getTheme();
        theme.resolveAttribute(R.attr.windowSplashScreenBackground, typedValue, true);
        if (theme.resolveAttribute(R.attr.windowSplashScreenAnimatedIcon, typedValue, true)) {
            a88.a(mainActivity, typedValue.resourceId);
        }
        theme.resolveAttribute(R.attr.splashScreenIconSize, typedValue, true);
        if (!theme.resolveAttribute(R.attr.postSplashScreenTheme, typedValue, true) || (i = typedValue.resourceId) == 0) {
            return;
        }
        mainActivity.setTheme(i);
    }

    public void j() {
        View viewFindViewById;
        View view = (View) this.l;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(android.R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new aj(viewFindViewById, (byte) 4));
    }

    @Override // com.aibrowser.runtime.wa5
    public va5 q(String str) {
        str.getClass();
        g26 g26Var = (g26) this.l;
        String databaseName = g26Var.getDatabaseName();
        if (databaseName == null) {
            if (!str.equals(":memory:")) {
                lw.e(ps4.l("This driver is configured to open an in-memory database but a file-based named '", str, "' was requested."));
                return null;
            }
        } else if (!databaseName.equals(str) && !j06.E0('/', databaseName, databaseName).equals(j06.E0('/', str, str))) {
            zu3.q("This driver is configured to open a database named '", g26Var.getDatabaseName(), "' but '", str, "' was requested.");
            return null;
        }
        return new f26(g26Var.B());
    }

    public String toString() {
        switch (this.k) {
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                return l8.j(new StringBuilder("<"), (String) this.l, '>');
            default:
                return super.toString();
        }
    }

    @Override // com.aibrowser.runtime.wa5
    public boolean u() {
        return true;
    }

    public /* synthetic */ nv5(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    public nv5(float f, float f2, tm tmVar) {
        um nv5Var;
        this.k = (byte) 10;
        int[] iArr = iq6.a;
        if (tmVar == null && f == 1.0f && f2 == 1500.0f) {
            nv5Var = mb1.k;
        } else if (tmVar != null) {
            nv5Var = new ln3(f, f2, tmVar);
        } else {
            nv5Var = new nv5(f, f2);
        }
        this.l = new u51(nv5Var);
    }

    public nv5(wc1 wc1Var) {
        this.k = (byte) 4;
        this.l = new q02(nx5.a, wc1Var);
    }

    public nv5(g26 g26Var) {
        this.k = (byte) 5;
        g26Var.getClass();
        this.l = g26Var;
    }

    public nv5(View view) {
        this.k = (byte) 2;
        if (Build.VERSION.SDK_INT >= 30) {
            kw5 kw5Var = new kw5(view, (byte) 1);
            kw5Var.m = view;
            this.l = kw5Var;
            return;
        }
        this.l = new nv5((Object) view, (byte) 1);
    }

    public nv5(Window window, View view) {
        this.k = (byte) 11;
        nv5 nv5Var = new nv5(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.l = new pw6(window, nv5Var);
        } else if (i >= 30) {
            this.l = new ow6(window, nv5Var);
        } else {
            this.l = new nw6(window, nv5Var);
        }
    }

    public /* synthetic */ nv5() {
        this.k = (byte) 7;
    }

    public nv5(float f, float f2) {
        this.k = (byte) 8;
        this.l = new a12(f, f2);
    }
}
