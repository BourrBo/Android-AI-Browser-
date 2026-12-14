package com.aibrowser.runtime;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class v04 {
    public Context a;
    public ArrayList b;
    public ArrayList c;
    public ArrayList d;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public byte h;
    public boolean i;
    public ba1 j;
    public boolean k;
    public Bundle l;
    public String m;
    public boolean n;
    public Notification o;
    public ArrayList p;

    public static CharSequence a(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void b(ba1 ba1Var) {
        if (this.j != ba1Var) {
            this.j = ba1Var;
            if (((v04) ba1Var.l) != this) {
                ba1Var.l = this;
                b(ba1Var);
            }
        }
    }
}
