package zuochengyun11.three;

import java.util.Stack;

public class SimpleExpressionCalculator {
    
    /**
     * 计算字符串表达式（支持 +, -, *, /）
     */
    public static double calculate(String expression) {
        // 移除所有空格
        expression = expression.replaceAll("\\s+", "");
        
        Stack<Double> numbers = new Stack<>();
        Stack<Character> operators = new Stack<>();
        
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            
            if (Character.isDigit(c) || c == '.') {
                // 处理数字（包括小数）
                StringBuilder sb = new StringBuilder();
                while (i < expression.length() && 
                       (Character.isDigit(expression.charAt(i)) || expression.charAt(i) == '.')) {
                    sb.append(expression.charAt(i));
                    i++;
                }
                i--;
                numbers.push(Double.parseDouble(sb.toString()));
            } else if (isOperator(c)) {
                // 处理运算符
                while (!operators.isEmpty() && hasPrecedence(c, operators.peek())) {
                    numbers.push(applyOperation(operators.pop(), numbers.pop(), numbers.pop()));
                }
                operators.push(c);
            } else {
                throw new IllegalArgumentException("无效字符: " + c);
            }
        }
        
        // 处理剩余的运算符
        while (!operators.isEmpty()) {
            numbers.push(applyOperation(operators.pop(), numbers.pop(), numbers.pop()));
        }
        
        if (numbers.size() != 1) {
            throw new IllegalArgumentException("无效的表达式");
        }
        
        return numbers.pop();
    }
    
    /**
     * 检查是否为支持的运算符
     */
    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }
    
    /**
     * 检查运算符优先级
     * 返回true表示应该先计算栈顶的运算符
     */
    private static boolean hasPrecedence(char currentOp, char stackTopOp) {
        if (stackTopOp == '(' || stackTopOp == ')') {
            return false;
        }
        // 如果栈顶是 * 或 /，当前是 + 或 -，则栈顶优先级更高
        if ((currentOp == '+' || currentOp == '-') && (stackTopOp == '*' || stackTopOp == '/')) {
            return true;
        }
        return false;
    }
    
    /**
     * 执行运算
     */
    private static double applyOperation(char op, double b, double a) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': 
                if (b == 0) {
                    throw new ArithmeticException("除以零错误");
                }
                return a / b;
            default: throw new IllegalArgumentException("不支持的运算符: " + op);
        }
    }
    
    public static void main(String[] args) {
        String[] testExpressions = {
            "2+3",
            "5-2",
            "3*4",
            "8/2",
            "2+3*4",        // 2+12=14
            "2*3+4",        // 6+4=10
            "10-6/2",       // 10-3=7
            "2.5+3.5",      // 6.0
            "10/3",         // 3.333...
            "2+3*4-6/2"     // 2+12-3=11
        };
        
        System.out.println("表达式计算结果:");
        System.out.println("========================");
        
        for (String expr : testExpressions) {
            try {
                double result = calculate(expr);
                System.out.printf("%-15s = %.2f%n", expr, result);
            } catch (Exception e) {
                System.out.printf("%-15s -> 错误: %s%n", expr, e.getMessage());
            }
        }
    }
}