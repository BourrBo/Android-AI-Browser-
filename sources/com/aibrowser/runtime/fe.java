package com.aibrowser.runtime;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fe {
    public static final fe a = new fe();

    public static PointerIcon b(Context context, yo4 yo4Var) {
        return yo4Var instanceof mh ? PointerIcon.getSystemIcon(context, ((mh) yo4Var).b) : PointerIcon.getSystemIcon(context, 1000);
    }

    public final void a(View view, yo4 yo4Var) {
        PointerIcon pointerIconB = b(view.getContext(), yo4Var);
        if (qp2.o(view.getPointerIcon(), pointerIconB)) {
            return;
        }
        view.setPointerIcon(pointerIconB);
    }
}
