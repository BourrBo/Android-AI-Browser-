package com.aibrowser.runtime;

import com.aibrowser.app.MainActivity;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ek3 implements f12, x82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ ek3(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // com.aibrowser.runtime.x82
    public final w82 b() {
        byte b = this.k;
        Object obj = this.l;
        switch (b) {
            case 0:
                return new r5(2, (MainActivity) obj, MainActivity.class, "applyPrivacyState", "applyPrivacyState(Lcom/aibrowser/app/AppShellUiState;)V", 4);
            default:
                return new j92(2, (yr5) obj, yr5.class, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }
    }

    @Override // com.aibrowser.runtime.f12
    public final Object d(Object obj, g11 g11Var) {
        byte b = this.k;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                int i = MainActivity.Z;
                ((MainActivity) obj2).o((lv) obj);
                return nm6Var;
            default:
                Object objI = ((yr5) obj2).l.i(g11Var, (lg4) obj);
                return objI == e31.k ? objI : nm6Var;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.k) {
            case 0:
                if ((obj instanceof f12) && (obj instanceof x82)) {
                    return b().equals(((x82) obj).b());
                }
                return false;
            default:
                if ((obj instanceof f12) && (obj instanceof x82)) {
                    return b().equals(((x82) obj).b());
                }
                return false;
        }
    }

    public final int hashCode() {
        switch (this.k) {
            case 0:
                break;
        }
        return b().hashCode();
    }
}
