import java.util.Arrays;
    
class SqueakyClean {
    static String clean(String identifier) {
        char[] idArray = identifier.toCharArray();
        StringBuilder builder = new StringBuilder();
        for(int i = 0; i < idArray.length; i++) {
            char value = idArray[i];
            if(value == '-') {
                continue;
            }
            if(Character.isDigit(value)){
                value = switch(value) {
                    case '4' -> 'a';
                    case '3' -> 'e';
                    case '0' -> 'o';
                    case '1' -> 'l';
                    case '7' -> 't';
                    default -> value;
                };
            }
            if(value == ' '){
                builder.append('_');
            } else {
                if(i > 0){
                    if(idArray[i-1] == '-' && Character.isLowerCase(value)) {
                    value = Character.toUpperCase(value);
                    }
                }
                if(Character.isLetter(value)){
                    builder.append(value);
                }
            }
        }
        return builder.toString();
    }
}
