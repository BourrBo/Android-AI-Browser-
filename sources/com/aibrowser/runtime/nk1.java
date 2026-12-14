package com.aibrowser.runtime;

import android.widget.VideoView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nk1 implements z72 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ ku3 l;
    public final /* synthetic */ ku3 m;

    public /* synthetic */ nk1(ku3 ku3Var, ku3 ku3Var2, byte b) {
        this.k = b;
        this.l = ku3Var;
        this.m = ku3Var2;
    }

    @Override // com.aibrowser.runtime.z72
    public final Object a() {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        ku3 ku3Var = this.m;
        ku3 ku3Var2 = this.l;
        switch (b) {
            case 0:
                ba0 ba0Var = (ba0) ku3Var2.getValue();
                if (ba0Var != null) {
                    ba0Var.hide();
                }
                VideoView videoView = (VideoView) ku3Var.getValue();
                if (videoView != null) {
                    videoView.stopPlayback();
                }
                break;
            default:
                ku3Var2.setValue(Boolean.FALSE);
                ku3Var.setValue(Boolean.TRUE);
                break;
        }
        return nm6Var;
    }
}
