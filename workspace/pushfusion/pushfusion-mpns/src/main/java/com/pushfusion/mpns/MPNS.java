package com.pushfusion.mpns;

/**
 * The main class to interact with the MPNS Service.
 *
 * Provides an interface to create the {@link ApnsServiceBuilder} and
 * {@code ApnsNotification} payload.
 *
 */
public class MPNS {

    private MPNS() { throw new AssertionError("Uninstantiable class"); }

    /**
     * Returns a new Payload builder
     */
    public static MpnsNotificationBuilder newNotification() {
        return new MpnsNotificationBuilder();
    }

    /**
     * Returns a new APNS Service for sending iPhone notifications
     */
    public static MpnsServiceBuilder newService() {
        return new MpnsServiceBuilder();
    }
}
