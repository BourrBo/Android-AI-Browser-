package com.aibrowser.runtime;

import android.database.Cursor;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class sg0 implements xa5 {
    public final /* synthetic */ byte k;
    public final HashMap l;

    public sg0() {
        this.k = (byte) 0;
        this.l = new HashMap();
    }

    public List a(String str, List list) {
        rg0 rg0VarD = d(str);
        if (rg0VarD != null) {
            ArrayList arrayList = rg0VarD.a;
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return list;
    }

    @Override // com.aibrowser.runtime.xa5
    public Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        cr1 cr1Var = za5.o;
        while (cursor.moveToNext()) {
            long j = cursor.getLong(0);
            Long lValueOf = Long.valueOf(j);
            HashMap map = this.l;
            Set hashSet = (Set) map.get(lValueOf);
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j), hashSet);
            }
            hashSet.add(new ya5(cursor.getString(1), cursor.getString(2)));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028  */
    /* JADX WARN: Instruction removed from duplicated block: B:14:0x0028, please report this as an issue */
    public Boolean b(String str) {
        rg0 rg0VarD = d(str);
        boolean zBooleanValue = false;
        if (rg0VarD != null) {
            ArrayList arrayList = rg0VarD.a;
            if (!arrayList.isEmpty()) {
                Boolean bool = Boolean.FALSE;
                Number number = (Number) arrayList.get(0);
                if (number instanceof Integer) {
                    int iIntValue = number.intValue();
                    if (iIntValue != 0) {
                        if (iIntValue != 1) {
                            Log.w("PdfBox-Android", "Expected boolean, got " + number + ", returning default " + bool);
                        } else {
                            bool = Boolean.TRUE;
                        }
                    }
                } else {
                    Log.w("PdfBox-Android", "Expected boolean, got " + number + ", returning default " + bool);
                }
                zBooleanValue = bool.booleanValue();
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public List c(String str) {
        rg0 rg0VarD = d(str);
        if (rg0VarD == null) {
            return null;
        }
        ArrayList arrayList = rg0VarD.a;
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (int i = 1; i < arrayList2.size(); i++) {
            Number number = (Number) arrayList2.get(i - 1);
            arrayList2.set(i, Integer.valueOf(((Number) arrayList2.get(i)).intValue() + number.intValue()));
        }
        return arrayList2;
    }

    public rg0 d(String str) {
        return (rg0) this.l.get(str);
    }

    public Number e(Number number, String str) {
        rg0 rg0VarD = d(str);
        return (rg0VarD == null || rg0VarD.a.isEmpty()) ? number : rg0VarD.a(0);
    }

    public String toString() {
        switch (this.k) {
            case 0:
                return sg0.class.getName() + "[entries=" + this.l + "]";
            default:
                return super.toString();
        }
    }

    public sg0(HashMap map) {
        this.k = (byte) 1;
        this.l = map;
    }
}
