package com.aibrowser.runtime;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class mq implements sq, DialogInterface.OnClickListener {
    public pa k;
    public nq l;
    public CharSequence m;
    public final /* synthetic */ tq n;

    public mq(tq tqVar) {
        this.n = tqVar;
    }

    @Override // com.aibrowser.runtime.sq
    public final boolean b() {
        pa paVar = this.k;
        if (paVar != null) {
            return paVar.isShowing();
        }
        return false;
    }

    @Override // com.aibrowser.runtime.sq
    public final int c() {
        return 0;
    }

    @Override // com.aibrowser.runtime.sq
    public final void d(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // com.aibrowser.runtime.sq
    public final void dismiss() {
        pa paVar = this.k;
        if (paVar != null) {
            paVar.dismiss();
            this.k = null;
        }
    }

    @Override // com.aibrowser.runtime.sq
    public final CharSequence e() {
        return this.m;
    }

    @Override // com.aibrowser.runtime.sq
    public final Drawable f() {
        return null;
    }

    @Override // com.aibrowser.runtime.sq
    public final void i(CharSequence charSequence) {
        this.m = charSequence;
    }

    @Override // com.aibrowser.runtime.sq
    public final void k(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // com.aibrowser.runtime.sq
    public final void l(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // com.aibrowser.runtime.sq
    public final void m(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // com.aibrowser.runtime.sq
    public final void n(int i, int i2) {
        if (this.l == null) {
            return;
        }
        tq tqVar = this.n;
        oa oaVar = new oa(tqVar.getPopupContext());
        ka kaVar = (ka) oaVar.m;
        CharSequence charSequence = this.m;
        if (charSequence != null) {
            kaVar.d = charSequence;
        }
        nq nqVar = this.l;
        int selectedItemPosition = tqVar.getSelectedItemPosition();
        kaVar.i = nqVar;
        kaVar.j = this;
        kaVar.m = selectedItemPosition;
        kaVar.l = true;
        pa paVarB = oaVar.b();
        this.k = paVarB;
        AlertController$RecycleListView alertController$RecycleListView = paVarB.q.e;
        alertController$RecycleListView.setTextDirection(i);
        alertController$RecycleListView.setTextAlignment(i2);
        this.k.show();
    }

    @Override // com.aibrowser.runtime.sq
    public final int o() {
        return 0;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        tq tqVar = this.n;
        tqVar.setSelection(i);
        if (tqVar.getOnItemClickListener() != null) {
            tqVar.performItemClick(null, i, this.l.getItemId(i));
        }
        dismiss();
    }

    @Override // com.aibrowser.runtime.sq
    public final void p(ListAdapter listAdapter) {
        this.l = (nq) listAdapter;
    }
}
