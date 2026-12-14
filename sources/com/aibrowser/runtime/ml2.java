package com.aibrowser.runtime;

import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class ml2 {
    public final LinkedHashMap a;

    public ml2(byte b) {
        switch (b) {
            case 1:
                this.a = new LinkedHashMap(0, 0.75f, true);
                break;
            case 2:
                this.a = new LinkedHashMap();
                break;
            default:
                this.a = new LinkedHashMap();
                break;
        }
    }

    public void a(gy2 gy2Var, k82 k82Var) {
        gy2Var.getClass();
        k82Var.getClass();
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap.containsKey(gy2Var)) {
            lw.e(ps4.l("A `initializer` with the same `clazz` has already been added: ", gy2Var.q(), "."));
        } else {
            linkedHashMap.put(gy2Var, new is6(gy2Var, k82Var));
        }
    }

    public l5 b() {
        Collection collectionValues = this.a.values();
        collectionValues.getClass();
        is6[] is6VarArr = (is6[]) collectionValues.toArray(new is6[0]);
        return new l5((is6[]) Arrays.copyOf(is6VarArr, is6VarArr.length), (byte) 2);
    }
}
