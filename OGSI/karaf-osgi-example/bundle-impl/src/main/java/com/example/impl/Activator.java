package com.example.impl;

import com.example.service.GreetingService;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class Activator implements BundleActivator {

    private ServiceRegistration<GreetingService> registration;

    @Override
    public void start(BundleContext context) throws Exception {
        GreetingService service = new GreetingServiceImpl();
        registration = context.registerService(GreetingService.class, service, null);
        System.out.println("GreetingService registrado en OSGi.");
    }

    @Override
    public void stop(BundleContext context) throws Exception {
        registration.unregister();
        System.out.println("GreetingService desregistrado.");
    }
}
