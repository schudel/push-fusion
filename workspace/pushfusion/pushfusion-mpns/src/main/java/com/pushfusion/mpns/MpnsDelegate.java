package com.pushfusion.mpns;

public interface MpnsDelegate {
    public void messageSent(MpnsNotification message, MpnsResponse response);
    public void messageFailed(MpnsNotification message, MpnsResponse response);
}
