package com.pushfusion.apns.internal;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

import org.junit.Assert;
import org.junit.Test;

import com.pushfusion.apns.internal.TlsTunnelBuilder;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

public class TlsTunnelBuilderTest {

    @Test
    public void readAsciiMultipleLines() throws IOException {
        InputStream in = inputStream("abc\r\ndef\r\n");
        Assert.assertEquals("abc", TlsTunnelBuilder.readAsciiUntilCrlf(in));
        Assert.assertEquals("def", TlsTunnelBuilder.readAsciiUntilCrlf(in));
    }

    @Test
    public void readAsciiMissingCr() throws IOException {
        InputStream in = inputStream("abc\ndef\r\n");
        Assert.assertEquals("abc", TlsTunnelBuilder.readAsciiUntilCrlf(in));
        Assert.assertEquals("def", TlsTunnelBuilder.readAsciiUntilCrlf(in));
    }

    @Test
    public void readAsciiMissingLf() throws IOException {
        InputStream in = inputStream("abc\rdef\r\n");
        Assert.assertEquals("abc\rdef", TlsTunnelBuilder.readAsciiUntilCrlf(in));
    }

    @Test
    public void readAsciiNoCrlf() throws IOException {
        InputStream in = inputStream("abc");
        try {
            TlsTunnelBuilder.readAsciiUntilCrlf(in);
            fail();
        } catch (IOException expected) {
        }
    }

    @Test
    public void readAsciiEmptyLine() throws IOException {
        InputStream in = inputStream("abc\r\n\r\n");
        assertEquals("abc", TlsTunnelBuilder.readAsciiUntilCrlf(in));
        assertEquals("", TlsTunnelBuilder.readAsciiUntilCrlf(in));
    }

    @Test
    public void makeTunnelSuccess() throws IOException {
        InputStream response = inputStream("HTTP/1.1 200 OK\r\n" +
                "Header: Value\r\n" +
                "Another-Header: Another Value\r\n" +
                "\r\n" +
                "ORIGIN DATA\r\n");
        ByteArrayOutputStream request = new ByteArrayOutputStream();
        new TlsTunnelBuilder().makeTunnel("origin.example.com", 9876, request, response);

        assertEquals("CONNECT origin.example.com:9876 HTTP/1.1\r\n"
                + "Host: origin.example.com:9876\r\n"
                + "User-Agent: java-apns\r\n"
                + "Proxy-Connection: Keep-Alive\r\n"
                + "\r\n", request.toString("UTF-8"));

        assertEquals("ORIGIN DATA", TlsTunnelBuilder.readAsciiUntilCrlf(response));
    }

    @Test
    public void proxyServerRequestsAuth() throws IOException {
        InputStream response = inputStream("HTTP/1.1 407 AUTH REQUIRED\r\n\r\n");
        ByteArrayOutputStream request = new ByteArrayOutputStream();
        try {
            new TlsTunnelBuilder().makeTunnel("origin.example.com", 9876, request, response);
            fail();
        } catch (IOException expected) {
        }
    }

    private InputStream inputStream(String content) throws IOException {
        return new ByteArrayInputStream(content.getBytes("UTF-8"));
    }
}
