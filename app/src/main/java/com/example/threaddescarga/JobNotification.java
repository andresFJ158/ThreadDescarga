package com.example.threaddescarga;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Looper;
import android.os.Handler;
import android.util.Log;
import android.widget.Toast;


public class JobNotification extends JobService {
    @Override
    public boolean onStartJob( final JobParameters params) {
        Thread backgroundThread = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Thread.sleep(3000);
                }catch (InterruptedException e){
                    Log.e("JobNotificacionStatus", "Hilo intrerrumpido, hubo error", e);
                }
                Handler handler = new Handler(Looper.getMainLooper());
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(JobNotification.this, "JobNotificacion ejecutado!", Toast.LENGTH_SHORT).show();
                    }
                });
                jobFinished(params,false);
            }
        });
        backgroundThread.start();
        return false;
    }

    @Override
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }
}
