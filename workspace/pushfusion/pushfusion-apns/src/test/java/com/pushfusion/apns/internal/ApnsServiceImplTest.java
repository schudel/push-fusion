package com.pushfusion.apns.internal;

import org.junit.Test;

import static org.mockito.Mockito.*;

import com.pushfusion.apns.ApnsService;
import com.pushfusion.apns.EnhancedApnsNotification;
import com.pushfusion.apns.internal.ApnsConnection;
import com.pushfusion.apns.internal.ApnsFeedbackConnection;
import com.pushfusion.apns.internal.ApnsServiceImpl;

public class ApnsServiceImplTest {

    EnhancedApnsNotification notification = new EnhancedApnsNotification(1,
            EnhancedApnsNotification.MAXIMUM_EXPIRY, "2342", "{}");

    @Test
    public void pushEvantually() {
        ApnsConnection connection = mock(ApnsConnection.class);
        ApnsService service = newService(connection, null);

        service.push(notification);

        verify(connection, times(1)).sendMessage(notification);
    }

    @Test
    public void pushEvantuallySample() {
        ApnsConnection connection = mock(ApnsConnection.class);
        ApnsService service = newService(connection, null);

        service.push("2342", "{}");

        verify(connection, times(1)).sendMessage(notification);
    }

    protected ApnsService newService(ApnsConnection connection, ApnsFeedbackConnection feedback) {
        return new ApnsServiceImpl(connection, null);
    }
}
