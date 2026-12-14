package com.aibrowser.runtime;

import android.content.Context;
import com.aibrowser.app.MainActivity;
import com.aibrowser.feature.settings.AppLockPromptActivity;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class zo implements i44 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o62 b;

    public /* synthetic */ zo(o62 o62Var, byte b) {
        this.a = b;
        this.b = o62Var;
    }

    @Override // com.aibrowser.runtime.i44
    public final void a(Context context) {
        byte b = this.a;
        o62 o62Var = this.b;
        switch (b) {
            case 0:
                MainActivity mainActivity = (MainActivity) o62Var;
                mp mpVarL = mainActivity.l();
                mpVarL.c();
                ((gm2) mainActivity.n.l).j("androidx:appcompat");
                mpVarL.e();
                break;
            default:
                AppLockPromptActivity appLockPromptActivity = (AppLockPromptActivity) o62Var;
                if (!appLockPromptActivity.M) {
                    appLockPromptActivity.M = true;
                    appLockPromptActivity.N = (vt) ((u41) ((tt) appLockPromptActivity.c())).a.q.get();
                }
                break;
        }
    }
}
