package com.aibrowser.runtime;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tu0 implements i44 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zu0 b;

    public /* synthetic */ tu0(zu0 zu0Var, byte b) {
        this.a = b;
        this.b = zu0Var;
    }

    @Override // com.aibrowser.runtime.i44
    public final void a(Context context) {
        byte b = this.a;
        zu0 zu0Var = this.b;
        switch (b) {
            case 0:
                context.getClass();
                Bundle bundleJ = ((gm2) zu0Var.n.l).j("android:support:activity-result");
                if (bundleJ != null) {
                    xu0 xu0Var = zu0Var.s;
                    LinkedHashMap linkedHashMap = xu0Var.b;
                    LinkedHashMap linkedHashMap2 = xu0Var.a;
                    Bundle bundle = xu0Var.g;
                    ArrayList<Integer> integerArrayList = bundleJ.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleJ.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        ArrayList<String> stringArrayList2 = bundleJ.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        if (stringArrayList2 != null) {
                            xu0Var.d.addAll(stringArrayList2);
                        }
                        Bundle bundle2 = bundleJ.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        if (bundle2 != null) {
                            bundle.putAll(bundle2);
                        }
                        int size = stringArrayList.size();
                        for (int i = 0; i < size; i++) {
                            String str = stringArrayList.get(i);
                            if (linkedHashMap.containsKey(str)) {
                                Integer num = (Integer) linkedHashMap.remove(str);
                                if (!bundle.containsKey(str)) {
                                    pj6.Q(linkedHashMap2).remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i);
                            num2.getClass();
                            int iIntValue = num2.intValue();
                            String str2 = stringArrayList.get(i);
                            str2.getClass();
                            String str3 = str2;
                            linkedHashMap2.put(Integer.valueOf(iIntValue), str3);
                            xu0Var.b.put(str3, Integer.valueOf(iIntValue));
                        }
                        break;
                    }
                }
                break;
            default:
                n62 n62Var = (n62) ((o62) zu0Var).F.l;
                n62Var.b0.b(n62Var, n62Var, null);
                break;
        }
    }
}
