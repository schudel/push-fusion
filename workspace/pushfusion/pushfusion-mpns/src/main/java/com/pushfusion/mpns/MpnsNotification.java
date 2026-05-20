package com.pushfusion.mpns;

import java.util.List;
import java.util.Map.Entry;

/**
 * Represents an MPNS notification to be sent to Microsoft service.
 */
public interface MpnsNotification {

    /**
     * Returns the binary representation of the payload.
     *
     */
    public byte[] getRequestBody();

    /**
     * Returns the identifier of the current message.  The
     * identifier is an application generated identifier.
     *
     * @return the notification identifier
     */
    public List<? extends Entry<String, String>> getHttpHeaders();

}
