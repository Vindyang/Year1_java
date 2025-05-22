package hacking.app;

import hacking.entity.DestructiveMalware;
import hacking.entity.HarmlessMalware;
import hacking.entity.Malware;
import hacking.entity.UnicornMalware;
import hacking.exception.MalwareInjectionException;
import hacking.injector.MalwareInjector;
import hacking.utility.decryption.Decryption;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class HackingApp {
    private static Logger logger = LogManager.getLogger(HackingApp.class);

    private static Malware[] malwares = {
        new HarmlessMalware("Xiao Ping Guo"),
        new UnicornMalware("Harlem Shake"),
        new DestructiveMalware("Scary Centipede"),
        new UnicornMalware("Wow"),
        new HarmlessMalware("Xiao Orange"),
        new DestructiveMalware("Scary Caterpillar"),
        new HarmlessMalware("Xiao Ming"),
        new UnicornMalware("Weee"),
        new HarmlessMalware("Xiao Monke"),
        new DestructiveMalware("Scary Snake"),
        new HarmlessMalware("Xiao Xiao"),
        new UnicornMalware("Rainbow"),
        new HarmlessMalware("Xiao Mei"),
    };

    private static String encryptedPassword = "Doo Kdlo Rrjd Errjd";

    public static void main(String[] args) {
        logger.info("Initialising super duper awesome hacking app.");
        logger.info("Made by Greg.");
        logger.info("...");
        logger.info("...");
        logger.info("Intialising decryption utility...");
        Decryption decryption = new Decryption();
        logger.info("Intialised decryption utility.");
        logger.info("Decrypting the spaceship credentials...");

        logger.info("Decrypting encrypted credentials: " + encryptedPassword);
        String decryptedPassword = decryption.decrypt(encryptedPassword);
        logger.info("Successfully decrypted spaceship credentials: " + decryptedPassword);

        logger.info("Injecting malwares to system...");
        MalwareInjector injector = new MalwareInjector();
        for (Malware malware : malwares) {
            logger.info("Injecting malware: " + malware.getName());
            try {
                injector.inject(malware);
            } catch (MalwareInjectionException e) {
                logger.warn(
                        "Failed to inject malware " + malware.getName() + ": " + e.getMessage());
            }
        }

        logger.info("Successfully injected malware...");
        logger.info("Self-destruction is starting...");
        logger.info("RUN.");
    }
}
