package com.aibrowser.runtime;

import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillValue;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c68 {
    public static void a() {
        m66 m66Var = m66.b;
    }

    public static final void b(pc pcVar, SparseArray sparseArray) {
        m00 m00Var = pcVar.b;
        if (m00Var.a.isEmpty()) {
            return;
        }
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
            if (autofillValue.isText()) {
                autofillValue.getTextValue().toString();
                if (m00Var.a.get(Integer.valueOf(iKeyAt)) != null) {
                    zu3.c();
                    return;
                }
            } else {
                if (autofillValue.isDate()) {
                    throw new n04("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (autofillValue.isList()) {
                    throw new n04("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (autofillValue.isToggle()) {
                    throw new n04("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    public static final void c(pc pcVar, ViewStructure viewStructure) {
        m00 m00Var = pcVar.b;
        if (m00Var.a.isEmpty()) {
            return;
        }
        int iAddChildCount = viewStructure.addChildCount(m00Var.a.size());
        Iterator it = m00Var.a.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            if (entry.getValue() != null) {
                zu3.c();
                return;
            }
            ViewStructure viewStructureNewChild = viewStructure.newChild(iAddChildCount);
            viewStructureNewChild.setAutofillId(pcVar.c, iIntValue);
            viewStructureNewChild.setId(iIntValue, pcVar.a.getContext().getPackageName(), null, null);
            viewStructureNewChild.setAutofillType(1);
            throw null;
        }
    }
}
