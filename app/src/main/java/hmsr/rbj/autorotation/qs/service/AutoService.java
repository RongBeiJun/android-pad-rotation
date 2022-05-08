package hmsr.rbj.autorotation.qs.service;
import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;

import java.io.IOException;

import hmsr.rbj.autorotation.R;

public class AutoService extends Service {

    private Runnable runnable;
    private Handler handler;
    private SensorManager mSensorManager;
    private Sensor mAccelerometer;
    private SensorListener mSensorListener;
    private int rotate = 0;

    @Override
    public void onCreate() {
        super.onCreate();
        Log.d("Myservice", "onCreate");

        mSensorListener = new SensorListener();
        mSensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        mAccelerometer = mSensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        startTo();


    }


    @Override
    public IBinder onBind(Intent intent){
        return null;
    }
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {

        Log.d("Myservice", "onStart");
        SharedPreferences rong = getSharedPreferences("Rong", MODE_PRIVATE);
        @SuppressLint("CommitPrefEdits") SharedPreferences.Editor editor = rong.edit();
        handler = new Handler();
        runnable = new Runnable() {
            @Override
            public void run() {
                // handler自带方法实现定时器
                handler.postDelayed(this, 1000);//每隔1s执行
                Log.d("hrar", "后台服务循环执行");


//                editor.putBoolean("running",true);
//                editor.apply();
                rotate = rong.getInt("rotate", 0);
//                Log.i("rotate", String.valueOf(rotate));
//                boolean run = rong.getBoolean("autoopen", false);
//                if (!run) {
//                    onDestroy();
//                }
                mSensorManager.registerListener(mSensorListener, mAccelerometer, SensorManager.SENSOR_DELAY_NORMAL);

            }
        };
        handler.postDelayed(runnable, 100);//延时多长时间启动定时器
        return START_STICKY_COMPATIBILITY;
    }


    class SensorListener implements SensorEventListener {
        @Override
        public void onSensorChanged(SensorEvent event) {
            // 读取加速度传感器数值，values数组0,1,2分别对应x,y,z轴的加速度

            Log.i("TAG", "onSensorChanged: " + event.values[0] + ", " + event.values[1] + ", " + event.values[2]);
            float x = event.values[0];
            float y = event.values[1];
            float z = event.values[2];

//            SharedPreferences rong = getSharedPreferences("Rong", MODE_PRIVATE);
//            int rotate = rong.getInt("rotate", 0);
            if (z < 7){
                if (y > 6){
                    try {
                        switch (rotate){
                            case 0:
                                Process proc0 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:0");
                                break;
                            case 1:
                                Process proc1 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:1");
                                break;
                            case 2:
                                Process proc2 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:2");
                                break;
                            case 3:
                                Process proc3 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:3");
                                break;
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                if (x > 6){
                    try {
                        switch (rotate){
                            case 0:
                                Process proc0 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:1");
                                break;
                            case 1:
                                Process proc1 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:2");
                                break;
                            case 2:
                                Process proc2 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:3");
                                break;
                            case 3:
                                Process proc3 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:0");
                                break;
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                if (y < -6){
                    try {
                        switch (rotate){
                            case 0:
                                Process proc0 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:2");
                                break;
                            case 1:
                                Process proc1 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:3");
                                break;
                            case 2:
                                Process proc2 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:0");
                                break;
                            case 3:
                                Process proc3 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:1");
                                break;
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
                if (x < -6){
                    try {
                        switch (rotate){
                            case 0:
                                Process proc0 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:3");
                                break;
                            case 1:
                                Process proc1 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:0");
                                break;
                            case 2:
                                Process proc2 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:1");
                                break;
                            case 3:
                                Process proc3 = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:user_rotation --bind value:i:2");
                                break;
                        }

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        @Override
        public void onAccuracyChanged(Sensor sensor, int accuracy) {
            Log.i("TAG", "onAccuracyChanged");
        }

    }
    @Override
    public void onDestroy() {
        super.onDestroy();
//        SharedPreferences rong = getSharedPreferences("Rong",MODE_PRIVATE);
//        @SuppressLint("CommitPrefEdits") SharedPreferences.Editor editor = rong.edit();
//        editor.putBoolean("running",false);
//        editor.apply();
        stopForeground(true);
        handler.removeCallbacks(runnable);
        mSensorManager.unregisterListener(mSensorListener);
        Log.d("Myservice", "onDestory");
    }
    private void startTo() {
        NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        NotificationChannel Channel = null;
        Notification notification = null;
        Channel = new NotificationChannel("Rong", "Main Service", NotificationManager.IMPORTANCE_LOW);
        Channel.enableLights(true);
        Channel.setLightColor(Color.RED);
        Channel.setShowBadge(true);
        Channel.setDescription("PowerStateService");
        Channel.setLockscreenVisibility(Notification.VISIBILITY_PUBLIC); //设置锁屏可见 VISIBILITY_PUBLIC=可见
        manager.createNotificationChannel(Channel);
        notification = new Notification.Builder(this)
                .setChannelId("Rong")
                .setContentTitle("Auto Rotation Working")//标题
                .setContentText("本通知用于Auto Rotation保活")//内容
                .setWhen(System.currentTimeMillis())
                .setSmallIcon(R.drawable.ic_baseline_crop_rotate_24)//小图标一定需要设置,否则会报错(如果不设置它启动服务前台化不会报错,但是你会发现这个通知不会启动),如果是普通通知,不设置必然报错
//                    .setLargeIcon(BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher))
                .build();
        startForeground(1, notification);//服务前台化只能使用startForeground()方法,不能使用 notificationManager.notify(1,notification); 这个只是启动通知使用的,使用这个方法你只需要等待几秒就会发现报错了
    }



}
