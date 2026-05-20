package com.pushfusion.mpns;

import java.util.Collection;
import java.util.Map;

import com.pushfusion.mpns.exceptions.NetworkIOException;

/**
 * Represents the connection and interface to the Microsoft MPNS servers.
 *
 * The service is created by {@link MpnsServiceBuilder} like:
 *
 * <pre>
 *   MpnsService service = MPNS.newService()
 *                  .build()
 * </pre>
 */
public interface MpnsService {

    /**
     * Sends a push notification with the provided {@code payload} to the
     * iPhone of {@code deviceToken}.
     *
     * The payload needs to be a valid JSON object, otherwise it may fail
     * silently.  It is recommended to use {@link PayloadBuilder} to create
     * one.
     *
     * @param deviceToken   the destination iPhone device token
     * @param payload       The payload message
     * @throws NetworkIOException if a network error occured while
     *      attempting to send the message
     */
    void push(String subscriptionUri, String payload,
            Collection<? extends Map.Entry<String, String>> headers)
        throws NetworkIOException;

    /**
     * Sends the provided notification {@code message} to the desired
     * destination.
     * @throws NetworkIOException if a network error occured while
     *      attempting to send the message
     */
    void push(String subscriptionUri, MpnsNotification message)
        throws NetworkIOException;

    /**
     * Starts the service.
     *
     * The underlying implementation may prepare its connections or
     * datastructures to be able to send the messages.
     *
     * This method is a blocking call, even if the service represents
     * a Non-blocking push service.  Once the service is returned, it is ready
     * to accept push requests.
     *
     * @throws NetworkIOException if a network error occurred while
     *      starting the service
     */
    void start();

    /**
     * Stops the service and frees any allocated resources it created for this
     * service.
     *
     * The underlying implementation should close all connections it created,
     * and possibly stop any threads as well.
     */
    void stop();
}
