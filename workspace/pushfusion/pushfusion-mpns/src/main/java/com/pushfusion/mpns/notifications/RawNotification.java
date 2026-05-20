package com.pushfusion.mpns.notifications;

import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;

import com.pushfusion.mpns.DeliveryClass;
import com.pushfusion.mpns.MpnsNotification;
import com.pushfusion.mpns.internal.Utilities;

public class RawNotification implements MpnsNotification {
    private final byte[] body;

    private final List<? extends Entry<String, String>> headers;

    public RawNotification(byte[] body,
            List<? extends Entry<String, String>> headers) {
        this.body = body;

        this.headers = headers;
    }

    public byte[] getRequestBody() {
        return body;
    }

    public List<? extends Entry<String, String>> getHttpHeaders() {
        return Collections.unmodifiableList(this.headers);
    }

    public static class Builder extends AbstractNotificationBuilder<Builder, RawNotification> {
        private byte[] body;

        public Builder() {
            super();
        }

        public Builder body(String body) {
            this.body = Utilities.toUTF8(body);
            return this;
        }

        public Builder body(byte[] body) {
            byte[] copy = new byte[body.length];
            System.arraycopy(body, 0, copy, 0, body.length);
            this.body = body;
            return this;
        }

        @Override
        protected int deliveryValueOf(DeliveryClass delivery) {
            switch (delivery) {
            case IMMEDIATELY:   return 3;
            case WITHIN_450:    return 13;
            case WITHIN_900:    return 23;
            default:
                throw new AssertionError("Unknown Value: " + delivery);
            }
        }

        @Override
        public RawNotification build() {
            return new RawNotification(body, headers);
        }
    }
}
