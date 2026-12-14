package com.aibrowser.runtime;

import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.aibrowser.app.MainActivity;
import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class mx5 extends nv5 {
    public final lx5 m;

    public mx5(MainActivity mainActivity) {
        super(mainActivity, (byte) 3);
        this.m = new lx5(this, mainActivity);
    }

    @Override // com.aibrowser.runtime.nv5
    public final void i() {
        int i;
        MainActivity mainActivity = (MainActivity) this.l;
        Resources.Theme theme = mainActivity.getTheme();
        theme.getClass();
        TypedValue typedValue = new TypedValue();
        if (theme.resolveAttribute(R.attr.postSplashScreenTheme, typedValue, true) && (i = typedValue.resourceId) != 0) {
            mainActivity.setTheme(i);
        }
        if (Build.VERSION.SDK_INT < 33) {
            View decorView = mainActivity.getWindow().getDecorView();
            decorView.getClass();
            ((ViewGroup) decorView).setOnHierarchyChangeListener(this.m);
        }
    }
}
