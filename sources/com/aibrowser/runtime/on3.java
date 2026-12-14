package com.aibrowser.runtime;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class on3 extends FrameLayout implements es0 {
    public final CollapsibleActionView k;

    /* JADX WARN: Multi-variable type inference failed */
    public on3(View view) {
        super(view.getContext());
        this.k = (CollapsibleActionView) view;
        addView(view);
    }
}
