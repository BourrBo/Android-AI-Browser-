package com.aibrowser.runtime;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class pr6 {
    public static WindowInsets a(View view, WindowInsets windowInsets) {
        int i = cs6.a;
        return view.dispatchApplyWindowInsets(windowInsets);
    }
}
