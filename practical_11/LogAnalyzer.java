import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
public class LogAnalyzer {
    public static void main(String[] args) 
    {
        Path path1 = Paths.get("app.log");
        Path path2 = Paths.get("server.log");
        Path path3 = Paths.get("error.log");
        try 
        {
            Files.write(path1, List.of(
                "INFO: Application initialized",
                "DEBUG: Connecting to database",
                "ERROR: Connection timeout on port 3306",
                "INFO: Retrying connection"
            ));
            Files.write(path2, List.of(
                "INFO: Web server listening on 8080",
                "WARN: Memory usage high",
                "ERROR: OutOfMemory potential threat"
            ));
            Files.write(path3, List.of(
                "CRITICAL: System shut down",
                "ERROR: Fatal crash report logged"
            ));
        } 
        catch (IOException e) 
        {
            System.err.println("Failed creating sample files: " + e.getMessage());
        }
        Path[] logFiles = { path1, path2, path3 };
        String keyword = "ERROR";
        long grandTotalLines = 0;
        long grandTotalMatches = 0;
        System.out.println("--- Log Analyzer — Analyzing keyword: \"" + keyword + "\" ---");
        for (Path filePath : logFiles) 
        {
            try 
            {
                long fileSize = Files.size(filePath);
                List<String> lines = Files.readAllLines(filePath);
                long fileLineCount = lines.size();
                long fileMatchCount = lines.stream().filter(line -> line.contains(keyword)).count();
                grandTotalLines += fileLineCount;
                grandTotalMatches += fileMatchCount;
                System.out.printf("File: %-12s | Size: %4d bytes | Lines: %2d | Matches: %2d%n",filePath.getFileName(), fileSize, fileLineCount, fileMatchCount);
            } 
            catch (IOException e) 
            {
                System.err.println("Could not read " + filePath + ": " + e.getMessage());
            }
        }
        System.out.println("--------------------------------------------------");
        System.out.println("Total Lines across all files   : " + grandTotalLines);
        System.out.println("Total Matches with '" + keyword + "' : " + grandTotalMatches);
        System.out.println("==================================================");
    }
}