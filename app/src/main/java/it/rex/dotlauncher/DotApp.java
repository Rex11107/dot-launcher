package it.rex.dotlauncher;

import android.app.Application;

/** Avvio dell'app: sceglie la lingua prima che si apra qualsiasi schermata. */
public class DotApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        CrashLog.install(this);
        T.init(this);
    }

    /** L'app non è più visibile o la memoria è poca: si svuotano le cache che si possono rifare. */
    @Override
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        if (level >= TRIM_MEMORY_UI_HIDDEN || level >= TRIM_MEMORY_RUNNING_CRITICAL) {
            NewsFeed.trimMemory();
            Photos.trimMemory();
        }
    }
}
