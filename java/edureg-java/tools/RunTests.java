import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.engine.discovery.DiscoverySelectors;
import org.junit.platform.launcher.*;
import org.junit.platform.launcher.core.*;
import org.junit.platform.launcher.listeners.SummaryGeneratingListener;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/** Trình chạy JUnit tối giản (thay cho mvn test khi máy chưa có Maven). */
public class RunTests {
    public static void main(String[] args) throws Exception {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        System.setOut(out);
        var builder = LauncherDiscoveryRequestBuilder.request();
        for (String cls : args) {
            builder.selectors(DiscoverySelectors.selectClass(cls));
        }
        var request = builder.build();
        var summary = new SummaryGeneratingListener();
        List<String> failures = new ArrayList<>();
        TestExecutionListener printer = new TestExecutionListener() {
            @Override public void executionFinished(TestIdentifier id, TestExecutionResult r) {
                if (id.isTest()) {
                    boolean ok = r.getStatus() == TestExecutionResult.Status.SUCCESSFUL;
                    String msg = r.getThrowable().map(t -> t.getClass().getSimpleName() + ": " + t.getMessage()).orElse("");
                    System.out.println((ok ? "  ✓ " : "  ✗ ") + id.getDisplayName() + (ok ? "" : "  -> " + msg));
                    if (!ok) {
                        failures.add(id.getDisplayName() + " | " + msg);
                    }
                }
            }
            @Override public void executionStarted(TestIdentifier id) {
                if (id.isContainer() && id.getParentId().isPresent() && !id.getDisplayName().startsWith("JUnit")) {
                    System.out.println(id.getDisplayName());
                }
            }
        };
        Launcher launcher = LauncherFactory.create();
        launcher.execute(request, summary, printer);
        var s = summary.getSummary();
        System.out.println();
        System.out.printf("Tests run: %d, Passed: %d, Failures: %d, Skipped: %d%n",
                s.getTestsFoundCount(), s.getTestsSucceededCount(), s.getTestsFailedCount(), s.getTestsSkippedCount());
        if (!failures.isEmpty()) {
            System.out.println("FAILURES:");
            for (String f : failures) System.out.println("  - " + f);
        }
        System.out.println(s.getTestsFailedCount() == 0 ? "BUILD SUCCESS" : "BUILD FAILURE");
        System.exit(s.getTestsFailedCount() == 0 ? 0 : 1);
    }
}
