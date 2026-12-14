package com.aibrowser.runtime;

import android.os.Build;
import com.aibrowser.feature.settings.AppLockPromptActivity;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class st extends k40 {
    public final /* synthetic */ AppLockPromptActivity a;
    public final /* synthetic */ String b;

    public st(AppLockPromptActivity appLockPromptActivity, String str) {
        this.a = appLockPromptActivity;
        this.b = str;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // com.aibrowser.runtime.k40
    public final void a(int i, CharSequence charSequence) {
        on4 on4Var;
        charSequence.getClass();
        AppLockPromptActivity appLockPromptActivity = this.a;
        vt vtVarO = appLockPromptActivity.o();
        if (i == 1) {
            on4Var = nn4.a;
        } else if (i != 5) {
            switch (i) {
                case lo8.b /* 10 */:
                case 13:
                    on4Var = ln4.a;
                    break;
                case 11:
                case lo8.c /* 12 */:
                case 14:
                    on4Var = nn4.a;
                    break;
                default:
                    on4Var = mn4.a;
                    break;
            }
        } else {
            on4Var = ln4.a;
        }
        vtVarO.a(this.b, appLockPromptActivity, on4Var);
    }

    @Override // com.aibrowser.runtime.k40
    public final void b() {
        vt vtVarO = this.a.o();
    }

    @Override // com.aibrowser.runtime.k40
    public final void c(l40 l40Var) {
        int i = Build.VERSION.SDK_INT;
        String str = this.b;
        AppLockPromptActivity appLockPromptActivity = this.a;
        if (i < 30 && l40Var.a == null) {
            appLockPromptActivity.o().a(str, appLockPromptActivity, nn4.a);
            return;
        }
        LinkedHashMap linkedHashMap = appLockPromptActivity.o().a;
        ut utVar = (ut) linkedHashMap.get(str);
        if (utVar != null) {
            if (utVar.b != appLockPromptActivity) {
                utVar = null;
            }
            if (utVar == null) {
                return;
            }
            lc lcVar = utVar.a;
            linkedHashMap.remove(str);
            try {
                n8 n8Var = utVar.c;
                if (n8Var != null) {
                    n8Var.a();
                }
            } finally {
                lcVar.I();
            }
        }
    }
}
