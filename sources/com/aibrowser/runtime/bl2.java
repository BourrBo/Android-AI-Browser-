package com.aibrowser.runtime;

import android.content.Context;
import android.view.GestureDetector;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class bl2 {
    public final hd a;
    public int b = 0;
    public boolean c;
    public final GestureDetector d;

    public bl2(Context context, hd hdVar) {
        this.a = hdVar;
        this.d = new GestureDetector(context, new al2(this));
    }
}
