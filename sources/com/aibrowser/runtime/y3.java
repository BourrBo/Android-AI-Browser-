package com.aibrowser.runtime;

import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class y3 implements View.OnClickListener {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;

    public /* synthetic */ y3(Object obj, byte b) {
        this.k = b;
        this.l = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        byte b = this.k;
        Message messageObtain = null;
        messageObtain = null;
        Object obj = this.l;
        switch (b) {
            case 0:
                ((p4) obj).b();
                break;
            case 1:
                na naVar = (na) obj;
                if (view == naVar.i && (message = naVar.k) != null) {
                    messageObtain = Message.obtain(message);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                naVar.z.obtainMessage(1, naVar.b).sendToTarget();
                break;
            default:
                oe6 oe6Var = ((Toolbar) obj).V;
                mn3 mn3Var = oe6Var != null ? oe6Var.l : null;
                if (mn3Var != null) {
                    mn3Var.collapseActionView();
                }
                break;
        }
    }
}
