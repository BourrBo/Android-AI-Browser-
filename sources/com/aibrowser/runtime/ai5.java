package com.aibrowser.runtime;

import android.content.Context;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ai5 implements k82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    public /* synthetic */ ai5(Object obj, k82 k82Var, byte b) {
        this.k = b;
        this.m = obj;
        this.l = k82Var;
    }

    @Override // com.aibrowser.runtime.k82
    public final Object A(Object obj) {
        boolean z;
        qk5 qk5Var;
        byte b = this.k;
        g11 g11Var = null;
        nm6 nm6Var = nm6.a;
        Object obj2 = this.m;
        Object obj3 = this.l;
        switch (b) {
            case 0:
                ((u03) obj).getClass();
                ((k82) obj3).A((String) obj2);
                return nm6Var;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((o82) obj3).invoke(((xf5) obj2).a, bool);
                return nm6Var;
            case 2:
                va5 va5Var = (va5) obj;
                va5Var.getClass();
                ((cj5) obj3).b.P(va5Var, (ej5) obj2);
                return nm6Var;
            case 3:
                va5 va5Var2 = (va5) obj;
                va5Var2.getClass();
                ((cj5) obj3).b.Q(va5Var2, (ArrayList) obj2);
                return nm6Var;
            case 4:
                qp2.U((d31) obj3, null, g31.n, new r12((fr0) obj2, (an) obj, g11Var, (byte) 18), 1);
                return nm6Var;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                qk5 qk5Var2 = (qk5) obj;
                ((rl5) obj2).p(qk5Var2);
                ((k82) obj3).A(qk5Var2);
                return nm6Var;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                rl5 rl5Var = (rl5) obj3;
                Context context = (Context) obj2;
                k66 k66Var = (k66) obj;
                k66Var.a();
                ds3.j0(k66Var, context.getResources(), v66.Copy, rl5Var.l(), new tl5(new uk5(rl5Var, (byte) 7), null, (byte) 0));
                v66 v66Var = v66.SelectAll;
                cm5 cm5Var = rl5Var.k;
                ArrayList arrayListF = cm5Var.f(rl5Var.n());
                if (arrayListF.isEmpty()) {
                    z = true;
                } else {
                    int size = arrayListF.size();
                    for (int i = 0; i < size; i++) {
                        qs3 qs3Var = (qs3) arrayListF.get(i);
                        an anVarE = qs3Var.e();
                        if (anVarE.l.length() != 0 && ((qk5Var = (qk5) cm5Var.a().e(qs3Var.a)) == null || Math.abs(qk5Var.a.b - qk5Var.b.b) != anVarE.l.length())) {
                            z = false;
                        }
                    }
                    z = true;
                }
                ds3.j0(k66Var, context.getResources(), v66Var, true ^ z, new tl5(new uk5(rl5Var, (byte) 9), new uk5(rl5Var, (byte) 8), (byte) 0));
                k66Var.a();
                return nm6Var;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj).getClass();
                return ((Parcel) obj3).readValue((ClassLoader) obj2);
            case qs4.BYTES_FIELD_NUMBER /* 8 */:
                va5 va5Var3 = (va5) obj;
                va5Var3.getClass();
                ((e46) obj3).b.I(va5Var3, (ArrayList) obj2);
                return nm6Var;
            case lo8.a /* 9 */:
                va5 va5Var4 = (va5) obj;
                va5Var4.getClass();
                ((g46) obj3).b.I(va5Var4, (ArrayList) obj2);
                return nm6Var;
            case lo8.b /* 10 */:
                va5 va5Var5 = (va5) obj;
                va5Var5.getClass();
                ((g46) obj3).b.H(va5Var5, (h46) obj2);
                return nm6Var;
            case 11:
                rn6 rn6Var = (rn6) obj2;
                ((Long) obj).getClass();
                float f = rn6Var.e;
                rn6Var.e = 0.0f;
                ((k82) obj3).A(Float.valueOf(f));
                return nm6Var;
            case lo8.c /* 12 */:
                va5 va5Var6 = (va5) obj;
                va5Var6.getClass();
                ((bu6) obj3).b.H(va5Var6, (fu6) obj2);
                return nm6Var;
            default:
                va5 va5Var7 = (va5) obj;
                va5Var7.getClass();
                ((bu6) obj3).b.I(va5Var7, (ArrayList) obj2);
                return nm6Var;
        }
    }

    public /* synthetic */ ai5(Object obj, Object obj2, byte b) {
        this.k = b;
        this.l = obj;
        this.m = obj2;
    }
}
