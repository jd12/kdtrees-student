import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.JUnitCore;
import org.junit.runner.Request;
import org.junit.runner.Result;
import org.junit.runner.notification.Failure;
import org.junit.runner.notification.RunListener;

/**
 * Runs the test classes named on the command line and prints one line for each test.
 * scripts/test.sh calls it. To run or debug one test, use the Testing panel in VS Code.
 */
public class RunTests {
  private static final String TODO = "Not yet implemented";

  public static void main(String[] args) throws Exception {
    final PrintStream out = System.out;
    int passed = 0, failed = 0, todo = 0;
    for (String name : args) {
      Class<?> testClass = Class.forName(name);
      final List<Failure> failures = new ArrayList<>();
      final List<Description> all = new ArrayList<>();
      JUnitCore core = new JUnitCore();
      core.addListener(new RunListener() {
        @Override public void testStarted(Description d) { all.add(d); }
        @Override public void testFailure(Failure f) { failures.add(f); }
      });
      out.println("\n" + testClass.getSimpleName());
      core.run(Request.aClass(testClass));
      for (Description d : all) {
        Failure bad = null;
        for (Failure f : failures) if (f.getDescription().equals(d) && bad == null) bad = f;
        if (bad == null) { passed++; out.println("  PASS  " + d.getMethodName()); continue; }
        String why = bad.getMessage();
        if (TODO.equals(why)) { todo++; out.println("  ....  " + d.getMethodName() + "   not written yet"); continue; }
        failed++;
        out.println("  FAIL  " + d.getMethodName());
        out.println("          " + bad.getException().getClass().getSimpleName() + (why == null ? "" : ": " + why.split("\n")[0]) + where(bad));
      }
    }
    out.println("\n" + passed + " passed, " + failed + " failed" + (todo > 0 ? ", " + todo + " not written yet" : ""));
    System.exit(failed > 0 ? 1 : 0);
  }

  // The first line of the student's own code in the stack trace.
  private static String where(Failure f) {
    for (StackTraceElement e : f.getException().getStackTrace()) {
      String c = e.getClassName();
      if (!c.startsWith("java.") && !c.startsWith("jdk.") && !c.startsWith("sun.") && !c.startsWith("org.") && !c.startsWith("edu.princeton")) {
        return "  (" + e.getFileName() + ", line " + e.getLineNumber() + ")";
      }
    }
    return "";
  }
}
