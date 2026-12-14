package com.aibrowser.runtime;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class md extends t2 {
    public final /* synthetic */ sd n;
    public final /* synthetic */ i63 o;
    public final /* synthetic */ sd p;

    public md(sd sdVar, i63 i63Var, sd sdVar2) {
        this.n = sdVar;
        this.o = i63Var;
        this.p = sdVar2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    @Override // com.aibrowser.runtime.t2
    public final void c(View view, l3 l3Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = l3Var.a;
        this.k.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        sd sdVar = this.n;
        zd zdVar = sdVar.G;
        if (zdVar.q()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        i63 i63Var = this.o;
        i63 i63VarU = i63Var.u();
        while (true) {
            if (i63VarU == null) {
                i63VarU = null;
                break;
            } else if (i63VarU.P.c(8)) {
                break;
            } else {
                i63VarU = i63VarU.u();
            }
        }
        Integer numValueOf = i63VarU != null ? Integer.valueOf(i63VarU.l) : null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == sdVar.getSemanticsOwner().a().f) {
                numValueOf = -1;
            }
        } else {
            numValueOf = -1;
        }
        int iIntValue = numValueOf.intValue();
        l3Var.b = iIntValue;
        sd sdVar2 = this.p;
        accessibilityNodeInfo.setParent(sdVar2, iIntValue);
        int i = i63Var.l;
        int iD = zdVar.L.d(i);
        if (iD != -1) {
            dk dkVarI = ip2.I(sdVar.getAndroidViewsHandler$ui(), iD);
            if (dkVarI != null) {
                accessibilityNodeInfo.setTraversalBefore(dkVarI);
            } else {
                accessibilityNodeInfo.setTraversalBefore(sdVar2, iD);
            }
            sdVar.c(i, accessibilityNodeInfo, zdVar.N);
        }
        int iD2 = zdVar.M.d(i);
        if (iD2 != -1) {
            dk dkVarI2 = ip2.I(sdVar.getAndroidViewsHandler$ui(), iD2);
            if (dkVarI2 != null) {
                accessibilityNodeInfo.setTraversalAfter(dkVarI2);
            } else {
                accessibilityNodeInfo.setTraversalAfter(sdVar2, iD2);
            }
            sdVar.c(i, accessibilityNodeInfo, zdVar.O);
        }
    }
}
