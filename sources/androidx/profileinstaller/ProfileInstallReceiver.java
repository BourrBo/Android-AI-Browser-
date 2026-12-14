package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import com.aibrowser.runtime.b91;
import com.aibrowser.runtime.d45;
import com.aibrowser.runtime.hw;
import com.aibrowser.runtime.j98;
import com.aibrowser.runtime.xg1;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            b91.V(context, new hw((byte) 1), new d45(this, (byte) 25), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if (!"WRITE_SKIP_FILE".equals(string)) {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        d45 d45Var = new d45(this, (byte) 25);
                        new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                        new xg1((byte) 1, 11, d45Var, null).run();
                        return;
                    }
                    return;
                }
                d45 d45Var2 = new d45(this, (byte) 25);
                try {
                    b91.K(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                    new xg1((byte) 1, 10, d45Var2, null).run();
                    return;
                } catch (PackageManager.NameNotFoundException e) {
                    new xg1((byte) 1, 7, d45Var2, e).run();
                    return;
                }
            }
            return;
        }
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            Process.sendSignal(Process.myPid(), 10);
            Log.d("ProfileInstaller", "");
            setResultCode(12);
        } else {
            if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
            d45 d45Var3 = new d45(this, (byte) 25);
            if ("DROP_SHADER_CACHE".equals(string2)) {
                j98.c(context, d45Var3);
            } else if (!"SAVE_PROFILE".equals(string2)) {
                d45Var3.f(16, null);
            } else {
                Process.sendSignal(extras.getInt("EXTRA_PID", Process.myPid()), 10);
                d45Var3.f(12, null);
            }
        }
    }
}
