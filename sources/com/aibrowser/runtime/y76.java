package com.aibrowser.runtime;

import android.content.ClipData;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y76 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ d86 l;

    public /* synthetic */ y76(d86 d86Var, byte b) {
        this.k = b;
        this.l = d86Var;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.k;
        String string = null;
        d86 d86Var = this.l;
        switch (b) {
            case 0:
                d86Var.i1();
                d86Var.C.b();
                ClipData clipData = ((dr0) obj).a;
                int itemCount = clipData.getItemCount();
                boolean z = false;
                for (int i = 0; i < itemCount; i++) {
                    z = z || clipData.getItemAt(i).getText() != null;
                }
                if (z) {
                    StringBuilder sb = new StringBuilder();
                    int itemCount2 = clipData.getItemCount();
                    boolean z2 = false;
                    for (int i2 = 0; i2 < itemCount2; i2++) {
                        CharSequence text = clipData.getItemAt(i2).getText();
                        if (text != null) {
                            if (z2) {
                                sb.append("\n");
                            }
                            sb.append(text);
                            z2 = true;
                        }
                    }
                    string = sb.toString();
                }
                ms7.a(d86Var);
                if (string != null) {
                    bg6.h(d86Var.A, string, false, false, 30);
                }
                return Boolean.TRUE;
            default:
                qp2.U(d86Var.S0(), null, g31.n, new a86((n03) obj, d86Var, ((Boolean) obj2).booleanValue(), null), 1);
                return nm6.a;
        }
    }
}
