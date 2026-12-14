package com.aibrowser.runtime;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.LogRecord;

/* JADX INFO: compiled from: r8-map-id-8ac42b227e2e3586676017460bf7537ea68b3aec7478eafeda64aa902d91af77 */
/* JADX INFO: loaded from: classes.dex */
public final class qg extends Handler {
    public static final qg a = new qg();

    @Override // java.util.logging.Handler
    public final void publish(LogRecord logRecord) {
        int iMin;
        logRecord.getClass();
        CopyOnWriteArraySet copyOnWriteArraySet = pg.a;
        String loggerName = logRecord.getLoggerName();
        loggerName.getClass();
        int iA = b78.a(logRecord);
        String message = logRecord.getMessage();
        message.getClass();
        Throwable thrown = logRecord.getThrown();
        String strJ0 = (String) pg.b.get(loggerName);
        if (strJ0 == null) {
            strJ0 = j06.J0(23, loggerName);
        }
        if (Log.isLoggable(strJ0, iA)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i = 0;
            while (i < length) {
                int iL0 = j06.l0(message, '\n', i, 4);
                if (iL0 == -1) {
                    iL0 = length;
                }
                while (true) {
                    iMin = Math.min(iL0, i + 4000);
                    Log.println(iA, strJ0, message.substring(i, iMin));
                    if (iMin >= iL0) {
                        break;
                    } else {
                        i = iMin;
                    }
                }
                i = iMin + 1;
            }
        }
    }

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }
}
