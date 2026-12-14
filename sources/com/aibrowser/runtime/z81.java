package com.aibrowser.runtime;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class z81 {
    public Integer a;

    public final Integer a(KeyEvent keyEvent) {
        int iC = ko8.c(keyEvent);
        if ((Integer.MIN_VALUE & iC) != 0) {
            this.a = Integer.valueOf(iC & Integer.MAX_VALUE);
            return null;
        }
        Integer num = this.a;
        if (num == null) {
            return Integer.valueOf(iC);
        }
        this.a = null;
        int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), iC);
        Integer numValueOf = deadChar != 0 ? Integer.valueOf(deadChar) : null;
        if (numValueOf != null) {
            iC = numValueOf.intValue();
        }
        return Integer.valueOf(iC);
    }
}
