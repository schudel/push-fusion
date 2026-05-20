package com.pushfusion.mpns.internal;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

import org.apache.http.client.methods.HttpPost;

import com.pushfusion.mpns.MpnsNotification;
import com.pushfusion.mpns.MpnsService;

public class MpnsQueuedService extends AbstractMpnsService implements MpnsService {

    private AbstractMpnsService service;
    private BlockingQueue<Pair<HttpPost, MpnsNotification>> queue;
    private AtomicBoolean started = new AtomicBoolean(false);

    public MpnsQueuedService(AbstractMpnsService service) {
        this.service = service;
        this.queue = new LinkedBlockingQueue<Pair<HttpPost, MpnsNotification>>();
    }

    @Override
    protected void push(final HttpPost request, MpnsNotification message) {
        if (!started.get()) {
            throw new IllegalStateException("Service hans't been started or was closed");
        }

        queue.add(Pair.of(request, message));
    }

    private Thread thread;
    private volatile boolean shouldContinue;

    public void start() {
        if (started.getAndSet(true)) {
            // Should we throw a runtime IllegalStateException here?
            return;
        }

        service.start();
        shouldContinue = true;
        thread = new Thread() {
            public void run() {
                while (shouldContinue) {
                    try {
                        Pair<HttpPost, MpnsNotification> post = queue.take();
                        service.push(post.getKey(), post.getValue());
                    } catch (InterruptedException e) {}
                }
            }
        };
        thread.start();
    }


    @Override
    public void stop() {
        started.set(false);
        shouldContinue = false;
        thread.interrupt();
        service.stop();
    }

}
