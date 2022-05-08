package hmsr.rbj.autorotation.ui;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import hmsr.rbj.autorotation.R;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;


import java.io.IOException;

import hmsr.rbj.autorotation.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    boolean permission0 = false;
    boolean permission1 = false;
    boolean permission2 = false;
    boolean permission3 = false;
    boolean permission4 = false;
    boolean permission5 = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
//        ActionBar actionBar = getSupportActionBar();
//        if (actionBar != null) {
//            actionBar.hide(); // 隐藏标题栏
//        }
//        boolean btopen = true;




        SharedPreferences rong = getSharedPreferences("Rong",MODE_PRIVATE);
        @SuppressLint("CommitPrefEdits") SharedPreferences.Editor editor = rong.edit();

        editor.putBoolean("autoopen",true);
        boolean Read = rong.getBoolean("Readme",false);
        if(!Read) {
            editor.putBoolean("Readme", false);
            editor.apply();
        }

        editor.apply();
        Button allstart = findViewById(R.id.allstart);
        Button auto0 = findViewById(R.id.auto0);
        Button auto1 = findViewById(R.id.auto1);
        Button auto2 = findViewById(R.id.auto2);
        Button auto3 = findViewById(R.id.auto3);
        auto0.setVisibility(View.INVISIBLE);
        auto1.setVisibility(View.INVISIBLE);
        auto2.setVisibility(View.INVISIBLE);
        auto3.setVisibility(View.INVISIBLE);
        allstart.setOnClickListener(v -> {
            boolean Read1 = rong.getBoolean("Readme",false);
            boolean isrun = isRunService(getApplicationContext(), "hmsr.rbj.autorotation.qs.service.AutoService");
            if(!Read1) {
                //    通过AlertDialog.Builder这个类来实例化我们的一个AlertDialog的对象
                AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                //    设置Title的图标
                builder.setIcon(R.drawable.ic_baseline_crop_rotate_24);
                //    设置Title的内容
                builder.setTitle("用户须知");
                //    设置Content来显示一个信息
                builder.setMessage("本应用遵从GPLv3协议，修改/分发/传播等请注明原作者：RBJ \n" +
                        "使用方法：\n" +
                        "请先前往状态栏将Auto Rotation磁贴添加到快速磁贴区域\n" +
                        "点击初始化将判断权限，权限判断通过后请选择偏转方向\n" +
                        "偏转0与重力方向夹角逆时针0°\n" +
                        "偏转1与重力方向夹角逆时针90°\n" +
                        "偏转2与重力方向夹角逆时针180°\n" +
                        "偏转3与重力方向夹角逆时针270°\n" +
                        "看到succeeded的Toast后即可点击状态栏Auto Rotation磁贴使自动旋转工作\n" +
                        "注意：\n" +
                        "由于技术与逻辑限制，更改偏转方向请关闭磁贴且重新启动本应用\n" +
                        "本应用将自动关闭系统的自动旋转选项或者打开方向锁定选项，请知悉\n" +
                        "");
                //    设置一个PositiveButton
                builder.setPositiveButton("同意并授予权限", (dialog, which) -> {
                    request_permission();
                    try {
                        Process sutest = Runtime.getRuntime().exec("su");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    editor.putBoolean("Readme", true);
                    editor.apply();
                    boolean Read2 = rong.getBoolean("Readme",false);
                    if (Read2 && !isrun) {
                        auto0.setVisibility(View.VISIBLE);
                        auto1.setVisibility(View.VISIBLE);
                        auto2.setVisibility(View.VISIBLE);
                        auto3.setVisibility(View.VISIBLE);
                        try {
                            Process proc = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:accelerometer_rotation --bind value:i:0");
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    } else {
                        Toast.makeText(MainActivity.this, "Please close the service first", Toast.LENGTH_SHORT).show();
                    }
                });
                //    设置一个NegativeButton
                builder.setNegativeButton("算了", (dialog, which) -> {
                });
//                //    设置一个NeutralButton
//                builder.setNeutralButton("忽略", new DialogInterface.OnClickListener() {
//                    @Override
//                    public void onClick(DialogInterface dialog, int which) {
//                        Toast.makeText(MainActivity.this, "neutral: " + which, Toast.LENGTH_SHORT).show();
//                    }
//                });
                //    显示出该对话框
                builder.show();
            }

            if (Read1 && !isrun) {
                request_permission();
                auto0.setVisibility(View.VISIBLE);
                auto1.setVisibility(View.VISIBLE);
                auto2.setVisibility(View.VISIBLE);
                auto3.setVisibility(View.VISIBLE);
                try {
                    Process proc = Runtime.getRuntime().exec("su -c content insert --uri content://settings/system --bind name:s:accelerometer_rotation --bind value:i:0");
                } catch (IOException e) {
                    e.printStackTrace();
                }
                try {
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else {
                Toast.makeText(MainActivity.this, "Please close the service first", Toast.LENGTH_SHORT).show();
            }
        });

        auto0.setOnClickListener(v -> {
            editor.putInt("rotate", 0);
            editor.apply();
            Toast.makeText(MainActivity.this, "Change r0 succeeded", Toast.LENGTH_SHORT).show();
        });
        auto1.setOnClickListener(v -> {
            editor.putInt("rotate", 1);
            editor.apply();
            Toast.makeText(MainActivity.this, "Change r1 succeeded", Toast.LENGTH_SHORT).show();
        });
        auto2.setOnClickListener(v -> {
            editor.putInt("rotate", 2);
            editor.apply();
            Toast.makeText(MainActivity.this, "Change r2 succeeded", Toast.LENGTH_SHORT).show();
        });
        auto3.setOnClickListener(v -> {
            editor.putInt("rotate", 3);
            editor.apply();
            Toast.makeText(MainActivity.this, "Change r3 succeeded", Toast.LENGTH_SHORT).show();
        });

    }
    // 请求单个权限
    private void request_permission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.QUERY_ALL_PACKAGES)
                != PackageManager.PERMISSION_GRANTED) {
            // 最后的请求码是对应回调方法的请求码
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.QUERY_ALL_PACKAGES}, 1000);
        } else {
            permission0 = true;
        }
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.BODY_SENSORS)
                != PackageManager.PERMISSION_GRANTED) {
            // 最后的请求码是对应回调方法的请求码
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.BODY_SENSORS}, 1001);
        } else {
            permission1 = true;
        }
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            // 最后的请求码是对应回调方法的请求码
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS}, 1002);
        } else {
            permission2 = true;
        }
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECEIVE_BOOT_COMPLETED)
                != PackageManager.PERMISSION_GRANTED) {
            // 最后的请求码是对应回调方法的请求码
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.RECEIVE_BOOT_COMPLETED}, 1003);
        } else {
            permission3 = true;
        }
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.FOREGROUND_SERVICE)
                != PackageManager.PERMISSION_GRANTED) {
            // 最后的请求码是对应回调方法的请求码
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.FOREGROUND_SERVICE}, 1004);
        } else {
            permission4 = true;
        }
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.WAKE_LOCK)
                != PackageManager.PERMISSION_GRANTED) {
            // 最后的请求码是对应回调方法的请求码
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.WAKE_LOCK}, 1005);
        } else {
            permission5 = true;
        }
        if(permission0 && permission1 && permission2 && permission3 && permission4 && permission5) {
            Toast.makeText(MainActivity.this, "Permission test passed", Toast.LENGTH_SHORT).show();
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