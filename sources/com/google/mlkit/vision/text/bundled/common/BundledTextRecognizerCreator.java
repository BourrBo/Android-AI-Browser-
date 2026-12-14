package com.google.mlkit.vision.text.bundled.common;

import android.content.Context;
import android.os.RemoteException;
import com.aibrowser.runtime.d17;
import com.aibrowser.runtime.gi2;
import com.aibrowser.runtime.ip2;
import com.aibrowser.runtime.ld7;
import com.aibrowser.runtime.rd7;
import com.aibrowser.runtime.y14;
import com.google.android.gms.common.util.DynamiteApi;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
@DynamiteApi
public class BundledTextRecognizerCreator extends ld7 {
    public BundledTextRecognizerCreator() {
        super("com.google.mlkit.vision.text.aidls.ITextRecognizerCreator");
    }

    @Override // com.aibrowser.runtime.md7
    public d17 newTextRecognizer(gi2 gi2Var) throws RemoteException {
        throw new RemoteException("Please use newTextRecognizerWithOptions instead.");
    }

    @Override // com.aibrowser.runtime.md7
    public d17 newTextRecognizerWithOptions(gi2 gi2Var, rd7 rd7Var) {
        Context context = (Context) y14.h(gi2Var);
        ip2.i(context);
        return new d17(context, rd7Var.k, rd7Var.m, rd7Var.p, rd7Var.q);
    }
}
