package com.pushfusion.mpns.notifications;

import org.junit.Test;

import static org.junit.Assert.*;

import com.pushfusion.mpns.MPNS;
import com.pushfusion.mpns.notifications.TileNotification;

import static com.pushfusion.mpns.util.matches.IsValidXml.isValidXml;

public class TileNotificationTest {

    @Test
    public void generateValidXml() {
        TileNotification tile = MPNS.newNotification().tile()
            .count(1).title("Sample").backBackgroundImage("http://sample.com/image.png")
            .backTitle("Random \"asdf<>;'a")
            .build();

        assertThat(tile.getRequestBody(), isValidXml());
    }
}
