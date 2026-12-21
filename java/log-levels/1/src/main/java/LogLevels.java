public class LogLevels {
    
    public static String message(String logLine) {
        String result = "";
        if (logLine.contains("[ERROR]:")) {
            result = logLine.replace("[ERROR]: ", "");
        } else if (logLine.contains("[WARNING]:")) {
            result = logLine.replace("[WARNING]: ", "");
        } else if (logLine.contains("[INFO]:")) {
            result = logLine.replace("[INFO]: ", "");
        }        
        return result.trim();
    }

    public static String logLevel(String logLine) {
        String result = "";
        if (logLine.contains("[ERROR]:")) {
            result = "error";
        } else if (logLine.contains("[WARNING]:")) {
            result = "warning";
        } else if (logLine.contains("[INFO]:")) {
            result = "info";
        }        
        return result;
    }

    public static String reformat(String logLine) {
        return message(logLine) + " (" + logLevel(logLine) + ")";
    }
}
