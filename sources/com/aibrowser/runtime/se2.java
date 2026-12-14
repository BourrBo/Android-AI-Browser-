package com.aibrowser.runtime;

import android.content.Context;
import com.aibrowser.app.MainActivity;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class se2 implements i44 {
    public final /* synthetic */ MainActivity a;

    public se2(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // com.aibrowser.runtime.i44
    public final void a(Context context) {
        MainActivity mainActivity = this.a;
        if (mainActivity.N) {
            return;
        }
        mainActivity.N = true;
        z41 z41Var = ((u41) ((lk3) mainActivity.c())).a;
        hq8.a(mainActivity, (nc) z41Var.s.get());
        hq8.b(mainActivity, (kv) z41Var.r.get());
    }
}
