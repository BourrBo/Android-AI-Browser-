package com.aibrowser.runtime;

import com.aibrowser.app.MainActivity;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class fk3 extends z34 {
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fk3(Object obj, byte b) {
        super(true);
        this.d = b;
        this.e = obj;
    }

    @Override // com.aibrowser.runtime.z34
    public final void b() {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                h80 h80Var = ((MainActivity) obj).X;
                if (h80Var.k.a()) {
                    h80Var.l.a();
                }
                break;
            default:
                ((xe) obj).A(this);
                break;
        }
    }
}
