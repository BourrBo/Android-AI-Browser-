package com.aibrowser.runtime;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cl8 {
    public static final dh4 a(ni2 ni2Var, Context context) {
        if (ni2Var instanceof z40) {
            return o98.a(new xf(((z40) ni2Var).a));
        }
        if (!(ni2Var instanceof fn1)) {
            return new ui2(ni2Var);
        }
        Drawable drawableMutate = gl8.a(ni2Var, context.getResources()).mutate();
        drawableMutate.setFilterBitmap(true);
        return new hn1(drawableMutate);
    }
}
