package com.aibrowser.runtime;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o62 extends zu0 {
    public boolean H;
    public boolean I;
    public final d45 F = new d45(new n62(this), (byte) 19);
    public final rd3 G = new rd3(this, true);
    public boolean J = true;

    public o62() {
        final byte b = 1;
        ((gm2) this.n.l).K("android:support:lifecycle", new su0(this, (byte) 2));
        final byte b2 = 0;
        this.t.add(new a01(this) { // from class: com.aibrowser.runtime.m62
            public final /* synthetic */ o62 b;

            {
                this.b = this;
            }

            @Override // com.aibrowser.runtime.a01
            public final void accept(Object obj) {
                byte b3 = b2;
                o62 o62Var = this.b;
                switch (b3) {
                    case 0:
                        o62Var.F.m();
                        break;
                    default:
                        o62Var.F.m();
                        break;
                }
            }
        });
        this.v.add(new a01(this) { // from class: com.aibrowser.runtime.m62
            public final /* synthetic */ o62 b;

            {
                this.b = this;
            }

            @Override // com.aibrowser.runtime.a01
            public final void accept(Object obj) {
                byte b3 = b;
                o62 o62Var = this.b;
                switch (b3) {
                    case 0:
                        o62Var.F.m();
                        break;
                    default:
                        o62Var.F.m();
                        break;
                }
            }
        });
        g(new tu0(this, (byte) 1));
    }

    public static boolean k(a72 a72Var) {
        boolean zK = false;
        for (l62 l62Var : a72Var.c.s()) {
            if (l62Var != null) {
                if (l62Var.p() != null) {
                    zK |= k(l62Var.k());
                }
                l72 l72Var = l62Var.Z;
                cd3 cd3Var = cd3.n;
                if (l72Var != null && l72Var.m().i.compareTo(cd3Var) >= 0) {
                    l62Var.Z.c();
                    zK = true;
                }
                if (l62Var.X.i.compareTo(cd3Var) >= 0) {
                    l62Var.X.g(cd3.m);
                    zK = true;
                }
            }
        }
        return zK;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0038  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                    }
                    break;
                case 100470631:
                    if (str2.equals("--dump-dumpable")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 472614934:
                    if (str2.equals("--list-dumpables")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture")) {
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill")) {
                    }
                    break;
            }
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.H);
        printWriter.print(" mResumed=");
        printWriter.print(this.I);
        printWriter.print(" mStopped=");
        printWriter.print(this.J);
        if (getApplication() != null) {
            ba1.u(this).q(str3, printWriter);
        }
        ((n62) this.F.l).b0.w(str, fileDescriptor, printWriter, strArr);
    }

    @Override // com.aibrowser.runtime.zu0, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.F.m();
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.aibrowser.runtime.zu0, com.aibrowser.runtime.yu0, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.G.d(bd3.ON_CREATE);
        a72 a72Var = ((n62) this.F.l).b0;
        a72Var.H = false;
        a72Var.I = false;
        a72Var.O.g = false;
        a72Var.v(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        p62 p62Var = (p62) ((n62) this.F.l).b0.f.onCreateView(null, str, context, attributeSet);
        return p62Var == null ? super.onCreateView(str, context, attributeSet) : p62Var;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((n62) this.F.l).b0.m();
        this.G.d(bd3.ON_DESTROY);
    }

    @Override // com.aibrowser.runtime.zu0, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((n62) this.F.l).b0.k();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.I = false;
        a72 a72Var = ((n62) this.F.l).b0;
        if (a72Var.h != null) {
            a72Var.d();
        }
        a72Var.v(5);
        this.G.d(bd3.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.G.d(bd3.ON_RESUME);
        a72 a72Var = ((n62) this.F.l).b0;
        a72Var.H = false;
        a72Var.I = false;
        a72Var.O.g = false;
        a72Var.v(7);
    }

    @Override // com.aibrowser.runtime.zu0, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.F.m();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        d45 d45Var = this.F;
        d45Var.m();
        super.onResume();
        this.I = true;
        ((n62) d45Var.l).b0.A(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        d45 d45Var = this.F;
        d45Var.m();
        n62 n62Var = (n62) d45Var.l;
        super.onStart();
        this.J = false;
        if (!this.H) {
            this.H = true;
            a72 a72Var = n62Var.b0;
            a72Var.H = false;
            a72Var.I = false;
            a72Var.O.g = false;
            a72Var.v(4);
        }
        n62Var.b0.A(true);
        this.G.d(bd3.ON_START);
        a72 a72Var2 = n62Var.b0;
        a72Var2.H = false;
        a72Var2.I = false;
        a72Var2.O.g = false;
        a72Var2.v(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.F.m();
    }

    @Override // android.app.Activity
    public void onStop() {
        d45 d45Var;
        super.onStop();
        this.J = true;
        do {
            d45Var = this.F;
        } while (k(((n62) d45Var.l).b0));
        a72 a72Var = ((n62) d45Var.l).b0;
        a72Var.I = true;
        a72Var.O.g = true;
        a72Var.v(4);
        this.G.d(bd3.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        p62 p62Var = (p62) ((n62) this.F.l).b0.f.onCreateView(view, str, context, attributeSet);
        return p62Var == null ? super.onCreateView(view, str, context, attributeSet) : p62Var;
    }
}
