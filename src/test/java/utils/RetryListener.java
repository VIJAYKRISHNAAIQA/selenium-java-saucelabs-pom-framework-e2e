package utils;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import java.util.concurrent.atomic.AtomicInteger;

public class RetryListener implements IRetryAnalyzer {
    private final int maxRetries = 2;
    private final AtomicInteger count = new AtomicInteger(0);

    @Override
    public boolean retry(ITestResult result) {
        return count.incrementAndGet() <= maxRetries;
    }
}
