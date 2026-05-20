package com.pushfusion.apns.exceptions;

import com.pushfusion.apns.DeliveryError;

/**
 *
 * @author kkirch
 */
public class ApnsDeliveryErrorException extends ApnsException {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final DeliveryError deliveryError;

    public ApnsDeliveryErrorException(DeliveryError error) {
        this.deliveryError = error;
    }

    @Override
    public String getMessage() {
        return "Failed to deliver notification with error code " + deliveryError.code();
    }

    public DeliveryError getDeliveryError() {
        return deliveryError;
    }
    
    
}
