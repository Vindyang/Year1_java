package genie.collection;

import org.apache.logging.log4j.*;

public class HashMap<V> extends java.util.HashMap<String, V> {
    private static final Logger logger = LogManager.getLogger(HashMap.class);

    public HashMap() {
        super();
        logger.info("HashMap created");
    }

    @Override
    public boolean containsKey(Object key) {
        logger.info("Checking if HashMap contains key: " + key);
        return super.containsKey(key);
    }

    @Override
    public V put(String key, V value) {
        logger.info("Adding key: " + key + ", value: " + value + " to HashMap");
        return super.put(key, value);
    }
}
