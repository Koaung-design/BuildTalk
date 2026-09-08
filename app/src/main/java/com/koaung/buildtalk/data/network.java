package com.koaung.buildtalk.data.network;

import android.content.Context;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef;
import com.tencent.trtc.TRTCCloudListener;

public class TRTCService {
    public static final int SDK_APP_ID = 20047751;
    private static TRTCService instance;
    private TRTCCloud trtcCloud;

    private TRTCService(Context context) {
        trtcCloud = TRTCCloud.sharedInstance(context.getApplicationContext());
    }

    public static synchronized TRTCService getInstance(Context context) {
        if (instance == null) {
            instance = new TRTCService(context);
        }
        return instance;
    }

    public void enterRoom(int roomId, String userId, String userSig, int role) {
        TRTCCloudDef.TRTCParams params = new TRTCCloudDef.TRTCParams();
        params.sdkAppId = SDK_APP_ID;
        params.userId = userId;
        params.userSig = userSig; // UserSig retrieved dynamically from backend
        params.roomId = roomId;
        params.role = role;

        trtcCloud.enterRoom(params, TRTCCloudDef.TRTC_APP_SCENE_VOICE_CHATROOM);
    }

    public void startAudioTransmission() {
        trtcCloud.startLocalAudio(TRTCCloudDef.TRTC_AUDIO_QUALITY_SPEECH);
    }

    public void stopAudioTransmission() {
        trtcCloud.stopLocalAudio();
    }

    public void exitRoom() {
        if (trtcCloud != null) {
            trtcCloud.exitRoom();
        }
    }

    public void setListener(TRTCCloudListener listener) {
        trtcCloud.setListener(listener);
    }
}
