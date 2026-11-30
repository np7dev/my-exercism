class SqueakyClean {
    static String clean(String identifier) {
        StringBuilder newString = new StringBuilder();

        for (int i = 0; i < identifier.length(); i++){
            char c = identifier.charAt(i);

            if(c == ' ')
                newString.append('_');
            else if(c == '-'){
                if (i + 1 < identifier.length()){
                    char next = identifier.charAt(i + 1);
                    newString.append(Character.toUpperCase(next));
                    i++;
                }
            }
            else if(c == '4')
                newString.append('a');
            else if(c == '3')
                newString.append('e');
            else if(c == '0')
                newString.append('o');
            else if(c == '1')
                newString.append('l');
            else if(c == '7')
                newString.append('t');
            else if(Character.isLetter(c))
                newString.append(c);
        }

        return newString.toString();
    }
}
