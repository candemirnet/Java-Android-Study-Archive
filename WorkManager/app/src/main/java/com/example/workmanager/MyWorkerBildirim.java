package com.example.workmanager;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.app.PendingIntentCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

public class MyWorkerBildirim extends Worker {
    public MyWorkerBildirim(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {

        bildirimGoster();
        return Result.success();
    }

    private void bildirimGoster(){

        NotificationCompat.Builder  builder;
        NotificationManager manager =
                (NotificationManager) getApplicationContext().getSystemService(Context.NOTIFICATION_SERVICE);
        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity
                (getApplicationContext(), 1, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){

            String kanalId = "kanalId";
            String kanalAd = "kanalAd";
            String kanalTanim = "kanalTanim";
            int kanalOncelik = NotificationManager.IMPORTANCE_HIGH;


            NotificationChannel channel = manager.getNotificationChannel(kanalId);

            if(channel == null){
                channel = new NotificationChannel(kanalId, kanalAd, kanalOncelik);
                channel.setDescription(kanalTanim);

                manager.createNotificationChannel(channel);
            }
            builder = new NotificationCompat.Builder(getApplicationContext(), kanalId);
            builder.setContentTitle("Baslik")
                    .setContentText("icerik")
                    .setSmallIcon(R.drawable.anchor)
                    .setContentIntent(pendingIntent)
                    .setAutoCancel(true);

        }else{

            builder = new NotificationCompat.Builder(getApplicationContext());
            builder.setContentTitle("Baslik")
                    .setContentText("icerik")
                    .setSmallIcon(R.drawable.anchor)
                    .setContentIntent(pendingIntent)
                    .setAutoCancel(true)
                    .setPriority(Notification.PRIORITY_HIGH);

        }

        manager.notify(1, builder.build());

    }
}
