package com.aibrowser.runtime;

import android.app.Activity;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class oc0 implements View.OnLayoutChangeListener {
    public final /* synthetic */ Activity a;

    public oc0(Activity activity) {
        this.a = activity;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.removeOnLayoutChangeListener(this);
        Activity activity = this.a;
        if (activity != null) {
            activity.setPictureInPictureParams(uc0.S(view));
        }
    }
}
