import javax.tools.*;
import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.util.*;

public class Bootstrap {
    public static void main(String[] args) throws Exception {
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) { System.err.println("No compiler"); System.exit(1); }

        Files.createDirectories(Path.of("build/classes"));
        Files.createDirectories(Path.of("build/test-classes"));

        // Collect all main sources
        List<File> mainSources = new ArrayList<>();
        collectJava(new File("src/main/java"), mainSources);

        // Compile main
        StandardJavaFileManager fm = compiler.getStandardFileManager(null,null,null);
        Iterable<? extends JavaFileObject> units = fm.getJavaFileObjectsFromFiles(mainSources);
        List<String> opts = Arrays.asList("-d","build/classes","-sourcepath","src/main/java");
        boolean ok = compiler.getTask(null,fm,null,opts,null,units).call();
        if (!ok) { System.err.println("Main compile failed"); System.exit(1); }
        System.out.println("✅ Main sources compiled (" + mainSources.size() + " files)");

        // Compile only StandaloneTestRunner (no JUnit needed)
        List<File> testSources = new ArrayList<>();
        testSources.add(new File("src/test/java/cms/StandaloneTestRunner.java"));

        Iterable<? extends JavaFileObject> testUnits = fm.getJavaFileObjectsFromFiles(testSources);
        List<String> testOpts = Arrays.asList("-d","build/test-classes","-cp","build/classes");
        boolean tok = compiler.getTask(null,fm,null,testOpts,null,testUnits).call();
        if (!tok) { System.err.println("Test compile failed"); System.exit(1); }
        System.out.println("✅ Test runner compiled");

        fm.close();

        // Run the standalone test runner
        URLClassLoader cl = new URLClassLoader(new URL[]{
            new File("build/classes").toURI().toURL(),
            new File("build/test-classes").toURI().toURL()
        });
        Class<?> runnerClass = cl.loadClass("cms.StandaloneTestRunner");
        runnerClass.getMethod("main", String[].class).invoke(null, (Object) new String[0]);
    }

    static void collectJava(File dir, List<File> list) {
        if (!dir.exists()) return;
        for (File f : dir.listFiles()) {
            if (f.isDirectory()) collectJava(f, list);
            else if (f.getName().endsWith(".java")) list.add(f);
        }
    }
}
