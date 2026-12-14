package com.aibrowser.runtime;

import android.util.Log;
import com.google.ai.edge.litertlm.R;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class c40 implements c24 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ h40 l;

    public /* synthetic */ c40(h40 h40Var, byte b) {
        this.k = b;
        this.l = h40Var;
    }

    @Override // com.aibrowser.runtime.c24
    public final void O(Object obj) {
        byte b = this.k;
        h40 h40Var = this.l;
        switch (b) {
            case 0:
                a40 a40Var = (a40) obj;
                if (a40Var != null) {
                    int i = a40Var.a;
                    CharSequence charSequence = a40Var.b;
                    switch (i) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case qs4.STRING_FIELD_NUMBER /* 5 */:
                        case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                        case qs4.BYTES_FIELD_NUMBER /* 8 */:
                        case lo8.a /* 9 */:
                        case lo8.b /* 10 */:
                        case 11:
                        case lo8.c /* 12 */:
                        case 13:
                        case 14:
                        case xb8.e /* 15 */:
                            break;
                        case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                        default:
                            i = 8;
                            break;
                    }
                    h40Var.f0();
                    if (charSequence == null) {
                        charSequence = h40Var.v(R.string.default_error_msg) + " " + i;
                    }
                    h40Var.g0(i, charSequence);
                    q40 q40Var = h40Var.j0;
                    it3 it3Var = q40Var.o;
                    if (it3Var == null) {
                        it3Var = new it3();
                        q40Var.o = it3Var;
                    }
                    q40.g(it3Var, null);
                }
                break;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    h40Var.f0();
                    q40 q40Var2 = h40Var.j0;
                    if (q40Var2.j) {
                        Executor rgVar = q40Var2.b;
                        if (rgVar == null) {
                            rgVar = new rg((byte) 2);
                        }
                        rgVar.execute(new mc(h40Var, (byte) 2));
                    } else {
                        Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
                    }
                    q40 q40Var3 = h40Var.j0;
                    it3 it3Var2 = q40Var3.q;
                    if (it3Var2 == null) {
                        it3Var2 = new it3();
                        q40Var3.q = it3Var2;
                    }
                    q40.g(it3Var2, Boolean.FALSE);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    h40Var.d0(1);
                    h40Var.e0();
                    q40 q40Var4 = h40Var.j0;
                    it3 it3Var3 = q40Var4.s;
                    if (it3Var3 == null) {
                        it3Var3 = new it3();
                        q40Var4.s = it3Var3;
                    }
                    q40.g(it3Var3, Boolean.FALSE);
                }
                break;
        }
    }
}
