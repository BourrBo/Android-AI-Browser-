package com.aibrowser.runtime;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class su0 implements hc5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ su0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // com.aibrowser.runtime.hc5
    public final Bundle a() {
        gh4[] gh4VarArr;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Bundle bundle = new Bundle();
                xu0 xu0Var = ((zu0) obj).s;
                xu0Var.getClass();
                LinkedHashMap linkedHashMap = xu0Var.b;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(linkedHashMap.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(linkedHashMap.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(xu0Var.d));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(xu0Var.g));
                return bundle;
            case 1:
                Map mapD = ((vb5) obj).d();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : mapD.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle2.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle2;
            case 2:
                o62 o62Var = (o62) obj;
                while (o62.k(((n62) o62Var.F.l).b0)) {
                }
                o62Var.G.d(bd3.ON_STOP);
                return new Bundle();
            case 3:
                return ((a72) obj).W();
            default:
                s00 s00Var = (s00) obj;
                for (Map.Entry entry2 : il3.Y((LinkedHashMap) s00Var.d).entrySet()) {
                    s00Var.l((String) entry2.getKey(), ((xy5) entry2.getValue()).getValue());
                }
                for (Map.Entry entry3 : il3.Y((LinkedHashMap) s00Var.b).entrySet()) {
                    s00Var.l((String) entry3.getKey(), ((hc5) entry3.getValue()).a());
                }
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) s00Var.a;
                if (linkedHashMap2.isEmpty()) {
                    gh4VarArr = new gh4[0];
                } else {
                    ArrayList arrayList = new ArrayList(linkedHashMap2.size());
                    for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                        arrayList.add(new gh4((String) entry4.getKey(), entry4.getValue()));
                    }
                    gh4VarArr = (gh4[]) arrayList.toArray(new gh4[0]);
                }
                return ds3.B((gh4[]) Arrays.copyOf(gh4VarArr, gh4VarArr.length));
        }
    }
}
