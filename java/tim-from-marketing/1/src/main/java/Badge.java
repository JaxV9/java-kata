class Badge {
    Integer id = null;
    String name = null;
    String department = null;
    
    public String print(Integer id, String name, String department) {
        String prefix = id == null ? "" : "[" + String.valueOf(id) + "] - ";
        String sufix = department == null ? "OWNER" : department.toUpperCase();
        return prefix + name + " - " + sufix;
    }
}
