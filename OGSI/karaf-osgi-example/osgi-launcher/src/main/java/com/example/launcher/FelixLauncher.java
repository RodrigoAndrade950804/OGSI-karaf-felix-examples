package com.example.launcher;

import org.apache.felix.framework.Felix;
import org.osgi.framework.Bundle;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class FelixLauncher {

    public static void main(String[] args) throws Exception {

        System.out.println("Working dir = " + System.getProperty("user.dir"));

        // Configurar e iniciar Felix
        Map<String, Object> config = new HashMap<>();
        config.put("org.osgi.framework.storage.clean", "onFirstInit");

        Felix felix = new Felix(config);
        felix.start();
        System.out.println("Felix OSGi Framework Iniciado");

        // Obtener carpeta raíz del proyecto
        String workingDir = System.getProperty("user.dir");
        File rootDir = new File(workingDir);

        // Rutas reales a los bundles
        File apiFile = new File(rootDir, "bundle-api/target/bundle-api-1.0-SNAPSHOT.jar");
        File implFile = new File(rootDir, "bundle-impl/target/bundle-impl-1.0-SNAPSHOT.jar");

        System.out.println("API:  " + apiFile.getAbsolutePath());
        System.out.println("IMPL: " + implFile.getAbsolutePath());

        // Convertir a URLs válidas para Felix (evita %20)
        String apiUrl  = "file:" + apiFile.getAbsolutePath().replace("\\", "/");
        String implUrl = "file:" + implFile.getAbsolutePath().replace("\\", "/");

        // Instalar bundles
        Bundle api = felix.getBundleContext().installBundle(apiUrl);
        Bundle impl = felix.getBundleContext().installBundle(implUrl);

        // Arrancar bundles
        api.start();
        impl.start();

        System.out.println("Bundles instalados y arrancados.");
        System.out.println("---- Información de Bundles ----");

        printBundleInfo(api);
        printBundleInfo(impl);

        System.out.println("OSGi listo. CTRL+C para detener.");
    }

    // Imprimir información de un bundle
    private static void printBundleInfo(Bundle bundle) {
        System.out.println("Bundle: " + bundle.getSymbolicName());
        System.out.println("  Version: " + bundle.getVersion());
        System.out.println("  Estado: " + stateToString(bundle.getState()));
        System.out.println("------------------------------------");
    }

    // Convertir estado numérico a texto
    private static String stateToString(int state) {
        return switch (state) {
            case Bundle.ACTIVE -> "ACTIVE";
            case Bundle.INSTALLED -> "INSTALLED";
            case Bundle.RESOLVED -> "RESOLVED";
            case Bundle.STARTING -> "STARTING";
            case Bundle.STOPPING -> "STOPPING";
            case Bundle.UNINSTALLED -> "UNINSTALLED";
            default -> "UNKNOWN";
        };
    }
}
