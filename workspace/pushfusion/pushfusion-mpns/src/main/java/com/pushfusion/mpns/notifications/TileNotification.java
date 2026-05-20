package com.pushfusion.mpns.notifications;

import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;

import com.pushfusion.mpns.DeliveryClass;
import com.pushfusion.mpns.MpnsNotification;
import com.pushfusion.mpns.internal.Utilities;

import static com.pushfusion.mpns.internal.Utilities.escapeXml;
import static com.pushfusion.mpns.internal.Utilities.ifNonNull;

public class TileNotification implements MpnsNotification {
    private final String backgroundImage;
    private final String title;
    private int count;

    private final String backBackgroundImage;
    private final String backTitle;
    private final String backContent;

    private final List<? extends Entry<String, String>> headers;

    public TileNotification(String backgroundImage, String title, int count,
            String backBackgroundImage, String backTitle, String backContent,
            List<? extends Entry<String, String>> headers) {
        this.backgroundImage = backgroundImage;
        this.title = title;
        this.count = count;

        this.backBackgroundImage = backBackgroundImage;
        this.backTitle = backTitle;
        this.backContent = backContent;

        this.headers = headers;
    }

    public byte[] getRequestBody() {
        String tileMessage =
            "<?xml version=\"1.0\" encoding=\"utf-8\"?>" +
            "<wp:Notification xmlns:wp=\"WPNotification\">" +
            "<wp:Tile>" +
              ifNonNull(backgroundImage, "<wp:BackgroundImage>" + escapeXml(backgroundImage) + "</wp:BackgroundImage>") +
              "<wp:Count>" + count + "</wp:Count>" +
              ifNonNull(title, "<wp:Title>" + escapeXml(title) + "</wp:Title>") +
              ifNonNull(backBackgroundImage, "<wp:BackBackgroundImage>" + escapeXml(backBackgroundImage) + "</wp:BackBackgroundImage>") +
              ifNonNull(backTitle, "<wp:BackTitle>" + escapeXml(backTitle) + "</wp:BackTitle>") +
              ifNonNull(backContent, "<wp:BackContent>" + escapeXml(backContent) + "</wp:BackContent>") +
           "</wp:Tile> " +
        "</wp:Notification>";

        return Utilities.toUTF8(tileMessage);
    }

    public List<? extends Entry<String, String>> getHttpHeaders() {
        return Collections.unmodifiableList(this.headers);
    }

    public static class Builder extends AbstractNotificationBuilder<Builder, TileNotification> {
        private String backgroundImage, title, backBackgroundImage, backTitle, backContent;
        private int count;

        public Builder() {
            super("token"); // TODO: Check whether it is "tile"
            contentType(Utilities.XML_CONTENT_TYPE);
        }

        public Builder backgroundImage(String backgroundImage) {
            this.backgroundImage = backgroundImage;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder backBackgroundImage(String backBackgroundImage) {
            this.backBackgroundImage = backBackgroundImage;
            return this;
        }

        public Builder backTitle(String backTitle) {
            this.backTitle = backTitle;
            return this;
        }

        public Builder backContent(String backContent) {
            this.backContent = backContent;
            return this;
        }

        public Builder count(int count) {
            this.count = count;
            return this;
        }

        @Override
        protected int deliveryValueOf(DeliveryClass delivery) {
            switch (delivery) {
            case IMMEDIATELY:   return 1;
            case WITHIN_450:    return 11;
            case WITHIN_900:    return 21;
            default:
                throw new AssertionError("Unknown Value: " + delivery);
            }
        }

        @Override
        public TileNotification build() {
            return new TileNotification(backgroundImage, title, count,
                    backBackgroundImage, backTitle, backContent,headers);
        }
    }
}
