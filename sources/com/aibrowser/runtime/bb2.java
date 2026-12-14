package com.aibrowser.runtime;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bb2 implements tg6, va1, g56 {
    private boolean isStarted;

    @Override // com.aibrowser.runtime.tg6
    public abstract Drawable getDrawable();

    @Override // com.aibrowser.runtime.tg6
    public abstract View getView();

    @Override // com.aibrowser.runtime.g56
    public void onError(ni2 ni2Var) {
        updateImage(ni2Var);
    }

    @Override // com.aibrowser.runtime.va1
    public void onStart(od3 od3Var) {
        this.isStarted = true;
        updateAnimation();
    }

    @Override // com.aibrowser.runtime.va1
    public void onStop(od3 od3Var) {
        this.isStarted = false;
        updateAnimation();
    }

    @Override // com.aibrowser.runtime.g56
    public void onSuccess(ni2 ni2Var) {
        updateImage(ni2Var);
    }

    public abstract void setDrawable(Drawable drawable);

    public final void updateAnimation() {
        Object drawable = getDrawable();
        Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
        if (animatable == null) {
            return;
        }
        if (this.isStarted) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    public final void updateImage(ni2 ni2Var) {
        Drawable drawableA = ni2Var != null ? gl8.a(ni2Var, getView().getResources()) : null;
        Object drawable = getDrawable();
        Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
        if (animatable != null) {
            animatable.stop();
        }
        setDrawable(drawableA);
        updateAnimation();
    }

    @Override // com.aibrowser.runtime.g56
    public void onStart(ni2 ni2Var) {
        updateImage(ni2Var);
    }
}
