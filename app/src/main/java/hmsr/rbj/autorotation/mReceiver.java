package hmsr.rbj.autorotation;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import hmsr.rbj.autorotation.qs.service.AutoService;

/**
 * 开机完成广播
 */

public class mReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent){
        Intent mIntent = new Intent(context, AutoService.class);
        context.startService(mIntent);
    }
}
