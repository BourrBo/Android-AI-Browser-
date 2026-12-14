package com.aibrowser.runtime;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class s62 implements y4 {
    public final /* synthetic */ byte k;
    public final /* synthetic */ a72 l;

    public /* synthetic */ s62(a72 a72Var, byte b) {
        this.k = b;
        this.l = a72Var;
    }

    @Override // com.aibrowser.runtime.y4
    public final void c(Object obj) {
        byte b = this.k;
        a72 a72Var = this.l;
        switch (b) {
            case 0:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i = 0; i < arrayList.size(); i++) {
                    iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
                }
                w62 w62Var = (w62) a72Var.F.pollFirst();
                if (w62Var == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                } else {
                    String str = w62Var.k;
                    if (a72Var.c.p(str) == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                    }
                }
                break;
            case 1:
                x4 x4Var = (x4) obj;
                w62 w62Var2 = (w62) a72Var.F.pollLast();
                if (w62Var2 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                } else {
                    String str2 = w62Var2.k;
                    int i2 = w62Var2.l;
                    l62 l62VarP = a72Var.c.p(str2);
                    if (l62VarP == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                    } else {
                        l62VarP.F(i2, x4Var.k, x4Var.l);
                    }
                }
                break;
            default:
                x4 x4Var2 = (x4) obj;
                w62 w62Var3 = (w62) a72Var.F.pollFirst();
                if (w62Var3 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                } else {
                    String str3 = w62Var3.k;
                    int i3 = w62Var3.l;
                    l62 l62VarP2 = a72Var.c.p(str3);
                    if (l62VarP2 == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                    } else {
                        l62VarP2.F(i3, x4Var2.k, x4Var2.l);
                    }
                }
                break;
        }
    }
}
