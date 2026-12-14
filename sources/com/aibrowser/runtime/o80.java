package com.aibrowser.runtime;

import com.google.ai.edge.litertlm.R;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o80 implements o82 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ String l;

    public /* synthetic */ o80(int i, String str) {
        this.k = (byte) 7;
        this.l = str;
    }

    @Override // com.aibrowser.runtime.o82
    public final Object invoke(Object obj, Object obj2) {
        int i;
        int i2;
        byte b = this.k;
        String str = this.l;
        nm6 nm6Var = nm6.a;
        switch (b) {
            case 0:
                z92 z92Var = (z92) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!z92Var.N(iIntValue & 1, (iIntValue & 3) != 2)) {
                    z92Var.Q();
                } else {
                    mb6.b(this.l, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var, 0, 0, 262142);
                }
                break;
            case 1:
                z92 z92Var2 = (z92) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!z92Var2.N(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    z92Var2.Q();
                } else {
                    mb6.b(this.l, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var2, 0, 0, 262142);
                }
                break;
            case 2:
                z92 z92Var3 = (z92) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!z92Var3.N(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    z92Var3.Q();
                } else {
                    mb6.b(this.l, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var3, 0, 0, 262142);
                }
                break;
            case 3:
                z92 z92Var4 = (z92) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!z92Var4.N(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    z92Var4.Q();
                } else {
                    mb6.b(this.l, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var4, 0, 0, 262142);
                }
                break;
            case 4:
                z92 z92Var5 = (z92) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!z92Var5.N(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    z92Var5.Q();
                } else {
                    mb6.b(this.l, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var5, 0, 0, 262142);
                }
                break;
            case qs4.STRING_FIELD_NUMBER /* 5 */:
                z92 z92Var6 = (z92) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!z92Var6.N(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    z92Var6.Q();
                } else {
                    mb6.b(this.l, null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, z92Var6, 0, 24960, 241662);
                }
                break;
            case qs4.STRING_SET_FIELD_NUMBER /* 6 */:
                z92 z92Var7 = (z92) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (!z92Var7.N(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    z92Var7.Q();
                } else {
                    mb6.b(this.l, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var7, 0, 0, 262142);
                }
                break;
            case qs4.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                bt7.q(str, (z92) obj, hw2.z(1));
                break;
            default:
                z92 z92Var8 = (z92) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (!z92Var8.N(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    z92Var8.Q();
                } else {
                    if (str == null) {
                        i = -1069637644;
                        i2 = R.string.settings_user_agent_invalid;
                    } else {
                        i = -1069532337;
                        i2 = R.string.settings_user_agent_default_help;
                    }
                    mb6.b(l8.h(z92Var8, i, i2, z92Var8, false), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, z92Var8, 0, 0, 262142);
                }
                break;
        }
        return nm6Var;
    }

    public /* synthetic */ o80(String str, byte b) {
        this.k = b;
        this.l = str;
    }
}
