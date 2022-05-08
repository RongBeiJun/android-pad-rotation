package hmsr.rbj.autorotation.qs.service;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;

import java.io.IOException;


public class QSTileService extends TileService {

        public static final String TAG = QSTileService.class.getSimpleName();
        private Context context;
        private Toast toast;
        Intent serviceIntent;

        @Override
        public void onTileAdded() {
                super.onTileAdded();
                // 当用户添加Tile到快速设置区域时调用，可以在这里进行一次性的初始化操作。

                Log.d(TAG, "onTileAdded()============");
                try {
                        Process proc = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:accelerometer_rotation --bind value:i:0");
                } catch (IOException e) {
                        e.printStackTrace();
                }

        }

        @Override
        public void onStartListening() {
                super.onStartListening();
                // 当Tile变为可见时调用，这里可以进行更新Tile，注册监听或回调等操作。
                Log.d(TAG, "onStartListening()============");
                boolean isrun = isRunService(getApplicationContext(),"hmsr.rbj.autorotation.qs.service.AutoService");
                Tile tile = getQsTile();
                if (tile == null) {
                        return;
                }
                if(isrun){
                        tile.setState(Tile.STATE_ACTIVE);
                        //更新快速设置面板上的图块的颜色，状态为开.
                }
                if(!isrun){
                        tile.setState(Tile.STATE_INACTIVE);
                        //更新快速设置面板上的图块的颜色，状态为关.
                }
                tile.updateTile();

        }

        @Override
        public void onStopListening() {
                super.onStopListening();
                // 当Tile变为不可见时调用，这里可以进行注销监听或回调等操作。
                Log.d(TAG, "onStopListening()============");
        }

        @Override
        public void onTileRemoved() {
                super.onTileRemoved();
                // 当用户从快速设置区域移除一个Tile时调用，这里不要做有关于此Tile的任何操作。
                Log.d(TAG, "onTileRemoved()============");
                try {
                        Process proc = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:accelerometer_rotation --bind value:i:0");
                } catch (IOException e) {
                        e.printStackTrace();
                }
        }
        @Override
        public void onClick() {
                super.onClick();
                // 这里可以响应用户点击Tile的操作
                Log.d(TAG, "onClick()============");
                //获取自定义的Tile.
                Tile tile = getQsTile();
                if (tile == null) {
                        return;
                }
                serviceIntent=new Intent();

//                SharedPreferences rong = getSharedPreferences("Rong",MODE_PRIVATE);
//                @SuppressLint("CommitPrefEdits") SharedPreferences.Editor editor = rong.edit();
                Log.d("QSTileService", "Tile state: " + tile.getState());
                switch (tile.getState()) {
                        case Tile.STATE_ACTIVE:
                                //当前状态是开，设置状态为关闭.
//                                editor.putBoolean("autoopen",false);
//                                editor.apply();
//                                int aaaa = rong.getInt("rotate",0);
//                                Log.i("rotate", String.valueOf(aaaa));
                                serviceIntent.setComponent(new ComponentName("hmsr.rbj.autorotation", "hmsr.rbj.autorotation.qs.service.AutoService"));
                                stopService(serviceIntent);

                                tile.setState(Tile.STATE_INACTIVE);
                                //更新快速设置面板上的图块的颜色，状态为关.
                                tile.updateTile();
                                break;
                        case Tile.STATE_UNAVAILABLE:
                                break;
                        case Tile.STATE_INACTIVE:
                                //当前状态是关，设置状态为开.
                                try {
                                        Process proc = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:accelerometer_rotation --bind value:i:0");
                                } catch (IOException e) {
                                        e.printStackTrace();
                                }
//                                editor.putBoolean("autoopen",true);
//                                editor.apply();
//                                int bbbb = rong.getInt("rotate",0);
//                                Log.i("rotate", String.valueOf(bbbb));
                                serviceIntent.setComponent(new ComponentName("hmsr.rbj.autorotation", "hmsr.rbj.autorotation.qs.service.AutoService"));
                                startForegroundService(serviceIntent);

                                tile.setState(Tile.STATE_ACTIVE);
                                //更新快速设置面板上的图块的颜色，状态为开.
                                tile.updateTile();
                                break;
                        default:
                                break;
                }
        }
        public boolean isRunService(Context context,String serviceName) {
                ActivityManager manager = (ActivityManager) context.getSystemService(ACTIVITY_SERVICE);
                for (ActivityManager.RunningServiceInfo service : manager.getRunningServices(Integer.MAX_VALUE)) {
                        if (serviceName.equals(service.service.getClassName())) {
                                return true;
                        }
                }
                return false;
        }
}