import java.util.List;
import java.util.Arrays;
/**
 * Write a description of class Applications here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Applications
{
    static <E> void reverse(MyQueueLL<E> queue){
        MyStackLL stack = new MyStackLL<E>();
        for(int i = 0; i < queue.size(); i++) {
            stack.push(queue.dequeue());
        }
        for(int i = 0; i < stack.size(); i++) {
            queue.enqueue((E)stack.pop());
        }
    }
    static boolean checkSyntax(String code) {
        int curlyBrace= 0;
        int squareBrace = 0;
        int parathaces = 0;
        int vBraces = 0;
        List<String> open = Arrays.asList("{", "[","(","<");
        List<String> closed = Arrays.asList("}", "]",")",">");
        MyStackLL stack = new MyStackLL<String>();
        for(int i = 0; i < code.length(); i ++) {
            String check = code.substring(i,i+1);
            if(open.contains(check) ) {
                stack.push(check);
            }
            if(closed.contains(check)) {
                if(stack.isEmpty()||!(closed.indexOf(check) == open.indexOf(stack.pop()))) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
        }
        static double evalPostfix(String expression) {
            List<String> operation = Arrays.asList("+","-","*","/");
            MyStackLL stack = new MyStackLL<Long>();
            String[] expres = expression.split(" ");
            for(int i = 0; i < expres.length;i++) {
                if(operation.contains(expres[i])) {
                    double var2 = (double)(stack.pop());
                    double var1 = (double)(stack.pop());
                    if(expres[i].equals("+")) {
                        stack.push(var1 + var2);
                    }
                    if(expres[i].equals("-")) {
                        stack.push(var1 - var2);
                    }
                    if(expres[i].equals("/")) {
                        stack.push(var1 / var2);
                    }
                    if(expres[i].equals("*")) {
                        stack.push(var1 * var2);
                    }
                }else {
                    stack.push(Double.parseDouble(expres[i]));
                }
            }
            return (double) stack.pop();
        }
    }
    