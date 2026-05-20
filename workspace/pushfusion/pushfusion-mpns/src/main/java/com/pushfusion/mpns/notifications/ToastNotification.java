package com.pushfusion.mpns.notifications;

import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;

import com.pushfusion.mpns.DeliveryClass;
import com.pushfusion.mpns.MpnsNotification;
import com.pushfusion.mpns.internal.Utilities;

import static com.pushfusion.mpns.internal.Utilities.escapeXml;
import static com.pushfusion.mpns.internal.Utilities.ifNonNull;

public class ToastNotification implements MpnsNotification {
    private final String title;
    private final String subtitle;
    private final String parameter;

    private final List<? extends Entry<String, String>> headers;

    public ToastNotification(String title, String subtitle, String parameter,
            List<? extends Entry<String, String>> headers) {
        this.title = title;
        this.subtitle = subtitle;
        this.parameter = parameter;

        this.headers = headers;
    }

    public byte[] getRequestBody() {
        String message =
            "<?xml version=\"1.0\" encoding=\"utf-8\"?>" +
            "<wp:Notification xmlns:wp=\"WPNotification\">" +
               "<wp:Toast>" +
                    ifNonNull(title, "<wp:Text1>" + escapeXml(title) + "</wp:Text1>") +
                    ifNonNull(subtitle, "<wp:Text2>" + escapeXml(subtitle) + "</wp:Text2>") +
                    ifNonNull(parameter, "<wp:Param>" + escapeXml(parameter) + "</wp:Param>") +
               "</wp:Toast> " +
            "</wp:Notification>";

        return Utilities.toUTF8(message);
    }

    public List<? extends Entry<String, String>> getHttpHeaders() {
        return Collections.unmodifiableList(this.headers);
    }

    public static class Builder extends AbstractNotificationBuilder<Builder, ToastNotification> {
        private String title, subtitle, parameter;

        public Builder() {
            super("toast");
            contentType(Utilities.XML_CONTENT_TYPE);
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder subtitle(String subtitle) {
            this.subtitle = subtitle;
            return this;
        }

        public Builder parameter(String parameter) {
            this.parameter = parameter;
            return this;
        }

        @Override
        protected int deliveryValueOf(DeliveryClass delivery) {
            switch (delivery) {
            case IMMEDIATELY:   return 2;
            case WITHIN_450:    return 12;
            case WITHIN_900:    return 22;
            default:
                throw new AssertionError("Unknown Value: " + delivery);
            }
        }

        @Override
        public ToastNotification build() {
            return new ToastNotification(title, subtitle, parameter, headers);
        }
    }
}
