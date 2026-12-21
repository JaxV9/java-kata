class CalculatorConundrum {
    public String calculate(int operand1, int operand2, String operation) {
        String opeString1 = String.valueOf(operand1);
        String opeString2 = String.valueOf(operand2);
        try {
            if(operation == null) {
                throw new IllegalArgumentException("Operation cannot be null");
            }
            if(operation == "") {
                throw new IllegalArgumentException("Operation cannot be empty");
            }
            if(operation == "+") {
                int sum = operand1 + operand2;
                return  opeString1 + " + " + opeString2 + " = " + String.valueOf(sum);
            }
            if(operation == "*") {
                int mult = operand1 * operand2;
                return opeString1 + " * " + opeString2 + " = " + String.valueOf(mult);
            }
            if (operation == "/") {
                int div = operand1 / operand2;
                return opeString1 + " / " + opeString2 + " = " + String.valueOf(div);
            } 
            throw new IllegalOperationException("Operation '"+operation+"' does not exist");
            
        } catch (ArithmeticException e) {
            throw new IllegalOperationException("Division by zero is not allowed", e);
        }

    }
}
