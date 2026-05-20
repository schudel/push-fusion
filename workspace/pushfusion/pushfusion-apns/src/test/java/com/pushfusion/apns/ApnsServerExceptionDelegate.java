package com.pushfusion.apns;

/**
 * A delegate that gets notified of failures.
 */
public interface ApnsServerExceptionDelegate {
	
	void handleRequestFailed(Throwable thr);
	
	public static final ApnsServerExceptionDelegate EMPTY = new ApnsServerExceptionDelegate() {
		public void handleRequestFailed(Throwable thr) {
		}
	};
}