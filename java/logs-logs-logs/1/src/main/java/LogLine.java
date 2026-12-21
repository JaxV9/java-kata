public class LogLine {

    private String logLine = "";
    
    public LogLine(String logLine) {
        this.logLine = logLine;
    }

    public String getLevel() {
        int start = this.logLine.indexOf("[");
        int end = this.logLine.indexOf("]");
        return this.logLine.substring(start+1, end);
    }

    public LogLevel getLogLevel() {
        LogLevel result = switch(getLevel()) {
            case "INF" -> LogLevel.INFO;
            case "TRC" -> LogLevel.TRACE;
            case "DBG" -> LogLevel.DEBUG;
            case "WRN" -> LogLevel.WARNING;
            case "ERR" -> LogLevel.ERROR;
            case "FTL" -> LogLevel.FATAL;
            default -> LogLevel.UNKNOWN;
        };
        return result;
    }

    public String getOutputForShortLog() {
        String code = switch(getLogLevel()) {
            case LogLevel.INFO -> "4";
            case LogLevel.TRACE -> "1";
            case LogLevel.DEBUG -> "2";
            case LogLevel.WARNING -> "5";
            case LogLevel.ERROR -> "6";
            case LogLevel.FATAL -> "42";
            default -> "0";
        };
        int end = this.logLine.indexOf(":");
        String restOfTheString = this.logLine.substring(end+2, logLine.length());
        return code + ":" + restOfTheString;
    }
}
