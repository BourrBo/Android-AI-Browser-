package com.aibrowser.runtime;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.text.latin.ModuleDescriptor;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class tq7 implements th8 {
    public final Context a;
    public final bc6 b;
    public boolean c;
    public boolean d;
    public final ws8 e;
    public at8 f;

    public tq7(Context context, bc6 bc6Var, ws8 ws8Var) {
        this.a = context;
        this.b = bc6Var;
        this.e = ws8Var;
    }

    @Override // com.aibrowser.runtime.th8
    public final a66 a(fm2 fm2Var) throws jp3 {
        if (this.f == null) {
            zzb();
        }
        at8 at8Var = this.f;
        ip2.i(at8Var);
        if (!this.c) {
            try {
                at8Var.f(at8Var.d(), 1);
                this.c = true;
            } catch (RemoteException e) {
                throw new jp3("Failed to init text recognizer ".concat(this.b.b()), e);
            }
        }
        int i = fm2Var.b;
        int i2 = fm2Var.c;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ej2.b.getClass();
        Bitmap bitmap = fm2Var.a;
        ip2.i(bitmap);
        y14 y14Var = new y14(bitmap);
        try {
            Parcel parcelD = at8Var.d();
            int i3 = eo7.a;
            parcelD.writeStrongBinder(y14Var);
            parcelD.writeInt(1);
            int iE = xr7.e(parcelD, 20293);
            xr7.g(parcelD, 1, 4);
            parcelD.writeInt(-1);
            xr7.g(parcelD, 2, 4);
            parcelD.writeInt(i);
            xr7.g(parcelD, 3, 4);
            parcelD.writeInt(i2);
            xr7.g(parcelD, 4, 4);
            parcelD.writeInt(0);
            xr7.g(parcelD, 5, 8);
            parcelD.writeLong(jElapsedRealtime);
            xr7.f(parcelD, iE);
            Parcel parcelE = at8Var.e(parcelD, 3);
            kt8 kt8VarCreateFromParcel = parcelE.readInt() == 0 ? null : kt8.CREATOR.createFromParcel(parcelE);
            parcelE.recycle();
            return new a66(kt8VarCreateFromParcel);
        } catch (RemoteException e2) {
            throw new jp3("Failed to run text recognizer ".concat(this.b.b()), e2);
        }
    }

    @Override // com.aibrowser.runtime.th8
    public final void b() {
        at8 at8Var = this.f;
        if (at8Var != null) {
            try {
                at8Var.f(at8Var.d(), 2);
            } catch (RemoteException e) {
                Log.e("DecoupledTextDelegate", "Failed to release text recognizer ".concat(this.b.b()), e);
            }
            this.f = null;
        }
        this.c = false;
    }

    @Override // com.aibrowser.runtime.th8
    public final void zzb() throws jp3 {
        at8 at8VarG;
        ws8 ws8Var = this.e;
        Context context = this.a;
        bc6 bc6Var = this.b;
        if (this.f != null) {
            return;
        }
        try {
            boolean zA = bc6Var.a();
            IInterface bt8Var = null;
            String str = ModuleDescriptor.MODULE_ID;
            if (zA) {
                Log.d("DecoupledTextDelegate", "Start loading thick OCR module.");
                pw5 pw5Var = fo1.c;
                if (true != bc6Var.a()) {
                    str = "com.google.android.gms.vision.ocr";
                }
                IBinder iBinderB = fo1.c(context, pw5Var, str).b("com.google.mlkit.vision.text.bundled.common.BundledTextRecognizerCreator");
                int i = ct8.d;
                if (iBinderB != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizerCreator");
                    bt8Var = iInterfaceQueryLocalInterface instanceof dt8 ? (dt8) iInterfaceQueryLocalInterface : new bt8(iBinderB, "com.google.mlkit.vision.text.aidls.ITextRecognizerCreator", (byte) 2);
                }
                at8VarG = ((bt8) bt8Var).h(new y14(context), new lt8("taser_tflite_gocrlatin_mbv2_scriptid_aksara_layout_gcn_mobile", "optional-module-text-latin", null, true, 1, "en", false));
            } else {
                Log.d("DecoupledTextDelegate", "Start loading thin OCR module.");
                nr5 nr5Var = fo1.b;
                if (true != bc6Var.a()) {
                    str = "com.google.android.gms.vision.ocr";
                }
                IBinder iBinderB2 = fo1.c(context, nr5Var, str).b("com.google.android.gms.vision.text.mlkit.TextRecognizerCreator");
                int i2 = ct8.d;
                if (iBinderB2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = iBinderB2.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizerCreator");
                    bt8Var = iInterfaceQueryLocalInterface2 instanceof dt8 ? (dt8) iInterfaceQueryLocalInterface2 : new bt8(iBinderB2, "com.google.mlkit.vision.text.aidls.ITextRecognizerCreator", (byte) 2);
                }
                at8VarG = ((bt8) bt8Var).g(new y14(context));
            }
            this.f = at8VarG;
            ws8Var.b(new qh0(bc6Var.a(), gn8.NO_ERROR), in8.ON_DEVICE_TEXT_LOAD);
        } catch (RemoteException e) {
            ws8Var.b(new qh0(bc6Var.a(), gn8.OPTIONAL_MODULE_INIT_ERROR), in8.ON_DEVICE_TEXT_LOAD);
            throw new jp3("Failed to create text recognizer ".concat(bc6Var.b()), e);
        } catch (bo1 e2) {
            ws8Var.b(new qh0(bc6Var.a(), gn8.OPTIONAL_MODULE_NOT_AVAILABLE), in8.ON_DEVICE_TEXT_LOAD);
            if (!bc6Var.a()) {
                if (!this.d) {
                    w64.b(context, bc6Var.a() ? w64.a : new tx1[]{w64.c});
                    this.d = true;
                }
                throw new jp3(14, "Waiting for the text optional module to be downloaded. Please wait.");
            }
            throw new jp3("Failed to load text module " + bc6Var.b() + ". " + e2.getMessage(), e2);
        }
    }
}
