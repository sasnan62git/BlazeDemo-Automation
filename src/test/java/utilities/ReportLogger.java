package utilities;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Writes each message to both the console and the Extent report. */
public final class ReportLogger {
    private static final Logger LOG = LoggerFactory.getLogger("booking");

    private ReportLogger() { }

    public static void info(String message) {
        LOG.info(message);
        ExtentReportManager.currentTest().info(message);
    }
}
