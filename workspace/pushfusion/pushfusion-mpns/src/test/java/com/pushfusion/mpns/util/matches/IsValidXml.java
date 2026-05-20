package com.pushfusion.mpns.util.matches;

import java.io.ByteArrayInputStream;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.hamcrest.*;
import org.xml.sax.helpers.DefaultHandler;

import com.pushfusion.mpns.internal.Utilities;

public class IsValidXml extends BaseMatcher<Object> {

    public boolean matches(Object obj) {
        final byte[] in;
        if (obj instanceof String) {
            in = Utilities.toUTF8((String)obj);
        } else if (obj instanceof byte[]) {
            in = (byte[])obj;
        } else {
            return false;
        }

        try {
            SAXParser parser = SAXParserFactory.newInstance().newSAXParser();
            parser.parse(new ByteArrayInputStream(in), new DefaultHandler());

            return true;
        } catch (Exception e) {
            try {
                System.out.println(new String(in, "UTF8"));
            } catch (Exception e1) {
            }
            return false;
        }
    }

    public void describeTo(Description arg0) {
    }

    public static IsValidXml isValidXml() {
        return new IsValidXml();
    }
}
