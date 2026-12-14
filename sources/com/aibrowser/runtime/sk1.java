package com.aibrowser.runtime;

import android.content.Context;
import android.widget.VideoView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sk1 extends VideoView {
    public final /* synthetic */ ga0 k;
    public final /* synthetic */ ku3 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk1(Context context, ga0 ga0Var, ku3 ku3Var) {
        super(context);
        this.k = ga0Var;
        this.l = ku3Var;
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public final void seekTo(int i) {
        ba0 ba0Var;
        if (this.k.a() && (ba0Var = (ba0) this.l.getValue()) != null && ba0Var.getCanUseMedia()) {
            super.seekTo(i);
        }
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public final void start() {
        ba0 ba0Var;
        if (this.k.a() && (ba0Var = (ba0) this.l.getValue()) != null && ba0Var.getCanUseMedia()) {
            super.start();
        }
    }
}
