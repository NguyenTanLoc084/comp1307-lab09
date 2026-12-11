import org.jacoco.core.analysis.Analyzer;
import org.jacoco.core.analysis.CoverageBuilder;
import org.jacoco.core.analysis.IClassCoverage;
import org.jacoco.core.analysis.ICounter;
import org.jacoco.core.tools.ExecFileLoader;

import java.io.File;

public class JacocoSummary {
    public static void main(String[] args) throws Exception {
        File execFile = new File(args[0]);
        File classesDir = new File(args[1]);
        ExecFileLoader loader = new ExecFileLoader();
        loader.load(execFile);
        CoverageBuilder cb = new CoverageBuilder();
        Analyzer analyzer = new Analyzer(loader.getExecutionDataStore(), cb);
        analyzer.analyzeAll(classesDir);
        for (IClassCoverage cc : cb.getClasses()) {
            ICounter line = cc.getLineCounter();
            ICounter branch = cc.getBranchCounter();
            double linePct = line.getTotalCount() == 0 ? 100.0 : 100.0 * line.getCoveredCount() / line.getTotalCount();
            double brPct = branch.getTotalCount() == 0 ? 100.0 : 100.0 * branch.getCoveredCount() / branch.getTotalCount();
            System.out.printf("%s | Line: %d/%d (%.1f%%) | Branch: %d/%d (%.1f%%)%n",
                    cc.getName(),
                    line.getCoveredCount(), line.getTotalCount(), linePct,
                    branch.getCoveredCount(), branch.getTotalCount(), brPct);
        }
    }
}
