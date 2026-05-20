package com.pushfusion.mpns.exceptions;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;

/**
 * Signals that the the provided SSL context settings (e.g.
 * keystore path, password, encryption type, etc) are invalid
 *
 * This Exception can be caused by any of the following:
 *
 * <ol>
 * <li>{@link KeyStoreException}</li>
 * <li>{@link NoSuchAlgorithmException}</li>
 * <li>{@link CertificateException}</li>
 * <li>{@link IOException}</li>
 * <li>{@link UnrecoverableKeyException}</li>
 * <li>{@link KeyManagementException}</li>
 * </ol>
 *
 */
public class InvalidSSLConfig extends MpnsException {
    private static final long serialVersionUID = -7283168775864517167L;

    public InvalidSSLConfig()                      { super(); }
    public InvalidSSLConfig(String message)        { super(message); }
    public InvalidSSLConfig(Throwable cause)       { super(cause); }
    public InvalidSSLConfig(String m, Throwable c) { super(m, c); }

}
