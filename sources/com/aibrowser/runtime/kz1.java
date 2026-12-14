package com.aibrowser.runtime;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public class kz1 extends fh1 {
    public q40 A0;
    public int B0;
    public int C0;
    public ImageView D0;
    public TextView E0;
    public final Handler y0 = new Handler(Looper.getMainLooper());
    public final mc z0 = new mc(this, (byte) 5);

    @Override // com.aibrowser.runtime.fh1, com.aibrowser.runtime.l62
    public final void H(Bundle bundle) {
        super.H(bundle);
        o62 o62VarI = i();
        if (o62VarI != null) {
            ms6 ms6VarF = o62VarI.f();
            ks6 ks6VarZ = hq2.z(o62VarI);
            o31 o31VarY = hq2.y(o62VarI);
            ks6VarZ.getClass();
            o31VarY.getClass();
            u51 u51Var = new u51(ms6VarF, ks6VarZ, o31VarY);
            gy2 gy2VarB = f35.a.b(q40.class);
            String strQ = gy2VarB.q();
            if (strQ == null) {
                lw.n("Local and anonymous classes can not be ViewModels");
                return;
            }
            q40 q40Var = (q40) u51Var.t(gy2VarB, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strQ));
            this.A0 = q40Var;
            it3 it3Var = q40Var.u;
            if (it3Var == null) {
                it3Var = new it3();
                q40Var.u = it3Var;
            }
            it3Var.d(this, new u95(this, (byte) 24));
            q40 q40Var2 = this.A0;
            it3 it3Var2 = q40Var2.v;
            if (it3Var2 == null) {
                it3Var2 = new it3();
                q40Var2.v = it3Var2;
            }
            it3Var2.d(this, new sj3(this, (byte) 19));
        }
        this.B0 = f0(jz1.a());
        this.C0 = f0(R.attr.textColorSecondary);
    }

    @Override // com.aibrowser.runtime.l62
    public final void M() {
        this.O = true;
        this.y0.removeCallbacksAndMessages(null);
    }

    @Override // com.aibrowser.runtime.l62
    public final void N() {
        this.O = true;
        q40 q40Var = this.A0;
        q40Var.t = 0;
        q40Var.e(1);
        q40 q40Var2 = this.A0;
        String strV = v(com.google.ai.edge.litertlm.R.string.fingerprint_dialog_touch_sensor);
        it3 it3Var = q40Var2.v;
        if (it3Var == null) {
            it3Var = new it3();
            q40Var2.v = it3Var;
        }
        q40.g(it3Var, strV);
    }

    @Override // com.aibrowser.runtime.fh1
    public final Dialog e0() {
        int i;
        oa oaVar = new oa(a0());
        m40 m40Var = this.A0.d;
        CharSequence charSequenceV = null;
        CharSequence charSequence = m40Var != null ? (CharSequence) m40Var.b : null;
        ka kaVar = (ka) oaVar.m;
        kaVar.d = charSequence;
        View viewInflate = LayoutInflater.from(kaVar.a).inflate(com.google.ai.edge.litertlm.R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(com.google.ai.edge.litertlm.R.id.fingerprint_subtitle);
        if (textView != null) {
            m40 m40Var2 = this.A0.d;
            CharSequence charSequence2 = m40Var2 != null ? (CharSequence) m40Var2.c : null;
            if (TextUtils.isEmpty(charSequence2)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequence2);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(com.google.ai.edge.litertlm.R.id.fingerprint_description);
        if (textView2 != null) {
            this.A0.getClass();
            if (TextUtils.isEmpty(null)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText((CharSequence) null);
            }
        }
        this.D0 = (ImageView) viewInflate.findViewById(com.google.ai.edge.litertlm.R.id.fingerprint_icon);
        this.E0 = (TextView) viewInflate.findViewById(com.google.ai.edge.litertlm.R.id.fingerprint_error);
        q40 q40Var = this.A0;
        m40 m40Var3 = q40Var.d;
        if (m40Var3 != null) {
            o oVar = q40Var.e;
            i = m40Var3.a;
            if (i == 0) {
                i = oVar != null ? 15 : 255;
            }
        } else {
            i = 0;
        }
        if (z88.a(i)) {
            charSequenceV = v(com.google.ai.edge.litertlm.R.string.confirm_device_credential_password);
        } else {
            m40 m40Var4 = this.A0.d;
            if (m40Var4 != null && (charSequenceV = (CharSequence) m40Var4.d) == null) {
                charSequenceV = "";
            }
        }
        p40 p40Var = new p40(this);
        kaVar.f = charSequenceV;
        kaVar.g = p40Var;
        kaVar.k = viewInflate;
        pa paVarB = oaVar.b();
        paVarB.setCanceledOnTouchOutside(false);
        return paVarB;
    }

    public final int f0(int i) {
        Context contextL = l();
        o62 o62VarI = i();
        if (contextL == null || o62VarI == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        contextL.getTheme().resolveAttribute(i, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = o62VarI.obtainStyledAttributes(typedValue.data, new int[]{i});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    @Override // com.aibrowser.runtime.fh1, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        q40 q40Var = this.A0;
        it3 it3Var = q40Var.s;
        if (it3Var == null) {
            it3Var = new it3();
            q40Var.s = it3Var;
        }
        q40.g(it3Var, Boolean.TRUE);
    }
}
