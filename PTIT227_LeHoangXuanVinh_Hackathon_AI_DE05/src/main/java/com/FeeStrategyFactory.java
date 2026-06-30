package com;

import java.util.HashMap;
import java.util.Map;

public class FeeStrategyFactory {
    private final Map<String, FeeStrategy> strategies = new HashMap<>();

    public FeeStrategyFactory() {
        strategies.put("INTERNAL", new InternalTransferFeeStrategy());

        strategies.put("NAPAS_247", new Napas247FeeStrategy());

        strategies.put("SWIFT", new SwiftFeeStrategy());

    }

    public FeeStrategy get(String type) {

        return strategies.get(type);

    }

}
