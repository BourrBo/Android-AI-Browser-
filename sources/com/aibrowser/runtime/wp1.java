package com.aibrowser.runtime;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes2.dex */
public final class wp1 extends yg8 {
    public final TextView a;
    public final pp1 b;
    public boolean c = true;

    public wp1(TextView textView) {
        this.a = textView;
        this.b = new pp1(textView);
    }

    @Override // com.aibrowser.runtime.yg8
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        if (!this.c) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i = 0; i < inputFilterArr.length; i++) {
                InputFilter inputFilter = inputFilterArr[i];
                if (inputFilter instanceof pp1) {
                    sparseArray.put(i, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                if (sparseArray.indexOfKey(i3) < 0) {
                    inputFilterArr2[i2] = inputFilterArr[i3];
                    i2++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i4 = 0;
        while (true) {
            pp1 pp1Var = this.b;
            if (i4 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = pp1Var;
                return inputFilterArr3;
            }
            if (inputFilterArr[i4] == pp1Var) {
                return inputFilterArr;
            }
            i4++;
        }
    }

    @Override // com.aibrowser.runtime.yg8
    public final void b(boolean z) {
        if (z) {
            d();
        }
    }

    @Override // com.aibrowser.runtime.yg8
    public final void c(boolean z) {
        this.c = z;
        d();
        TextView textView = this.a;
        textView.setFilters(a(textView.getFilters()));
    }

    public final void d() {
        TextView textView = this.a;
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (this.c) {
            if (!(transformationMethod instanceof aq1) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                transformationMethod = new aq1(transformationMethod);
            }
        } else if (transformationMethod instanceof aq1) {
            transformationMethod = ((aq1) transformationMethod).k;
        }
        textView.setTransformationMethod(transformationMethod);
    }
}
