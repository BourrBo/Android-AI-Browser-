package com.aibrowser.runtime;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gl8 {
    public static final Drawable a(ni2 ni2Var, Resources resources) {
        if (ni2Var instanceof fn1) {
            return ((fn1) ni2Var).a;
        }
        return ni2Var instanceof z40 ? new BitmapDrawable(resources, ((z40) ni2Var).a) : new x3(ni2Var, (byte) 1);
    }

    public static final ni2 b(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? new z40(((BitmapDrawable) drawable).getBitmap()) : new fn1(drawable);
    }
}
